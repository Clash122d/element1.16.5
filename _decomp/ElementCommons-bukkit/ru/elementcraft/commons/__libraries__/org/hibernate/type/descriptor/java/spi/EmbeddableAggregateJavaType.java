// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.DelayedStructJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.AbstractClassJavaType;

public class EmbeddableAggregateJavaType<T> extends AbstractClassJavaType<T>
{
    private final String structName;
    
    public EmbeddableAggregateJavaType(final Class<T> type, final String structName) {
        super(type);
        this.structName = structName;
    }
    
    public String getStructName() {
        return this.structName;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        final BasicType<T> basicType = context.getTypeConfiguration().getBasicTypeForJavaType(this.getJavaType());
        if (basicType != null) {
            return basicType.getJdbcType();
        }
        if (this.structName != null) {
            final JdbcTypeRegistry jdbcTypeRegistry = context.getTypeConfiguration().getJdbcTypeRegistry();
            final AggregateJdbcType aggregateDescriptor = jdbcTypeRegistry.findAggregateDescriptor(this.structName);
            if (aggregateDescriptor != null) {
                return aggregateDescriptor;
            }
            if (jdbcTypeRegistry.findDescriptor(2002) != null) {
                return new DelayedStructJdbcType(this, this.structName);
            }
        }
        final JdbcType descriptor = context.getJdbcType(3001);
        if (descriptor != null) {
            return descriptor;
        }
        throw new JdbcTypeRecommendationException("Could not determine recommended JdbcType for `" + this.getTypeName());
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
