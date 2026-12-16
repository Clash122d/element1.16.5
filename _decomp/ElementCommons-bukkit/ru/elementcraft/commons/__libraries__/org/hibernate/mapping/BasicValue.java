// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.AutoApplicableConverterDescriptorBypassedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.AutoApplicableConverterDescriptor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.WrapperArrayHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.DynamicParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfigurationAware;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.UserTypeResolution;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.NamedBasicTypeResolution;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.RegistryHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.XmlJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JsonJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.InferredBasicValueResolution;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.NamedConverterResolution;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.InferredBasicValueResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.TrueFalseConverter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.InstanceBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.NumericBooleanConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BooleanJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SoftDelete;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.VersionResolution;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SoftDeleteType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TimeZoneStorageType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.function.Function;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.JpaAttributeConverterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;

public class BasicValue extends SimpleValue implements JdbcTypeIndicators, Resolvable, JpaAttributeConverterCreationContext
{
    private static final CoreMessageLogger log;
    private String explicitTypeName;
    private Map<String, String> explicitLocalTypeParams;
    private Function<TypeConfiguration, BasicJavaType> explicitJavaTypeAccess;
    private Function<TypeConfiguration, JdbcType> explicitJdbcTypeAccess;
    private Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess;
    private Function<TypeConfiguration, Type> implicitJavaTypeAccess;
    private EnumType enumerationStyle;
    private TemporalType temporalPrecision;
    private TimeZoneStorageType timeZoneStorageType;
    private boolean isSoftDelete;
    private SoftDeleteType softDeleteStrategy;
    private Type resolvedJavaType;
    private String ownerName;
    private String propertyName;
    private AggregateColumn aggregateColumn;
    private Resolution<?> resolution;
    private Integer jdbcTypeCode;
    private static int COUNTER;
    
    public BasicValue(final MetadataBuildingContext buildingContext) {
        this(buildingContext, null);
    }
    
    public BasicValue(final MetadataBuildingContext buildingContext, final Table table) {
        super(buildingContext, table);
        buildingContext.getMetadataCollector().registerValueMappingResolver(this::resolve);
    }
    
    public BasicValue(final BasicValue original) {
        super(original);
        this.explicitTypeName = original.explicitTypeName;
        this.explicitLocalTypeParams = ((original.explicitLocalTypeParams == null) ? null : new HashMap<String, String>(original.explicitLocalTypeParams));
        this.explicitJavaTypeAccess = original.explicitJavaTypeAccess;
        this.explicitJdbcTypeAccess = original.explicitJdbcTypeAccess;
        this.explicitMutabilityPlanAccess = original.explicitMutabilityPlanAccess;
        this.implicitJavaTypeAccess = original.implicitJavaTypeAccess;
        this.enumerationStyle = original.enumerationStyle;
        this.temporalPrecision = original.temporalPrecision;
        this.timeZoneStorageType = original.timeZoneStorageType;
        this.resolvedJavaType = original.resolvedJavaType;
        this.ownerName = original.ownerName;
        this.propertyName = original.propertyName;
    }
    
    @Override
    public BasicValue copy() {
        return new BasicValue(this);
    }
    
    public boolean isSoftDelete() {
        return this.isSoftDelete;
    }
    
    public SoftDeleteType getSoftDeleteStrategy() {
        return this.softDeleteStrategy;
    }
    
    public void makeSoftDelete(final SoftDeleteType strategy) {
        this.isSoftDelete = true;
        this.softDeleteStrategy = strategy;
    }
    
    @Override
    public void setTypeUsingReflection(final String className, final String propertyName) throws MappingException {
        if (this.resolution != null) {
            throw new IllegalStateException("BasicValue already resolved");
        }
        super.setTypeUsingReflection(this.ownerName = className, this.propertyName = propertyName);
    }
    
    public void setEnumerationStyle(final EnumType enumerationStyle) {
        this.enumerationStyle = enumerationStyle;
    }
    
    public EnumType getEnumerationStyle() {
        return this.enumerationStyle;
    }
    
    public TimeZoneStorageType getTimeZoneStorageType() {
        return this.timeZoneStorageType;
    }
    
    public void setTimeZoneStorageType(final TimeZoneStorageType timeZoneStorageType) {
        this.timeZoneStorageType = timeZoneStorageType;
    }
    
    @Override
    public void setJpaAttributeConverterDescriptor(final ConverterDescriptor descriptor) {
        this.setAttributeConverterDescriptor(descriptor);
        super.setJpaAttributeConverterDescriptor(descriptor);
    }
    
