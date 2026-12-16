// 
// Decompiled by Procyon v0.6.0
// 

package fr.mrmicky.fastinv;

import java.util.function.Consumer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.Objects;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.atomic.AtomicBoolean;

public final class FastInvManager
{
    private static final AtomicBoolean REGISTER;
    
    public static void register(final Plugin plugin) {
        Objects.requireNonNull(plugin, "plugin");
        if (FastInvManager.REGISTER.getAndSet(true)) {
            throw new IllegalStateException("FastInv is already registered");
        }
        Bukkit.getPluginManager().registerEvents((Listener)new Listener() {
            @EventHandler(priority = EventPriority.LOW)
            public void onInventoryClick(final InventoryClickEvent e) {
                if (e.getInventory().getHolder() instanceof FastInv && e.getClickedInventory() != null) {
                    final FastInv inv = (FastInv)e.getInventory().getHolder();
                    final boolean wasCancelled = e.isCancelled();
                    e.setCancelled(true);
                    inv.handleClick(e);
                    if (!wasCancelled && !e.isCancelled()) {
                        e.setCancelled(false);
                    }
                }
            }
            
            @EventHandler
            public void onInventoryOpen(final InventoryOpenEvent e) {
                if (e.getInventory().getHolder() instanceof FastInv) {
                    final FastInv inv = (FastInv)e.getInventory().getHolder();
                    inv.handleOpen(e);
                }
            }
            
            @EventHandler
            public void onInventoryClose(final InventoryCloseEvent e) {
                if (e.getInventory().getHolder() instanceof FastInv) {
                    final FastInv inv = (FastInv)e.getInventory().getHolder();
                    if (inv.handleClose(e)) {
                        Bukkit.getScheduler().runTask(plugin, () -> inv.open((Player)e.getPlayer()));
                    }
                }
            }
            
            @EventHandler
            public void onPluginDisable(final PluginDisableEvent e) {
                if (e.getPlugin() == plugin) {
                    FastInvManager.closeAll();
                    FastInvManager.REGISTER.set(false);
                }
            }
        }, plugin);
    }
    
    public static void closeAll() {
        Bukkit.getOnlinePlayers().stream().filter(p -> p.getOpenInventory().getTopInventory().getHolder() instanceof FastInv).forEach(HumanEntity::closeInventory);
    }
    
    static {
        REGISTER = new AtomicBoolean(false);
    }
}
