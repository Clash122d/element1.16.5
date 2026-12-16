// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.AbstractClassJavaType;

public class JavaTypeBasicAdaptor<T> extends AbstractClassJavaType<T>
{
    public JavaTypeBasicAdaptor(final Class<T> type) {
        super(type);
    }
    
    public JavaTypeBasicAdaptor(final Class<T> type, final MutabilityPlan<T> mutabilityPlan) {
        super(type, mutabilityPlan);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        throw new JdbcTypeRecommendationException("Could not determine recommended JdbcType for '" + this.getTypeName());
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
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
        return "JavaTypeBasicAdaptor(" + this.getTypeName();
    }
}
