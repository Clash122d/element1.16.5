// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.event;

import org.bukkit.permissions.Permissible;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import java.util.stream.Stream;
import java.util.List;
import org.bukkit.command.CommandSender;
import java.util.function.Predicate;
import java.util.Objects;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import dev.geco.gsit.object.IGCrawl;
import dev.geco.gsit.object.IGPose;
import dev.geco.gsit.object.GSeat;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.EventPriority;
import dev.geco.gsit.object.GStopReason;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.entity.Player;
import java.util.HashMap;
import dev.geco.gsit.GSitMain;
import org.bukkit.event.Listener;

public class PlayerEventHandler implements Listener
{
    private final double MAX_DOUBLE_SNEAK_PITCH = 85.0;
    private final long MAX_DOUBLE_SNEAK_TIME = 400L;
    private final GSitMain gSitMain;
    private final HashMap<Player, Long> doubleSneakCrawlPlayers;
    
    public PlayerEventHandler(final GSitMain gSitMain) {
        this.doubleSneakCrawlPlayers = new HashMap<Player, Long>();
        this.gSitMain = gSitMain;
    }
    
    @EventHandler
    public void playerJoinEvent(final PlayerJoinEvent event) {
        this.gSitMain.getUpdateService().checkForUpdates(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void playerQuitEvent(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.stopActions(player, GStopReason.DISCONNECT, true);
        this.gSitMain.getToggleService().clearEntitySitToggleCache(player.getUniqueId());
        this.doubleSneakCrawlPlayers.remove(player);
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void playerTeleportEvent(final PlayerTeleportEvent event) {
        this.stopActions(event.getPlayer(), GStopReason.TELEPORT, false);
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void playerDeathEvent(final PlayerDeathEvent event) {
        this.stopActions(event.getEntity(), GStopReason.DEATH, false);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void entityDamageEvent(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (this.gSitMain.getConfigService().GET_UP_DAMAGE && entity instanceof Player) {
            final Player player = (Player)entity;
            if (event.getDamage() > 0.0) {
                this.stopActions(player, GStopReason.DAMAGE, true);
            }
        }
    }
    
    private void stopActions(final Player player, final GStopReason stopReason, final boolean useSafeDismount) {
        final GSeat seat = this.gSitMain.getSitService().getSeatByEntity((LivingEntity)player);
        if (seat != null) {
            this.gSitMain.getSitService().removeSeat(seat, stopReason, useSafeDismount);
        }
        final IGPose pose = this.gSitMain.getPoseService().getPoseByPlayer(player);
        if (pose != null) {
            this.gSitMain.getPoseService().removePose(pose, stopReason, useSafeDismount);
        }
        final IGCrawl crawl = this.gSitMain.getCrawlService().getCrawlByPlayer(player);
        if (crawl != null) {
            this.gSitMain.getCrawlService().stopCrawl(crawl, stopReason);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void playerCommandPreprocessEvent(final PlayerCommandPreprocessEvent event) {
        final List<String> commands = this.gSitMain.getConfigService().COMMANDBLACKLIST;
        if (commands.isEmpty()) {
            return;
        }
        String message = event.getMessage();
        final Player player = event.getPlayer();
        if (message.length() <= 1 || (!this.gSitMain.getSitService().isEntitySitting((LivingEntity)player) && !this.gSitMain.getPoseService().isPlayerPosing(player) && !this.gSitMain.getPlayerSitService().isPlayerInPlayerSitStack(player))) {
            return;
        }
        message = message.substring(1).split(" ")[0].toLowerCase();
        final Stream<Object> stream = commands.stream();
        final String obj = message;
        Objects.requireNonNull(obj);
        if (stream.noneMatch((Predicate<? super Object>)obj::equalsIgnoreCase)) {
            return;
        }
        this.gSitMain.getMessageService().sendMessage((CommandSender)player, "Messages.action-blocked-error", new Object[0]);
        event.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void playerToggleSneakEvent(final PlayerToggleSneakEvent event) {
        if (!this.gSitMain.getConfigService().C_DOUBLE_SNEAK) {
            return;
        }
        final Player player = event.getPlayer();
        if (!event.isSneaking() || player.getLocation().getPitch() < 85.0 || !this.gSitMain.getCrawlService().isAvailable()) {
            return;
        }
        if (!player.isValid() || !player.isOnGround() || player.getVehicle() != null || player.isSleeping() || this.gSitMain.getCrawlService().isPlayerCrawling(player)) {
            return;
        }
        if (!this.gSitMain.getToggleService().canPlayerUseCrawl(player.getUniqueId())) {
            return;
        }
        if (!this.doubleSneakCrawlPlayers.containsKey(player)) {
            this.doubleSneakCrawlPlayers.put(player, System.currentTimeMillis());
            return;
        }
        final long last = this.doubleSneakCrawlPlayers.get(player);
        this.doubleSneakCrawlPlayers.put(player, System.currentTimeMillis());
        if (last < System.currentTimeMillis() - 400L) {
            return;
        }
        if (!this.gSitMain.getPermissionService().hasPermission((Permissible)player, "CrawlSneak", "Crawl.*")) {
            return;
        }
        if (!this.gSitMain.getEnvironmentUtil().isEntityInAllowedWorld((Entity)player)) {
            return;
        }
        if (!this.gSitMain.getEnvironmentUtil().canUseInLocation(player.getLocation(), player, "crawl")) {
            return;
        }
        this.doubleSneakCrawlPlayers.remove(player);
        this.gSitMain.getCrawlService().startCrawl(player);
    }
}
