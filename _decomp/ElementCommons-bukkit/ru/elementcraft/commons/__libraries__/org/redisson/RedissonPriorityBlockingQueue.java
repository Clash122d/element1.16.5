// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.ThreadLocalRandom;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnectionException;
import io.netty.util.Timeout;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.ListDrainToDecoder;
import java.util.Collection;
import java.util.function.Function;
import java.util.concurrent.CompletionStage;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Entry;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPriorityBlockingQueue;

public class RedissonPriorityBlockingQueue<V> extends RedissonPriorityQueue<V> implements RPriorityBlockingQueue<V>
{
    protected RedissonPriorityBlockingQueue(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name, redisson);
    }
    
    protected RedissonPriorityBlockingQueue(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name, redisson);
    }
    
    @Override
    public void put(final V e) throws InterruptedException {
        this.add(e);
    }
    
    @Override
    public boolean offer(final V e, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.offer(e);
    }
    
    @Override
    public RFuture<V> takeAsync() {
        final CompletableFuture<V> result = new CompletableFuture<V>();
        this.takeAsync(result, 0L, 0L, RedisCommands.LPOP, this.getRawName());
        return new CompletableFutureWrapper<V>(result);
    }
    
    protected <T> void takeAsync(final CompletableFuture<V> result, final long delay, final long timeoutInMicro, final RedisCommand<T> command, final Object... params) {
        if (result.isDone()) {
            return;
        }
        final long start = System.currentTimeMillis();
        this.getServiceManager().newTimeout(t -> {
            if (result.isDone()) {
                return;
            }
            final RFuture<V> future = this.wrapLockedAsync((RedisCommand<Object>)command, params);
            future.whenComplete((res, e) -> {
                if (e != null && !(e instanceof RedisConnectionException)) {
                    result.completeExceptionally(e);
                }
                else if (res != null) {
                    result.complete(res);
                }
                else if (!result.isCancelled()) {
                    long remain = 0L;
                    if (timeoutInMicro > 0L) {
                        remain = timeoutInMicro - (System.currentTimeMillis() - start) * 1000L;
                        if (remain <= 0L) {
                            result.complete(null);
                            return;
                        }
                    }
                    long del = ThreadLocalRandom.current().nextInt(2000000);
                    if (timeoutInMicro > 0L && remain < 2000000L) {
                        del = 0L;
                    }
                    this.takeAsync(result, del, remain, (RedisCommand<Object>)command, params);
                }
            });
        }, delay, TimeUnit.MICROSECONDS);
    }
    
    @Override
    public V take() throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.takeAsync());
    }
    
    @Override
    public RFuture<V> pollAsync(final long timeout, final TimeUnit unit) {
        final CompletableFuture<V> result = new CompletableFuture<V>();
        this.takeAsync(result, 0L, unit.toMicros(timeout), RedisCommands.LPOP, this.getRawName());
        return new CompletableFutureWrapper<V>(result);
    }
    
    @Override
    public V poll(final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollAsync(timeout, unit));
    }
    
    @Override
    public V pollFromAny(final long timeout, final TimeUnit unit, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public Entry<String, V> pollFromAnyWithName(final Duration timeout, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public Map<String, List<V>> pollFirstFromAny(final Duration duration, final int count, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public Map<String, List<V>> pollLastFromAny(final Duration duration, final int count, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public Entry<String, V> pollLastFromAnyWithName(final Duration timeout, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollFirstFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollLastFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<V> pollLastAndOfferFirstToAsync(final String queueName, final long timeout, final TimeUnit unit) {
        final CompletableFuture<V> result = new CompletableFuture<V>();
        this.takeAsync(result, 0L, unit.toMicros(timeout), RedisCommands.RPOPLPUSH, this.getRawName(), queueName);
        return new CompletableFutureWrapper<V>(result);
    }
    
    @Override
    public V pollLastAndOfferFirstTo(final String queueName, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollLastAndOfferFirstToAsync(queueName, timeout, unit));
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
    public int remainingCapacity() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public int drainTo(final Collection<? super V> c) {
        this.lock.lock();
        try {
            return this.get(this.drainToAsync(c));
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public RFuture<Integer> drainToAsync(final Collection<? super V> c) {
        if (c == null) {
            throw new NullPointerException();
        }
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ListDrainToDecoder((Collection<Object>)c)), "local vals = redis.call('lrange', KEYS[1], 0, -1); redis.call('ltrim', KEYS[1], -1, 0); return vals", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    public int drainTo(final Collection<? super V> c, final int maxElements) {
        if (maxElements <= 0) {
            return 0;
        }
        this.lock.lock();
        try {
            return this.get(this.drainToAsync(c, maxElements));
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public RFuture<Integer> drainToAsync(final Collection<? super V> c, final int maxElements) {
        if (c == null) {
            throw new NullPointerException();
        }
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ListDrainToDecoder((Collection<Object>)c)), "local elemNum = math.min(ARGV[1], redis.call('llen', KEYS[1])) - 1;local vals = redis.call('lrange', KEYS[1], 0, elemNum); redis.call('ltrim', KEYS[1], elemNum + 1, -1); return vals", (List<Object>)Collections.singletonList(this.getRawName()), maxElements);
    }
    
    @Override
    public RFuture<Boolean> offerAsync(final V e) {
        throw new UnsupportedOperationException("use offer method");
    }
    
    @Override
    public RFuture<List<V>> pollAsync(final int limit) {
        return this.wrapLockedAsync(() -> this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local result = {};for i = 1, ARGV[1], 1 do local value = redis.call('lpop', KEYS[1]);if value ~= false then table.insert(result, value);else return result;end;end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), limit));
    }
    
    @Override
    public RFuture<V> pollFromAnyAsync(final long timeout, final TimeUnit unit, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Entry<String, V>> pollFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Entry<String, V>> pollLastFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Void> putAsync(final V e) {
        throw new UnsupportedOperationException("use add method");
    }
    
    @Override
    public List<V> poll(final int limit) {
        return this.get(this.pollAsync(limit));
    }
}
