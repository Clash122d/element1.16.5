// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.ProxyBuilder;

public class ReactiveProxyBuilder
{
    public static <T> T create(final CommandReactiveExecutor commandExecutor, final Object instance, final Class<T> clazz) {
        return create(commandExecutor, instance, null, clazz);
    }
    
    public static <T> T create(final CommandReactiveExecutor commandExecutor, final Object instance, final Object implementation, final Class<T> clazz) {
        return ProxyBuilder.create(new ProxyBuilder.Callback() {
            @Override
            public Object execute(final Callable<RFuture<Object>> callable, final Method instanceMethod) {
                final Mono<Object> result = commandExecutor.reactive(callable);
                if (instanceMethod.getReturnType().isAssignableFrom(Flux.class)) {
                    final Mono<Iterable> monoListResult = (Mono<Iterable>)result.cast(Iterable.class);
                    return monoListResult.flatMapMany((Function<? super Iterable, ? extends Publisher<?>>)Flux::fromIterable);
                }
                return result;
            }
        }, instance, implementation, clazz, commandExecutor.getServiceManager());
    }
}
