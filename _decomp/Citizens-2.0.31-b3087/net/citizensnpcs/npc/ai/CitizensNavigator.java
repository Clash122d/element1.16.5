// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.ai;

import org.bukkit.World;
import org.bukkit.entity.Player;
import net.citizensnpcs.util.ChunkCoord;
import net.citizensnpcs.api.util.SpigotUtil;
import net.citizensnpcs.api.ai.event.NavigationBeginEvent;
import net.citizensnpcs.api.ai.event.NavigationReplaceEvent;
import net.citizensnpcs.api.astar.pathfinder.DoorExaminer;
import java.util.List;
import java.util.Iterator;
import net.citizensnpcs.api.ai.event.NavigationCancelEvent;
import net.citizensnpcs.api.ai.event.NavigationStuckEvent;
import net.citizensnpcs.api.ai.event.NavigatorCallback;
import java.util.ArrayList;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.entity.LivingEntity;
import com.google.common.collect.Iterables;
import org.bukkit.util.Vector;
import java.util.function.Function;
import org.bukkit.entity.Entity;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.ai.event.NavigationCompleteEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.ai.TargetType;
import net.citizensnpcs.api.ai.EntityTarget;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.ai.event.CancelReason;
import net.citizensnpcs.api.astar.pathfinder.SwimmingExaminer;
import net.citizensnpcs.api.astar.pathfinder.BlockExaminer;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import net.citizensnpcs.api.ai.StuckAction;
import net.citizensnpcs.api.ai.TeleportStuckAction;
import net.citizensnpcs.Settings;
import net.citizensnpcs.trait.RotationTrait;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.ai.PathStrategy;
import net.citizensnpcs.api.ai.NavigatorParameters;
import org.bukkit.Location;
import net.citizensnpcs.api.ai.Navigator;

public class CitizensNavigator implements Navigator, Runnable
{
    private Location activeTicket;
    private final NavigatorParameters defaultParams;
    private PathStrategy executing;
    private int lastX;
    private int lastY;
    private int lastZ;
    private NavigatorParameters localParams;
    private final NPC npc;
    private boolean paused;
    private RotationTrait.PacketRotationSession session;
    private int stationaryTicks;
    private static final Location STATIONARY_LOCATION;
    private static boolean SUPPORT_CHUNK_TICKETS;
    private static int UNINITIALISED_SPEED;
    
    public CitizensNavigator(final NPC npc) {
        this.defaultParams = new NavigatorParameters().baseSpeed((float)CitizensNavigator.UNINITIALISED_SPEED).range(Settings.Setting.DEFAULT_PATHFINDING_RANGE.asFloat()).debug(Settings.Setting.DEBUG_PATHFINDING.asBoolean()).defaultAttackStrategy(MCTargetStrategy.DEFAULT_ATTACK_STRATEGY).attackRange(Settings.Setting.NPC_ATTACK_DISTANCE.asDouble()).updatePathRate(Settings.Setting.DEFAULT_PATHFINDER_UPDATE_PATH_RATE.asTicks()).distanceMargin(Settings.Setting.DEFAULT_DISTANCE_MARGIN.asDouble()).pathDistanceMargin(Settings.Setting.DEFAULT_PATH_DISTANCE_MARGIN.asDouble()).stationaryTicks(Settings.Setting.DEFAULT_STATIONARY_DURATION.asTicks()).stuckAction(TeleportStuckAction.INSTANCE).examiner(new MinecraftBlockExaminer()).useNewPathfinder(Settings.Setting.USE_NEW_PATHFINDER.asBoolean()).straightLineTargetingDistance(Settings.Setting.DEFAULT_STRAIGHT_LINE_TARGETING_DISTANCE.asFloat()).destinationTeleportMargin(Settings.Setting.DEFAULT_DESTINATION_TELEPORT_MARGIN.asDouble());
        this.localParams = this.defaultParams;
        this.npc = npc;
        if (npc.data().get(NPC.Metadata.DISABLE_DEFAULT_STUCK_ACTION, !Settings.Setting.DEFAULT_STUCK_ACTION.asString().contains("teleport"))) {
            this.defaultParams.stuckAction(null);
        }
        this.defaultParams.examiner(new SwimmingExaminer(npc));
    }
    
