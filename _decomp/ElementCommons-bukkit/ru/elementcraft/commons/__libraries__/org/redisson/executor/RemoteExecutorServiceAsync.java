// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledCronExpressionParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledWithFixedDelayParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledAtFixedRateParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.TaskParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RRemoteAsync;

@RRemoteAsync(RemoteExecutorService.class)
public interface RemoteExecutorServiceAsync
{
     <T> RFuture<T> executeCallable(final TaskParameters p0);
    
    RFuture<Void> executeRunnable(final TaskParameters p0);
    
     <T> RFuture<T> scheduleCallable(final ScheduledParameters p0);
    
    RFuture<Void> scheduleRunnable(final ScheduledParameters p0);
    
    RFuture<Void> scheduleAtFixedRate(final ScheduledAtFixedRateParameters p0);
    
    RFuture<Void> scheduleWithFixedDelay(final ScheduledWithFixedDelayParameters p0);
    
    RFuture<Void> schedule(final ScheduledCronExpressionParameters p0);
}
