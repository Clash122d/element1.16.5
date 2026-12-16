// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

public interface DiscriminatorValueDetails
{
    Object getValue();
    
    default String getIndicatedEntityName() {
        return this.getIndicatedEntity().getEntityName();
    }
    
    EntityMappingType getIndicatedEntity();
}
