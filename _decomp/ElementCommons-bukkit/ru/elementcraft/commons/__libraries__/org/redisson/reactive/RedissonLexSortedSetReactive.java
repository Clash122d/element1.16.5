// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSet;

public class RedissonLexSortedSetReactive
{
    private final RLexSortedSet instance;
    
    public RedissonLexSortedSetReactive(final RLexSortedSet instance) {
        this.instance = instance;
    }
    
    public Publisher<Boolean> addAll(final Publisher<? extends String> c) {
        return new PublisherAdder<String>() {
            @Override
            public RFuture<Boolean> add(final Object e) {
                return RedissonLexSortedSetReactive.this.instance.addAsync((String)e);
            }
        }.addAll(c);
    }
    
    private Publisher<String> scanIteratorReactive(final String pattern, final int count) {
        return (Publisher<String>)Flux.create((Consumer<? super FluxSink<Object>>)new SetReactiveIterator<String>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((RedissonScoredSortedSet)RedissonLexSortedSetReactive.this.instance).scanIteratorAsync(client, nextIterPos, pattern, count);
            }
        });
    }
    
    public Publisher<String> iterator() {
        return this.scanIteratorReactive(null, 10);
    }
    
    public Publisher<String> iterator(final String pattern) {
        return this.scanIteratorReactive(pattern, 10);
    }
    
    public Publisher<String> iterator(final int count) {
        return this.scanIteratorReactive(null, count);
    }
    
    public Publisher<String> iterator(final String pattern, final int count) {
        return this.scanIteratorReactive(pattern, count);
    }
}
