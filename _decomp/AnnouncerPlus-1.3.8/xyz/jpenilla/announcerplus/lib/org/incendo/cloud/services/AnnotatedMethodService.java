// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services;

import java.util.Objects;
import java.lang.invoke.MethodHandles;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.annotation.Order;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandle;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;

class AnnotatedMethodService<Context, Result> implements Service<Context, Result>
{
    private final ExecutionOrder executionOrder;
    private final MethodHandle methodHandle;
    private final Method method;
    private final Object instance;
    
    AnnotatedMethodService(final Object instance, final Method method) throws Exception {
        ExecutionOrder executionOrder = ExecutionOrder.SOON;
        try {
            final Order order = method.getAnnotation(Order.class);
            if (order != null) {
                executionOrder = order.value();
            }
        }
        catch (final Exception ex) {}
        this.instance = instance;
        this.executionOrder = executionOrder;
        method.setAccessible(true);
        this.methodHandle = MethodHandles.lookup().unreflect(method);
        this.method = method;
    }
    
    @Override
    public Result handle(final Context context) {
        try {
            return (Result)this.methodHandle.invoke(this.instance, (Object)context);
        }
        catch (final Throwable throwable) {
            new IllegalStateException(String.format("Failed to call method service implementation '%s' in class '%s'", this.method.getName(), this.instance.getClass().getCanonicalName()), throwable).printStackTrace();
            return null;
        }
    }
    
    @Override
    public ExecutionOrder order() {
        return this.executionOrder;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AnnotatedMethodService<?, ?> that = (AnnotatedMethodService<?, ?>)o;
        return Objects.equals(this.methodHandle, that.methodHandle);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.methodHandle);
    }
}
