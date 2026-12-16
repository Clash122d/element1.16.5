// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.LongConsumer;

public abstract class IteratorConsumer<V> implements LongConsumer
{
    private final FluxSink<V> emitter;
    private String nextIterPos;
    private RedisClient client;
    private final AtomicLong requested;
    
    public IteratorConsumer(final FluxSink<V> emitter) {
        this.nextIterPos = "0";
        this.requested = new AtomicLong();
        this.emitter = emitter;
    }
    
    @Override
    public void accept(final long value) {
        if (this.requested.addAndGet(value) == value) {
            this.nextValues();
        }
    }
    
    protected void nextValues() {
        this.scanIterator(this.client, this.nextIterPos).whenComplete((res, e) -> {
            if (e != null) {
                this.emitter.error(e);
            }
            else {
                this.client = res.getRedisClient();
                this.nextIterPos = res.getPos();
                res.getValues().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Object val = iterator.next();
                    final Object v = this.transformValue(val);
                    this.emitter.next((V)v);
                    this.requested.decrementAndGet();
                }
                if ("0".equals(this.nextIterPos) && !this.tryAgain()) {
                    this.emitter.complete();
                }
                else {
                    this.nextValues();
                }
            }
        });
    }
    
    protected Object transformValue(final Object value) {
        return value;
    }
    
    protected abstract boolean tryAgain();
    
    protected abstract RFuture<ScanResult<Object>> scanIterator(final RedisClient p0, final String p1);
}
