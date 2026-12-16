// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;

class DelegatingInvocationHandler<T> implements InvocationHandler
{
    private volatile boolean initialized;
    private T delegate;
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        try {
            Preconditions.checkState(this.initialized, (Object)"This is a proxy used to support circular references. The object we're proxying is not constructed yet. Please wait until after injection has completed to use this object.");
            Preconditions.checkNotNull(this.delegate, (Object)"This is a proxy used to support circular references. The object we're  proxying is initialized to null. No methods can be called.");
            return method.invoke(this.delegate, args);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        catch (final IllegalArgumentException e2) {
            throw new RuntimeException(e2);
        }
        catch (final InvocationTargetException e3) {
            throw e3.getTargetException();
        }
    }
    
    void setDelegate(final T delegate) {
        this.delegate = delegate;
        this.initialized = true;
    }
}
