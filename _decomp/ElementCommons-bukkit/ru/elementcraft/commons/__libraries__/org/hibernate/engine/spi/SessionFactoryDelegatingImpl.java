// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Metamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.Statistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.Cache;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SynchronizationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManager;
import javax.naming.NamingException;
import javax.naming.Reference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FastSessionServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Query;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceUnitUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeMetamodelsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.relational.SchemaManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.StatelessSession;
import ru.elementcraft.commons.__libraries__.org.hibernate.StatelessSessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;

public class SessionFactoryDelegatingImpl implements SessionFactoryImplementor, SessionFactory
{
    private final SessionFactoryImplementor delegate;
    
    public SessionFactoryDelegatingImpl(final SessionFactoryImplementor delegate) {
        this.delegate = delegate;
    }
    
    protected SessionFactoryImplementor delegate() {
        return this.delegate;
    }
    
    @Override
    public SessionFactoryOptions getSessionFactoryOptions() {
        return this.delegate.getSessionFactoryOptions();
    }
    
    @Override
    public SessionBuilderImplementor withOptions() {
        return this.delegate.withOptions();
    }
    
    @Override
    public SessionImplementor openSession() throws HibernateException {
        return this.delegate.openSession();
    }
    
    @Override
    public Session getCurrentSession() throws HibernateException {
        return this.delegate.getCurrentSession();
    }
    
    @Override
    public StatelessSessionBuilder withStatelessOptions() {
        return this.delegate.withStatelessOptions();
    }
    
    @Override
    public StatelessSession openStatelessSession() {
        return this.delegate.openStatelessSession();
    }
    
    @Override
    public StatelessSession openStatelessSession(final Connection connection) {
        return this.delegate.openStatelessSession(connection);
    }
    
    @Override
    public StatisticsImplementor getStatistics() {
        return this.delegate.getStatistics();
    }
    
    @Override
    public SchemaManager getSchemaManager() {
        return this.delegate().getSchemaManager();
    }
    
    @Override
    public RuntimeMetamodelsImplementor getRuntimeMetamodels() {
        return this.delegate.getRuntimeMetamodels();
    }
    
    @Override
    public EventEngine getEventEngine() {
        return this.delegate.getEventEngine();
    }
    
    @Override
    public void close() throws HibernateException {
        this.delegate.close();
    }
    
    @Override
    public boolean isClosed() {
        return this.delegate.isClosed();
    }
    
    @Override
    public CacheImplementor getCache() {
        return this.delegate.getCache();
    }
    
    @Override
    public PersistenceUnitUtil getPersistenceUnitUtil() {
        return this.delegate.getPersistenceUnitUtil();
    }
    
    @Override
    public void addNamedQuery(final String name, final Query query) {
        this.delegate.addNamedQuery(name, query);
    }
    
    @Override
    public <T> T unwrap(final Class<T> cls) {
        return this.delegate.unwrap(cls);
    }
    
    @Override
    public <T> void addNamedEntityGraph(final String graphName, final EntityGraph<T> entityGraph) {
        this.delegate.addNamedEntityGraph(graphName, entityGraph);
    }
    
    @Override
    public Set<String> getDefinedFilterNames() {
        return this.delegate.getDefinedFilterNames();
    }
    
    @Deprecated
    @Override
    public FilterDefinition getFilterDefinition(final String filterName) throws HibernateException {
        return this.delegate.getFilterDefinition(filterName);
    }
    
    @Override
    public Collection<FilterDefinition> getAutoEnabledFilters() {
        return this.delegate.getAutoEnabledFilters();
    }
    
    @Override
    public boolean containsFetchProfileDefinition(final String name) {
        return this.delegate.containsFetchProfileDefinition(name);
    }
    
    @Override
    public Set<String> getDefinedFetchProfileNames() {
        return this.delegate.getDefinedFetchProfileNames();
    }
    
    @Override
    public IdentifierGenerator getIdentifierGenerator(final String rootEntityName) {
        return this.delegate.getIdentifierGenerator(rootEntityName);
    }
    
    @Override
    public Generator getGenerator(final String rootEntityName) {
        return this.delegate.getGenerator(rootEntityName);
    }
    
    @Override
    public Map<String, Object> getProperties() {
        return this.delegate.getProperties();
    }
    
    @Override
    public JdbcServices getJdbcServices() {
        return this.delegate.getJdbcServices();
    }
    
    @Override
    public SqlStringGenerationContext getSqlStringGenerationContext() {
        return this.delegate.getSqlStringGenerationContext();
    }
    
    @Override
    public RootGraphImplementor<?> findEntityGraphByName(final String name) {
        return this.delegate.findEntityGraphByName(name);
    }
    
