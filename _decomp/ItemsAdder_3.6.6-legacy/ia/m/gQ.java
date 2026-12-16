// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import java.util.function.Consumer;
import org.bukkit.event.inventory.InventoryEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class gq implements U
{
    public gq(final Plugin plugin) {
        sf.a((Listener)this, plugin);
        if (iV.bt("com.destroystokyo.paper.event.inventory.PrepareGrindstoneEvent")) {
            sf.a((Listener)new gs(), plugin);
        }
        else if (iV.bt("org.bukkit.event.inventory.PrepareGrindstoneEvent")) {
            sf.a((Listener)new gt(), plugin);
        }
        else {
            sf.a((Listener)new gr(), plugin);
        }
    }
    
    static void a(final InventoryEvent inventoryEvent, final Consumer<ItemStack> consumer) {
        final Inventory inventory = inventoryEvent.getInventory();
        final ItemStack item = inventory.getItem(0);
        final ItemStack item2 = inventory.getItem(1);
        if (rm.aL(item2)) {
            a(item, inventory.getItem(2), consumer);
        }
        else {
            a(item, item2, inventory, consumer);
        }
    }
    
    static void a(final ItemStack itemStack, final ItemStack itemStack2, final Inventory inventory, final Consumer<ItemStack> consumer) {
        if (!eL.isCustomItem(itemStack) && !eL.isCustomItem(itemStack2)) {
            return;
        }
        if (!eL.a(itemStack, itemStack2)) {
            consumer.accept(rm.ph());
        }
        else {
            a(itemStack, inventory.getItem(2), consumer);
        }
    }
    
    private static void a(final ItemStack itemStack, final ItemStack itemStack2, final Consumer<ItemStack> consumer) {
        if (itemStack2 == null) {
            return;
        }
        final eL c = G.k().c(itemStack2);
        if (c == null) {
            return;
        }
        eL.a(c, itemStack2);
        if (R.dp) {
            eL.b(itemStack2, eQ.MAINHAND);
        }
        if (eT.I(itemStack2)) {
            eT.N(itemStack2);
            eT.R(itemStack2);
        }
        if (itemStack2.equals((Object)itemStack)) {
            consumer.accept(rm.ph());
        }
        else {
            consumer.accept(itemStack2);
        }
    }
}
