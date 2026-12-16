// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.event;

import org.bukkit.event.HandlerList;
import org.bukkit.command.CommandSender;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MVWorldPropertyChangeEvent<T> extends Event implements Cancellable
{
    private MultiverseWorld world;
    private CommandSender changer;
    private boolean isCancelled;
    private String name;
    private T value;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public MVWorldPropertyChangeEvent(final MultiverseWorld world, final CommandSender changer, final String name, final T value) {
        this.isCancelled = false;
        this.world = world;
        this.changer = changer;
        this.name = name;
        this.value = value;
    }
    
    public HandlerList getHandlers() {
        return MVWorldPropertyChangeEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return MVWorldPropertyChangeEvent.HANDLERS;
    }
    
    public String getPropertyName() {
        return this.name;
    }
    
    @Deprecated
    public String getNewValue() {
        return this.value.toString();
    }
    
    public T getTheNewValue() {
        return this.value;
    }
    
    @Deprecated
    public void setNewValue(final String value) {
        throw new UnsupportedOperationException();
    }
    
    public void setTheNewValue(final T value) {
        this.value = value;
    }
    
    public MultiverseWorld getWorld() {
        return this.world;
    }
    
    public CommandSender getCommandSender() {
        return this.changer;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.isCancelled = cancelled;
    }
}
