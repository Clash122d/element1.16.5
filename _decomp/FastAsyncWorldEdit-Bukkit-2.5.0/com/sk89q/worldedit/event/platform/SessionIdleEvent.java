// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.event.platform;

import com.sk89q.worldedit.session.SessionKey;
import com.sk89q.worldedit.event.Event;

public final class SessionIdleEvent extends Event
{
    private final SessionKey key;
    
    public SessionIdleEvent(final SessionKey key) {
        this.key = key;
    }
    
    public SessionKey getKey() {
        return this.key;
    }
}
