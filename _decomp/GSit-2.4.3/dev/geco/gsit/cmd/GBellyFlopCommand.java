// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.cmd;

import java.util.Iterator;
import org.bukkit.block.Block;
import org.bukkit.Location;
import dev.geco.gsit.object.IGPose;
import org.bukkit.block.BlockFace;
import org.bukkit.util.BoundingBox;
import org.bukkit.entity.Entity;
import dev.geco.gsit.object.GStopReason;
import org.bukkit.entity.Pose;
import org.bukkit.permissions.Permissible;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import dev.geco.gsit.GSitMain;
import org.bukkit.command.CommandExecutor;

public class GBellyFlopCommand implements CommandExecutor
{
    private final GSitMain gSitMain;
    
    public GBellyFlopCommand(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    public boolean onCommand(@NotNull final CommandSender sender, @NotNull final Command command, @NotNull final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.command-sender-error", new Object[0]);
            return true;
        }
        final Player player = (Player)sender;
        if (!this.gSitMain.getPermissionService().hasPermission((Permissible)sender, "BellyFlop", "Pose.*")) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.command-permission-error", new Object[0]);
            return true;
        }
        if (!this.gSitMain.getPoseService().isAvailable()) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.command-version-error", "%Version%", this.gSitMain.getVersionManager().getServerVersion());
            return true;
        }
        final IGPose poseObject = this.gSitMain.getPoseService().getPoseByPlayer(player);
        if (poseObject != null && poseObject.getPose() == Pose.SWIMMING) {
            this.gSitMain.getPoseService().removePose(poseObject, GStopReason.GET_UP);
            return true;
        }
        if (!player.isValid() || player.isSneaking() || !player.isOnGround() || player.getVehicle() != null || player.isSleeping() || this.gSitMain.getSitService().isEntityBlocked((Entity)player)) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.action-pose-now-error", new Object[0]);
            return true;
        }
        if (!this.gSitMain.getEnvironmentUtil().isEntityInAllowedWorld((Entity)player)) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.action-pose-world-error", new Object[0]);
            return true;
        }
        final Location playerLocation = player.getLocation();
        final Block block = playerLocation.getBlock().isPassable() ? playerLocation.subtract(0.0, 0.0625, 0.0).getBlock() : playerLocation.getBlock();
        if (this.gSitMain.getConfigService().MATERIALBLACKLIST.contains(block.getType())) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.action-pose-location-error", new Object[0]);
            return true;
        }
        boolean overSize = false;
        try {
            for (final BoundingBox boundingBox : block.getCollisionShape().getBoundingBoxes()) {
                if (boundingBox.getMaxY() > 1.25) {
                    overSize = true;
                }
            }
        }
        catch (final Throwable t) {}
        if (!this.gSitMain.getConfigService().ALLOW_UNSAFE && (!block.getRelative(BlockFace.UP).isPassable() || overSize || (block.isPassable() && this.gSitMain.getConfigService().CENTER_BLOCK))) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.action-pose-location-error", new Object[0]);
            return true;
        }
        if (!this.gSitMain.getEnvironmentUtil().canUseInLocation(block.getLocation(), player, "pose")) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.action-pose-region-error", new Object[0]);
            return true;
        }
        if (!this.gSitMain.getConfigService().SAME_BLOCK_REST && !this.gSitMain.getPoseService().kickPoseEntitiesFromBlock(block, player)) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.action-pose-kick-error", new Object[0]);
            return true;
        }
        if (this.gSitMain.getPoseService().createPose(block, player, Pose.SWIMMING) == null) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.action-pose-error", new Object[0]);
        }
        return true;
    }
}
