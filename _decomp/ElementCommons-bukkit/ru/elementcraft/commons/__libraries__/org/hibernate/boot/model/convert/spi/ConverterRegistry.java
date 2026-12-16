// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ConverterRegistry
{
    void addAttributeConverter(final ConverterDescriptor p0);
    
    void addAttributeConverter(final Class<? extends AttributeConverter<?, ?>> p0);
    
    void addOverridableConverter(final Class<? extends AttributeConverter<?, ?>> p0);
    
    void addRegisteredConversion(final RegisteredConversion p0);
    
    ConverterAutoApplyHandler getAttributeConverterAutoApplyHandler();
}