    public void setExplicitJavaTypeAccess(final Function<TypeConfiguration, BasicJavaType> explicitJavaTypeAccess) {
        this.explicitJavaTypeAccess = explicitJavaTypeAccess;
    }
    
    public void setExplicitJdbcTypeAccess(final Function<TypeConfiguration, JdbcType> jdbcTypeAccess) {
        this.explicitJdbcTypeAccess = jdbcTypeAccess;
    }
    
    public void setExplicitMutabilityPlanAccess(final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess) {
        this.explicitMutabilityPlanAccess = explicitMutabilityPlanAccess;
    }
    
    public void setImplicitJavaTypeAccess(final Function<TypeConfiguration, Type> implicitJavaTypeAccess) {
        this.implicitJavaTypeAccess = implicitJavaTypeAccess;
    }
    
    public Selectable getColumn() {
        if (this.getColumnSpan() == 0) {
            return null;
        }
        return this.getColumn(0);
    }
    
    public Type getResolvedJavaType() {
        return this.resolvedJavaType;
    }
    
    @Override
    public long getColumnLength() {
        final Selectable selectable = this.getColumn();
        if (selectable instanceof Column) {
            final Long length = ((Column)selectable).getLength();
            return (length == null) ? -1L : length;
        }
        return -1L;
    }
    
    @Override
    public int getColumnPrecision() {
        final Selectable selectable = this.getColumn();
        if (!(selectable instanceof Column)) {
            return -1;
        }
        final Column column = (Column)selectable;
        final Integer temporalPrecision = column.getTemporalPrecision();
        if (temporalPrecision != null) {
            return temporalPrecision;
        }
        final Integer precision = column.getPrecision();
        return (precision == null) ? -1 : precision;
    }
    
    @Override
    public int getColumnScale() {
        final Selectable selectable = this.getColumn();
        if (selectable instanceof Column) {
            final Integer scale = ((Column)selectable).getScale();
            return (scale == null) ? -1 : scale;
        }
        return -1;
    }
    
    @Override
    public void addColumn(final Column incomingColumn) {
        super.addColumn(incomingColumn);
        this.checkSelectable(incomingColumn);
    }
    
    @Override
    public void copyTypeFrom(final SimpleValue sourceValue) {
        super.copyTypeFrom(sourceValue);
        if (sourceValue instanceof BasicValue) {
            final BasicValue basicValue = (BasicValue)sourceValue;
            this.resolution = basicValue.resolution;
            this.implicitJavaTypeAccess = (Function<TypeConfiguration, Type>)(typeConfiguration -> basicValue.implicitJavaTypeAccess.apply(typeConfiguration));
        }
    }
    
    private void checkSelectable(final Selectable incomingColumn) {
        if (incomingColumn == null) {
            throw new IllegalArgumentException("Incoming column was null");
        }
        final Selectable column = this.getColumn();
        if (column == incomingColumn || column.getText().equals(incomingColumn.getText())) {
            BasicValue.log.debugf("Skipping column re-registration: %s.%s", this.getTable().getName(), column.getText());
        }
    }
    
    @Override
    public void addColumn(final Column incomingColumn, final boolean isInsertable, final boolean isUpdatable) {
        super.addColumn(incomingColumn, isInsertable, isUpdatable);
        this.checkSelectable(incomingColumn);
    }
    
    @Override
    public void addFormula(final Formula formula) {
        super.addFormula(formula);
        this.checkSelectable(formula);
    }
    
    @Override
    public ru.elementcraft.commons.__libraries__.org.hibernate.type.Type getType() throws MappingException {
        this.resolve();
        assert this.getResolution() != null;
        return this.getResolution().getLegacyResolvedBasicType();
    }
    
    public Resolution<?> getResolution() {
        return this.resolution;
    }
    
    @Override
    public boolean resolve(final MetadataBuildingContext buildingContext) {
        this.resolve();
        return true;
    }
    
    @Override
    public Resolution<?> resolve() {
        if (this.resolution != null) {
            return this.resolution;
        }
        this.resolution = this.buildResolution();
        if (this.resolution == null) {
            throw new IllegalStateException("Unable to resolve BasicValue : " + this);
        }
        final Selectable selectable = this.getColumn();
        Size size;
        if (selectable instanceof Column) {
            final Column column = (Column)selectable;
            this.resolveColumn(column, this.getDialect());
            size = column.calculateColumnSize(this.getDialect(), this.getBuildingContext().getMetadataCollector());
        }
        else {
            size = Size.nil();
        }
        this.resolution.getJdbcType().addAuxiliaryDatabaseObjects(this.resolution.getRelationalJavaType(), size, this.getBuildingContext().getMetadataCollector().getDatabase(), this);
        return this.resolution;
    }
    
