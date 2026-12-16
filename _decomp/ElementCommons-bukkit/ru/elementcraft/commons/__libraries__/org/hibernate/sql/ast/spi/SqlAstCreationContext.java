// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface SqlAstCreationContext
{
    SessionFactoryImplementor getSessionFactory();
    
    MappingMetamodelImplementor getMappingMetamodel();
    
    ServiceRegistry getServiceRegistry();
    
    Integer getMaximumFetchDepth();
}
