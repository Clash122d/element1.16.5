// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.function.Function;
import java.util.concurrent.CompletionStage;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.ListDrainToDecoder;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Entry;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueue;

public class RedissonBlockingQueue<V> extends RedissonQueue<V> implements RBlockingQueue<V>
{
    public RedissonBlockingQueue(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name, redisson);
    }
    
    public RedissonBlockingQueue(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name, redisson);
    }
    
    public RedissonBlockingQueue(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        super(codec, commandExecutor, name, null);
        this.name = name;
    }
    
    @Override
    public RFuture<Void> putAsync(final V e) {
        return this.addAsync(e, RedisCommands.RPUSH_VOID);
    }
    
    @Override
    public void put(final V e) throws InterruptedException {
        this.get(this.putAsync(e));
    }
    
    @Override
    public boolean offer(final V e, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.offer(e);
    }
    
    @Override
    public RFuture<V> takeAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BLPOP_VALUE, this.getRawName(), 0);
    }
    
    @Override
    public V take() throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.takeAsync());
    }
    
    @Override
    public RFuture<V> pollAsync(final long timeout, final TimeUnit unit) {
        if (timeout < 0L) {
            return new CompletableFutureWrapper<V>((V)null);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BLPOP_VALUE, this.getRawName(), this.toSeconds(timeout, unit));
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
    public Entry<String, V> pollFromAnyWithName(final Duration timeout, final String... queueNames) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollFromAnyWithNameAsync(timeout, queueNames));
    }
    
    @Override
    public RFuture<Entry<String, V>> pollFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        if (timeout.toMillis() < 0L) {
            return new CompletableFutureWrapper<Entry<String, V>>((Entry<String, V>)null);
        }
        return this.commandExecutor.pollFromAnyAsync(this.getRawName(), this.codec, RedisCommands.BLPOP_NAME, this.toSeconds(timeout.toMillis(), TimeUnit.MILLISECONDS), queueNames);
    }
    
    @Override
    public RFuture<V> pollFromAnyAsync(final long timeout, final TimeUnit unit, final String... queueNames) {
        if (timeout < 0L) {
            return new CompletableFutureWrapper<V>((V)null);
        }
        return this.commandExecutor.pollFromAnyAsync(this.getRawName(), this.codec, RedisCommands.BLPOP_VALUE, this.toSeconds(timeout, unit), queueNames);
    }
    
    @Override
    public Map<String, List<V>> pollFirstFromAny(final Duration duration, final int count, final String... queueNames) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollFirstFromAnyAsync(duration, count, queueNames));
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollFirstFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        final List<String> mappedNames = this.map(queueNames);
        final List<Object> params = new ArrayList<Object>();
        params.add(this.toSeconds(duration.getSeconds(), TimeUnit.SECONDS));
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(mappedNames);
        params.add("LEFT");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BLMPOP, params.toArray());
    }
    
    @Override
    public Map<String, List<V>> pollLastFromAny(final Duration duration, final int count, final String... queueNames) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollLastFromAnyAsync(duration, count, queueNames));
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollLastFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        final List<String> mappedNames = this.map(queueNames);
        final List<Object> params = new ArrayList<Object>();
        params.add(this.toSeconds(duration.getSeconds(), TimeUnit.SECONDS));
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(mappedNames);
        params.add("RIGHT");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BLMPOP, params.toArray());
    }
    
    @Override
    public Entry<String, V> pollLastFromAnyWithName(final Duration duration, final String... queueNames) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollLastFromAnyWithNameAsync(duration, queueNames));
    }
    
    @Override
    public RFuture<Entry<String, V>> pollLastFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        if (timeout.toMillis() < 0L) {
            return new CompletableFutureWrapper<Entry<String, V>>((Entry<String, V>)null);
        }
        return this.commandExecutor.pollFromAnyAsync(this.getRawName(), this.codec, RedisCommands.BRPOP_NAME, this.toSeconds(timeout.toMillis(), TimeUnit.MILLISECONDS), queueNames);
    }
    
    @Override
    public RFuture<V> pollLastAndOfferFirstToAsync(final String queueName, final long timeout, final TimeUnit unit) {
        if (timeout < 0L) {
            return new CompletableFutureWrapper<V>((V)null);
        }
        final String mappedName = this.mapName(queueName);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BRPOPLPUSH, this.getRawName(), mappedName, this.toSeconds(timeout, unit));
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
    public RFuture<V> takeLastAndOfferFirstToAsync(final String queueName) {
        return this.pollLastAndOfferFirstToAsync(queueName, 0L, TimeUnit.SECONDS);
    }
    
    @Override
    public int remainingCapacity() {
        return Integer.MAX_VALUE;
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
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ListDrainToDecoder((Collection<Object>)c)), "local vals = redis.call('lrange', KEYS[1], 0, -1); redis.call('del', KEYS[1]); return vals", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    public int drainTo(final Collection<? super V> c, final int maxElements) {
        if (maxElements <= 0) {
            return 0;
        }
        return this.get(this.drainToAsync(c, maxElements));
    }
    
    @Override
    public RFuture<Integer> drainToAsync(final Collection<? super V> c, final int maxElements) {
        if (c == null) {
            throw new NullPointerException();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ListDrainToDecoder((Collection<Object>)c)), "local elemNum = math.min(ARGV[1], redis.call('llen', KEYS[1])) - 1;local vals = redis.call('lrange', KEYS[1], 0, elemNum); redis.call('ltrim', KEYS[1], elemNum + 1, -1); return vals", (List<Object>)Collections.singletonList(this.getRawName()), maxElements);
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
}
