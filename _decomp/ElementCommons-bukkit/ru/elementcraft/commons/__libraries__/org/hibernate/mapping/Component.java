// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ExportableProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.MappingDocument;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.CompositeNestedGeneratedValueGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatorTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableDiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.DiscriminatorHelper;
import java.lang.reflect.Type;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.UserComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EmbeddedComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.HashSet;
import java.util.Set;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import java.util.ArrayList;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;

public class Component extends SimpleValue implements MetaAttributable, SortableValue
{
    private String componentClassName;
    private boolean embedded;
    private String parentProperty;
    private PersistentClass owner;
    private boolean dynamic;
    private boolean isKey;
    private Boolean isGeneric;
    private String roleName;
    private MappedSuperclass mappedSuperclass;
    private Value discriminator;
    private transient DiscriminatorType<?> discriminatorType;
    private Map<Object, String> discriminatorValues;
    private Map<String, String> subclassToSuperclass;
    private final ArrayList<Property> properties;
    private Map<Property, String> propertyDeclaringClasses;
    private int[] originalPropertyOrder;
    private Map<String, MetaAttribute> metaAttributes;
    private Class<? extends EmbeddableInstantiator> customInstantiator;
    private Constructor<?> instantiator;
    private String[] instantiatorPropertyNames;
    private volatile CompositeType type;
    private AggregateColumn aggregateColumn;
    private AggregateColumn parentAggregateColumn;
    private QualifiedName structName;
    private String[] structColumnNames;
    private transient Class<?> componentClass;
    private transient Boolean simpleRecord;
    private transient Generator builtIdentifierGenerator;
    
    public Component(final MetadataBuildingContext metadata, final PersistentClass owner) throws MappingException {
        this(metadata, owner.getTable(), owner);
    }
    
    public Component(final MetadataBuildingContext metadata, final Component component) throws MappingException {
        this(metadata, component.getTable(), component.getOwner());
    }
    
    public Component(final MetadataBuildingContext metadata, final Join join) throws MappingException {
        this(metadata, join.getTable(), join.getPersistentClass());
    }
    
    public Component(final MetadataBuildingContext metadata, final Collection collection) throws MappingException {
        this(metadata, collection.getCollectionTable(), collection.getOwner());
    }
    
    public Component(final MetadataBuildingContext metadata, final Table table, final PersistentClass owner) throws MappingException {
        super(metadata, table);
        this.properties = new ArrayList<Property>();
        this.originalPropertyOrder = ArrayHelper.EMPTY_INT_ARRAY;
        this.owner = owner;
        metadata.getMetadataCollector().registerComponent(this);
    }
    
    private Component(final Component original) {
        super(original);
        this.properties = new ArrayList<Property>();
        this.originalPropertyOrder = ArrayHelper.EMPTY_INT_ARRAY;
        this.properties.addAll(original.properties);
        this.originalPropertyOrder = (int[])((original.originalPropertyOrder == null) ? null : ((int[])original.originalPropertyOrder.clone()));
        this.propertyDeclaringClasses = original.propertyDeclaringClasses;
        this.componentClassName = original.componentClassName;
        this.componentClass = original.componentClass;
        this.embedded = original.embedded;
        this.parentProperty = original.parentProperty;
        this.owner = original.owner;
        this.dynamic = original.dynamic;
        this.isGeneric = original.isGeneric;
        this.metaAttributes = ((original.metaAttributes == null) ? null : new HashMap<String, MetaAttribute>(original.metaAttributes));
        this.isKey = original.isKey;
        this.roleName = original.roleName;
        this.discriminator = original.discriminator;
        this.discriminatorValues = original.discriminatorValues;
        this.subclassToSuperclass = original.subclassToSuperclass;
        this.customInstantiator = original.customInstantiator;
        this.type = original.type;
    }
    
    @Override
    public Component copy() {
        return new Component(this);
    }
    
    public int getPropertySpan() {
        return this.properties.size();
    }
    
    @Deprecated
    @Remove
    public Iterator<Property> getPropertyIterator() {
        return this.properties.iterator();
    }
    
    public List<Property> getProperties() {
        return this.properties;
    }
    