    @Override
    public String getExtraCreateTableInfo() {
        return this.resolution.getJdbcType().getExtraCreateTableInfo(this.resolution.getRelationalJavaType(), this.getColumn().getText(), this.getTable().getName(), this.getBuildingContext().getMetadataCollector().getDatabase());
    }
    
    @Override
    public Dialect getDialect() {
        return this.getMetadata().getDatabase().getDialect();
    }
    
    private void resolveColumn(final Column column, final Dialect dialect) {
        if (column.getSqlTypeCode() == null) {
            column.setSqlTypeCode(this.resolution.getJdbcType().getDdlTypeCode());
        }
        if (dialect.supportsColumnCheck()) {
            final String checkCondition = this.resolution.getLegacyResolvedBasicType().getCheckCondition(column.getQuotedName(dialect), dialect);
            if (checkCondition != null) {
                column.addCheckConstraint(new CheckConstraint(checkCondition));
            }
        }
    }
    
    public AggregateColumn getAggregateColumn() {
        return this.aggregateColumn;
    }
    
    public void setAggregateColumn(final AggregateColumn aggregateColumn) {
        this.aggregateColumn = aggregateColumn;
    }
    
    public SelectablePath createSelectablePath(final String selectableName) {
        if (this.aggregateColumn != null) {
            return this.aggregateColumn.getSelectablePath().append(selectableName);
        }
        return new SelectablePath(selectableName);
    }
    
    protected Resolution<?> buildResolution() {
        final Properties typeParameters = this.getTypeParameters();
        if (typeParameters != null && Boolean.parseBoolean(typeParameters.getProperty("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.dynamic")) && typeParameters.get("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType") == null) {
            this.createParameterImpl();
        }
        if (this.explicitTypeName != null) {
            return interpretExplicitlyNamedType(this.explicitTypeName, this.explicitJavaTypeAccess, this.explicitJdbcTypeAccess, this.explicitMutabilityPlanAccess, this.getAttributeConverterDescriptor(), typeParameters, this::setTypeParameters, this, this.getBuildingContext());
        }
        if (this.isVersion()) {
            return VersionResolution.from(this.implicitJavaTypeAccess, this.timeZoneStorageType, this.getBuildingContext());
        }
        final BasicJavaType<?> explicitJavaType = this.getExplicitJavaType();
        final JavaType<?> javaType = this.determineJavaType(explicitJavaType);
        final ConverterDescriptor converterDescriptor = this.getConverterDescriptor(javaType);
        return (converterDescriptor != null) ? this.converterResolution(javaType, converterDescriptor) : this.resolution(explicitJavaType, javaType);
    }
    
    private BasicJavaType<?> getExplicitJavaType() {
        return (this.explicitJavaTypeAccess == null) ? null : this.explicitJavaTypeAccess.apply(this.getTypeConfiguration());
    }
    
    private ConverterDescriptor getConverterDescriptor(final JavaType<?> javaType) {
        final ConverterDescriptor converterDescriptor = this.getAttributeConverterDescriptor();
        if (!this.isSoftDelete()) {
            return converterDescriptor;
        }
        assert converterDescriptor != null;
        final ConverterDescriptor softDeleteConverterDescriptor = this.getSoftDeleteConverterDescriptor(converterDescriptor, javaType);
        return (this.getSoftDeleteStrategy() == SoftDeleteType.ACTIVE) ? new ReversedConverterDescriptor<Object>(softDeleteConverterDescriptor) : softDeleteConverterDescriptor;
    }
    
    private ConverterDescriptor getSoftDeleteConverterDescriptor(final ConverterDescriptor attributeConverterDescriptor, final JavaType<?> javaType) {
        final boolean conversionWasUnspecified = SoftDelete.UnspecifiedConversion.class.equals(attributeConverterDescriptor.getAttributeConverterClass());
        if (!conversionWasUnspecified) {
            return attributeConverterDescriptor;
        }
        final JdbcType jdbcType = BooleanJdbcType.INSTANCE.resolveIndicatedType(this, javaType);
        if (jdbcType.isNumber()) {
            return new InstanceBasedConverterDescriptor(NumericBooleanConverter.INSTANCE, this.getBuildingContext().getBootstrapContext().getClassmateContext());
        }
        if (jdbcType.isString()) {
            return new InstanceBasedConverterDescriptor(TrueFalseConverter.INSTANCE, this.getBuildingContext().getBootstrapContext().getClassmateContext());
        }
        return new InstanceBasedConverterDescriptor(PassThruSoftDeleteConverter.INSTANCE, this.getBuildingContext().getBootstrapContext().getClassmateContext());
    }
    
