// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import java.util.logging.Logger;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
final class LazyLogger
{
    private final String loggerName;
    private volatile Logger logger;
    
    LazyLogger(final Class<?> ownerOfLogger) {
        this.loggerName = ownerOfLogger.getName();
    }
    
    Logger get() {
        Logger local = this.logger;
        if (local != null) {
            return local;
        }
        synchronized (this) {
            local = this.logger;
            if (local != null) {
                return local;
            }
            return this.logger = Logger.getLogger(this.loggerName);
        }
    }
}
