// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import java.util.AbstractMap;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;

public class RedissonMapRxIterator<K, V, M>
{
    private final RedissonMap<K, V> map;
    private final String pattern;
    private final int count;
    
    public RedissonMapRxIterator(final RedissonMap<K, V> map, final String pattern, final int count) {
        this.map = map;
        this.pattern = pattern;
        this.count = count;
    }
    
    public Flowable<M> create() {
        final ReplayProcessor<M> p = ReplayProcessor.create();
        return p.doOnRequest(new LongConsumer() {
            private String nextIterPos = "0";
            private RedisClient client;
            private AtomicLong elementsRead = new AtomicLong();
            private boolean finished;
            private volatile boolean completed;
            private AtomicLong readAmount = new AtomicLong();
            
            @Override
            public void accept(final long value) throws Exception {
                this.readAmount.addAndGet(value);
                if (this.completed || this.elementsRead.get() == 0L) {
                    this.nextValues();
                    this.completed = false;
                }
            }
            
            protected void nextValues() {
                RedissonMapRxIterator.this.map.scanIteratorAsync(RedissonMapRxIterator.this.map.getRawName(), this.client, this.nextIterPos, RedissonMapRxIterator.this.pattern, RedissonMapRxIterator.this.count).whenComplete((res, e) -> {
                    final Object val$p = p;
                    if (e != null) {
                        p.onError(e);
                    }
                    else if (this.finished) {
                        this.client = null;
                        this.nextIterPos = "0";
                    }
                    else {
                        this.client = res.getRedisClient();
                        this.nextIterPos = res.getPos();
                        res.getValues().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Map.Entry<Object, Object> entry = iterator.next();
                            final M val = RedissonMapRxIterator.this.getValue(entry);
                            p.onNext(val);
                            this.elementsRead.incrementAndGet();
                        }
                        if (this.elementsRead.get() >= this.readAmount.get()) {
                            p.onComplete();
                            this.elementsRead.set(0L);
                            this.completed = true;
                        }
                        else {
                            if ("0".equals(res.getPos()) && !RedissonMapRxIterator.this.tryAgain()) {
                                this.finished = true;
                                p.onComplete();
                            }
                            if (!this.finished && !this.completed) {
                                this.nextValues();
                            }
                        }
                    }
                });
            }
        });
    }
    
    protected boolean tryAgain() {
        return false;
    }
    
    M getValue(final Map.Entry<Object, Object> entry) {
        return (M)new AbstractMap.SimpleEntry<K, V>(entry.getKey(), entry.getValue()) {
            @Override
            public V setValue(final V value) {
                return RedissonMapRxIterator.this.map.put(entry.getKey(), value);
            }
        };
    }
}
