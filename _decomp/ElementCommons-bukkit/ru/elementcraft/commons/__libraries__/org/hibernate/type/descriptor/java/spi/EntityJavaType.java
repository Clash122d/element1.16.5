// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.IncomparableComparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.AbstractClassJavaType;

public class EntityJavaType<T> extends AbstractClassJavaType<T>
{
    public EntityJavaType(final Class<T> type, final MutabilityPlan<T> mutabilityPlan) {
        super(type, mutabilityPlan, IncomparableComparator.INSTANCE);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        throw new JdbcTypeRecommendationException("Could not determine recommended JdbcType for '" + this.getTypeName());
    }
    
    @Override
    public int extractHashCode(final T value) {
        return System.identityHashCode(value);
    }
    
    @Override
    public boolean areEqual(final T one, final T another) {
        return one == another;
    }
    
    @Override
    public boolean isInstance(final Object value) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(value);
        final Class<T> javaTypeClass = this.getJavaTypeClass();
        if (lazyInitializer != null) {
            return javaTypeClass.isAssignableFrom(lazyInitializer.getPersistentClass()) || javaTypeClass.isAssignableFrom(lazyInitializer.getImplementationClass());
        }
        return javaTypeClass.isAssignableFrom(value.getClass());
    }
    
    @Override
    public String toString(final T value) {
        return value.toString();
    }
    
    @Override
    public T fromString(final CharSequence string) {
        throw new UnsupportedOperationException("Conversion from String strategy not known for this Java type: " + this.getTypeName());
    }
    
    @Override
    public <X> X unwrap(final T value, final Class<X> type, final WrapperOptions options) {
        throw new UnsupportedOperationException("Unwrap strategy not known for this Java type: " + this.getTypeName());
    }
    
    @Override
    public <X> T wrap(final X value, final WrapperOptions options) {
        throw new UnsupportedOperationException("Wrap strategy not known for this Java type: " + this.getTypeName());
    }
    
    @Override
    public String toString() {
        return "EntityJavaType(" + this.getTypeName();
    }
}
