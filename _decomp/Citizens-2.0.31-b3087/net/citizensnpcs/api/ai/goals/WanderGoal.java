// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.goals;

import java.util.Iterator;
import org.bukkit.World;
import net.citizensnpcs.api.ai.event.CancelReason;
import net.citizensnpcs.api.ai.tree.BehaviorStatus;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import java.util.Random;
import clib.phtree.PhTreeSolid;
import com.google.common.base.Supplier;
import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPC;
import java.util.function.Function;
import org.bukkit.event.Listener;
import net.citizensnpcs.api.ai.tree.BehaviorGoalAdapter;

public class WanderGoal extends BehaviorGoalAdapter implements Listener
{
    private int delay;
    private int delayedTicks;
    private final Function<NPC, Location> fallback;
    private boolean forceFinish;
    private int movingTicks;
    private final NPC npc;
    private boolean pathfind;
    private boolean paused;
    private Location target;
    private final Supplier<PhTreeSolid<Boolean>> tree;
    private Object worldguardRegion;
    private int xrange;
    private int yrange;
    private static final Location NPC_LOCATION;
    private static final Random RANDOM;
    
    private WanderGoal(final NPC npc, final boolean pathfind, final int xrange, final int yrange, final Supplier<PhTreeSolid<Boolean>> tree, final Function<NPC, Location> fallback, final Object worldguardRegion, final int delay) {
        this.npc = npc;
        this.pathfind = pathfind;
        this.worldguardRegion = worldguardRegion;
        this.xrange = xrange;
        this.yrange = yrange;
        this.tree = tree;
        this.fallback = fallback;
        this.delay = delay;
    }
    
    public Function<Block, Boolean> blockFilter() {
        return (Function<Block, Boolean>)(block -> {
            if ((MinecraftBlockExaminer.isLiquidOrInLiquid(block.getRelative(BlockFace.UP)) || MinecraftBlockExaminer.isLiquidOrInLiquid(block.getRelative(0, 2, 0))) && this.npc.getNavigator().getDefaultParameters().avoidWater()) {
                return Boolean.valueOf(false);
            }
            else {
                if (this.worldguardRegion != null) {
                    try {
                        if (!((ProtectedRegion)this.worldguardRegion).contains(BukkitAdapter.asBlockVector(block.getLocation()))) {
                            return Boolean.valueOf(false);
                        }
                    }
                    catch (final Throwable t) {
                        t.printStackTrace();
                    }
                }
                if (this.tree != null) {
                    final long[] pt = { block.getX(), block.getY(), block.getZ() };
                    if (this.tree.get() != null && !((PhTreeSolid)this.tree.get()).queryIntersect(pt, pt).hasNext()) {
                        return Boolean.valueOf(false);
                    }
                }
                return Boolean.valueOf(true);
            }
        });
    }
    
    private Location findRandomPosition() {
        final Location found = MinecraftBlockExaminer.findRandomValidLocation(this.npc.getStoredLocation(), this.pathfind ? this.xrange : 1, this.pathfind ? this.yrange : 1, this.blockFilter(), WanderGoal.RANDOM);
        if (found == null && this.fallback != null) {
            return this.fallback.apply(this.npc);
        }
        return found;
    }
    
    public void pause() {
        this.paused = true;
        if (this.target != null) {
            if (this.pathfind) {
                this.npc.getNavigator().cancelNavigation();
            }
            else {
                this.npc.setMoveDestination(null);
            }
        }
    }
    
    public void reset() {
        this.target = null;
        this.movingTicks = 0;
        this.delayedTicks = this.delay;
        this.forceFinish = false;
    }
    
    public BehaviorStatus run() {
        if (this.paused) {
            return BehaviorStatus.SUCCESS;
        }
        if (this.pathfind) {
            if (!this.npc.getNavigator().isNavigating() || this.forceFinish) {
                return BehaviorStatus.SUCCESS;
            }
        }
        else {
            if (this.npc.getEntity().getLocation(WanderGoal.NPC_LOCATION).distance(this.target) < 0.1) {
                return BehaviorStatus.SUCCESS;
            }
            this.npc.setMoveDestination(this.target);
            if (this.movingTicks-- <= 0) {
                this.npc.setMoveDestination(null);
                return BehaviorStatus.SUCCESS;
            }
        }
        return BehaviorStatus.RUNNING;
    }
    
