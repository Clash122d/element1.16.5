// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSet;

public class RedissonLexSortedSetRx
{
    private final RLexSortedSet instance;
    
    public RedissonLexSortedSetRx(final RLexSortedSet instance) {
        this.instance = instance;
    }
    
    public Single<Boolean> addAll(final Publisher<? extends String> c) {
        return new PublisherAdder<String>() {
            @Override
            public RFuture<Boolean> add(final Object e) {
                return RedissonLexSortedSetRx.this.instance.addAsync((String)e);
            }
        }.addAll(c);
    }
    
    private Flowable<String> scanIteratorReactive(final String pattern, final int count) {
        return new SetRxIterator<String>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((RedissonScoredSortedSet)RedissonLexSortedSetRx.this.instance).scanIteratorAsync(client, nextIterPos, pattern, count);
            }
        }.create();
    }
    
    public Flowable<String> iterator() {
        return this.scanIteratorReactive(null, 10);
    }
    
    public Flowable<String> iterator(final String pattern) {
        return this.scanIteratorReactive(pattern, 10);
    }
    
    public Flowable<String> iterator(final int count) {
        return this.scanIteratorReactive(null, count);
    }
    
    public Flowable<String> iterator(final String pattern, final int count) {
        return this.scanIteratorReactive(pattern, count);
    }
}
