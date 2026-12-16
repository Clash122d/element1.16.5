// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.BaseRedissonList;

public class RedissonListRx<V>
{
    private final BaseRedissonList<V> instance;
    
    public RedissonListRx(final BaseRedissonList<V> instance) {
        this.instance = instance;
    }
    
    public Publisher<V> descendingIterator() {
        return this.iterator(-1, false);
    }
    
    public Publisher<V> iterator() {
        return this.iterator(0, true);
    }
    
    public Publisher<V> descendingIterator(final int startIndex) {
        return this.iterator(startIndex, false);
    }
    
    public Publisher<V> iterator(final int startIndex) {
        return this.iterator(startIndex, true);
    }
    
    private Publisher<V> iterator(final int startIndex, final boolean forward) {
        final ReplayProcessor<V> p = ReplayProcessor.create();
        return (Publisher<V>)p.doOnRequest(new LongConsumer() {
            private int currentIndex = startIndex;
            
            @Override
            public void accept(final long n) throws Exception {
                RedissonListRx.this.instance.getAsync(this.currentIndex).whenComplete((value, e) -> {
                    final Object val$p = p;
                    final Object val$forward = forward;
                    if (e != null) {
                        p.onError(e);
                    }
                    else {
                        if (value != null) {
                            p.onNext(value);
                            if (forward) {
                                ++this.currentIndex;
                            }
                            else {
                                --this.currentIndex;
                            }
                        }
                        if (value == null) {
                            p.onComplete();
                        }
                        else if (n - 1L != 0L) {
                            try {
                                this.accept(n - 1L);
                            }
                            catch (final Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                });
            }
        });
    }
    
    public Single<Boolean> addAll(final Publisher<? extends V> c) {
        return new PublisherAdder<V>() {
            @Override
            public RFuture<Boolean> add(final Object o) {
                return RedissonListRx.this.instance.addAsync(o);
            }
        }.addAll(c);
    }
}
