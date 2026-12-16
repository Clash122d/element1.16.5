// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.DynamicParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.JavaXMember;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ConvertedBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NationalizedTypeMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcTypeNameMapper;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LobTypeMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.JpaAttributeConverterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentityGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.internal.IdentifierGeneratorUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.CustomIdGeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.AnnotatedJoinColumns;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import java.util.Map;
import java.util.Properties;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public abstract class SimpleValue implements KeyValue
{
    private static final CoreMessageLogger log;
    public static final String DEFAULT_ID_GEN_STRATEGY = "assigned";
    private final MetadataBuildingContext buildingContext;
    private final MetadataImplementor metadata;
    private final List<Selectable> columns;
    private final List<Boolean> insertability;
    private final List<Boolean> updatability;
    private boolean partitionKey;
    private String typeName;
    private Properties typeParameters;
    private boolean isVersion;
    private boolean isNationalized;
    private boolean isLob;
    private Map<String, Object> identifierGeneratorParameters;
    private String identifierGeneratorStrategy;
    private String nullValue;
    private Table table;
    private String foreignKeyName;
    private String foreignKeyDefinition;
    private boolean alternateUniqueKey;
    private OnDeleteAction onDeleteAction;
    private boolean foreignKeyEnabled;
    private ConverterDescriptor attributeConverterDescriptor;
    private Type type;
    private IdentifierGeneratorCreator customIdGeneratorCreator;
    private Generator generator;
    
    public SimpleValue(final MetadataBuildingContext buildingContext) {
        this.columns = new ArrayList<Selectable>();
        this.insertability = new ArrayList<Boolean>();
        this.updatability = new ArrayList<Boolean>();
        this.identifierGeneratorStrategy = "assigned";
        this.foreignKeyEnabled = true;
        this.buildingContext = buildingContext;
        this.metadata = buildingContext.getMetadataCollector();
    }
    
    public SimpleValue(final MetadataBuildingContext buildingContext, final Table table) {
        this(buildingContext);
        this.table = table;
    }
    
    protected SimpleValue(final SimpleValue original) {
        this.columns = new ArrayList<Selectable>();
        this.insertability = new ArrayList<Boolean>();
        this.updatability = new ArrayList<Boolean>();
        this.identifierGeneratorStrategy = "assigned";
        this.foreignKeyEnabled = true;
        this.buildingContext = original.buildingContext;
        this.metadata = original.metadata;
        this.columns.addAll(original.columns);
        this.insertability.addAll(original.insertability);
        this.updatability.addAll(original.updatability);
        this.partitionKey = original.partitionKey;
        this.typeName = original.typeName;
        this.typeParameters = ((original.typeParameters == null) ? null : new Properties(original.typeParameters));
        this.isVersion = original.isVersion;
        this.isNationalized = original.isNationalized;
        this.isLob = original.isLob;
        this.identifierGeneratorParameters = original.identifierGeneratorParameters;
        this.identifierGeneratorStrategy = original.identifierGeneratorStrategy;
        this.nullValue = original.nullValue;
        this.table = original.table;
        this.foreignKeyName = original.foreignKeyName;
        this.foreignKeyDefinition = original.foreignKeyDefinition;
        this.foreignKeyEnabled = original.foreignKeyEnabled;
        this.alternateUniqueKey = original.alternateUniqueKey;
        this.onDeleteAction = original.onDeleteAction;
        this.attributeConverterDescriptor = original.attributeConverterDescriptor;
        this.type = original.type;
        this.customIdGeneratorCreator = original.customIdGeneratorCreator;
        this.generator = original.generator;
    }
    
    @Override
    public MetadataBuildingContext getBuildingContext() {
        return this.buildingContext;
    }
    
    public MetadataImplementor getMetadata() {
        return this.metadata;
    }
    
    @Override
    public ServiceRegistry getServiceRegistry() {
        return this.getMetadata().getMetadataBuildingOptions().getServiceRegistry();
    }
    
    public TypeConfiguration getTypeConfiguration() {
        return this.getBuildingContext().getBootstrapContext().getTypeConfiguration();
    }
    
    public void setOnDeleteAction(final OnDeleteAction onDeleteAction) {
        this.onDeleteAction = onDeleteAction;
    }
    
    public OnDeleteAction getOnDeleteAction() {
        return this.onDeleteAction;
    }
    
    @Deprecated(since = "6.2")
    @Override
    public boolean isCascadeDeleteEnabled() {
        return this.onDeleteAction == OnDeleteAction.CASCADE;
    }
    
    @Deprecated(since = "6.2")
    public void setCascadeDeleteEnabled(final boolean cascadeDeleteEnabled) {
        this.onDeleteAction = (cascadeDeleteEnabled ? OnDeleteAction.CASCADE : OnDeleteAction.NO_ACTION);
    }
    
    public void addColumn(final Column column) {
        this.addColumn(column, true, true);
    }
    
    public void addColumn(final Column column, final boolean isInsertable, final boolean isUpdatable) {
        this.justAddColumn(column, isInsertable, isUpdatable);
        column.setValue(this);
        column.setTypeIndex(this.columns.size() - 1);
    }
    
    public void addFormula(final Formula formula) {
        this.justAddFormula(formula);
    }
    
    protected void justAddColumn(final Column column) {
        this.justAddColumn(column, true, true);
    }
    
    protected void justAddColumn(final Column column, final boolean insertable, final boolean updatable) {
        final int index = this.columns.indexOf(column);
        if (index == -1) {
            this.columns.add(column);
            this.insertability.add(insertable);
            this.updatability.add(updatable);
        }
        else {
            if (this.insertability.get(index) != insertable) {
                throw new IllegalStateException("Same column is added more than once with different values for isInsertable");
            }
            if (this.updatability.get(index) != updatable) {
                throw new IllegalStateException("Same column is added more than once with different values for isUpdatable");
            }
        }
    }
    
    protected void justAddFormula(final Formula formula) {
        this.columns.add(formula);
        this.insertability.add(false);
        this.updatability.add(false);
    }
    
    public void sortColumns(final int[] originalOrder) {
        if (this.columns.size() > 1) {
            final Selectable[] originalColumns = this.columns.toArray(new Selectable[0]);
            final boolean[] originalInsertability = ArrayHelper.toBooleanArray(this.insertability);
            final boolean[] originalUpdatability = ArrayHelper.toBooleanArray(this.updatability);
            for (int i = 0; i < originalOrder.length; ++i) {
                final int originalIndex = originalOrder[i];
                final Selectable selectable = originalColumns[i];
                if (selectable instanceof Column) {
                    ((Column)selectable).setTypeIndex(originalIndex);
                }
                this.columns.set(originalIndex, selectable);
                this.insertability.set(originalIndex, originalInsertability[i]);
                this.updatability.set(originalIndex, originalUpdatability[i]);
            }
        }
    }
    
    @Override
    public boolean hasFormula() {
        for (final Selectable selectable : this.getSelectables()) {
            if (selectable instanceof Formula) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getColumnSpan() {
        return this.columns.size();
    }
    
    protected Selectable getColumn(final int position) {
        return this.columns.get(position);
    }
    
    @Override
    public List<Selectable> getSelectables() {
        return this.columns;
    }
    
    @Override
    public List<Column> getColumns() {
        if (this.hasFormula()) {
            throw new AssertionFailure("value involves formulas");
        }
        return (List<Column>)this.columns;
    }
    
    @Deprecated(forRemoval = true, since = "6.3")
    public Iterator<Selectable> getConstraintColumnIterator() {
        return this.getSelectables().iterator();
    }
    
    public String getTypeName() {
        return this.typeName;
    }
    
    public void setTypeName(final String typeName) {
        if (typeName != null && typeName.startsWith("converted::")) {
            final String converterClassName = typeName.substring("converted::".length());
            final ClassLoaderService cls = this.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class);
            try {
                final Class<? extends AttributeConverter<?, ?>> converterClass = cls.classForName(converterClassName);
                this.attributeConverterDescriptor = new ClassBasedConverterDescriptor(converterClass, false, ((InFlightMetadataCollector)this.getMetadata()).getBootstrapContext().getClassmateContext());
                return;
            }
            catch (final Exception e) {
                SimpleValue.log.logBadHbmAttributeConverterType(typeName, e.getMessage());
            }
        }
        this.typeName = typeName;
    }
    
    public void makeVersion() {
        this.isVersion = true;
    }
    
    public boolean isVersion() {
        return this.isVersion;
    }
    
    public void makeNationalized() {
        this.isNationalized = true;
    }
    
    public boolean isNationalized() {
        return this.isNationalized;
    }
    
    public void makeLob() {
        this.isLob = true;
    }
    
    public boolean isLob() {
        return this.isLob;
    }
    
    public void setTable(final Table table) {
        this.table = table;
    }
    
    @Override
    public void createForeignKey() throws MappingException {
    }
    
    public void createForeignKey(final PersistentClass referencedEntity, final AnnotatedJoinColumns joinColumns) throws MappingException {
    }
    
    @Override
    public ForeignKey createForeignKeyOfEntity(final String entityName) {
        if (this.isConstrained()) {
            final ForeignKey foreignKey = this.table.createForeignKey(this.getForeignKeyName(), this.getConstraintColumns(), entityName, this.getForeignKeyDefinition());
            foreignKey.setOnDeleteAction(this.onDeleteAction);
            return foreignKey;
        }
        return null;
    }
    
    @Override
    public void createUniqueKey(final MetadataBuildingContext context) {
        if (this.hasFormula()) {
            throw new MappingException("unique key constraint involves formulas");
        }
        this.getTable().createUniqueKey(this.getConstraintColumns(), context);
    }
    
    @Internal
    public void setCustomIdGeneratorCreator(final IdentifierGeneratorCreator customIdGeneratorCreator) {
        this.customIdGeneratorCreator = customIdGeneratorCreator;
    }
    
    @Internal
    public IdentifierGeneratorCreator getCustomIdGeneratorCreator() {
        return this.customIdGeneratorCreator;
    }
    
    @Override
    public Generator createGenerator(final IdentifierGeneratorFactory identifierGeneratorFactory, final Dialect dialect, final RootClass rootClass) throws MappingException {
        if (this.generator == null) {
            if (this.customIdGeneratorCreator != null) {
                this.generator = this.customIdGeneratorCreator.createGenerator(new IdGeneratorCreationContext(identifierGeneratorFactory, null, null, rootClass));
            }
            else {
                this.generator = IdentifierGeneratorUtil.createLegacyIdentifierGenerator(this, identifierGeneratorFactory, dialect, null, null, rootClass);
                if (this.generator instanceof IdentityGenerator) {
                    this.setColumnToIdentity();
                }
            }
        }
        return this.generator;
    }
    
    private void setColumnToIdentity() {
        if (this.getColumnSpan() != 1) {
            throw new MappingException("Identity generation requires exactly one column");
        }
        final Selectable column = this.getColumn(0);
        if (column instanceof Column) {
            ((Column)column).setIdentity(true);
            return;
        }
        throw new MappingException("Identity generation requires a column");
    }
    
    @Override
    public boolean isUpdateable() {
        return true;
    }
    
    @Override
    public FetchMode getFetchMode() {
        return FetchMode.SELECT;
    }
    
    @Override
    public Table getTable() {
        return this.table;
    }
    
    public String getIdentifierGeneratorStrategy() {
        return this.identifierGeneratorStrategy;
    }
    
    public void setIdentifierGeneratorStrategy(final String identifierGeneratorStrategy) {
        this.identifierGeneratorStrategy = identifierGeneratorStrategy;
    }
    
    public Map<String, Object> getIdentifierGeneratorParameters() {
        return this.identifierGeneratorParameters;
    }
    
    public void setIdentifierGeneratorParameters(final Map<String, Object> identifierGeneratorParameters) {
        this.identifierGeneratorParameters = identifierGeneratorParameters;
    }
    
    @Deprecated
    @Remove
    public Properties getIdentifierGeneratorProperties() {
        final Properties properties = new Properties();
        properties.putAll(this.identifierGeneratorParameters);
        return properties;
    }
    
    @Deprecated
    @Remove
    public void setIdentifierGeneratorProperties(final Properties identifierGeneratorProperties) {
        this.identifierGeneratorParameters = new HashMap<String, Object>();
        identifierGeneratorProperties.forEach((key, value) -> {
            if (key instanceof String) {
                this.identifierGeneratorParameters.put((String)key, value);
            }
        });
    }
    
    @Deprecated
    @Remove
    public void setIdentifierGeneratorProperties(final Map<String, Object> identifierGeneratorProperties) {
        this.identifierGeneratorParameters = identifierGeneratorProperties;
    }
    
    @Override
    public String getNullValue() {
        return this.nullValue;
    }
    
    public void setNullValue(final String nullValue) {
        this.nullValue = nullValue;
    }
    
    public String getForeignKeyName() {
        return this.foreignKeyName;
    }
    
    public void setForeignKeyName(final String foreignKeyName) {
        if ("none".equals(foreignKeyName)) {
            this.foreignKeyEnabled = false;
        }
        this.foreignKeyName = foreignKeyName;
    }
    
    public boolean isForeignKeyEnabled() {
        return this.foreignKeyEnabled;
    }
    
    public void disableForeignKey() {
        this.foreignKeyEnabled = false;
    }
    
    public boolean isConstrained() {
        return this.isForeignKeyEnabled() && !this.hasFormula();
    }
    
    public String getForeignKeyDefinition() {
        return this.foreignKeyDefinition;
    }
    
    public void setForeignKeyDefinition(final String foreignKeyDefinition) {
        this.foreignKeyDefinition = foreignKeyDefinition;
    }
    
    @Override
    public boolean isAlternateUniqueKey() {
        return this.alternateUniqueKey;
    }
    
    public void setAlternateUniqueKey(final boolean unique) {
        this.alternateUniqueKey = unique;
    }
    
    @Override
    public boolean isNullable() {
        for (final Selectable selectable : this.getSelectables()) {
            if (selectable instanceof Formula) {
                return true;
            }
            if (!((Column)selectable).isNullable()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isSimpleValue() {
        return true;
    }
    
    @Override
    public boolean isValid(final Mapping mapping) throws MappingException {
        return this.getColumnSpan() == this.getType().getColumnSpan(mapping);
    }
    
    protected void setAttributeConverterDescriptor(final ConverterDescriptor descriptor) {
        this.attributeConverterDescriptor = descriptor;
    }
    
    protected ConverterDescriptor getAttributeConverterDescriptor() {
        return this.attributeConverterDescriptor;
    }
    
    @Override
    public void setTypeUsingReflection(final String className, final String propertyName) throws MappingException {
        if (this.typeName != null) {
            return;
        }
        if (this.type != null) {
            return;
        }
        if (this.attributeConverterDescriptor != null) {
            this.type = this.buildAttributeConverterTypeAdapter();
            return;
        }
        if (className == null) {
            throw new MappingException("Attribute types for a dynamic entity must be explicitly specified: " + propertyName);
        }
        this.typeName = this.getClass(className, propertyName).getName();
    }
    
    private Class<?> getClass(final String className, final String propertyName) {
        return ReflectHelper.reflectedPropertyClass(className, propertyName, this.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class));
    }
    
    private Type buildAttributeConverterTypeAdapter() {
        return this.buildAttributeConverterTypeAdapter(this.attributeConverterDescriptor.createJpaAttributeConverter(new JpaAttributeConverterCreationContext() {
            @Override
            public ManagedBeanRegistry getManagedBeanRegistry() {
                return SimpleValue.this.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ManagedBeanRegistry.class);
            }
            
            @Override
            public TypeConfiguration getTypeConfiguration() {
                return SimpleValue.this.getMetadata().getTypeConfiguration();
            }
        }));
    }
    
    private <T> Type buildAttributeConverterTypeAdapter(final JpaAttributeConverter<T, ?> jpaAttributeConverter) {
        final JavaType<T> domainJavaType = jpaAttributeConverter.getDomainJavaType();
        final JavaType<?> relationalJavaType = jpaAttributeConverter.getRelationalJavaType();
        final JdbcType recommendedJdbcType = relationalJavaType.getRecommendedJdbcType(new JdbcTypeIndicators() {
            @Override
            public TypeConfiguration getTypeConfiguration() {
                return SimpleValue.this.metadata.getTypeConfiguration();
            }
            
            @Override
            public TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
                return SimpleValue.this.buildingContext.getBuildingOptions().getDefaultTimeZoneStorage();
            }
            
            @Override
            public Dialect getDialect() {
                return SimpleValue.this.buildingContext.getMetadataCollector().getDatabase().getDialect();
            }
        });
        int jdbcTypeCode = recommendedJdbcType.getDdlTypeCode();
        if (this.isLob()) {
            if (LobTypeMappings.isMappedToKnownLobCode(jdbcTypeCode)) {
                jdbcTypeCode = LobTypeMappings.getLobCodeTypeMapping(jdbcTypeCode);
            }
            else {
                if (!Serializable.class.isAssignableFrom(domainJavaType.getJavaTypeClass())) {
                    throw new IllegalArgumentException(String.format(Locale.ROOT, "JDBC type-code [%s (%s)] not known to have a corresponding LOB equivalent, and Java type is not Serializable (to use BLOB)", jdbcTypeCode, JdbcTypeNameMapper.getTypeName(jdbcTypeCode)));
                }
                jdbcTypeCode = 2004;
            }
        }
        if (this.isNationalized()) {
            jdbcTypeCode = NationalizedTypeMappings.toNationalizedTypeCode(jdbcTypeCode);
        }
        return new ConvertedBasicTypeImpl<Object>("converted::" + jpaAttributeConverter.getConverterJavaType().getTypeName(), String.format("BasicType adapter for AttributeConverter<%s,%s>", domainJavaType.getTypeName(), relationalJavaType.getTypeName()), this.metadata.getTypeConfiguration().getJdbcTypeRegistry().getDescriptor(jdbcTypeCode), (BasicValueConverter<?, ?>)jpaAttributeConverter);
    }
    
    public boolean isTypeSpecified() {
        return this.typeName != null;
    }
    
    public void setTypeParameters(final Properties parameterMap) {
        this.typeParameters = parameterMap;
    }
    
    public void setTypeParameters(final Map<String, ?> parameters) {
        if (parameters != null) {
            final Properties properties = new Properties();
            properties.putAll(parameters);
            this.setTypeParameters(properties);
        }
    }
    
    public Properties getTypeParameters() {
        return this.typeParameters;
    }
    
    public void copyTypeFrom(final SimpleValue sourceValue) {
        this.setTypeName(sourceValue.getTypeName());
        this.setTypeParameters(sourceValue.getTypeParameters());
        this.type = sourceValue.type;
        this.attributeConverterDescriptor = sourceValue.attributeConverterDescriptor;
    }
    
    @Override
    public boolean isSame(final Value other) {
        return this == other || (other instanceof SimpleValue && this.isSame((SimpleValue)other));
    }
    
    protected static boolean isSame(final Value v1, final Value v2) {
        return v1 == v2 || (v1 != null && v2 != null && v1.isSame(v2));
    }
    
    public boolean isSame(final SimpleValue other) {
        return Objects.equals(this.columns, other.columns) && Objects.equals(this.typeName, other.typeName) && Objects.equals(this.typeParameters, other.typeParameters) && Objects.equals(this.table, other.table) && Objects.equals(this.foreignKeyName, other.foreignKeyName) && Objects.equals(this.foreignKeyDefinition, other.foreignKeyDefinition);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.columns;
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    @Override
    public boolean[] getColumnInsertability() {
        return extractBooleansFromList(this.insertability);
    }
    
    @Override
    public boolean hasAnyInsertableColumns() {
        for (int i = 0; i < this.insertability.size(); ++i) {
            if (this.insertability.get(i)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean[] getColumnUpdateability() {
        return extractBooleansFromList(this.updatability);
    }
    
    @Override
    public boolean hasAnyUpdatableColumns() {
        for (int i = 0; i < this.updatability.size(); ++i) {
            if (this.updatability.get(i)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isColumnInsertable(final int index) {
        return this.insertability.size() > 0 && this.insertability.get(index);
    }
    
    @Override
    public boolean isColumnUpdateable(final int index) {
        return this.updatability.size() > 0 && this.updatability.get(index);
    }
    
    public boolean isPartitionKey() {
        return this.partitionKey;
    }
    
    public void setPartitionKey(final boolean partitionColumn) {
        this.partitionKey = partitionColumn;
    }
    
    private static boolean[] extractBooleansFromList(final List<Boolean> list) {
        final boolean[] array = new boolean[list.size()];
        int i = 0;
        for (final Boolean value : list) {
            array[i++] = value;
        }
        return array;
    }
    
    public ConverterDescriptor getJpaAttributeConverterDescriptor() {
        return this.attributeConverterDescriptor;
    }
    
    public void setJpaAttributeConverterDescriptor(final ConverterDescriptor descriptor) {
        this.attributeConverterDescriptor = descriptor;
    }
    
    protected void createParameterImpl() {
        try {
            final String[] columnNames = new String[this.columns.size()];
            final Long[] columnLengths = new Long[this.columns.size()];
            for (int i = 0; i < this.columns.size(); ++i) {
                final Selectable selectable = this.columns.get(i);
                if (selectable instanceof Column) {
                    final Column column = (Column)selectable;
                    columnNames[i] = column.getName();
                    columnLengths[i] = column.getLength();
                }
            }
            final XProperty xProperty = (XProperty)this.typeParameters.get("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.xproperty");
            final Annotation[] annotations = (xProperty == null) ? new Annotation[0] : xProperty.getAnnotations();
            final ClassLoaderService classLoaderService = this.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class);
            this.typeParameters.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType", new ParameterTypeImpl(classLoaderService.classForTypeName(this.typeParameters.getProperty("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.returnedClass")), (xProperty instanceof JavaXMember) ? ((JavaXMember)xProperty).getJavaType() : null, annotations, this.table.getCatalog(), this.table.getSchema(), this.table.getName(), Boolean.parseBoolean(this.typeParameters.getProperty("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.primaryKey")), columnNames, columnLengths));
        }
        catch (final ClassLoadingException e) {
            throw new MappingException("Could not create DynamicParameterizedType for type: " + this.typeName, (Throwable)e);
        }
    }
    
    public DynamicParameterizedType.ParameterType makeParameterImpl() {
        try {
            final String[] columnNames = new String[this.columns.size()];
            final Long[] columnLengths = new Long[this.columns.size()];
            for (int i = 0; i < this.columns.size(); ++i) {
                final Selectable selectable = this.columns.get(i);
                if (selectable instanceof Column) {
                    final Column column = (Column)selectable;
                    columnNames[i] = column.getName();
                    columnLengths[i] = column.getLength();
                }
            }
            final XProperty xProperty = (XProperty)this.typeParameters.get("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.xproperty");
            final Annotation[] annotations = (xProperty == null) ? new Annotation[0] : xProperty.getAnnotations();
            final ClassLoaderService classLoaderService = this.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class);
            return new ParameterTypeImpl(classLoaderService.classForTypeName(this.typeParameters.getProperty("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.returnedClass")), (xProperty instanceof JavaXMember) ? ((JavaXMember)xProperty).getJavaType() : null, annotations, this.table.getCatalog(), this.table.getSchema(), this.table.getName(), Boolean.parseBoolean(this.typeParameters.getProperty("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.primaryKey")), columnNames, columnLengths);
        }
        catch (final ClassLoadingException e) {
            throw new MappingException("Could not create DynamicParameterizedType for type: " + this.typeName, (Throwable)e);
        }
    }
    
    static {
        log = CoreLogging.messageLogger(SimpleValue.class);
    }
    
    private static final class ParameterTypeImpl implements DynamicParameterizedType.ParameterType
    {
        private final Class<?> returnedClass;
        private final java.lang.reflect.Type returnedJavaType;
        private final Annotation[] annotationsMethod;
        private final String catalog;
        private final String schema;
        private final String table;
        private final boolean primaryKey;
        private final String[] columns;
        private final Long[] columnLengths;
        
        private ParameterTypeImpl(final Class<?> returnedClass, final java.lang.reflect.Type returnedJavaType, final Annotation[] annotationsMethod, final String catalog, final String schema, final String table, final boolean primaryKey, final String[] columns, final Long[] columnLengths) {
            this.returnedClass = returnedClass;
            this.returnedJavaType = ((returnedJavaType != null) ? returnedJavaType : returnedClass);
            this.annotationsMethod = annotationsMethod;
            this.catalog = catalog;
            this.schema = schema;
            this.table = table;
            this.primaryKey = primaryKey;
            this.columns = columns;
            this.columnLengths = columnLengths;
        }
        
        @Override
        public Class<?> getReturnedClass() {
            return this.returnedClass;
        }
        
        @Override
        public java.lang.reflect.Type getReturnedJavaType() {
            return this.returnedJavaType;
        }
        
        @Override
        public Annotation[] getAnnotationsMethod() {
            return this.annotationsMethod;
        }
        
        @Override
        public String getCatalog() {
            return this.catalog;
        }
        
        @Override
        public String getSchema() {
            return this.schema;
        }
        
        @Override
        public String getTable() {
            return this.table;
        }
        
        @Override
        public boolean isPrimaryKey() {
            return this.primaryKey;
        }
        
        @Override
        public String[] getColumns() {
            return this.columns;
        }
        
        @Override
        public Long[] getColumnLengths() {
            return this.columnLengths;
        }
    }
    
    private class IdGeneratorCreationContext implements CustomIdGeneratorCreationContext
    {
        private final IdentifierGeneratorFactory identifierGeneratorFactory;
        private final String defaultCatalog;
        private final String defaultSchema;
        private final RootClass rootClass;
        
        public IdGeneratorCreationContext(final IdentifierGeneratorFactory identifierGeneratorFactory, final String defaultCatalog, final String defaultSchema, final RootClass rootClass) {
            this.identifierGeneratorFactory = identifierGeneratorFactory;
            this.defaultCatalog = defaultCatalog;
            this.defaultSchema = defaultSchema;
            this.rootClass = rootClass;
        }
        
        @Override
        public IdentifierGeneratorFactory getIdentifierGeneratorFactory() {
            return this.identifierGeneratorFactory;
        }
        
        @Override
        public Database getDatabase() {
            return SimpleValue.this.buildingContext.getMetadataCollector().getDatabase();
        }
        
        @Override
        public ServiceRegistry getServiceRegistry() {
            return SimpleValue.this.buildingContext.getBootstrapContext().getServiceRegistry();
        }
        
        @Override
        public String getDefaultCatalog() {
            return this.defaultCatalog;
        }
        
        @Override
        public String getDefaultSchema() {
            return this.defaultSchema;
        }
        
        @Override
        public RootClass getRootClass() {
            return this.rootClass;
        }
        
        @Override
        public PersistentClass getPersistentClass() {
            return this.rootClass;
        }
        
        @Override
        public Property getProperty() {
            return this.rootClass.getIdentifierProperty();
        }
    }
}
