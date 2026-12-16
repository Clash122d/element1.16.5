// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.ai;

import org.bukkit.block.Block;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import org.bukkit.block.BlockFace;
import org.bukkit.World;
import org.bukkit.entity.LivingEntity;
import net.citizensnpcs.api.ai.TargetType;
import org.bukkit.util.Vector;
import net.citizensnpcs.api.util.BoundingBox;
import net.citizensnpcs.util.NMS;
import org.bukkit.Location;
import net.citizensnpcs.api.ai.AttackStrategy;
import net.citizensnpcs.api.ai.NavigatorParameters;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.ai.event.CancelReason;
import net.citizensnpcs.api.ai.EntityTarget;
import net.citizensnpcs.api.ai.PathStrategy;

public class MCTargetStrategy implements PathStrategy, EntityTarget
{
    private final boolean aggro;
    private int attackTicks;
    private CancelReason cancelReason;
    private final Entity handle;
    private final NPC npc;
    private final NavigatorParameters parameters;
    private final Entity target;
    private TargetNavigator targetNavigator;
    private int updateCounter;
    static final AttackStrategy DEFAULT_ATTACK_STRATEGY;
    private static final Location HANDLE_LOCATION;
    private static final Location TARGET_LOCATION;
    
    public MCTargetStrategy(final NPC npc, final Entity target, final boolean aggro, final NavigatorParameters params) {
        this.updateCounter = -1;
        this.npc = npc;
        this.parameters = params;
        this.handle = npc.getEntity();
        this.target = target;
        final TargetNavigator nms = NMS.getTargetNavigator(npc.getEntity(), target, params);
        this.targetNavigator = ((nms != null && !params.useNewPathfinder()) ? nms : new AStarTargeter());
        this.aggro = aggro;
    }
    
    private boolean canAttack() {
        final BoundingBox handleBB = NMS.getBoundingBox(this.handle);
        final BoundingBox targetBB = NMS.getBoundingBox(this.target);
        return this.attackTicks <= 0 && handleBB.maxY > targetBB.minY && handleBB.minY < targetBB.maxY && this.closeEnough(this.distance()) && this.hasLineOfSight();
    }
    
    @Override
    public void clearCancelReason() {
        this.cancelReason = null;
    }
    
    private boolean closeEnough(final double distance) {
        return distance <= this.parameters.attackRange();
    }
    
    private double distance() {
        return this.handle.getLocation(MCTargetStrategy.HANDLE_LOCATION).distance(this.target.getLocation(MCTargetStrategy.TARGET_LOCATION));
    }
    
    @Override
    public CancelReason getCancelReason() {
        return this.cancelReason;
    }
    
    @Override
    public Location getCurrentDestination() {
        return this.targetNavigator.getCurrentDestination();
    }
    
    @Override
    public Iterable<Vector> getPath() {
        return this.targetNavigator.getPath();
    }
    
    @Override
    public Entity getTarget() {
        return this.target;
    }
    
    @Override
    public Location getTargetAsLocation() {
        return this.getTarget().getLocation();
    }
    
    @Override
    public TargetType getTargetType() {
        return TargetType.ENTITY;
    }
    
    private boolean hasLineOfSight() {
        return ((LivingEntity)this.handle).hasLineOfSight(this.target);
    }
    
    @Override
    public boolean isAggressive() {
        return this.aggro;
    }
    
    @Override
    public void stop() {
        this.targetNavigator.stop();
    }
    
    @Override
    public String toString() {
        return "MCTargetStrategy [target=" + this.target + "]";
    }
    
    @Override
    public boolean update() {
        if (this.target == null || !this.target.isValid()) {
            this.cancelReason = CancelReason.TARGET_DIED;
            return true;
        }
        if (this.target.getWorld() != this.handle.getWorld()) {
            this.cancelReason = CancelReason.TARGET_MOVED_WORLD;
            return true;
        }
        if (this.cancelReason != null) {
            return true;
        }
        if (this.parameters.straightLineTargetingDistance() > 0.0f && !(this.targetNavigator instanceof StraightLineTargeter)) {
            this.targetNavigator = new StraightLineTargeter(this.targetNavigator);
        }
        if (!this.aggro && this.distance() <= this.parameters.distanceMargin()) {
            this.stop();
            return false;
        }
        if (this.updateCounter == -1 || this.updateCounter++ > this.parameters.updatePathRate()) {
            this.targetNavigator.setPath();
            this.updateCounter = 0;
        }
        this.targetNavigator.update();
        NMS.look(this.handle, this.target);
        if (this.aggro && this.canAttack()) {
            final AttackStrategy strategy = this.parameters.attackStrategy();
            if (strategy == null || !strategy.handle((LivingEntity)this.handle, (LivingEntity)this.getTarget())) {
                if (strategy != this.parameters.defaultAttackStrategy()) {
                    this.parameters.defaultAttackStrategy().handle((LivingEntity)this.handle, (LivingEntity)this.getTarget());
                }
            }
            this.attackTicks = this.parameters.attackDelayTicks();
        }
        if (this.attackTicks > 0) {
            --this.attackTicks;
        }
        return false;
    }
    
