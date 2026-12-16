// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.RuntimeType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.FieldValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.StubValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.AllArguments;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.Origin;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.This;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PrimeAmongSecondarySupertypes;

public interface ProxyConfiguration extends PrimeAmongSecondarySupertypes
{
    public static final String INTERCEPTOR_FIELD_NAME = "$$_hibernate_interceptor";
    
    void $$_hibernate_set_interceptor(final Interceptor p0);
    
    default ProxyConfiguration asProxyConfiguration() {
        return this;
    }
    
    public static class InterceptorDispatcher
    {
        @RuntimeType
        public static Object intercept(@This final Object instance, @Origin final Method method, @AllArguments final Object[] arguments, @StubValue final Object stubValue, @FieldValue("$$_hibernate_interceptor") final Interceptor interceptor) throws Throwable {
            if (interceptor != null) {
                return interceptor.intercept(instance, method, arguments);
            }
            if (method.getName().equals("getHibernateLazyInitializer")) {
                return instance;
            }
            return stubValue;
        }
    }
    
    public interface Interceptor
    {
        @RuntimeType
        Object intercept(@This final Object p0, @Origin final Method p1, @AllArguments final Object[] p2) throws Throwable;
    }
}
