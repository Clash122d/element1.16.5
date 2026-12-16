// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api;

import dev.geco.gsit.object.IGCrawl;
import org.bukkit.entity.Pose;
import dev.geco.gsit.object.IGPose;
import org.bukkit.entity.Player;
import dev.geco.gsit.object.GStopReason;
import org.bukkit.block.BlockFace;
import java.util.Set;
import org.bukkit.block.Block;
import org.jetbrains.annotations.Nullable;
import dev.geco.gsit.object.GSeat;
import java.util.UUID;
import java.util.HashMap;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;
import dev.geco.gsit.GSitMain;

public class GSitAPI
{
    @NotNull
    public static GSitMain getInstance() {
        return GSitMain.getInstance();
    }
    
    public static boolean canEntityUseSit(@NotNull final Entity entity) {
        return getInstance().getToggleService().canEntityUseSit(entity.getUniqueId());
    }
    
    public static void setEntityCanUseSit(@NotNull final Entity entity, final boolean canUseSit) {
        getInstance().getToggleService().setEntityCanUseSit(entity.getUniqueId(), canUseSit);
    }
    
    public static boolean isEntitySitting(@NotNull final LivingEntity entity) {
        return getInstance().getSitService().isEntitySitting(entity);
    }
    
    @NotNull
    public static HashMap<UUID, GSeat> getAllSeats() {
        return getInstance().getSitService().getAllSeats();
    }
    
    @Nullable
    public static GSeat getSeatByEntity(@NotNull final LivingEntity entity) {
        return getInstance().getSitService().getSeatByEntity(entity);
    }
    
    @NotNull
    public static Set<GSeat> getSeatsByBlock(@NotNull final Block block) {
        return getInstance().getSitService().getSeatsByBlock(block);
    }
    
    @Nullable
    public static GSeat createSeat(@NotNull final Block block, @NotNull final LivingEntity entity) {
        return getInstance().getSitService().createSeat(block, entity);
    }
    
    @Nullable
    public static GSeat createSeat(@NotNull final Block block, @NotNull final LivingEntity entity, final boolean canRotate, final float seatRotation, final boolean sitInBlockCenter) {
        return getInstance().getSitService().createSeat(block, entity, canRotate, 0.0, 0.0, 0.0, seatRotation, sitInBlockCenter);
    }
    
    @Nullable
    public static GSeat createSeat(@NotNull final Block block, @NotNull final LivingEntity entity, final boolean canRotate, final double xOffset, final double yOffset, final double zOffset, final float seatRotation, final boolean sitInBlockCenter) {
        return getInstance().getSitService().createSeat(block, entity, canRotate, xOffset, yOffset, zOffset, seatRotation, sitInBlockCenter);
    }
    
    public static void moveSeat(@NotNull final GSeat seat, @NotNull final BlockFace blockDirection) {
        getInstance().getSitService().moveSeat(seat, blockDirection);
    }
    
    public static boolean removeSeat(@NotNull final GSeat seat, @NotNull final GStopReason stopReason) {
        return getInstance().getSitService().removeSeat(seat, stopReason);
    }
    
    public static boolean removeSeat(@NotNull final GSeat seat, @NotNull final GStopReason stopReason, final boolean useSafeDismount) {
        return getInstance().getSitService().removeSeat(seat, stopReason, useSafeDismount);
    }
    
    public static boolean canPlayerUsePlayerSit(@NotNull final UUID playerUuid) {
        return getInstance().getToggleService().canPlayerUsePlayerSit(playerUuid);
    }
    
    public static void setPlayerCanUsePlayerSit(@NotNull final UUID playerUuid, final boolean canUsePlayerSit) {
        getInstance().getToggleService().setPlayerCanUsePlayerSit(playerUuid, canUsePlayerSit);
    }
    
    public static boolean sitOnPlayer(@NotNull final Player player, @NotNull final Player target) {
        return getInstance().getPlayerSitService().sitOnPlayer(player, target);
    }
    
    public static boolean stopPlayerSit(@NotNull final Player player, @NotNull final GStopReason stopReason) {
        return getInstance().getPlayerSitService().stopPlayerSit(player, stopReason);
    }
    
    public static boolean isPlayerPosing(@NotNull final Player player) {
        return getInstance().getPoseService().isPlayerPosing(player);
    }
    
    @NotNull
    public static HashMap<UUID, IGPose> getAllPoses() {
        return getInstance().getPoseService().getAllPoses();
    }
    
    @Nullable
    public static IGPose getPoseByPlayer(@NotNull final Player player) {
        return getInstance().getPoseService().getPoseByPlayer(player);
    }
    
    @NotNull
    public static Set<IGPose> getPosesByBlock(@NotNull final Block block) {
        return getInstance().getPoseService().getPosesByBlock(block);
    }
    
    @Nullable
    public static IGPose createPose(@NotNull final Block block, @NotNull final Player player, @NotNull final Pose pose) {
        return getInstance().getPoseService().createPose(block, player, pose);
    }
    
    @Nullable
    public static IGPose createPose(@NotNull final Block block, @NotNull final Player player, @NotNull final Pose pose, final float seatRotation, final boolean sitInBlockCenter) {
        return getInstance().getPoseService().createPose(block, player, pose, 0.0, 0.0, 0.0, seatRotation, sitInBlockCenter);
    }
    
    @Nullable
    public static IGPose createPose(@NotNull final Block block, @NotNull final Player player, @NotNull final Pose pose, final double xOffset, final double yOffset, final double zOffset, final float seatRotation, final boolean sitInBlockCenter) {
        return getInstance().getPoseService().createPose(block, player, pose, xOffset, yOffset, zOffset, seatRotation, sitInBlockCenter);
    }
    
    public static boolean removePose(@NotNull final IGPose pose, @NotNull final GStopReason stopReason) {
        return getInstance().getPoseService().removePose(pose, stopReason);
    }
    
    public static boolean removePose(@NotNull final IGPose pose, @NotNull final GStopReason stopReason, final boolean useSafeDismount) {
        return getInstance().getPoseService().removePose(pose, stopReason, useSafeDismount);
    }
    
    public static boolean isPlayerCrawling(@NotNull final Player player) {
        return getInstance().getCrawlService().isPlayerCrawling(player);
    }
    
    @NotNull
    public static HashMap<UUID, IGCrawl> getAllCrawls() {
        return getInstance().getCrawlService().getAllCrawls();
    }
    
    @Nullable
    public static IGCrawl getCrawlByPlayer(@NotNull final Player player) {
        return getInstance().getCrawlService().getCrawlByPlayer(player);
    }
    
    @Nullable
    public static IGCrawl startCrawl(@NotNull final Player player) {
        return getInstance().getCrawlService().startCrawl(player);
    }
    
    public static boolean stopCrawl(@NotNull final IGCrawl crawl, @NotNull final GStopReason stopReason) {
        return getInstance().getCrawlService().stopCrawl(crawl, stopReason);
    }
}
