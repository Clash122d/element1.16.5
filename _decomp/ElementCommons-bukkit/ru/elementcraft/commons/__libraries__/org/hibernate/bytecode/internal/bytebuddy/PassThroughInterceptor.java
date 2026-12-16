// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy;

import java.lang.reflect.Method;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyConfiguration;

public class PassThroughInterceptor implements ProxyConfiguration.Interceptor
{
    private HashMap<Object, Object> data;
    private final String proxiedClassName;
    
    public PassThroughInterceptor(final String proxiedClassName) {
        this.data = new HashMap<Object, Object>();
        this.proxiedClassName = proxiedClassName;
    }
    
    @Override
    public Object intercept(final Object instance, final Method method, final Object[] arguments) throws Exception {
        final String name = method.getName();
        if ("toString".equals(name) && arguments.length == 0) {
            return this.proxiedClassName + "@" + System.identityHashCode(instance);
        }
        if ("equals".equals(name) && arguments.length == 1) {
            return instance == arguments[0];
        }
        if ("hashCode".equals(name) && arguments.length == 0) {
            return System.identityHashCode(instance);
        }
        if (name.startsWith("get") && this.hasGetterSignature(method)) {
            final String propName = name.substring(3);
            return this.data.get(propName);
        }
        if (name.startsWith("is") && this.hasGetterSignature(method)) {
            final String propName = name.substring(2);
            return this.data.get(propName);
        }
        if (name.startsWith("set") && this.hasSetterSignature(method)) {
            final String propName = name.substring(3);
            this.data.put(propName, arguments[0]);
            return null;
        }
        return null;
    }
    
    private boolean hasGetterSignature(final Method method) {
        return method.getParameterCount() == 0 && method.getReturnType() != null;
    }
    
    private boolean hasSetterSignature(final Method method) {
        return method.getParameterCount() == 1 && (method.getReturnType() == null || method.getReturnType() == Void.TYPE);
    }
}
