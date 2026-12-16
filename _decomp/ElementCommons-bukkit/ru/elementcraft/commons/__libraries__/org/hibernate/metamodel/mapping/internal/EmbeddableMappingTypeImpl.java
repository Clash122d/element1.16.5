// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.EmbeddableResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeConstructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import java.util.Collection;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.CompositeTypeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DependantValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;

public class EmbeddableMappingTypeImpl extends AbstractEmbeddableMapping implements SelectableMappings
{
    private final JavaType<?> embeddableJtd;
    private final EmbeddableRepresentationStrategy representationStrategy;
    private final EmbeddableValuedModelPart valueMapping;
    private final EmbeddableDiscriminatorMapping discriminatorMapping;
    private final Map<String, ConcreteEmbeddableTypeImpl> concreteEmbeddableBySubclass;
    private final Map<Object, ConcreteEmbeddableTypeImpl> concreteEmbeddableByDiscriminator;
    private final boolean createEmptyCompositesEnabled;
    private final SelectableMapping aggregateMapping;
    private final boolean aggregateMappingRequiresColumnWriter;
    private final boolean preferSelectAggregateMapping;
    private final boolean preferBindAggregateMapping;
    
    public static EmbeddableMappingTypeImpl from(final Component bootDescriptor, final CompositeType compositeType, final boolean[] insertability, final boolean[] updateability, final Function<EmbeddableMappingType, EmbeddableValuedModelPart> embeddedPartBuilder, final MappingModelCreationProcess creationProcess) {
        return from(bootDescriptor, compositeType, null, null, null, null, 0, insertability, updateability, embeddedPartBuilder, creationProcess);
    }
    
    public static EmbeddableMappingTypeImpl from(final Component bootDescriptor, final CompositeType compositeType, final String rootTableExpression, final String[] rootTableKeyColumnNames, final Property componentProperty, final DependantValue dependantValue, final int dependantColumnIndex, final boolean[] insertability, final boolean[] updateability, final Function<EmbeddableMappingType, EmbeddableValuedModelPart> embeddedPartBuilder, final MappingModelCreationProcess creationProcess) {
        final RuntimeModelCreationContext creationContext = creationProcess.getCreationContext();
        final EmbeddableMappingTypeImpl mappingType = new EmbeddableMappingTypeImpl(bootDescriptor, componentProperty, embeddedPartBuilder, creationContext);
        if (compositeType instanceof CompositeTypeImplementor) {
            ((CompositeTypeImplementor)compositeType).injectMappingModelPart(mappingType.getEmbeddedValueMapping(), creationProcess);
        }
        creationProcess.registerInitializationCallback("EmbeddableMappingType(" + mappingType.getNavigableRole().getFullPath() + ")#finishInitialization", () -> mappingType.finishInitialization(bootDescriptor, compositeType, rootTableExpression, rootTableKeyColumnNames, dependantValue, dependantColumnIndex, insertability, updateability, creationProcess));
        return mappingType;
    }
    
