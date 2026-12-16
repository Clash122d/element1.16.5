// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonTimeSeries;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTimeSeries;

public class RedissonTimeSeriesReactive<V, L>
{
    private final RTimeSeries<V, L> instance;
    private final RedissonReactiveClient redisson;
    
    public RedissonTimeSeriesReactive(final RTimeSeries<V, L> instance, final RedissonReactiveClient redisson) {
        this.instance = instance;
        this.redisson = redisson;
    }
    
    public Publisher<V> iterator() {
        return (Publisher<V>)Flux.create((Consumer<? super FluxSink<Object>>)new SetReactiveIterator<V>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((RedissonTimeSeries)RedissonTimeSeriesReactive.this.instance).scanIteratorAsync(((RedissonObject)RedissonTimeSeriesReactive.this.instance).getRawName(), client, nextIterPos, 10);
            }
        });
    }
}
