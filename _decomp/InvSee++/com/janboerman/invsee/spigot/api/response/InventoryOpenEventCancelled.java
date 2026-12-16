// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.Objects;
import org.bukkit.event.inventory.InventoryOpenEvent;

public class InventoryOpenEventCancelled implements NotOpenedReason
{
    @Deprecated
    static final InventoryOpenEventCancelled INSTANCE;
    private final InventoryOpenEvent event;
    
    InventoryOpenEventCancelled(final InventoryOpenEvent event) {
        this.event = event;
    }
    
    @Override
    public String toString() {
        return "Inventory open event was cancelled";
    }
    
    public InventoryOpenEvent getEvent() {
        return this.event;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof InventoryOpenEventCancelled)) {
            return false;
        }
        final InventoryOpenEventCancelled that = (InventoryOpenEventCancelled)o;
        return Objects.equals(this.getEvent(), that.getEvent());
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getEvent());
    }
    
    static {
        INSTANCE = new InventoryOpenEventCancelled(null);
    }
}