    private EmbeddableMappingTypeImpl(final Component bootDescriptor, final Property componentProperty, final Function<EmbeddableMappingType, EmbeddableValuedModelPart> embeddedPartBuilder, final RuntimeModelCreationContext creationContext) {
        super(new MutableAttributeMappingList(5));
        this.representationStrategy = creationContext.getBootstrapContext().getRepresentationStrategySelector().resolveStrategy(bootDescriptor, () -> this, creationContext);
        this.embeddableJtd = this.representationStrategy.getMappedJavaType();
        this.valueMapping = embeddedPartBuilder.apply(this);
        this.discriminatorMapping = this.generateDiscriminatorMapping(bootDescriptor, creationContext);
        if (bootDescriptor.isPolymorphic()) {
            this.concreteEmbeddableByDiscriminator = new HashMap<Object, ConcreteEmbeddableTypeImpl>();
            this.concreteEmbeddableBySubclass = new HashMap<String, ConcreteEmbeddableTypeImpl>();
            int subclassId = 0;
            final Set<Map.Entry<Object, String>> entries = new TreeSet<Map.Entry<Object, String>>((Comparator<? super Map.Entry<Object, String>>)Map.Entry.comparingByValue());
            entries.addAll(bootDescriptor.getDiscriminatorValues().entrySet());
            for (final Map.Entry<Object, String> discriminatorEntry : entries) {
                final ConcreteEmbeddableTypeImpl concreteEmbeddableType = new ConcreteEmbeddableTypeImpl(this.representationStrategy.getInstantiatorForDiscriminator(discriminatorEntry.getKey()), discriminatorEntry.getKey(), subclassId++);
                this.concreteEmbeddableByDiscriminator.put(discriminatorEntry.getKey(), concreteEmbeddableType);
                this.concreteEmbeddableBySubclass.put(discriminatorEntry.getValue(), concreteEmbeddableType);
            }
        }
        else {
            this.concreteEmbeddableByDiscriminator = null;
            this.concreteEmbeddableBySubclass = null;
        }
        this.createEmptyCompositesEnabled = ConfigurationHelper.getBoolean("hibernate.create_empty_composites.enabled", creationContext.getServiceRegistry().requireService(ConfigurationService.class).getSettings());
        final AggregateColumn aggregateColumn = bootDescriptor.getAggregateColumn();
        if (aggregateColumn != null) {
            final Dialect dialect = creationContext.getDialect();
            boolean insertable;
            boolean updatable;
            if (componentProperty == null) {
                insertable = true;
                updatable = true;
            }
            else {
                insertable = componentProperty.isInsertable();
                updatable = componentProperty.isUpdateable();
            }
            this.aggregateMapping = SelectableMappingImpl.from(bootDescriptor.getOwner().getTable().getQualifiedName(creationContext.getSqlStringGenerationContext()), aggregateColumn, (bootDescriptor.getParentAggregateColumn() != null) ? bootDescriptor.getParentAggregateColumn().getSelectablePath() : null, this.resolveJdbcMapping(bootDescriptor, creationContext), creationContext.getTypeConfiguration(), insertable, updatable, false, dialect, null, creationContext);
            final AggregateSupport aggregateSupport = dialect.getAggregateSupport();
            final int sqlTypeCode = aggregateColumn.getSqlTypeCode();
            this.aggregateMappingRequiresColumnWriter = aggregateSupport.requiresAggregateCustomWriteExpressionRenderer(sqlTypeCode);
            this.preferSelectAggregateMapping = aggregateSupport.preferSelectAggregateMapping(sqlTypeCode);
            this.preferBindAggregateMapping = aggregateSupport.preferBindAggregateMapping(sqlTypeCode);
        }
        else {
            this.aggregateMapping = null;
            this.aggregateMappingRequiresColumnWriter = false;
            this.preferSelectAggregateMapping = false;
            this.preferBindAggregateMapping = false;
        }
    }
    
    private JdbcMapping resolveJdbcMapping(final Component bootDescriptor, final RuntimeModelCreationContext creationContext) {
        final TypeConfiguration typeConfiguration = creationContext.getTypeConfiguration();
        final BasicTypeRegistry basicTypeRegistry = typeConfiguration.getBasicTypeRegistry();
        final Column aggregateColumn = bootDescriptor.getAggregateColumn();
        Integer aggregateSqlTypeCode = aggregateColumn.getSqlTypeCode();
        boolean isArray = false;
        String structTypeName = null;
        switch (aggregateSqlTypeCode) {
            case 2002: {
                structTypeName = aggregateColumn.getSqlType(creationContext.getMetadata());
                break;
            }
            case 3016:
            case 3017: {
                isArray = true;
                aggregateSqlTypeCode = 2002;
                structTypeName = bootDescriptor.getStructName().render();
                if (structTypeName == null) {
                    final String arrayTypeName = aggregateColumn.getSqlType(creationContext.getMetadata());
                    if (arrayTypeName.endsWith(" array")) {
                        structTypeName = arrayTypeName.substring(0, arrayTypeName.length() - " array".length());
                    }
                    break;
                }
                break;
            }
            case 3018: {
                isArray = true;
                aggregateSqlTypeCode = 3001;
                break;
            }
            case 3019: {
                isArray = true;
                aggregateSqlTypeCode = 2009;
                break;
            }
        }
        final JdbcTypeRegistry jdbcTypeRegistry = typeConfiguration.getJdbcTypeRegistry();
        final AggregateJdbcType aggregateJdbcType = jdbcTypeRegistry.resolveAggregateDescriptor(aggregateSqlTypeCode, structTypeName, this, creationContext);
        final BasicType<?> basicType = basicTypeRegistry.resolve(this.getMappedJavaType(), aggregateJdbcType);
        if (bootDescriptor.getStructName() != null) {
            basicTypeRegistry.register(basicType, bootDescriptor.getStructName().render());
            basicTypeRegistry.register(basicType, this.getMappedJavaType().getJavaTypeClass().getName());
        }
        final BasicValue basicValue = (BasicValue)aggregateColumn.getValue();
        BasicType<?> resolvedJdbcMapping;
        if (isArray) {
            final JdbcTypeConstructor arrayConstructor = jdbcTypeRegistry.getConstructor(2003);
            if (arrayConstructor == null) {
                throw new IllegalArgumentException("No JdbcTypeConstructor registered for SqlTypes.ARRAY");
            }
            final BasicType<?> arrayType = ((BasicPluralJavaType)basicValue.getResolution().getDomainJavaType()).resolveType(typeConfiguration, creationContext.getDialect(), basicType, aggregateColumn, typeConfiguration.getCurrentBaseSqlTypeIndicators());
            basicTypeRegistry.register(arrayType);
            resolvedJdbcMapping = arrayType;
        }
        else {
            resolvedJdbcMapping = basicType;
        }
        basicValue.getResolution().updateResolution(resolvedJdbcMapping);
        return resolvedJdbcMapping;
    }
    
