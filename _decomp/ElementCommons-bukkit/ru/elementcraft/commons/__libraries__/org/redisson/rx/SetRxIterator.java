// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public abstract class SetRxIterator<V>
{
    public Flowable<V> create() {
        final ReplayProcessor<V> p = ReplayProcessor.create();
        return p.doOnRequest(new LongConsumer() {
            private String nextIterPos = "0";
            private RedisClient client;
            private AtomicLong elementsRead = new AtomicLong();
            private boolean finished;
            private volatile boolean completed;
            private AtomicLong readAmount = new AtomicLong();
            
            @Override
            public void accept(final long value) {
                this.readAmount.addAndGet(value);
                if (this.completed || this.elementsRead.get() == 0L) {
                    this.nextValues();
                    this.completed = false;
                }
            }
            
            protected void nextValues() {
                SetRxIterator.this.scanIterator(this.client, this.nextIterPos).whenComplete((res, e) -> {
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
                            final Object val = iterator.next();
                            p.onNext(val);
                            this.elementsRead.incrementAndGet();
                        }
                        if (this.elementsRead.get() >= this.readAmount.get()) {
                            p.onComplete();
                            this.elementsRead.set(0L);
                            this.completed = true;
                        }
                        else {
                            if ("0".equals(res.getPos()) && !SetRxIterator.this.tryAgain()) {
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
    
    protected abstract RFuture<ScanResult<Object>> scanIterator(final RedisClient p0, final String p1);
}
