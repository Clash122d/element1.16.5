// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.IdentifierValue;

public interface CompositeIdentifierMapping extends EntityIdentifierMapping, EmbeddableValuedModelPart
{
    default int getFetchableKey() {
        return -1;
    }
    
    default IdentifierValue getUnsavedStrategy() {
        return IdentifierValue.UNDEFINED;
    }
    
    boolean hasContainingClass();
    
    EmbeddableMappingType getPartMappingType();
    
    EmbeddableMappingType getMappedIdEmbeddableTypeDescriptor();
}
