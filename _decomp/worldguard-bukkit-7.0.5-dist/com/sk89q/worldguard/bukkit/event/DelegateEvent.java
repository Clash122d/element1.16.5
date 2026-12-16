// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.sk89q.worldguard.protection.flags.StateFlag;
import java.util.List;
import com.sk89q.worldguard.bukkit.cause.Cause;
import javax.annotation.Nullable;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public abstract class DelegateEvent extends Event implements Cancellable, Handleable
{
    @Nullable
    private final Event originalEvent;
    private final Cause cause;
    private final List<StateFlag> relevantFlags;
    private Event.Result result;
    private boolean silent;
    
    protected DelegateEvent(@Nullable final Event originalEvent, final Cause cause) {
        this.relevantFlags = Lists.newArrayList();
        this.result = Event.Result.DEFAULT;
        Preconditions.checkNotNull((Object)cause);
        this.originalEvent = originalEvent;
        this.cause = cause;
    }
    
    @Nullable
    public Event getOriginalEvent() {
        return this.originalEvent;
    }
    
    public Cause getCause() {
        return this.cause;
    }
    
    public List<StateFlag> getRelevantFlags() {
        return this.relevantFlags;
    }
    
    public boolean isCancelled() {
        return this.getResult() == Event.Result.DENY;
    }
    
    public void setCancelled(final boolean cancel) {
        if (cancel) {
            this.setResult(Event.Result.DENY);
        }
    }
    
    public Event.Result getResult() {
        return this.result;
    }
    
    public void setResult(final Event.Result result) {
        this.result = result;
    }
    
    public boolean isSilent() {
        return this.silent;
    }
    
    public DelegateEvent setSilent(final boolean silent) {
        this.silent = silent;
        return this;
    }
    
    public DelegateEvent setAllowed(final boolean allowed) {
        if (allowed) {
            this.setResult(Event.Result.ALLOW);
        }
        return this;
    }
}
