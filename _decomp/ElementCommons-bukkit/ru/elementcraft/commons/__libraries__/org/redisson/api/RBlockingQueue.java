// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.List;
import java.util.Map;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.BlockingQueue;

public interface RBlockingQueue<V> extends BlockingQueue<V>, RQueue<V>, RBlockingQueueAsync<V>
{
    V pollFromAny(final long p0, final TimeUnit p1, final String... p2) throws InterruptedException;
    
    Entry<String, V> pollFromAnyWithName(final Duration p0, final String... p1) throws InterruptedException;
    
    Map<String, List<V>> pollFirstFromAny(final Duration p0, final int p1, final String... p2) throws InterruptedException;
    
    Map<String, List<V>> pollLastFromAny(final Duration p0, final int p1, final String... p2) throws InterruptedException;
    
    Entry<String, V> pollLastFromAnyWithName(final Duration p0, final String... p1) throws InterruptedException;
    
    V pollLastAndOfferFirstTo(final String p0, final long p1, final TimeUnit p2) throws InterruptedException;
    
    V takeLastAndOfferFirstTo(final String p0) throws InterruptedException;
    
    @Deprecated
    int subscribeOnElements(final Consumer<V> p0);
    
    int subscribeOnElements(final Function<V, CompletionStage<Void>> p0);
    
    void unsubscribe(final int p0);
}