    @Override
    public void cancelNavigation() {
        this.stopNavigating(CancelReason.PLUGIN);
    }
    
    @Override
    public void cancelNavigation(final CancelReason reason) {
        this.stopNavigating(reason);
    }
    
    @Override
    public boolean canNavigateTo(final Location dest) {
        return this.canNavigateTo(dest, this.defaultParams.clone());
    }
    
    @Override
    public boolean canNavigateTo(final Location dest, final NavigatorParameters params) {
        if (this.defaultParams.useNewPathfinder()) {
            final AStarNavigationStrategy.AStarPlanner planner = new AStarNavigationStrategy.AStarPlanner(params, this.npc.getStoredLocation(), dest);
            planner.tick(Settings.Setting.MAXIMUM_ASTAR_ITERATIONS.asInt(), Settings.Setting.MAXIMUM_ASTAR_ITERATIONS.asInt());
            return planner.plan != null;
        }
        final MCNavigationStrategy.MCNavigator nav = NMS.getTargetNavigator(this.npc.getEntity(), dest, params);
        return nav.getCancelReason() == null;
    }
    
    @Override
    public NavigatorParameters getDefaultParameters() {
        return this.defaultParams;
    }
    
    @Override
    public EntityTarget getEntityTarget() {
        return (this.executing instanceof EntityTarget) ? this.executing : null;
    }
    
    @Override
    public NavigatorParameters getLocalParameters() {
        if (!this.isNavigating()) {
            return this.defaultParams;
        }
        return this.localParams;
    }
    
    @Override
    public NPC getNPC() {
        return this.npc;
    }
    
    @Override
    public PathStrategy getPathStrategy() {
        return this.executing;
    }
    
    @Override
    public Location getTargetAsLocation() {
        return this.isNavigating() ? this.executing.getTargetAsLocation() : null;
    }
    
    @Override
    public TargetType getTargetType() {
        return this.isNavigating() ? this.executing.getTargetType() : null;
    }
    
    @Override
    public boolean isNavigating() {
        return this.executing != null && !this.isPaused();
    }
    
    @Override
    public boolean isPaused() {
        return this.paused;
    }
    
    public void load(final DataKey root) {
        if (root.keyExists("pathfindingrange")) {
            this.defaultParams.range((float)root.getDouble("pathfindingrange"));
        }
        if (root.keyExists("stationaryticks")) {
            this.defaultParams.stationaryTicks(root.getInt("stationaryticks"));
        }
        if (root.keyExists("distancemargin")) {
            this.defaultParams.distanceMargin(root.getDouble("distancemargin"));
        }
        if (root.keyExists("destinationteleportmargin")) {
            this.defaultParams.destinationTeleportMargin(root.getDouble("destinationteleportmargin"));
        }
        if (root.keyExists("updatepathrate")) {
            this.defaultParams.updatePathRate(root.getInt("updatepathrate"));
        }
        this.defaultParams.speedModifier((float)root.getDouble("speedmodifier", 1.0));
        this.defaultParams.avoidWater(root.getBoolean("avoidwater"));
        if (!root.getBoolean("usedefaultstuckaction") && this.defaultParams.stuckAction() == TeleportStuckAction.INSTANCE) {
            this.defaultParams.stuckAction(null);
        }
    }
    
    public void onDespawn() {
        this.stopNavigating(CancelReason.NPC_DESPAWNED);
    }
    
    public void onSpawn() {
        if (this.defaultParams.baseSpeed() == CitizensNavigator.UNINITIALISED_SPEED) {
            this.defaultParams.baseSpeed(NMS.getSpeedFor(this.npc));
        }
        this.updatePathfindingRange();
    }
    
