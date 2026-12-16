// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.function.Function;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Template;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.JoinedList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.HashSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheLayout;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackDefinition;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterConfiguration;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Alias;
import java.io.Serializable;

public abstract class PersistentClass implements IdentifiableTypeClass, AttributeContainer, Filterable, MetaAttributable, Contributable, Serializable
{
    private static final Alias PK_ALIAS;
    public static final String NULL_DISCRIMINATOR_MAPPING = "null";
    public static final String NOT_NULL_DISCRIMINATOR_MAPPING = "not null";
    private final MetadataBuildingContext metadataBuildingContext;
    private final String contributor;
    private String entityName;
    private String className;
    private transient Class<?> mappedClass;
    private String proxyInterfaceName;
    private transient Class<?> proxyInterface;
    private String jpaEntityName;
    private String discriminatorValue;
    private boolean lazy;
    private final List<Property> properties;
    private final List<Property> declaredProperties;
    private final List<Subclass> subclasses;
    private final List<Property> subclassProperties;
    private final List<Table> subclassTables;
    private boolean dynamicInsert;
    private boolean dynamicUpdate;
    private int batchSize;
    private boolean selectBeforeUpdate;
    private Map<String, MetaAttribute> metaAttributes;
    private final List<Join> joins;
    private final List<Join> subclassJoins;
    private final List<FilterConfiguration> filters;
    protected final Set<String> synchronizedTables;
    private String loaderName;
    private Boolean isAbstract;
    private boolean hasSubselectLoadableCollections;
    private Component identifierMapper;
    private List<CallbackDefinition> callbackDefinitions;
    private final List<CheckConstraint> checkConstraints;
    private String customSQLInsert;
    private boolean customInsertCallable;
    private ExecuteUpdateResultCheckStyle insertCheckStyle;
    private String customSQLUpdate;
    private boolean customUpdateCallable;
    private ExecuteUpdateResultCheckStyle updateCheckStyle;
    private String customSQLDelete;
    private boolean customDeleteCallable;
    private ExecuteUpdateResultCheckStyle deleteCheckStyle;
    private MappedSuperclass superMappedSuperclass;
    private Component declaredIdentifierMapper;
    private OptimisticLockStyle optimisticLockStyle;
    private Supplier<? extends Expectation> insertExpectation;
    private Supplier<? extends Expectation> updateExpectation;
    private Supplier<? extends Expectation> deleteExpectation;
    private boolean isCached;
    private CacheLayout queryCacheLayout;
    private Boolean hasNaturalId;
    
    public PersistentClass(final MetadataBuildingContext buildingContext) {
        this.properties = new ArrayList<Property>();
        this.declaredProperties = new ArrayList<Property>();
        this.subclasses = new ArrayList<Subclass>();
        this.subclassProperties = new ArrayList<Property>();
        this.subclassTables = new ArrayList<Table>();
        this.batchSize = -1;
        this.joins = new ArrayList<Join>();
        this.subclassJoins = new ArrayList<Join>();
        this.filters = new ArrayList<FilterConfiguration>();
        this.synchronizedTables = new HashSet<String>();
        this.checkConstraints = new ArrayList<CheckConstraint>();
        this.metadataBuildingContext = buildingContext;
        this.contributor = buildingContext.getCurrentContributorName();
    }
    
    @Override
    public String getContributor() {
        return this.contributor;
    }
    
    public ServiceRegistry getServiceRegistry() {
        return this.metadataBuildingContext.getBuildingOptions().getServiceRegistry();
    }
    
    public String getClassName() {
        return this.className;
    }
    
    public void setClassName(final String className) {
        this.className = ((className == null) ? null : className.intern());
        this.mappedClass = null;
    }
    
    public String getProxyInterfaceName() {
        return this.proxyInterfaceName;
    }
    
    public void setProxyInterfaceName(final String proxyInterfaceName) {
        this.proxyInterfaceName = proxyInterfaceName;
        this.proxyInterface = null;
    }
    
