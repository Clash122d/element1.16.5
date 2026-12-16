// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorValueDetails;

public class DiscriminatorValueDetailsImpl implements DiscriminatorValueDetails
{
    private final Object value;
    private final EntityMappingType matchedEntityDescriptor;
    
    public DiscriminatorValueDetailsImpl(final Object value, final EntityMappingType matchedEntityDescriptor) {
        this.value = value;
        this.matchedEntityDescriptor = matchedEntityDescriptor;
    }
    
    @Override
    public Object getValue() {
        return this.value;
    }
    
    @Override
    public EntityMappingType getIndicatedEntity() {
        return this.matchedEntityDescriptor;
    }
}
