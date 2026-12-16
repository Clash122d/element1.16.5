// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.ai;

import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.util.PlayerAnimation;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import org.bukkit.Effect;
import net.citizensnpcs.api.astar.Agent;
import net.citizensnpcs.Settings;
import org.bukkit.Material;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.ai.event.CancelReason;
import net.citizensnpcs.api.astar.AStarGoal;
import net.citizensnpcs.api.astar.pathfinder.BlockSource;
import net.citizensnpcs.api.astar.pathfinder.VectorGoal;
import net.citizensnpcs.api.astar.pathfinder.BlockExaminer;
import net.citizensnpcs.api.astar.pathfinder.FlyingBlockExaminer;
import java.util.List;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.ai.TargetType;
import net.citizensnpcs.api.astar.pathfinder.VectorNode;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import net.citizensnpcs.api.astar.AStarMachine;
import net.citizensnpcs.api.astar.pathfinder.Path;
import net.citizensnpcs.api.ai.NavigatorParameters;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.ai.AbstractPathStrategy;

public class FlyingAStarNavigationStrategy extends AbstractPathStrategy
{
    private int iterations;
    private final NPC npc;
    private final NavigatorParameters parameters;
    private Path plan;
    private boolean planned;
    private AStarMachine.AStarState state;
    private final Location target;
    private Vector vector;
    private static final AStarMachine<VectorNode, Path> ASTAR;
    private static final Location NPC_LOCATION;
    
    public FlyingAStarNavigationStrategy(final NPC npc, final Iterable<Vector> path, final NavigatorParameters params) {
        super(TargetType.LOCATION);
        final List<Vector> list = Lists.newArrayList((Iterable)path);
        this.target = list.get(list.size() - 1).toLocation(npc.getStoredLocation().getWorld());
        this.parameters = params;
        this.npc = npc;
        this.setPlan(new Path(list));
    }
    
    public FlyingAStarNavigationStrategy(final NPC npc, final Location dest, final NavigatorParameters params) {
        super(TargetType.LOCATION);
        this.target = dest;
        this.parameters = params;
        this.npc = npc;
    }
    
    @Override
    public Location getCurrentDestination() {
        return (this.vector != null) ? this.vector.toLocation(this.npc.getEntity().getWorld()) : this.target.clone();
    }
    
    @Override
    public Iterable<Vector> getPath() {
        return (this.plan == null) ? null : this.plan.getPath();
    }
    
    @Override
    public Location getTargetAsLocation() {
        return this.target;
    }
    
    private void initialisePathfinder() {
        boolean found = false;
        for (final BlockExaminer examiner : this.parameters.examiners()) {
            if (examiner instanceof FlyingBlockExaminer) {
                found = true;
                break;
            }
        }
        if (!found) {
            this.parameters.examiner(new FlyingBlockExaminer());
        }
        final Location location = this.npc.getEntity().getLocation();
        final VectorGoal goal = new VectorGoal(this.target, (float)this.parameters.pathDistanceMargin());
        this.state = FlyingAStarNavigationStrategy.ASTAR.getStateFor(goal, new VectorNode(goal, location, new NMSChunkBlockSource(location, this.parameters.range()), this.parameters.examiners()));
    }
    
    public void setPlan(final Path path) {
        this.plan = path;
        if (this.plan == null || this.plan.isComplete()) {
            this.setCancelReason(CancelReason.STUCK);
        }
        else {
            this.vector = this.plan.getCurrentVector();
            if (this.parameters.debug()) {
                Util.sendBlockChanges(this.plan.getBlocks(this.npc.getEntity().getWorld()), Util.getFallbackMaterial("DANDELION", "YELLOW_FLOWER"));
            }
        }
        this.planned = true;
    }
    
    @Override
    public void stop() {
        if (this.plan != null && this.parameters.debug()) {
            Util.sendBlockChanges(this.plan.getBlocks(this.npc.getEntity().getWorld()), null);
        }
        this.plan = null;
    }
    
