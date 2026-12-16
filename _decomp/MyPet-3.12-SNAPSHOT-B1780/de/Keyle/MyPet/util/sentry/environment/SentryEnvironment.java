// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.environment;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;
import java.util.concurrent.atomic.AtomicInteger;

public final class SentryEnvironment
{
    public static final String SDK_NAME = "sentry-java";
    public static final String SDK_VERSION = "1.7.30-7a445";
    static final ThreadLocal<AtomicInteger> SENTRY_THREAD;
    private static final Logger logger;
    
    private SentryEnvironment() {
    }
    
    public static void startManagingThread() {
        try {
            if (isManagingThread()) {
                SentryEnvironment.logger.warn("Thread already managed by Sentry");
            }
        }
        finally {
            SentryEnvironment.SENTRY_THREAD.get().incrementAndGet();
        }
    }
    
    public static void stopManagingThread() {
        try {
            if (!isManagingThread()) {
                startManagingThread();
                SentryEnvironment.logger.warn("Thread not yet managed by Sentry");
            }
        }
        finally {
            if (SentryEnvironment.SENTRY_THREAD.get().decrementAndGet() == 0) {
                SentryEnvironment.SENTRY_THREAD.remove();
            }
        }
    }
    
    public static boolean isManagingThread() {
        return SentryEnvironment.SENTRY_THREAD.get().get() > 0;
    }
    
    public static String getSentryName() {
        return "sentry-java/1.7.30-7a445";
    }
    
    static {
        SENTRY_THREAD = new ThreadLocal<AtomicInteger>() {
            @Override
            protected AtomicInteger initialValue() {
                return new AtomicInteger();
            }
        };
        logger = LoggerFactory.getLogger(SentryEnvironment.class);
    }
}
