// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import org.bukkit.World;
import java.util.Arrays;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import java.util.function.Function;
import net.citizensnpcs.api.astar.pathfinder.BlockExaminer;
import net.citizensnpcs.api.ai.event.NavigatorCallback;
import java.util.List;

public class NavigatorParameters implements Cloneable
{
    private int attackDelayTicks;
    private double attackRange;
    private AttackStrategy attackStrategy;
    private boolean avoidWater;
    private float baseSpeed;
    private List<NavigatorCallback> callbacks;
    private boolean debug;
    private AttackStrategy defaultStrategy;
    private double destinationTeleportMargin;
    private double distanceMargin;
    private List<BlockExaminer> examiners;
    private Function<Navigator, Location> lookAtFunction;
    private Function<Entity, Location> mapper;
    private double pathDistanceMargin;
    private float range;
    private List<Runnable> runCallbacks;
    private float speedModifier;
    private int stationaryTicks;
    private float straightLineTargetingDistance;
    private StuckAction stuckAction;
    private int updatePathRate;
    private boolean useNewPathfinder;
    private static final Function<Entity, Location> DEFAULT_MAPPER;
    
    public NavigatorParameters() {
        this.attackDelayTicks = 20;
        this.baseSpeed = 1.0f;
        this.callbacks = Lists.newArrayList();
        this.destinationTeleportMargin = -1.0;
        this.distanceMargin = 2.0;
        this.examiners = Lists.newArrayList();
        this.pathDistanceMargin = 1.0;
        this.runCallbacks = Lists.newArrayList();
        this.speedModifier = 1.0f;
        this.stationaryTicks = -1;
    }
    
    public NavigatorParameters addRunCallback(final Runnable callback) {
        this.runCallbacks.add(callback);
        return this;
    }
    
    public NavigatorParameters addSingleUseCallback(final NavigatorCallback callback) {
        this.callbacks.add(callback);
        return this;
    }
    
    public int attackDelayTicks() {
        return this.attackDelayTicks;
    }
    
    public NavigatorParameters attackDelayTicks(final int ticks) {
        this.attackDelayTicks = ticks;
        return this;
    }
    
    public double attackRange() {
        return this.attackRange;
    }
    
    public NavigatorParameters attackRange(final double range) {
        this.attackRange = range;
        return this;
    }
    
    public AttackStrategy attackStrategy() {
        return (this.attackStrategy == null) ? this.defaultStrategy : this.attackStrategy;
    }
    
    public void attackStrategy(final AttackStrategy strategy) {
        this.attackStrategy = strategy;
    }
    
    public boolean avoidWater() {
        return this.avoidWater;
    }
    
    public NavigatorParameters avoidWater(final boolean avoidWater) {
        this.avoidWater = avoidWater;
        return this;
    }
    
    public float baseSpeed() {
        return this.baseSpeed;
    }
    
    public NavigatorParameters baseSpeed(final float speed) {
        this.baseSpeed = speed;
        return this;
    }
    
    public Iterable<NavigatorCallback> callbacks() {
        return this.callbacks;
    }
    
    public NavigatorParameters clearExaminers() {
        this.examiners.clear();
        return this;
    }
    
    public NavigatorParameters clone() {
        try {
            final NavigatorParameters clone = (NavigatorParameters)super.clone();
            if (this.callbacks instanceof ArrayList) {
                clone.callbacks = (List)((ArrayList)this.callbacks).clone();
            }
            if (this.examiners instanceof ArrayList) {
                clone.examiners = (List)((ArrayList)this.examiners).clone();
            }
            if (this.runCallbacks instanceof ArrayList) {
                clone.runCallbacks = (List)((ArrayList)this.runCallbacks).clone();
            }
            return clone;
        }
        catch (final CloneNotSupportedException e) {
            return null;
        }
    }
    
    public boolean debug() {
        return this.debug;
    }
    
    public NavigatorParameters debug(final boolean debug) {
        this.debug = debug;
        return this;
    }
    
    public AttackStrategy defaultAttackStrategy() {
        return this.defaultStrategy;
    }
    