    @Override
    public void run() {
        this.updateMountedStatus();
        if (!this.isNavigating() || !this.npc.isSpawned() || this.isPaused()) {
            return;
        }
        final Location npcLoc = this.npc.getStoredLocation();
        final Location targetLoc = this.getTargetAsLocation();
        if (!npcLoc.getWorld().equals(targetLoc.getWorld()) || this.localParams.range() < npcLoc.distance(targetLoc)) {
            this.stopNavigating(CancelReason.STUCK);
            return;
        }
        if (this.updateStationaryStatus()) {
            return;
        }
        this.updatePathfindingRange();
        boolean finished = this.executing.update();
        if (!finished) {
            this.localParams.run();
        }
        if (this.localParams.lookAtFunction() != null) {
            if (this.session == null) {
                final RotationTrait trait = this.npc.getOrAddTrait(RotationTrait.class);
                this.session = trait.createPacketSession(trait.getGlobalParameters().clone().filter(p -> true).persist(true));
            }
            this.session.getSession().rotateToFace(this.localParams.lookAtFunction().apply(this));
        }
        if (this.localParams.destinationTeleportMargin() > 0.0 && npcLoc.distance(targetLoc) <= this.localParams.destinationTeleportMargin()) {
            this.npc.teleport(targetLoc, PlayerTeleportEvent.TeleportCause.PLUGIN);
            finished = true;
        }
        if (!finished) {
            return;
        }
        if (this.executing.getCancelReason() != null) {
            this.stopNavigating(this.executing.getCancelReason());
        }
        else {
            final NavigationCompleteEvent event = new NavigationCompleteEvent(this);
            final PathStrategy old = this.executing;
            Bukkit.getPluginManager().callEvent((Event)event);
            if (old == this.executing) {
                this.stopNavigating(null);
            }
        }
    }
    
    public void save(final DataKey root) {
        if (this.defaultParams.range() != Settings.Setting.DEFAULT_PATHFINDING_RANGE.asFloat()) {
            root.setDouble("pathfindingrange", this.defaultParams.range());
        }
        else {
            root.removeKey("pathfindingrange");
        }
        if (this.defaultParams.stationaryTicks() != Settings.Setting.DEFAULT_STATIONARY_DURATION.asTicks()) {
            root.setInt("stationaryticks", this.defaultParams.stationaryTicks());
        }
        else {
            root.removeKey("stationaryticks");
        }
        if (this.defaultParams.destinationTeleportMargin() != Settings.Setting.DEFAULT_DESTINATION_TELEPORT_MARGIN.asDouble()) {
            root.setDouble("destinationteleportmargin", this.defaultParams.destinationTeleportMargin());
        }
        else {
            root.removeKey("destinationteleportmargin");
        }
        if (this.defaultParams.distanceMargin() != Settings.Setting.DEFAULT_DISTANCE_MARGIN.asDouble()) {
            root.setDouble("distancemargin", this.defaultParams.distanceMargin());
        }
        else {
            root.removeKey("distancemargin");
        }
        if (this.defaultParams.updatePathRate() != Settings.Setting.DEFAULT_PATHFINDER_UPDATE_PATH_RATE.asTicks()) {
            root.setInt("updatepathrate", this.defaultParams.updatePathRate());
        }
        else {
            root.removeKey("updatepathrate");
        }
        if (this.defaultParams.useNewPathfinder() != Settings.Setting.USE_NEW_PATHFINDER.asBoolean()) {
            root.setBoolean("usenewpathfinder", this.defaultParams.useNewPathfinder());
        }
        else {
            root.removeKey("usenewpathfinder");
        }
        root.setDouble("speedmodifier", this.defaultParams.speedModifier());
        root.setBoolean("avoidwater", this.defaultParams.avoidWater());
        root.setBoolean("usedefaultstuckaction", this.defaultParams.stuckAction() == TeleportStuckAction.INSTANCE);
    }
    
    @Override
    public void setPaused(final boolean paused) {
        if (paused && this.isNavigating()) {
            NMS.cancelMoveDestination(this.npc.getEntity());
        }
        this.paused = paused;
    }
    
    @Override
    public void setStraightLineTarget(final Entity target, final boolean aggressive) {
        if (!this.npc.isSpawned()) {
            throw new IllegalStateException("npc is not spawned");
        }
        if (target == null) {
            this.cancelNavigation();
            return;
        }
        this.setTarget(params -> {
            params.straightLineTargetingDistance(100000.0f);
            return new MCTargetStrategy(this.npc, target, aggressive, params);
        });
    }
    
    @Override
    public void setStraightLineTarget(final Location target) {
        if (!this.npc.isSpawned()) {
            throw new IllegalStateException("npc is not spawned");
        }
        if (target == null) {
            this.cancelNavigation();
            return;
        }
        this.setTarget(params -> new StraightLineNavigationStrategy(this.npc, target.clone(), params));
    }
    
