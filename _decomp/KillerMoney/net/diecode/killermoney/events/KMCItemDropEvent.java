// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import net.diecode.killermoney.objects.CItem;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMCItemDropEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final CItem cItem;
    private final ItemStack itemStack;
    private final Player killer;
    private final LivingEntity victim;
    private Location location;
    private boolean cancelled;
    
    public KMCItemDropEvent(final CItem cItem, final ItemStack itemStack, final Player killer, final LivingEntity victim, final Location location) {
        this.cItem = cItem;
        this.itemStack = itemStack;
        this.killer = killer;
        this.victim = victim;
        this.location = location;
    }
    
    public HandlerList getHandlers() {
        return KMCItemDropEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMCItemDropEvent.handlers;
    }
    
    public CItem getCItem() {
        return this.cItem;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public Player getKiller() {
        return this.killer;
    }
    
    public LivingEntity getVictim() {
        return this.victim;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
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
