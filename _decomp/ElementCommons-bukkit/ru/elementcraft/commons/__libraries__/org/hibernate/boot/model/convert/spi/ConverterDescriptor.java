// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

public interface ConverterDescriptor
{
    public static final String TYPE_NAME_PREFIX = "converted::";
    
    Class<? extends AttributeConverter<?, ?>> getAttributeConverterClass();
    
    ResolvedType getDomainValueResolvedType();
    
    ResolvedType getRelationalValueResolvedType();
    
    AutoApplicableConverterDescriptor getAutoApplyDescriptor();
    
    JpaAttributeConverter<?, ?> createJpaAttributeConverter(final JpaAttributeConverterCreationContext p0);
    
    default boolean overrideable() {
        return false;
    }
}
