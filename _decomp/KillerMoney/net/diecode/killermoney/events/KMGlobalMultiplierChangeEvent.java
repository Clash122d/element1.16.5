// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import net.diecode.killermoney.functions.MultiplierHandler;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMGlobalMultiplierChangeEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private double newValue;
    private int minute;
    private final CommandSender sender;
    private boolean cancelled;
    
    public KMGlobalMultiplierChangeEvent(final double newValue, final int minute, final CommandSender sender) {
        this.newValue = newValue;
        this.minute = minute;
        this.sender = sender;
    }
    
    public HandlerList getHandlers() {
        return KMGlobalMultiplierChangeEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMGlobalMultiplierChangeEvent.handlers;
    }
    
    public double getCurrentValue() {
        return MultiplierHandler.getGlobalMultiplier();
    }
    
    public double getNewValue() {
        return this.newValue;
    }
    
    public void setNewValue(final double newValue) {
        this.newValue = newValue;
    }
    
    public int getMinute() {
        return this.minute;
    }
    
    public void setMinute(final int minute) {
        this.minute = minute;
    }
    
    public CommandSender getSender() {
        return this.sender;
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
