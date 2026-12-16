// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.util;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Stopwatch;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.javax.annotation.concurrent.NotThreadSafe;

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
        this.logger.fine(label + ": " + this.reset() + "ms");
    }
}