    private ClassLoaderAccess getClassLoaderAccess() {
        return this.metadataBuildingContext.getBootstrapContext().getClassLoaderAccess();
    }
    
    public Class<?> getMappedClass() throws MappingException {
        if (this.className == null) {
            return null;
        }
        try {
            if (this.mappedClass == null) {
                this.mappedClass = this.getClassLoaderAccess().classForName(this.className);
            }
            return this.mappedClass;
        }
        catch (final ClassLoadingException e) {
            throw new MappingException("entity class not found: " + this.className, (Throwable)e);
        }
    }
    
    public Class<?> getProxyInterface() {
        if (this.proxyInterfaceName == null) {
            return null;
        }
        try {
            if (this.proxyInterface == null) {
                this.proxyInterface = this.getClassLoaderAccess().classForName(this.proxyInterfaceName);
            }
            return this.proxyInterface;
        }
        catch (final ClassLoadingException e) {
            throw new MappingException("proxy class not found: " + this.proxyInterfaceName, (Throwable)e);
        }
    }
    
    public boolean useDynamicInsert() {
        return this.dynamicInsert;
    }
    
    abstract int nextSubclassId();
    
    public abstract int getSubclassId();
    
    public boolean useDynamicUpdate() {
        return this.dynamicUpdate;
    }
    
    public void setDynamicInsert(final boolean dynamicInsert) {
        this.dynamicInsert = dynamicInsert;
    }
    
    public void setDynamicUpdate(final boolean dynamicUpdate) {
        this.dynamicUpdate = dynamicUpdate;
    }
    
    public String getDiscriminatorValue() {
        return this.discriminatorValue;
    }
    
    public void addSubclass(final Subclass subclass) throws MappingException {
        for (PersistentClass superclass = this.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (subclass.getEntityName().equals(superclass.getEntityName())) {
                throw new MappingException("Circular inheritance mapping detected: " + subclass.getEntityName() + " will have itself as superclass when extending " + this.getEntityName());
            }
        }
        this.subclasses.add(subclass);
    }
    
    public boolean hasSubclasses() {
        return !this.subclasses.isEmpty();
    }
    
    public int getSubclassSpan() {
        int span = this.subclasses.size();
        for (final Subclass subclass : this.subclasses) {
            span += subclass.getSubclassSpan();
        }
        return span;
    }
    
    public List<Subclass> getSubclasses() {
        final List<Subclass>[] subclassLists = new List[this.subclasses.size() + 1];
        int j;
        for (j = 0; j < this.subclasses.size(); ++j) {
            subclassLists[j] = this.subclasses.get(j).getSubclasses();
        }
        subclassLists[j] = this.subclasses;
        return new JoinedList<Subclass>(subclassLists);
    }
    
    public List<PersistentClass> getSubclassClosure() {
        final ArrayList<List<PersistentClass>> lists = new ArrayList<List<PersistentClass>>();
        lists.add(List.of(this));
        for (final Subclass subclass : this.getSubclasses()) {
            lists.add(subclass.getSubclassClosure());
        }
        return new JoinedList<PersistentClass>(lists);
    }
    
    public Table getIdentityTable() {
        return this.getRootTable();
    }
    
    public List<Subclass> getDirectSubclasses() {
        return this.subclasses;
    }
    
    @Override
    public void addProperty(final Property property) {
        this.properties.add(property);
        this.declaredProperties.add(property);
        property.setPersistentClass(this);
    }
    
    @Override
    public boolean contains(final Property property) {
        return this.properties.contains(property);
    }
    
    @Override
    public abstract Table getTable();
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public abstract boolean isMutable();
    
    public abstract boolean hasIdentifierProperty();
    
    public abstract Property getIdentifierProperty();
    
    public abstract Property getDeclaredIdentifierProperty();
    
    public abstract KeyValue getIdentifier();
    
    public abstract Property getVersion();
    
