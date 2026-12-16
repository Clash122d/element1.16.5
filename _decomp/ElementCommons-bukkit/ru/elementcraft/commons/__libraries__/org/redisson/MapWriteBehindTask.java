// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import io.netty.util.Timeout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;

public class MapWriteBehindTask
{
    private static final Logger log;
    private final AtomicBoolean isStarted;
    private final RQueue<MapWriterTask> writeBehindTasks;
    private final CommandAsyncExecutor commandExecutor;
    private final MapOptions<Object, Object> options;
    
    public MapWriteBehindTask(final String name, final CommandAsyncExecutor commandExecutor, final MapOptions<?, ?> options) {
        this.isStarted = new AtomicBoolean();
        this.commandExecutor = commandExecutor;
        this.options = (MapOptions<Object, Object>)options;
        final String queueName = RedissonObject.suffixName(name, "write-behind-queue");
        this.writeBehindTasks = new RedissonQueue<MapWriterTask>(commandExecutor, queueName, null);
    }
    
    public void start() {
        if (!this.isStarted.compareAndSet(false, true)) {
            return;
        }
        this.enqueueTask();
    }
    
    private void pollTask(final Map<Object, Object> addedMap, final List<Object> deletedKeys) {
        final RFuture<MapWriterTask> future = this.writeBehindTasks.pollAsync();
        future.whenComplete((task, e) -> {
            if (e != null) {
                MapWriteBehindTask.log.error(e.getMessage(), e);
                this.enqueueTask();
            }
            else {
                this.commandExecutor.getServiceManager().getExecutor().execute(() -> {
                    if (task != null) {
                        this.processTask(addedMap, deletedKeys, task);
                        this.pollTask(addedMap, deletedKeys);
                    }
                    else {
                        this.flushTasks(addedMap, deletedKeys);
                        this.enqueueTask();
                    }
                });
            }
        });
    }
    
    private void flushTasks(final Map<Object, Object> addedMap, final List<Object> deletedKeys) {
        try {
            if (!deletedKeys.isEmpty()) {
                if (this.options.getWriter() != null) {
                    this.options.getWriter().delete(deletedKeys);
                }
                else {
                    this.options.getWriterAsync().delete(deletedKeys).toCompletableFuture().join();
                }
                deletedKeys.clear();
            }
        }
        catch (final Exception exception) {
            MapWriteBehindTask.log.error("Unable to delete keys: {}", (Object)deletedKeys, (Object)exception);
        }
        try {
            if (!addedMap.isEmpty()) {
                if (this.options.getWriter() != null) {
                    this.options.getWriter().write(addedMap);
                }
                else {
                    this.options.getWriterAsync().write(addedMap).toCompletableFuture().join();
                }
                addedMap.clear();
            }
        }
        catch (final Exception exception) {
            MapWriteBehindTask.log.error("Unable to add keys: {}", (Object)addedMap, (Object)exception);
        }
    }
    
    private void processTask(final Map<Object, Object> addedMap, final List<Object> deletedKeys, final MapWriterTask task) {
        if (task instanceof MapWriterTask.Remove) {
            for (final Object key : task.getKeys()) {
                try {
                    deletedKeys.add(key);
                    if (deletedKeys.size() != this.options.getWriteBehindBatchSize()) {
                        continue;
                    }
                    if (this.options.getWriter() != null) {
                        this.options.getWriter().delete(deletedKeys);
                    }
                    else {
                        this.options.getWriterAsync().delete(deletedKeys).toCompletableFuture().join();
                    }
                    deletedKeys.clear();
                }
                catch (final Exception exception) {
                    MapWriteBehindTask.log.error("Unable to delete keys: {}", (Object)deletedKeys, (Object)exception);
                }
            }
        }
        else {
            for (final Map.Entry<Object, Object> entry : task.getMap().entrySet()) {
                try {
                    addedMap.put(entry.getKey(), entry.getValue());
                    if (addedMap.size() != this.options.getWriteBehindBatchSize()) {
                        continue;
                    }
                    if (this.options.getWriter() != null) {
                        this.options.getWriter().write(addedMap);
                    }
                    else {
                        this.options.getWriterAsync().write(addedMap).toCompletableFuture().join();
                    }
                    addedMap.clear();
                }
                catch (final Exception exception) {
                    MapWriteBehindTask.log.error("Unable to add keys: {}", (Object)addedMap, (Object)exception);
                }
            }
        }
    }
    
    private void enqueueTask() {
        if (!this.isStarted.get()) {
            return;
        }
        this.commandExecutor.getServiceManager().newTimeout(t -> {
            if (!this.isStarted.get()) {
                return;
            }
            final Map<Object, Object> addedMap = new LinkedHashMap<Object, Object>();
            final List<Object> deletedKeys = new ArrayList<Object>();
            this.pollTask(addedMap, deletedKeys);
        }, this.options.getWriteBehindDelay(), TimeUnit.MILLISECONDS);
    }
    
    public void addTask(final MapWriterTask task) {
        this.writeBehindTasks.addAsync(task);
    }
    
    public void stop() {
        this.isStarted.set(false);
        final Map<Object, Object> addedMap = new LinkedHashMap<Object, Object>();
        final List<Object> deletedKeys = new ArrayList<Object>();
        for (final MapWriterTask task : this.writeBehindTasks.readAll()) {
            this.processTask(addedMap, deletedKeys, task);
        }
        this.flushTasks(addedMap, deletedKeys);
    }
    
    static {
        log = LoggerFactory.getLogger((Class)MapWriteBehindTask.class);
    }
}
