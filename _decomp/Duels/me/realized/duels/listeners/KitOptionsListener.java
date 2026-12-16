// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import org.bukkit.event.entity.EntityDamageByEntityEvent;
import me.realized.duels.api.event.match.MatchEndEvent;
import org.bukkit.entity.Entity;
import me.realized.duels.util.metadata.MetadataUtil;
import me.realized.duels.api.event.match.MatchStartEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import me.realized.duels.util.PlayerUtil;
import org.bukkit.event.Event;
import me.realized.duels.util.compat.Items;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.block.Block;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import me.realized.duels.arena.MatchImpl;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.util.compat.CompatUtil;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import org.bukkit.event.Listener;

public class KitOptionsListener implements Listener
{
    private static final String METADATA_KEY = "Duels-MaxNoDamageTicks";
    private final DuelsPlugin plugin;
    private final Config config;
    private final ArenaManagerImpl arenaManager;
    
    public KitOptionsListener(final DuelsPlugin plugin) {
        this.plugin = plugin;
        this.config = plugin.getConfiguration();
        this.arenaManager = plugin.getArenaManager();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        Bukkit.getPluginManager().registerEvents((Listener)(CompatUtil.isPre1_14() ? new ComboPre1_14Listener() : new ComboPost1_14Listener()), (Plugin)plugin);
    }
    
    private boolean isEnabled(final ArenaImpl arena, final KitImpl.Characteristic characteristic) {
        final MatchImpl match = arena.getMatch();
        return match != null && match.getKit() != null && match.getKit().hasCharacteristic(characteristic);
    }
    
    @EventHandler
    public void on(final EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) {
            return;
        }
        final Player player = (Player)event.getEntity();
        final ArenaImpl arena = this.arenaManager.get(player);
        if (arena == null || !this.isEnabled(arena, KitImpl.Characteristic.SUMO)) {
            return;
        }
        event.setDamage(0.0);
    }
    
    @EventHandler
    public void on(final PlayerMoveEvent event) {
        final Player player = event.getPlayer();
        final ArenaImpl arena = this.arenaManager.get(player);
        if (player.isDead() || arena == null || !this.isEnabled(arena, KitImpl.Characteristic.SUMO) || arena.isEndGame()) {
            return;
        }
        final Block block = event.getFrom().getBlock();
        if (!block.getType().name().contains("WATER") && !block.getType().name().contains("LAVA")) {
            return;
        }
        player.setHealth(0.0);
    }
    
    @EventHandler
    public void on(final PlayerInteractEvent event) {
        if (!event.hasItem() || !event.getAction().name().contains("RIGHT")) {
            return;
        }
        final Player player = event.getPlayer();
        final ArenaImpl arena = this.arenaManager.get(player);
        if (arena == null || !this.isEnabled(arena, KitImpl.Characteristic.SOUP)) {
            return;
        }
        final ItemStack item = event.getItem();
        if (item == null || item.getType() != Items.MUSHROOM_SOUP) {
            return;
        }
        event.setUseItemInHand(Event.Result.DENY);
        if (this.config.isSoupCancelIfAlreadyFull() && player.getHealth() == PlayerUtil.getMaxHealth(player)) {
            return;
        }
        final ItemStack bowl = this.config.isSoupRemoveEmptyBowl() ? null : new ItemStack(Material.BOWL);
        if (CompatUtil.isPre1_10()) {
            player.getInventory().setItem(player.getInventory().getHeldItemSlot(), bowl);
        }
        else if (event.getHand() == EquipmentSlot.OFF_HAND) {
            player.getInventory().setItemInOffHand(bowl);
        }
        else {
            player.getInventory().setItemInMainHand(bowl);
        }
        final double regen = this.config.getSoupHeartsToRegen() * 2.0;
        final double oldHealth = player.getHealth();
        final double maxHealth = PlayerUtil.getMaxHealth(player);
        player.setHealth(Math.min(oldHealth + regen, maxHealth));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void on(final EntityRegainHealthEvent event) {
        if (!(event.getEntity() instanceof Player) || (event.getRegainReason() != EntityRegainHealthEvent.RegainReason.SATIATED && event.getRegainReason() != EntityRegainHealthEvent.RegainReason.REGEN)) {
            return;
        }
        final Player player = (Player)event.getEntity();
        final ArenaImpl arena = this.arenaManager.get(player);
        if (arena == null || !this.isEnabled(arena, KitImpl.Characteristic.UHC)) {
            return;
        }
        event.setCancelled(true);
    }
    
    private class ComboPre1_14Listener implements Listener
    {
        @EventHandler
        public void on(final MatchStartEvent event) {
            final ArenaImpl arena = KitOptionsListener.this.arenaManager.get(event.getMatch().getArena().getName());
            if (arena == null || !KitOptionsListener.this.isEnabled(arena, KitImpl.Characteristic.COMBO)) {
                return;
            }
            for (final Player player : event.getPlayers()) {
                MetadataUtil.put((Plugin)KitOptionsListener.this.plugin, (Entity)player, "Duels-MaxNoDamageTicks", player.getMaximumNoDamageTicks());
                player.setMaximumNoDamageTicks(0);
            }
        }
        
        @EventHandler
        public void on(final MatchEndEvent event) {
            final ArenaImpl arena = KitOptionsListener.this.arenaManager.get(event.getMatch().getArena().getName());
            if (arena == null || !KitOptionsListener.this.isEnabled(arena, KitImpl.Characteristic.COMBO)) {
                return;
            }
            final MatchImpl match = arena.getMatch();
            if (match == null) {
                return;
            }
            match.getAllPlayers().forEach(player -> {
                final Object value = MetadataUtil.removeAndGet((Plugin)KitOptionsListener.this.plugin, (Entity)player, "Duels-MaxNoDamageTicks");
                if (value != null) {
                    player.setMaximumNoDamageTicks((int)value);
                }
            });
        }
    }
    
    private class ComboPost1_14Listener implements Listener
    {
        @EventHandler
        public void on(final EntityDamageByEntityEvent event) {
            if (!(event.getEntity() instanceof Player)) {
                return;
            }
            final Player player = (Player)event.getEntity();
            final ArenaImpl arena = KitOptionsListener.this.arenaManager.get(player);
            if (arena == null || !KitOptionsListener.this.isEnabled(arena, KitImpl.Characteristic.COMBO)) {
                return;
            }
            KitOptionsListener.this.plugin.doSyncAfter(() -> player.setNoDamageTicks(0), 1L);
        }
    }
}
