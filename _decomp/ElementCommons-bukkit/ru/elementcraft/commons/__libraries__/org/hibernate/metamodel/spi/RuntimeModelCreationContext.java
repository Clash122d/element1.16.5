// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterCreationContext;

public interface RuntimeModelCreationContext extends PersisterCreationContext
{
    SessionFactoryImplementor getSessionFactory();
    
    BootstrapContext getBootstrapContext();
    
    MetadataImplementor getBootModel();
    
    MappingMetamodelImplementor getDomainModel();
    
    default TypeConfiguration getTypeConfiguration() {
        return this.getBootstrapContext().getTypeConfiguration();
    }
    
    default JavaTypeRegistry getJavaTypeRegistry() {
        return this.getTypeConfiguration().getJavaTypeRegistry();
    }
    
    default MetadataImplementor getMetadata() {
        return this.getBootModel();
    }
    
    SqmFunctionRegistry getFunctionRegistry();
    
    Map<String, Object> getSettings();
    
    Dialect getDialect();
    
    CacheImplementor getCache();
    
    SessionFactoryOptions getSessionFactoryOptions();
    
    JdbcServices getJdbcServices();
    
    SqlStringGenerationContext getSqlStringGenerationContext();
    
    ServiceRegistry getServiceRegistry();
}
