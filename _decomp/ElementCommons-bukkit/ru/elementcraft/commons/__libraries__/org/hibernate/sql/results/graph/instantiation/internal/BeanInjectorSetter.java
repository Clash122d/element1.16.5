// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.InstantiationException;
import java.lang.reflect.Method;

class BeanInjectorSetter<T> implements BeanInjector<T>
{
    private final Method setter;
    
    public BeanInjectorSetter(final Method setter) {
        this.setter = setter;
    }
    
    @Override
    public void inject(final T target, final Object value) {
        try {
            this.setter.invoke(target, value);
        }
        catch (final InvocationTargetException e) {
            throw new InstantiationException("Error performing the dynamic instantiation", e.getCause());
        }
        catch (final Exception e2) {
            throw new InstantiationException("Error performing the dynamic instantiation", e2);
        }
    }
}