    public EmbeddableMappingTypeImpl(final EmbeddedAttributeMapping valueMapping, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final EmbeddableMappingType inverseMappingType, final MappingModelCreationProcess creationProcess) {
        super(new MutableAttributeMappingList(5));
        this.embeddableJtd = inverseMappingType.getJavaType();
        this.representationStrategy = inverseMappingType.getRepresentationStrategy();
        this.valueMapping = valueMapping;
        this.discriminatorMapping = null;
        this.concreteEmbeddableBySubclass = null;
        this.concreteEmbeddableByDiscriminator = null;
        this.createEmptyCompositesEnabled = inverseMappingType.isCreateEmptyCompositesEnabled();
        this.aggregateMapping = null;
        this.aggregateMappingRequiresColumnWriter = false;
        this.preferSelectAggregateMapping = false;
        this.preferBindAggregateMapping = false;
        this.selectableMappings = selectableMappings;
        creationProcess.registerInitializationCallback("EmbeddableMappingType(" + inverseMappingType.getNavigableRole().getFullPath() + ".{inverse})#finishInitialization", () -> this.inverseInitializeCallback(declaringTableGroupProducer, selectableMappings, inverseMappingType, creationProcess, this, this.attributeMappings));
    }
    
    @Override
    public EmbeddableMappingType createInverseMappingType(final EmbeddedAttributeMapping valueMapping, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final MappingModelCreationProcess creationProcess) {
        return new EmbeddableMappingTypeImpl(valueMapping, declaringTableGroupProducer, selectableMappings, this, creationProcess);
    }
    