    @Override
    public String bestGuessEntityName(final Object object) {
        return this.delegate.bestGuessEntityName(object);
    }
    
    @Override
    public SessionImplementor openTemporarySession() throws HibernateException {
        return this.delegate.openTemporarySession();
    }
    
    @Deprecated
    public Set<String> getCollectionRolesByEntityParticipant(final String entityName) {
        return this.delegate.getRuntimeMetamodels().getMappingMetamodel().getCollectionRolesByEntityParticipant(entityName);
    }
    
    @Override
    public EntityNotFoundDelegate getEntityNotFoundDelegate() {
        return this.delegate.getEntityNotFoundDelegate();
    }
    
    @Override
    public FetchProfile getFetchProfile(final String name) {
        return this.delegate.getFetchProfile(name);
    }
    
    @Override
    public JpaMetamodelImplementor getJpaMetamodel() {
        return this.delegate.getJpaMetamodel();
    }
    
    @Override
    public ServiceRegistryImplementor getServiceRegistry() {
        return this.delegate.getServiceRegistry();
    }
    
    @Override
    public Integer getMaximumFetchDepth() {
        return this.delegate.getMaximumFetchDepth();
    }
    
    @Override
    public void addObserver(final SessionFactoryObserver observer) {
        this.delegate.addObserver(observer);
    }
    
    @Override
    public CustomEntityDirtinessStrategy getCustomEntityDirtinessStrategy() {
        return this.delegate.getCustomEntityDirtinessStrategy();
    }
    
    @Override
    public CurrentTenantIdentifierResolver<Object> getCurrentTenantIdentifierResolver() {
        return this.delegate.getCurrentTenantIdentifierResolver();
    }
    
    @Override
    public JavaType<Object> getTenantIdentifierJavaType() {
        return this.delegate.getTenantIdentifierJavaType();
    }
    
    @Override
    public FastSessionServices getFastSessionServices() {
        return this.delegate.getFastSessionServices();
    }
    
    @Deprecated
    @Override
    public DeserializationResolver<?> getDeserializationResolver() {
        return this.delegate.getDeserializationResolver();
    }
    
    @Override
    public Type getIdentifierType(final String className) throws MappingException {
        return this.delegate.getIdentifierType(className);
    }
    
    @Override
    public String getIdentifierPropertyName(final String className) throws MappingException {
        return this.delegate.getIdentifierPropertyName(className);
    }
    
    @Override
    public Type getReferencedPropertyType(final String className, final String propertyName) throws MappingException {
        return this.delegate.getReferencedPropertyType(className, propertyName);
    }
    
    @Override
    public String getUuid() {
        return this.delegate.getUuid();
    }
    
    @Override
    public String getName() {
        return this.delegate.getName();
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.delegate.getTypeConfiguration();
    }
    
    @Override
    public QueryEngine getQueryEngine() {
        return this.delegate.getQueryEngine();
    }
    
    @Override
    public Reference getReference() throws NamingException {
        return this.delegate.getReference();
    }
    
    @Override
    public EntityManager createEntityManager() {
        return this.delegate.createEntityManager();
    }
    
    @Override
    public EntityManager createEntityManager(final Map map) {
        return this.delegate.createEntityManager(map);
    }
    
    @Override
    public EntityManager createEntityManager(final SynchronizationType synchronizationType) {
        return this.delegate.createEntityManager(synchronizationType);
    }
    
    @Override
    public EntityManager createEntityManager(final SynchronizationType synchronizationType, final Map map) {
        return this.delegate.createEntityManager(synchronizationType, map);
    }
    
    @Override
    public HibernateCriteriaBuilder getCriteriaBuilder() {
        return this.delegate.getCriteriaBuilder();
    }
    
    @Deprecated
    @Override
    public MetamodelImplementor getMetamodel() {
        return this.delegate.getMetamodel();
    }
    
    @Override
    public boolean isOpen() {
        return this.delegate.isOpen();
    }
    
    @Deprecated
    @Override
    public <T> BindableType<? super T> resolveParameterBindType(final T bindValue) {
        return this.delegate.resolveParameterBindType(bindValue);
    }
    
    @Deprecated
    @Override
    public <T> BindableType<T> resolveParameterBindType(final Class<T> clazz) {
        return this.delegate.resolveParameterBindType(clazz);
    }
    
    @Override
    public WrapperOptions getWrapperOptions() {
        return this.delegate.getWrapperOptions();
    }
    
    @Override
    public <T> List<EntityGraph<? super T>> findEntityGraphsByType(final Class<T> entityClass) {
        return this.delegate.findEntityGraphsByType(entityClass);
    }
}
