// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMMoneyItemDropEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final ItemStack itemStack;
    private final Location location;
    private boolean cancelled;
    
    public KMMoneyItemDropEvent(final ItemStack itemStack, final Location location) {
        this.itemStack = itemStack;
        this.location = location;
    }
    
    public HandlerList getHandlers() {
        return KMMoneyItemDropEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMMoneyItemDropEvent.handlers;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