    private boolean finishInitialization(final Component bootDescriptor, final CompositeType compositeType, final String rootTableExpression, final String[] rootTableKeyColumnNames, final DependantValue dependantValue, final int dependantColumnIndex, final boolean[] insertability, final boolean[] updateability, final MappingModelCreationProcess creationProcess) {
        final TypeConfiguration typeConfiguration = creationProcess.getCreationContext().getTypeConfiguration();
        final JdbcServices jdbcServices = creationProcess.getCreationContext().getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final Dialect dialect = jdbcEnvironment.getDialect();
        final String baseTableExpression = this.valueMapping.getContainingTableExpression();
        final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type[] subtypes = compositeType.getSubtypes();
        int attributeIndex = 0;
        int columnPosition = 0;
        this.attributeMappings.clear();
        for (Property bootPropertyDescriptor : bootDescriptor.getProperties()) {
            final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type subtype = subtypes[attributeIndex];
            final Value value = bootPropertyDescriptor.getValue();
            AttributeMapping attributeMapping;
            if (subtype instanceof BasicType) {
                final BasicValue basicValue = (BasicValue)value;
                final Selectable selectable = (dependantValue != null) ? dependantValue.getColumns().get(dependantColumnIndex + columnPosition) : basicValue.getColumn();
                String columnExpression;
                String containingTableExpression;
                if (rootTableKeyColumnNames == null) {
                    if (selectable.isFormula()) {
                        columnExpression = selectable.getTemplate(dialect, creationProcess.getCreationContext().getTypeConfiguration(), creationProcess.getSqmFunctionRegistry());
                    }
                    else {
                        columnExpression = selectable.getText(dialect);
                    }
                    if (selectable instanceof Column) {
                        final Column column = (Column)selectable;
                        containingTableExpression = MappingModelCreationHelper.getTableIdentifierExpression(column.getValue().getTable(), creationProcess);
                    }
                    else {
                        containingTableExpression = baseTableExpression;
                    }
                }
                else {
                    containingTableExpression = rootTableExpression;
                    columnExpression = rootTableKeyColumnNames[columnPosition];
                }
                final NavigableRole role = this.valueMapping.getNavigableRole().append(bootPropertyDescriptor.getName());
                String columnDefinition;
                Long length;
                Integer precision;
                Integer scale;
                Integer temporalPrecision;
                boolean isLob;
                boolean nullable;
                SelectablePath selectablePath;
                if (selectable instanceof Column) {
                    final Column column2 = (Column)selectable;
                    columnDefinition = column2.getSqlType();
                    length = column2.getLength();
                    precision = column2.getPrecision();
                    scale = column2.getScale();
                    temporalPrecision = column2.getTemporalPrecision();
                    isLob = column2.isSqlTypeLob(creationProcess.getCreationContext().getMetadata());
                    nullable = (bootPropertyDescriptor.isOptional() && column2.isNullable());
                    selectablePath = basicValue.createSelectablePath(column2.getQuotedName(dialect));
                    MappingModelCreationHelper.resolveAggregateColumnBasicType(creationProcess, role, column2);
                }
                else {
                    columnDefinition = null;
                    length = null;
                    precision = null;
                    scale = null;
                    temporalPrecision = null;
                    isLob = false;
                    nullable = bootPropertyDescriptor.isOptional();
                    selectablePath = new SelectablePath(this.determineEmbeddablePrefix() + bootPropertyDescriptor.getName());
                }
                attributeMapping = MappingModelCreationHelper.buildBasicAttributeMapping(bootPropertyDescriptor.getName(), role, attributeIndex, attributeIndex, bootPropertyDescriptor, this, basicValue.getResolution().getLegacyResolvedBasicType(), containingTableExpression, columnExpression, selectablePath, selectable.isFormula(), selectable.getCustomReadExpression(), selectable.getWriteExpr(basicValue.getResolution().getJdbcMapping(), dialect), columnDefinition, length, precision, scale, temporalPrecision, isLob, nullable, insertability[columnPosition], updateability[columnPosition], this.representationStrategy.resolvePropertyAccess(bootPropertyDescriptor), compositeType.getCascadeStyle(attributeIndex), creationProcess);
                ++columnPosition;
            }
            else if (subtype instanceof AnyType) {
                final Any bootValueMapping = (Any)value;
                final AnyType anyType = (AnyType)subtype;
                final PropertyAccess propertyAccess = this.representationStrategy.resolvePropertyAccess(bootPropertyDescriptor);
                final boolean nullable2 = bootValueMapping.isNullable();
                final boolean insertable = insertability[columnPosition];
                final boolean updateable = updateability[columnPosition];
                final boolean includeInOptimisticLocking = bootPropertyDescriptor.isOptimisticLocked();
                final CascadeStyle cascadeStyle = compositeType.getCascadeStyle(attributeIndex);
                final SimpleAttributeMetadata attributeMetadataAccess = new SimpleAttributeMetadata(propertyAccess, getMutabilityPlan(updateable), nullable2, insertable, updateable, includeInOptimisticLocking, true, cascadeStyle);
                attributeMapping = new DiscriminatedAssociationAttributeMapping(this.valueMapping.getNavigableRole().append(bootPropertyDescriptor.getName()), typeConfiguration.getJavaTypeRegistry().getDescriptor(Object.class), this, attributeIndex, attributeIndex, attributeMetadataAccess, bootPropertyDescriptor.isLazy() ? FetchTiming.DELAYED : FetchTiming.IMMEDIATE, propertyAccess, bootPropertyDescriptor, anyType, bootValueMapping, creationProcess);
            }
            else if (subtype instanceof CompositeType) {
                final CompositeType subCompositeType = (CompositeType)subtype;
                final int columnSpan = subCompositeType.getColumnSpan(creationProcess.getCreationContext().getMetadata());
                String subTableExpression;
                String[] subRootTableKeyColumnNames;
                if (rootTableKeyColumnNames == null) {
                    subTableExpression = baseTableExpression;
                    subRootTableKeyColumnNames = null;
                }
                else {
                    subTableExpression = rootTableExpression;
                    subRootTableKeyColumnNames = new String[columnSpan];
                    System.arraycopy(rootTableKeyColumnNames, columnPosition, subRootTableKeyColumnNames, 0, columnSpan);
                }
                attributeMapping = MappingModelCreationHelper.buildEmbeddedAttributeMapping(bootPropertyDescriptor.getName(), attributeIndex, attributeIndex, bootPropertyDescriptor, dependantValue, dependantColumnIndex + columnPosition, this, subCompositeType, subTableExpression, subRootTableKeyColumnNames, this.representationStrategy.resolvePropertyAccess(bootPropertyDescriptor), compositeType.getCascadeStyle(attributeIndex), creationProcess);
                columnPosition += columnSpan;
            }
            else if (subtype instanceof CollectionType) {
                attributeMapping = MappingModelCreationHelper.buildPluralAttributeMapping(bootPropertyDescriptor.getName(), attributeIndex, attributeIndex, bootPropertyDescriptor, this, this.representationStrategy.resolvePropertyAccess(bootPropertyDescriptor), compositeType.getCascadeStyle(attributeIndex), compositeType.getFetchMode(attributeIndex), creationProcess);
            }
            else {
                if (!(subtype instanceof EntityType)) {
                    throw new MappingException(String.format(Locale.ROOT, "Unable to determine attribute nature : %s#%s", bootDescriptor.getOwner().getEntityName(), bootPropertyDescriptor.getName()));
                }
                final EntityPersister entityPersister = creationProcess.getEntityPersister(bootDescriptor.getOwner().getEntityName());
                attributeMapping = MappingModelCreationHelper.buildSingularAssociationAttributeMapping(bootPropertyDescriptor.getName(), this.valueMapping.getNavigableRole().append(bootPropertyDescriptor.getName()), attributeIndex, attributeIndex, bootPropertyDescriptor, this, entityPersister, (EntityType)subtype, this.representationStrategy.resolvePropertyAccess(bootPropertyDescriptor), compositeType.getCascadeStyle(attributeIndex), creationProcess);
                columnPosition += bootPropertyDescriptor.getColumnSpan();
            }
            if (this.isPolymorphic()) {
                final String declaringClass = bootDescriptor.getPropertyDeclaringClass(bootPropertyDescriptor);
                for (final Map.Entry<String, ConcreteEmbeddableTypeImpl> entry : this.concreteEmbeddableBySubclass.entrySet()) {
                    if (this.isDefinedInClassOrSuperclass(bootDescriptor, declaringClass, entry.getKey())) {
                        entry.getValue().declaredAttributes.set(attributeMapping.getStateArrayPosition());
                    }
                }
            }
            this.addAttribute(attributeMapping);
            ++attributeIndex;
        }
        creationProcess.registerInitializationCallback("EmbeddableMappingType(" + this.valueMapping.getNavigableRole().getFullPath() + ")#initColumnMappings", this::initColumnMappings);
        return true;
    }
    
