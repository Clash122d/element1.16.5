// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutableMutabilityPlan;

public class AttributeConverterMutabilityPlanImpl<T> extends MutableMutabilityPlan<T>
{
    private final JpaAttributeConverter converter;
    private final boolean mutable;
    
    public AttributeConverterMutabilityPlanImpl(final JpaAttributeConverter converter, final boolean mutable) {
        this.converter = converter;
        this.mutable = mutable;
    }
    
    @Override
    public boolean isMutable() {
        return this.mutable;
    }
    
    @Override
    protected T deepCopyNotNull(final T value) {
        return (T)this.converter.toDomainValue(this.converter.toRelationalValue(value));
    }
    
    @Override
    public Serializable disassemble(final T value, final SharedSessionContract session) {
        return (Serializable)(this.mutable ? this.converter.toRelationalValue(value) : ((Serializable)value));
    }
    
    @Override
    public T assemble(final Serializable cached, final SharedSessionContract session) {
        return (T)(this.mutable ? this.converter.toDomainValue(cached) : cached);
    }
}
