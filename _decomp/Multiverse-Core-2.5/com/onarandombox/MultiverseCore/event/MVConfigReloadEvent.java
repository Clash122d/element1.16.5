// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.event;

import org.bukkit.event.HandlerList;
import java.util.List;
import org.bukkit.event.Event;

public class MVConfigReloadEvent extends Event
{
    private List<String> configsLoaded;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public MVConfigReloadEvent(final List<String> configsLoaded) {
        this.configsLoaded = configsLoaded;
    }
    
    public HandlerList getHandlers() {
        return MVConfigReloadEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return MVConfigReloadEvent.HANDLERS;
    }
    
    public void addConfig(final String config) {
        this.configsLoaded.add(config);
    }
    
    public List<String> getAllConfigsLoaded() {
        return this.configsLoaded;
    }
}
