// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.events;

import com.froobworld.saml.data.UnfreezeReason;
import com.froobworld.saml.data.UnfreezeParameters;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class SamlPreMobUnfreezeEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    private UnfreezeParameters.Builder unfreezeParametersBuilder;
    private UnfreezeReason reason;
    
    public SamlPreMobUnfreezeEvent(final UnfreezeReason reason) {
        this.cancelled = false;
        this.unfreezeParametersBuilder = new UnfreezeParameters.Builder();
        this.reason = reason;
    }
    
    public UnfreezeParameters.Builder getUnfreezeParametersBuilder() {
        return this.unfreezeParametersBuilder;
    }
    
    public UnfreezeParameters getCurrentUnfreezeParameters() {
        return this.unfreezeParametersBuilder.build();
    }
    
    public UnfreezeReason getReason() {
        return this.reason;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean b) {
        this.cancelled = b;
    }
    
    public HandlerList getHandlers() {
        return SamlPreMobUnfreezeEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return SamlPreMobUnfreezeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
