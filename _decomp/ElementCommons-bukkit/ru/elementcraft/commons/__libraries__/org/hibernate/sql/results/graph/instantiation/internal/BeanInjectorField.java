// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.InstantiationException;
import java.lang.reflect.Field;

class BeanInjectorField<T> implements BeanInjector<T>
{
    private final Field field;
    
    public BeanInjectorField(final Field field) {
        this.field = field;
    }
    
    @Override
    public void inject(final T target, final Object value) {
        try {
            this.field.set(target, value);
        }
        catch (final Exception e) {
            throw new InstantiationException("Error performing the dynamic instantiation", e);
        }
    }
}
