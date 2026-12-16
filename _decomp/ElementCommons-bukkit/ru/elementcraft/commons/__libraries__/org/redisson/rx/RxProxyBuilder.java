// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.ProxyBuilder;

public class RxProxyBuilder
{
    public static <T> T create(final CommandRxExecutor commandExecutor, final Object instance, final Class<T> clazz) {
        return create(commandExecutor, instance, null, clazz);
    }
    
    public static <T> T create(final CommandRxExecutor commandExecutor, final Object instance, final Object implementation, final Class<T> clazz) {
        return ProxyBuilder.create(new ProxyBuilder.Callback() {
            @Override
            public Object execute(final Callable<RFuture<Object>> callable, final Method instanceMethod) {
                final Flowable<Object> flowable = commandExecutor.flowable(callable);
                if (instanceMethod.getReturnType() == Completable.class) {
                    return flowable.ignoreElements();
                }
                if (instanceMethod.getReturnType() == Single.class) {
                    return flowable.singleOrError();
                }
                return flowable.singleElement();
            }
        }, instance, implementation, clazz, commandExecutor.getServiceManager());
    }
}
