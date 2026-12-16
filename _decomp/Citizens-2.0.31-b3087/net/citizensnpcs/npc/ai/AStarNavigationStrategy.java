// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.ai;

import net.citizensnpcs.api.astar.AStarGoal;
import net.citizensnpcs.api.astar.pathfinder.VectorGoal;
import net.citizensnpcs.api.astar.pathfinder.PathPoint;
import net.citizensnpcs.api.astar.pathfinder.BlockSource;
import net.citizensnpcs.api.astar.pathfinder.BlockExaminer;
import org.bukkit.World;
import net.citizensnpcs.api.ai.event.CancelReason;
import net.citizensnpcs.api.astar.Agent;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Effect;
import net.citizensnpcs.Settings;
import org.bukkit.Material;
import net.citizensnpcs.util.Util;
import java.util.List;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.ai.TargetType;
import net.citizensnpcs.api.astar.pathfinder.VectorNode;
import net.citizensnpcs.api.astar.AStarMachine;
import org.bukkit.util.Vector;
import net.citizensnpcs.api.astar.pathfinder.Path;
import net.citizensnpcs.api.ai.NavigatorParameters;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.api.ai.AbstractPathStrategy;

public class AStarNavigationStrategy extends AbstractPathStrategy
{
    private final Location destination;
    private final NPC npc;
    private final NavigatorParameters params;
    private Path plan;
    private AStarPlanner planner;
    private Vector vector;
    private static final AStarMachine<VectorNode, Path> ASTAR;
    private static final Location NPC_LOCATION;
    
    public AStarNavigationStrategy(final NPC npc, final Iterable<Vector> path, final NavigatorParameters params) {
        super(TargetType.LOCATION);
        final List<Vector> list = Lists.newArrayList((Iterable)path);
        this.params = params;
        this.destination = list.get(list.size() - 1).toLocation(npc.getStoredLocation().getWorld());
        this.npc = npc;
        this.plan = new Path(list);
    }
    
    public AStarNavigationStrategy(final NPC npc, final Location dest, final NavigatorParameters params) {
        super(TargetType.LOCATION);
        this.params = params;
        this.destination = dest;
        this.npc = npc;
    }
    
    @Override
    public Location getCurrentDestination() {
        return (this.vector != null) ? this.vector.toLocation(this.npc.getEntity().getWorld()) : this.destination.clone();
    }
    
    @Override
    public Iterable<Vector> getPath() {
        return (this.plan == null) ? null : this.plan.getPath();
    }
    
    @Override
    public Location getTargetAsLocation() {
        return this.destination;
    }
    
    @Override
    public void stop() {
        if (this.plan != null && this.params.debug()) {
            Util.sendBlockChanges(this.plan.getBlocks(this.npc.getEntity().getWorld()), null);
        }
        this.plan = null;
    }
    
