// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.events;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public final class ExpansionRegisterEvent extends Event implements Cancellable
{
    @NotNull
    private static final HandlerList HANDLERS;
    @NotNull
    private final PlaceholderExpansion expansion;
    private boolean cancelled;
    
    public ExpansionRegisterEvent(@NotNull final PlaceholderExpansion expansion) {
        this.expansion = expansion;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return ExpansionRegisterEvent.HANDLERS;
    }
    
    @NotNull
    public PlaceholderExpansion getExpansion() {
        return this.expansion;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return ExpansionRegisterEvent.HANDLERS;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
