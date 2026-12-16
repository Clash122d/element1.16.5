// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.eventbus;

import java.util.Objects;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandle;

public class MethodHandleEventHandler extends EventHandler
{
    private final MethodHandle methodHandle;
    private final String methodName;
    private final Object object;
    
    protected MethodHandleEventHandler(final Priority priority, final Object object, final MethodHandle methodHandle, final String methodName) {
        super(priority);
        this.object = object;
        this.methodHandle = methodHandle.bindTo(object).asType(MethodType.methodType(Void.TYPE, Object.class));
        this.methodName = methodName;
    }
    
    @Override
    public void dispatch(final Object event) throws Exception {
        try {
            this.methodHandle.invokeExact(event);
        }
        catch (final Exception | Error e) {
            throw e;
        }
        catch (final Throwable t) {
            throw new Exception(t);
        }
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.methodName, this.object);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MethodHandleEventHandler that = (MethodHandleEventHandler)o;
        return this.methodName.equals(that.methodName) && Objects.equals(this.object, that.object);
    }
}
