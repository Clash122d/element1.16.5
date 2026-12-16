// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.listener;

import java.util.Locale;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.server.MapInitializeEvent;
import org.bukkit.event.EventHandler;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.event.world.WorldSaveEvent;
import net.william278.husksync.data.Data;
import java.util.Collection;
import net.william278.husksync.data.BukkitData;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.entity.Player;
import net.william278.husksync.user.OnlineUser;
import org.bukkit.inventory.ItemStack;
import net.william278.husksync.user.BukkitUser;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.BukkitHuskSync;
import java.util.List;
import org.bukkit.event.Listener;

public class BukkitEventListener extends EventListener implements BukkitJoinEventListener, BukkitQuitEventListener, BukkitDeathEventListener, Listener
{
    protected final List<String> blacklistedCommands;
    
    public BukkitEventListener(@NotNull final BukkitHuskSync huskSync) {
        super(huskSync);
        this.blacklistedCommands = huskSync.getSettings().getBlacklistedCommandsWhileLocked();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)huskSync);
    }
    
    @Override
    public boolean handleEvent(@NotNull final ListenerType type, @NotNull final Priority priority) {
        return this.plugin.getSettings().getEventPriority(type).equals(priority);
    }
    
    @Override
    public void handlePlayerQuit(@NotNull final BukkitUser bukkitUser) {
        final Player player = bukkitUser.getPlayer();
        if (!bukkitUser.isLocked() && !player.getItemOnCursor().getType().isAir()) {
            player.getWorld().dropItem(player.getLocation(), player.getItemOnCursor());
            player.setItemOnCursor((ItemStack)null);
        }
        super.handlePlayerQuit(bukkitUser);
    }
    
    @Override
    public void handlePlayerJoin(@NotNull final BukkitUser bukkitUser) {
        super.handlePlayerJoin(bukkitUser);
    }
    
    @Override
    public void handlePlayerDeath(@NotNull final PlayerDeathEvent event) {
        final OnlineUser user = BukkitUser.adapt(event.getEntity(), this.plugin);
        if (this.cancelPlayerEvent(user.getUuid())) {
            event.getDrops().clear();
            return;
        }
        if (!this.plugin.getSettings().doSaveOnDeath()) {
            return;
        }
        final int maxInventorySize = 41;
        if (event.getDrops().size() > 41) {
            event.getDrops().subList(41, event.getDrops().size()).clear();
        }
        super.saveOnPlayerDeath(user, BukkitData.Items.ItemArray.adapt(event.getDrops()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onWorldSave(@NotNull final WorldSaveEvent event) {
        if (!this.plugin.getSettings().doSaveOnWorldSave()) {
            return;
        }
        this.plugin.runAsync(() -> super.saveOnWorldSave((List<OnlineUser>)event.getWorld().getPlayers().stream().map(player -> BukkitUser.adapt(player, this.plugin)).collect(Collectors.toList())));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onMapInitialize(@NotNull final MapInitializeEvent event) {
        if (this.plugin.getSettings().doPersistLockedMaps() && event.getMap().isLocked()) {
            this.getPlugin().runAsync(() -> ((BukkitHuskSync)this.plugin).renderMapFromFile(event.getMap()));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onProjectileLaunch(@NotNull final ProjectileLaunchEvent event) {
        final Projectile projectile = event.getEntity();
        final ProjectileSource shooter = projectile.getShooter();
        if (shooter instanceof final Player player) {
            event.setCancelled(this.cancelPlayerEvent(player.getUniqueId()));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDropItem(@NotNull final PlayerDropItemEvent event) {
        event.setCancelled(this.cancelPlayerEvent(event.getPlayer().getUniqueId()));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPickupItem(@NotNull final EntityPickupItemEvent event) {
        final LivingEntity entity = event.getEntity();
        if (entity instanceof final Player player) {
            event.setCancelled(this.cancelPlayerEvent(player.getUniqueId()));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerInteract(@NotNull final PlayerInteractEvent event) {
        event.setCancelled(this.cancelPlayerEvent(event.getPlayer().getUniqueId()));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerInteractEntity(@NotNull final PlayerInteractEntityEvent event) {
        event.setCancelled(this.cancelPlayerEvent(event.getPlayer().getUniqueId()));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBlockPlace(@NotNull final BlockPlaceEvent event) {
        event.setCancelled(this.cancelPlayerEvent(event.getPlayer().getUniqueId()));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBlockBreak(@NotNull final BlockBreakEvent event) {
        event.setCancelled(this.cancelPlayerEvent(event.getPlayer().getUniqueId()));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInventoryOpen(@NotNull final InventoryOpenEvent event) {
        final HumanEntity player2 = event.getPlayer();
        if (player2 instanceof final Player player) {
            event.setCancelled(this.cancelPlayerEvent(player.getUniqueId()));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInventoryClick(@NotNull final InventoryClickEvent event) {
        event.setCancelled(this.cancelPlayerEvent(event.getWhoClicked().getUniqueId()));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCraftItem(@NotNull final PrepareItemCraftEvent event) {
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerTakeDamage(@NotNull final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final Player player) {
            event.setCancelled(this.cancelPlayerEvent(player.getUniqueId()));
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onPermissionCommand(@NotNull final PlayerCommandPreprocessEvent event) {
        final String[] commandArgs = event.getMessage().substring(1).split(" ");
        final String commandLabel = commandArgs[0].toLowerCase(Locale.ENGLISH);
        if (this.blacklistedCommands.contains("*") || this.blacklistedCommands.contains(commandLabel)) {
            event.setCancelled(this.cancelPlayerEvent(event.getPlayer().getUniqueId()));
        }
    }
    
    @NotNull
    @Override
    public HuskSync getPlugin() {
        return this.plugin;
    }
}
