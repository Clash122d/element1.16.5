// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.AbstractJavaType;

public final class UnknownBasicJavaType<T> extends AbstractJavaType<T>
{
    private final String typeName;
    
    public UnknownBasicJavaType(final Class<T> type) {
        this(type, type.getTypeName());
    }
    
    public UnknownBasicJavaType(final Class<T> type, final String typeName) {
        super(type);
        this.typeName = typeName;
    }
    
    public UnknownBasicJavaType(final Class<T> type, final MutabilityPlan<T> mutabilityPlan) {
        super(type, mutabilityPlan);
        this.typeName = type.getTypeName();
    }
    
    public UnknownBasicJavaType(final Type type, final MutabilityPlan<T> mutabilityPlan) {
        super(type, mutabilityPlan);
        this.typeName = type.getTypeName();
    }
    
    @Override
    public String getTypeName() {
        return this.typeName;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        throw new JdbcTypeRecommendationException("Could not determine recommended JdbcType for Java type '" + this.getTypeName());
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
        if (type.isAssignableFrom(this.getJavaTypeClass())) {
            return (X)value;
        }
        throw new UnsupportedOperationException("Unwrap strategy not known for this Java type: " + this.getTypeName());
    }
    
    @Override
    public <X> T wrap(final X value, final WrapperOptions options) {
        if (this.getJavaTypeClass().isInstance(value)) {
            return (T)value;
        }
        throw new UnsupportedOperationException("Wrap strategy not known for this Java type: " + this.getTypeName());
    }
    
    @Override
    public String toString() {
        return "BasicJavaType(" + this.getTypeName();
    }
}
