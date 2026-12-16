// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ProvidedInstanceManagedBeanImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.JpaAttributeConverterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassmateContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

public class InstanceBasedConverterDescriptor extends AbstractConverterDescriptor
{
    private final AttributeConverter<?, ?> converterInstance;
    
    public InstanceBasedConverterDescriptor(final AttributeConverter<?, ?> converterInstance, final ClassmateContext classmateContext) {
        this(converterInstance, null, classmateContext);
    }
    
    public InstanceBasedConverterDescriptor(final AttributeConverter<?, ?> converterInstance, final Boolean forceAutoApply, final ClassmateContext classmateContext) {
        super(converterInstance.getClass(), forceAutoApply, classmateContext);
        this.converterInstance = converterInstance;
    }
    
    @Override
    protected ManagedBean<? extends AttributeConverter<?, ?>> createManagedBean(final JpaAttributeConverterCreationContext context) {
        return new ProvidedInstanceManagedBeanImpl<AttributeConverter<?, ?>>((AttributeConverter<?, ?>)this.converterInstance);
    }
}
