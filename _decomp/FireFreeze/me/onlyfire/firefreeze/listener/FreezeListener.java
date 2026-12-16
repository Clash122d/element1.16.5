// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.listener;

import org.bukkit.plugin.Plugin;
import me.onlyfire.firefreeze.methods.FreezeGUI;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.event.player.PlayerItemDamageEvent;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import me.onlyfire.firefreeze.tasks.AnydeskTask;
import org.bukkit.event.EventPriority;
import me.onlyfire.firefreeze.utils.MapUtil;
import java.util.UUID;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import java.util.Iterator;
import me.onlyfire.firefreeze.utils.ColorUtil;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import me.onlyfire.firefreeze.events.PlayerFreezeQuitEvent;
import me.onlyfire.firefreeze.enums.EntryType;
import me.onlyfire.firefreeze.objects.FreezeProfile;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.ChatColor;
import org.bukkit.event.player.PlayerJoinEvent;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.event.Listener;

public class FreezeListener implements Listener
{
    private Firefreeze plugin;
    
    public FreezeListener(final Firefreeze plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        if (this.plugin.getUpdater().updateAvailable()) {
            event.getPlayer().sendMessage(ChatColor.translateAlternateColorCodes('&', "&4[FireFreeze] &cFound an update on SpigotMC! Please download it at &4https://www.spigotmc.org/resources/77105/"));
        }
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        final FreezeProfile profile = new FreezeProfile(player);
        if (profile.isFrozen()) {
            this.plugin.getConnection().addEntry(player, profile.getWhoFroze().getName(), EntryType.QUIT);
            profile.unfreeze(profile.getWhoFroze());
            final PlayerFreezeQuitEvent quitEvent = new PlayerFreezeQuitEvent(player);
            Bukkit.getPluginManager().callEvent((Event)quitEvent);
            for (final String cmds : this.plugin.getConfigFile().getStringList("freeze_settings.console_quit_command")) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), cmds.replace("{PLAYER}", player.getName()));
            }
            for (final Player pl : Bukkit.getOnlinePlayers()) {
                if (pl.hasPermission("firefreeze.staff")) {
                    pl.sendMessage(ColorUtil.colorizePAPI(player, this.plugin.getMessagesFile().getString("staff_broadcast.quit").replace("{PLAYER}", player.getName())));
                }
            }
        }
    }
    
    @EventHandler
    public void onMove(final PlayerMoveEvent event) {
        final Player player = event.getPlayer();
        final FreezeProfile profile = new FreezeProfile(player);
        if (profile.isFrozen() && this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_movements") && (event.getFrom().getX() != event.getTo().getX() || event.getFrom().getZ() != event.getTo().getZ())) {
            event.setTo(event.getFrom());
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onFreezeChat(final AsyncPlayerChatEvent event) {
        final Player player = event.getPlayer();
        if (this.plugin.getConfigFile().getBoolean("freeze_methods.freeze_chat.enable")) {
            if (this.plugin.getFrozenPlayers().containsKey(player.getUniqueId())) {
                event.setCancelled(true);
                final Player frozen = Bukkit.getPlayer((UUID)this.plugin.getFrozenPlayers().get(player.getUniqueId()));
                player.sendMessage(ColorUtil.colorizePAPI(player, this.plugin.getConfigFile().getString("freeze_methods.freeze_chat.frozen_message")).replace("{player}", player.getName()).replace("{message}", event.getMessage()));
                frozen.sendMessage(ColorUtil.colorizePAPI(frozen, this.plugin.getConfigFile().getString("freeze_methods.freeze_chat.frozen_message")).replace("{player}", player.getName()).replace("{message}", event.getMessage()));
            }
            if (this.plugin.getFrozenPlayers().containsValue(player.getUniqueId())) {
                event.setCancelled(true);
                final UUID uuid = MapUtil.getKeyFromValue(this.plugin.getFrozenPlayers(), player.getUniqueId());
                final Player staff = Bukkit.getPlayer(uuid);
                staff.sendMessage(ColorUtil.colorizePAPI(staff, this.plugin.getConfigFile().getString("freeze_methods.freeze_chat.staff_message")).replace("{player}", player.getName()).replace("{message}", event.getMessage()));
                player.sendMessage(ColorUtil.colorizePAPI(player, this.plugin.getConfigFile().getString("freeze_methods.freeze_chat.staff_message")).replace("{player}", player.getName()).replace("{message}", event.getMessage()));
            }
        }
    }
    
    @EventHandler
    public void onChat(final AsyncPlayerChatEvent event) {
        final Player player = event.getPlayer();
        final FreezeProfile profile = new FreezeProfile(player);
        if (profile.isFrozen()) {
            if (!this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_chat")) {
                if (this.plugin.getConfigFile().getBoolean("freeze_methods.anydesk_task.enable")) {
                    this.plugin.getAnydeskTask().get(player.getUniqueId()).setMessage(event.getMessage());
                }
            }
            else {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void chatDisable(final AsyncPlayerChatEvent event) {
        if (this.plugin.getConfigFile().getBoolean("freeze_methods.disable_global_chat")) {
            for (final Player players : Bukkit.getOnlinePlayers()) {
                if (this.plugin.getFrozenPlayers().containsKey(players.getUniqueId()) || this.plugin.getFrozenPlayers().containsValue(players.getUniqueId())) {
                    event.getRecipients().remove(players);
                }
            }
        }
    }
    
    @EventHandler
    public void onCommandExecute(final PlayerCommandPreprocessEvent event) {
        final Player player = event.getPlayer();
        final FreezeProfile profile = new FreezeProfile(player);
        if (profile.isFrozen() && this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_commands")) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onDrop(final PlayerDropItemEvent event) {
        final Player player = event.getPlayer();
        final FreezeProfile profile = new FreezeProfile(player);
        if (profile.isFrozen() && this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_drop")) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onInteract(final PlayerInteractEvent event) {
        final Player player = event.getPlayer();
        final FreezeProfile profile = new FreezeProfile(player);
        if (event.getItem() == null) {
            return;
        }
        if (event.getClickedBlock() == null) {
            return;
        }
        if (profile.isFrozen() && this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_interaction")) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onDamage(final EntityDamageByEntityEvent event) {
        final Entity damager = event.getDamager();
        final Entity entity = event.getEntity();
        if (entity instanceof Player) {
            final Player player = (Player)event.getEntity();
            final FreezeProfile profile = new FreezeProfile(player);
            if (profile.isFrozen() && this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_damage")) {
                event.setCancelled(true);
            }
        }
        if (damager instanceof Player) {
            final Player player = (Player)event.getDamager();
            final FreezeProfile profile = new FreezeProfile(player);
            if (profile.isFrozen() && this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_damage")) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onItemDamage(final PlayerItemDamageEvent event) {
        final Player player = event.getPlayer();
        final FreezeProfile profile = new FreezeProfile(player);
        if (profile.isFrozen() && this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_interaction")) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onDamager(final EntityDamageByBlockEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof Player) {
            final Player player = (Player)event.getEntity();
            final FreezeProfile profile = new FreezeProfile(player);
            if (profile.isFrozen() && this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_damage")) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onClick(final InventoryClickEvent event) {
        final Player player = (Player)event.getWhoClicked();
        final FreezeProfile profile = new FreezeProfile(player);
        if (event.getCurrentItem() == null) {
            return;
        }
        if (event.getClickedInventory() == null) {
            return;
        }
        if (profile.isFrozen()) {
            if (event.getView().getTitle().equals(ColorUtil.colorize(this.plugin.getConfigFile().getString("freeze_methods.gui.name")))) {
                event.setCancelled(true);
            }
            if (this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_inventory_click")) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onOpen(final InventoryOpenEvent event) {
        final Player player = (Player)event.getPlayer();
        final FreezeProfile profile = new FreezeProfile(player);
        if (profile.isFrozen() && !this.plugin.getConfigFile().getBoolean("freeze_methods.gui.enable") && this.plugin.getConfigFile().getBoolean("freeze_settings.onFreeze.disable_inventory_open")) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onClose(final InventoryCloseEvent event) {
        final Player player = (Player)event.getPlayer();
        final FreezeProfile profile = new FreezeProfile(player);
        if (event.getInventory() == null) {
            return;
        }
        if (profile.isFrozen() && event.getView().getTitle().equals(ColorUtil.colorize(this.plugin.getConfigFile().getString("freeze_methods.gui.name")))) {
            new BukkitRunnable() {
                public void run() {
                    new FreezeGUI().add(player);
                }
            }.runTaskLater((Plugin)this.plugin, 1L);
        }
    }
}
