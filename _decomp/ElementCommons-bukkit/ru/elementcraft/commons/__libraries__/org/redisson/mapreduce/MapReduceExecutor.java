// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import java.util.concurrent.CompletionStage;
import io.netty.util.Timeout;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBatch;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchResult;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Map;
import java.lang.reflect.Modifier;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RReducer;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RMapReduceExecutor;

abstract class MapReduceExecutor<M, VIn, KOut, VOut> implements RMapReduceExecutor<VIn, KOut, VOut>
{
    private final RedissonClient redisson;
    private final RExecutorService executorService;
    final String resultMapName;
    final Codec objectCodec;
    final String objectName;
    final Class<?> objectClass;
    final CommandAsyncExecutor commandExecutor;
    RReducer<KOut, VOut> reducer;
    M mapper;
    long timeout;
    
    MapReduceExecutor(final RObject object, final RedissonClient redisson, final CommandAsyncExecutor commandExecutor) {
        this.objectName = object.getName();
        this.objectCodec = object.getCodec();
        this.objectClass = object.getClass();
        this.redisson = redisson;
        final UUID id = UUID.randomUUID();
        this.resultMapName = object.getName() + ":result:" + id;
        this.executorService = redisson.getExecutorService("redisson_mapreduce");
        this.commandExecutor = commandExecutor;
    }
    
    protected void check(final Object task) {
        if (task == null) {
            throw new NullPointerException("Task is not defined");
        }
        if (task.getClass().isAnonymousClass()) {
            throw new IllegalArgumentException("Task can't be created using anonymous class");
        }
        if (task.getClass().isMemberClass() && !Modifier.isStatic(task.getClass().getModifiers())) {
            throw new IllegalArgumentException("Task class is an inner class and it should be static");
        }
    }
    
    @Override
    public Map<KOut, VOut> execute() {
        return this.commandExecutor.get(this.executeAsync());
    }
    
    @Override
    public RFuture<Map<KOut, VOut>> executeAsync() {
        final AtomicReference<RFuture<BatchResult<?>>> batchRef = new AtomicReference<RFuture<BatchResult<?>>>();
        final RFuture<Void> mapperFuture = this.executeMapperAsync(this.resultMapName, (RCollator<KOut, VOut, Void>)null);
        final CompletableFuture<Map<KOut, VOut>> f = mapperFuture.thenCompose(res -> {
            final RBatch batch = this.redisson.createBatch();
            final RMapAsync<KOut, VOut> resultMap = batch.getMap(this.resultMapName, this.objectCodec);
            final RFuture<Map<KOut, VOut>> future = resultMap.readAllMapAsync();
            resultMap.deleteAsync();
            final RFuture<BatchResult<?>> batchFuture = batch.executeAsync();
            batchRef.set(batchFuture);
            return future;
        }).toCompletableFuture();
        f.whenComplete((r, e) -> {
            if (f.isCancelled()) {
                if (batchRef.get() != null) {
                    batchRef.get().cancel(true);
                }
                mapperFuture.cancel(true);
            }
            return;
        });
        if (this.timeout > 0L) {
            this.commandExecutor.getServiceManager().newTimeout(task -> f.completeExceptionally(new MapReduceTimeoutException()), this.timeout, TimeUnit.MILLISECONDS);
        }
        return new CompletableFutureWrapper<Map<KOut, VOut>>(f);
    }
    
    @Override
    public void execute(final String resultMapName) {
        this.commandExecutor.get(this.executeAsync(resultMapName));
    }
    
    @Override
    public RFuture<Void> executeAsync(final String resultMapName) {
        return this.executeMapperAsync(resultMapName, (RCollator<KOut, VOut, Void>)null);
    }
    
    private <R> RFuture<R> executeMapperAsync(final String resultMapName, final RCollator<KOut, VOut, R> collator) {
        if (this.mapper == null) {
            throw new NullPointerException("Mapper is not defined");
        }
        if (this.reducer == null) {
            throw new NullPointerException("Reducer is not defined");
        }
        final Callable<Object> task = this.createTask(resultMapName, (RCollator<KOut, VOut, Object>)collator);
        return (RFuture<R>)this.executorService.submit(task);
    }
    
    protected abstract Callable<Object> createTask(final String p0, final RCollator<KOut, VOut, Object> p1);
    
    @Override
    public <R> R execute(final RCollator<KOut, VOut, R> collator) {
        return this.commandExecutor.get((RFuture<R>)this.executeAsync((RCollator<KOut, VOut, V>)collator));
    }
    
    @Override
    public <R> RFuture<R> executeAsync(final RCollator<KOut, VOut, R> collator) {
        this.check(collator);
        return this.executeMapperAsync(this.resultMapName, collator);
    }
}
