// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.VirtualModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SortableValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.ChainedPropertyAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PropertyBasedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.QueryableCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.AbstractCollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionIdentifierDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Set;
import java.util.SortedSet;
import java.util.Map;
import java.util.SortedMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardListSemantics;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.SQLLoadableCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardIdentifierBagSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardBagSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexedCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal.StandardArraySemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasStemHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelCreationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Resolvable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DependantValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class MappingModelCreationHelper
{
    private MappingModelCreationHelper() {
    }
    
    public static EntityIdentifierMapping buildEncapsulatedCompositeIdentifierMapping(final EntityPersister entityPersister, final Property bootProperty, final String attributeName, final String rootTableName, final String[] rootTableKeyColumnNames, final CompositeType cidType, final MappingModelCreationProcess creationProcess) {
        final PersistentClass bootEntityDescriptor = creationProcess.getCreationContext().getBootModel().getEntityBinding(entityPersister.getEntityName());
        final PropertyAccess propertyAccess = entityPersister.getRepresentationStrategy().resolvePropertyAccess(bootEntityDescriptor.getIdentifierProperty());
        final Component component = (Component)bootProperty.getValue();
        final EmbeddableMappingTypeImpl embeddableMappingType = EmbeddableMappingTypeImpl.from(component, cidType, rootTableName, rootTableKeyColumnNames, bootProperty, (DependantValue)null, 0, component.getColumnInsertability(), component.getColumnUpdateability(), embeddable -> new EmbeddedIdentifierMappingImpl(entityPersister, attributeName, embeddable, propertyAccess, rootTableName, creationProcess), creationProcess);
        return (EmbeddedIdentifierMappingImpl)embeddableMappingType.getEmbeddedValueMapping();
    }
    
    public static CompositeIdentifierMapping buildNonEncapsulatedCompositeIdentifierMapping(final EntityPersister entityPersister, final String rootTableName, final String[] rootTableKeyColumnNames, final PersistentClass bootEntityDescriptor, final MappingModelCreationProcess creationProcess) {
        return new NonAggregatedIdentifierMappingImpl(entityPersister, bootEntityDescriptor.getRootClass(), rootTableName, rootTableKeyColumnNames, creationProcess);
    }
    
    public static BasicAttributeMapping buildBasicAttributeMapping(final String attrName, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final ManagedMappingType declaringType, final BasicType attrType, final String tableExpression, final String attrColumnName, final SelectablePath selectablePath, final boolean isAttrFormula, final String readExpr, final String writeExpr, final String columnDefinition, final Long length, final Integer precision, final Integer scale, final Integer temporalPrecision, final boolean isLob, final boolean nullable, final boolean insertable, final boolean updateable, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final MappingModelCreationProcess creationProcess) {
        final SimpleValue value = (SimpleValue)bootProperty.getValue();
        final BasicValue.Resolution<?> resolution = ((Resolvable)value).resolve();
        final SimpleAttributeMetadata attributeMetadata = new SimpleAttributeMetadata(propertyAccess, resolution.getMutabilityPlan(), bootProperty, value);
        FetchTiming fetchTiming;
        FetchStyle fetchStyle;
        boolean partitioned;
        if (declaringType instanceof EmbeddableMappingType) {
            if (bootProperty.isLazy()) {
                MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.debugf("Attribute was declared lazy, but is part of an embeddable - `%s#%s` - LAZY will be ignored", declaringType.getNavigableRole().getFullPath(), bootProperty.getName());
            }
            fetchTiming = FetchTiming.IMMEDIATE;
            fetchStyle = FetchStyle.JOIN;
            partitioned = (value.isPartitionKey() && !((EmbeddableMappingType)declaringType).getEmbeddedValueMapping().isVirtual());
        }
        else {
            fetchTiming = (bootProperty.isLazy() ? FetchTiming.DELAYED : FetchTiming.IMMEDIATE);
            fetchStyle = (bootProperty.isLazy() ? FetchStyle.SELECT : FetchStyle.JOIN);
            partitioned = value.isPartitionKey();
        }
        return new BasicAttributeMapping(attrName, navigableRole, stateArrayPosition, fetchableIndex, attributeMetadata, fetchTiming, fetchStyle, tableExpression, attrColumnName, selectablePath, isAttrFormula, readExpr, writeExpr, columnDefinition, length, precision, scale, temporalPrecision, isLob, nullable, insertable, updateable, partitioned, attrType, declaringType, propertyAccess);
    }
    
    public static EmbeddedAttributeMapping buildEmbeddedAttributeMapping(final String attrName, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final ManagedMappingType declaringType, final CompositeType attrType, final String tableExpression, final String[] rootTableKeyColumnNames, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final MappingModelCreationProcess creationProcess) {
        return buildEmbeddedAttributeMapping(attrName, stateArrayPosition, fetchableIndex, bootProperty, null, 0, declaringType, attrType, tableExpression, rootTableKeyColumnNames, propertyAccess, cascadeStyle, creationProcess);
    }
    
    public static EmbeddedAttributeMapping buildEmbeddedAttributeMapping(final String attrName, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final DependantValue dependantValue, final int dependantColumnIndex, final ManagedMappingType declaringType, final CompositeType attrType, final String tableExpression, final String[] rootTableKeyColumnNames, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final MappingModelCreationProcess creationProcess) {
        final AttributeMetadata attributeMetadataAccess = getAttributeMetadata(bootProperty, attrType, propertyAccess, cascadeStyle, creationProcess);
        Value componentValue = bootProperty.getValue();
        if (componentValue instanceof DependantValue && dependantValue != null) {
            componentValue = dependantValue.getWrappedValue();
        }
        final Component component = (Component)componentValue;
        final EmbeddableMappingTypeImpl embeddableMappingType = EmbeddableMappingTypeImpl.from(component, attrType, tableExpression, rootTableKeyColumnNames, bootProperty, dependantValue, dependantColumnIndex, component.getColumnInsertability(), component.getColumnUpdateability(), attributeMappingType -> {
            if (component.isEmbedded()) {
                return new VirtualEmbeddedAttributeMapping(attrName, declaringType.getNavigableRole().append(attrName), stateArrayPosition, fetchableIndex, tableExpression, attributeMetadataAccess, component.getParentProperty(), FetchTiming.IMMEDIATE, FetchStyle.JOIN, attributeMappingType, declaringType, propertyAccess);
            }
            else {
                return new EmbeddedAttributeMapping(attrName, declaringType.getNavigableRole().append(attrName), stateArrayPosition, fetchableIndex, tableExpression, attributeMetadataAccess, component.getParentProperty(), FetchTiming.IMMEDIATE, FetchStyle.JOIN, attributeMappingType, declaringType, propertyAccess);
            }
        }, creationProcess);
        return (EmbeddedAttributeMapping)embeddableMappingType.getEmbeddedValueMapping();
    }
    
    protected static AttributeMetadata getAttributeMetadata(final Property bootProperty, final Type attrType, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final MappingModelCreationProcess creationProcess) {
        final MutabilityPlan mutabilityPlan = getMutabilityPlan(bootProperty, attrType, creationProcess);
        return new SimpleAttributeMetadata(propertyAccess, mutabilityPlan, bootProperty.getValue().isNullable(), bootProperty.isInsertable(), bootProperty.isUpdateable(), bootProperty.isOptimisticLocked(), bootProperty.isSelectable(), cascadeStyle);
    }
    
    private static MutabilityPlan getMutabilityPlan(final Property bootProperty, final Type attrType, final MappingModelCreationProcess creationProcess) {
        if (bootProperty.isUpdateable()) {
            return new MutabilityPlan() {
                final SessionFactoryImplementor sessionFactory = creationProcess.getCreationContext().getSessionFactory();
                
                @Override
                public boolean isMutable() {
                    return true;
                }
                
                @Override
                public Object deepCopy(final Object value) {
                    if (value == null) {
                        return null;
                    }
                    return attrType.deepCopy(value, this.sessionFactory);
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
    
    public static AttributeMetadata getAttributeMetadata(final PropertyAccess propertyAccess) {
        return new SimpleAttributeMetadata(propertyAccess, ImmutableMutabilityPlan.INSTANCE, false, true, false, false, true, null);
    }
    
    public static PluralAttributeMapping buildPluralAttributeMapping(final String attrName, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final ManagedMappingType declaringType, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final FetchMode fetchMode, final MappingModelCreationProcess creationProcess) {
        return buildPluralAttributeMapping(attrName, stateArrayPosition, fetchableIndex, bootProperty, declaringType, propertyAccess, cascadeStyle, fetchMode, creationProcess, Function.identity());
    }
    
    public static PluralAttributeMapping buildPluralAttributeMapping(final String attrName, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final ManagedMappingType declaringType, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final FetchMode fetchMode, final MappingModelCreationProcess creationProcess, final Function<PluralAttributeMappingImpl, PluralAttributeMappingImpl> mappingConverter) {
        final Collection bootValueMapping = (Collection)bootProperty.getValue();
        final RuntimeModelCreationContext creationContext = creationProcess.getCreationContext();
        final Dialect dialect = creationContext.getDialect();
        final MappingMetamodel domainModel = creationContext.getDomainModel();
        final CollectionPersister collectionDescriptor = domainModel.findCollectionDescriptor(bootValueMapping.getRole());
        assert collectionDescriptor != null;
        final String tableExpression = ((Joinable)collectionDescriptor).getTableName();
        final String sqlAliasStem = SqlAliasStemHelper.INSTANCE.generateStemFromAttributeName(bootProperty.getName());
        final JavaTypeRegistry jtdRegistry = creationContext.getJavaTypeRegistry();
        final CollectionPart elementDescriptor = interpretElement(bootValueMapping, tableExpression, collectionDescriptor, sqlAliasStem, dialect, creationProcess);
        CollectionIdentifierDescriptor identifierDescriptor = null;
        final CollectionSemantics<?, ?> collectionSemantics = collectionDescriptor.getCollectionSemantics();
        CollectionMappingType<?> collectionMappingType = null;
        CollectionPart indexDescriptor = null;
        switch (collectionSemantics.getCollectionClassification()) {
            case ARRAY: {
                collectionMappingType = new CollectionMappingTypeImpl(jtdRegistry.getDescriptor(Object[].class), StandardArraySemantics.INSTANCE);
                final BasicValue index = (BasicValue)((IndexedCollection)bootValueMapping).getIndex();
                final SelectableMapping selectableMapping = SelectableMappingImpl.from(tableExpression, index.getSelectables().get(0), creationContext.getTypeConfiguration().getBasicTypeForJavaType(Integer.class), creationProcess.getCreationContext().getTypeConfiguration(), index.isColumnInsertable(0), index.isColumnUpdateable(0), false, dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
                indexDescriptor = new BasicValuedCollectionPart(collectionDescriptor, CollectionPart.Nature.INDEX, selectableMapping);
                break;
            }
            case BAG: {
                collectionMappingType = new CollectionMappingTypeImpl(jtdRegistry.getDescriptor(java.util.Collection.class), StandardBagSemantics.INSTANCE);
                indexDescriptor = null;
                break;
            }
            case ID_BAG: {
                collectionMappingType = new CollectionMappingTypeImpl(jtdRegistry.getDescriptor(java.util.Collection.class), StandardIdentifierBagSemantics.INSTANCE);
                indexDescriptor = null;
                assert collectionDescriptor instanceof SQLLoadableCollection;
                final SQLLoadableCollection loadableCollection = (SQLLoadableCollection)collectionDescriptor;
                final String identifierColumnName = loadableCollection.getIdentifierColumnName();
                assert identifierColumnName != null;
                identifierDescriptor = new CollectionIdentifierDescriptorImpl(collectionDescriptor, tableExpression, identifierColumnName, (BasicType<?>)loadableCollection.getIdentifierType());
                break;
            }
            case LIST: {
                final BasicValue index = (BasicValue)((IndexedCollection)bootValueMapping).getIndex();
                final SelectableMapping selectableMapping = SelectableMappingImpl.from(tableExpression, index.getSelectables().get(0), creationContext.getTypeConfiguration().getBasicTypeForJavaType(Integer.class), creationProcess.getCreationContext().getTypeConfiguration(), index.isColumnInsertable(0), index.isColumnUpdateable(0), false, dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
                indexDescriptor = new BasicValuedCollectionPart(collectionDescriptor, CollectionPart.Nature.INDEX, selectableMapping);
                collectionMappingType = new CollectionMappingTypeImpl(jtdRegistry.getDescriptor(List.class), StandardListSemantics.INSTANCE);
                break;
            }
            case MAP:
            case ORDERED_MAP:
            case SORTED_MAP: {
                final Class<? extends Map> mapJavaType = (Class<? extends Map>)((collectionSemantics.getCollectionClassification() == CollectionClassification.SORTED_MAP) ? SortedMap.class : Map.class);
                collectionMappingType = new CollectionMappingTypeImpl(jtdRegistry.getDescriptor(mapJavaType), collectionSemantics);
                String mapKeyTableExpression;
                if (bootValueMapping instanceof ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map && ((ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map)bootValueMapping).getMapKeyPropertyName() != null) {
                    mapKeyTableExpression = getTableIdentifierExpression(((ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map)bootValueMapping).getIndex().getTable(), creationProcess);
                }
                else {
                    mapKeyTableExpression = tableExpression;
                }
                indexDescriptor = interpretMapKey(bootValueMapping, collectionDescriptor, mapKeyTableExpression, sqlAliasStem, dialect, creationProcess);
                break;
            }
            case SET:
            case ORDERED_SET:
            case SORTED_SET: {
                final Class<? extends Set> setJavaType = (Class<? extends Set>)((collectionSemantics.getCollectionClassification() == CollectionClassification.SORTED_MAP) ? SortedSet.class : Set.class);
                collectionMappingType = new CollectionMappingTypeImpl(jtdRegistry.getDescriptor(setJavaType), collectionSemantics);
                indexDescriptor = null;
                break;
            }
            default: {
                throw new MappingException("Unexpected CollectionClassification : " + collectionSemantics.getCollectionClassification());
            }
        }
        final SimpleAttributeMetadata attributeMetadata = new SimpleAttributeMetadata(propertyAccess, ImmutableMutabilityPlan.instance(), bootProperty.isOptional(), bootProperty.isInsertable(), bootProperty.isUpdateable(), bootProperty.isOptimisticLocked(), bootProperty.isSelectable(), cascadeStyle);
        final SessionFactoryImplementor sessionFactory = creationContext.getSessionFactory();
        final FetchStyle style = FetchOptionsHelper.determineFetchStyleByMetadata(fetchMode, collectionDescriptor.getCollectionType(), sessionFactory);
        final FetchTiming timing = FetchOptionsHelper.determineFetchTiming(style, collectionDescriptor.getCollectionType(), collectionDescriptor.isLazy(), collectionDescriptor.getRole(), sessionFactory);
        final PluralAttributeMappingImpl pluralAttributeMapping = mappingConverter.apply(new PluralAttributeMappingImpl(attrName, bootValueMapping, propertyAccess, attributeMetadata, collectionMappingType, stateArrayPosition, fetchableIndex, elementDescriptor, indexDescriptor, identifierDescriptor, timing, style, cascadeStyle, declaringType, collectionDescriptor, creationProcess));
        creationProcess.registerInitializationCallback("PluralAttributeMapping(" + bootValueMapping.getRole() + ")#finishInitialization", () -> {
            pluralAttributeMapping.finishInitialization(bootProperty, bootValueMapping, creationProcess);
            return true;
        });
        creationProcess.registerInitializationCallback("PluralAttributeMapping(" + bootValueMapping.getRole() + ") - key descriptor", () -> {
            interpretPluralAttributeMappingKeyDescriptor(pluralAttributeMapping, bootValueMapping, collectionDescriptor, declaringType, dialect, creationProcess);
            return true;
        });
        return pluralAttributeMapping;
    }
    
    private static void interpretPluralAttributeMappingKeyDescriptor(final PluralAttributeMappingImpl attributeMapping, final Collection bootValueMapping, final CollectionPersister collectionDescriptor, final ManagedMappingType declaringType, final Dialect dialect, final MappingModelCreationProcess creationProcess) {
        ModelPart attributeMappingSubPart = null;
        if (!StringHelper.isEmpty(collectionDescriptor.getMappedByProperty())) {
            attributeMappingSubPart = ((ModelPartContainer)attributeMapping.getElementDescriptor().getPartMappingType()).findSubPart(collectionDescriptor.getMappedByProperty(), null);
        }
        if (attributeMappingSubPart instanceof ToOneAttributeMapping) {
            final ToOneAttributeMapping referencedAttributeMapping = (ToOneAttributeMapping)attributeMappingSubPart;
            setReferencedAttributeForeignKeyDescriptor(attributeMapping, referencedAttributeMapping, referencedAttributeMapping.findContainingEntityMapping().getEntityPersister(), collectionDescriptor.getMappedByProperty(), dialect, creationProcess);
            return;
        }
        final KeyValue bootValueMappingKey = bootValueMapping.getKey();
        final Type keyType = bootValueMappingKey.getType();
        final String lhsPropertyName = collectionDescriptor.getCollectionType().getLHSPropertyName();
        final boolean isReferenceToPrimaryKey = lhsPropertyName == null;
        final String collectionTableName = ((AbstractCollectionPersister)collectionDescriptor).getTableName();
        ManagedMappingType keyDeclaringType;
        if (collectionDescriptor.getElementType() instanceof EntityType) {
            keyDeclaringType = ((QueryableCollection)collectionDescriptor).getElementPersister();
        }
        else {
            keyDeclaringType = declaringType;
        }
        ModelPart fkTargetPart;
        if (isReferenceToPrimaryKey) {
            fkTargetPart = collectionDescriptor.getOwnerEntityPersister().getIdentifierMappingForJoin();
        }
        else {
            fkTargetPart = declaringType.findContainingEntityMapping().findSubPart(lhsPropertyName);
        }
        if (keyType instanceof BasicType) {
            assert bootValueMappingKey.getColumnSpan() == 1;
            final BasicValuedModelPart simpleFkTargetPart = NullnessUtil.castNonNull(fkTargetPart.asBasicValuedModelPart());
            final String keyTableExpression = collectionTableName;
            final SelectableMapping keySelectableMapping = SelectableMappingImpl.from(keyTableExpression, bootValueMappingKey.getSelectables().get(0), (JdbcMapping)keyType, creationProcess.getCreationContext().getTypeConfiguration(), bootValueMappingKey.isColumnInsertable(0), bootValueMappingKey.isColumnUpdateable(0), false, dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
            final SimpleForeignKeyDescriptor keyDescriptor = new SimpleForeignKeyDescriptor(keyDeclaringType, keySelectableMapping, simpleFkTargetPart, isReferenceToPrimaryKey, ((SimpleValue)bootValueMappingKey).isConstrained());
            attributeMapping.setForeignKeyDescriptor(keyDescriptor);
            creationProcess.registerForeignKey(collectionDescriptor.getAttributeMapping(), keyDescriptor);
        }
        else {
            if (!(fkTargetPart instanceof EmbeddableValuedModelPart)) {
                throw new UnsupportedOperationException("Support for " + fkTargetPart.getClass() + " foreign keys not yet implemented: " + bootValueMapping.getRole());
            }
            final EmbeddedForeignKeyDescriptor keyDescriptor2 = buildEmbeddableForeignKeyDescriptor((EmbeddableValuedModelPart)fkTargetPart, bootValueMapping, keyDeclaringType, collectionDescriptor.getAttributeMapping(), collectionTableName, false, bootValueMappingKey.getColumnInsertability(), bootValueMappingKey.getColumnUpdateability(), dialect, creationProcess);
            attributeMapping.setForeignKeyDescriptor(keyDescriptor2);
            creationProcess.registerForeignKey(collectionDescriptor.getAttributeMapping(), keyDescriptor2);
        }
    }
    
    public static boolean interpretToOneKeyDescriptor(final ToOneAttributeMapping attributeMapping, final Property bootProperty, final ToOne bootValueMapping, final PropertyAccess inversePropertyAccess, final Dialect dialect, final MappingModelCreationProcess creationProcess) {
        if (attributeMapping.getForeignKeyDescriptor() != null) {
            return true;
        }
        final String tableName = getTableIdentifierExpression(bootValueMapping.getTable(), creationProcess);
        attributeMapping.setIdentifyingColumnsTableExpression(tableName);
        final EntityPersister referencedEntityDescriptor = creationProcess.getEntityPersister(bootValueMapping.getReferencedEntityName());
        boolean swapDirection = false;
        String referencedPropertyName;
        if (bootValueMapping instanceof OneToOne) {
            final OneToOne oneToOne = (OneToOne)bootValueMapping;
            swapDirection = (oneToOne.getForeignKeyType() == ForeignKeyDirection.TO_PARENT);
            referencedPropertyName = oneToOne.getMappedByProperty();
            if (referencedPropertyName == null) {
                referencedPropertyName = oneToOne.getReferencedPropertyName();
            }
        }
        else {
            referencedPropertyName = null;
        }
        if (referencedPropertyName == null) {
            ModelPart fkTarget;
            if (bootValueMapping.isReferenceToPrimaryKey()) {
                fkTarget = referencedEntityDescriptor.getIdentifierMappingForJoin();
            }
            else {
                fkTarget = referencedEntityDescriptor.findByPath(bootValueMapping.getReferencedPropertyName());
            }
            final BasicValuedModelPart simpleFkTarget = fkTarget.asBasicValuedModelPart();
            if (simpleFkTarget != null) {
                final Iterator<Selectable> columnIterator = bootValueMapping.getSelectables().iterator();
                final Table table = bootValueMapping.getTable();
                final String tableExpression = getTableIdentifierExpression(table, creationProcess);
                PropertyAccess declaringKeyPropertyAccess;
                if (inversePropertyAccess == null) {
                    if (bootValueMapping instanceof OneToOne) {
                        final EntityIdentifierMapping identifierMapping = attributeMapping.findContainingEntityMapping().getIdentifierMapping();
                        declaringKeyPropertyAccess = ((PropertyBasedMapping)identifierMapping).getPropertyAccess();
                    }
                    else {
                        declaringKeyPropertyAccess = new ChainedPropertyAccessImpl(new PropertyAccess[] { attributeMapping.getPropertyAccess(), ((PropertyBasedMapping)simpleFkTarget).getPropertyAccess() });
                    }
                }
                else {
                    declaringKeyPropertyAccess = new ChainedPropertyAccessImpl(new PropertyAccess[] { inversePropertyAccess, ((PropertyBasedMapping)simpleFkTarget).getPropertyAccess() });
                }
                int i = 0;
                final Value value = bootProperty.getValue();
                SelectableMapping keySelectableMapping;
                if (columnIterator.hasNext()) {
                    keySelectableMapping = SelectableMappingImpl.from(tableExpression, columnIterator.next(), simpleFkTarget.getJdbcMapping(), creationProcess.getCreationContext().getTypeConfiguration(), value.isColumnInsertable(i), value.isColumnUpdateable(i), ((SimpleValue)value).isPartitionKey(), dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
                    ++i;
                }
                else {
                    keySelectableMapping = SelectableMappingImpl.from(tableExpression, table.getPrimaryKey().getColumn(0), simpleFkTarget.getJdbcMapping(), creationProcess.getCreationContext().getTypeConfiguration(), value.isColumnInsertable(0), value.isColumnUpdateable(0), ((SimpleValue)value).isPartitionKey(), dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
                }
                final ForeignKeyDescriptor foreignKeyDescriptor = new SimpleForeignKeyDescriptor(attributeMapping.getDeclaringType(), keySelectableMapping, declaringKeyPropertyAccess, simpleFkTarget, bootValueMapping.isReferenceToPrimaryKey(), bootValueMapping.isConstrained(), swapDirection);
                attributeMapping.setForeignKeyDescriptor(foreignKeyDescriptor);
                creationProcess.registerForeignKey(attributeMapping, foreignKeyDescriptor);
            }
            else {
                if (!(fkTarget instanceof EmbeddableValuedModelPart)) {
                    throw new UnsupportedOperationException("Support for " + fkTarget.getClass() + " foreign-keys not yet implemented: " + bootProperty.getPersistentClass().getEntityName() + " -> " + bootProperty.getName());
                }
                final Value value2 = bootProperty.getValue();
                final EmbeddedForeignKeyDescriptor embeddedForeignKeyDescriptor = buildEmbeddableForeignKeyDescriptor((EmbeddableValuedModelPart)fkTarget, bootValueMapping, attributeMapping.getDeclaringType(), attributeMapping.findContainingEntityMapping(), swapDirection, value2.getColumnInsertability(), value2.getColumnUpdateability(), dialect, creationProcess);
                attributeMapping.setForeignKeyDescriptor(embeddedForeignKeyDescriptor);
                creationProcess.registerForeignKey(attributeMapping, embeddedForeignKeyDescriptor);
            }
            return true;
        }
        if (referencedPropertyName.indexOf(46) > 0) {
            return interpretNestedToOneKeyDescriptor(referencedEntityDescriptor, referencedPropertyName, attributeMapping);
        }
        final ModelPart modelPart = referencedEntityDescriptor.findByPath(referencedPropertyName);
        if (modelPart instanceof ToOneAttributeMapping) {
            setReferencedAttributeForeignKeyDescriptor(attributeMapping, (ToOneAttributeMapping)modelPart, referencedEntityDescriptor, referencedPropertyName, dialect, creationProcess);
        }
        else if (modelPart instanceof EmbeddableValuedModelPart) {
            final EmbeddedForeignKeyDescriptor embeddedForeignKeyDescriptor2 = buildEmbeddableForeignKeyDescriptor((EmbeddableValuedModelPart)modelPart, bootValueMapping, attributeMapping.getDeclaringType(), attributeMapping.findContainingEntityMapping(), true, bootValueMapping.getColumnInsertability(), bootValueMapping.getColumnUpdateability(), dialect, creationProcess);
            attributeMapping.setForeignKeyDescriptor(embeddedForeignKeyDescriptor2);
        }
        else {
            if (modelPart == null) {
                throw new IllegalArgumentException("Unable to find attribute " + bootProperty.getPersistentClass().getEntityName() + " -> " + bootProperty.getName());
            }
            throw new UnsupportedOperationException("Support for foreign-keys based on `" + modelPart + "` not yet implemented: " + bootProperty.getPersistentClass().getEntityName() + " -> " + bootProperty.getName());
        }
        return true;
    }
    
    private static boolean interpretNestedToOneKeyDescriptor(final EntityPersister referencedEntityDescriptor, final String referencedPropertyName, final ToOneAttributeMapping attributeMapping) {
        final String[] propertyPath = StringHelper.split(".", referencedPropertyName);
        EmbeddableValuedModelPart lastEmbeddableModelPart = null;
        int i = 0;
        while (i < propertyPath.length) {
            final String path = propertyPath[i];
            ModelPart modelPart;
            if (i == 0) {
                modelPart = referencedEntityDescriptor.findSubPart(path);
            }
            else {
                modelPart = lastEmbeddableModelPart.findSubPart(path, null);
            }
            if (modelPart == null) {
                return false;
            }
            if (modelPart instanceof ToOneAttributeMapping) {
                final ToOneAttributeMapping referencedAttributeMapping = (ToOneAttributeMapping)modelPart;
                final ForeignKeyDescriptor foreignKeyDescriptor = referencedAttributeMapping.getForeignKeyDescriptor();
                if (foreignKeyDescriptor == null) {
                    return false;
                }
                attributeMapping.setForeignKeyDescriptor(foreignKeyDescriptor);
                return true;
            }
            else {
                if (!(modelPart instanceof EmbeddableValuedModelPart)) {
                    return false;
                }
                lastEmbeddableModelPart = (EmbeddableValuedModelPart)modelPart;
                ++i;
            }
        }
        return false;
    }
    
    public static EmbeddedForeignKeyDescriptor buildEmbeddableForeignKeyDescriptor(final EmbeddableValuedModelPart embeddableValuedModelPart, final Value bootValueMapping, final ManagedMappingType keyDeclaringType, final TableGroupProducer keyDeclaringTableGroupProducer, final boolean inverse, final boolean[] insertable, final boolean[] updateable, final Dialect dialect, final MappingModelCreationProcess creationProcess) {
        return buildEmbeddableForeignKeyDescriptor(embeddableValuedModelPart, bootValueMapping, keyDeclaringType, keyDeclaringTableGroupProducer, null, inverse, insertable, updateable, dialect, creationProcess);
    }
    
    private static EmbeddedForeignKeyDescriptor buildEmbeddableForeignKeyDescriptor(final EmbeddableValuedModelPart embeddableValuedModelPart, final Value bootValueMapping, final ManagedMappingType keyDeclaringType, final TableGroupProducer keyDeclaringTableGroupProducer, String keyTableExpression, final boolean inverse, final boolean[] insertable, final boolean[] updateable, final Dialect dialect, final MappingModelCreationProcess creationProcess) {
        boolean hasConstraint;
        SelectableMappings keySelectableMappings;
        if (bootValueMapping instanceof Collection) {
            final Collection collectionBootValueMapping = (Collection)bootValueMapping;
            hasConstraint = ((SimpleValue)collectionBootValueMapping.getKey()).isConstrained();
            keyTableExpression = ((keyTableExpression != null) ? keyTableExpression : getTableIdentifierExpression(collectionBootValueMapping.getCollectionTable(), creationProcess));
            keySelectableMappings = SelectableMappingsImpl.from(keyTableExpression, collectionBootValueMapping.getKey(), getPropertyOrder(bootValueMapping, creationProcess), creationProcess.getCreationContext().getMetadata(), creationProcess.getCreationContext().getTypeConfiguration(), insertable, updateable, dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
        }
        else {
            if (bootValueMapping instanceof OneToMany) {
                hasConstraint = !bootValueMapping.isNullable();
            }
            else {
                hasConstraint = ((SimpleValue)bootValueMapping).isConstrained();
            }
            keyTableExpression = ((keyTableExpression != null) ? keyTableExpression : getTableIdentifierExpression(bootValueMapping.getTable(), creationProcess));
            keySelectableMappings = SelectableMappingsImpl.from(keyTableExpression, bootValueMapping, getPropertyOrder(bootValueMapping, creationProcess), creationProcess.getCreationContext().getMetadata(), creationProcess.getCreationContext().getTypeConfiguration(), insertable, updateable, dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
        }
        if (inverse) {
            return new EmbeddedForeignKeyDescriptor(embeddableValuedModelPart, createInverseModelPart(embeddableValuedModelPart, keyDeclaringType, keyDeclaringTableGroupProducer, keySelectableMappings, creationProcess), embeddableValuedModelPart.getContainingTableExpression(), embeddableValuedModelPart.getEmbeddableTypeDescriptor(), keyTableExpression, keySelectableMappings, hasConstraint, creationProcess);
        }
        return new EmbeddedForeignKeyDescriptor(createInverseModelPart(embeddableValuedModelPart, keyDeclaringType, keyDeclaringTableGroupProducer, keySelectableMappings, creationProcess), embeddableValuedModelPart, keyTableExpression, keySelectableMappings, embeddableValuedModelPart.getContainingTableExpression(), embeddableValuedModelPart.getEmbeddableTypeDescriptor(), hasConstraint, creationProcess);
    }
    
    public static int[] getPropertyOrder(final Value bootValueMapping, final MappingModelCreationProcess creationProcess) {
        ComponentType componentType;
        boolean sorted;
        if (bootValueMapping instanceof Collection) {
            final Collection collectionBootValueMapping = (Collection)bootValueMapping;
            componentType = (ComponentType)collectionBootValueMapping.getKey().getType();
            assert ((SortableValue)collectionBootValueMapping.getKey()).isSorted();
            sorted = ((SortableValue)collectionBootValueMapping.getKey()).isSorted();
        }
        else {
            final EntityType entityType = (EntityType)bootValueMapping.getType();
            final Type identifierOrUniqueKeyType = entityType.getIdentifierOrUniqueKeyType(creationProcess.getCreationContext().getMetadata());
            if (!(identifierOrUniqueKeyType instanceof ComponentType)) {
                return new int[] { 0 };
            }
            componentType = (ComponentType)identifierOrUniqueKeyType;
            if (bootValueMapping instanceof ToOne) {
                assert ((ToOne)bootValueMapping).isSorted();
                sorted = ((ToOne)bootValueMapping).isSorted();
            }
            else {
                sorted = true;
            }
        }
        if (!sorted && componentType.getOriginalPropertyOrder() != null) {
            return componentType.getOriginalPropertyOrder();
        }
        final int columnSpan = componentType.getColumnSpan(creationProcess.getCreationContext().getBootModel());
        final int[] propertyReordering = new int[columnSpan];
        for (int i = 0; i < columnSpan; ++i) {
            propertyReordering[i] = i;
        }
        return propertyReordering;
    }
    
    private static void setReferencedAttributeForeignKeyDescriptor(final AbstractAttributeMapping attributeMapping, final ToOneAttributeMapping referencedAttributeMapping, final EntityPersister referencedEntityDescriptor, final String referencedPropertyName, final Dialect dialect, final MappingModelCreationProcess creationProcess) {
        ForeignKeyDescriptor foreignKeyDescriptor = referencedAttributeMapping.getForeignKeyDescriptor();
        if (foreignKeyDescriptor == null) {
            final PersistentClass entityBinding = creationProcess.getCreationContext().getBootModel().getEntityBinding(referencedEntityDescriptor.getEntityName());
            final Property property = entityBinding.getRecursiveProperty(referencedPropertyName);
            interpretToOneKeyDescriptor(referencedAttributeMapping, property, (ToOne)property.getValue(), referencedAttributeMapping.getPropertyAccess(), dialect, creationProcess);
            foreignKeyDescriptor = referencedAttributeMapping.getForeignKeyDescriptor();
        }
        final EntityMappingType declaringEntityMapping = attributeMapping.findContainingEntityMapping();
        if (foreignKeyDescriptor.getTargetPart() instanceof EntityIdentifierMapping && foreignKeyDescriptor.getTargetPart() != declaringEntityMapping.getIdentifierMapping()) {
            attributeMapping.setForeignKeyDescriptor(foreignKeyDescriptor.withTargetPart(declaringEntityMapping.getIdentifierMapping()));
        }
        else {
            attributeMapping.setForeignKeyDescriptor(foreignKeyDescriptor);
        }
    }
    
    public static String getTableIdentifierExpression(final Table table, final MappingModelCreationProcess creationProcess) {
        if (table.getSubselect() != null) {
            return "( " + table.getSubselect() + " )";
        }
        return creationProcess.getCreationContext().getSqlStringGenerationContext().format(table.getQualifiedTableName());
    }
    
    public static String getTableIdentifierExpression(final Table table, final SessionFactoryImplementor sessionFactory) {
        if (table.getSubselect() != null) {
            return "( " + table.getSubselect() + " )";
        }
        return sessionFactory.getSqlStringGenerationContext().format(table.getQualifiedTableName());
    }
    
    private static CollectionPart interpretMapKey(final Collection bootValueMapping, final CollectionPersister collectionDescriptor, final String tableExpression, final String sqlAliasStem, final Dialect dialect, final MappingModelCreationProcess creationProcess) {
        assert bootValueMapping instanceof IndexedCollection;
        final IndexedCollection indexedCollection = (IndexedCollection)bootValueMapping;
        final Value bootMapKeyDescriptor = indexedCollection.getIndex();
        if (bootMapKeyDescriptor instanceof BasicValue) {
            final BasicValue basicValue = (BasicValue)bootMapKeyDescriptor;
            boolean insertable;
            boolean updatable;
            if (indexedCollection instanceof ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map && ((ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map)indexedCollection).getMapKeyPropertyName() != null) {
                insertable = false;
                updatable = false;
            }
            else {
                updatable = (insertable = (basicValue.isColumnInsertable(0) || basicValue.isColumnUpdateable(0)));
            }
            final SelectableMapping selectableMapping = SelectableMappingImpl.from(tableExpression, basicValue.getSelectables().get(0), basicValue.resolve().getJdbcMapping(), creationProcess.getCreationContext().getTypeConfiguration(), insertable, updatable, false, dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
            return new BasicValuedCollectionPart(collectionDescriptor, CollectionPart.Nature.INDEX, selectableMapping);
        }
        if (bootMapKeyDescriptor instanceof Component) {
            final Component component = (Component)bootMapKeyDescriptor;
            final CompositeType compositeType = component.getType();
            final EmbeddableMappingTypeImpl mappingType = EmbeddableMappingTypeImpl.from(component, compositeType, component.getColumnInsertability(), component.getColumnUpdateability(), inflightDescriptor -> new EmbeddedCollectionPart(collectionDescriptor, CollectionPart.Nature.INDEX, inflightDescriptor, component.getParentProperty(), tableExpression, sqlAliasStem), creationProcess);
            return (CollectionPart)mappingType.getEmbeddedValueMapping();
        }
        if (bootMapKeyDescriptor instanceof OneToMany || bootMapKeyDescriptor instanceof ToOne) {
            final EntityType indexEntityType = (EntityType)collectionDescriptor.getIndexType();
            final EntityPersister associatedEntity = creationProcess.getEntityPersister(indexEntityType.getAssociatedEntityName());
            EntityCollectionPart indexDescriptor;
            if (bootMapKeyDescriptor instanceof OneToMany) {
                indexDescriptor = new OneToManyCollectionPart(CollectionPart.Nature.INDEX, bootValueMapping, collectionDescriptor, associatedEntity, creationProcess);
            }
            else {
                indexDescriptor = new ManyToManyCollectionPart(CollectionPart.Nature.INDEX, bootValueMapping, collectionDescriptor, associatedEntity, creationProcess);
            }
            creationProcess.registerInitializationCallback("PluralAttributeMapping( " + bootValueMapping.getRole() + ") - index descriptor", () -> indexDescriptor.finishInitialization(collectionDescriptor, bootValueMapping, indexEntityType.getRHSUniqueKeyPropertyName(), creationProcess));
            return indexDescriptor;
        }
        throw new UnsupportedOperationException("Support for plural attributes with index type [" + bootMapKeyDescriptor + "] not yet implemented");
    }
    
    private static CollectionPart interpretElement(final Collection bootDescriptor, final String tableExpression, final CollectionPersister collectionDescriptor, final String sqlAliasStem, final Dialect dialect, final MappingModelCreationProcess creationProcess) {
        final Value element = bootDescriptor.getElement();
        if (element instanceof BasicValue) {
            final BasicValue basicElement = (BasicValue)element;
            final SelectableMapping selectableMapping = SelectableMappingImpl.from(tableExpression, basicElement.getSelectables().get(0), basicElement.resolve().getJdbcMapping(), creationProcess.getCreationContext().getTypeConfiguration(), basicElement.isColumnInsertable(0), basicElement.isColumnUpdateable(0), basicElement.isPartitionKey(), true, dialect, creationProcess.getSqmFunctionRegistry(), creationProcess.getCreationContext());
            return new BasicValuedCollectionPart(collectionDescriptor, CollectionPart.Nature.ELEMENT, selectableMapping);
        }
        if (element instanceof Component) {
            final Component component = (Component)element;
            final CompositeType compositeType = (CompositeType)collectionDescriptor.getElementType();
            final EmbeddableMappingTypeImpl mappingType = EmbeddableMappingTypeImpl.from(component, compositeType, component.getColumnInsertability(), component.getColumnUpdateability(), embeddableMappingType -> new EmbeddedCollectionPart(collectionDescriptor, CollectionPart.Nature.ELEMENT, embeddableMappingType, component.getParentProperty(), tableExpression, sqlAliasStem), creationProcess);
            return (CollectionPart)mappingType.getEmbeddedValueMapping();
        }
        if (element instanceof Any) {
            final Any anyBootMapping = (Any)element;
            final TypeConfiguration typeConfiguration = creationProcess.getCreationContext().getTypeConfiguration();
            final JavaTypeRegistry jtdRegistry = typeConfiguration.getJavaTypeRegistry();
            final JavaType<Object> baseJtd = jtdRegistry.getDescriptor(Object.class);
            return new DiscriminatedCollectionPart(CollectionPart.Nature.ELEMENT, collectionDescriptor, baseJtd, anyBootMapping, anyBootMapping.getType(), creationProcess);
        }
        if (element instanceof OneToMany || element instanceof ToOne) {
            final EntityType elementEntityType = (EntityType)collectionDescriptor.getElementType();
            final EntityPersister associatedEntity = creationProcess.getEntityPersister(elementEntityType.getAssociatedEntityName());
            EntityCollectionPart elementDescriptor;
            if (element instanceof OneToMany) {
                elementDescriptor = new OneToManyCollectionPart(CollectionPart.Nature.ELEMENT, bootDescriptor, collectionDescriptor, associatedEntity, ((OneToMany)element).getNotFoundAction(), creationProcess);
            }
            else {
                elementDescriptor = new ManyToManyCollectionPart(CollectionPart.Nature.ELEMENT, bootDescriptor, collectionDescriptor, associatedEntity, ((ManyToOne)element).getNotFoundAction(), creationProcess);
            }
            creationProcess.registerInitializationCallback("PluralAttributeMapping( " + elementDescriptor.getNavigableRole() + ") - element descriptor", () -> elementDescriptor.finishInitialization(collectionDescriptor, bootDescriptor, elementEntityType.getRHSUniqueKeyPropertyName(), creationProcess));
            return elementDescriptor;
        }
        throw new UnsupportedOperationException("Unexpected plural-attribute element type : " + element.getClass().getName());
    }
    
    public static EmbeddedAttributeMapping createInverseModelPart(final EmbeddableValuedModelPart modelPart, final ManagedMappingType keyDeclaringType, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final MappingModelCreationProcess creationProcess) {
        final EmbeddableMappingType embeddableTypeDescriptor = modelPart.getEmbeddableTypeDescriptor();
        if (modelPart instanceof NonAggregatedIdentifierMapping) {
            return new InverseNonAggregatedIdentifierMapping(keyDeclaringType, declaringTableGroupProducer, selectableMappings, (NonAggregatedIdentifierMapping)modelPart, embeddableTypeDescriptor, creationProcess);
        }
        if (modelPart instanceof VirtualModelPart) {
            return new VirtualEmbeddedAttributeMapping(keyDeclaringType, declaringTableGroupProducer, selectableMappings, modelPart, embeddableTypeDescriptor, creationProcess);
        }
        return new EmbeddedAttributeMapping(keyDeclaringType, declaringTableGroupProducer, selectableMappings, modelPart, embeddableTypeDescriptor, creationProcess);
    }
    
    public static Expression buildColumnReferenceExpression(final TableGroup tableGroup, final ModelPart modelPart, final SqlExpressionResolver sqlExpressionResolver, final SessionFactoryImplementor sessionFactory) {
        final int jdbcTypeCount = modelPart.getJdbcTypeCount();
        if (modelPart instanceof EmbeddableValuedModelPart) {
            final List<ColumnReference> columnReferences = new ArrayList<ColumnReference>(jdbcTypeCount);
            final String qualifier;
            modelPart.forEachSelectable((columnIndex, selection) -> {
                String qualifier2;
                if (tableGroup == null) {
                    qualifier2 = selection.getContainingTableExpression();
                }
                else {
                    qualifier2 = tableGroup.resolveTableReference(selection.getContainingTableExpression()).getIdentificationVariable();
                }
                ColumnReference colRef;
                if (sqlExpressionResolver == null) {
                    colRef = new ColumnReference(qualifier2, selection);
                }
                else {
                    colRef = (ColumnReference)sqlExpressionResolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(qualifier2, selection), sqlAstProcessingState -> new ColumnReference(qualifier, selection));
                }
                columnReferences.add(colRef);
                return;
            });
            return new SqlTuple(columnReferences, modelPart);
        }
        final BasicValuedModelPart basicPart = NullnessUtil.castNonNull(modelPart.asBasicValuedModelPart());
        String qualifier;
        if (tableGroup == null) {
            qualifier = basicPart.getContainingTableExpression();
        }
        else {
            qualifier = tableGroup.resolveTableReference(basicPart.getContainingTableExpression()).getIdentificationVariable();
        }
        if (sqlExpressionResolver == null) {
            return new ColumnReference(qualifier, basicPart);
        }
        return sqlExpressionResolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(qualifier, basicPart), sqlAstProcessingState -> new ColumnReference(qualifier, basicPart));
    }
    
    public static BasicType<?> resolveAggregateColumnBasicType(final MappingModelCreationProcess creationProcess, final NavigableRole navigableRole, final Column column) {
        if (column instanceof AggregateColumn) {
            final Component component = ((AggregateColumn)column).getComponent();
            final CompositeType compositeType = component.getType();
            final NavigableRole embeddableRole = navigableRole.append(CollectionPart.Nature.ELEMENT.getName());
            final EmbeddableMappingTypeImpl mappingType = EmbeddableMappingTypeImpl.from(component, compositeType, component.getColumnInsertability(), component.getColumnUpdateability(), inflightDescriptor -> new EmbeddableValuedModelPart() {
                final /* synthetic */ EmbeddableMappingType val$inflightDescriptor;
                final /* synthetic */ NavigableRole val$embeddableRole;
                
                @Override
                public EmbeddableMappingType getEmbeddableTypeDescriptor() {
                    return this.val$inflightDescriptor;
                }
                
                @Override
                public SqlTuple toSqlExpression(final TableGroup tableGroup, final Clause clause, final SqmToSqlAstConverter walker, final SqlAstCreationState sqlAstCreationState) {
                    return null;
                }
                
                @Override
                public String getContainingTableExpression() {
                    return "";
                }
                
                @Override
                public SqlAstJoinType getDefaultSqlAstJoinType(final TableGroup parentTableGroup) {
                    return null;
                }
                
                @Override
                public boolean isSimpleJoinPredicate(final Predicate predicate) {
                    return predicate == null;
                }
                
                @Override
                public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType sqlAstJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
                    return null;
                }
                
                @Override
                public TableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType sqlAstJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
                    return null;
                }
                
                @Override
                public String getSqlAliasStem() {
                    return "";
                }
                
                @Override
                public String getFetchableName() {
                    return CollectionPart.Nature.ELEMENT.getName();
                }
                
                @Override
                public int getFetchableKey() {
                    return 0;
                }
                
                @Override
                public FetchOptions getMappedFetchOptions() {
                    return null;
                }
                
                @Override
                public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
                    return null;
                }
                
                @Override
                public NavigableRole getNavigableRole() {
                    return this.val$embeddableRole;
                }
                
                @Override
                public String getPartName() {
                    return CollectionPart.Nature.ELEMENT.getName();
                }
                
                @Override
                public MappingType getPartMappingType() {
                    return this.val$inflightDescriptor;
                }
                
                @Override
                public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
                    return null;
                }
                
                @Override
                public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
                }
                
                @Override
                public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
                }
                
                @Override
                public EntityMappingType findContainingEntityMapping() {
                    return null;
                }
            }, creationProcess);
            return (BasicType)mappingType.getAggregateMapping().getJdbcMapping();
        }
        return null;
    }
    
    public static ToOneAttributeMapping buildSingularAssociationAttributeMapping(final String attrName, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final ManagedMappingType declaringType, final EntityPersister declaringEntityPersister, final EntityType attrType, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final MappingModelCreationProcess creationProcess) {
        return buildSingularAssociationAttributeMapping(attrName, navigableRole, stateArrayPosition, fetchableIndex, bootProperty, declaringType, declaringEntityPersister, attrType, propertyAccess, cascadeStyle, creationProcess, Function.identity());
    }
    
    public static ToOneAttributeMapping buildSingularAssociationAttributeMapping(final String attrName, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final Property bootProperty, final ManagedMappingType declaringType, final EntityPersister declaringEntityPersister, final EntityType attrType, final PropertyAccess propertyAccess, final CascadeStyle cascadeStyle, final MappingModelCreationProcess creationProcess, final Function<ToOneAttributeMapping, ToOneAttributeMapping> mappingConverter) {
        if (bootProperty.getValue() instanceof ToOne) {
            final ToOne value = (ToOne)bootProperty.getValue();
            final EntityPersister entityPersister = creationProcess.getEntityPersister(value.getReferencedEntityName());
            final AttributeMetadata attributeMetadata = getAttributeMetadata(bootProperty, attrType, propertyAccess, cascadeStyle, creationProcess);
            final SessionFactoryImplementor sessionFactory = creationProcess.getCreationContext().getSessionFactory();
            final AssociationType type = (AssociationType)bootProperty.getType();
            final FetchStyle fetchStyle = FetchOptionsHelper.determineFetchStyleByMetadata(bootProperty.getValue().getFetchMode(), type, sessionFactory);
            final String role = declaringType.getNavigableRole().toString() + "." + bootProperty.getName();
            final boolean lazy = value.isLazy();
            FetchTiming fetchTiming;
            if (lazy && entityPersister.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading()) {
                if (value.isUnwrapProxy()) {
                    fetchTiming = FetchOptionsHelper.determineFetchTiming(fetchStyle, type, lazy, role, sessionFactory);
                }
                else if (value instanceof ManyToOne && value.isNullable() && ((ManyToOne)value).isIgnoreNotFound()) {
                    fetchTiming = FetchTiming.IMMEDIATE;
                }
                else {
                    fetchTiming = FetchOptionsHelper.determineFetchTiming(fetchStyle, type, lazy, role, sessionFactory);
                }
            }
            else if (!lazy || (value instanceof OneToOne && value.isNullable()) || (value instanceof ManyToOne && value.isNullable() && ((ManyToOne)value).isIgnoreNotFound())) {
                fetchTiming = FetchTiming.IMMEDIATE;
                if (lazy && MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.isDebugEnabled()) {
                    MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.debugf("Forcing FetchTiming.IMMEDIATE for to-one association : %s.%s", declaringType.getNavigableRole(), bootProperty.getName());
                }
            }
            else {
                fetchTiming = FetchOptionsHelper.determineFetchTiming(fetchStyle, type, lazy, role, sessionFactory);
            }
            final ToOneAttributeMapping attributeMapping = mappingConverter.apply(new ToOneAttributeMapping(attrName, navigableRole, stateArrayPosition, fetchableIndex, (ToOne)bootProperty.getValue(), attributeMetadata, fetchTiming, fetchStyle, entityPersister, declaringType, declaringEntityPersister, propertyAccess));
            creationProcess.registerForeignKeyPostInitCallbacks("To-one key - " + navigableRole, () -> interpretToOneKeyDescriptor(attributeMapping, bootProperty, (ToOne)bootProperty.getValue(), null, creationProcess.getCreationContext().getDialect(), creationProcess));
            return attributeMapping;
        }
        throw new UnsupportedOperationException("AnyType support has not yet been implemented");
    }
    
    private static class CollectionMappingTypeImpl implements CollectionMappingType
    {
        private final JavaType<?> collectionJtd;
        private final CollectionSemantics<?, ?> semantics;
        
        public CollectionMappingTypeImpl(final JavaType<?> collectionJtd, final CollectionSemantics<?, ?> semantics) {
            this.collectionJtd = collectionJtd;
            this.semantics = semantics;
        }
        
        @Override
        public CollectionSemantics<?, ?> getCollectionSemantics() {
            return this.semantics;
        }
        
        @Override
        public JavaType<?> getMappedJavaType() {
            return this.collectionJtd;
        }
    }
}