    @Override
    public boolean update() {
        if (this.plan == null) {
            if (this.planner == null) {
                this.planner = new AStarPlanner(this.params, this.npc.getEntity().getLocation(AStarNavigationStrategy.NPC_LOCATION), this.destination);
            }
            final CancelReason reason = this.planner.tick(Settings.Setting.ASTAR_ITERATIONS_PER_TICK.asInt(), Settings.Setting.MAXIMUM_ASTAR_ITERATIONS.asInt());
            if (reason != null) {
                this.setCancelReason(reason);
            }
            this.plan = this.planner.plan;
            if (this.plan != null) {
                this.planner = null;
            }
        }
        if (this.getCancelReason() != null || this.plan == null || this.plan.isComplete()) {
            return true;
        }
        if (this.vector == null) {
            this.vector = this.plan.getCurrentVector();
        }
        final Location loc = this.npc.getEntity().getLocation(AStarNavigationStrategy.NPC_LOCATION);
        final Location dest = Util.getCenterLocation(this.vector.toLocation(loc.getWorld()).getBlock());
        final double dX = dest.getX() - loc.getX();
        final double dZ = dest.getZ() - loc.getZ();
        final double dY = dest.getY() - loc.getY();
        final double xzDistance = dX * dX + dZ * dZ;
        if (Math.abs(dY) >= 1.0 || Math.sqrt(xzDistance) > this.params.distanceMargin()) {
            if (this.params.debug()) {
                this.npc.getEntity().getWorld().playEffect(dest, Effect.ENDER_SIGNAL, 0);
            }
            if (this.npc.getEntity() instanceof LivingEntity && !this.npc.getEntity().getType().name().contains("ARMOR_STAND")) {
                NMS.setDestination(this.npc.getEntity(), dest.getX(), dest.getY(), dest.getZ(), this.params.speed());
            }
            else {
                final Vector dir = dest.toVector().subtract(this.npc.getEntity().getLocation().toVector()).normalize().multiply(0.2);
                final boolean liquidOrInLiquid = MinecraftBlockExaminer.isLiquidOrInLiquid(AStarNavigationStrategy.NPC_LOCATION.getBlock());
                if ((dY >= 1.0 && Math.sqrt(xzDistance) <= 0.4) || (dY >= 0.2 && liquidOrInLiquid)) {
                    dir.add(new Vector(0.0, 0.75, 0.0));
                }
                this.npc.getEntity().setVelocity(dir);
                Util.faceLocation(this.npc.getEntity(), dest);
            }
            this.plan.run(this.npc);
            return false;
        }
        this.plan.update(this.npc);
        if (this.plan.isComplete()) {
            return true;
        }
        this.vector = this.plan.getCurrentVector();
        return false;
    }
    
    static {
        ASTAR = AStarMachine.createWithDefaultStorage();
        NPC_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
    }
    
    public static class AStarPlanner
    {
        Location from;
        int iterations;
        NavigatorParameters params;
        Path plan;
        AStarMachine.AStarState state;
        Location to;
        
        public AStarPlanner(final NavigatorParameters params, final Location from, final Location to) {
            this.params = params;
            this.from = from;
            this.to = to;
            params.examiner(new BlockExaminer() {
                @Override
                public float getCost(final BlockSource source, final PathPoint point) {
                    final Vector pos = point.getVector();
                    final Material above = source.getMaterialAt(pos.setY(pos.getY() + 1.0));
                    return (params.avoidWater() && (MinecraftBlockExaminer.isLiquid(above) || MinecraftBlockExaminer.isLiquidOrInLiquid(pos.toLocation(source.getWorld()).getBlock()))) ? 1.0f : 0.0f;
                }
                
                @Override
                public PassableState isPassable(final BlockSource source, final PathPoint point) {
                    return PassableState.IGNORE;
                }
            });
            final VectorGoal goal = new VectorGoal(to, (float)params.pathDistanceMargin());
            this.state = AStarNavigationStrategy.ASTAR.getStateFor(goal, new VectorNode(goal, from, new NMSChunkBlockSource(from, params.range()), params.examiners()));
        }
        
        public CancelReason tick(final int iterationsPerTick, final int maxIterations) {
            if (this.plan != null) {
                return null;
            }
            final Path plan = AStarNavigationStrategy.ASTAR.run(this.state, iterationsPerTick);
            if (plan == null) {
                if (this.state.isEmpty()) {
                    return CancelReason.STUCK;
                }
                if (iterationsPerTick > 0 && maxIterations > 0) {
                    this.iterations += iterationsPerTick;
                    if (this.iterations > maxIterations) {
                        return CancelReason.STUCK;
                    }
                }
            }
            else {
                this.plan = plan;
                if (this.params.debug()) {
                    Util.sendBlockChanges(plan.getBlocks(this.to.getWorld()), Util.getFallbackMaterial("DANDELION", "YELLOW_FLOWER"));
                }
            }
            return null;
        }
    }
}