    @Override
    public void setTarget(final Entity target, final boolean aggressive) {
        if (!this.npc.isSpawned()) {
            throw new IllegalStateException("npc is not spawned");
        }
        if (target == null) {
            this.cancelNavigation();
            return;
        }
        this.setTarget(params -> new MCTargetStrategy(this.npc, target, aggressive, params));
    }
    
    @Override
    public void setTarget(final Function<NavigatorParameters, PathStrategy> strategy) {
        if (!this.npc.isSpawned()) {
            throw new IllegalStateException("npc is not spawned");
        }
        this.switchParams();
        this.switchStrategyTo(strategy.apply(this.localParams));
    }
    
    @Override
    public void setTarget(final Iterable<Vector> path) {
        if (!this.npc.isSpawned()) {
            throw new IllegalStateException("npc is not spawned");
        }
        if (path == null || Iterables.size((Iterable)path) == 0) {
            this.cancelNavigation();
            return;
        }
        this.setTarget(params -> {
            if (this.npc.isFlyable()) {
                return (MCNavigationStrategy)new FlyingAStarNavigationStrategy(this.npc, path, params);
            }
            else if (params.useNewPathfinder() || !(this.npc.getEntity() instanceof LivingEntity)) {
                return (MCNavigationStrategy)new AStarNavigationStrategy(this.npc, path, params);
            }
            else {
                return new MCNavigationStrategy(this.npc, path, params);
            }
        });
    }
    
    @Override
    public void setTarget(final Location targetIn) {
        if (!this.npc.isSpawned()) {
            throw new IllegalStateException("npc is not spawned");
        }
        if (targetIn == null) {
            this.cancelNavigation();
            return;
        }
        final Location target = targetIn.clone();
        this.setTarget(params -> {
            if (this.npc.isFlyable()) {
                return (MCNavigationStrategy)new FlyingAStarNavigationStrategy(this.npc, target, params);
            }
            else if (params.useNewPathfinder() || !(this.npc.getEntity() instanceof LivingEntity)) {
                return (MCNavigationStrategy)new AStarNavigationStrategy(this.npc, target, params);
            }
            else {
                return new MCNavigationStrategy(this.npc, target, params);
            }
        });
    }
    
