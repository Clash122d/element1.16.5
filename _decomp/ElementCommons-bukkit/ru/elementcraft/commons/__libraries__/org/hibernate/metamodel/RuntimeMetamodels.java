// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface RuntimeMetamodels
{
    JpaMetamodel getJpaMetamodel();
    
    MappingMetamodel getMappingMetamodel();
    
    default EntityMappingType getEntityMappingType(final String entityName) {
        return this.getMappingMetamodel().getEntityDescriptor(entityName);
    }
    
    default EntityMappingType getEntityMappingType(final Class entityType) {
        return this.getMappingMetamodel().getEntityDescriptor(entityType);
    }
    
    default PluralAttributeMapping getPluralAttributeMapping(final String role) {
        return this.getMappingMetamodel().findCollectionDescriptor(role).getAttributeMapping();
    }
    
    @Deprecated
    EmbeddableValuedModelPart getEmbedded(final String p0);
    
    EmbeddableValuedModelPart getEmbedded(final NavigableRole p0);
    
    default String getImportedName(final String name) {
        return this.getMappingMetamodel().getImportedName(name);
    }
}