    private Resolution<?> resolution(final BasicJavaType explicitJavaType, final JavaType<?> javaType) {
        JdbcType jdbcType;
        JavaType<?> basicJavaType;
        if (this.explicitJdbcTypeAccess != null) {
            final TypeConfiguration typeConfiguration = this.getTypeConfiguration();
            jdbcType = this.explicitJdbcTypeAccess.apply(typeConfiguration);
            basicJavaType = ((javaType == null && jdbcType != null) ? jdbcType.getJdbcRecommendedJavaTypeMapping(null, null, typeConfiguration) : javaType);
        }
        else {
            jdbcType = null;
            basicJavaType = javaType;
        }
        if (basicJavaType == null) {
            throw new MappingException("Unable to determine JavaType to use : " + this);
        }
        if (basicJavaType instanceof BasicJavaType && (!basicJavaType.getJavaTypeClass().isEnum() || this.enumerationStyle == null)) {
            final TypeDefinition autoAppliedTypeDef = this.getBuildingContext().getTypeDefinitionRegistry().resolveAutoApplied((BasicJavaType)basicJavaType);
            if (autoAppliedTypeDef != null) {
                BasicValue.log.debug("BasicValue resolution matched auto-applied type-definition");
                return autoAppliedTypeDef.resolve(this.getTypeParameters(), null, this.getBuildingContext(), this);
            }
        }
        return InferredBasicValueResolver.from(explicitJavaType, jdbcType, this.resolvedJavaType, this::determineReflectedJavaType, this.explicitMutabilityPlanAccess, this, this.getTable(), this.getColumn(), this.ownerName, this.propertyName, this.getBuildingContext());
    }
    
    @Override
    public ManagedBeanRegistry getManagedBeanRegistry() {
        return this.getServiceRegistry().requireService(ManagedBeanRegistry.class);
    }
    
    private Resolution<?> converterResolution(final JavaType<?> javaType, final ConverterDescriptor attributeConverterDescriptor) {
        final NamedConverterResolution<?> converterResolution = NamedConverterResolution.from(attributeConverterDescriptor, this.explicitJavaTypeAccess, this.explicitJdbcTypeAccess, this.explicitMutabilityPlanAccess, this.resolvedJavaType, this, this, this.getBuildingContext());
        if (javaType instanceof BasicPluralJavaType && !attributeConverterDescriptor.getDomainValueResolvedType().getErasedType().isAssignableFrom(javaType.getJavaTypeClass())) {
            final BasicType registeredElementType = converterResolution.getLegacyResolvedBasicType();
            final Selectable column = this.getColumn();
            final BasicType<?> registeredType = (registeredElementType == null) ? null : ((BasicPluralJavaType)javaType).resolveType(this.getTypeConfiguration(), this.getDialect(), registeredElementType, (column instanceof ColumnTypeInformation) ? column : null, this);
            if (registeredType != null) {
                this.getTypeConfiguration().getBasicTypeRegistry().register(registeredType);
                return new InferredBasicValueResolution<Object, Object>(registeredType, registeredType.getJavaTypeDescriptor(), registeredType.getJavaTypeDescriptor(), registeredType.getJdbcType(), registeredType, null);
            }
        }
        return converterResolution;
    }
    
    private JavaType<?> determineJavaType(final JavaType<?> explicitJavaType) {
        JavaType<?> javaType = explicitJavaType;
        if (javaType == null) {
            final JavaType<?> reflectedJtd = this.determineReflectedJavaType();
            if (reflectedJtd != null) {
                javaType = reflectedJtd;
            }
        }
        return javaType;
    }
    
    private JavaType<?> determineReflectedJavaType() {
        final TypeConfiguration typeConfiguration = this.getTypeConfiguration();
        final Type impliedJavaType = this.impliedJavaType(typeConfiguration);
        if (impliedJavaType == null) {
            return null;
        }
        this.resolvedJavaType = impliedJavaType;
        return this.javaType(typeConfiguration, impliedJavaType);
    }
    
    private Type impliedJavaType(final TypeConfiguration typeConfiguration) {
        if (this.resolvedJavaType != null) {
            return this.resolvedJavaType;
        }
        if (this.implicitJavaTypeAccess != null) {
            return this.implicitJavaTypeAccess.apply(typeConfiguration);
        }
        if (this.ownerName != null && this.propertyName != null) {
            return ReflectHelper.reflectedPropertyType(this.ownerName, this.propertyName, this.getServiceRegistry().requireService(ClassLoaderService.class));
        }
        return null;
    }
    
