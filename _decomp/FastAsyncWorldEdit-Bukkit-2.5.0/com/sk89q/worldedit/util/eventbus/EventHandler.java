// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.eventbus;

import java.lang.reflect.InvocationTargetException;
import com.google.common.base.Preconditions;

public abstract class EventHandler implements Comparable<EventHandler>
{
    private final Priority priority;
    
    protected EventHandler(final Priority priority) {
        Preconditions.checkNotNull((Object)priority);
        this.priority = priority;
    }
    
    public Priority getPriority() {
        return this.priority;
    }
    
    public final void handleEvent(final Object event) throws InvocationTargetException {
        try {
            this.dispatch(event);
        }
        catch (final Throwable t) {
            throw new InvocationTargetException(t);
        }
    }
    
    public abstract void dispatch(final Object event) throws Exception;
    
    @Override
    public int compareTo(final EventHandler o) {
        return this.getPriority().ordinal() - o.getPriority().ordinal();
    }
    
    @Override
    public abstract int hashCode();
    
    @Override
    public abstract boolean equals(final Object obj);
    
    @Override
    public String toString() {
        return "EventHandler{priority=" + this.priority;
    }
    
    public enum Priority
    {
        VERY_EARLY, 
        EARLY, 
        NORMAL, 
        LATE, 
        VERY_LATE;
    }
}
