// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

import java.util.logging.Level;

public class LogRecord
{
    public final Level level;
    public final String message;
    public final Throwable cause;
    
    public LogRecord(final Level level, final String message, final Throwable cause) {
        this.level = level;
        this.message = message;
        this.cause = cause;
    }
}
