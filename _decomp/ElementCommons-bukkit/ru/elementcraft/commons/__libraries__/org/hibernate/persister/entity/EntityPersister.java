// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.TableGroupFilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterAliasGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeEnhancementMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metadata.ClassMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntryStructure;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.DeleteCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.UpdateCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.InsertCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.VersionGeneration;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.VersionJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.function.Consumer;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasStemHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.walking.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.RootTableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public interface EntityPersister extends EntityMappingType, EntityMutationTarget, RootTableGroupProducer, AttributeSource
{
    @Deprecated(since = "6.2")
    public static final String ENTITY_ID = "id";
    
    void postInstantiate() throws MappingException;
    
    default void prepareLoaders() {
    }
    
    SessionFactoryImplementor getFactory();
    
    default String getSqlAliasStem() {
        return SqlAliasStemHelper.INSTANCE.generateStemFromEntityName(this.getEntityName());
    }
    
    EntityEntryFactory getEntityEntryFactory();
    
    String getRootEntityName();
    
    String getEntityName();
    
    SqmMultiTableMutationStrategy getSqmMultiTableMutationStrategy();
    
    SqmMultiTableInsertStrategy getSqmMultiTableInsertStrategy();
    
    EntityMetamodel getEntityMetamodel();
    
    default Object initializeEnhancedEntityUsedAsProxy(final Object entity, final String nameOfAttributeBeingAccessed, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException("Initialization of entity enhancement used to act like a proxy is not supported by this EntityPersister : " + this.getClass().getName());
    }
    
    boolean isSubclassEntityName(final String p0);
    
    String[] getPropertySpaces();
    
    Serializable[] getQuerySpaces();
    
    default String[] getSynchronizationSpaces() {
        return (String[])this.getQuerySpaces();
    }
    
    default String[] getSynchronizedQuerySpaces() {
        return (String[])this.getQuerySpaces();
    }
    
    default void visitQuerySpaces(final Consumer<String> querySpaceConsumer) {
        final String[] synchronizedQuerySpaces;
        final String[] spaces = synchronizedQuerySpaces = this.getSynchronizedQuerySpaces();
        for (final String space : synchronizedQuerySpaces) {
            querySpaceConsumer.accept(space);
        }
    }
    
    boolean hasProxy();
    
    boolean hasCollections();
    
    boolean hasMutableProperties();
    
    boolean hasSubselectLoadableCollections();
    
    boolean hasCollectionNotReferencingPK();
    
    boolean hasCascades();
    
    default boolean hasCascadeDelete() {
        return this.hasCascades();
    }
    
    default boolean hasOwnedCollections() {
        return this.hasCollections();
    }
    
    boolean isMutable();
    
    boolean isInherited();
    
    boolean isIdentifierAssignedByInsert();
    
    @Deprecated(since = "6", forRemoval = true)
    Type getPropertyType(final String p0) throws MappingException;
    
    int[] findDirty(final Object[] p0, final Object[] p1, final Object p2, final SharedSessionContractImplementor p3);
    
    int[] findModified(final Object[] p0, final Object[] p1, final Object p2, final SharedSessionContractImplementor p3);
    
    boolean hasIdentifierProperty();
    
    @Deprecated(since = "6")
    default boolean canExtractIdOutOfEntity() {
        return true;
    }
    
    boolean isVersioned();
    
    BasicType<?> getVersionType();
    
    default VersionJavaType<Object> getVersionJavaType() {
        return (VersionJavaType)this.getVersionType().getJavaTypeDescriptor();
    }
    
    int getVersionProperty();
    
    boolean hasNaturalIdentifier();
    
    int[] getNaturalIdentifierProperties();
    
    Object getNaturalIdentifierSnapshot(final Object p0, final SharedSessionContractImplementor p1);
    
    @Deprecated
    IdentifierGenerator getIdentifierGenerator();
    
    default Generator getGenerator() {
        return this.getIdentifierGenerator();
    }
    
    default BeforeExecutionGenerator getVersionGenerator() {
        return new VersionGeneration(this.getVersionMapping());
    }
    
    default AttributeMapping getAttributeMapping(final int position) {
        return this.getAttributeMappings().get(position);
    }
    
    default <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (domainValue instanceof Object[]) {
            final Object[] values = (Object[])domainValue;
            for (int i = 0; i < this.getNumberOfAttributeMappings(); ++i) {
                final AttributeMapping attributeMapping = this.getAttributeMapping(i);
                span += attributeMapping.breakDownJdbcValues(values[i], offset + span, x, y, valueConsumer, session);
            }
        }
        else {
            for (int j = 0; j < this.getNumberOfAttributeMappings(); ++j) {
                final AttributeMapping attributeMapping2 = this.getAttributeMapping(j);
                final Object attributeValue = attributeMapping2.getValue(domainValue);
                span += attributeMapping2.breakDownJdbcValues(attributeValue, offset + span, x, y, valueConsumer, session);
            }
        }
        return span;
    }
    
    boolean hasLazyProperties();
    
    default NaturalIdLoader<?> getNaturalIdLoader() {
        throw new UnsupportedOperationException("EntityPersister implementation '" + this.getClass().getName() + "' does not support 'NaturalIdLoader'");
    }
    
    default MultiNaturalIdLoader<?> getMultiNaturalIdLoader() {
        throw new UnsupportedOperationException("EntityPersister implementation '" + this.getClass().getName() + "' does not support 'MultiNaturalIdLoader'");
    }
    
    Object loadEntityIdByNaturalId(final Object[] p0, final LockOptions p1, final SharedSessionContractImplementor p2);
    
    Object load(final Object p0, final Object p1, final LockMode p2, final SharedSessionContractImplementor p3);
    
    @Deprecated(since = "6.0")
    default Object load(final Object id, final Object optionalObject, final LockMode lockMode, final SharedSessionContractImplementor session, final Boolean readOnly) throws HibernateException {
        return this.load(id, optionalObject, lockMode, session);
    }
    
    Object load(final Object p0, final Object p1, final LockOptions p2, final SharedSessionContractImplementor p3);
    
    default Object load(final Object id, final Object optionalObject, final LockOptions lockOptions, final SharedSessionContractImplementor session, final Boolean readOnly) throws HibernateException {
        return this.load(id, optionalObject, lockOptions, session);
    }
    
    List<?> multiLoad(final Object[] p0, final EventSource p1, final MultiIdLoadOptions p2);
    
    default Object loadByUniqueKey(final String propertyName, final Object uniqueKey, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException("EntityPersister implementation '" + this.getClass().getName() + "' does not support 'UniqueKeyLoadable'");
    }
    
    void lock(final Object p0, final Object p1, final Object p2, final LockMode p3, final EventSource p4);
    
    void lock(final Object p0, final Object p1, final Object p2, final LockOptions p3, final EventSource p4);
    
    @Deprecated(forRemoval = true, since = "6.5")
    default void insert(final Object id, final Object[] fields, final Object object, final SharedSessionContractImplementor session) {
        this.getInsertCoordinator().insert(object, id, fields, session);
    }
    
    @Deprecated(forRemoval = true, since = "6.5")
    default Object insert(final Object[] fields, final Object object, final SharedSessionContractImplementor session) {
        final GeneratedValues generatedValues = this.getInsertCoordinator().insert(object, fields, session);
        return (generatedValues == null) ? null : generatedValues.getGeneratedValue(this.getIdentifierMapping());
    }
    
    @Deprecated(forRemoval = true, since = "6.5")
    default void delete(final Object id, final Object version, final Object object, final SharedSessionContractImplementor session) {
        this.getDeleteCoordinator().delete(object, id, version, session);
    }
    
    @Deprecated(forRemoval = true, since = "6.5")
    default void update(final Object id, final Object[] fields, final int[] dirtyFields, final boolean hasDirtyCollection, final Object[] oldFields, final Object oldVersion, final Object object, final Object rowId, final SharedSessionContractImplementor session) {
        this.getUpdateCoordinator().update(object, id, rowId, fields, oldVersion, oldFields, dirtyFields, hasDirtyCollection, session);
    }
    
    @Deprecated(forRemoval = true, since = "6.5")
    default void merge(final Object id, final Object[] fields, final int[] dirtyFields, final boolean hasDirtyCollection, final Object[] oldFields, final Object oldVersion, final Object object, final Object rowId, final SharedSessionContractImplementor session) {
        this.getMergeCoordinator().update(object, id, rowId, fields, oldVersion, oldFields, dirtyFields, hasDirtyCollection, session);
    }
    
    InsertCoordinator getInsertCoordinator();
    
    UpdateCoordinator getUpdateCoordinator();
    
    DeleteCoordinator getDeleteCoordinator();
    
    default UpdateCoordinator getMergeCoordinator() {
        throw new UnsupportedOperationException();
    }
    
    Type[] getPropertyTypes();
    
    String[] getPropertyNames();
    
    boolean[] getPropertyInsertability();
    
    boolean[] getPropertyUpdateability();
    
    boolean[] getPropertyCheckability();
    
    boolean[] getPropertyNullability();
    
    boolean[] getPropertyVersionability();
    
    boolean[] getPropertyLaziness();
    
    CascadeStyle[] getPropertyCascadeStyles();
    
    default boolean isPropertySelectable(final int propertyNumber) {
        return true;
    }
    
    Type getIdentifierType();
    
    String getIdentifierPropertyName();
    
    boolean isCacheInvalidationRequired();
    
    boolean isLazyPropertiesCacheable();
    
    boolean canReadFromCache();
    
    boolean canWriteToCache();
    
    @Deprecated
    boolean hasCache();
    
    EntityDataAccess getCacheAccessStrategy();
    
    CacheEntryStructure getCacheEntryStructure();
    
    CacheEntry buildCacheEntry(final Object p0, final Object[] p1, final Object p2, final SharedSessionContractImplementor p3);
    
    boolean hasNaturalIdCache();
    
    NaturalIdDataAccess getNaturalIdCacheAccessStrategy();
    
    @Deprecated(since = "6.0")
    ClassMetadata getClassMetadata();
    
    default int getBatchSize() {
        return -1;
    }
    
    default boolean isBatchLoadable() {
        return this.getBatchSize() > 1;
    }
    
    boolean isSelectBeforeUpdateRequired();
    
    Object[] getDatabaseSnapshot(final Object p0, final SharedSessionContractImplementor p1) throws HibernateException;
    
    Object getIdByUniqueKey(final Object p0, final String p1, final SharedSessionContractImplementor p2);
    
    Object getCurrentVersion(final Object p0, final SharedSessionContractImplementor p1) throws HibernateException;
    
    Object forceVersionIncrement(final Object p0, final Object p1, final SharedSessionContractImplementor p2) throws HibernateException;
    
    default Object forceVersionIncrement(final Object id, final Object currentVersion, final boolean batching, final SharedSessionContractImplementor session) throws HibernateException {
        return this.forceVersionIncrement(id, currentVersion, session);
    }
    
    boolean isInstrumented();
    
    boolean hasInsertGeneratedProperties();
    
    boolean hasUpdateGeneratedProperties();
    
    boolean isVersionPropertyGenerated();
    
    void afterInitialize(final Object p0, final SharedSessionContractImplementor p1);
    
    void afterReassociate(final Object p0, final SharedSessionContractImplementor p1);
    
    Object createProxy(final Object p0, final SharedSessionContractImplementor p1);
    
    Boolean isTransient(final Object p0, final SharedSessionContractImplementor p1);
    
    Object[] getPropertyValuesToInsert(final Object p0, final Map<Object, Object> p1, final SharedSessionContractImplementor p2);
    
    @Deprecated(forRemoval = true, since = "6.5")
    default void processInsertGeneratedProperties(final Object id, final Object entity, final Object[] state, final SharedSessionContractImplementor session) {
        this.processInsertGeneratedProperties(id, entity, state, null, session);
    }
    
    default void processInsertGeneratedProperties(final Object id, final Object entity, final Object[] state, final GeneratedValues generatedValues, final SharedSessionContractImplementor session) {
    }
    
    default List<? extends ModelPart> getGeneratedProperties(final EventType timing) {
        return (timing == EventType.INSERT) ? this.getInsertGeneratedProperties() : this.getUpdateGeneratedProperties();
    }
    
    default List<? extends ModelPart> getInsertGeneratedProperties() {
        return Collections.emptyList();
    }
    
    @Deprecated(forRemoval = true, since = "6.5")
    default void processUpdateGeneratedProperties(final Object id, final Object entity, final Object[] state, final SharedSessionContractImplementor session) {
        this.processUpdateGeneratedProperties(id, entity, state, null, session);
    }
    
    void processUpdateGeneratedProperties(final Object p0, final Object p1, final Object[] p2, final GeneratedValues p3, final SharedSessionContractImplementor p4);
    
    default List<? extends ModelPart> getUpdateGeneratedProperties() {
        return Collections.emptyList();
    }
    
    Class<?> getMappedClass();
    
    boolean implementsLifecycle();
    
    Class<?> getConcreteProxyClass();
    
    default void setValues(final Object object, final Object[] values) {
        this.setPropertyValues(object, values);
    }
    
    @Deprecated(since = "6.0")
    void setPropertyValues(final Object p0, final Object[] p1);
    
    default void setValue(final Object object, final int i, final Object value) {
        this.setPropertyValue(object, i, value);
    }
    
    @Deprecated(since = "6.0")
    void setPropertyValue(final Object p0, final int p1, final Object p2);
    
    default Object[] getValues(final Object object) {
        return this.getPropertyValues(object);
    }
    
    @Deprecated(since = "6.0")
    Object[] getPropertyValues(final Object p0);
    
    default Object getValue(final Object object, final int i) {
        return this.getPropertyValue(object, i);
    }
    
    @Deprecated(since = "6.0")
    Object getPropertyValue(final Object p0, final int p1) throws HibernateException;
    
    Object getPropertyValue(final Object p0, final String p1);
    
    Object getIdentifier(final Object p0, final SharedSessionContractImplementor p1);
    
    default Object getIdentifier(final Object entity, final MergeContext mergeContext) {
        return this.getIdentifier(entity, mergeContext.getEventSource());
    }
    
    void setIdentifier(final Object p0, final Object p1, final SharedSessionContractImplementor p2);
    
    Object getVersion(final Object p0) throws HibernateException;
    
    Object instantiate(final Object p0, final SharedSessionContractImplementor p1);
    
    boolean isInstance(final Object p0);
    
    boolean hasUninitializedLazyProperties(final Object p0);
    
    void resetIdentifier(final Object p0, final Object p1, final Object p2, final SharedSessionContractImplementor p3);
    
    EntityPersister getSubclassEntityPersister(final Object p0, final SessionFactoryImplementor p1);
    
    EntityRepresentationStrategy getRepresentationStrategy();
    
    default EntityMappingType getEntityMappingType() {
        return this;
    }
    
    default void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.getIdentifierMapping().addToCacheKey(cacheKey, this.getIdentifier(value, session), session);
    }
    
    BytecodeEnhancementMetadata getInstrumentationMetadata();
    
    default BytecodeEnhancementMetadata getBytecodeEnhancementMetadata() {
        return this.getInstrumentationMetadata();
    }
    
    FilterAliasGenerator getFilterAliasGenerator(final String p0);
    
    default FilterAliasGenerator getFilterAliasGenerator(final TableGroup rootTableGroup) {
        assert this instanceof Joinable;
        return new TableGroupFilterAliasGenerator(((Joinable)this).getTableName(), rootTableGroup);
    }
    
    int[] resolveAttributeIndexes(final String[] p0);
    
    default int[] resolveDirtyAttributeIndexes(final Object[] values, final Object[] loadedState, final String[] attributeNames, final SessionImplementor session) {
        return this.resolveAttributeIndexes(attributeNames);
    }
    
    boolean canUseReferenceCacheEntries();
    
    @Incubating
    boolean useShallowQueryCacheLayout();
    
    @Incubating
    boolean storeDiscriminatorInShallowQueryCacheLayout();
    
    boolean hasFilterForLoadByKey();
    
    @Incubating
    Iterable<UniqueKeyEntry> uniqueKeyEntries();
    
    String getSelectByUniqueKeyString(final String p0);
    
    default String getSelectByUniqueKeyString(final String[] propertyNames) {
        if (propertyNames.length > 1) {
            throw new IllegalArgumentException("support for multiple properties not implemented");
        }
        return this.getSelectByUniqueKeyString(propertyNames[0]);
    }
    
    String getSelectByUniqueKeyString(final String[] p0, final String[] p1);
    
    String[] getRootTableKeyColumnNames();
    
    String getIdentitySelectString();
    
    String[] getIdentifierColumnNames();
    
    default static {
        if (EntityPersister$1.$assertionsDisabled) {}
    }
}
