// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.AbstractJavaType;

@Incubating
public abstract class FormatMapperBasedJavaType<T> extends AbstractJavaType<T> implements MutabilityPlan<T>
{
    private final TypeConfiguration typeConfiguration;
    
    public FormatMapperBasedJavaType(final Type type, final MutabilityPlan<T> mutabilityPlan, final TypeConfiguration typeConfiguration) {
        super(type, mutabilityPlan);
        this.typeConfiguration = typeConfiguration;
    }
    
    protected abstract FormatMapper getFormatMapper(final TypeConfiguration p0);
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        throw new JdbcTypeRecommendationException("Could not determine recommended JdbcType for Java type '" + this.getTypeName());
    }
    
    @Override
    public String toString(final T value) {
        return this.getFormatMapper(this.typeConfiguration).toString(value, this, this.typeConfiguration.getSessionFactory().getWrapperOptions());
    }
    
    @Override
    public T fromString(final CharSequence string) {
        return this.getFormatMapper(this.typeConfiguration).fromString(string, (JavaType<T>)this, this.typeConfiguration.getSessionFactory().getWrapperOptions());
    }
    
    @Override
    public <X> X unwrap(final T value, final Class<X> type, final WrapperOptions options) {
        if (type.isAssignableFrom(this.getJavaTypeClass())) {
            return (X)value;
        }
        if (type == String.class) {
            return (X)this.getFormatMapper(this.typeConfiguration).toString(value, this, options);
        }
        throw new UnsupportedOperationException("Unwrap strategy not known for this Java type: " + this.getTypeName());
    }
    
    @Override
    public <X> T wrap(final X value, final WrapperOptions options) {
        if (this.getJavaTypeClass().isInstance(value)) {
            return (T)value;
        }
        if (value instanceof String) {
            return this.getFormatMapper(this.typeConfiguration).fromString((CharSequence)value, (JavaType<T>)this, options);
        }
        throw new UnsupportedOperationException("Wrap strategy not known for this Java type: " + this.getTypeName());
    }
    
    @Override
    public MutabilityPlan<T> getMutabilityPlan() {
        final MutabilityPlan<T> mutabilityPlan = super.getMutabilityPlan();
        return (mutabilityPlan == null) ? this : mutabilityPlan;
    }
    
    @Override
    public boolean isMutable() {
        return true;
    }
    
    @Override
    public T deepCopy(final T value) {
        return (value == null) ? null : this.fromString(this.toString(value));
    }
    
    @Override
    public Serializable disassemble(final T value, final SharedSessionContract session) {
        return (value == null) ? null : this.toString(value);
    }
    
    @Override
    public T assemble(final Serializable cached, final SharedSessionContract session) {
        return (cached == null) ? null : this.fromString((CharSequence)cached);
    }
}