    @Override
    public boolean update() {
        if (!this.planned) {
            if (this.state == null) {
                this.initialisePathfinder();
            }
            final int maxIterations = Settings.Setting.MAXIMUM_ASTAR_ITERATIONS.asInt();
            final int iterationsPerTick = Settings.Setting.ASTAR_ITERATIONS_PER_TICK.asInt();
            final Path plan = FlyingAStarNavigationStrategy.ASTAR.run(this.state, iterationsPerTick);
            if (plan == null) {
                if (this.state.isEmpty()) {
                    this.setCancelReason(CancelReason.STUCK);
                }
                if (iterationsPerTick > 0 && maxIterations > 0) {
                    this.iterations += iterationsPerTick;
                    if (this.iterations > maxIterations) {
                        this.setCancelReason(CancelReason.STUCK);
                    }
                }
            }
            else {
                this.setPlan(plan);
            }
        }
        if (this.getCancelReason() != null || this.plan == null || this.plan.isComplete()) {
            return true;
        }
        final Location current = this.npc.getEntity().getLocation(FlyingAStarNavigationStrategy.NPC_LOCATION);
        if (current.toVector().distance(this.vector) <= this.parameters.distanceMargin()) {
            this.plan.update(this.npc);
            if (this.plan.isComplete()) {
                return true;
            }
            this.vector = this.plan.getCurrentVector();
        }
        if (this.parameters.debug()) {
            this.npc.getEntity().getWorld().playEffect(this.vector.toLocation(this.npc.getEntity().getWorld()), Effect.ENDER_SIGNAL, 0);
        }
        if (this.npc.getEntity().getType() == EntityType.PLAYER) {
            final ItemStack stack = ((Player)this.npc.getEntity()).getInventory().getChestplate();
            try {
                if (stack != null && stack.getType() == Material.ELYTRA && !MinecraftBlockExaminer.canStandOn(current.getBlock().getRelative(BlockFace.DOWN))) {
                    PlayerAnimation.START_ELYTRA.play((Player)this.npc.getEntity());
                }
            }
            catch (final Exception ex) {}
        }
        final Vector centeredDest = new Vector(this.vector.getX() + 0.5, this.vector.getY() + 0.1, this.vector.getZ() + 0.5);
        final double d0 = centeredDest.getX() - current.getX();
        final double d2 = centeredDest.getY() - current.getY();
        final double d3 = centeredDest.getZ() - current.getZ();
        final Vector velocity = this.npc.getEntity().getVelocity();
        double motX = velocity.getX();
        double motY = velocity.getY();
        double motZ = velocity.getZ();
        motX += (Math.signum(d0) * 0.5 - motX) * 0.1;
        motY += (Math.signum(d2) - motY) * 0.1;
        motZ += (Math.signum(d3) * 0.5 - motZ) * 0.1;
        velocity.setX(motX).setY(motY).setZ(motZ).multiply(this.parameters.speed());
        this.npc.getEntity().setVelocity(velocity);
        final float targetYaw = (float)Math.toDegrees(Math.atan2(motZ, motX)) - 90.0f;
        float normalisedTargetYaw = (targetYaw - current.getYaw()) % 360.0f;
        if (normalisedTargetYaw >= 180.0f) {
            normalisedTargetYaw -= 360.0f;
        }
        if (normalisedTargetYaw < -180.0f) {
            normalisedTargetYaw += 360.0f;
        }
        if (this.npc.getEntity().getType() != EntityType.ENDER_DRAGON) {
            NMS.setVerticalMovement(this.npc.getEntity(), 0.5);
            Util.faceLocation(this.npc.getEntity(), centeredDest.toLocation(this.npc.getEntity().getWorld()));
        }
        this.plan.run(this.npc);
        return false;
    }
    
    static {
        ASTAR = AStarMachine.createWithDefaultStorage();
        NPC_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
    }
}