    public abstract Property getDeclaredVersion();
    
    public abstract Value getDiscriminator();
    
    public abstract boolean isInherited();
    
    public abstract boolean isPolymorphic();
    
    public abstract boolean isVersioned();
    
    public boolean isCached() {
        return this.isCached;
    }
    
    public void setCached(final boolean cached) {
        this.isCached = cached;
    }
    
    @Deprecated(forRemoval = true)
    public boolean isCachingExplicitlyRequested() {
        return this.isCached();
    }
    
    @Deprecated(forRemoval = true)
    public void setCachingExplicitlyRequested(final boolean cached) {
        this.setCached(cached);
    }
    
    public CacheLayout getQueryCacheLayout() {
        return this.queryCacheLayout;
    }
    
    public void setQueryCacheLayout(final CacheLayout queryCacheLayout) {
        this.queryCacheLayout = queryCacheLayout;
    }
    
    public abstract String getCacheConcurrencyStrategy();
    
    public abstract String getNaturalIdCacheRegionName();
    
    public abstract PersistentClass getSuperclass();
    
    public abstract boolean isExplicitPolymorphism();
    
    public abstract boolean isDiscriminatorInsertable();
    
    public abstract List<Property> getPropertyClosure();
    
    public abstract List<Table> getTableClosure();
    
    public abstract List<KeyValue> getKeyClosure();
    
    protected void addSubclassProperty(final Property prop) {
        this.subclassProperties.add(prop);
    }
    
    protected void addSubclassJoin(final Join join) {
        this.subclassJoins.add(join);
    }
    
    protected void addSubclassTable(final Table subclassTable) {
        this.subclassTables.add(subclassTable);
    }
    
    public List<Property> getSubclassPropertyClosure() {
        final ArrayList<List<Property>> lists = new ArrayList<List<Property>>();
        lists.add(this.getPropertyClosure());
        lists.add(this.subclassProperties);
        for (final Join join : this.subclassJoins) {
            lists.add(join.getProperties());
        }
        return new JoinedList<Property>(lists);
    }
    
    public List<Join> getSubclassJoinClosure() {
        return new JoinedList<Join>((List<Join>[])new List[] { this.getJoinClosure(), this.subclassJoins });
    }
    
    public List<Table> getSubclassTableClosure() {
        return new JoinedList<Table>((List<Table>[])new List[] { this.getTableClosure(), this.subclassTables });
    }
    
    public boolean isClassOrSuperclassJoin(final Join join) {
        return this.joins.contains(join);
    }
    
    public boolean isClassOrSuperclassTable(final Table closureTable) {
        return this.getTable() == closureTable;
    }
    
    public boolean isLazy() {
        return this.lazy;
    }
    
    public void setLazy(final boolean lazy) {
        this.lazy = lazy;
    }
    
    public abstract boolean isConcreteProxy();
    
    public abstract boolean hasEmbeddedIdentifier();
    
    public abstract Class<? extends EntityPersister> getEntityPersisterClass();
    
    public abstract void setEntityPersisterClass(final Class<? extends EntityPersister> p0);
    
    public abstract Table getRootTable();
    
    public abstract RootClass getRootClass();
    
    public abstract KeyValue getKey();
    
    public void setDiscriminatorValue(final String discriminatorValue) {
        this.discriminatorValue = discriminatorValue;
    }
    
    public void setEntityName(final String entityName) {
        this.entityName = ((entityName == null) ? null : entityName.intern());
    }
    
    public void createPrimaryKey() {
        final Table table = this.getTable();
        final PrimaryKey pk = new PrimaryKey(table);
        pk.setName(PersistentClass.PK_ALIAS.toAliasString(table.getName()));
        pk.addColumns(this.getKey());
        table.setPrimaryKey(pk);
    }
    
    public abstract String getWhere();
    
    public int getBatchSize() {
        return this.batchSize;
    }
    
    public void setBatchSize(final int batchSize) {
        this.batchSize = batchSize;
    }
    
