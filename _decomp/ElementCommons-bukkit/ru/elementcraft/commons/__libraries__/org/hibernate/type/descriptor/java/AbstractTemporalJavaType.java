// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.Comparator;

public abstract class AbstractTemporalJavaType<T> extends AbstractClassJavaType<T> implements TemporalJavaType<T>
{
    protected AbstractTemporalJavaType(final Class<? extends T> type) {
        super(type);
    }
    
    protected AbstractTemporalJavaType(final Class<? extends T> type, final MutabilityPlan<? extends T> mutabilityPlan) {
        super(type, mutabilityPlan);
    }
    
    public AbstractTemporalJavaType(final Class<? extends T> type, final MutabilityPlan<? extends T> mutabilityPlan, final Comparator<? extends T> comparator) {
        super(type, mutabilityPlan, comparator);
    }
    
    @Override
    public final <X> TemporalJavaType<X> resolveTypeForPrecision(final TemporalType precision, final TypeConfiguration typeConfiguration) {
        if (precision == null) {
            return this.forMissingPrecision(typeConfiguration);
        }
        switch (precision) {
            case DATE: {
                return this.forDatePrecision(typeConfiguration);
            }
            case TIME: {
                return this.forTimePrecision(typeConfiguration);
            }
            case TIMESTAMP: {
                return this.forTimestampPrecision(typeConfiguration);
            }
            default: {
                throw new IllegalArgumentException("Unrecognized JPA TemporalType precision [" + precision);
            }
        }
    }
    
    private <X> TemporalJavaType<X> forMissingPrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    protected <X> TemporalJavaType<X> forTimestampPrecision(final TypeConfiguration typeConfiguration) {
        throw new UnsupportedOperationException(this + " as `jakarta.persistence.TemporalType.TIMESTAMP` not supported");
    }
    
    protected <X> TemporalJavaType<X> forDatePrecision(final TypeConfiguration typeConfiguration) {
        throw new UnsupportedOperationException(this + " as `jakarta.persistence.TemporalType.DATE` not supported");
    }
    
    protected <X> TemporalJavaType<X> forTimePrecision(final TypeConfiguration typeConfiguration) {
        throw new UnsupportedOperationException(this + " as `jakarta.persistence.TemporalType.TIME` not supported");
    }
    
    @Override
    public String toString() {
        return "TemporalJavaType(javaType=" + this.getTypeName();
    }
}
