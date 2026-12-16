// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.listeners;

import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.inventory.InventoryCreativeEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventPriority;
import java.util.function.Predicate;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import com.destroystokyo.paper.event.player.PlayerPostRespawnEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventHandler;
import dev.lone.itemsadder.api.CustomStack;
import dev.lone.itemsadder.api.Events.ItemsAdderLoadDataEvent;
import org.bukkit.inventory.PlayerInventory;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import ru.elementcraft.abilitieshud.AbilitiesHud;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Listener;

public class BookListener implements Listener
{
    private static final int BOOK_SLOT = 17;
    private static final String BOOK_ID = "korra_abilities:elements_book";
    private ItemStack bookStack;
    
    public BookListener() {
        Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)AbilitiesHud.getInstance(), () -> {
            if (this.bookStack != null) {
                final ItemStack bookStack = this.bookStack.clone();
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Player player = iterator.next();
                    final PlayerInventory inventory = player.getInventory();
                    final ItemStack itemStack = inventory.getItem(17);
                    if (this.isBook(itemStack)) {
                        continue;
                    }
                    else {
                        inventory.setItem(17, bookStack);
                        if (itemStack != null) {
                            final int emptySlot = inventory.firstEmpty();
                            if (emptySlot != -1) {
                                inventory.setItem(emptySlot, itemStack);
                            }
                            else {
                                Bukkit.getScheduler().runTask((Plugin)AbilitiesHud.getInstance(), () -> player.getWorld().dropItemNaturally(player.getLocation(), itemStack));
                            }
                        }
                        player.updateInventory();
                    }
                }
            }
        }, 1L, 1L);
    }
    
    @EventHandler
    public void onItemsAdderLoaded(final ItemsAdderLoadDataEvent e) {
        this.bookStack = CustomStack.getInstance("korra_abilities:elements_book").getItemStack();
        final ItemStack clone = this.bookStack.clone();
        for (final Player p : Bukkit.getOnlinePlayers()) {
            p.getInventory().setItem(17, clone);
        }
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent e) {
        if (this.bookStack != null) {
            e.getPlayer().getInventory().setItem(17, this.bookStack);
        }
    }
    
    @EventHandler
    public void onRespawn(final PlayerPostRespawnEvent e) {
        if (this.bookStack == null) {
            return;
        }
        final Player p = e.getPlayer();
        Bukkit.getScheduler().runTaskLater((Plugin)AbilitiesHud.getInstance(), () -> p.getInventory().setItem(17, this.bookStack), 1L);
    }
    
    @EventHandler
    public void onDrop(final PlayerDropItemEvent e) {
        if (this.isBook(e.getItemDrop().getItemStack())) {
            e.setCancelled(true);
            e.getPlayer().getInventory().setItem(17, this.bookStack.clone());
            e.getPlayer().updateInventory();
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onDeath(final PlayerDeathEvent e) {
        e.getDrops().removeIf(this::isBook);
    }
    
    @EventHandler
    public void onDrag(final InventoryDragEvent e) {
        if (this.isBook(e.getCursor()) || this.isBook(e.getOldCursor())) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onCreative(final InventoryCreativeEvent e) {
        if (this.isBook(e.getCursor()) || this.isBook(e.getCurrentItem())) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onMoveItem(final InventoryMoveItemEvent e) {
        if (this.isBook(e.getItem())) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onInventoryClick(final InventoryClickEvent e) {
        final HumanEntity whoClicked = e.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player p = (Player)whoClicked;
        if (!this.isBook(e.getCurrentItem())) {
            return;
        }
        e.setCancelled(true);
        this.runCommand(p);
    }
    
    @EventHandler
    public void onInteract(final PlayerInteractEvent e) {
        if (e.getAction() != Action.RIGHT_CLICK_AIR && e.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        if (!this.isBook(e.getItem())) {
            return;
        }
        e.setCancelled(true);
        final Player p = e.getPlayer();
        this.runCommand(p);
    }
    
    private boolean isBook(final ItemStack item) {
        if (item == null) {
            return false;
        }
        final CustomStack cs = CustomStack.byItemStack(item);
        return cs != null && "elements_book".equalsIgnoreCase(cs.getId());
    }
    
    private void runCommand(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bPlayer == null) {
            return;
        }
        Bukkit.dispatchCommand((CommandSender)player, "b");
    }
}
