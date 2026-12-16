// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist;

import javax.annotation.Nullable;
import com.sk89q.worldguard.blacklist.event.BlacklistEvent;

class TrackedEvent
{
    @Nullable
    private BlacklistEvent lastEvent;
    private long time;
    
    TrackedEvent() {
        this.time = 0L;
    }
    
    public boolean matches(final BlacklistEvent other) {
        if (this.lastEvent == null) {
            return false;
        }
        final long now = System.currentTimeMillis();
        return other.getEventType() == this.lastEvent.getEventType() && this.time > now - 3000L;
    }
    
    public void resetTimer() {
        this.time = System.currentTimeMillis();
    }
    
    public void setLastEvent(@Nullable final BlacklistEvent lastEvent) {
        this.lastEvent = lastEvent;
    }
}
