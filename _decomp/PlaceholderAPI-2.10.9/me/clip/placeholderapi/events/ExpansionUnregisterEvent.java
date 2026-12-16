// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.events;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public final class ExpansionUnregisterEvent extends Event
{
    @NotNull
    private static final HandlerList HANDLERS;
    @NotNull
    private final PlaceholderExpansion expansion;
    
    public ExpansionUnregisterEvent(@NotNull final PlaceholderExpansion expansion) {
        this.expansion = expansion;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return ExpansionUnregisterEvent.HANDLERS;
    }
    
    @NotNull
    public PlaceholderExpansion getExpansion() {
        return this.expansion;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return ExpansionUnregisterEvent.HANDLERS;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
