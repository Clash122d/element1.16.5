// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.event;

import dev.geco.gsit.object.IGPose;
import dev.geco.gsit.object.GSeat;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import dev.geco.gsit.api.event.PrePlayerStopPlayerSitEvent;
import dev.geco.gsit.object.GStopReason;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import dev.geco.gsit.GSitMain;

public class EntityEventHandler
{
    private final GSitMain gSitMain;
    
    public EntityEventHandler(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    public void handleEntityDismountEvent(final Cancellable event, final Entity entity, final Entity dismounted) {
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        final GSeat seat = this.gSitMain.getSitService().getSeatByEntity((LivingEntity)player);
        if (seat != null && (!this.gSitMain.getConfigService().GET_UP_SNEAK || !this.gSitMain.getSitService().removeSeat(seat, GStopReason.GET_UP, true))) {
            event.setCancelled(true);
            return;
        }
        final IGPose pose = this.gSitMain.getPoseService().getPoseByPlayer(player);
        if (pose != null && (!this.gSitMain.getConfigService().GET_UP_SNEAK || !this.gSitMain.getPoseService().removePose(pose, GStopReason.GET_UP, true))) {
            event.setCancelled(true);
            return;
        }
        if (!dismounted.getScoreboardTags().contains("GSit_PlayerSeatEntity") || !this.gSitMain.getPlayerSitService().isPlayerInPlayerSitStack(player)) {
            return;
        }
        final PrePlayerStopPlayerSitEvent preEvent = new PrePlayerStopPlayerSitEvent(player, GStopReason.GET_UP);
        Bukkit.getPluginManager().callEvent((Event)preEvent);
        if (preEvent.isCancelled()) {
            event.setCancelled(true);
            return;
        }
        this.gSitMain.getPlayerSitService().getPreventDismountStackPlayers().add(player);
        this.gSitMain.getTaskService().runDelayed(() -> this.gSitMain.getPlayerSitService().getPreventDismountStackPlayers().remove(player), 2L);
        final Entity bottom = this.gSitMain.getPassengerUtil().getBottomEntityVehicle(dismounted);
        if (this.gSitMain.getConfigService().PS_BOTTOM_RETURN && player.isValid()) {
            this.gSitMain.getEntityUtil().setEntityLocation((Entity)player, bottom.getLocation());
        }
        this.gSitMain.getPlayerSitService().stopPlayerSit(player, GStopReason.GET_UP, false, true, false);
    }
}
