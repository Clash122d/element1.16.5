// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.events;

import com.froobworld.saml.config.SamlConfiguration;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class SamlConfigReloadEvent extends Event
{
    private static final HandlerList handlers;
    private SamlConfiguration config;
    private SamlConfiguration advancedConfig;
    private SamlConfiguration messages;
    
    public SamlConfigReloadEvent(final SamlConfiguration config, final SamlConfiguration advancedConfig, final SamlConfiguration messages) {
        this.config = config;
        this.advancedConfig = advancedConfig;
        this.messages = messages;
    }
    
    public SamlConfiguration getConfig() {
        return this.config;
    }
    
    public SamlConfiguration getAdvancedConfig() {
        return this.advancedConfig;
    }
    
    public SamlConfiguration getMessages() {
        return this.messages;
    }
    
    public HandlerList getHandlers() {
        return SamlConfigReloadEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return SamlConfigReloadEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
