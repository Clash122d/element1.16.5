// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.accessors;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;

final class DefaultMethodAccessor implements MethodAccessor
{
    private final Method method;
    private final boolean staticMethod;
    private final MethodHandle methodHandle;
    
    public DefaultMethodAccessor(final Method method, final MethodHandle methodHandle, final boolean staticMethod) {
        this.method = method;
        this.methodHandle = methodHandle;
        this.staticMethod = staticMethod;
    }
    
    @Override
    public Object invoke(final Object target, final Object... args) {
        try {
            return this.methodHandle.invoke(target, args);
        }
        catch (final Throwable throwable) {
            throw new IllegalStateException("Unable to invoke method " + this.method, throwable);
        }
    }
    
    @Override
    public Method getMethod() {
        return this.method;
    }
}
