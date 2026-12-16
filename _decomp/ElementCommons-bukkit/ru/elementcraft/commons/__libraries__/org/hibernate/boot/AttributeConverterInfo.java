// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;

@Deprecated(since = "6.2", forRemoval = true)
@Remove
public interface AttributeConverterInfo
{
    Class<? extends AttributeConverter> getConverterClass();
    
    ConverterDescriptor toConverterDescriptor(final MetadataBuildingContext p0);
}
