// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class SchedulerPoolFactory
{
    static final String PURGE_ENABLED_KEY = "rx3.purge-enabled";
    public static final boolean PURGE_ENABLED;
    
    private SchedulerPoolFactory() {
        throw new IllegalStateException("No instances!");
    }
    
    static boolean getBooleanProperty(final boolean enabled, final String key, final boolean defaultNotFound, final boolean defaultNotEnabled, final Function<String, String> propertyAccessor) {
        if (enabled) {
            try {
                final String value = propertyAccessor.apply(key);
                if (value == null) {
                    return defaultNotFound;
                }
                return "true".equals(value);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                return defaultNotFound;
            }
        }
        return defaultNotEnabled;
    }
    
    public static ScheduledExecutorService create(final ThreadFactory factory) {
        final ScheduledThreadPoolExecutor exec = new ScheduledThreadPoolExecutor(1, factory);
        exec.setRemoveOnCancelPolicy(SchedulerPoolFactory.PURGE_ENABLED);
        return exec;
    }
    
    static {
        final SystemPropertyAccessor propertyAccessor = new SystemPropertyAccessor();
        PURGE_ENABLED = getBooleanProperty(true, "rx3.purge-enabled", true, true, propertyAccessor);
    }
    
    static final class SystemPropertyAccessor implements Function<String, String>
    {
        @Override
        public String apply(final String t) {
            return System.getProperty(t);
        }
    }
}
