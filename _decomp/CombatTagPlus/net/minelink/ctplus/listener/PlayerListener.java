// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.listener;

import org.bukkit.event.inventory.CraftItemEvent;
import net.ess3.api.IUser;
import net.essentialsx.api.v2.events.TeleportRequestResponseEvent;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerMoveEvent;
import net.minelink.ctplus.event.PlayerCombatTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import net.minelink.ctplus.event.CombatCancelFlightEvent;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.InventoryView;
import net.minelink.ctplus.event.PlayerCombatTagEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.inventory.ItemStack;
import net.minelink.ctplus.Tag;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.apache.commons.lang.WordUtils;
import org.bukkit.Material;
import org.bukkit.event.entity.PlayerDeathEvent;
import net.minelink.ctplus.task.TagUpdateTask;
import org.bukkit.event.Event;
import net.minelink.ctplus.event.CombatLogEvent;
import net.minelink.ctplus.task.SafeLogoutTask;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import net.minelink.ctplus.CombatTagPlus;
import org.bukkit.event.Listener;

public final class PlayerListener implements Listener
{
    private final CombatTagPlus plugin;
    
    public PlayerListener(final CombatTagPlus plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void addPlayer(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        this.plugin.getNpcPlayerHelper().createPlayerList(player);
        this.plugin.getPlayerCache().addPlayer(player);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onLogout(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        if (player.isDead()) {
            return;
        }
        final boolean isTagged = this.plugin.getTagManager().isTagged(player.getUniqueId());
        if (!isTagged && !this.plugin.getSettings().alwaysSpawn()) {
            return;
        }
        if (this.plugin.getSettings().getDisabledWorlds().contains(player.getWorld().getName())) {
            return;
        }
        if (!this.plugin.getHookManager().isPvpEnabledAt(player.getLocation())) {
            return;
        }
        if (player.hasPermission("ctplus.bypass.tag")) {
            return;
        }
        if (SafeLogoutTask.isFinished(player)) {
            return;
        }
        this.plugin.getServer().getPluginManager().callEvent((Event)new CombatLogEvent(player, isTagged ? CombatLogEvent.Reason.TAGGED : CombatLogEvent.Reason.UNSAFE_LOGOUT));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void removePlayer(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.plugin.getNpcPlayerHelper().removePlayerList(player);
        this.plugin.getPlayerCache().removePlayer(player);
    }
    
    @EventHandler
    public void updateTag(final PlayerJoinEvent event) {
        TagUpdateTask.run(this.plugin, event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void broadcastKill(final PlayerDeathEvent event) {
        String message = this.plugin.getSettings().getKillMessage();
        final String messageItem = this.plugin.getSettings().getKillMessageItem();
        if (message.isEmpty() && messageItem.isEmpty()) {
            return;
        }
        final Player player = event.getEntity();
        UUID playerId = player.getUniqueId();
        if (this.plugin.getNpcPlayerHelper().isNpc(player)) {
            playerId = this.plugin.getNpcPlayerHelper().getIdentity(player).getId();
        }
        final Tag tag = this.plugin.getTagManager().getTag(playerId, true);
        if (tag == null) {
            return;
        }
        String victim = tag.getVictimName();
        String attacker = tag.getAttackerName();
        final Player p = this.plugin.getPlayerCache().getPlayer(tag.getAttackerId());
        if (victim == null || attacker == null || p == null) {
            return;
        }
        if (!tag.getVictimId().equals(playerId)) {
            victim = tag.getAttackerName();
            attacker = tag.getVictimName();
        }
        final ItemStack item = p.getItemInHand();
        if (item.getType() != Material.AIR) {
            final String name = WordUtils.capitalizeFully(item.getType().name().replace("_", " "));
            message = messageItem.replace("{item}", name);
        }
        message = message.replace("{victim}", victim).replace("{attacker}", attacker);
        Bukkit.broadcast(message, "ctplus.notify.kill");
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void disableCommand(final PlayerCommandPreprocessEvent event) {
        final Player player = event.getPlayer();
        if (player.hasPermission("ctplus.bypass.command")) {
            return;
        }
        if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
            return;
        }
        final String message = event.getMessage();
        if (this.plugin.getSettings().isCommandBlacklisted(message)) {
            event.setCancelled(true);
            if (!this.plugin.getSettings().getDisabledCommandMessage().isEmpty()) {
                player.sendMessage(this.plugin.getSettings().getDisabledCommandMessage().replace("{command}", message));
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void disableBlockEdit(final BlockBreakEvent event) {
        if (!this.plugin.getSettings().disableBlockEdit()) {
            return;
        }
        final Player player = event.getPlayer();
        if (player.hasPermission("ctplus.bypass.blockedit")) {
            return;
        }
        if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
            return;
        }
        event.setCancelled(true);
        if (!this.plugin.getSettings().getDisableBlockEditMessage().isEmpty()) {
            player.sendMessage(this.plugin.getSettings().getDisableBlockEditMessage());
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void disableBlockEdit(final BlockPlaceEvent event) {
        if (!this.plugin.getSettings().disableBlockEdit()) {
            return;
        }
        final Player player = event.getPlayer();
        if (player.hasPermission("ctplus.bypass.blockedit")) {
            return;
        }
        if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
            return;
        }
        event.setCancelled(true);
        if (!this.plugin.getSettings().getDisableBlockEditMessage().isEmpty()) {
            player.sendMessage(this.plugin.getSettings().getDisableBlockEditMessage());
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void disableStorageAccess(final PlayerCombatTagEvent event) {
        if (!this.plugin.getSettings().disableStorageAccess()) {
            return;
        }
        if (event.getVictim() != null) {
            this.tryDisableStorageAccess(event.getVictim(), null);
        }
        if (event.getAttacker() != null) {
            this.tryDisableStorageAccess(event.getAttacker(), null);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void disableStorageAccess(final InventoryOpenEvent event) {
        final HumanEntity player2 = event.getPlayer();
        if (!(player2 instanceof Player)) {
            return;
        }
        final Player player = (Player)player2;
        if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
            return;
        }
        if (this.tryDisableStorageAccess(player, event.getView())) {
            event.setCancelled(true);
        }
    }
    
    private boolean tryDisableStorageAccess(final Player player, @Nullable InventoryView view) {
        if (!this.plugin.getSettings().disableStorageAccess()) {
            return false;
        }
        if (player.hasPermission("ctplus.bypass.storageaccess")) {
            return false;
        }
        if (view == null) {
            view = player.getOpenInventory();
        }
        switch (view.getType()) {
            case PLAYER:
            case CREATIVE: {
                return false;
            }
            default: {
                view.close();
                final String message = this.plugin.getSettings().getDisableStorageAccessMessage();
                if (!message.isEmpty()) {
                    player.sendMessage(message);
                }
                return true;
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void disableEnderpearls(final PlayerInteractEvent event) {
        if (!this.plugin.getSettings().disableEnderpearls()) {
            return;
        }
        final Player player = event.getPlayer();
        if (player.hasPermission("ctplus.bypass.enderpearl")) {
            return;
        }
        if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
            return;
        }
        final Action action = event.getAction();
        if (!action.equals((Object)Action.RIGHT_CLICK_BLOCK) && !action.equals((Object)Action.RIGHT_CLICK_AIR)) {
            return;
        }
        if (!player.getItemInHand().getType().equals((Object)Material.ENDER_PEARL)) {
            return;
        }
        event.setCancelled(true);
        if (!this.plugin.getSettings().getDisableEnderpearlsMessage().isEmpty()) {
            player.sendMessage(this.plugin.getSettings().getDisableEnderpearlsMessage());
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void disableFlying(final PlayerCombatTagEvent event) {
        if (!this.plugin.getSettings().disableFlying()) {
            return;
        }
        Player p = event.getVictim();
        if (p != null && p.isFlying() && !p.hasPermission("ctplus.bypass.flying")) {
            final CombatCancelFlightEvent combatCancelFlightEvent = new CombatCancelFlightEvent(p);
            Bukkit.getPluginManager().callEvent((Event)combatCancelFlightEvent);
            if (!combatCancelFlightEvent.isCancelled()) {
                p.setAllowFlight(false);
                if (!this.plugin.getSettings().getDisableFlyingMessage().isEmpty()) {
                    p.sendMessage(this.plugin.getSettings().getDisableFlyingMessage());
                }
            }
        }
        p = event.getAttacker();
        if (p != null && p.isFlying() && !p.hasPermission("ctplus.bypass.flying")) {
            final CombatCancelFlightEvent combatCancelFlightEvent = new CombatCancelFlightEvent(p);
            Bukkit.getPluginManager().callEvent((Event)combatCancelFlightEvent);
            if (!combatCancelFlightEvent.isCancelled()) {
                p.setAllowFlight(false);
                if (!this.plugin.getSettings().getDisableFlyingMessage().isEmpty()) {
                    p.sendMessage(this.plugin.getSettings().getDisableFlyingMessage());
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void disableFlying(final PlayerToggleFlightEvent event) {
        if (!this.plugin.getSettings().disableFlying()) {
            return;
        }
        final Player player = event.getPlayer();
        if (player.isFlying()) {
            return;
        }
        if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
            return;
        }
        if (player.hasPermission("ctplus.bypass.flying")) {
            return;
        }
        final CombatCancelFlightEvent combatCancelFlightEvent = new CombatCancelFlightEvent(player);
        Bukkit.getPluginManager().callEvent((Event)combatCancelFlightEvent);
        if (combatCancelFlightEvent.isCancelled()) {
            return;
        }
        player.setAllowFlight(false);
        event.setCancelled(true);
        if (!this.plugin.getSettings().getDisableFlyingMessage().isEmpty()) {
            player.sendMessage(this.plugin.getSettings().getDisableFlyingMessage());
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void disableTeleportation(final PlayerTeleportEvent event) {
        if (!this.plugin.getSettings().disableTeleportation()) {
            return;
        }
        final Player player = event.getPlayer();
        switch (event.getCause()) {
            case ENDER_PEARL: {
                return;
            }
            case COMMAND:
            case PLUGIN:
            case UNKNOWN: {
                if (this.plugin.getSettings().untagOnPluginTeleport()) {
                    this.plugin.getTagManager().untag(player.getUniqueId());
                }
                return;
            }
            default: {
                if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
                    return;
                }
                if (player.hasPermission("ctplus.bypass.teleport")) {
                    return;
                }
                final PlayerCombatTeleportEvent playerCombatTeleportEvent = new PlayerCombatTeleportEvent(player);
                Bukkit.getPluginManager().callEvent((Event)playerCombatTeleportEvent);
                if (playerCombatTeleportEvent.isCancelled()) {
                    return;
                }
                event.setCancelled(true);
                if (!this.plugin.getSettings().getDisableTeleportationMessage().isEmpty()) {
                    player.sendMessage(this.plugin.getSettings().getDisableTeleportationMessage());
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPortalEnter(final PlayerMoveEvent event) {
        if (!this.plugin.getSettings().disableTeleportation()) {
            return;
        }
        final Player player = event.getPlayer();
        if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
            return;
        }
        if (player.hasPermission("ctplus.bypass.teleport")) {
            return;
        }
        final Location to = event.getTo();
        if (to.getBlock().getType() != Material.END_PORTAL) {
            return;
        }
        final Vector direction = event.getFrom().getDirection();
        event.setTo(event.getFrom().clone().add(direction.multiply(-2)));
        if (!this.plugin.getSettings().getDisableTeleportationMessage().isEmpty()) {
            player.sendMessage(this.plugin.getSettings().getDisableTeleportationMessage());
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onTeleportRequestResponseEvent(final TeleportRequestResponseEvent e) {
        final IUser requester = e.getRequester();
        if (!this.plugin.getTagManager().isTagged(requester.getUUID())) {
            return;
        }
        final IUser requestee = e.getRequestee();
        requestee.sendMessage(this.plugin.getSettings().getRequestAcceptMessage());
        e.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void disableCrafting(final CraftItemEvent event) {
        if (!this.plugin.getSettings().disableCrafting()) {
            return;
        }
        final HumanEntity whoClicked = event.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
            return;
        }
        if (player.hasPermission("ctplus.bypass.craft")) {
            return;
        }
        event.setCancelled(true);
        if (!this.plugin.getSettings().getDisableCraftingMessage().isEmpty()) {
            player.sendMessage(this.plugin.getSettings().getDisableCraftingMessage());
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void denySafeZoneEntry(final PlayerTeleportEvent event) {
        if (this.plugin.getSettings().denySafezoneEnderpearl() && this.plugin.getTagManager().isTagged(event.getPlayer().getUniqueId()) && event.getCause() == PlayerTeleportEvent.TeleportCause.ENDER_PEARL && !this.plugin.getHookManager().isPvpEnabledAt(event.getTo()) && this.plugin.getHookManager().isPvpEnabledAt(event.getFrom())) {
            event.setCancelled(true);
        }
    }
}
