// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.events;

import com.froobworld.saml.data.FreezeReason;
import com.froobworld.saml.data.FreezeParameters;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class SamlPreMobFreezeEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    private FreezeParameters.Builder freezeParametersBuilder;
    private FreezeReason reason;
    
    public SamlPreMobFreezeEvent(final FreezeReason reason) {
        this.cancelled = false;
        this.freezeParametersBuilder = new FreezeParameters.Builder();
        this.reason = reason;
    }
    
    public FreezeParameters.Builder getFreezeParametersBuilder() {
        return this.freezeParametersBuilder;
    }
    
    public FreezeParameters getCurrentFreezeParameters() {
        return this.freezeParametersBuilder.build();
    }
    
    public FreezeReason getReason() {
        return this.reason;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean b) {
        this.cancelled = b;
    }
    
    public HandlerList getHandlers() {
        return SamlPreMobFreezeEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return SamlPreMobFreezeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
