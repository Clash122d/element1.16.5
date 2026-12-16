// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.eventbus;

import java.util.Objects;
import com.google.common.base.Preconditions;
import java.lang.reflect.Method;

public class MethodEventHandler extends EventHandler
{
    private final Object object;
    private final Method method;
    
    public MethodEventHandler(final Priority priority, final Object object, final Method method) {
        super(priority);
        Preconditions.checkNotNull((Object)method);
        this.object = object;
        this.method = method;
    }
    
    public Method getMethod() {
        return this.method;
    }
    
    @Override
    public void dispatch(final Object event) throws Exception {
        this.method.invoke(this.object, event);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MethodEventHandler that = (MethodEventHandler)o;
        return this.method.equals(that.method) && Objects.equals(this.object, that.object);
    }
    
    @Override
    public int hashCode() {
        int result = (this.object != null) ? this.object.hashCode() : 0;
        result = 31 * result + this.method.hashCode();
        return result;
    }
}
