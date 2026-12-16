// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.inventory;

import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.Inventory;

public interface InventoryUtil
{
    void sendFakeTitle(final Inventory p0, final Component p1);
    
    void flushInv(final Player p0);
    
    void disableAutoFlush(final Player p0);
    
    void enableAutoFlush(final Player p0);
    
    default void setPacketItem(final Inventory inventory, final Player player, final ItemStack itemStack, final int slot) {
        throw new UnsupportedOperationException();
    }
}
