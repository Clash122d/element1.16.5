// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class CitizensDeserialiseMetaEvent extends Event
{
    private final ItemStack itemstack;
    private final DataKey key;
    private static final HandlerList handlers;
    
    public CitizensDeserialiseMetaEvent(final DataKey key, final ItemStack itemstack) {
        this.key = key;
        this.itemstack = itemstack;
    }
    
    public HandlerList getHandlers() {
        return CitizensDeserialiseMetaEvent.handlers;
    }
    
    public ItemStack getItemStack() {
        return this.itemstack;
    }
    
    public DataKey getKey() {
        return this.key;
    }
    
    public static HandlerList getHandlerList() {
        return CitizensDeserialiseMetaEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
