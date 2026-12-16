// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Metamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.Statistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.Cache;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FastSessionServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeMetamodelsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindingTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;

public interface SessionFactoryImplementor extends Mapping, SessionFactory, SqmCreationContext, SqlAstCreationContext, QueryParameterBindingTypeResolver
{
    String getUuid();
    
    String getName();
    
    SessionImplementor openSession();
    
    TypeConfiguration getTypeConfiguration();
    
    default SessionFactoryImplementor getSessionFactory() {
        return this;
    }
    
    default MappingMetamodelImplementor getMappingMetamodel() {
        return this.getRuntimeMetamodels().getMappingMetamodel();
    }
    
    QueryEngine getQueryEngine();
    
    HibernateCriteriaBuilder getCriteriaBuilder();
    
    SessionBuilderImplementor withOptions();
    
    SessionImplementor openTemporarySession() throws HibernateException;
    
    CacheImplementor getCache();
    
    StatisticsImplementor getStatistics();
    
    RuntimeMetamodelsImplementor getRuntimeMetamodels();
    
    ServiceRegistryImplementor getServiceRegistry();
    
    EventEngine getEventEngine();
    
    FetchProfile getFetchProfile(final String p0);
    
    Generator getGenerator(final String p0);
    
    EntityNotFoundDelegate getEntityNotFoundDelegate();
    
    void addObserver(final SessionFactoryObserver p0);
    
    CustomEntityDirtinessStrategy getCustomEntityDirtinessStrategy();
    
    CurrentTenantIdentifierResolver<Object> getCurrentTenantIdentifierResolver();
    
    JavaType<Object> getTenantIdentifierJavaType();
    
    FastSessionServices getFastSessionServices();
    
    WrapperOptions getWrapperOptions();
    
    SessionFactoryOptions getSessionFactoryOptions();
    
    FilterDefinition getFilterDefinition(final String p0);
    
    Collection<FilterDefinition> getAutoEnabledFilters();
    
    JdbcServices getJdbcServices();
    
    SqlStringGenerationContext getSqlStringGenerationContext();
    
    RootGraphImplementor<?> findEntityGraphByName(final String p0);
    
    String bestGuessEntityName(final Object p0);
    
    @Deprecated(since = "6.2")
    IdentifierGenerator getIdentifierGenerator(final String p0);
    
    @Deprecated(since = "6.2", forRemoval = true)
    DeserializationResolver<?> getDeserializationResolver();
    
    @Deprecated
    MetamodelImplementor getMetamodel();
    
    @Deprecated(since = "6.2", forRemoval = true)
     <T> BindableType<? super T> resolveParameterBindType(final T p0);
    
    @Deprecated(since = "6.2", forRemoval = true)
     <T> BindableType<T> resolveParameterBindType(final Class<T> p0);
    
    @Deprecated(since = "6.2", forRemoval = true)
    public interface DeserializationResolver<T extends SessionFactoryImplementor> extends Serializable
    {
        T resolve();
    }
}
