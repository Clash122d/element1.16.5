// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.JpaAttributeConverterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ClassmateContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

public class ClassBasedConverterDescriptor extends AbstractConverterDescriptor
{
    public ClassBasedConverterDescriptor(final Class<? extends AttributeConverter<?, ?>> converterClass, final ClassmateContext classmateContext) {
        super(converterClass, null, classmateContext);
    }
    
    public ClassBasedConverterDescriptor(final Class<? extends AttributeConverter<?, ?>> converterClass, final Boolean forceAutoApply, final ClassmateContext classmateContext) {
        super(converterClass, forceAutoApply, classmateContext);
    }
    
    @Override
    protected ManagedBean<? extends AttributeConverter<?, ?>> createManagedBean(final JpaAttributeConverterCreationContext context) {
        return context.getManagedBeanRegistry().getBean(this.getAttributeConverterClass());
    }
}