    private JavaType<Object> javaType(final TypeConfiguration typeConfiguration, final Type impliedJavaType) {
        final JavaType<Object> javaType = typeConfiguration.getJavaTypeRegistry().findDescriptor(impliedJavaType);
        return (javaType == null) ? this.specialJavaType(typeConfiguration, impliedJavaType) : javaType;
    }
    
    private JavaType<Object> specialJavaType(final TypeConfiguration typeConfiguration, final Type impliedJavaType) {
        final JavaTypeRegistry javaTypeRegistry = typeConfiguration.getJavaTypeRegistry();
        if (this.jdbcTypeCode != null) {
            switch (this.jdbcTypeCode) {
                case 3001: {
                    final JavaType<Object> jsonJavaType = new JsonJavaType<Object>(impliedJavaType, this.mutabilityPlan(typeConfiguration, impliedJavaType), typeConfiguration);
                    javaTypeRegistry.addDescriptor(jsonJavaType);
                    return jsonJavaType;
                }
                case 2009: {
                    final JavaType<Object> xmlJavaType = new XmlJavaType<Object>(impliedJavaType, this.mutabilityPlan(typeConfiguration, impliedJavaType), typeConfiguration);
                    javaTypeRegistry.addDescriptor(xmlJavaType);
                    return xmlJavaType;
                }
            }
        }
        return javaTypeRegistry.resolveDescriptor(impliedJavaType);
    }
    
    private MutabilityPlan<Object> mutabilityPlan(final TypeConfiguration typeConfiguration, final Type impliedJavaType) {
        final MutabilityPlan<Object> explicitMutabilityPlan = this.getExplicitMutabilityPlan();
        return (explicitMutabilityPlan != null) ? explicitMutabilityPlan : RegistryHelper.INSTANCE.determineMutabilityPlan(impliedJavaType, typeConfiguration);
    }
    
    private MutabilityPlan<Object> getExplicitMutabilityPlan() {
        return (this.explicitMutabilityPlanAccess == null) ? null : this.explicitMutabilityPlanAccess.apply(this.getTypeConfiguration());
    }
    
    private static Resolution<?> interpretExplicitlyNamedType(final String name, final Function<TypeConfiguration, BasicJavaType> explicitJtdAccess, final Function<TypeConfiguration, JdbcType> explicitStdAccess, final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess, final ConverterDescriptor converterDescriptor, final Map<Object, Object> localTypeParams, final Consumer<Properties> combinedParameterConsumer, final JdbcTypeIndicators stdIndicators, final MetadataBuildingContext context) {
        final StandardServiceRegistry serviceRegistry = context.getBootstrapContext().getServiceRegistry();
        final ManagedBeanRegistry managedBeanRegistry = serviceRegistry.requireService(ManagedBeanRegistry.class);
        final TypeConfiguration typeConfiguration = context.getBootstrapContext().getTypeConfiguration();
        final JpaAttributeConverterCreationContext converterCreationContext = new JpaAttributeConverterCreationContext() {
            @Override
            public ManagedBeanRegistry getManagedBeanRegistry() {
                return managedBeanRegistry;
            }
            
            @Override
            public TypeConfiguration getTypeConfiguration() {
                return typeConfiguration;
            }
        };
        if (name.startsWith("converted::")) {
            return NamedConverterResolution.from(name, explicitJtdAccess, explicitStdAccess, explicitMutabilityPlanAccess, stdIndicators, converterCreationContext, context);
        }
        if (name.startsWith("basicType")) {
            final BasicType<Object> basicType = context.getBootstrapContext().resolveAdHocBasicType(name);
            return new NamedBasicTypeResolution<Object>(basicType.getJavaTypeDescriptor(), basicType, null, explicitMutabilityPlanAccess, context);
        }
        final BasicType<?> basicTypeByName = typeConfiguration.getBasicTypeRegistry().getRegisteredType(name);
        if (basicTypeByName != null) {
            BasicValueConverter<?, ?> valueConverter;
            JavaType<?> domainJtd;
            if (converterDescriptor != null) {
                valueConverter = converterDescriptor.createJpaAttributeConverter(converterCreationContext);
                domainJtd = valueConverter.getDomainJavaType();
            }
            else {
                valueConverter = basicTypeByName.getValueConverter();
                domainJtd = basicTypeByName.getJavaTypeDescriptor();
            }
            return new NamedBasicTypeResolution<Object>(domainJtd, basicTypeByName, valueConverter, explicitMutabilityPlanAccess, context);
        }
        final TypeDefinition typeDefinition = context.getTypeDefinitionRegistry().resolve(name);
        if (typeDefinition != null) {
            final Resolution<?> resolution = typeDefinition.resolve(localTypeParams, (explicitMutabilityPlanAccess != null) ? explicitMutabilityPlanAccess.apply(typeConfiguration) : null, context, stdIndicators);
            combinedParameterConsumer.accept(resolution.getCombinedTypeParameters());
            return resolution;
        }
        final ClassLoaderService cls = serviceRegistry.requireService(ClassLoaderService.class);
        try {
            final Class<?> typeNamedClass = cls.classForName(name);
            if (CollectionHelper.isEmpty(localTypeParams)) {
                final TypeDefinition implicitDefinition = new TypeDefinition(name, typeNamedClass, null, null);
                context.getTypeDefinitionRegistry().register(implicitDefinition);
                return implicitDefinition.resolve(localTypeParams, (explicitMutabilityPlanAccess != null) ? explicitMutabilityPlanAccess.apply(typeConfiguration) : null, context, stdIndicators);
            }
            return TypeDefinition.createLocalResolution(name, typeNamedClass, localTypeParams, context);
        }
        catch (final ClassLoadingException e) {
            BasicValue.log.debugf("Could not resolve type-name [%s] as Java type : %s", name, e);
            throw new MappingException("Could not resolve named type : " + name);
        }
    }
    
