// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.internal.exception.types;

import me.lucko.helper.internal.exception.InternalException;

public class SchedulerTaskException extends InternalException
{
    public SchedulerTaskException(final Throwable cause) {
        super("scheduler task", cause);
    }
}
