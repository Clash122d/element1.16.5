// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.event;

import java.util.Iterator;
import org.bukkit.event.inventory.InventoryDragEvent;

public enum DragType
{
    INVENTORY, 
    OWN_INVENTORY, 
    ALL_INVENTORIES;
    
    public static DragType getDragType(final InventoryDragEvent event) {
        DragType dragType = null;
        final int size = event.getInventory().getSize();
        for (final int slot : event.getRawSlots()) {
            final boolean isOwnInventory = slot >= size;
            if (isOwnInventory) {
                if (dragType == DragType.INVENTORY) {
                    return DragType.ALL_INVENTORIES;
                }
                dragType = DragType.OWN_INVENTORY;
            }
            else {
                if (dragType == DragType.OWN_INVENTORY) {
                    return DragType.ALL_INVENTORIES;
                }
                dragType = DragType.INVENTORY;
            }
        }
        return dragType;
    }
}
