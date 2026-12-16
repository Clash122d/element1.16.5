// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.Graph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultGraphNode;

public interface EntityResultGraphNode extends DomainResultGraphNode, FetchParent
{
    NavigablePath getNavigablePath();
    
    EntityValuedModelPart getEntityValuedModelPart();
    
    default boolean containsAnyNonScalarResults() {
        return true;
    }
    
    default JavaType<?> getResultJavaType() {
        return this.getEntityValuedModelPart().getEntityMappingType().getMappedJavaType();
    }
    
    default EntityMappingType getReferencedMappingContainer() {
        return this.getEntityValuedModelPart().getEntityMappingType();
    }
    
    default boolean appliesTo(final GraphImplementor<?> graphImplementor, final JpaMetamodel metamodel) {
        final String entityName = this.getEntityValuedModelPart().getEntityMappingType().getEntityName();
        return GraphHelper.appliesTo(graphImplementor, metamodel.entity(entityName));
    }
}
