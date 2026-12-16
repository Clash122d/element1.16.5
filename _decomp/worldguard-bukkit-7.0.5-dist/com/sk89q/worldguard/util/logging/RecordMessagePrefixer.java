// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.logging;

import java.util.logging.LogRecord;
import com.google.common.base.Preconditions;
import java.util.logging.Logger;
import java.util.logging.Handler;

public class RecordMessagePrefixer extends Handler
{
    private final Logger parentLogger;
    private final String prefix;
    
    public RecordMessagePrefixer(final Logger parentLogger, final String prefix) {
        Preconditions.checkNotNull((Object)parentLogger);
        Preconditions.checkNotNull((Object)prefix);
        this.parentLogger = parentLogger;
        this.prefix = prefix;
    }
    
    @Override
    public void publish(final LogRecord record) {
        record.setMessage(this.prefix + record.getMessage());
        this.parentLogger.log(record);
    }
    
    @Override
    public void flush() {
    }
    
    @Override
    public void close() throws SecurityException {
    }
    
    public static void register(final Logger logger, final String prefix) {
        Preconditions.checkNotNull((Object)logger);
        final String className = RecordMessagePrefixer.class.getCanonicalName();
        logger.setUseParentHandlers(false);
        for (final Handler handler : logger.getHandlers()) {
            if (handler.getClass().getCanonicalName().equals(className)) {
                logger.removeHandler(handler);
            }
        }
        logger.addHandler(new RecordMessagePrefixer(logger.getParent(), prefix));
    }
}