    private void stopNavigating() {
        if (this.executing != null) {
            this.executing.stop();
        }
        this.executing = null;
        this.localParams = this.defaultParams;
        this.stationaryTicks = 0;
        if (this.npc.isSpawned()) {
            final Vector velocity = this.npc.getEntity().getVelocity();
            velocity.setX(0).setY(0).setZ(0);
            this.npc.getEntity().setVelocity(velocity);
            NMS.cancelMoveDestination(this.npc.getEntity());
        }
        if (!CitizensNavigator.SUPPORT_CHUNK_TICKETS || !CitizensAPI.hasImplementation() || !CitizensAPI.getPlugin().isEnabled()) {
            return;
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                CitizensNavigator.this.updateTicket(CitizensNavigator.this.isNavigating() ? CitizensNavigator.this.executing.getTargetAsLocation() : null);
            }
        }, 10L);
    }
    
    private void stopNavigating(final CancelReason reason) {
        if (!this.isNavigating()) {
            return;
        }
        if (this.session != null) {
            this.session.end();
            this.session = null;
        }
        final Iterator<NavigatorCallback> itr = this.localParams.callbacks().iterator();
        final List<NavigatorCallback> callbacks = new ArrayList<NavigatorCallback>();
        while (itr.hasNext()) {
            callbacks.add(itr.next());
            itr.remove();
        }
        for (final NavigatorCallback callback : callbacks) {
            callback.onCompletion(reason);
        }
        if (reason == null) {
            this.stopNavigating();
            return;
        }
        if (reason == CancelReason.STUCK) {
            StuckAction action = this.localParams.stuckAction();
            final NavigationStuckEvent event = new NavigationStuckEvent(this, action);
            Bukkit.getPluginManager().callEvent((Event)event);
            action = event.getAction();
            final boolean shouldContinue = action != null && action.run(this.npc, this);
            if (shouldContinue) {
                this.stationaryTicks = 0;
                this.executing.clearCancelReason();
                return;
            }
        }
        final NavigationCancelEvent event2 = new NavigationCancelEvent(this, reason);
        final PathStrategy old = this.executing;
        Bukkit.getPluginManager().callEvent((Event)event2);
        if (old == this.executing) {
            this.stopNavigating();
        }
    }
    
    private void switchParams() {
        this.localParams = this.defaultParams.clone();
        final int fallDistance = this.npc.data().get(NPC.Metadata.PATHFINDER_FALL_DISTANCE, Settings.Setting.PATHFINDER_FALL_DISTANCE.asInt());
        if (fallDistance != -1) {
            this.localParams.examiner(new FallingExaminer(fallDistance));
        }
        if (this.npc.data().get(NPC.Metadata.PATHFINDER_OPEN_DOORS, Settings.Setting.NEW_PATHFINDER_OPENS_DOORS.asBoolean())) {
            this.localParams.examiner(new DoorExaminer());
        }
        if (Settings.Setting.NEW_PATHFINDER_CHECK_BOUNDING_BOXES.asBoolean()) {
            this.localParams.examiner(new BoundingBoxExaminer(this.npc.getEntity()));
        }
    }
    
    private void switchStrategyTo(final PathStrategy newStrategy) {
        this.updatePathfindingRange();
        if (this.executing != null) {
            Bukkit.getPluginManager().callEvent((Event)new NavigationReplaceEvent(this));
        }
        this.executing = newStrategy;
        this.stationaryTicks = 0;
        if (this.npc.isSpawned()) {
            NMS.updateNavigationWorld(this.npc.getEntity(), this.npc.getEntity().getWorld());
            this.updateTicket(this.executing.getTargetAsLocation());
        }
        Bukkit.getPluginManager().callEvent((Event)new NavigationBeginEvent(this));
    }
    
    private void updateMountedStatus() {
        if (this.isNavigating()) {}
    }
    
    private void updatePathfindingRange() {
        NMS.updatePathfindingRange(this.npc, this.localParams.range());
    }
    
    private boolean updateStationaryStatus() {
        if (this.localParams.stationaryTicks() < 0) {
            return false;
        }
        final Location current = this.npc.getEntity().getLocation(CitizensNavigator.STATIONARY_LOCATION);
        if (!SpigotUtil.checkYSafe(current.getY(), current.getWorld())) {
            this.stopNavigating(CancelReason.STUCK);
            return true;
        }
        if (this.lastX == current.getBlockX() && this.lastY == current.getBlockY() && this.lastZ == current.getBlockZ()) {
            if (++this.stationaryTicks >= this.localParams.stationaryTicks()) {
                this.stopNavigating(CancelReason.STUCK);
                return true;
            }
        }
        else {
            this.stationaryTicks = 0;
        }
        this.lastX = current.getBlockX();
        this.lastY = current.getBlockY();
        this.lastZ = current.getBlockZ();
        return false;
    }
    
    private void updateTicket(final Location target) {
        if (!CitizensNavigator.SUPPORT_CHUNK_TICKETS || !CitizensAPI.hasImplementation() || !CitizensAPI.getPlugin().isEnabled()) {
            return;
        }
        if (target != null && this.activeTicket != null && new ChunkCoord(target.getChunk()).equals(new ChunkCoord(this.activeTicket.getChunk()))) {
            this.activeTicket = target.clone();
            return;
        }
        if (this.activeTicket != null) {
            try {
                this.activeTicket.getChunk().removePluginChunkTicket(CitizensAPI.getPlugin());
            }
            catch (final NoSuchMethodError e) {
                CitizensNavigator.SUPPORT_CHUNK_TICKETS = false;
                this.activeTicket = null;
            }
        }
        if (target == null) {
            this.activeTicket = null;
            return;
        }
        this.activeTicket = target.clone();
        try {
            this.activeTicket.getChunk().addPluginChunkTicket(CitizensAPI.getPlugin());
        }
        catch (final NoSuchMethodError e) {
            CitizensNavigator.SUPPORT_CHUNK_TICKETS = false;
            this.activeTicket = null;
        }
    }
    
    static {
        STATIONARY_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        CitizensNavigator.SUPPORT_CHUNK_TICKETS = true;
        CitizensNavigator.UNINITIALISED_SPEED = Integer.MIN_VALUE;
    }
}
