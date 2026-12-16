// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import java.util.concurrent.Future;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScheduledExecutorService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorService;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.redisson.Redisson;
import java.util.concurrent.TimeUnit;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RReducer;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RInject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import java.io.Serializable;
import java.util.concurrent.Callable;

public class CoordinatorTask<KOut, VOut> implements Callable<Object>, Serializable
{
    private static final long serialVersionUID = 7559371478909848610L;
    @RInject
    protected RedissonClient redisson;
    private BaseMapperTask<KOut, VOut> mapperTask;
    private RCollator<KOut, VOut, Object> collator;
    private RReducer<KOut, VOut> reducer;
    protected String objectName;
    protected Class<?> objectClass;
    private Class<?> objectCodecClass;
    private String resultMapName;
    private long timeout;
    private long startTime;
    protected Codec codec;
    
    public CoordinatorTask() {
    }
    
    public CoordinatorTask(final BaseMapperTask<KOut, VOut> mapperTask, final RReducer<KOut, VOut> reducer, final String mapName, final String resultMapName, final Class<?> mapCodecClass, final Class<?> objectClass, final RCollator<KOut, VOut, Object> collator, final long timeout, final long startTime) {
        this.mapperTask = mapperTask;
        this.reducer = reducer;
        this.objectName = mapName;
        this.objectCodecClass = mapCodecClass;
        this.objectClass = objectClass;
        this.resultMapName = resultMapName;
        this.collator = collator;
        this.timeout = timeout;
        this.startTime = startTime;
    }
    
    @Override
    public Object call() throws Exception {
        long timeSpent = System.currentTimeMillis() - this.startTime;
        if (this.isTimeoutExpired(timeSpent)) {
            throw new MapReduceTimeoutException();
        }
        this.codec = (Codec)this.objectCodecClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        final RScheduledExecutorService executor = this.redisson.getExecutorService("redisson_mapreduce");
        final int workersAmount = executor.countActiveWorkers();
        final UUID id = UUID.randomUUID();
        final String collectorMapName = this.objectName + ":collector:" + id;
        this.mapperTask.setCollectorMapName(collectorMapName);
        this.mapperTask.setWorkersAmount(workersAmount);
        timeSpent = System.currentTimeMillis() - this.startTime;
        if (this.isTimeoutExpired(timeSpent)) {
            throw new MapReduceTimeoutException();
        }
        if (this.timeout > 0L) {
            this.mapperTask.setTimeout(this.timeout - timeSpent);
        }
        this.mapperTask.addObjectName(this.objectName);
        final RFuture<?> mapperFuture = executor.submitAsync(this.mapperTask);
        try {
            if (this.timeout > 0L) {
                try {
                    mapperFuture.toCompletableFuture().get(this.timeout - timeSpent, TimeUnit.MILLISECONDS);
                }
                catch (final ExecutionException e) {
                    throw ((Redisson)this.redisson).getCommandExecutor().convertException(e);
                }
                catch (final TimeoutException e2) {
                    mapperFuture.cancel(true);
                    throw new MapReduceTimeoutException();
                }
            }
            if (this.timeout == 0L) {
                try {
                    mapperFuture.toCompletableFuture().join();
                }
                catch (final CompletionException e3) {
                    throw new RedisException(e3.getCause());
                }
                catch (final CancellationException ex) {}
            }
        }
        catch (final InterruptedException e4) {
            mapperFuture.cancel(true);
            return null;
        }
        final SubTasksExecutor reduceExecutor = new SubTasksExecutor(executor, this.startTime, this.timeout);
        for (int i = 0; i < workersAmount; ++i) {
            final String name = collectorMapName + ":" + i;
            final Runnable runnable = new ReducerTask<Object, Object>(name, this.reducer, this.objectCodecClass, this.resultMapName, this.timeout - timeSpent);
            reduceExecutor.submit(runnable);
        }
        if (!reduceExecutor.await()) {
            return null;
        }
        return this.executeCollator();
    }
    
    private Object executeCollator() throws Exception {
        if (this.collator == null) {
            if (this.timeout > 0L) {
                this.redisson.getMap(this.resultMapName).clearExpire();
            }
            return null;
        }
        final Callable<Object> collatorTask = new CollatorTask<Object, Object, Object>(this.redisson, this.collator, this.resultMapName, this.objectCodecClass);
        final long timeSpent = System.currentTimeMillis() - this.startTime;
        if (this.isTimeoutExpired(timeSpent)) {
            throw new MapReduceTimeoutException();
        }
        if (this.timeout > 0L) {
            final ExecutorService executor = ((Redisson)this.redisson).getServiceManager().getExecutor();
            final Future<?> collatorFuture = executor.submit((Callable<?>)collatorTask);
            try {
                return collatorFuture.get(this.timeout - timeSpent, TimeUnit.MILLISECONDS);
            }
            catch (final InterruptedException e) {
                return null;
            }
            catch (final TimeoutException e2) {
                collatorFuture.cancel(true);
                throw new MapReduceTimeoutException();
            }
        }
        return collatorTask.call();
    }
    
    private boolean isTimeoutExpired(final long timeSpent) {
        return timeSpent > this.timeout && this.timeout > 0L;
    }
}
