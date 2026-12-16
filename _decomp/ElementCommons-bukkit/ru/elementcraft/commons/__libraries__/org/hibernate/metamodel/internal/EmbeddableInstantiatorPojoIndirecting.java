// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;

public class EmbeddableInstantiatorPojoIndirecting extends AbstractPojoInstantiator implements EmbeddableInstantiator
{
    protected final Constructor<?> constructor;
    protected final int[] index;
    
    protected EmbeddableInstantiatorPojoIndirecting(final Constructor<?> constructor, final int[] index) {
        super(constructor.getDeclaringClass());
        this.constructor = constructor;
        this.index = index;
    }
    
    public static EmbeddableInstantiatorPojoIndirecting of(final String[] propertyNames, final Constructor<?> constructor, final String[] componentNames) {
        if (componentNames == null) {
            throw new IllegalArgumentException("Can't determine field assignment for constructor: " + constructor);
        }
        final int[] index = new int[componentNames.length];
        if (EmbeddableHelper.resolveIndex(propertyNames, componentNames, index)) {
            return new EmbeddableInstantiatorPojoIndirectingWithGap(constructor, index);
        }
        return new EmbeddableInstantiatorPojoIndirecting(constructor, index);
    }
    
    @Override
    public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
        try {
            final Object[] originalValues = valuesAccess.getValues();
            final Object[] values = new Object[originalValues.length];
            for (int i = 0; i < values.length; ++i) {
                values[i] = originalValues[this.index[i]];
            }
            return this.constructor.newInstance(values);
        }
        catch (final Exception e) {
            throw new InstantiationException("Could not instantiate entity", this.getMappedPojoClass(), e);
        }
    }
    
    private static class EmbeddableInstantiatorPojoIndirectingWithGap extends EmbeddableInstantiatorPojoIndirecting
    {
        public EmbeddableInstantiatorPojoIndirectingWithGap(final Constructor<?> constructor, final int[] index) {
            super(constructor, index);
        }
        
        @Override
        public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
            try {
                final Object[] originalValues = valuesAccess.getValues();
                final Object[] values = new Object[this.index.length];
                for (int i = 0; i < values.length; ++i) {
                    final int index = this.index[i];
                    if (index >= 0) {
                        values[i] = originalValues[index];
                    }
                }
                return this.constructor.newInstance(values);
            }
            catch (final Exception e) {
                throw new InstantiationException("Could not instantiate entity", this.getMappedPojoClass(), e);
            }
        }
    }
}
