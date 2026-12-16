// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;

public final class SchedulerProvider
{
    private static ScheduledThreadPoolExecutor timeoutScheduler;
    
    public static ScheduledThreadPoolExecutor getTimeoutScheduler(final ClosableLock lock) {
        if (SchedulerProvider.timeoutScheduler == null) {
            try (final ClosableLock ignore = lock.closeableLock()) {
                if (SchedulerProvider.timeoutScheduler == null) {
                    (SchedulerProvider.timeoutScheduler = new ScheduledThreadPoolExecutor(1, runnable -> {
                        final Thread result = Executors.defaultThreadFactory().newThread(runnable);
                        result.setName("MariaDb-timeout");
                        result.setDaemon(true);
                        return result;
                    })).setRemoveOnCancelPolicy(true);
                }
            }
        }
        return SchedulerProvider.timeoutScheduler;
    }
}
