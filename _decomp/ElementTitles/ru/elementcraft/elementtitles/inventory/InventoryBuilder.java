// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.inventory;

import lombok.Generated;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.entity.Player;
import java.util.concurrent.ConcurrentMap;

public class InventoryBuilder
{
    private static final ConcurrentMap<Player, InventoryBuilder> inventory;
    private static Listener listener;
    private final String title;
    private final Plugin plugin;
    private final Inventory inv;
    private final ConcurrentMap<Integer, ItemStack> positions;
    private final ConcurrentMap<ItemStack, Runnable> items;
    private final ConcurrentMap<Player, BukkitTask> update;
    
    public InventoryBuilder(final String title, final int rows, final Plugin plugin) {
        this.title = title;
        this.inv = Bukkit.createInventory((InventoryHolder)null, rows, title);
        this.items = new ConcurrentHashMap<ItemStack, Runnable>();
        this.positions = new ConcurrentHashMap<Integer, ItemStack>();
        this.update = new ConcurrentHashMap<Player, BukkitTask>();
        this.plugin = plugin;
        this.events();
    }
    
    public static ConcurrentMap<Player, InventoryBuilder> getInvs() {
        return InventoryBuilder.inventory;
    }
    
    public InventoryBuilder setItem(final ItemStack item, final int position, final Runnable run) {
        if (run != null && !this.items.containsKey(item)) {
            this.items.put(item, run);
        }
        this.setItem(item, position);
        return this;
    }
    
    public InventoryBuilder setItem(final ItemStack item, final int position) {
        if (!this.positions.containsKey(position)) {
            this.positions.put(position, item);
        }
        this.inv.setItem(position, item);
        return this;
    }
    
    public ConcurrentMap<Player, BukkitTask> getUpds() {
        return this.update;
    }
    
    public InventoryBuilder startUpdate(final Player player, final BukkitTask task) {
        this.update.put(player, task);
        this.openInventory(player);
        return this;
    }
    
    public void openInventory(final Player player) {
        InventoryBuilder.inventory.put(player, this);
        player.openInventory(this.inv);
    }
    
    public void next(final int position) {
        if (this.items.get(this.positions.get(position)) == null) {
            return;
        }
        this.items.get(this.positions.get(position)).run();
    }
    
    private void events() {
        if (InventoryBuilder.listener != null) {
            return;
        }
        InventoryBuilder.listener = (Listener)new Listener() {
            @EventHandler(ignoreCancelled = true)
            public void onClick(final InventoryClickEvent e) {
                final HumanEntity whoClicked = e.getWhoClicked();
                if (!(whoClicked instanceof Player)) {
                    return;
                }
                final Player player = (Player)whoClicked;
                final InventoryBuilder builder = InventoryBuilder.getInvs().get(player);
                if (builder == null) {
                    return;
                }
                if (e.getWhoClicked().getOpenInventory().getTitle().equals(builder.getTitle())) {
                    e.setCancelled(true);
                    for (final Integer slot : builder.getPositions().keySet()) {
                        if (e.getSlot() == slot) {
                            builder.next(slot);
                        }
                    }
                }
            }
            
            @EventHandler
            public void onClose(final InventoryCloseEvent e) {
                final HumanEntity player2 = e.getPlayer();
                if (!(player2 instanceof Player)) {
                    return;
                }
                final Player player = (Player)player2;
                final InventoryBuilder builder = InventoryBuilder.getInvs().get(player);
                if (builder == null) {
                    return;
                }
                final BukkitTask bukkitTask = builder.getUpds().get(player);
                if (bukkitTask != null) {
                    bukkitTask.cancel();
                    builder.getUpds().clear();
                }
            }
            
            @EventHandler
            public void onCloseOut(final PlayerQuitEvent e) {
                final Player p = e.getPlayer();
                p.closeInventory();
            }
        };
        Bukkit.getPluginManager().registerEvents(InventoryBuilder.listener, this.plugin);
    }
    
    @Generated
    public String getTitle() {
        return this.title;
    }
    
    @Generated
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @Generated
    public Inventory getInv() {
        return this.inv;
    }
    
    @Generated
    public ConcurrentMap<Integer, ItemStack> getPositions() {
        return this.positions;
    }
    
    @Generated
    public ConcurrentMap<ItemStack, Runnable> getItems() {
        return this.items;
    }
    
    @Generated
    public ConcurrentMap<Player, BukkitTask> getUpdate() {
        return this.update;
    }
    
    static {
        inventory = new ConcurrentHashMap<Player, InventoryBuilder>();
        InventoryBuilder.listener = null;
    }
}
