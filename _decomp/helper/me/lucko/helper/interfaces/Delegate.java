// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.interfaces;

public interface Delegate<T>
{
    default Object resolve(Object obj) {
        while (obj instanceof Delegate) {
            final Delegate<?> delegate = (Delegate<?>)obj;
            obj = delegate.getDelegate();
        }
        return obj;
    }
    
    T getDelegate();
}
