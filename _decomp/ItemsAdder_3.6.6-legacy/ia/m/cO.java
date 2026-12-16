// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.MerchantInventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryCloseEvent;
import dev.lone.itemsadder.api.Events.CustomBlockInteractEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemFrame;
import org.bukkit.Material;
import org.bukkit.event.Event$Result;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.command.CommandSender;
import dev.lone.itemsadder.a;
import dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins.ProtectionPlugins;
import org.bukkit.entity.ArmorStand;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import java.util.WeakHashMap;

public class co implements U
{
    private final G oF;
    final WeakHashMap<Player, bQ> oG;
    
    public co(final Plugin plugin, final G of) {
        this.oG = new WeakHashMap<Player, bQ>();
        this.oF = of;
        sf.a((Listener)this, plugin);
    }
    
    public boolean Q(final Player key) {
        return this.oG.containsKey(key);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void d(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent) {
        if (rm.b((PlayerInteractEntityEvent)playerInteractAtEntityEvent)) {
            return;
        }
        if (playerInteractAtEntityEvent.getPlayer().isSneaking()) {
            return;
        }
        if (!(playerInteractAtEntityEvent.getRightClicked() instanceof ArmorStand)) {
            return;
        }
        if (!ProtectionPlugins.canInteract_tradeMachineArmorstand(playerInteractAtEntityEvent)) {
            return;
        }
        final ItemStack helmet = ((ArmorStand)playerInteractAtEntityEvent.getRightClicked()).getHelmet();
        if (helmet == null) {
            return;
        }
        if (!eL.isCustomItem(helmet)) {
            return;
        }
        final eL c = G.k().c(helmet);
        if (c == null) {
            return;
        }
        if (!c.uu.aJ("furniture_trade_machine")) {
            return;
        }
        playerInteractAtEntityEvent.setCancelled(true);
        final bE value = (bE)c.uu.aK("furniture_trade_machine");
        if (!a.a((CommandSender)playerInteractAtEntityEvent.getPlayer(), value.getPermission())) {
            return;
        }
        this.oG.put(playerInteractAtEntityEvent.getPlayer(), value);
        value.P(playerInteractAtEntityEvent.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void d(final PlayerInteractEvent playerInteractEvent) {
        if (rm.o(playerInteractEvent)) {
            return;
        }
        if (playerInteractEvent.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        if (playerInteractEvent.getPlayer().isSneaking()) {
            return;
        }
        if (playerInteractEvent.useInteractedBlock() == Event$Result.DENY) {
            return;
        }
        if (playerInteractEvent.getClickedBlock().getType() != Material.BARRIER) {
            return;
        }
        final Entity o = bx.O(playerInteractEvent.getPlayer());
        if (o == null) {
            return;
        }
        if (!ProtectionPlugins.canInteract_tradeMachineArmorstand(playerInteractEvent.getPlayer(), o, playerInteractEvent.isCancelled())) {
            return;
        }
        ItemStack itemStack;
        if (o instanceof ArmorStand) {
            itemStack = ((ArmorStand)o).getHelmet();
        }
        else {
            itemStack = ((ItemFrame)o).getItem();
        }
        if (!eL.isCustomItem(itemStack)) {
            return;
        }
        final eL c = this.oF.c(itemStack);
        if (!c.uu.aJ("furniture_trade_machine")) {
            return;
        }
        playerInteractEvent.setCancelled(true);
        final bE value = (bE)c.uu.aK("furniture_trade_machine");
        if (!a.a((CommandSender)playerInteractEvent.getPlayer(), value.getPermission())) {
            return;
        }
        this.oG.put(playerInteractEvent.getPlayer(), value);
        value.P(playerInteractEvent.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void a(final CustomBlockInteractEvent customBlockInteractEvent) {
        if (customBlockInteractEvent.getPlayer().isSneaking()) {
            return;
        }
        if (this.oF.bj.Y(customBlockInteractEvent.getPlayer())) {
            return;
        }
        final by value = (by)customBlockInteractEvent.internal.uu.aK("block_trade_machine");
        if (value != null) {
            if (!ProtectionPlugins.canInteract_tradeMachineBlock(customBlockInteractEvent)) {
                return;
            }
            if (!a.a((CommandSender)customBlockInteractEvent.getPlayer(), value.getPermission())) {
                return;
            }
            this.oG.put(customBlockInteractEvent.getPlayer(), value);
            value.P(customBlockInteractEvent.getPlayer());
        }
    }
    
    @EventHandler
    void a(final InventoryCloseEvent inventoryCloseEvent) {
        if (inventoryCloseEvent.getInventory().getType() != InventoryType.MERCHANT) {
            return;
        }
        this.oG.remove(inventoryCloseEvent.getPlayer());
    }
    
    @EventHandler
    void a(final PlayerQuitEvent playerQuitEvent) {
        this.oG.remove(playerQuitEvent.getPlayer());
    }
    
    @EventHandler(ignoreCancelled = true)
    void c(final InventoryClickEvent inventoryClickEvent) {
        if (inventoryClickEvent.getInventory().getType() != InventoryType.MERCHANT) {
            return;
        }
        if (!this.oG.containsKey(inventoryClickEvent.getWhoClicked())) {
            return;
        }
        if (inventoryClickEvent.getSlot() != 2) {
            return;
        }
        final ItemStack itemStack = inventoryClickEvent.getInventory().getStorageContents()[2];
        if (itemStack == null) {
            return;
        }
        final ItemStack itemStack2 = inventoryClickEvent.getInventory().getStorageContents()[0];
        final ItemStack itemStack3 = inventoryClickEvent.getInventory().getStorageContents()[1];
        if (this.a(inventoryClickEvent, itemStack2, itemStack3)) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        inventoryClickEvent.getInventory().setItem(2, this.b(itemStack3, this.b(itemStack2, itemStack)));
    }
    
    private boolean a(final InventoryClickEvent inventoryClickEvent, final ItemStack itemStack, final ItemStack itemStack2) {
        final MerchantRecipe selectedRecipe = ((MerchantInventory)inventoryClickEvent.getInventory()).getSelectedRecipe();
        final eS es = new eS(selectedRecipe.getIngredients().get(0));
        if (selectedRecipe.getIngredients().size() == 1) {
            if (itemStack != null) {
                if (!this.a(itemStack, es)) {
                    return true;
                }
            }
            else if (itemStack2 != null && !this.a(itemStack2, es)) {
                return true;
            }
        }
        else {
            if (!this.a(itemStack, es)) {
                return true;
            }
            if (!this.a(itemStack2, new eS((ItemStack)selectedRecipe.getIngredients().get(1)))) {
                return true;
            }
        }
        return false;
    }
    
    private boolean a(final ItemStack itemStack, final eS es) {
        return (!es.hd() || es.E(itemStack)) && (es.hd() || !eL.isCustomItem(itemStack));
    }
    
    ItemStack b(final ItemStack itemStack, final ItemStack itemStack2) {
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return itemStack2;
        }
        final eL c = G.k().c(itemStack2);
        if (c != null && c.uE) {
            return itemStack2;
        }
        for (final Map.Entry<Object, V> entry : itemStack.getEnchantments().entrySet()) {
            if (c != null && c.gG() != null && c.gG().contains(entry.getKey())) {
                continue;
            }
            itemStack2.addEnchantment((Enchantment)entry.getKey(), (int)entry.getValue());
        }
        return itemStack2;
    }
}
