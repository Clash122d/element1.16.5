// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.Consumer;

public abstract class SetReactiveIterator<V> implements Consumer<FluxSink<V>>
{
    @Override
    public void accept(final FluxSink<V> emitter) {
        emitter.onRequest(new IteratorConsumer<V>(emitter) {
            @Override
            protected boolean tryAgain() {
                return SetReactiveIterator.this.tryAgain();
            }
            
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return SetReactiveIterator.this.scanIterator(client, nextIterPos);
            }
        });
    }
    
    protected boolean tryAgain() {
        return false;
    }
    
    protected abstract RFuture<ScanResult<Object>> scanIterator(final RedisClient p0, final String p1);
}
