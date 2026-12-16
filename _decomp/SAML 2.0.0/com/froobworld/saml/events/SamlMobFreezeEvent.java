// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.events;

import com.froobworld.saml.data.FreezeReason;
import com.froobworld.saml.data.FreezeParameters;
import org.bukkit.entity.LivingEntity;
import java.util.List;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class SamlMobFreezeEvent extends Event
{
    private static final HandlerList handlers;
    private List<LivingEntity> mobsAffected;
    private List<LivingEntity> mobsFrozen;
    private List<LivingEntity> mobsNerfed;
    private long timeTaken;
    private FreezeParameters freezeParameters;
    private FreezeReason reason;
    
    public SamlMobFreezeEvent(final List<LivingEntity> mobsAffected, final List<LivingEntity> mobsFrozen, final List<LivingEntity> mobsNerfed, final long timeTaken, final FreezeParameters freezeParameters, final FreezeReason reason) {
        this.mobsAffected = mobsAffected;
        this.mobsFrozen = mobsFrozen;
        this.mobsNerfed = mobsNerfed;
        this.timeTaken = timeTaken;
        this.freezeParameters = freezeParameters;
        this.reason = reason;
    }
    
    public FreezeParameters getFreezeParameters() {
        return this.freezeParameters;
    }
    
    public List<LivingEntity> getMobsAffected() {
        return this.mobsAffected;
    }
    
    public List<LivingEntity> getMobsFrozen() {
        return this.mobsFrozen;
    }
    
    public List<LivingEntity> getMobsNerfed() {
        return this.mobsNerfed;
    }
    
    public long getTimeTaken() {
        return this.timeTaken;
    }
    
    public FreezeReason getReason() {
        return this.reason;
    }
    
    public HandlerList getHandlers() {
        return SamlMobFreezeEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return SamlMobFreezeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
