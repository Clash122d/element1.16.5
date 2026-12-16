// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedObjectRepository;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.NamedEntityGraphDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinition;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

public abstract class AbstractDelegatingMetadata implements MetadataImplementor
{
    private final MetadataImplementor delegate;
    
    public AbstractDelegatingMetadata(final MetadataImplementor delegate) {
        this.delegate = delegate;
    }
    
    protected MetadataImplementor delegate() {
        return this.delegate;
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
    public SessionFactoryBuilder getSessionFactoryBuilder() {
        return this.delegate.getSessionFactoryBuilder();
    }
    
    @Override
    public SessionFactory buildSessionFactory() {
        return this.delegate.buildSessionFactory();
    }
    
    @Override
    public UUID getUUID() {
        return this.delegate.getUUID();
    }
    
    @Override
    public Database getDatabase() {
        return this.delegate.getDatabase();
    }
    
    @Override
    public Collection<PersistentClass> getEntityBindings() {
        return this.delegate.getEntityBindings();
    }
    
    @Override
    public PersistentClass getEntityBinding(final String entityName) {
        return this.delegate.getEntityBinding(entityName);
    }
    
    @Override
    public Collection<ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection> getCollectionBindings() {
        return this.delegate.getCollectionBindings();
    }
    
    @Override
    public ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection getCollectionBinding(final String role) {
        return this.delegate.getCollectionBinding(role);
    }
    
    @Override
    public Map<String, String> getImports() {
        return this.delegate.getImports();
    }
    
    @Override
    public NamedHqlQueryDefinition getNamedHqlQueryMapping(final String name) {
        return this.delegate.getNamedHqlQueryMapping(name);
    }
    
    @Override
    public void visitNamedHqlQueryDefinitions(final Consumer<NamedHqlQueryDefinition> definitionConsumer) {
        this.delegate.visitNamedHqlQueryDefinitions(definitionConsumer);
    }
    
    @Override
    public NamedNativeQueryDefinition getNamedNativeQueryMapping(final String name) {
        return this.delegate.getNamedNativeQueryMapping(name);
    }
    
    @Override
    public void visitNamedNativeQueryDefinitions(final Consumer<NamedNativeQueryDefinition> definitionConsumer) {
        this.delegate.visitNamedNativeQueryDefinitions(definitionConsumer);
    }
    
    @Override
    public NamedProcedureCallDefinition getNamedProcedureCallMapping(final String name) {
        return this.delegate.getNamedProcedureCallMapping(name);
    }
    
    @Override
    public void visitNamedProcedureCallDefinition(final Consumer<NamedProcedureCallDefinition> definitionConsumer) {
        this.delegate.visitNamedProcedureCallDefinition(definitionConsumer);
    }
    
    @Override
    public NamedResultSetMappingDescriptor getResultSetMapping(final String name) {
        return this.delegate.getResultSetMapping(name);
    }
    
    @Override
    public void visitNamedResultSetMappingDefinition(final Consumer<NamedResultSetMappingDescriptor> definitionConsumer) {
        this.delegate.visitNamedResultSetMappingDefinition(definitionConsumer);
    }
    
    @Override
    public TypeDefinition getTypeDefinition(final String typeName) {
        return this.delegate.getTypeDefinition(typeName);
    }
    
    @Override
    public Map<String, FilterDefinition> getFilterDefinitions() {
        return this.delegate.getFilterDefinitions();
    }
    
    @Override
    public FilterDefinition getFilterDefinition(final String name) {
        return this.delegate.getFilterDefinition(name);
    }
    
    @Override
    public FetchProfile getFetchProfile(final String name) {
        return this.delegate.getFetchProfile(name);
    }
    
    @Override
    public Collection<FetchProfile> getFetchProfiles() {
        return this.delegate.getFetchProfiles();
    }
    
    @Override
    public NamedEntityGraphDefinition getNamedEntityGraph(final String name) {
        return this.delegate.getNamedEntityGraph(name);
    }
    
    @Override
    public Map<String, NamedEntityGraphDefinition> getNamedEntityGraphs() {
        return this.delegate.getNamedEntityGraphs();
    }
    
    @Override
    public IdentifierGeneratorDefinition getIdentifierGenerator(final String name) {
        return this.delegate.getIdentifierGenerator(name);
    }
    
    @Override
    public Collection<Table> collectTableMappings() {
        return this.delegate.collectTableMappings();
    }
    
    @Override
    public Map<String, SqmFunctionDescriptor> getSqlFunctionMap() {
        return this.delegate.getSqlFunctionMap();
    }
    
    @Override
    public MetadataBuildingOptions getMetadataBuildingOptions() {
        return this.delegate.getMetadataBuildingOptions();
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.delegate.getTypeConfiguration();
    }
    
    @Override
    public SqmFunctionRegistry getFunctionRegistry() {
        return this.delegate.getFunctionRegistry();
    }
    
    @Override
    public void orderColumns(final boolean forceOrdering) {
        this.delegate.orderColumns(false);
    }
    
    @Override
    public void validate() throws MappingException {
        this.delegate.validate();
    }
    
    @Override
    public Set<MappedSuperclass> getMappedSuperclassMappingsCopy() {
        return this.delegate.getMappedSuperclassMappingsCopy();
    }
    
    @Override
    public void initSessionFactory(final SessionFactoryImplementor sessionFactory) {
        this.delegate.initSessionFactory(sessionFactory);
    }
    
    @Override
    public void visitRegisteredComponents(final Consumer<Component> consumer) {
        this.delegate().visitRegisteredComponents(consumer);
    }
    
    @Override
    public Component getGenericComponent(final Class<?> componentClass) {
        return this.delegate().getGenericComponent(componentClass);
    }
    
    @Override
    public DiscriminatorType<?> resolveEmbeddableDiscriminatorType(final Class<?> embeddableClass, final Supplier<DiscriminatorType<?>> supplier) {
        return this.delegate().resolveEmbeddableDiscriminatorType(embeddableClass, supplier);
    }
    
    @Override
    public NamedObjectRepository buildNamedQueryRepository(final SessionFactoryImplementor sessionFactory) {
        return this.delegate().buildNamedQueryRepository(sessionFactory);
    }
    
    @Override
    public Set<String> getContributors() {
        return this.delegate.getContributors();
    }
}
