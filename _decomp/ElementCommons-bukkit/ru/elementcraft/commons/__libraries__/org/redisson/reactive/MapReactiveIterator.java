// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import java.util.AbstractMap;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.Consumer;

public class MapReactiveIterator<K, V, M> implements Consumer<FluxSink<M>>
{
    private final RedissonMap<K, V> map;
    private final String pattern;
    private final int count;
    
    public MapReactiveIterator(final RedissonMap<K, V> map, final String pattern, final int count) {
        this.map = map;
        this.pattern = pattern;
        this.count = count;
    }
    
    @Override
    public void accept(final FluxSink<M> emitter) {
        emitter.onRequest(new IteratorConsumer<M>(emitter) {
            @Override
            protected boolean tryAgain() {
                return MapReactiveIterator.this.tryAgain();
            }
            
            @Override
            protected Object transformValue(final Object value) {
                return MapReactiveIterator.this.getValue((Map.Entry<Object, Object>)value);
            }
            
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return MapReactiveIterator.this.scanIterator(client, nextIterPos);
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
                return MapReactiveIterator.this.map.put(entry.getKey(), value);
            }
        };
    }
    
    public RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
        return (RFuture)this.map.scanIteratorAsync(this.map.getRawName(), client, nextIterPos, this.pattern, this.count);
    }
}
