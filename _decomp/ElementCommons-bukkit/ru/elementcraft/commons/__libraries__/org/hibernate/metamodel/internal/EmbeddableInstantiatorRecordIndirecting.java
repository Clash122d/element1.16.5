// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;

public class EmbeddableInstantiatorRecordIndirecting extends EmbeddableInstantiatorRecordStandard
{
    protected final int[] index;
    
    public EmbeddableInstantiatorRecordIndirecting(final Class<?> javaType, final int[] index) {
        super(javaType);
        this.index = index;
    }
    
    public static EmbeddableInstantiatorRecordIndirecting of(final Class<?> javaType, final String[] propertyNames) {
        final String[] componentNames = ReflectHelper.getRecordComponentNames(javaType);
        final int[] index = new int[componentNames.length];
        if (EmbeddableHelper.resolveIndex(propertyNames, componentNames, index)) {
            return new EmbeddableInstantiatorRecordIndirectingWithGap(javaType, index);
        }
        return new EmbeddableInstantiatorRecordIndirecting(javaType, index);
    }
    
    @Override
    public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
        if (this.constructor == null) {
            throw new InstantiationException("Unable to locate constructor for embeddable", this.getMappedPojoClass());
        }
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
    
    private static class EmbeddableInstantiatorRecordIndirectingWithGap extends EmbeddableInstantiatorRecordIndirecting
    {
        public EmbeddableInstantiatorRecordIndirectingWithGap(final Class<?> javaType, final int[] index) {
            super(javaType, index);
        }
        
        @Override
        public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
            if (this.constructor == null) {
                throw new InstantiationException("Unable to locate constructor for embeddable", this.getMappedPojoClass());
            }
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
