// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import dev.geco.gsit.api.event.PlayerStopPoseEvent;
import dev.geco.gsit.api.event.PrePlayerStopPoseEvent;
import org.bukkit.Location;
import dev.geco.gsit.api.event.PlayerPoseEvent;
import java.util.HashSet;
import org.bukkit.entity.LivingEntity;
import dev.geco.gsit.object.GSeat;
import org.bukkit.entity.Entity;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import dev.geco.gsit.api.event.PrePlayerPoseEvent;
import org.bukkit.entity.Pose;
import org.bukkit.permissions.Permissible;
import java.util.Collections;
import java.util.Iterator;
import dev.geco.gsit.object.GStopReason;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.Set;
import org.bukkit.block.Block;
import dev.geco.gsit.object.IGPose;
import java.util.UUID;
import java.util.HashMap;
import dev.geco.gsit.GSitMain;

public class PoseService
{
    public static final String POSE_TAG = "GSit_POSE";
    private final GSitMain gSitMain;
    private final boolean available;
    private final HashMap<UUID, IGPose> poses;
    private final HashMap<Block, Set<IGPose>> blockPoses;
    private int poseUsageCount;
    private long poseUsageNanoTime;
    
    public PoseService(final GSitMain gSitMain) {
        this.poses = new HashMap<UUID, IGPose>();
        this.blockPoses = new HashMap<Block, Set<IGPose>>();
        this.poseUsageCount = 0;
        this.poseUsageNanoTime = 0L;
        this.gSitMain = gSitMain;
        this.available = gSitMain.getVersionManager().isNewerOrVersion(18, 0);
    }
    
    public boolean isAvailable() {
        return this.available;
    }
    
    public HashMap<UUID, IGPose> getAllPoses() {
        return this.poses;
    }
    
    public boolean isPlayerPosing(final Player player) {
        return this.poses.containsKey(player.getUniqueId());
    }
    
    public IGPose getPoseByPlayer(final Player player) {
        return this.poses.get(player.getUniqueId());
    }
    
    public void removeAllPoses() {
        for (final IGPose pose : new ArrayList(this.poses.values())) {
            this.removePose(pose, GStopReason.PLUGIN);
        }
    }
    
    public boolean isBlockWithPose(final Block block) {
        return this.blockPoses.containsKey(block);
    }
    
    public Set<IGPose> getPosesByBlock(final Block block) {
        return this.blockPoses.getOrDefault(block, Collections.emptySet());
    }
    
    public boolean kickPoseEntitiesFromBlock(final Block block, final Player player) {
        if (!this.isBlockWithPose(block)) {
            return true;
        }
        if (!this.gSitMain.getPermissionService().hasPermission((Permissible)player, "Kick.Pose", "Kick.*")) {
            return false;
        }
        for (final IGPose pose : this.getPosesByBlock(block)) {
            if (!this.removePose(pose, GStopReason.KICKED)) {
                return false;
            }
        }
        return true;
    }
    
    public IGPose createPose(final Block block, final Player player, final Pose pose) {
        return this.createPose(block, player, pose, 0.0, 0.0, 0.0, player.getLocation().getYaw(), this.gSitMain.getConfigService().CENTER_BLOCK);
    }
    
    public IGPose createPose(final Block block, final Player player, final Pose pose, final double xOffset, final double yOffset, final double zOffset, final float seatRotation, final boolean sitInBlockCenter) {
        final Location returnLocation = player.getLocation();
        final Location seatLocation = this.gSitMain.getSitService().getSeatLocation(block, returnLocation, xOffset, yOffset, zOffset, sitInBlockCenter);
        if (!this.gSitMain.getEntityUtil().isSitLocationValid(seatLocation)) {
            return null;
        }
        final PrePlayerPoseEvent prePlayerPoseEvent = new PrePlayerPoseEvent(player, block);
        Bukkit.getPluginManager().callEvent((Event)prePlayerPoseEvent);
        if (prePlayerPoseEvent.isCancelled()) {
            return null;
        }
        seatLocation.setYaw(seatRotation);
        final Entity seatEntity = this.gSitMain.getEntityUtil().createSeatEntity(seatLocation, (Entity)player, true);
        if (seatEntity == null) {
            return null;
        }
        if (this.gSitMain.getConfigService().CUSTOM_MESSAGE) {
            this.gSitMain.getMessageService().sendActionBarMessage(player, "Messages.action-pose-info", new Object[0]);
            if (this.gSitMain.getConfigService().ENHANCED_COMPATIBILITY) {
                this.gSitMain.getTaskService().runDelayed(() -> this.gSitMain.getMessageService().sendActionBarMessage(player, "Messages.action-pose-info", new Object[0]), (Entity)player, 2L);
            }
        }
        final IGPose poseObject = this.gSitMain.getEntityUtil().createPose(new GSeat(block, seatLocation, (LivingEntity)player, seatEntity, returnLocation), pose);
        poseObject.spawn();
        this.poses.put(player.getUniqueId(), poseObject);
        this.blockPoses.computeIfAbsent(block, k -> new HashSet()).add(poseObject);
        ++this.poseUsageCount;
        Bukkit.getPluginManager().callEvent((Event)new PlayerPoseEvent(poseObject));
        return poseObject;
    }
    
    public boolean removePose(final IGPose pose, final GStopReason stopReason) {
        return this.removePose(pose, stopReason, true);
    }
    
    public boolean removePose(final IGPose pose, final GStopReason stopReason, final boolean useSafeDismount) {
        final PrePlayerStopPoseEvent prePlayerStopPoseEvent = new PrePlayerStopPoseEvent(pose, stopReason);
        Bukkit.getPluginManager().callEvent((Event)prePlayerStopPoseEvent);
        if (prePlayerStopPoseEvent.isCancelled() && stopReason.isCancellable()) {
            return false;
        }
        final GSeat seat = pose.getSeat();
        final Player player = pose.getPlayer();
        if (useSafeDismount) {
            this.gSitMain.getSitService().handleSafeSeatDismount(seat);
        }
        this.blockPoses.remove(seat.getBlock());
        this.poses.remove(player.getUniqueId());
        pose.remove();
        seat.getSeatEntity().remove();
        Bukkit.getPluginManager().callEvent((Event)new PlayerStopPoseEvent(pose, stopReason));
        this.poseUsageNanoTime += seat.getLifetimeInNanoSeconds();
        return true;
    }
    
    public int getPoseUsageCount() {
        return this.poseUsageCount;
    }
    
    public long getPoseUsageTimeInSeconds() {
        return this.poseUsageNanoTime / 1000000000L;
    }
    
    public void resetPoseUsageStats() {
        this.poseUsageCount = 0;
        this.poseUsageNanoTime = 0L;
    }
}
