// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledCronExpressionParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledWithFixedDelayParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledAtFixedRateParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.TaskParameters;

public interface RemoteExecutorService
{
    Object executeCallable(final TaskParameters p0);
    
    void executeRunnable(final TaskParameters p0);
    
    Object scheduleCallable(final ScheduledParameters p0);
    
    void scheduleRunnable(final ScheduledParameters p0);
    
    void scheduleAtFixedRate(final ScheduledAtFixedRateParameters p0);
    
    void scheduleWithFixedDelay(final ScheduledWithFixedDelayParameters p0);
    
    void schedule(final ScheduledCronExpressionParameters p0);
}
