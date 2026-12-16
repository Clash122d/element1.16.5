// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.concurrent.ConcurrentMap;

public final class WriteBehindService
{
    private final ConcurrentMap<String, MapWriteBehindTask> tasks;
    private final CommandAsyncExecutor executor;
    
    public WriteBehindService(final CommandAsyncExecutor executor) {
        this.tasks = new ConcurrentHashMap<String, MapWriteBehindTask>();
        this.executor = executor;
    }
    
    public MapWriteBehindTask start(final String name, final MapOptions<?, ?> options) {
        MapWriteBehindTask task = this.tasks.get(name);
        if (task != null) {
            return task;
        }
        task = new MapWriteBehindTask(name, this.executor, options);
        final MapWriteBehindTask prevTask = this.tasks.putIfAbsent(name, task);
        if (prevTask != null) {
            task = prevTask;
        }
        task.start();
        return task;
    }
    
    public void stop() {
        this.tasks.values().forEach(t -> t.stop());
    }
    
    public void stop(final String name) {
        final MapWriteBehindTask task = this.tasks.remove(name);
        task.stop();
    }
}