    private boolean isDefinedInClassOrSuperclass(final Component bootDescriptor, final String declaringClass, String subclass) {
        while (subclass != null) {
            if (declaringClass.equals(subclass)) {
                return true;
            }
            subclass = bootDescriptor.getSuperclass(subclass);
        }
        return false;
    }
    
    private static MutabilityPlan<?> getMutabilityPlan(final boolean updateable) {
        if (updateable) {
            return new MutabilityPlan<Object>() {
                @Override
                public boolean isMutable() {
                    return true;
                }
                
                @Override
                public Object deepCopy(final Object value) {
                    return value;
                }
                
                @Override
                public Serializable disassemble(final Object value, final SharedSessionContract session) {
                    throw new UnsupportedOperationException();
                }
                
                @Override
                public Object assemble(final Serializable cached, final SharedSessionContract session) {
                    throw new UnsupportedOperationException();
                }
            };
        }
        return ImmutableMutabilityPlan.INSTANCE;
    }
    
    private EmbeddableDiscriminatorMapping generateDiscriminatorMapping(final Component bootDescriptor, final RuntimeModelCreationContext creationContext) {
        final Value discriminator = bootDescriptor.getDiscriminator();
        if (discriminator == null) {
            return null;
        }
        final Selectable selectable = discriminator.getSelectables().get(0);
        final boolean isFormula = discriminator.hasFormula();
        String discriminatorColumnExpression;
        String name;
        String columnDefinition;
        Long length;
        Integer precision;
        Integer scale;
        if (isFormula) {
            final Formula formula = (Formula)selectable;
            name = (discriminatorColumnExpression = formula.getTemplate(creationContext.getDialect(), creationContext.getTypeConfiguration(), creationContext.getFunctionRegistry()));
            columnDefinition = null;
            length = null;
            precision = null;
            scale = null;
        }
        else {
            final Column column = discriminator.getColumns().get(0);
            assert column != null : "Embeddable discriminators require a column";
            discriminatorColumnExpression = column.getReadExpr(creationContext.getDialect());
            columnDefinition = column.getSqlType();
            name = column.getName();
            length = column.getLength();
            precision = column.getPrecision();
            scale = column.getScale();
        }
        return new ExplicitColumnDiscriminatorMappingImpl(this, name, bootDescriptor.getTable().getQualifiedName(creationContext.getSqlStringGenerationContext()), discriminatorColumnExpression, isFormula, !isFormula, !isFormula, columnDefinition, selectable.getCustomReadExpression(), length, precision, scale, bootDescriptor.getDiscriminatorType());
    }
    