    public boolean hasSelectBeforeUpdate() {
        return this.selectBeforeUpdate;
    }
    
    public void setSelectBeforeUpdate(final boolean selectBeforeUpdate) {
        this.selectBeforeUpdate = selectBeforeUpdate;
    }
    
    public List<Property> getReferenceableProperties() {
        return this.getPropertyClosure();
    }
    
    public Property getReferencedProperty(final String propertyPath) throws MappingException {
        try {
            return this.getRecursiveProperty(propertyPath, this.getReferenceableProperties());
        }
        catch (final MappingException e) {
            throw new MappingException("property-ref [" + propertyPath + "] not found on entity [" + this.getEntityName(), (Throwable)e);
        }
    }
    
    public Property getRecursiveProperty(final String propertyPath) throws MappingException {
        try {
            return this.getRecursiveProperty(propertyPath, this.getPropertyClosure());
        }
        catch (final MappingException e) {
            throw new MappingException("property [" + propertyPath + "] not found on entity [" + this.getEntityName(), (Throwable)e);
        }
    }
    
    private Property getRecursiveProperty(final String propertyPath, final List<Property> properties) throws MappingException {
        Property property = null;
        final StringTokenizer st = new StringTokenizer(propertyPath, ".", false);
        try {
            while (st.hasMoreElements()) {
                final String element = (String)st.nextElement();
                if (property == null) {
                    Property identifierProperty = this.getIdentifierProperty();
                    if (identifierProperty != null && identifierProperty.getName().equals(element)) {
                        property = identifierProperty;
                    }
                    else if (identifierProperty == null && this.getIdentifierMapper() != null) {
                        try {
                            identifierProperty = (property = this.getProperty(element, this.getIdentifierMapper().getProperties()));
                        }
                        catch (final MappingException ex) {}
                    }
                    if (property != null) {
                        continue;
                    }
                    property = this.getProperty(element, properties);
                }
                else {
                    property = ((Component)property.getValue()).getProperty(element);
                }
            }
        }
        catch (final MappingException e) {
            throw new MappingException("property [" + propertyPath + "] not found on entity [" + this.getEntityName());
        }
        return property;
    }
    
    private Property getProperty(final String propertyName, final List<Property> properties) throws MappingException {
        final String root = StringHelper.root(propertyName);
        for (final Property prop : properties) {
            if (prop.getName().equals(root) || ((prop instanceof Backref || prop instanceof IndexBackref) && prop.getName().equals(propertyName))) {
                return prop;
            }
        }
        throw new MappingException("property [" + propertyName + "] not found on entity [" + this.getEntityName());
    }
    
