// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.ListDrainToDecoder;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Entry;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBoundedBlockingQueue;

public class RedissonBoundedBlockingQueue<V> extends RedissonQueue<V> implements RBoundedBlockingQueue<V>
{
    private final RedissonBlockingQueue<V> blockingQueue;
    private final RedissonQueueSemaphore semaphore;
    private final String channelName;
    private final String semaphoreName;
    
    protected RedissonBoundedBlockingQueue(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name, redisson);
        this.blockingQueue = new RedissonBlockingQueue<V>(commandExecutor, name, redisson);
        this.semaphoreName = this.getSemaphoreName(this.getRawName());
        this.semaphore = new RedissonQueueSemaphore(commandExecutor, this.semaphoreName, this.getServiceManager().getCfg().getCodec());
        this.channelName = RedissonSemaphore.getChannelName(this.semaphore.getRawName());
    }
    
    protected RedissonBoundedBlockingQueue(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name, redisson);
        this.blockingQueue = new RedissonBlockingQueue<V>(commandExecutor, name, redisson);
        this.semaphoreName = this.getSemaphoreName(this.getRawName());
        this.semaphore = new RedissonQueueSemaphore(commandExecutor, this.semaphoreName, codec);
        this.channelName = RedissonSemaphore.getChannelName(this.semaphore.getRawName());
    }
    
    private String getSemaphoreName(final String name) {
        return RedissonObject.prefixName("redisson_bqs", name);
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V e) {
        final RFuture<Boolean> future = this.offerAsync(e);
        final CompletionStage<Boolean> f = future.handle((res, ex) -> {
            if (ex != null) {
                throw new CompletionException(ex);
            }
            else if (!res) {
                new CompletionException(new IllegalStateException("Queue is full"));
                throw;
            }
            else {
                return Boolean.valueOf(true);
            }
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public RFuture<Void> putAsync(final V e) {
        final RedissonQueueSemaphore semaphore = this.createSemaphore(e);
        return semaphore.acquireAsync();
    }
    
    private RedissonQueueSemaphore createSemaphore(final V e) {
        final RedissonQueueSemaphore semaphore = new RedissonQueueSemaphore(this.commandExecutor, this.semaphoreName, this.getCodec());
        semaphore.setQueueName(this.getRawName());
        semaphore.setValue(e);
        return semaphore;
    }
    
    @Override
    public void put(final V e) throws InterruptedException {
        final RedissonQueueSemaphore semaphore = this.createSemaphore(e);
        semaphore.acquire();
    }
    
    @Override
    public RFuture<Boolean> offerAsync(final V e) {
        final RedissonQueueSemaphore semaphore = this.createSemaphore(e);
        return semaphore.tryAcquireAsync();
    }
    
    @Override
    public boolean offer(final V e, final long timeout, final TimeUnit unit) throws InterruptedException {
        final RedissonQueueSemaphore semaphore = this.createSemaphore(e);
        return semaphore.tryAcquire(timeout, unit);
    }
    
    @Override
    public RFuture<Boolean> offerAsync(final V e, final long timeout, final TimeUnit unit) {
        final RedissonQueueSemaphore semaphore = this.createSemaphore(e);
        return semaphore.tryAcquireAsync(timeout, unit);
    }
    
    @Override
    public RFuture<V> takeAsync() {
        final RFuture<V> takeFuture = this.blockingQueue.takeAsync();
        return this.wrapTakeFuture(takeFuture);
    }
    
    private <V> RFuture<V> wrapTakeFuture(final RFuture<V> takeFuture) {
        final CompletionStage<V> f = takeFuture.thenCompose(res -> {
            if (res == null) {
                return CompletableFuture.completedFuture((Object)null);
            }
            else {
                return this.createSemaphore(null).releaseAsync().handle((r, ex) -> res);
            }
        });
        f.whenComplete((r, e) -> {
            if (f.toCompletableFuture().isCancelled()) {
                takeFuture.cancel(false);
            }
            return;
        });
        return new CompletableFutureWrapper<V>(f);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o) {
        return this.removeAllAsync(Collections.singleton(o));
    }
    
    @Override
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local count = 0; for i = 1, #ARGV, 1 do if redis.call('lrem', KEYS[1], 0, ARGV[i]) == 1 then count = count + 1; end; end; if count > 0 then local value = redis.call('incrby', KEYS[2], count); redis.call('publish', KEYS[3], value); return 1;end;return 0 ", Arrays.asList(this.getRawName(), this.semaphore.getRawName(), this.channelName), this.encode(c).toArray());
    }
    
    @Override
    public RFuture<V> pollAsync() {
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local res = redis.call('lpop', KEYS[1]);if res ~= false then local value = redis.call('incrby', KEYS[2], ARGV[1]); redis.call('publish', KEYS[3], value); end;return res;", Arrays.asList(this.getRawName(), this.semaphore.getRawName(), this.channelName), 1);
    }
    
    @Override
    public V take() throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.takeAsync());
    }
    
    @Override
    public RFuture<V> pollAsync(final long timeout, final TimeUnit unit) {
        final RFuture<V> takeFuture = this.blockingQueue.pollAsync(timeout, unit);
        return this.wrapTakeFuture(takeFuture);
    }
    
    @Override
    public V poll(final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollAsync(timeout, unit));
    }
    
    @Override
    public V pollFromAny(final long timeout, final TimeUnit unit, final String... queueNames) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollFromAnyAsync(timeout, unit, queueNames));
    }
    
    @Override
    public RFuture<V> pollFromAnyAsync(final long timeout, final TimeUnit unit, final String... queueNames) {
        final RFuture<V> takeFuture = this.blockingQueue.pollFromAnyAsync(timeout, unit, queueNames);
        return this.wrapTakeFuture(takeFuture);
    }
    
    @Override
    public Entry<String, V> pollFromAnyWithName(final Duration timeout, final String... queueNames) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollFromAnyWithNameAsync(timeout, queueNames));
    }
    
    @Override
    public RFuture<Entry<String, V>> pollFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        final RFuture<Entry<String, V>> takeFuture = this.blockingQueue.pollFromAnyWithNameAsync(timeout, queueNames);
        return this.wrapTakeFuture(takeFuture);
    }
    
    @Override
    public Entry<String, V> pollLastFromAnyWithName(final Duration timeout, final String... queueNames) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollLastFromAnyWithNameAsync(timeout, queueNames));
    }
    
    @Override
    public RFuture<Entry<String, V>> pollLastFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        final RFuture<Entry<String, V>> takeFuture = this.blockingQueue.pollLastFromAnyWithNameAsync(timeout, queueNames);
        return this.wrapTakeFuture(takeFuture);
    }
    
    @Override
    public Map<String, List<V>> pollFirstFromAny(final Duration duration, final int count, final String... queueNames) {
        return this.get(this.pollFirstFromAnyAsync(duration, count, queueNames));
    }
    
    @Override
    public Map<String, List<V>> pollLastFromAny(final Duration duration, final int count, final String... queueNames) {
        return this.get(this.pollLastFromAnyAsync(duration, count, queueNames));
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollFirstFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        final RFuture<Map<String, List<V>>> future = this.blockingQueue.pollFirstFromAnyAsync(duration, count, queueNames);
        return this.wrapTakeFuture(future);
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollLastFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        final RFuture<Map<String, List<V>>> future = this.blockingQueue.pollLastFromAnyAsync(duration, count, queueNames);
        return this.wrapTakeFuture(future);
    }
    
    @Override
    public V takeLastAndOfferFirstTo(final String queueName) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.takeLastAndOfferFirstToAsync(queueName));
    }
    
    @Override
    public int subscribeOnElements(final Consumer<V> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeAsync, consumer);
    }
    
    @Override
    public int subscribeOnElements(final Function<V, CompletionStage<Void>> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeAsync, consumer);
    }
    
    @Override
    public void unsubscribe(final int listenerId) {
        this.getServiceManager().getElementsSubscribeService().unsubscribe(listenerId);
    }
    
    @Override
    public RFuture<V> takeLastAndOfferFirstToAsync(final String queueName) {
        return this.pollLastAndOfferFirstToAsync(queueName, 0L, TimeUnit.SECONDS);
    }
    
    @Override
    public RFuture<V> pollLastAndOfferFirstToAsync(final String queueName, final long timeout, final TimeUnit unit) {
        final RFuture<V> takeFuture = this.blockingQueue.pollLastAndOfferFirstToAsync(queueName, timeout, unit);
        return this.wrapTakeFuture(takeFuture);
    }
    
    @Override
    public V pollLastAndOfferFirstTo(final String queueName, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollLastAndOfferFirstToAsync(queueName, timeout, unit));
    }
    
    @Override
    public int remainingCapacity() {
        return this.createSemaphore(null).availablePermits();
    }
    
    @Override
    public int drainTo(final Collection<? super V> c) {
        return this.get(this.drainToAsync(c));
    }
    
    @Override
    public RFuture<Integer> drainToAsync(final Collection<? super V> c) {
        if (c == null) {
            throw new NullPointerException();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ListDrainToDecoder((Collection<Object>)c)), "local vals = redis.call('lrange', KEYS[1], 0, -1); redis.call('del', KEYS[1]); if #vals > 0 then local value = redis.call('incrby', KEYS[2], #vals); redis.call('publish', KEYS[3], value); end; return vals", Arrays.asList(this.getRawName(), this.semaphore.getRawName(), this.channelName), new Object[0]);
    }
    
    @Override
    public int drainTo(final Collection<? super V> c, final int maxElements) {
        return this.get(this.drainToAsync(c, maxElements));
    }
    
    @Override
    public RFuture<Integer> drainToAsync(final Collection<? super V> c, final int maxElements) {
        if (c == null) {
            throw new NullPointerException();
        }
        if (maxElements <= 0) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ListDrainToDecoder((Collection<Object>)c)), "local elemNum = math.min(ARGV[1], redis.call('llen', KEYS[1])) - 1;local vals = redis.call('lrange', KEYS[1], 0, elemNum); redis.call('ltrim', KEYS[1], elemNum + 1, -1); if #vals > 0 then local value = redis.call('incrby', KEYS[2], #vals); redis.call('publish', KEYS[3], value); end; return vals", Arrays.asList(this.getRawName(), this.semaphore.getRawName(), this.channelName), maxElements);
    }
    
    @Override
    public RFuture<Boolean> trySetCapacityAsync(final int capacity) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('get', KEYS[1]); if (value == false) then redis.call('set', KEYS[1], ARGV[1]); redis.call('publish', KEYS[2], ARGV[1]); return 1;end;return 0;", Arrays.asList(this.semaphore.getRawName(), this.channelName), capacity);
    }
    
    @Override
    public boolean trySetCapacity(final int capacity) {
        return this.get(this.trySetCapacityAsync(capacity));
    }
    
    @Override
    public void clear() {
        this.get(this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local len = redis.call('llen', KEYS[1]); if len > 0 then redis.call('del', KEYS[1]); local value = redis.call('incrby', KEYS[2], len); redis.call('publish', KEYS[3], value); end; ", Arrays.asList(this.getRawName(), this.semaphore.getRawName(), this.channelName), new Object[0]));
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.semaphoreName);
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        final String newName = keys.get(1);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.semaphoreName, newName, this.getSemaphoreName(newName));
        return super.copyAsync(kks, database, replace);
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.getRawName(), this.semaphoreName);
        return super.sizeInMemoryAsync(keys);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.semaphoreName);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.getRawName(), this.semaphoreName);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.semaphoreName);
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final RedissonQueueSemaphore semaphore = new RedissonQueueSemaphore(this.commandExecutor, this.semaphoreName, this.getCodec());
        semaphore.setQueueName(this.getRawName());
        semaphore.setValues(c);
        return semaphore.tryAcquireAsync();
    }
}