    public void addProperty(final Property p, final XClass declaringClass) {
        this.properties.add(p);
        if (this.isPolymorphic() && declaringClass != null) {
            if (this.propertyDeclaringClasses == null) {
                this.propertyDeclaringClasses = new HashMap<Property, String>();
            }
            this.propertyDeclaringClasses.put(p, declaringClass.getName());
        }
    }
    
    public void addProperty(final Property p) {
        this.addProperty(p, null);
    }
    
    public String getPropertyDeclaringClass(final Property p) {
        if (this.propertyDeclaringClasses != null) {
            return this.propertyDeclaringClasses.get(p);
        }
        return null;
    }
    
    @Override
    public void addColumn(final Column column) {
        throw new UnsupportedOperationException("Cant add a column to a component");
    }
    
    @Override
    public List<Selectable> getSelectables() {
        final List<Selectable> selectables = new ArrayList<Selectable>(this.properties.size() + 2);
        for (final Property property : this.properties) {
            selectables.addAll(property.getSelectables());
        }
        if (this.discriminator != null) {
            selectables.addAll(this.discriminator.getSelectables());
        }
        return Collections.unmodifiableList((List<? extends Selectable>)selectables);
    }
    
    @Override
    public List<Column> getColumns() {
        final List<Column> columns = new ArrayList<Column>(this.properties.size() + 2);
        for (final Property property : this.properties) {
            columns.addAll(property.getValue().getColumns());
        }
        if (this.discriminator != null) {
            columns.addAll(this.discriminator.getColumns());
        }
        return Collections.unmodifiableList((List<? extends Column>)columns);
    }
    
    public boolean isEmbedded() {
        return this.embedded;
    }
    
    public AggregateColumn getAggregateColumn() {
        return this.aggregateColumn;
    }
    
    public void setAggregateColumn(final AggregateColumn aggregateColumn) {
        this.notifyPropertiesAboutAggregateColumn(this.aggregateColumn = aggregateColumn, this);
    }
    
    @Override
    public int getColumnSpan() {
        return this.getSelectables().size();
    }
    
    public List<Column> getAggregatedColumns() {
        final List<Column> aggregatedColumns = new ArrayList<Column>(this.getPropertySpan());
        this.collectAggregatedColumns(aggregatedColumns, this);
        return aggregatedColumns;
    }
    
    private void collectAggregatedColumns(final List<Column> aggregatedColumns, final Component component) {
        for (final Property property : component.getProperties()) {
            final Value value = property.getValue();
            if (value instanceof Component) {
                final Component subComponent = (Component)value;
                final AggregateColumn subAggregate = subComponent.getAggregateColumn();
                if (subAggregate != null) {
                    aggregatedColumns.add(subAggregate);
                }
                else {
                    this.collectAggregatedColumns(aggregatedColumns, subComponent);
                }
            }
            else {
                aggregatedColumns.addAll(value.getColumns());
            }
        }
        if (component.isPolymorphic()) {
            aggregatedColumns.addAll(component.getDiscriminator().getColumns());
        }
    }
    
    private void notifyPropertiesAboutAggregateColumn(final AggregateColumn aggregateColumn, final Component component) {
        for (final Property property : component.getProperties()) {
            final Value value = property.getValue();
            if (value instanceof BasicValue) {
                assert ((BasicValue)value).getResolution() == null;
                ((BasicValue)value).setAggregateColumn(aggregateColumn);
            }
            else {
                if (!(value instanceof Component)) {
                    continue;
                }
                final Component subComponent = (Component)value;
                if (subComponent.getAggregateColumn() == null) {
                    subComponent.notifyPropertiesAboutAggregateColumn(aggregateColumn, subComponent);
                }
                else {
                    ((Component)value).setParentAggregateColumn(aggregateColumn);
                }
            }
        }
        if (component.isPolymorphic()) {
            ((BasicValue)component.getDiscriminator()).setAggregateColumn(aggregateColumn);
        }
    }
    
    public AggregateColumn getParentAggregateColumn() {
        return this.parentAggregateColumn;
    }
    
    public void setParentAggregateColumn(final AggregateColumn parentAggregateColumn) {
        this.parentAggregateColumn = parentAggregateColumn;
    }
    
