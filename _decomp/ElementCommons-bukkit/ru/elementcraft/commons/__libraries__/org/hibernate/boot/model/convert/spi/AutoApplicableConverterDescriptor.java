// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;

public interface AutoApplicableConverterDescriptor
{
    ConverterDescriptor getAutoAppliedConverterDescriptorForAttribute(final XProperty p0, final MetadataBuildingContext p1);
    
    ConverterDescriptor getAutoAppliedConverterDescriptorForCollectionElement(final XProperty p0, final MetadataBuildingContext p1);
    
    ConverterDescriptor getAutoAppliedConverterDescriptorForMapKey(final XProperty p0, final MetadataBuildingContext p1);
}