    public Property getProperty(final String propertyName) throws MappingException {
        final Property identifierProperty = this.getIdentifierProperty();
        if (identifierProperty != null && identifierProperty.getName().equals(StringHelper.root(propertyName))) {
            return identifierProperty;
        }
        List<Property> closure = this.getPropertyClosure();
        final Component identifierMapper = this.getIdentifierMapper();
        if (identifierMapper != null) {
            closure = new JoinedList<Property>((List<Property>[])new List[] { identifierMapper.getProperties(), closure });
        }
        return this.getProperty(propertyName, closure);
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    public Property getSubclassProperty(final String propertyName) throws MappingException {
        final Property identifierProperty = this.getIdentifierProperty();
        if (identifierProperty != null && identifierProperty.getName().equals(StringHelper.root(propertyName))) {
            return identifierProperty;
        }
        final Component identifierMapper = this.getIdentifierMapper();
        final List<Property> closure = (identifierMapper != null) ? new JoinedList<Property>((List<Property>[])new List[] { identifierMapper.getProperties(), this.getSubclassPropertyClosure() }) : this.getSubclassPropertyClosure();
        return this.getProperty(propertyName, closure);
    }
    
    public boolean hasProperty(final String name) {
        final Property identifierProperty = this.getIdentifierProperty();
        if (identifierProperty != null && identifierProperty.getName().equals(name)) {
            return true;
        }
        for (final Property property : this.getPropertyClosure()) {
            if (property.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isPropertyDefinedInSuperHierarchy(final String name) {
        return this.getSuperclass() != null && this.getSuperclass().isPropertyDefinedInHierarchy(name);
    }
    
    public boolean isPropertyDefinedInHierarchy(final String name) {
        return this.hasProperty(name) || (this.getSuperMappedSuperclass() != null && this.getSuperMappedSuperclass().isPropertyDefinedInHierarchy(name)) || (this.getSuperclass() != null && this.getSuperclass().isPropertyDefinedInHierarchy(name));
    }
    
    @Deprecated(forRemoval = true)
    public int getOptimisticLockMode() {
        return this.getOptimisticLockStyle().getOldCode();
    }
    
    @Deprecated(forRemoval = true)
    public void setOptimisticLockMode(final int optimisticLockMode) {
        this.setOptimisticLockStyle(OptimisticLockStyle.interpretOldCode(optimisticLockMode));
    }
    
    public OptimisticLockStyle getOptimisticLockStyle() {
        return this.optimisticLockStyle;
    }
    
    public void setOptimisticLockStyle(final OptimisticLockStyle optimisticLockStyle) {
        this.optimisticLockStyle = optimisticLockStyle;
    }
    
    public void validate(final Metadata mapping) throws MappingException {
        for (final Property prop : this.getProperties()) {
            if (!prop.isValid(mapping)) {
                final Type type = prop.getType();
                final int actualColumns = prop.getColumnSpan();
                final int requiredColumns = type.getColumnSpan(mapping);
                throw new MappingException("Property '" + StringHelper.qualify(this.getEntityName(), prop.getName()) + "' maps to " + actualColumns + " columns but " + requiredColumns + " columns are required (type '" + type.getName() + "' spans " + requiredColumns + " columns)");
            }
        }
        this.checkPropertyDuplication();
        this.checkColumnDuplication();
    }
    
    private void checkPropertyDuplication() throws MappingException {
        final HashSet<String> names = new HashSet<String>();
        for (final Property prop : this.getProperties()) {
            if (!names.add(prop.getName())) {
                throw new MappingException("Duplicate property mapping of " + prop.getName() + " found in " + this.getEntityName());
            }
        }
    }
    
    public boolean isDiscriminatorValueNotNull() {
        return "not null".equals(this.getDiscriminatorValue());
    }
    
    public boolean isDiscriminatorValueNull() {
        return "null".equals(this.getDiscriminatorValue());
    }
    
    @Override
    public Map<String, MetaAttribute> getMetaAttributes() {
        return this.metaAttributes;
    }
    
    @Override
    public void setMetaAttributes(final Map<String, MetaAttribute> metas) {
        this.metaAttributes = metas;
    }
    
    @Override
    public MetaAttribute getMetaAttribute(final String name) {
        return (this.metaAttributes == null) ? null : this.metaAttributes.get(name);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.getEntityName();
    }
    
    public List<Join> getJoins() {
        return this.joins;
    }
    
    public List<Join> getJoinClosure() {
        return this.joins;
    }
    
    public void addJoin(final Join join) {
        if (!this.joins.contains(join)) {
            this.joins.add(join);
        }
        join.setPersistentClass(this);
    }
    
    public int getJoinClosureSpan() {
        return this.joins.size();
    }
    
    public int getPropertyClosureSpan() {
        int span = this.properties.size();
        for (final Join join : this.joins) {
            span += join.getPropertySpan();
        }
        return span;
    }
    
    public int getJoinNumber(final Property prop) {
        int result = 1;
        for (final Join join : this.getSubclassJoinClosure()) {
            if (join.containsProperty(prop)) {
                return result;
            }
            ++result;
        }
        return 0;
    }
    
    public List<Property> getProperties() {
        final ArrayList<List<Property>> list = new ArrayList<List<Property>>();
        list.add(this.properties);
        for (final Join join : this.joins) {
            list.add(join.getProperties());
        }
        return new JoinedList<Property>(list);
    }
    
    public List<Property> getUnjoinedProperties() {
        return this.properties;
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
    
    @Override
    public void addFilter(final String name, final String condition, final boolean autoAliasInjection, final Map<String, String> aliasTableMap, final Map<String, String> aliasEntityMap) {
        this.filters.add(new FilterConfiguration(name, condition, autoAliasInjection, aliasTableMap, aliasEntityMap, this));
    }
    
    @Override
    public List<FilterConfiguration> getFilters() {
        return this.filters;
    }
    
    public boolean isForceDiscriminator() {
        return false;
    }
    
    public abstract boolean isJoinedSubclass();
    
    public String getLoaderName() {
        return this.loaderName;
    }
    
    public void setLoaderName(final String loaderName) {
        this.loaderName = ((loaderName == null) ? null : loaderName.intern());
    }
    
    public abstract Set<String> getSynchronizedTables();
    
    public void addSynchronizedTable(final String table) {
        this.synchronizedTables.add(table);
    }
    
    public Boolean isAbstract() {
        return this.isAbstract;
    }
    
    public void setAbstract(final Boolean isAbstract) {
        this.isAbstract = isAbstract;
    }
    
    protected List<Property> getNonDuplicatedProperties() {
        return this.getUnjoinedProperties();
    }
    
    protected void checkColumnDuplication() {
        final String owner = "entity '" + this.getEntityName();
        final HashSet<String> cols = new HashSet<String>();
        if (this.getIdentifierMapper() == null) {
            this.getKey().checkColumnDuplication(cols, owner);
        }
        if (this.isDiscriminatorInsertable() && this.getDiscriminator() != null) {
            this.getDiscriminator().checkColumnDuplication(cols, owner);
        }
        if (this.getRootClass().getSoftDeleteColumn() != null) {
            this.getRootClass().getSoftDeleteColumn().getValue().checkColumnDuplication(cols, owner);
        }
        MappingHelper.checkPropertyColumnDuplication(cols, this.getNonDuplicatedProperties(), owner);
        for (final Join join : this.getJoins()) {
            cols.clear();
            join.getKey().checkColumnDuplication(cols, owner);
            MappingHelper.checkPropertyColumnDuplication(cols, join.getProperties(), owner);
        }
    }
    
    public abstract Object accept(final PersistentClassVisitor p0);
    
    public String getJpaEntityName() {
        return this.jpaEntityName;
    }
    
    public void setJpaEntityName(final String jpaEntityName) {
        this.jpaEntityName = jpaEntityName;
    }
    
    public boolean hasPojoRepresentation() {
        return this.getClassName() != null;
    }
    
    public boolean hasSubselectLoadableCollections() {
        return this.hasSubselectLoadableCollections;
    }
    
    public void setSubselectLoadableCollections(final boolean hasSubselectCollections) {
        this.hasSubselectLoadableCollections = hasSubselectCollections;
    }
    
    public boolean hasCollectionNotReferencingPK() {
        return this.hasCollectionNotReferencingPK(this.properties);
    }
    
    private boolean hasCollectionNotReferencingPK(final Collection<Property> properties) {
        for (final Property property : properties) {
            final Value value = property.getValue();
            if (value instanceof Component) {
                if (this.hasCollectionNotReferencingPK(((Component)value).getProperties())) {
                    return true;
                }
                continue;
            }
            else {
                if (!(value instanceof ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection)) {
                    continue;
                }
                final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection collection = (ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection)value;
                if (!((CollectionType)collection.getType()).useLHSPrimaryKey()) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    public boolean hasPartitionedSelectionMapping() {
        if (this.getSuperclass() != null && this.getSuperclass().hasPartitionedSelectionMapping()) {
            return true;
        }
        for (final Property property : this.getProperties()) {
            final Value value = property.getValue();
            if (value instanceof BasicValue && ((BasicValue)value).isPartitionKey()) {
                return true;
            }
        }
        return false;
    }
    
    public Component getIdentifierMapper() {
        return this.identifierMapper;
    }
    
    public Component getDeclaredIdentifierMapper() {
        return this.declaredIdentifierMapper;
    }
    
    public void setDeclaredIdentifierMapper(final Component declaredIdentifierMapper) {
        this.declaredIdentifierMapper = declaredIdentifierMapper;
    }
    
    public boolean hasIdentifierMapper() {
        return this.identifierMapper != null;
    }
    
    public void addCallbackDefinitions(final List<CallbackDefinition> callbackDefinitions) {
        if (callbackDefinitions == null || callbackDefinitions.isEmpty()) {
            return;
        }
        if (this.callbackDefinitions == null) {
            this.callbackDefinitions = new ArrayList<CallbackDefinition>();
        }
        this.callbackDefinitions.addAll(callbackDefinitions);
    }
    
    public List<CallbackDefinition> getCallbackDefinitions() {
        return (this.callbackDefinitions == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends CallbackDefinition>)this.callbackDefinitions);
    }
    
    public void setIdentifierMapper(final Component handle) {
        this.identifierMapper = handle;
    }
    
    public boolean hasNaturalId() {
        if (this.hasNaturalId == null) {
            this.hasNaturalId = this.determineIfNaturalIdDefined();
        }
        return this.hasNaturalId;
    }
    
    private boolean determineIfNaturalIdDefined() {
        final List<Property> props = this.getRootClass().getProperties();
        for (final Property p : props) {
            if (p.isNaturalIdentifier()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public List<Property> getDeclaredProperties() {
        final ArrayList<List<Property>> lists = new ArrayList<List<Property>>();
        lists.add(this.declaredProperties);
        for (final Join join : this.joins) {
            lists.add(join.getDeclaredProperties());
        }
        return new JoinedList<Property>(lists);
    }
    
    public void addMappedSuperclassProperty(final Property p) {
        this.properties.add(p);
        p.setPersistentClass(this);
    }
    
    public MappedSuperclass getSuperMappedSuperclass() {
        return this.superMappedSuperclass;
    }
    
    public void setSuperMappedSuperclass(final MappedSuperclass superMappedSuperclass) {
        this.superMappedSuperclass = superMappedSuperclass;
    }
    
    public void assignCheckConstraintsToTable(final Dialect dialect, final TypeConfiguration types, final SqmFunctionRegistry functions) {
        for (final CheckConstraint checkConstraint : this.checkConstraints) {
            this.container(Template.collectColumnNames(checkConstraint.getConstraint(), dialect, types, functions)).getTable().addCheck(checkConstraint);
        }
    }
    
    public void prepareForMappingModel(final RuntimeModelCreationContext context) {
        if (!this.joins.isEmpty()) {
            final Dialect dialect = context.getDialect();
            final TypeConfiguration types = context.getTypeConfiguration();
            final SqmFunctionRegistry functions = context.getFunctionRegistry();
            for (final Property property : new ArrayList(this.properties)) {
                for (final Selectable selectable : property.getSelectables()) {
                    if (selectable.isFormula() && this.properties.contains(property)) {
                        final Formula formula = (Formula)selectable;
                        final AttributeContainer container = this.container(Template.collectColumnNames(formula.getTemplate(dialect, types, functions)));
                        if (!container.contains(property)) {
                            this.properties.remove(property);
                            container.addProperty(property);
                            break;
                        }
                        continue;
                    }
                }
            }
        }
        this.properties.sort(Comparator.comparing((Function<? super Property, ? extends Comparable>)Property::getName));
    }
    
    private AttributeContainer container(final List<String> constrainedColumnNames) {
        final long matches = matchesInTable(constrainedColumnNames, this.getTable());
        if (matches == constrainedColumnNames.size()) {
            return this;
        }
        AttributeContainer result = this;
        long max = matches;
        for (final Join join : this.getJoins()) {
            final long secondaryMatches = matchesInTable(constrainedColumnNames, join.getTable());
            if (secondaryMatches > max) {
                result = join;
                max = secondaryMatches;
            }
        }
        return result;
    }
    
    private static long matchesInTable(final List<String> names, final Table table) {
        return table.getColumns().stream().filter(col -> col.isQuoted() ? names.contains(col.getName()) : names.stream().anyMatch(name -> name.equalsIgnoreCase(col.getName()))).count();
    }
    
    public void addCheckConstraint(final CheckConstraint checkConstraint) {
        this.checkConstraints.add(checkConstraint);
    }
    
    public List<CheckConstraint> getCheckConstraints() {
        return this.checkConstraints;
    }
    
    @Override
    public Table getImplicitTable() {
        return this.getTable();
    }
    
    @Override
    public Table findTable(final String name) {
        if (this.getTable().getName().equals(name)) {
            return this.getTable();
        }
        final Join secondaryTable = this.findSecondaryTable(name);
        if (secondaryTable != null) {
            return secondaryTable.getTable();
        }
        return null;
    }
    
    @Override
    public Table getTable(final String name) {
        final Table table = this.findTable(name);
        if (table == null) {
            throw new MappingException("Could not locate Table : " + name);
        }
        return table;
    }
    
    @Override
    public Join findSecondaryTable(final String name) {
        for (int i = 0; i < this.joins.size(); ++i) {
            final Join join = this.joins.get(i);
            if (join.getTable().getNameIdentifier().matches(name)) {
                return join;
            }
        }
        return null;
    }
    
    @Override
    public Join getSecondaryTable(final String name) {
        final Join secondaryTable = this.findSecondaryTable(name);
        if (secondaryTable == null) {
            throw new MappingException("Could not locate secondary Table : " + name);
        }
        return secondaryTable;
    }
    
    @Override
    public IdentifiableTypeClass getSuperType() {
        final PersistentClass superPersistentClass = this.getSuperclass();
        if (superPersistentClass != null) {
            return superPersistentClass;
        }
        return this.superMappedSuperclass;
    }
    
    @Override
    public List<IdentifiableTypeClass> getSubTypes() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    @Override
    public void applyProperty(final Property property) {
        if (property.getValue().getTable().equals(this.getImplicitTable())) {
            this.addProperty(property);
        }
        else {
            final Join secondaryTable = this.getSecondaryTable(property.getValue().getTable().getName());
            secondaryTable.addProperty(property);
        }
    }
    
    private boolean containsColumn(final Column column) {
        for (final Property declaredProperty : this.declaredProperties) {
            if (declaredProperty.getSelectables().contains(column)) {
                return true;
            }
        }
        return false;
    }
    
    @Internal
    public boolean isDefinedOnMultipleSubclasses(final Column column) {
        PersistentClass declaringType = null;
        for (final PersistentClass persistentClass : this.getSubclassClosure()) {
            if (persistentClass.containsColumn(column)) {
                if (declaringType != null && declaringType != persistentClass) {
                    return true;
                }
                declaringType = persistentClass;
            }
        }
        return false;
    }
    
    @Internal
    public PersistentClass getSuperPersistentClass() {
        return (this.getSuperclass() != null) ? this.getSuperclass() : getSuperPersistentClass(this.getSuperMappedSuperclass());
    }
    
    private static PersistentClass getSuperPersistentClass(final MappedSuperclass mappedSuperclass) {
        if (mappedSuperclass == null) {
            return null;
        }
        final PersistentClass superClass = mappedSuperclass.getSuperPersistentClass();
        if (superClass != null) {
            return superClass;
        }
        return getSuperPersistentClass(mappedSuperclass.getSuperMappedSuperclass());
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
    
    static {
        PK_ALIAS = new Alias(15, "PK");
    }
}
