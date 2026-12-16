// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetAsync;

public class RedissonScoredSortedSetReactive<V>
{
    private final RScoredSortedSetAsync<V> instance;
    
    public RedissonScoredSortedSetReactive(final CommandReactiveExecutor commandExecutor, final String name) {
        this(commandExecutor, name, (RScoredSortedSetAsync)new RedissonScoredSortedSet(commandExecutor, name, null));
    }
    
    private RedissonScoredSortedSetReactive(final CommandReactiveExecutor commandExecutor, final String name, final RScoredSortedSetAsync<V> instance) {
        this.instance = instance;
    }
    
    public RedissonScoredSortedSetReactive(final Codec codec, final CommandReactiveExecutor commandExecutor, final String name) {
        this(codec, commandExecutor, name, (RScoredSortedSetAsync)new RedissonScoredSortedSet(codec, commandExecutor, name, null));
    }
    
    private RedissonScoredSortedSetReactive(final Codec codec, final CommandReactiveExecutor commandExecutor, final String name, final RScoredSortedSetAsync<V> instance) {
        this.instance = instance;
    }
    
    public Flux<V> takeFirstElements() {
        return ElementsStream.takeElements((Callable<RFuture<V>>)new Callable<RFuture<V>>() {
            @Override
            public RFuture<V> call() throws Exception {
                return RedissonScoredSortedSetReactive.this.instance.takeFirstAsync();
            }
        });
    }
    
    public Flux<V> takeLastElements() {
        return ElementsStream.takeElements((Callable<RFuture<V>>)new Callable<RFuture<V>>() {
            @Override
            public RFuture<V> call() throws Exception {
                return RedissonScoredSortedSetReactive.this.instance.takeLastAsync();
            }
        });
    }
    
    private Flux<V> scanIteratorReactive(final String pattern, final int count) {
        return Flux.create((Consumer<? super FluxSink<V>>)new SetReactiveIterator<V>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((RedissonScoredSortedSet)RedissonScoredSortedSetReactive.this.instance).scanIteratorAsync(client, nextIterPos, pattern, count);
            }
        });
    }
    
    public String getName() {
        return ((RedissonScoredSortedSet)this.instance).getRawName();
    }
    
    public Flux<V> iterator() {
        return this.scanIteratorReactive(null, 10);
    }
    
    public Flux<V> iterator(final String pattern) {
        return this.scanIteratorReactive(pattern, 10);
    }
    
    public Flux<V> iterator(final int count) {
        return this.scanIteratorReactive(null, count);
    }
    
    public Flux<V> iterator(final String pattern, final int count) {
        return this.scanIteratorReactive(pattern, count);
    }
    
    private Flux<ScoredEntry<V>> entryScanIteratorReactive(final String pattern, final int count) {
        return Flux.create((Consumer<? super FluxSink<ScoredEntry<V>>>)new SetReactiveIterator<ScoredEntry<V>>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((RedissonScoredSortedSet)RedissonScoredSortedSetReactive.this.instance).entryScanIteratorAsync(client, nextIterPos, pattern, count);
            }
        });
    }
    
    public Flux<ScoredEntry<V>> entryIterator() {
        return this.entryScanIteratorReactive(null, 10);
    }
    
    public Flux<ScoredEntry<V>> entryIterator(final String pattern) {
        return this.entryScanIteratorReactive(pattern, 10);
    }
    
    public Flux<ScoredEntry<V>> entryIterator(final int count) {
        return this.entryScanIteratorReactive(null, count);
    }
    
    public Flux<ScoredEntry<V>> entryIterator(final String pattern, final int count) {
        return this.entryScanIteratorReactive(pattern, count);
    }
}
