// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class MonoBridges
{
    static <R> Mono<R> zip(final Function<? super Object[], ? extends R> combinator, final Mono<?>[] monos) {
        return Mono.zip(combinator, monos);
    }
    
    static Mono<Void> when(final Publisher<?>[] sources) {
        return Mono.when(sources);
    }
}
