// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.events;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import com.froobworld.saml.data.UnfreezeReason;
import org.bukkit.entity.LivingEntity;
import java.util.List;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class SamlMobUnfreezeEvent extends Event
{
    private static final HandlerList handlers;
    private List<LivingEntity> unfrozenMobs;
    private UnfreezeReason unfreezeReason;
    
    public SamlMobUnfreezeEvent(final List<LivingEntity> unfrozenMobs, final UnfreezeReason unfreezeReason) {
        this.unfrozenMobs = unfrozenMobs;
        this.unfreezeReason = unfreezeReason;
    }
    
    public SamlMobUnfreezeEvent(final LivingEntity mobToUnfreeze, final UnfreezeReason unfreezeReason) {
        this(new ArrayList<LivingEntity>(Collections.singletonList(mobToUnfreeze)), unfreezeReason);
    }
    
    public List<LivingEntity> getUnfrozenMobs() {
        return new ArrayList<LivingEntity>(this.unfrozenMobs);
    }
    
    public UnfreezeReason getUnfreezeReason() {
        return this.unfreezeReason;
    }
    
    public HandlerList getHandlers() {
        return SamlMobUnfreezeEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return SamlMobUnfreezeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
