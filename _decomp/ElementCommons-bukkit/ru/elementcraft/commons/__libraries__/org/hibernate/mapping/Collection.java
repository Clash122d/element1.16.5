// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.CustomCollectionTypeSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import java.util.HashSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterConfiguration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public abstract class Collection implements Fetchable, Value, Filterable, SoftDeletable
{
    public static final String DEFAULT_ELEMENT_COLUMN_NAME = "elt";
    public static final String DEFAULT_KEY_COLUMN_NAME = "id";
    private final MetadataBuildingContext buildingContext;
    private final PersistentClass owner;
    private KeyValue key;
    private Value element;
    private Table collectionTable;
    private String role;
    private boolean lazy;
    private boolean extraLazy;
    private boolean inverse;
    private boolean mutable;
    private boolean subselectLoadable;
    private String cacheConcurrencyStrategy;
    private String cacheRegionName;
    private CacheLayout queryCacheLayout;
    private String orderBy;
    private String where;
    private String manyToManyWhere;
    private String manyToManyOrderBy;
    private String referencedPropertyName;
    private String mappedByProperty;
    private boolean sorted;
    private Comparator<?> comparator;
    private String comparatorClassName;
    private boolean orphanDelete;
    private int batchSize;
    private FetchMode fetchMode;
    private boolean optimisticLocked;
    private String typeName;
    private Properties typeParameters;
    private Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver;
    private CollectionType cachedCollectionType;
    private CollectionSemantics<?, ?> cachedCollectionSemantics;
    private Class<? extends CollectionPersister> collectionPersisterClass;
    private final List<FilterConfiguration> filters;
    private final List<FilterConfiguration> manyToManyFilters;
    private final Set<String> synchronizedTables;
    private String customSQLInsert;
    private boolean customInsertCallable;
    private ExecuteUpdateResultCheckStyle insertCheckStyle;
    private String customSQLUpdate;
    private boolean customUpdateCallable;
    private ExecuteUpdateResultCheckStyle updateCheckStyle;
    private String customSQLDelete;
    private boolean customDeleteCallable;
    private ExecuteUpdateResultCheckStyle deleteCheckStyle;
    private String customSQLDeleteAll;
    private boolean customDeleteAllCallable;
    private ExecuteUpdateResultCheckStyle deleteAllCheckStyle;
    private Column softDeleteColumn;
    private String loaderName;
    private Supplier<? extends Expectation> insertExpectation;
    private Supplier<? extends Expectation> updateExpectation;
    private Supplier<? extends Expectation> deleteExpectation;
    private Supplier<? extends Expectation> deleteAllExpectation;
    
    protected Collection(final MetadataBuildingContext buildingContext, final PersistentClass owner) {
        this.mutable = true;
        this.batchSize = -1;
        this.optimisticLocked = true;
        this.filters = new ArrayList<FilterConfiguration>();
        this.manyToManyFilters = new ArrayList<FilterConfiguration>();
        this.synchronizedTables = new HashSet<String>();
        this.buildingContext = buildingContext;
        this.owner = owner;
    }
    
    protected Collection(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final PersistentClass owner, final MetadataBuildingContext buildingContext) {
        this.mutable = true;
        this.batchSize = -1;
        this.optimisticLocked = true;
        this.filters = new ArrayList<FilterConfiguration>();
        this.manyToManyFilters = new ArrayList<FilterConfiguration>();
        this.synchronizedTables = new HashSet<String>();
        this.customTypeBeanResolver = customTypeBeanResolver;
        this.owner = owner;
        this.buildingContext = buildingContext;
    }
    
    protected Collection(final Collection original) {
        this.mutable = true;
        this.batchSize = -1;
        this.optimisticLocked = true;
        this.filters = new ArrayList<FilterConfiguration>();
        this.manyToManyFilters = new ArrayList<FilterConfiguration>();
        this.synchronizedTables = new HashSet<String>();
        this.buildingContext = original.buildingContext;
        this.owner = original.owner;
        this.key = ((original.key == null) ? null : ((KeyValue)original.key.copy()));
        this.element = ((original.element == null) ? null : original.element.copy());
        this.collectionTable = original.collectionTable;
        this.role = original.role;
        this.lazy = original.lazy;
        this.extraLazy = original.extraLazy;
        this.inverse = original.inverse;
        this.mutable = original.mutable;
        this.subselectLoadable = original.subselectLoadable;
        this.cacheConcurrencyStrategy = original.cacheConcurrencyStrategy;
        this.cacheRegionName = original.cacheRegionName;
        this.orderBy = original.orderBy;
        this.where = original.where;
        this.manyToManyWhere = original.manyToManyWhere;
        this.manyToManyOrderBy = original.manyToManyOrderBy;
        this.referencedPropertyName = original.referencedPropertyName;
        this.mappedByProperty = original.mappedByProperty;
        this.sorted = original.sorted;
        this.comparator = original.comparator;
        this.comparatorClassName = original.comparatorClassName;
        this.orphanDelete = original.orphanDelete;
        this.batchSize = original.batchSize;
        this.fetchMode = original.fetchMode;
        this.optimisticLocked = original.optimisticLocked;
        this.typeName = original.typeName;
        this.typeParameters = ((original.typeParameters == null) ? null : new Properties(original.typeParameters));
        this.customTypeBeanResolver = original.customTypeBeanResolver;
        this.collectionPersisterClass = original.collectionPersisterClass;
        this.filters.addAll(original.filters);
        this.manyToManyFilters.addAll(original.manyToManyFilters);
        this.synchronizedTables.addAll(original.synchronizedTables);
        this.customSQLInsert = original.customSQLInsert;
        this.customInsertCallable = original.customInsertCallable;
        this.insertCheckStyle = original.insertCheckStyle;
        this.customSQLUpdate = original.customSQLUpdate;
        this.customUpdateCallable = original.customUpdateCallable;
        this.updateCheckStyle = original.updateCheckStyle;
        this.customSQLDelete = original.customSQLDelete;
        this.customDeleteCallable = original.customDeleteCallable;
        this.deleteCheckStyle = original.deleteCheckStyle;
        this.customSQLDeleteAll = original.customSQLDeleteAll;
        this.customDeleteAllCallable = original.customDeleteAllCallable;
        this.deleteAllCheckStyle = original.deleteAllCheckStyle;
        this.insertExpectation = original.insertExpectation;
        this.updateExpectation = original.updateExpectation;
        this.deleteExpectation = original.deleteExpectation;
        this.deleteAllExpectation = original.deleteAllExpectation;
        this.loaderName = original.loaderName;
    }
    
    @Override
    public MetadataBuildingContext getBuildingContext() {
        return this.buildingContext;
    }
    
    public MetadataImplementor getMetadata() {
        return this.getBuildingContext().getMetadataCollector();
    }
    
    @Override
    public ServiceRegistry getServiceRegistry() {
        return this.getMetadata().getMetadataBuildingOptions().getServiceRegistry();
    }
    
    public boolean isSet() {
        return false;
    }
    
    public KeyValue getKey() {
        return this.key;
    }
    
    public Value getElement() {
        return this.element;
    }
    
    public boolean isIndexed() {
        return false;
    }
    
    public Table getCollectionTable() {
        return this.collectionTable;
    }
    
    public void setCollectionTable(final Table table) {
        this.collectionTable = table;
    }
    
    public boolean isSorted() {
        return this.sorted;
    }
    
    public Comparator<?> getComparator() {
        if (this.comparator == null && this.comparatorClassName != null) {
            try {
                final ClassLoaderService classLoaderService = this.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class);
                this.setComparator(classLoaderService.classForName(this.comparatorClassName).getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
            }
            catch (final Exception e) {
                throw new MappingException("Could not instantiate comparator class [" + this.comparatorClassName + "] for collection " + this.getRole());
            }
        }
        return this.comparator;
    }
    
    @Override
    public boolean isLazy() {
        return this.lazy;
    }
    
    @Override
    public void setLazy(final boolean lazy) {
        this.lazy = lazy;
    }
    
    public String getRole() {
        return this.role;
    }
    
    public abstract CollectionType getDefaultCollectionType() throws MappingException;
    
    public boolean isPrimitiveArray() {
        return false;
    }
    
    public boolean isArray() {
        return false;
    }
    
    @Override
    public boolean hasFormula() {
        return false;
    }
    
    public boolean isOneToMany() {
        return this.element instanceof OneToMany;
    }
    
    public boolean isInverse() {
        return this.inverse;
    }
    
    public String getOwnerEntityName() {
        return this.owner.getEntityName();
    }
    
    public String getOrderBy() {
        return this.orderBy;
    }
    
    public void setComparator(final Comparator comparator) {
        this.comparator = comparator;
    }
    
    public void setElement(final Value element) {
        this.element = element;
    }
    
    public void setKey(final KeyValue key) {
        this.key = key;
    }
    
    public void setOrderBy(final String orderBy) {
        this.orderBy = orderBy;
    }
    
    public void setRole(final String role) {
        this.role = role;
    }
    
    public void setSorted(final boolean sorted) {
        this.sorted = sorted;
    }
    
    public void setInverse(final boolean inverse) {
        this.inverse = inverse;
    }
    
    public PersistentClass getOwner() {
        return this.owner;
    }
    
    public String getWhere() {
        return this.where;
    }
    
    public void setWhere(final String where) {
        this.where = where;
    }
    
    public String getManyToManyWhere() {
        return this.manyToManyWhere;
    }
    
    public void setManyToManyWhere(final String manyToManyWhere) {
        this.manyToManyWhere = manyToManyWhere;
    }
    
    public String getManyToManyOrdering() {
        return this.manyToManyOrderBy;
    }
    
    public void setManyToManyOrdering(final String orderFragment) {
        this.manyToManyOrderBy = orderFragment;
    }
    
    public boolean isIdentified() {
        return false;
    }
    
    public boolean hasOrphanDelete() {
        return this.orphanDelete;
    }
    
    public void setOrphanDelete(final boolean orphanDelete) {
        this.orphanDelete = orphanDelete;
    }
    
    public int getBatchSize() {
        return this.batchSize;
    }
    
    public void setBatchSize(final int batchSize) {
        this.batchSize = batchSize;
    }
    
    @Override
    public FetchMode getFetchMode() {
        return this.fetchMode;
    }
    
    @Override
    public void setFetchMode(final FetchMode fetchMode) {
        this.fetchMode = fetchMode;
    }
    
    public void setCollectionPersisterClass(final Class<? extends CollectionPersister> persister) {
        this.collectionPersisterClass = persister;
    }
    
    public Class<? extends CollectionPersister> getCollectionPersisterClass() {
        return this.collectionPersisterClass;
    }
    
    public void validate(final Mapping mapping) throws MappingException {
        assert this.getKey() != null : "Collection key not bound : " + this.getRole();
        assert this.getElement() != null : "Collection element not bound : " + this.getRole();
        if (!this.getKey().isValid(mapping)) {
            throw new MappingException("collection foreign key mapping has wrong number of columns: " + this.getRole() + " type: " + this.getKey().getType().getName());
        }
        if (!this.getElement().isValid(mapping)) {
            throw new MappingException("collection element mapping has wrong number of columns: " + this.getRole() + " type: " + this.getElement().getType().getName());
        }
        this.checkColumnDuplication();
    }
    
    private void checkColumnDuplication() throws MappingException {
        final String owner = "collection '" + this.getReferencedPropertyName();
        final HashSet<String> cols = new HashSet<String>();
        this.getKey().checkColumnDuplication(cols, owner);
        if (this.isIndexed()) {
            ((IndexedCollection)this).getIndex().checkColumnDuplication(cols, owner);
        }
        if (this.isIdentified()) {
            ((IdentifierCollection)this).getIdentifier().checkColumnDuplication(cols, owner);
        }
        if (!this.isOneToMany()) {
            this.getElement().checkColumnDuplication(cols, owner);
        }
    }
    
    @Override
    public List<Selectable> getSelectables() {
        return Collections.emptyList();
    }
    
    @Override
    public List<Column> getColumns() {
        return Collections.emptyList();
    }
    
    @Override
    public int getColumnSpan() {
        return 0;
    }
    
    @Override
    public Type getType() throws MappingException {
        return this.getCollectionType();
    }
    
    public CollectionSemantics<?, ?> getCollectionSemantics() {
        if (this.cachedCollectionSemantics == null) {
            this.cachedCollectionSemantics = this.resolveCollectionSemantics();
        }
        return this.cachedCollectionSemantics;
    }
    
    private CollectionSemantics<?, ?> resolveCollectionSemantics() {
        CollectionType collectionType;
        if (this.cachedCollectionType == null) {
            collectionType = this.resolveCollectionType();
            this.cachedCollectionType = collectionType;
        }
        else {
            collectionType = this.cachedCollectionType;
        }
        return new CustomCollectionTypeSemantics<Object, Object>(collectionType);
    }
    
    private CollectionType resolveCollectionType() {
        CollectionType collectionType;
        if (this.cachedCollectionType != null) {
            collectionType = this.cachedCollectionType;
        }
        else if (this.customTypeBeanResolver != null) {
            collectionType = new CustomCollectionType(this.customTypeBeanResolver.get(), this.role, this.referencedPropertyName);
        }
        else if (this.typeName == null) {
            collectionType = this.getDefaultCollectionType();
        }
        else {
            collectionType = MappingHelper.customCollection(this.typeName, this.typeParameters, this.role, this.referencedPropertyName, this.getMetadata());
        }
        return collectionType;
    }
    
    public CollectionType getCollectionType() {
        if (this.cachedCollectionType == null) {
            this.cachedCollectionType = this.resolveCollectionType();
        }
        return this.cachedCollectionType;
    }
    
    @Override
    public boolean isNullable() {
        return true;
    }
    
    @Override
    public boolean isAlternateUniqueKey() {
        return false;
    }
    
    @Override
    public Table getTable() {
        return this.owner.getTable();
    }
    
    @Override
    public void createForeignKey() {
    }
    
    @Override
    public void createUniqueKey(final MetadataBuildingContext context) {
    }
    
    @Override
    public boolean isSimpleValue() {
        return false;
    }
    
    @Override
    public boolean isValid(final Mapping mapping) {
        return true;
    }
    
    @Override
    public boolean isSame(final Value other) {
        return this == other || (other instanceof Collection && this.isSame((Collection)other));
    }
    
    protected static boolean isSame(final Value v1, final Value v2) {
        return v1 == v2 || (v1 != null && v2 != null && v1.isSame(v2));
    }
    
    public boolean isSame(final Collection other) {
        return this == other || (isSame(this.key, other.key) && isSame(this.element, other.element) && Objects.equals(this.collectionTable, other.collectionTable) && Objects.equals(this.where, other.where) && Objects.equals(this.manyToManyWhere, other.manyToManyWhere) && Objects.equals(this.referencedPropertyName, other.referencedPropertyName) && Objects.equals(this.mappedByProperty, other.mappedByProperty) && Objects.equals(this.typeName, other.typeName) && Objects.equals(this.typeParameters, other.typeParameters));
    }
    
    private void createForeignKeys() throws MappingException {
        if (this.referencedPropertyName == null) {
            this.getElement().createForeignKey();
            this.key.createForeignKeyOfEntity(this.getOwner().getEntityName());
        }
    }
    
    abstract void createPrimaryKey();
    
    public void createAllKeys() throws MappingException {
        this.createForeignKeys();
        if (!this.isInverse()) {
            this.createPrimaryKey();
        }
    }
    
    public String getCacheConcurrencyStrategy() {
        return this.cacheConcurrencyStrategy;
    }
    
    public void setCacheConcurrencyStrategy(final String cacheConcurrencyStrategy) {
        this.cacheConcurrencyStrategy = cacheConcurrencyStrategy;
    }
    
    @Override
    public void setTypeUsingReflection(final String className, final String propertyName) {
    }
    
    public String getCacheRegionName() {
        return (this.cacheRegionName == null) ? this.role : this.cacheRegionName;
    }
    
    public void setCacheRegionName(final String cacheRegionName) {
        this.cacheRegionName = StringHelper.nullIfEmpty(cacheRegionName);
    }
    
    public CacheLayout getQueryCacheLayout() {
        return this.queryCacheLayout;
    }
    
    public void setQueryCacheLayout(final CacheLayout queryCacheLayout) {
        this.queryCacheLayout = queryCacheLayout;
    }
    
    public void setCustomSQLInsert(final String customSQLInsert, final boolean callable, final ExecuteUpdateResultCheckStyle checkStyle) {
        this.customSQLInsert = customSQLInsert;
        this.customInsertCallable = callable;
        this.insertCheckStyle = checkStyle;
        this.insertExpectation = ExecuteUpdateResultCheckStyle.expectationConstructor(checkStyle);
    }
    
    public String getCustomSQLInsert() {
        return this.customSQLInsert;
    }
    
    public boolean isCustomInsertCallable() {
        return this.customInsertCallable;
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public ExecuteUpdateResultCheckStyle getCustomSQLInsertCheckStyle() {
        return this.insertCheckStyle;
    }
    
    public void setCustomSQLUpdate(final String customSQLUpdate, final boolean callable, final ExecuteUpdateResultCheckStyle checkStyle) {
        this.customSQLUpdate = customSQLUpdate;
        this.customUpdateCallable = callable;
        this.updateCheckStyle = checkStyle;
        this.updateExpectation = ExecuteUpdateResultCheckStyle.expectationConstructor(checkStyle);
    }
    
    public String getCustomSQLUpdate() {
        return this.customSQLUpdate;
    }
    
    public boolean isCustomUpdateCallable() {
        return this.customUpdateCallable;
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public ExecuteUpdateResultCheckStyle getCustomSQLUpdateCheckStyle() {
        return this.updateCheckStyle;
    }
    
    public void setCustomSQLDelete(final String customSQLDelete, final boolean callable, final ExecuteUpdateResultCheckStyle checkStyle) {
        this.customSQLDelete = customSQLDelete;
        this.customDeleteCallable = callable;
        this.deleteCheckStyle = checkStyle;
        this.deleteExpectation = ExecuteUpdateResultCheckStyle.expectationConstructor(checkStyle);
    }
    
    public String getCustomSQLDelete() {
        return this.customSQLDelete;
    }
    
    public boolean isCustomDeleteCallable() {
        return this.customDeleteCallable;
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public ExecuteUpdateResultCheckStyle getCustomSQLDeleteCheckStyle() {
        return this.deleteCheckStyle;
    }
    
    public void setCustomSQLDeleteAll(final String customSQLDeleteAll, final boolean callable, final ExecuteUpdateResultCheckStyle checkStyle) {
        this.customSQLDeleteAll = customSQLDeleteAll;
        this.customDeleteAllCallable = callable;
        this.deleteAllCheckStyle = checkStyle;
        this.deleteAllExpectation = ExecuteUpdateResultCheckStyle.expectationConstructor(checkStyle);
    }
    
    public String getCustomSQLDeleteAll() {
        return this.customSQLDeleteAll;
    }
    
    public boolean isCustomDeleteAllCallable() {
        return this.customDeleteAllCallable;
    }
    
    public ExecuteUpdateResultCheckStyle getCustomSQLDeleteAllCheckStyle() {
        return this.deleteAllCheckStyle;
    }
    
    @Override
    public void addFilter(final String name, final String condition, final boolean autoAliasInjection, final Map<String, String> aliasTableMap, final Map<String, String> aliasEntityMap) {
        this.filters.add(new FilterConfiguration(name, condition, autoAliasInjection, aliasTableMap, aliasEntityMap, null));
    }
    
    @Override
    public List<FilterConfiguration> getFilters() {
        return this.filters;
    }
    
    public void addManyToManyFilter(final String name, final String condition, final boolean autoAliasInjection, final Map<String, String> aliasTableMap, final Map<String, String> aliasEntityMap) {
        this.manyToManyFilters.add(new FilterConfiguration(name, condition, autoAliasInjection, aliasTableMap, aliasEntityMap, null));
    }
    
    public List<FilterConfiguration> getManyToManyFilters() {
        return this.manyToManyFilters;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.getRole();
    }
    
    public Set<String> getSynchronizedTables() {
        return this.synchronizedTables;
    }
    
    public void addSynchronizedTable(final String table) {
        this.synchronizedTables.add(table);
    }
    
    public String getLoaderName() {
        return this.loaderName;
    }
    
    public void setLoaderName(final String name) {
        this.loaderName = name;
    }
    
    public String getReferencedPropertyName() {
        return this.referencedPropertyName;
    }
    
    public void setReferencedPropertyName(final String propertyRef) {
        this.referencedPropertyName = propertyRef;
    }
    
    public boolean isOptimisticLocked() {
        return this.optimisticLocked;
    }
    
    public void setOptimisticLocked(final boolean optimisticLocked) {
        this.optimisticLocked = optimisticLocked;
    }
    
    public boolean isMap() {
        return false;
    }
    
    public String getTypeName() {
        return this.typeName;
    }
    
    public void setTypeName(final String typeName) {
        this.typeName = typeName;
    }
    
    public Properties getTypeParameters() {
        return this.typeParameters;
    }
    
    public void setTypeParameters(final Properties parameterMap) {
        this.typeParameters = parameterMap;
    }
    
    public void setTypeParameters(final Map typeParameters) {
        if (typeParameters instanceof Properties) {
            this.typeParameters = (Properties)typeParameters;
        }
        else {
            (this.typeParameters = new Properties()).putAll(typeParameters);
        }
    }
    
    @Override
    public boolean[] getColumnInsertability() {
        return ArrayHelper.EMPTY_BOOLEAN_ARRAY;
    }
    
    @Override
    public boolean hasAnyInsertableColumns() {
        return true;
    }
    
    @Override
    public boolean[] getColumnUpdateability() {
        return ArrayHelper.EMPTY_BOOLEAN_ARRAY;
    }
    
    @Override
    public boolean hasAnyUpdatableColumns() {
        return false;
    }
    
    public boolean isSubselectLoadable() {
        return this.subselectLoadable;
    }
    
    public void setSubselectLoadable(final boolean subqueryLoadable) {
        this.subselectLoadable = subqueryLoadable;
    }
    
    public boolean isMutable() {
        return this.mutable;
    }
    
    public void setMutable(final boolean mutable) {
        this.mutable = mutable;
    }
    
    public boolean isExtraLazy() {
        return this.extraLazy;
    }
    
    public void setExtraLazy(final boolean extraLazy) {
        this.extraLazy = extraLazy;
    }
    
    public boolean hasOrder() {
        return this.orderBy != null || this.manyToManyOrderBy != null;
    }
    
    public void setComparatorClassName(final String comparatorClassName) {
        this.comparatorClassName = comparatorClassName;
    }
    
    public String getComparatorClassName() {
        return this.comparatorClassName;
    }
    
    public String getMappedByProperty() {
        return this.mappedByProperty;
    }
    
    public void setMappedByProperty(final String mappedByProperty) {
        this.mappedByProperty = mappedByProperty;
    }
    
    @Override
    public boolean isColumnInsertable(final int index) {
        return false;
    }
    
    @Override
    public boolean isColumnUpdateable(final int index) {
        return false;
    }
    
    @Override
    public void enableSoftDelete(final Column indicatorColumn) {
        this.softDeleteColumn = indicatorColumn;
    }
    
    @Override
    public Column getSoftDeleteColumn() {
        return this.softDeleteColumn;
    }
    
    public Supplier<? extends Expectation> getInsertExpectation() {
        return this.insertExpectation;
    }
    
    public void setInsertExpectation(final Supplier<? extends Expectation> insertExpectation) {
        this.insertExpectation = insertExpectation;
    }
    
    public Supplier<? extends Expectation> getUpdateExpectation() {
        return this.updateExpectation;
    }
    
    public void setUpdateExpectation(final Supplier<? extends Expectation> updateExpectation) {
        this.updateExpectation = updateExpectation;
    }
    
    public Supplier<? extends Expectation> getDeleteExpectation() {
        return this.deleteExpectation;
    }
    
    public void setDeleteExpectation(final Supplier<? extends Expectation> deleteExpectation) {
        this.deleteExpectation = deleteExpectation;
    }
    
    public Supplier<? extends Expectation> getDeleteAllExpectation() {
        return this.deleteAllExpectation;
    }
    
    public void setDeleteAllExpectation(final Supplier<? extends Expectation> deleteAllExpectation) {
        this.deleteAllExpectation = deleteAllExpectation;
    }
}
