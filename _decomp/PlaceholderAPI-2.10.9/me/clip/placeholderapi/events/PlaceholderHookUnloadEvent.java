// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.events;

import me.clip.placeholderapi.PlaceholderHook;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

@Deprecated
public final class PlaceholderHookUnloadEvent extends Event
{
    @NotNull
    private static final HandlerList HANDLERS;
    @NotNull
    private final String plugin;
    @NotNull
    private final PlaceholderHook placeholderHook;
    
    public PlaceholderHookUnloadEvent(@NotNull final String plugin, @NotNull final PlaceholderHook placeholderHook) {
        this.plugin = plugin;
        this.placeholderHook = placeholderHook;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PlaceholderHookUnloadEvent.HANDLERS;
    }
    
    @NotNull
    public String getHookName() {
        return this.plugin;
    }
    
    @NotNull
    public PlaceholderHook getHook() {
        return this.placeholderHook;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlaceholderHookUnloadEvent.HANDLERS;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
