// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.internal.exception.types;

import me.lucko.helper.internal.exception.InternalException;

public class EventHandlerException extends InternalException
{
    public EventHandlerException(final Throwable cause, final Object event) {
        super("event handler for " + event.getClass().getName(), cause);
    }
}
