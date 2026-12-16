// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal.util;

import java.util.concurrent.TimeUnit;
import com.sekwah.advancedportals.shadowed.guava.base.Stopwatch;
import java.util.logging.Logger;
import com.sekwah.advancedportals.shadowed.javax.annotation.concurrent.NotThreadSafe;

@NotThreadSafe
public final class ContinuousStopwatch
{
    private final Logger logger;
    private final Stopwatch stopwatch;
    
    public ContinuousStopwatch(final Stopwatch stopwatch) {
        this.logger = Logger.getLogger(ContinuousStopwatch.class.getName());
        this.stopwatch = stopwatch;
        this.reset();
    }
    
    public long reset() {
        final long elapsedTimeMs = this.stopwatch.elapsed(TimeUnit.MILLISECONDS);
        this.stopwatch.reset();
        this.stopwatch.start();
        return elapsedTimeMs;
    }
    
    public void resetAndLog(final String label) {
        this.logger.fine(new StringBuilder(24 + String.valueOf(label).length()).append(label).append(": ").append(this.reset()).append("ms").toString());
    }
}
