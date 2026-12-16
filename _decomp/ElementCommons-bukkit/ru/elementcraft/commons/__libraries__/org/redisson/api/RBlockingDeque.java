// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveArgs;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.BlockingDeque;

public interface RBlockingDeque<V> extends BlockingDeque<V>, RBlockingQueue<V>, RDeque<V>, RBlockingDequeAsync<V>
{
    V pollFirstFromAny(final long p0, final TimeUnit p1, final String... p2) throws InterruptedException;
    
    V pollLastFromAny(final long p0, final TimeUnit p1, final String... p2) throws InterruptedException;
    
    V move(final Duration p0, final DequeMoveArgs p1);
    
    @Deprecated
    int subscribeOnFirstElements(final Consumer<V> p0);
    
    @Deprecated
    int subscribeOnLastElements(final Consumer<V> p0);
    
    int subscribeOnFirstElements(final Function<V, CompletionStage<Void>> p0);
    
    int subscribeOnLastElements(final Function<V, CompletionStage<Void>> p0);
}