    @Override
    public EmbeddableValuedModelPart getEmbeddedValueMapping() {
        return this.valueMapping;
    }
    
    @Override
    public EmbeddableDiscriminatorMapping getDiscriminatorMapping() {
        return this.discriminatorMapping;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.embeddableJtd;
    }
    
    @Override
    public EmbeddableRepresentationStrategy getRepresentationStrategy() {
        return this.representationStrategy;
    }
    
    @Override
    public String getPartName() {
        return this.getEmbeddedValueMapping().getPartName();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.valueMapping.getNavigableRole();
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return new EmbeddableResultImpl<T>(navigablePath, this.valueMapping, resultVariable, creationState);
    }
    
    @Override
    public EmbeddableMappingType.ConcreteEmbeddableType findSubtypeByDiscriminator(final Object discriminatorValue) {
        return (this.concreteEmbeddableByDiscriminator == null) ? this : ((EmbeddableMappingType.ConcreteEmbeddableType)this.concreteEmbeddableByDiscriminator.get(discriminatorValue));
    }
    
    @Override
    public EmbeddableMappingType.ConcreteEmbeddableType findSubtypeBySubclass(final String subclassName) {
        return (this.concreteEmbeddableBySubclass == null) ? this : ((EmbeddableMappingType.ConcreteEmbeddableType)this.concreteEmbeddableBySubclass.get(subclassName));
    }
    
    @Override
    public Collection<EmbeddableMappingType.ConcreteEmbeddableType> getConcreteEmbeddableTypes() {
        return (Collection<EmbeddableMappingType.ConcreteEmbeddableType>)((this.concreteEmbeddableBySubclass == null) ? Collections.singleton(this) : this.concreteEmbeddableBySubclass.values());
    }
    
    @Override
    protected Object[] getAttributeValues(final Object compositeInstance) {
        if (!this.isPolymorphic()) {
            return super.getAttributeValues(compositeInstance);
        }
        final int numberOfAttributes = this.getNumberOfAttributeMappings();
        final Object[] results = new Object[numberOfAttributes + 1];
        final EmbeddableMappingType.ConcreteEmbeddableType concreteEmbeddableType = this.findSubtypeBySubclass(compositeInstance.getClass().getName());
        int i;
        for (i = 0; i < numberOfAttributes; ++i) {
            results[i] = (concreteEmbeddableType.declaresAttribute(i) ? this.getValue(compositeInstance, i) : null);
        }
        results[i] = compositeInstance.getClass().getName();
        return results;
    }
    
