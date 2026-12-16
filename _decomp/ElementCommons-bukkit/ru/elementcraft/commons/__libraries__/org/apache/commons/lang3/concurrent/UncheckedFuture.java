// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.concurrent.Future;

public interface UncheckedFuture<V> extends Future<V>
{
    default <T> Stream<UncheckedFuture<T>> map(final Collection<Future<T>> futures) {
        return futures.stream().map((Function<? super Future<T>, ? extends UncheckedFuture<T>>)UncheckedFuture::on);
    }
    
    default <T> Collection<UncheckedFuture<T>> on(final Collection<Future<T>> futures) {
        return map(futures).collect((Collector<? super UncheckedFuture<T>, ?, Collection<UncheckedFuture<T>>>)Collectors.toList());
    }
    
    default <T> UncheckedFuture<T> on(final Future<T> future) {
        return new UncheckedFutureImpl<T>(future);
    }
    
    V get();
    
    V get(final long p0, final TimeUnit p1);
}