    public void setDelay(final int delayTicks) {
        this.delay = delayTicks;
        this.delayedTicks = delayTicks;
    }
    
    public void setPathfind(final boolean pathfind) {
        this.pathfind = pathfind;
    }
    
    public void setWorldGuardRegion(final Object region) {
        this.worldguardRegion = region;
    }
    
    public void setXYRange(final int xrange, final int yrange) {
        this.xrange = xrange;
        this.yrange = yrange;
    }
    
    public boolean shouldExecute() {
        if (!this.npc.isSpawned() || this.npc.getNavigator().isNavigating() || this.paused) {
            return false;
        }
        if (this.delayedTicks-- > 0) {
            return false;
        }
        final Location dest = this.findRandomPosition();
        if (dest == null) {
            return false;
        }
        if (this.pathfind) {
            this.npc.getNavigator().setTarget(dest);
            this.npc.getNavigator().getLocalParameters().addSingleUseCallback(reason -> this.forceFinish = true);
        }
        else {
            final Random random = new Random();
            dest.setX(dest.getX() + random.nextDouble(0.5));
            dest.setZ(dest.getZ() + random.nextDouble(0.5));
            this.movingTicks = 20 + random.nextInt(20);
        }
        this.target = dest;
        return true;
    }
    
    public void unpause() {
        this.paused = false;
    }
    
    public static Builder builder(final NPC npc) {
        return new Builder(npc);
    }
    
    static {
        NPC_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        RANDOM = new Random();
    }
    
    public static class Builder
    {
        private int delay;
        private Function<NPC, Location> fallback;
        private final NPC npc;
        private boolean pathfind;
        private Supplier<PhTreeSolid<Boolean>> tree;
        private Object worldguardRegion;
        private int xrange;
        private int yrange;
        
        private Builder(final NPC npc) {
            this.delay = 10;
            this.pathfind = true;
            this.xrange = 10;
            this.yrange = 2;
            this.npc = npc;
            this.tree = null;
            this.fallback = null;
            this.worldguardRegion = null;
        }
        
        public WanderGoal build() {
            return new WanderGoal(this.npc, this.pathfind, this.xrange, this.yrange, this.tree, this.fallback, this.worldguardRegion, this.delay, null);
        }
        
        public Builder delay(final int delay) {
            this.delay = delay;
            return this;
        }
        
        public Builder fallback(final Function<NPC, Location> fallback) {
            this.fallback = fallback;
            return this;
        }
        
        public Builder pathfind(final boolean pathfind) {
            this.pathfind = pathfind;
            return this;
        }
        
        public Builder regionCentres(final Supplier<Iterable<Location>> supplier) {
            this.tree = (Supplier<PhTreeSolid<Boolean>>)(() -> {
                final PhTreeSolid<Boolean> tree = (PhTreeSolid<Boolean>)PhTreeSolid.create(3);
                for (final Location loc : (Iterable)supplier.get()) {
                    final long[] lower = { loc.getBlockX() - this.xrange, loc.getBlockY() - this.yrange, loc.getBlockZ() - this.xrange };
                    final long[] upper = { loc.getBlockX() + this.xrange, loc.getBlockY() + this.yrange, loc.getBlockZ() + this.xrange };
                    tree.put(lower, upper, (Object)true);
                }
                return tree;
            });
            return this;
        }
        
        public Builder tree(final Supplier<PhTreeSolid<Boolean>> supplier) {
            this.tree = supplier;
            return this;
        }
        
        public Builder worldguardRegion(final Object worldguardRegion) {
            this.worldguardRegion = worldguardRegion;
            return this;
        }
        
        public Builder xrange(final int xrange) {
            this.xrange = xrange;
            return this;
        }
        
        public Builder yrange(final int yrange) {
            this.yrange = yrange;
            return this;
        }
    }
}