    @Override
    public EnumType getEnumeratedType() {
        return this.getEnumerationStyle();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.resolveJdbcTypeCode(this.getBuildingContext().getPreferredSqlTypeCodeForBoolean());
    }
    
    @Override
    public int getPreferredSqlTypeCodeForDuration() {
        return this.resolveJdbcTypeCode(this.getBuildingContext().getPreferredSqlTypeCodeForDuration());
    }
    
    @Override
    public int getPreferredSqlTypeCodeForUuid() {
        return this.resolveJdbcTypeCode(this.getBuildingContext().getPreferredSqlTypeCodeForUuid());
    }
    
    @Override
    public int getPreferredSqlTypeCodeForInstant() {
        return this.resolveJdbcTypeCode(this.getBuildingContext().getPreferredSqlTypeCodeForInstant());
    }
    
    @Override
    public int getPreferredSqlTypeCodeForArray() {
        return this.resolveJdbcTypeCode(this.getBuildingContext().getPreferredSqlTypeCodeForArray());
    }
    
    @Override
    public int resolveJdbcTypeCode(final int jdbcTypeCode) {
        return (this.aggregateColumn == null) ? jdbcTypeCode : this.getDialect().getAggregateSupport().aggregateComponentSqlTypeCode(this.aggregateColumn.getSqlTypeCode(this.getMetadata()), jdbcTypeCode);
    }
    
