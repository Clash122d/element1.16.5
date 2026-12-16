// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ConverterAutoApplyHandler
{
    ConverterDescriptor findAutoApplyConverterForAttribute(final XProperty p0, final MetadataBuildingContext p1);
    
    ConverterDescriptor findAutoApplyConverterForCollectionElement(final XProperty p0, final MetadataBuildingContext p1);
    
    ConverterDescriptor findAutoApplyConverterForMapKey(final XProperty p0, final MetadataBuildingContext p1);
}
