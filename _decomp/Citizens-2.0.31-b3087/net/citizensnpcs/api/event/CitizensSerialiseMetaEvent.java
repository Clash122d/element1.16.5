// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.HandlerList;
import org.bukkit.inventory.meta.ItemMeta;
import net.citizensnpcs.api.util.DataKey;

public class CitizensSerialiseMetaEvent extends CitizensEvent
{
    private final DataKey key;
    private final ItemMeta meta;
    private static final HandlerList handlers;
    
    public CitizensSerialiseMetaEvent(final DataKey key, final ItemMeta meta) {
        this.key = key;
        this.meta = meta;
    }
    
    public HandlerList getHandlers() {
        return CitizensSerialiseMetaEvent.handlers;
    }
    
    public DataKey getKey() {
        return this.key;
    }
    
    public ItemMeta getMeta() {
        return this.meta;
    }
    
    public static HandlerList getHandlerList() {
        return CitizensSerialiseMetaEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