    @Override
    public TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
        return timeZoneStorageStrategy(this.timeZoneStorageType, this.getBuildingContext());
    }
    
    @Internal
    public static TimeZoneStorageStrategy timeZoneStorageStrategy(final TimeZoneStorageType timeZoneStorageType, final MetadataBuildingContext buildingContext) {
        if (timeZoneStorageType != null) {
            switch (timeZoneStorageType) {
                case COLUMN: {
                    return TimeZoneStorageStrategy.COLUMN;
                }
                case NATIVE: {
                    return TimeZoneStorageStrategy.NATIVE;
                }
                case NORMALIZE: {
                    return TimeZoneStorageStrategy.NORMALIZE;
                }
                case NORMALIZE_UTC: {
                    return TimeZoneStorageStrategy.NORMALIZE_UTC;
                }
            }
        }
        return buildingContext.getBuildingOptions().getDefaultTimeZoneStorage();
    }
    
    public void setExplicitTypeParams(final Map<String, String> explicitLocalTypeParams) {
        this.explicitLocalTypeParams = explicitLocalTypeParams;
    }
    
    public void setExplicitTypeName(final String typeName) {
        this.explicitTypeName = typeName;
    }
    
    @Override
    public void setTypeName(final String typeName) {
        Label_0109: {
            if (StringHelper.isNotEmpty(typeName)) {
                if (typeName.startsWith("converted::")) {
                    final String converterClassName = typeName.substring("converted::".length());
                    final ClassLoaderService cls = this.getServiceRegistry().requireService(ClassLoaderService.class);
                    try {
                        final Class<AttributeConverter<?, ?>> converterClass = cls.classForName(converterClassName);
                        this.setAttributeConverterDescriptor(new ClassBasedConverterDescriptor(converterClass, false, this.getBuildingContext().getBootstrapContext().getClassmateContext()));
                        return;
                    }
                    catch (final Exception e) {
                        BasicValue.log.logBadHbmAttributeConverterType(typeName, e.getMessage());
                        break Label_0109;
                    }
                }
                this.setExplicitTypeName(typeName);
            }
        }
        super.setTypeName(typeName);
    }
    
    public void setExplicitCustomType(final Class<? extends UserType<?>> explicitCustomType) {
        if (explicitCustomType != null) {
            if (this.resolution != null) {
                throw new UnsupportedOperationException("Unsupported attempt to set an explicit-custom-type when value is already resolved");
            }
            this.resolution = new UserTypeResolution<Object>(new CustomType<Object>(this.getConfiguredUserTypeBean(explicitCustomType, this.getCustomTypeProperties()), this.getTypeConfiguration()), null, this.getCustomTypeProperties());
        }
    }
    
    private Properties getCustomTypeProperties() {
        final Properties properties = new Properties();
        if (CollectionHelper.isNotEmpty(this.getTypeParameters())) {
            properties.putAll(this.getTypeParameters());
        }
        if (CollectionHelper.isNotEmpty(this.explicitLocalTypeParams)) {
            properties.putAll(this.explicitLocalTypeParams);
        }
        return properties;
    }
    
    private UserType<?> getConfiguredUserTypeBean(final Class<? extends UserType<?>> explicitCustomType, final Properties properties) {
        final UserType<?> typeInstance = this.getBuildingContext().getBuildingOptions().isAllowExtensionsInCdi() ? this.getUserTypeBean(explicitCustomType, properties).getBeanInstance() : ((UserType<?>)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(explicitCustomType));
        if (typeInstance instanceof TypeConfigurationAware) {
            ((TypeConfigurationAware)typeInstance).setTypeConfiguration(this.getTypeConfiguration());
        }
        if (typeInstance instanceof DynamicParameterizedType && Boolean.parseBoolean(properties.getProperty("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.dynamic")) && properties.get("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType") == null) {
            properties.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType", this.makeParameterImpl());
        }
        MappingHelper.injectParameters(typeInstance, properties);
        this.setTypeParameters(properties);
        return typeInstance;
    }
    
    private <T> ManagedBean<T> getUserTypeBean(final Class<T> explicitCustomType, final Properties properties) {
        final BeanInstanceProducer producer = this.getBuildingContext().getBootstrapContext().getCustomTypeProducer();
        final ManagedBeanRegistry registry = this.getServiceRegistry().requireService(ManagedBeanRegistry.class);
        if (CollectionHelper.isNotEmpty(properties)) {
            final String name = explicitCustomType.getName() + BasicValue.COUNTER++;
            return registry.getBean(name, explicitCustomType, producer);
        }
        return registry.getBean(explicitCustomType, producer);
    }
    
    public void setTemporalPrecision(final TemporalType temporalPrecision) {
        this.temporalPrecision = temporalPrecision;
    }
    
    @Override
    public TemporalType getTemporalPrecision() {
        return this.temporalPrecision;
    }
    
    @Override
    public boolean isPreferJavaTimeJdbcTypesEnabled() {
        return this.getBuildingContext().isPreferJavaTimeJdbcTypesEnabled();
    }
    
    @Override
    public boolean isPreferNativeEnumTypesEnabled() {
        return this.getBuildingContext().isPreferNativeEnumTypesEnabled();
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    @Internal
    public boolean isDisallowedWrapperArray() {
        return this.getBuildingContext().getBuildingOptions().getWrapperArrayHandling() == WrapperArrayHandling.DISALLOW && !this.isLob() && (this.explicitJavaTypeAccess == null || this.explicitJavaTypeAccess.apply(this.getTypeConfiguration()) == null) && this.isWrapperByteOrCharacterArray();
    }
    
    private boolean isWrapperByteOrCharacterArray() {
        final Class<?> javaTypeClass = this.getResolution().getDomainJavaType().getJavaTypeClass();
        return javaTypeClass == Byte[].class || javaTypeClass == Character[].class;
    }
    
    @Incubating
    public void setExplicitJdbcTypeCode(final Integer jdbcTypeCode) {
        this.jdbcTypeCode = jdbcTypeCode;
    }
    
    @Override
    public Integer getExplicitJdbcTypeCode() {
        return (this.jdbcTypeCode == null) ? this.getPreferredSqlTypeCodeForArray() : this.jdbcTypeCode;
    }
    
    static {
        log = CoreLogging.messageLogger(BasicValue.class);
    }
    
    private static class ReversedConverterDescriptor<R> implements ConverterDescriptor
    {
        private final ConverterDescriptor underlyingDescriptor;
        
        public ReversedConverterDescriptor(final ConverterDescriptor underlyingDescriptor) {
            this.underlyingDescriptor = underlyingDescriptor;
        }
        
        @Override
        public Class<? extends AttributeConverter<Boolean, R>> getAttributeConverterClass() {
            return (Class<? extends AttributeConverter<Boolean, R>>)this.getClass();
        }
        
        @Override
        public ResolvedType getDomainValueResolvedType() {
            return this.underlyingDescriptor.getDomainValueResolvedType();
        }
        
        @Override
        public ResolvedType getRelationalValueResolvedType() {
            return this.underlyingDescriptor.getRelationalValueResolvedType();
        }
        
        @Override
        public AutoApplicableConverterDescriptor getAutoApplyDescriptor() {
            return AutoApplicableConverterDescriptorBypassedImpl.INSTANCE;
        }
        
        @Override
        public JpaAttributeConverter<Boolean, R> createJpaAttributeConverter(final JpaAttributeConverterCreationContext context) {
            return new ReversedJpaAttributeConverter<R, Object>((JpaAttributeConverter<Boolean, R>)this.underlyingDescriptor.createJpaAttributeConverter(context), context.getJavaTypeRegistry().getDescriptor(ReversedJpaAttributeConverter.class));
        }
    }
    
    private static class ReversedJpaAttributeConverter<R, B extends AttributeConverter<Boolean, R>> implements JpaAttributeConverter<Boolean, R>, AttributeConverter<Boolean, R>, ManagedBean<B>
    {
        private final JpaAttributeConverter<Boolean, R> underlyingJpaConverter;
        private final JavaType<ReversedJpaAttributeConverter<R, B>> converterJavaType;
        
        public ReversedJpaAttributeConverter(final JpaAttributeConverter<Boolean, R> underlyingJpaConverter, final JavaType<ReversedJpaAttributeConverter<R, B>> converterJavaType) {
            this.underlyingJpaConverter = underlyingJpaConverter;
            this.converterJavaType = converterJavaType;
        }
        
        @Override
        public Boolean toDomainValue(final R relationalValue) {
            return !this.underlyingJpaConverter.toDomainValue(relationalValue);
        }
        
        @Override
        public R toRelationalValue(final Boolean domainValue) {
            return this.underlyingJpaConverter.toRelationalValue((domainValue != null) ? (!domainValue) : null);
        }
        
        @Override
        public Boolean convertToEntityAttribute(final R relationalValue) {
            return this.toDomainValue(relationalValue);
        }
        
        @Override
        public R convertToDatabaseColumn(final Boolean domainValue) {
            return this.toRelationalValue(domainValue);
        }
        
        @Override
        public JavaType<Boolean> getDomainJavaType() {
            return this.underlyingJpaConverter.getDomainJavaType();
        }
        
        @Override
        public JavaType<R> getRelationalJavaType() {
            return this.underlyingJpaConverter.getRelationalJavaType();
        }
        
        @Override
        public JavaType<? extends AttributeConverter<Boolean, R>> getConverterJavaType() {
            return this.converterJavaType;
        }
        
        @Override
        public ManagedBean<? extends AttributeConverter<Boolean, R>> getConverterBean() {
            return this;
        }
        
        @Override
        public Class<B> getBeanClass() {
            return (Class<B>)this.getClass();
        }
        
        @Override
        public B getBeanInstance() {
            return (B)this;
        }
    }
    
    private static class PassThruSoftDeleteConverter implements AttributeConverter<Boolean, Boolean>
    {
        private static final PassThruSoftDeleteConverter INSTANCE;
        
        @Override
        public Boolean convertToDatabaseColumn(final Boolean domainValue) {
            return domainValue;
        }
        
        @Override
        public Boolean convertToEntityAttribute(final Boolean relationalValue) {
            return relationalValue;
        }
        
        static {
            INSTANCE = new PassThruSoftDeleteConverter();
        }
    }
    
    public interface Resolution<J>
    {
        BasicType<J> getLegacyResolvedBasicType();
        
        default Properties getCombinedTypeParameters() {
            return null;
        }
        
        JdbcMapping getJdbcMapping();
        
        JavaType<J> getDomainJavaType();
        
        JavaType<?> getRelationalJavaType();
        
        JdbcType getJdbcType();
        
        BasicValueConverter<J, ?> getValueConverter();
        
        MutabilityPlan<J> getMutabilityPlan();
        
        default void updateResolution(final BasicType<?> type) {
            throw new UnsupportedOperationException();
        }
    }
}
