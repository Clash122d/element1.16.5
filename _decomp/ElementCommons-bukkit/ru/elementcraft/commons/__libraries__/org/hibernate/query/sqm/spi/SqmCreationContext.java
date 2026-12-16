// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SqmCreationContext
{
    JpaMetamodelImplementor getJpaMetamodel();
    
    default ServiceRegistry getServiceRegistry() {
        return this.getJpaMetamodel().getServiceRegistry();
    }
    
    default TypeConfiguration getTypeConfiguration() {
        return this.getJpaMetamodel().getTypeConfiguration();
    }
    
    QueryEngine getQueryEngine();
    
    default NodeBuilder getNodeBuilder() {
        return this.getQueryEngine().getCriteriaBuilder();
    }
}