    public NavigatorParameters defaultAttackStrategy(final AttackStrategy defaultStrategy) {
        this.defaultStrategy = defaultStrategy;
        return this;
    }
    
    public double destinationTeleportMargin() {
        return this.destinationTeleportMargin;
    }
    
    public NavigatorParameters destinationTeleportMargin(final double margin) {
        this.destinationTeleportMargin = margin;
        return this;
    }
    
    public double distanceMargin() {
        return this.distanceMargin;
    }
    
    public NavigatorParameters distanceMargin(final double newMargin) {
        this.distanceMargin = newMargin;
        return this;
    }
    
    public Function<Entity, Location> entityTargetLocationMapper() {
        return (this.mapper != null) ? this.mapper : NavigatorParameters.DEFAULT_MAPPER;
    }
    
    public NavigatorParameters entityTargetLocationMapper(final Function<Entity, Location> mapper) {
        this.mapper = mapper;
        return this;
    }
    
    public NavigatorParameters examiner(final BlockExaminer examiner) {
        this.examiners.add(examiner);
        return this;
    }
    
    public BlockExaminer[] examiners() {
        return this.examiners.toArray(new BlockExaminer[this.examiners.size()]);
    }
    
    public boolean hasExaminer(final Class<? extends BlockExaminer> clazz) {
        return Arrays.asList(this.examiners).stream().anyMatch(e -> clazz.isAssignableFrom(e.getClass()));
    }
    
    public Function<Navigator, Location> lookAtFunction() {
        return this.lookAtFunction;
    }
    
    public NavigatorParameters lookAtFunction(final Function<Navigator, Location> lookAt) {
        this.lookAtFunction = lookAt;
        return this;
    }
    
    public float modifiedSpeed(final float toModify) {
        return toModify * this.speedModifier();
    }
    
    public double pathDistanceMargin() {
        return this.pathDistanceMargin;
    }
    
    public NavigatorParameters pathDistanceMargin(final double distance) {
        this.pathDistanceMargin = distance;
        return this;
    }
    
    public float range() {
        return this.range;
    }
    
    public NavigatorParameters range(final float range) {
        this.range = range;
        return this;
    }
    
    public NavigatorParameters removeRunCallback(final Runnable runnable) {
        this.runCallbacks.remove(runnable);
        return this;
    }
    
    public void run() {
        for (int i = 0; i < this.runCallbacks.size(); ++i) {
            this.runCallbacks.get(i).run();
        }
    }
    
    public float speed() {
        return this.modifiedSpeed(this.baseSpeed);
    }
    
    @Deprecated
    public NavigatorParameters speed(final float speed) {
        this.baseSpeed = speed;
        return this;
    }
    
    public float speedModifier() {
        return this.speedModifier;
    }
    
    public NavigatorParameters speedModifier(final float percent) {
        this.speedModifier = percent;
        return this;
    }
    
    public int stationaryTicks() {
        return this.stationaryTicks;
    }
    
    public NavigatorParameters stationaryTicks(final int ticks) {
        this.stationaryTicks = ticks;
        return this;
    }
    
    public float straightLineTargetingDistance() {
        return this.straightLineTargetingDistance;
    }
    
    public NavigatorParameters straightLineTargetingDistance(final float distance) {
        this.straightLineTargetingDistance = distance;
        return this;
    }
    
    public StuckAction stuckAction() {
        return this.stuckAction;
    }
    
    public NavigatorParameters stuckAction(final StuckAction action) {
        this.stuckAction = action;
        return this;
    }
    
    public int updatePathRate() {
        return this.updatePathRate;
    }
    
    public NavigatorParameters updatePathRate(final int rate) {
        this.updatePathRate = rate;
        return this;
    }
    
    public boolean useNewPathfinder() {
        return this.useNewPathfinder;
    }
    
    public NavigatorParameters useNewPathfinder(final boolean use) {
        this.useNewPathfinder = use;
        return this;
    }
    
    static {
        DEFAULT_MAPPER = new Function<Entity, Location>() {
            Location location = new Location((World)null, 0.0, 0.0, 0.0);
            
            @Override
            public Location apply(final Entity input) {
                return input.getLocation(this.location);
            }
        };
    }
}
