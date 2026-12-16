// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event;

import org.bukkit.event.Event;

public final class DelegateEvents
{
    private DelegateEvents() {
    }
    
    public static <T extends DelegateEvent> T setSilent(final T event) {
        event.setSilent(true);
        return event;
    }
    
    public static <T extends DelegateEvent> T setSilent(final T event, final boolean silent) {
        event.setSilent(silent);
        return event;
    }
    
    public static <T extends Handleable> T setAllowed(final T event, final boolean allowed) {
        if (allowed) {
            event.setResult(Event.Result.ALLOW);
        }
        return event;
    }
}
