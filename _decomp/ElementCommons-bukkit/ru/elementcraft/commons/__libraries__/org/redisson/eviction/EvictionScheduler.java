// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.eviction;

import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import java.util.function.Supplier;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.Map;

public final class EvictionScheduler
{
    private final Map<String, EvictionTask> tasks;
    private final CommandAsyncExecutor executor;
    
    public EvictionScheduler(final CommandAsyncExecutor executor) {
        this.tasks = new ConcurrentHashMap<String, EvictionTask>();
        this.executor = executor;
    }
    
    private void addTask(final String name, final Supplier<EvictionTask> supplier) {
        this.tasks.computeIfAbsent(name, k -> {
            final EvictionTask task = supplier.get();
            task.schedule();
            return task;
        });
    }
    
    public void scheduleCleanMultimap(final String name, final String timeoutSetName) {
        this.addTask(name, () -> new MultimapEvictionTask(name, timeoutSetName, this.executor));
    }
    
    public void scheduleJCache(final String name, final String timeoutSetName, final String expiredChannelName) {
        this.addTask(name, () -> new JCacheEvictionTask(name, timeoutSetName, expiredChannelName, this.executor));
    }
    
    public void scheduleTimeSeries(final String name, final String timeoutSetName) {
        this.addTask(name, () -> new TimeSeriesEvictionTask(name, timeoutSetName, this.executor));
    }
    
    public void schedule(final String name, final long shiftInMilliseconds) {
        this.addTask(name, () -> new ScoredSetEvictionTask(name, this.executor, shiftInMilliseconds));
    }
    
    public void schedule(final String name, final String timeoutSetName, final String maxIdleSetName, final String expiredChannelName, final String lastAccessTimeSetName, final MapCacheOptions<?, ?> options, final String publishCommand) {
        final boolean removeEmpty = options != null && options.isRemoveEmptyEvictionTask();
        this.addTask(name, () -> new MapCacheEvictionTask(name, timeoutSetName, maxIdleSetName, expiredChannelName, lastAccessTimeSetName, this.executor, removeEmpty, this, publishCommand));
    }
    
    public void remove(final String name) {
        this.tasks.computeIfPresent(name, (k, task) -> {
            task.cancel();
            return null;
        });
    }
}