    public QualifiedName getStructName() {
        return this.structName;
    }
    
    public void setStructName(final QualifiedName structName) {
        this.structName = structName;
    }
    
    @Override
    public void checkColumnDuplication(final Set<String> distinctColumns, final String owner) {
        if (this.aggregateColumn == null) {
            if (this.isPolymorphic()) {
                final Map<String, Set<String>> distinctColumnsByClass = new HashMap<String, Set<String>>();
                for (final Property prop : this.properties) {
                    if (prop.isUpdateable() || prop.isInsertable()) {
                        final String declaringClass = this.propertyDeclaringClasses.get(prop);
                        final Set<String> set = distinctColumnsByClass.computeIfAbsent(declaringClass, k -> new HashSet(distinctColumns));
                        prop.getValue().checkColumnDuplication(set, owner);
                    }
                }
                for (final Set<String> columns : distinctColumnsByClass.values()) {
                    distinctColumns.addAll(columns);
                }
            }
            else {
                MappingHelper.checkPropertyColumnDuplication(distinctColumns, this.getProperties(), owner);
            }
        }
        else {
            MappingHelper.checkPropertyColumnDuplication((Set<String>)new HashSet<String>(), this.getProperties(), "component '" + this.getRoleName());
            this.aggregateColumn.getValue().checkColumnDuplication(distinctColumns, owner);
        }
    }
    
    public String getComponentClassName() {
        return this.componentClassName;
    }
    
