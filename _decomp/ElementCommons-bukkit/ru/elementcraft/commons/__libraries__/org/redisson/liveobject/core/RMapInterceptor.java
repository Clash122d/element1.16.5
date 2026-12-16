// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.RuntimeType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.FieldProxy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.FieldValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.AllArguments;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.Origin;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.MapResolver;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class RMapInterceptor
{
    private final CommandAsyncExecutor commandAsyncExecutor;
    private final MapResolver mapResolver;
    private final Class<?> entityClass;
    
    public RMapInterceptor(final CommandAsyncExecutor commandAsyncExecutor, final Class<?> entityClass, final MapResolver mapResolver) {
        this.commandAsyncExecutor = commandAsyncExecutor;
        this.mapResolver = mapResolver;
        this.entityClass = entityClass;
    }
    
    @RuntimeType
    public Object intercept(@Origin final Method method, @AllArguments final Object[] args, @FieldValue("liveObjectId") final Object id, @FieldProxy("liveObjectLiveMap") final LiveObjectInterceptor.Setter mapSetter, @FieldProxy("liveObjectLiveMap") final LiveObjectInterceptor.Getter mapGetter) throws Throwable {
        try {
            final RMap map = this.mapResolver.resolve(this.commandAsyncExecutor, this.entityClass, id, mapSetter, mapGetter);
            return method.invoke(map, args);
        }
        catch (final InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