    @Override
    protected void setAttributeValues(final Object component, final Object[] values) {
        if (!this.isPolymorphic()) {
            super.setAttributeValues(component, values);
        }
        else {
            final String compositeClassName = component.getClass().getName();
            final EmbeddableMappingType.ConcreteEmbeddableType concreteEmbeddableType = this.findSubtypeBySubclass(compositeClassName);
            for (int i = 0; i < this.getNumberOfAttributeMappings(); ++i) {
                final AttributeMapping attributeMapping = this.getAttributeMapping(i);
                if (concreteEmbeddableType.declaresAttribute(attributeMapping)) {
                    this.setValue(component, i, values[i]);
                }
                else if (values[i] != null) {
                    throw new IllegalArgumentException(String.format("Unexpected non-null value for embeddable subtype '%s'", compositeClassName));
                }
            }
        }
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        if (EntityDiscriminatorMapping.matchesRoleName(name)) {
            return this.discriminatorMapping;
        }
        return super.findSubPart(name, treatTargetType);
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        final int size = this.attributeMappings.size();
        int span = 0;
        if (domainValue instanceof Object[]) {
            final Object[] values = (Object[])domainValue;
            assert values.length == size + (this.isPolymorphic() ? 1 : 0);
            int i;
            for (i = 0; i < size; ++i) {
                final AttributeMapping attributeMapping = this.attributeMappings.get(i);
                if (!attributeMapping.isPluralAttributeMapping()) {
                    final Object attributeValue = values[i];
                    span += attributeMapping.breakDownJdbcValues(attributeValue, offset + span, x, y, valueConsumer, session);
                }
            }
            if (this.isPolymorphic()) {
                span += this.discriminatorMapping.breakDownJdbcValues(values[i], offset + span, x, y, valueConsumer, session);
            }
        }
        else {
            final EmbeddableMappingType.ConcreteEmbeddableType concreteEmbeddableType = (domainValue == null) ? null : this.findSubtypeBySubclass(domainValue.getClass().getName());
            for (int i = 0; i < size; ++i) {
                final AttributeMapping attributeMapping = this.attributeMappings.get(i);
                if (!attributeMapping.isPluralAttributeMapping()) {
                    final Object attributeValue = (concreteEmbeddableType == null || !concreteEmbeddableType.declaresAttribute(attributeMapping)) ? null : this.getValue(domainValue, i);
                    span += attributeMapping.breakDownJdbcValues(attributeValue, offset + span, x, y, valueConsumer, session);
                }
            }
            if (this.isPolymorphic()) {
                final Object d = (concreteEmbeddableType == null) ? null : concreteEmbeddableType.getDiscriminatorValue();
                span += this.discriminatorMapping.breakDownJdbcValues(d, offset + span, x, y, valueConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (value == null) {
            for (int i = 0; i < this.attributeMappings.size(); ++i) {
                final AttributeMapping attributeMapping = this.attributeMappings.get(i);
                if (!(attributeMapping instanceof PluralAttributeMapping)) {
                    span += attributeMapping.forEachJdbcValue(null, span + offset, x, y, valuesConsumer, session);
                }
            }
            if (this.isPolymorphic()) {
                span += this.discriminatorMapping.forEachJdbcValue(null, offset + span, x, y, valuesConsumer, session);
            }
        }
        else {
            final EmbeddableMappingType.ConcreteEmbeddableType concreteEmbeddableType = this.findSubtypeBySubclass(value.getClass().getName());
            for (int j = 0; j < this.attributeMappings.size(); ++j) {
                final AttributeMapping attributeMapping2 = this.attributeMappings.get(j);
                if (!(attributeMapping2 instanceof PluralAttributeMapping)) {
                    final Object attributeValue = (concreteEmbeddableType == null || !concreteEmbeddableType.declaresAttribute(attributeMapping2)) ? null : this.getValue(value, j);
                    span += attributeMapping2.forEachJdbcValue(attributeValue, span + offset, x, y, valuesConsumer, session);
                }
            }
            if (this.isPolymorphic()) {
                final Object d = (concreteEmbeddableType == null) ? null : concreteEmbeddableType.getDiscriminatorValue();
                span += this.discriminatorMapping.forEachJdbcValue(d, offset + span, x, y, valuesConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public <X, Y> int decompose(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        if (this.shouldBindAggregateMapping()) {
            valueConsumer.consume(offset, x, y, domainValue, this.aggregateMapping);
            return 1;
        }
        final int size = this.attributeMappings.size();
        int span = 0;
        if (domainValue instanceof Object[]) {
            final Object[] values = (Object[])domainValue;
            assert values.length == size + (this.isPolymorphic() ? 1 : 0);
            int i;
            for (i = 0; i < size; ++i) {
                final AttributeMapping attributeMapping = this.attributeMappings.get(i);
                final Object attributeValue = values[i];
                span += attributeMapping.decompose(attributeValue, offset + span, x, y, valueConsumer, session);
            }
            if (this.isPolymorphic()) {
                span += this.discriminatorMapping.decompose(values[i], offset + span, x, y, valueConsumer, session);
            }
        }
        else {
            final EmbeddableMappingType.ConcreteEmbeddableType concreteEmbeddableType = (domainValue == null) ? null : this.findSubtypeBySubclass(domainValue.getClass().getName());
            for (int i = 0; i < size; ++i) {
                final AttributeMapping attributeMapping = this.attributeMappings.get(i);
                if (!attributeMapping.isPluralAttributeMapping()) {
                    final Object attributeValue = (concreteEmbeddableType == null || !concreteEmbeddableType.declaresAttribute(attributeMapping)) ? null : attributeMapping.getPropertyAccess().getGetter().get(domainValue);
                    span += attributeMapping.decompose(attributeValue, offset + span, x, y, valueConsumer, session);
                }
            }
            if (this.isPolymorphic()) {
                final Object d = (concreteEmbeddableType == null) ? null : concreteEmbeddableType.getDiscriminatorValue();
                span += this.discriminatorMapping.decompose(d, offset + span, x, y, valueConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public void forEachInsertable(final int offset, final SelectableConsumer consumer) {
        if (this.shouldMutateAggregateMapping()) {
            if (this.aggregateMapping.isInsertable()) {
                consumer.accept(offset, this.aggregateMapping);
            }
        }
        else {
            for (int jdbcTypeCount = this.selectableMappings.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
                final SelectableMapping selectable = this.selectableMappings.getSelectable(i);
                if (selectable.isInsertable()) {
                    consumer.accept(offset + i, selectable);
                }
            }
        }
    }
    
    @Override
    public void forEachUpdatable(final int offset, final SelectableConsumer consumer) {
        if (this.shouldMutateAggregateMapping()) {
            if (this.aggregateMapping.isUpdateable()) {
                consumer.accept(offset, this.aggregateMapping);
            }
        }
        else {
            for (int jdbcTypeCount = this.selectableMappings.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
                final SelectableMapping selectable = this.selectableMappings.getSelectable(i);
                if (selectable.isUpdateable()) {
                    consumer.accept(offset + i, selectable);
                }
            }
        }
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.valueMapping.findContainingEntityMapping();
    }
    
    @Override
    public boolean isCreateEmptyCompositesEnabled() {
        return this.createEmptyCompositesEnabled;
    }
    
    @Override
    public SelectableMapping getAggregateMapping() {
        return this.aggregateMapping;
    }
    
    @Override
    public boolean requiresAggregateColumnWriter() {
        return this.aggregateMappingRequiresColumnWriter;
    }
    
    @Override
    public boolean shouldSelectAggregateMapping() {
        return this.preferSelectAggregateMapping;
    }
    
    @Override
    public boolean shouldBindAggregateMapping() {
        return this.preferBindAggregateMapping;
    }
    
    private static final class ConcreteEmbeddableTypeImpl implements EmbeddableMappingType.ConcreteEmbeddableType
    {
        private final EmbeddableInstantiator instantiator;
        private final Object discriminatorValue;
        private final int subclassId;
        private final BitSet declaredAttributes;
        
        public ConcreteEmbeddableTypeImpl(final EmbeddableInstantiator instantiator, final Object discriminatorValue, final int subclassId) {
            this.instantiator = instantiator;
            this.discriminatorValue = discriminatorValue;
            this.subclassId = subclassId;
            this.declaredAttributes = new BitSet();
        }
        
        @Override
        public EmbeddableInstantiator getInstantiator() {
            return this.instantiator;
        }
        
        @Override
        public Object getDiscriminatorValue() {
            return this.discriminatorValue;
        }
        
        @Override
        public int getSubclassId() {
            return this.subclassId;
        }
        
        @Override
        public boolean declaresAttribute(final AttributeMapping attributeMapping) {
            return this.declaredAttributes.get(attributeMapping.getStateArrayPosition());
        }
        
        @Override
        public boolean declaresAttribute(final int attributeIndex) {
            return this.declaredAttributes.get(attributeIndex);
        }
    }
}