    public Class<?> getComponentClass() throws MappingException {
        Class<?> result = this.componentClass;
        if (result == null) {
            if (this.componentClassName == null) {
                return null;
            }
            try {
                final Class<Object> classForName = this.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class).classForName(this.componentClassName);
                this.componentClass = classForName;
                result = classForName;
            }
            catch (final ClassLoadingException e) {
                throw new MappingException("component class not found: " + this.componentClassName, (Throwable)e);
            }
        }
        return result;
    }
    
    public PersistentClass getOwner() {
        return this.owner;
    }
    
    public String getParentProperty() {
        return this.parentProperty;
    }
    
    public void setComponentClassName(final String componentClass) {
        this.componentClassName = componentClass;
        this.componentClass = null;
        this.simpleRecord = null;
    }
    
    public void setEmbedded(final boolean embedded) {
        this.embedded = embedded;
    }
    
    public void setOwner(final PersistentClass owner) {
        this.owner = owner;
    }
    
    public void setParentProperty(final String parentProperty) {
        this.parentProperty = parentProperty;
    }
    
    public boolean isDynamic() {
        return this.dynamic;
    }
    
    public void setDynamic(final boolean dynamic) {
        this.dynamic = dynamic;
    }
    
    private CompositeUserType<?> createCompositeUserType(final Component component) {
        final BootstrapContext bootstrapContext = this.getBuildingContext().getBootstrapContext();
        final Class<CompositeUserType<?>> customTypeClass = bootstrapContext.getClassLoaderAccess().classForName(component.getTypeName());
        return this.getBuildingContext().getBuildingOptions().isAllowExtensionsInCdi() ? bootstrapContext.getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(customTypeClass).getBeanInstance() : FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(customTypeClass);
    }
    
    @Override
    public CompositeType getType() throws MappingException {
        CompositeType localType = this.type;
        if (localType == null) {
            synchronized (this) {
                localType = this.type;
                if (localType == null) {
                    this.sortProperties(true);
                    final String typeName = this.getTypeName();
                    if (typeName == null) {
                        localType = (this.isEmbedded() ? new EmbeddedComponentType(this, this.originalPropertyOrder) : new ComponentType(this, this.originalPropertyOrder));
                    }
                    else {
                        final CompositeUserType<?> compositeUserType = this.createCompositeUserType(this);
                        localType = new UserComponentType<Object>(this, this.originalPropertyOrder, compositeUserType);
                    }
                    this.type = localType;
                }
            }
        }
        return localType;
    }
    
    @Override
    public void setTypeUsingReflection(final String className, final String propertyName) throws MappingException {
    }
    
    @Override
    public Map<String, MetaAttribute> getMetaAttributes() {
        return this.metaAttributes;
    }
    
    @Override
    public MetaAttribute getMetaAttribute(final String attributeName) {
        return (this.metaAttributes == null) ? null : this.metaAttributes.get(attributeName);
    }
    
    @Override
    public void setMetaAttributes(final Map<String, MetaAttribute> metas) {
        this.metaAttributes = metas;
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    @Override
    public boolean isSame(final SimpleValue other) {
        return other instanceof Component && this.isSame((Component)other);
    }
    
    public boolean isSame(final Component other) {
        return super.isSame(other) && Objects.equals(this.properties, other.properties) && Objects.equals(this.componentClassName, other.componentClassName) && this.embedded == other.embedded && Objects.equals(this.aggregateColumn, other.aggregateColumn) && Objects.equals(this.parentAggregateColumn, other.parentAggregateColumn) && Objects.equals(this.structName, other.structName) && Objects.equals(this.parentProperty, other.parentProperty) && Objects.equals(this.metaAttributes, other.metaAttributes);
    }
    
    @Override
    public boolean[] getColumnInsertability() {
        final boolean[] result = new boolean[this.getColumnSpan()];
        int i = 0;
        for (final Property prop : this.getProperties()) {
            i += copyFlags(prop.getValue().getColumnInsertability(), result, i, prop.isInsertable());
        }
        if (this.isPolymorphic()) {
            i += copyFlags(this.getDiscriminator().getColumnInsertability(), result, i, true);
        }
        assert i == this.getColumnSpan();
        return result;
    }
    
    private static int copyFlags(final boolean[] chunk, final boolean[] result, final int i, final boolean doCopy) {
        if (doCopy) {
            System.arraycopy(chunk, 0, result, i, chunk.length);
        }
        return chunk.length;
    }
    
    @Override
    public boolean hasAnyInsertableColumns() {
        for (final Property property : this.properties) {
            if (property.getValue().hasAnyInsertableColumns()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean[] getColumnUpdateability() {
        final boolean[] result = new boolean[this.getColumnSpan()];
        int i = 0;
        for (final Property prop : this.getProperties()) {
            i += copyFlags(prop.getValue().getColumnUpdateability(), result, i, prop.isUpdateable());
        }
        if (this.isPolymorphic()) {
            i += copyFlags(this.getDiscriminator().getColumnUpdateability(), result, i, true);
        }
        assert i == this.getColumnSpan();
        return result;
    }
    
    @Override
    public boolean hasAnyUpdatableColumns() {
        for (final Property property : this.properties) {
            if (property.getValue().hasAnyUpdatableColumns()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isKey() {
        return this.isKey;
    }
    
    public void setKey(final boolean isKey) {
        this.isKey = isKey;
    }
    
    public boolean hasPojoRepresentation() {
        return this.componentClassName != null;
    }
    
    public Property getProperty(final int index) {
        return this.properties.get(index);
    }
    
    public Property getProperty(final String propertyName) throws MappingException {
        for (final Property prop : this.properties) {
            if (prop.getName().equals(propertyName)) {
                return prop;
            }
        }
        throw new MappingException("component: " + this.componentClassName + " property not found: " + propertyName);
    }
    
    public boolean matchesAllProperties(final String... propertyNames) {
        return this.properties.size() == propertyNames.length && new HashSet(this.properties.stream().map((Function<? super Object, ?>)Property::getName).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())).containsAll(List.of(propertyNames));
    }
    
    public boolean hasProperty(final String propertyName) {
        for (final Property prop : this.properties) {
            if (prop.getName().equals(propertyName)) {
                return true;
            }
        }
        return false;
    }
    
    public String getRoleName() {
        return this.roleName;
    }
    
    public void setRoleName(final String roleName) {
        this.roleName = roleName;
    }
    
    public MappedSuperclass getMappedSuperclass() {
        return this.mappedSuperclass;
    }
    
    public void setMappedSuperclass(final MappedSuperclass mappedSuperclass) {
        this.mappedSuperclass = mappedSuperclass;
    }
    
    public Value getDiscriminator() {
        return this.discriminator;
    }
    
    public void setDiscriminator(final Value discriminator) {
        this.discriminator = discriminator;
    }
    
    public DiscriminatorType<?> getDiscriminatorType() {
        DiscriminatorType<?> type = this.discriminatorType;
        if (type == null) {
            final DiscriminatorType<?> buildDiscriminatorType = this.buildDiscriminatorType();
            this.discriminatorType = buildDiscriminatorType;
            type = buildDiscriminatorType;
        }
        return type;
    }
    
    private DiscriminatorType<?> buildDiscriminatorType() {
        return this.getBuildingContext().getMetadataCollector().resolveEmbeddableDiscriminatorType(this.getComponentClass(), () -> {
            final JavaTypeRegistry javaTypeRegistry = this.getTypeConfiguration().getJavaTypeRegistry();
            final JavaType<String> domainJavaType = javaTypeRegistry.resolveDescriptor(Class.class);
            final BasicType<?> discriminatorType = DiscriminatorHelper.getDiscriminatorType(this);
            final EmbeddableDiscriminatorConverter<String, ?> converter = EmbeddableDiscriminatorConverter.fromValueMappings(StringHelper.qualify(this.getComponentClassName(), "{discriminator}"), domainJavaType, discriminatorType, this.getDiscriminatorValues(), this.getServiceRegistry());
            return new DiscriminatorTypeImpl<Object>(discriminatorType, (DiscriminatorConverter<Object, ?>)converter);
        });
    }
    
    public boolean isPolymorphic() {
        return this.discriminator != null;
    }
    
    public Map<Object, String> getDiscriminatorValues() {
        return this.discriminatorValues;
    }
    
    public void setDiscriminatorValues(final Map<Object, String> discriminatorValues) {
        this.discriminatorValues = discriminatorValues;
    }
    
    public String getSuperclass(final String subclass) {
        return this.subclassToSuperclass.get(subclass);
    }
    
    public void setSubclassToSuperclass(final Map<String, String> subclassToSuperclass) {
        this.subclassToSuperclass = subclassToSuperclass;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.componentClassName;
    }
    
    @Override
    public Generator createGenerator(final IdentifierGeneratorFactory identifierGeneratorFactory, final Dialect dialect, final RootClass rootClass) throws MappingException {
        if (this.builtIdentifierGenerator == null) {
            this.builtIdentifierGenerator = this.buildIdentifierGenerator(identifierGeneratorFactory, dialect, rootClass);
        }
        return this.builtIdentifierGenerator;
    }
    
    private Generator buildIdentifierGenerator(final IdentifierGeneratorFactory identifierGeneratorFactory, final Dialect dialect, final RootClass rootClass) throws MappingException {
        final boolean hasCustomGenerator = !"assigned".equals(this.getIdentifierGeneratorStrategy());
        if (hasCustomGenerator) {
            return super.createGenerator(identifierGeneratorFactory, dialect, rootClass);
        }
        final Class<?> entityClass = rootClass.getMappedClass();
        Class<?> attributeDeclarer;
        if (rootClass.getIdentifierMapper() != null) {
            attributeDeclarer = this.resolveComponentClass();
        }
        else if (rootClass.getIdentifierProperty() != null) {
            attributeDeclarer = this.resolveComponentClass();
        }
        else {
            attributeDeclarer = entityClass;
        }
        final CompositeNestedGeneratedValueGenerator.GenerationContextLocator locator = new StandardGenerationContextLocator(rootClass.getEntityName());
        final CompositeNestedGeneratedValueGenerator generator = new CompositeNestedGeneratedValueGenerator(locator, this.getType());
        final List<Property> properties = this.getProperties();
        for (int i = 0; i < properties.size(); ++i) {
            final Property property = properties.get(i);
            if (property.getValue().isSimpleValue()) {
                final SimpleValue value = (SimpleValue)property.getValue();
                if (!"assigned".equals(value.getIdentifierGeneratorStrategy()) || value.getCustomIdGeneratorCreator() != null) {
                    generator.addGeneratedValuePlan(new ValueGenerationPlan(value.createGenerator(identifierGeneratorFactory, dialect, rootClass), this.getType().isMutable() ? this.injector(property, attributeDeclarer) : null, i));
                }
            }
        }
        return generator;
    }
    
    private Setter injector(final Property property, final Class<?> attributeDeclarer) {
        return property.getPropertyAccessStrategy(attributeDeclarer).buildPropertyAccess(attributeDeclarer, property.getName(), true).getSetter();
    }
    
    private Class<?> resolveComponentClass() {
        try {
            return this.getComponentClass();
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    @Internal
    public String[] getPropertyNames() {
        final String[] propertyNames = new String[this.properties.size()];
        for (int i = 0; i < this.properties.size(); ++i) {
            propertyNames[i] = this.properties.get(i).getName();
        }
        return propertyNames;
    }
    
    public void clearProperties() {
        this.properties.clear();
    }
    
    public void prepareForMappingModel() {
        this.getType();
    }
    
    @Override
    public boolean isValid(final Mapping mapping) throws MappingException {
        if (!super.isValid(mapping)) {
            return false;
        }
        if (this.instantiatorPropertyNames != null) {
            if (this.instantiatorPropertyNames.length < this.properties.size()) {
                throw new MappingException("component type [" + this.componentClassName + "] specifies " + this.instantiatorPropertyNames.length + " properties for the instantiator but has " + this.properties.size() + " properties");
            }
            final HashSet<String> assignedPropertyNames = CollectionHelper.setOfSize(this.properties.size());
            for (final String instantiatorPropertyName : this.instantiatorPropertyNames) {
                if (this.getProperty(instantiatorPropertyName) == null) {
                    throw new MappingException("could not find property [" + instantiatorPropertyName + "] defined in the @Instantiator withing component [" + this.componentClassName);
                }
                assignedPropertyNames.add(instantiatorPropertyName);
            }
            if (assignedPropertyNames.size() != this.properties.size()) {
                final ArrayList<String> missingProperties = new ArrayList<String>();
                for (final Property property : this.properties) {
                    if (!assignedPropertyNames.contains(property.getName())) {
                        missingProperties.add(property.getName());
                    }
                }
                throw new MappingException("component type [" + this.componentClassName + "] has " + this.properties.size() + " properties but the instantiator only assigns " + assignedPropertyNames.size() + " properties. missing properties: " + missingProperties);
            }
        }
        return true;
    }
    
    @Override
    public boolean isSorted() {
        return this.originalPropertyOrder != ArrayHelper.EMPTY_INT_ARRAY;
    }
    
    @Override
    public int[] sortProperties() {
        return this.sortProperties(false);
    }
    
    private int[] sortProperties(final boolean forceRetainOriginalOrder) {
        if (this.originalPropertyOrder != ArrayHelper.EMPTY_INT_ARRAY) {
            return this.originalPropertyOrder;
        }
        if (this.isSimpleRecord()) {
            return this.originalPropertyOrder = null;
        }
        int[] originalPropertyOrder;
        if (forceRetainOriginalOrder || this.isAlternateUniqueKey() || this.isEmbedded() || this.getBuildingContext() instanceof MappingDocument) {
            final Property[] originalProperties = this.properties.toArray(new Property[0]);
            this.properties.sort(Comparator.comparing((Function<? super Property, ? extends Comparable>)Property::getName));
            originalPropertyOrder = new int[originalProperties.length];
            for (int j = 0; j < originalPropertyOrder.length; ++j) {
                originalPropertyOrder[j] = this.properties.indexOf(originalProperties[j]);
            }
        }
        else {
            this.properties.sort(Comparator.comparing((Function<? super Property, ? extends Comparable>)Property::getName));
            originalPropertyOrder = null;
        }
        if (this.isKey) {
            final PrimaryKey primaryKey = this.getOwner().getTable().getPrimaryKey();
            if (primaryKey != null) {
                final List<Column> columns = primaryKey.getColumns();
                columns.clear();
                for (final Property property : this.properties) {
                    for (final Selectable selectable : property.getSelectables()) {
                        if (selectable instanceof Column) {
                            columns.add((Column)selectable);
                        }
                    }
                }
            }
        }
        return this.originalPropertyOrder = originalPropertyOrder;
    }
    
    public void setSimpleRecord(final boolean simpleRecord) {
        this.simpleRecord = simpleRecord;
    }
    
    public boolean isSimpleRecord() {
        Boolean simple = this.simpleRecord;
        if (simple == null) {
            final Class<?> componentClass = this.resolveComponentClass();
            if (this.customInstantiator != null) {
                final Boolean value = false;
                this.simpleRecord = value;
                return value;
            }
            if (componentClass == null || !ReflectHelper.isRecord(componentClass)) {
                final Boolean value2 = false;
                this.simpleRecord = value2;
                return value2;
            }
            final String[] recordComponentNames = ReflectHelper.getRecordComponentNames(componentClass);
            if (recordComponentNames.length != this.properties.size()) {
                final Boolean value3 = false;
                this.simpleRecord = value3;
                return value3;
            }
            for (int i = 0; i < recordComponentNames.length; ++i) {
                if (!recordComponentNames[i].equals(this.properties.get(i).getName())) {
                    final Boolean value4 = false;
                    this.simpleRecord = value4;
                    return value4;
                }
            }
            final Boolean value5 = true;
            this.simpleRecord = value5;
            simple = value5;
        }
        return simple;
    }
    
    public Class<? extends EmbeddableInstantiator> getCustomInstantiator() {
        return this.customInstantiator;
    }
    
    public void setCustomInstantiator(final Class<? extends EmbeddableInstantiator> customInstantiator) {
        this.customInstantiator = customInstantiator;
    }
    
    public Constructor<?> getInstantiator() {
        return this.instantiator;
    }
    
    public String[] getInstantiatorPropertyNames() {
        return this.instantiatorPropertyNames;
    }
    
    public void setInstantiator(final Constructor<?> instantiator, final String[] instantiatorPropertyNames) {
        this.instantiator = instantiator;
        this.instantiatorPropertyNames = instantiatorPropertyNames;
    }
    
    public String[] getStructColumnNames() {
        return this.structColumnNames;
    }
    
    public void setStructColumnNames(final String[] structColumnNames) {
        this.structColumnNames = structColumnNames;
    }
    
    public boolean isGeneric() {
        if (this.isGeneric == null) {
            this.isGeneric = (this.getComponentClassName() != null && this.getComponentClass().getTypeParameters().length != 0);
        }
        return this.isGeneric;
    }
    
    public void setGeneric(final boolean generic) {
        this.isGeneric = generic;
    }
    
    public static class StandardGenerationContextLocator implements CompositeNestedGeneratedValueGenerator.GenerationContextLocator
    {
        private final String entityName;
        
        public StandardGenerationContextLocator(final String entityName) {
            this.entityName = entityName;
        }
        
        @Override
        public Object locateGenerationContext(final SharedSessionContractImplementor session, final Object incomingObject) {
            return session.getEntityPersister(this.entityName, incomingObject).getIdentifier(incomingObject, session);
        }
    }
    
    public static class ValueGenerationPlan implements CompositeNestedGeneratedValueGenerator.GenerationPlan
    {
        private final Generator subgenerator;
        private final Setter injector;
        private final int propertyIndex;
        
        public ValueGenerationPlan(final Generator subgenerator, final Setter injector, final int propertyIndex) {
            this.subgenerator = subgenerator;
            this.injector = injector;
            this.propertyIndex = propertyIndex;
        }
        
        @Override
        public Setter getInjector() {
            return this.injector;
        }
        
        @Override
        public int getPropertyIndex() {
            return this.propertyIndex;
        }
        
        @Override
        public Object execute(final SharedSessionContractImplementor session, final Object incomingObject) {
            if (!this.subgenerator.generatedOnExecution(incomingObject, session)) {
                return ((BeforeExecutionGenerator)this.subgenerator).generate(session, incomingObject, null, EventType.INSERT);
            }
            throw new IdentifierGenerationException("Identity generation isn't supported for composite ids");
        }
        
        @Override
        public void registerExportables(final Database database) {
            if (this.subgenerator instanceof ExportableProducer) {
                ((ExportableProducer)this.subgenerator).registerExportables(database);
            }
        }
        
        @Override
        public void initialize(final SqlStringGenerationContext context) {
            if (this.subgenerator instanceof Configurable) {
                ((Configurable)this.subgenerator).initialize(context);
            }
        }
    }
}
