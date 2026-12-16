// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import java.util.function.Supplier;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetAsync;

public class RedissonScoredSortedSetRx<V>
{
    private final RScoredSortedSetAsync<V> instance;
    
    public RedissonScoredSortedSetRx(final RScoredSortedSetAsync<V> instance) {
        this.instance = instance;
    }
    
    private Flowable<V> scanIteratorReactive(final String pattern, final int count) {
        return new SetRxIterator<V>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((RedissonScoredSortedSet)RedissonScoredSortedSetRx.this.instance).scanIteratorAsync(client, nextIterPos, pattern, count);
            }
        }.create();
    }
    
    public Flowable<V> takeFirstElements() {
        final RScoredSortedSetAsync<V> instance = this.instance;
        Objects.requireNonNull(instance);
        return ElementsStream.takeElements((Supplier<RFuture<V>>)instance::takeFirstAsync);
    }
    
    public Flowable<V> takeLastElements() {
        final RScoredSortedSetAsync<V> instance = this.instance;
        Objects.requireNonNull(instance);
        return ElementsStream.takeElements((Supplier<RFuture<V>>)instance::takeLastAsync);
    }
    
    public String getName() {
        return ((RObject)this.instance).getName();
    }
    
    public Flowable<V> iterator() {
        return this.scanIteratorReactive(null, 10);
    }
    
    public Flowable<V> iterator(final String pattern) {
        return this.scanIteratorReactive(pattern, 10);
    }
    
    public Flowable<V> iterator(final int count) {
        return this.scanIteratorReactive(null, count);
    }
    
    public Flowable<V> iterator(final String pattern, final int count) {
        return this.scanIteratorReactive(pattern, count);
    }
    
    private Flowable<ScoredEntry<V>> entryScanIteratorReactive(final String pattern, final int count) {
        return new SetRxIterator<ScoredEntry<V>>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((RedissonScoredSortedSet)RedissonScoredSortedSetRx.this.instance).entryScanIteratorAsync(client, nextIterPos, pattern, count);
            }
        }.create();
    }
    
    public Flowable<ScoredEntry<V>> entryIterator() {
        return this.entryScanIteratorReactive(null, 10);
    }
    
    public Flowable<ScoredEntry<V>> entryIterator(final String pattern) {
        return this.entryScanIteratorReactive(pattern, 10);
    }
    
    public Flowable<ScoredEntry<V>> entryIterator(final int count) {
        return this.entryScanIteratorReactive(null, count);
    }
    
    public Flowable<ScoredEntry<V>> entryIterator(final String pattern, final int count) {
        return this.entryScanIteratorReactive(pattern, count);
    }
}