    static {
        DEFAULT_ATTACK_STRATEGY = new AttackStrategy() {
            @Override
            public boolean handle(final LivingEntity attacker, final LivingEntity bukkitTarget) {
                NMS.attack(attacker, bukkitTarget);
                return false;
            }
        };
        HANDLE_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        TARGET_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
    }
    
    private class AStarTargeter implements TargetNavigator
    {
        private int failureTimes;
        private PathStrategy strategy;
        
        private AStarTargeter() {
            this.failureTimes = 0;
        }
        
        @Override
        public Location getCurrentDestination() {
            if (this.strategy == null) {
                return null;
            }
            return this.strategy.getCurrentDestination();
        }
        
        @Override
        public Iterable<Vector> getPath() {
            return this.strategy.getPath();
        }
        
        @Override
        public void setPath() {
            this.setStrategy();
            this.strategy.update();
            final CancelReason subReason = this.strategy.getCancelReason();
            if (subReason == CancelReason.STUCK) {
                if (this.failureTimes++ > 10) {
                    MCTargetStrategy.this.cancelReason = this.strategy.getCancelReason();
                }
            }
            else {
                this.failureTimes = 0;
                MCTargetStrategy.this.cancelReason = this.strategy.getCancelReason();
            }
        }
        
        private void setStrategy() {
            Location location = MCTargetStrategy.this.parameters.entityTargetLocationMapper().apply(MCTargetStrategy.this.target);
            if (location == null) {
                throw new IllegalStateException("mapper should not return null");
            }
            if (!MCTargetStrategy.this.npc.isFlyable()) {
                Block block = location.getBlock();
                while (!MinecraftBlockExaminer.canStandOn(block.getRelative(BlockFace.DOWN))) {
                    block = block.getRelative(BlockFace.DOWN);
                    if (block.getY() <= 0) {
                        block = location.getBlock();
                        break;
                    }
                }
                location = block.getLocation();
            }
            this.strategy = (MCTargetStrategy.this.npc.isFlyable() ? new FlyingAStarNavigationStrategy(MCTargetStrategy.this.npc, location, MCTargetStrategy.this.parameters) : new AStarNavigationStrategy(MCTargetStrategy.this.npc, location, MCTargetStrategy.this.parameters));
        }
        
        @Override
        public void stop() {
            if (this.strategy != null) {
                this.strategy.stop();
            }
        }
        
        @Override
        public void update() {
            this.strategy.update();
        }
    }
    
    private class StraightLineTargeter implements TargetNavigator
    {
        private PathStrategy active;
        private final TargetNavigator fallback;
        
        public StraightLineTargeter(final TargetNavigator navigator) {
            this.fallback = navigator;
        }
        
        @Override
        public Location getCurrentDestination() {
            if (this.active == null) {
                return null;
            }
            return this.active.getCurrentDestination();
        }
        
        @Override
        public Iterable<Vector> getPath() {
            if (this.active != null) {
                return this.active.getPath();
            }
            return this.fallback.getPath();
        }
        
        @Override
        public void setPath() {
            final Location location = MCTargetStrategy.this.parameters.entityTargetLocationMapper().apply(MCTargetStrategy.this.target);
            if (location == null) {
                throw new IllegalStateException("mapper should not return null");
            }
            if (MCTargetStrategy.this.parameters.straightLineTargetingDistance() > 0.0f) {
                final double distance = MCTargetStrategy.this.npc.getStoredLocation().distance(location);
                if (distance < MCTargetStrategy.this.parameters.straightLineTargetingDistance()) {
                    if (this.active == null) {
                        this.active = new StraightLineNavigationStrategy(MCTargetStrategy.this.npc, MCTargetStrategy.this.target, MCTargetStrategy.this.parameters);
                    }
                    return;
                }
            }
            this.active = null;
            this.fallback.setPath();
        }
        
        @Override
        public void stop() {
            if (this.active != null) {
                this.active.stop();
            }
            this.fallback.stop();
        }
        
        @Override
        public void update() {
            if (this.active != null) {
                this.active.update();
            }
            else {
                this.fallback.update();
            }
        }
    }
    
    public interface TargetNavigator
    {
        Location getCurrentDestination();
        
        Iterable<Vector> getPath();
        
        void setPath();
        
        void stop();
        
        void update();
    }
}
