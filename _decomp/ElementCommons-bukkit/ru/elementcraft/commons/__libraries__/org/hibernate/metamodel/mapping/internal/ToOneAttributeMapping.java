// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.NullValueAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.CorrelatedTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SoftDeleteHelper;
import java.util.Objects;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.MappedByTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.PluralTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.JoinedSubclassEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.TreatedNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntityFetchJoinedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntityFetchSelectImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntityDelayedFetchImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityNameUse;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.domain.CircularBiDirectionalFetchImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.DotIdentifierSequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.domain.CircularFetchImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.VirtualModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EmbeddedComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.AbstractCollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasStemHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.LazyTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityAssociationMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityValuedFetchable;

public class ToOneAttributeMapping extends AbstractSingularAttributeMapping implements EntityValuedFetchable, EntityAssociationMapping, TableGroupJoinProducer, LazyTableGroup.ParentTableGroupUseChecker
{
    private final NavigableRole navigableRole;
    private final String sqlAliasStem;
    private final boolean isNullable;
    private final boolean isLazy;
    private final boolean isKeyTableNullable;
    private final boolean isInternalLoadNullable;
    private final NotFoundAction notFoundAction;
    private final boolean unwrapProxy;
    private final boolean isOptional;
    private final EntityMappingType entityMappingType;
    private final String referencedPropertyName;
    private final String targetKeyPropertyName;
    private final Set<String> targetKeyPropertyNames;
    private final Cardinality cardinality;
    private final boolean hasJoinTable;
    private final SelectablePath bidirectionalAttributePath;
    private final TableGroupProducer declaringTableGroupProducer;
    private ForeignKeyDescriptor foreignKeyDescriptor;
    private ForeignKeyDescriptor.Nature sideNature;
    private String identifyingColumnsTableExpression;
    private boolean canUseParentTableGroup;
    
    protected ToOneAttributeMapping(final ToOneAttributeMapping original) {
        super(original);
        this.navigableRole = original.navigableRole;
        this.isInternalLoadNullable = original.isInternalLoadNullable;
        this.notFoundAction = original.notFoundAction;
        this.unwrapProxy = original.unwrapProxy;
        this.isOptional = original.isOptional;
        this.entityMappingType = original.entityMappingType;
        this.referencedPropertyName = original.referencedPropertyName;
        this.targetKeyPropertyName = original.targetKeyPropertyName;
        this.cardinality = original.cardinality;
        this.hasJoinTable = original.hasJoinTable;
        this.bidirectionalAttributePath = original.bidirectionalAttributePath;
        this.declaringTableGroupProducer = original.declaringTableGroupProducer;
        this.isKeyTableNullable = original.isKeyTableNullable;
        this.sqlAliasStem = original.sqlAliasStem;
        this.targetKeyPropertyNames = original.targetKeyPropertyNames;
        this.isNullable = original.isNullable;
        this.isLazy = original.isLazy;
        this.foreignKeyDescriptor = original.foreignKeyDescriptor;
        this.sideNature = original.sideNature;
        this.identifyingColumnsTableExpression = original.identifyingColumnsTableExpression;
        this.canUseParentTableGroup = original.canUseParentTableGroup;
    }
    
    public ToOneAttributeMapping(final String name, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final ToOne bootValue, final AttributeMetadata attributeMetadata, final FetchOptions mappedFetchOptions, final EntityMappingType entityMappingType, final ManagedMappingType declaringType, final EntityPersister declaringEntityPersister, final PropertyAccess propertyAccess) {
        this(name, navigableRole, stateArrayPosition, fetchableIndex, bootValue, attributeMetadata, mappedFetchOptions.getTiming(), mappedFetchOptions.getStyle(), entityMappingType, declaringType, declaringEntityPersister, propertyAccess);
    }
    
    public ToOneAttributeMapping(final String name, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final ToOne bootValue, final AttributeMetadata attributeMetadata, final FetchTiming mappedFetchTiming, final FetchStyle mappedFetchStyle, final EntityMappingType entityMappingType, final ManagedMappingType declaringType, final EntityPersister declaringEntityPersister, final PropertyAccess propertyAccess) {
        super(name, stateArrayPosition, fetchableIndex, attributeMetadata, adjustFetchTiming(mappedFetchTiming, bootValue, entityMappingType), mappedFetchStyle, declaringType, propertyAccess);
        this.sqlAliasStem = SqlAliasStemHelper.INSTANCE.generateStemFromAttributeName(name);
        this.isNullable = bootValue.isNullable();
        this.isLazy = (navigableRole.getParent().getParent() == null && declaringEntityPersister.getBytecodeEnhancementMetadata().getLazyAttributesMetadata().isLazyAttribute(name));
        this.referencedPropertyName = bootValue.getReferencedPropertyName();
        this.unwrapProxy = bootValue.isUnwrapProxy();
        this.entityMappingType = entityMappingType;
        this.navigableRole = navigableRole;
        this.declaringTableGroupProducer = resolveDeclaringTableGroupProducer(declaringEntityPersister, navigableRole);
        if (bootValue instanceof ManyToOne) {
            final ManyToOne manyToOne = (ManyToOne)bootValue;
            this.notFoundAction = ((ManyToOne)bootValue).getNotFoundAction();
            if (manyToOne.isLogicalOneToOne()) {
                this.cardinality = Cardinality.LOGICAL_ONE_TO_ONE;
            }
            else {
                this.cardinality = Cardinality.MANY_TO_ONE;
            }
            final PersistentClass entityBinding = manyToOne.getMetadata().getEntityBinding(manyToOne.getReferencedEntityName());
            if (this.referencedPropertyName == null) {
                SelectablePath bidirectionalAttributeName = null;
                final String propertyPath = (bootValue.getPropertyName() == null) ? name : bootValue.getPropertyName();
                if (this.cardinality == Cardinality.LOGICAL_ONE_TO_ONE) {
                    boolean hasJoinTable = false;
                    for (final Join join : entityBinding.getJoinClosure()) {
                        if (join.getPersistentClass().getEntityName().equals(entityBinding.getEntityName()) && join.getPropertySpan() == 1 && join.getTable() == manyToOne.getTable() && equal(join.getKey(), manyToOne)) {
                            bidirectionalAttributeName = SelectablePath.parse(join.getPropertyIterator().next().getName());
                            hasJoinTable = true;
                            break;
                        }
                    }
                    if (bidirectionalAttributeName == null) {
                        bidirectionalAttributeName = this.findBidirectionalOneToOneAttributeName(propertyPath, declaringType, null, entityBinding.getPropertyClosure());
                    }
                    this.hasJoinTable = hasJoinTable;
                }
                else {
                    this.hasJoinTable = false;
                    bidirectionalAttributeName = findBidirectionalOneToManyAttributeName(propertyPath, declaringType, null, entityBinding.getPropertyClosure());
                }
                this.bidirectionalAttributePath = bidirectionalAttributeName;
            }
            else {
                final Property property = entityBinding.getProperty(this.referencedPropertyName);
                this.hasJoinTable = (this.cardinality == Cardinality.LOGICAL_ONE_TO_ONE && property != null && property.getValue() instanceof ManyToOne && ((ManyToOne)property.getValue()).isLogicalOneToOne());
                this.bidirectionalAttributePath = ((property != null && property.getValue().getType() instanceof EntityType) ? SelectablePath.parse(this.referencedPropertyName) : null);
            }
            if (bootValue.isNullable()) {
                this.isKeyTableNullable = true;
            }
            else {
                final String targetTableName = MappingModelCreationHelper.getTableIdentifierExpression(manyToOne.getTable(), declaringEntityPersister.getFactory());
                if (CollectionPart.Nature.fromNameExact(navigableRole.getParent().getLocalName()) != null) {
                    final PluralAttributeMapping pluralAttribute = (PluralAttributeMapping)declaringEntityPersister.findByPath(navigableRole.getParent().getParent().getFullPath().substring(declaringEntityPersister.getNavigableRole().getFullPath().length() + 1));
                    assert pluralAttribute != null;
                    final AbstractCollectionPersister persister = (AbstractCollectionPersister)pluralAttribute.getCollectionDescriptor();
                    this.isKeyTableNullable = !persister.getTableName().equals(targetTableName);
                }
                else {
                    final AbstractEntityPersister persister2 = (AbstractEntityPersister)declaringEntityPersister;
                    final int tableIndex = ArrayHelper.indexOf(persister2.getTableNames(), targetTableName);
                    this.isKeyTableNullable = persister2.isNullableTable(tableIndex);
                }
            }
            this.isOptional = ((ManyToOne)bootValue).isIgnoreNotFound();
            this.isInternalLoadNullable = ((this.isNullable && bootValue.isForeignKeyEnabled()) || this.hasNotFoundAction());
        }
        else {
            assert bootValue instanceof OneToOne;
            this.cardinality = Cardinality.ONE_TO_ONE;
            this.hasJoinTable = false;
            final OneToOne oneToOne = (OneToOne)bootValue;
            if (oneToOne.getMappedByProperty() == null) {
                this.bidirectionalAttributePath = SelectablePath.parse(this.referencedPropertyName);
            }
            else {
                this.bidirectionalAttributePath = SelectablePath.parse(oneToOne.getMappedByProperty());
            }
            this.notFoundAction = null;
            this.isKeyTableNullable = this.isNullable();
            this.isOptional = !bootValue.isConstrained();
            this.isInternalLoadNullable = this.isNullable();
        }
        if (entityMappingType.getSoftDeleteMapping() != null && this.getTiming() == FetchTiming.DELAYED) {
            throw new UnsupportedMappingException(String.format(Locale.ROOT, "To-one attribute (%s.%s) cannot be mapped as LAZY as its associated entity is defined with @SoftDelete", declaringType.getPartName(), this.getAttributeName()));
        }
        if (this.referencedPropertyName == null) {
            final Set<String> targetKeyPropertyNames = new HashSet<String>(2);
            targetKeyPropertyNames.add("{id}");
            final PersistentClass entityBinding = bootValue.getBuildingContext().getMetadataCollector().getEntityBinding(entityMappingType.getEntityName());
            Type propertyType;
            if (entityBinding.getIdentifierMapper() == null) {
                propertyType = entityBinding.getIdentifier().getType();
            }
            else {
                propertyType = entityBinding.getIdentifierMapper().getType();
            }
            if (entityBinding.getIdentifierProperty() == null) {
                final ComponentType compositeType;
                if (propertyType instanceof ComponentType && (compositeType = (ComponentType)propertyType).isEmbedded() && compositeType.getPropertyNames().length == 1) {
                    addPrefixedPropertyPaths(targetKeyPropertyNames, this.targetKeyPropertyName = compositeType.getPropertyNames()[0], compositeType.getSubtypes()[0], declaringEntityPersister.getFactory());
                    addPrefixedPropertyNames(targetKeyPropertyNames, "{id}", propertyType, declaringEntityPersister.getFactory());
                }
                else {
                    this.targetKeyPropertyName = "{id}";
                    addPrefixedPropertyPaths(targetKeyPropertyNames, null, propertyType, declaringEntityPersister.getFactory());
                }
            }
            else {
                addPrefixedPropertyPaths(targetKeyPropertyNames, this.targetKeyPropertyName = entityBinding.getIdentifierProperty().getName(), propertyType, declaringEntityPersister.getFactory());
            }
            this.targetKeyPropertyNames = targetKeyPropertyNames;
        }
        else {
            final PersistentClass entityBinding2 = bootValue.getBuildingContext().getMetadataCollector().getEntityBinding(entityMappingType.getEntityName());
            final Type propertyType2 = entityBinding2.getRecursiveProperty(this.referencedPropertyName).getType();
            if (bootValue.isReferenceToPrimaryKey()) {
                this.targetKeyPropertyName = this.referencedPropertyName;
                final Set<String> targetKeyPropertyNames2 = new HashSet<String>(3);
                addPrefixedPropertyNames(targetKeyPropertyNames2, this.targetKeyPropertyName, propertyType2, declaringEntityPersister.getFactory());
                addPrefixedPropertyNames(targetKeyPropertyNames2, null, bootValue.getType(), declaringEntityPersister.getFactory());
                this.targetKeyPropertyNames = targetKeyPropertyNames2;
            }
            else {
                final ComponentType compositeType2;
                if (propertyType2 instanceof ComponentType && (compositeType2 = (ComponentType)propertyType2).isEmbedded() && compositeType2.getPropertyNames().length == 1) {
                    final Set<String> targetKeyPropertyNames3 = new HashSet<String>(2);
                    addPrefixedPropertyPaths(targetKeyPropertyNames3, this.targetKeyPropertyName = compositeType2.getPropertyNames()[0], compositeType2.getSubtypes()[0], declaringEntityPersister.getFactory());
                    addPrefixedPropertyNames(targetKeyPropertyNames3, "{id}", propertyType2, declaringEntityPersister.getFactory());
                    this.targetKeyPropertyNames = targetKeyPropertyNames3;
                }
                else {
                    final Set<String> targetKeyPropertyNames3 = new HashSet<String>(2);
                    this.targetKeyPropertyName = this.referencedPropertyName;
                    final String mapsIdAttributeName;
                    if ((mapsIdAttributeName = findMapsIdPropertyName(entityMappingType, this.referencedPropertyName)) != null) {
                        addPrefixedPropertyPaths(targetKeyPropertyNames3, mapsIdAttributeName, entityMappingType.getEntityPersister().getIdentifierType(), declaringEntityPersister.getFactory());
                    }
                    addPrefixedPropertyNames(targetKeyPropertyNames3, this.targetKeyPropertyName, propertyType2, declaringEntityPersister.getFactory());
                    addPrefixedPropertyNames(targetKeyPropertyNames3, "{fk}", propertyType2, declaringEntityPersister.getFactory());
                    this.targetKeyPropertyNames = targetKeyPropertyNames3;
                }
            }
        }
    }
    
    private static SelectablePath findBidirectionalOneToManyAttributeName(final String propertyPath, final ManagedMappingType declaringType, final SelectablePath parentSelectablePath, final Collection<Property> properties) {
        for (final Property property : properties) {
            final Value value = property.getValue();
            if (value instanceof Component) {
                final SelectablePath bidirectionalAttributeName = findBidirectionalOneToManyAttributeName(propertyPath, declaringType, (parentSelectablePath == null) ? SelectablePath.parse(property.getName()) : parentSelectablePath.append(property.getName()), ((Component)value).getProperties());
                if (bidirectionalAttributeName != null) {
                    return bidirectionalAttributeName;
                }
            }
            if (value instanceof ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection) {
                final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection collection = (ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection)value;
                if (propertyPath.equals(collection.getMappedByProperty()) && collection.getElement().getType().getName().equals(declaringType.getJavaType().getTypeName())) {
                    return (parentSelectablePath == null) ? SelectablePath.parse(property.getName()) : parentSelectablePath.append(property.getName());
                }
                continue;
            }
        }
        return null;
    }
    
    private SelectablePath findBidirectionalOneToOneAttributeName(final String propertyPath, final ManagedMappingType declaringType, final SelectablePath parentSelectablePath, final Collection<Property> properties) {
        for (final Property property : properties) {
            final Value value = property.getValue();
            if (value instanceof Component) {
                final SelectablePath bidirectionalAttributeName = this.findBidirectionalOneToOneAttributeName(propertyPath, declaringType, (parentSelectablePath == null) ? SelectablePath.parse(property.getName()) : parentSelectablePath.append(property.getName()), ((Component)value).getProperties());
                if (bidirectionalAttributeName != null) {
                    return bidirectionalAttributeName;
                }
                continue;
            }
            else {
                if (!(value instanceof OneToOne)) {
                    continue;
                }
                final OneToOne oneToOne = (OneToOne)value;
                if (this.declaringTableGroupProducer.getNavigableRole().getLocalName().equals(oneToOne.getReferencedEntityName()) && propertyPath.equals(oneToOne.getMappedByProperty()) && oneToOne.getReferencedEntityName().equals(declaringType.getJavaType().getTypeName())) {
                    return (parentSelectablePath == null) ? SelectablePath.parse(property.getName()) : parentSelectablePath.append(property.getName());
                }
                continue;
            }
        }
        return null;
    }
    
    private static FetchTiming adjustFetchTiming(final FetchTiming mappedFetchTiming, final ToOne bootValue, final EntityMappingType entityMappingType) {
        if (bootValue instanceof ManyToOne && ((ManyToOne)bootValue).getNotFoundAction() != null) {
            return FetchTiming.IMMEDIATE;
        }
        return mappedFetchTiming;
    }
    
    private static TableGroupProducer resolveDeclaringTableGroupProducer(final EntityPersister declaringEntityPersister, final NavigableRole navigableRole) {
        NavigableRole parentRole = navigableRole.getParent();
        String collectionRole = null;
        do {
            final CollectionPart.Nature nature = CollectionPart.Nature.fromNameExact(parentRole.getLocalName());
            if (nature != null) {
                collectionRole = parentRole.getParent().getFullPath();
                break;
            }
            parentRole = parentRole.getParent();
        } while (parentRole != null);
        if (collectionRole != null) {
            return declaringEntityPersister.getFactory().getMappingMetamodel().findCollectionDescriptor(collectionRole).getAttributeMapping();
        }
        return declaringEntityPersister;
    }
    
    private ToOneAttributeMapping(final ToOneAttributeMapping original, final ManagedMappingType declaringType, final TableGroupProducer declaringTableGroupProducer) {
        super(original.getAttributeName(), original.getStateArrayPosition(), original.getFetchableKey(), original.getAttributeMetadata(), original, declaringType, original.getPropertyAccess());
        this.navigableRole = original.navigableRole;
        this.sqlAliasStem = original.sqlAliasStem;
        this.isNullable = original.isNullable;
        this.isLazy = original.isLazy;
        this.isKeyTableNullable = original.isKeyTableNullable;
        this.isOptional = original.isOptional;
        this.notFoundAction = original.notFoundAction;
        this.unwrapProxy = original.unwrapProxy;
        this.entityMappingType = original.entityMappingType;
        this.referencedPropertyName = original.referencedPropertyName;
        this.targetKeyPropertyName = original.targetKeyPropertyName;
        this.targetKeyPropertyNames = original.targetKeyPropertyNames;
        this.cardinality = original.cardinality;
        this.hasJoinTable = original.hasJoinTable;
        this.bidirectionalAttributePath = original.bidirectionalAttributePath;
        this.declaringTableGroupProducer = declaringTableGroupProducer;
        this.isInternalLoadNullable = original.isInternalLoadNullable;
    }
    
    private static boolean equal(final Value lhsValue, final Value rhsValue) {
        final List<Selectable> lhsColumns = lhsValue.getSelectables();
        final List<Selectable> rhsColumns = rhsValue.getSelectables();
        if (lhsColumns.size() != rhsColumns.size()) {
            return false;
        }
        for (int i = 0; i < lhsColumns.size(); ++i) {
            final Selectable lhs = lhsColumns.get(i);
            final Selectable rhs = rhsColumns.get(i);
            if (!lhs.getText().equals(rhs.getText())) {
                return false;
            }
        }
        return true;
    }
    
    static String findMapsIdPropertyName(final EntityMappingType entityMappingType, final String referencedPropertyName) {
        final AbstractEntityPersister persister = (AbstractEntityPersister)entityMappingType.getEntityPersister();
        if (Arrays.equals(persister.getKeyColumnNames(), persister.getPropertyColumnNames(referencedPropertyName))) {
            return persister.getIdentifierPropertyName();
        }
        return null;
    }
    
    public static void addPrefixedPropertyPaths(final Set<String> targetKeyPropertyNames, final String prefix, final Type type, final SessionFactoryImplementor factory) {
        addPrefixedPropertyNames(targetKeyPropertyNames, prefix, type, factory);
        addPrefixedPropertyNames(targetKeyPropertyNames, "{fk}", type, factory);
        addPrefixedPropertyNames(targetKeyPropertyNames, "{id}", type, factory);
    }
    
    public static void addPrefixedPropertyNames(final Set<String> targetKeyPropertyNames, final String prefix, final Type type, final SessionFactoryImplementor factory) {
        if (prefix != null) {
            targetKeyPropertyNames.add(prefix);
        }
        if (type instanceof ComponentType) {
            final CompositeType componentType = (CompositeType)type;
            final String[] propertyNames = componentType.getPropertyNames();
            final Type[] componentTypeSubtypes = componentType.getSubtypes();
            for (int i = 0, propertyNamesLength = propertyNames.length; i < propertyNamesLength; ++i) {
                String newPrefix;
                if (prefix == null) {
                    newPrefix = propertyNames[i];
                }
                else {
                    newPrefix = prefix + "." + propertyNames[i];
                }
                addPrefixedPropertyNames(targetKeyPropertyNames, newPrefix, componentTypeSubtypes[i], factory);
            }
        }
        else if (type instanceof EntityType) {
            final EntityType entityType = (EntityType)type;
            final Type identifierOrUniqueKeyType = entityType.getIdentifierOrUniqueKeyType(factory);
            String propertyName;
            if (entityType.isReferenceToPrimaryKey()) {
                propertyName = entityType.getAssociatedEntityPersister(factory).getIdentifierPropertyName();
            }
            else if (identifierOrUniqueKeyType instanceof EmbeddedComponentType) {
                propertyName = null;
            }
            else {
                propertyName = entityType.getRHSUniqueKeyPropertyName();
            }
            String newPrefix2;
            String newPkPrefix;
            String newFkPrefix;
            if (prefix == null) {
                newPrefix2 = propertyName;
                newPkPrefix = "{id}";
                newFkPrefix = "{fk}";
            }
            else if (propertyName == null) {
                newPrefix2 = prefix;
                newPkPrefix = prefix + ".{id}";
                newFkPrefix = prefix + ".{fk}";
            }
            else {
                newPrefix2 = prefix + "." + propertyName;
                newPkPrefix = prefix + ".{id}";
                newFkPrefix = prefix + ".{fk}";
            }
            addPrefixedPropertyNames(targetKeyPropertyNames, newPrefix2, identifierOrUniqueKeyType, factory);
            addPrefixedPropertyNames(targetKeyPropertyNames, newPkPrefix, identifierOrUniqueKeyType, factory);
            addPrefixedPropertyNames(targetKeyPropertyNames, newFkPrefix, identifierOrUniqueKeyType, factory);
            if (identifierOrUniqueKeyType instanceof EmbeddedComponentType) {
                String newEmbeddedPkPrefix;
                String newEmbeddedFkPrefix;
                if (prefix == null) {
                    newEmbeddedPkPrefix = "{id}";
                    newEmbeddedFkPrefix = "{fk}";
                }
                else {
                    newEmbeddedPkPrefix = prefix + ".{id}";
                    newEmbeddedFkPrefix = prefix + ".{fk}";
                }
                addPrefixedPropertyNames(targetKeyPropertyNames, newEmbeddedPkPrefix, identifierOrUniqueKeyType, factory);
                addPrefixedPropertyNames(targetKeyPropertyNames, newEmbeddedFkPrefix, identifierOrUniqueKeyType, factory);
            }
        }
    }
    
    public ToOneAttributeMapping copy(final ManagedMappingType declaringType, final TableGroupProducer declaringTableGroupProducer) {
        return new ToOneAttributeMapping(this, declaringType, declaringTableGroupProducer);
    }
    
    public void setForeignKeyDescriptor(final ForeignKeyDescriptor foreignKeyDescriptor) {
        assert this.identifyingColumnsTableExpression != null;
        this.foreignKeyDescriptor = foreignKeyDescriptor;
        if (this.cardinality == Cardinality.ONE_TO_ONE && this.bidirectionalAttributePath != null) {
            this.sideNature = ForeignKeyDescriptor.Nature.TARGET;
        }
        else {
            this.sideNature = (foreignKeyDescriptor.getAssociationKey().getTable().equals(this.identifyingColumnsTableExpression) ? ForeignKeyDescriptor.Nature.KEY : ForeignKeyDescriptor.Nature.TARGET);
        }
        final boolean forceJoin = this.hasNotFoundAction() || this.entityMappingType.getSoftDeleteMapping() != null || (this.cardinality == Cardinality.ONE_TO_ONE && this.isNullable());
        this.canUseParentTableGroup = (!forceJoin && this.sideNature == ForeignKeyDescriptor.Nature.KEY && this.declaringTableGroupProducer.containsTableReference(this.identifyingColumnsTableExpression));
    }
    
    public String getIdentifyingColumnsTableExpression() {
        return this.identifyingColumnsTableExpression;
    }
    
    public void setIdentifyingColumnsTableExpression(final String tableExpression) {
        this.identifyingColumnsTableExpression = tableExpression;
    }
    
    @Override
    public ForeignKeyDescriptor getForeignKeyDescriptor() {
        return this.foreignKeyDescriptor;
    }
    
    @Override
    public ForeignKeyDescriptor.Nature getSideNature() {
        return this.sideNature;
    }
    
    @Override
    public boolean isReferenceToPrimaryKey() {
        return this.foreignKeyDescriptor.getSide(this.sideNature.inverse()).getModelPart().isEntityIdentifierMapping();
    }
    
    @Override
    public boolean isFkOptimizationAllowed() {
        return this.canUseParentTableGroup;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return this.foreignKeyDescriptor.hasPartitionedSelectionMapping();
    }
    
    public String getReferencedPropertyName() {
        return this.referencedPropertyName;
    }
    
    public String getTargetKeyPropertyName() {
        return this.targetKeyPropertyName;
    }
    
    @Override
    public Set<String> getTargetKeyPropertyNames() {
        return this.targetKeyPropertyNames;
    }
    
    public Cardinality getCardinality() {
        return this.cardinality;
    }
    
    public boolean hasJoinTable() {
        return this.hasJoinTable;
    }
    
    @Override
    public EntityMappingType getMappedType() {
        return this.getEntityMappingType();
    }
    
    @Override
    public EntityMappingType getEntityMappingType() {
        return this.entityMappingType;
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public ModelPart findSubPart(final String name) {
        return this.findSubPart(name, null);
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType targetType) {
        if (!this.canUseParentTableGroup || !this.targetKeyPropertyNames.contains(name)) {
            return super.findSubPart(name, targetType);
        }
        ModelPart fkPart;
        if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
            fkPart = this.foreignKeyDescriptor.getKeyPart();
        }
        else {
            fkPart = this.foreignKeyDescriptor.getTargetPart();
        }
        if (fkPart instanceof EmbeddableValuedModelPart && fkPart instanceof VirtualModelPart && !"{id}".equals(name) && !"{fk}".equals(name) && !"{fk-target}".equals(name) && !fkPart.getPartName().equals(name)) {
            return ((ModelPartContainer)fkPart).findSubPart(name, targetType);
        }
        return fkPart;
    }
    
    @Override
    public Fetch resolveCircularFetch(final NavigablePath fetchablePath, final FetchParent fetchParent, final FetchTiming fetchTiming, final DomainResultCreationState creationState) {
        final AssociationKey associationKey = this.foreignKeyDescriptor.getAssociationKey();
        final boolean associationKeyVisited = creationState.isAssociationKeyVisited(associationKey);
        if (!associationKeyVisited && this.bidirectionalAttributePath == null) {
            return null;
        }
        if (!associationKeyVisited && creationState.isRegisteringVisitedAssociationKeys()) {
            return null;
        }
        NavigablePath parentNavigablePath = fetchablePath.getParent();
        assert parentNavigablePath.equals(fetchParent.getNavigablePath());
        if (parentNavigablePath.getLocalName().equals("{fk}") || parentNavigablePath.getLocalName().equals("{fk-target}")) {
            return null;
        }
        ModelPart parentModelPart = creationState.resolveModelPart(parentNavigablePath);
        if (parentModelPart instanceof EmbeddedIdentifierMappingImpl) {
            while (parentNavigablePath instanceof EntityIdentifierNavigablePath) {
                parentNavigablePath = parentNavigablePath.getParent();
                assert parentNavigablePath != null;
                parentModelPart = creationState.resolveModelPart(parentNavigablePath);
            }
        }
        while (parentModelPart instanceof EmbeddableValuedFetchable) {
            parentNavigablePath = parentNavigablePath.getParent();
            assert parentNavigablePath != null;
            parentModelPart = creationState.resolveModelPart(parentNavigablePath);
        }
        if (this.isBidirectionalAttributeName(parentNavigablePath, parentModelPart, fetchablePath, creationState)) {
            return this.createCircularBiDirectionalFetch(fetchablePath, fetchParent, parentNavigablePath, fetchTiming, creationState);
        }
        final TableGroup parentTableGroup = creationState.getSqlAstCreationState().getFromClauseAccess().getTableGroup(fetchParent.getNavigablePath());
        assert !creationState.isResolvingCircularFetch();
        DomainResult<?> foreignKeyDomainResult;
        try {
            creationState.setResolvingCircularFetch(true);
            if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
                foreignKeyDomainResult = this.foreignKeyDescriptor.createKeyDomainResult(fetchablePath, this.createTableGroupForDelayedFetch(fetchablePath, parentTableGroup, null, creationState), fetchParent, creationState);
            }
            else {
                foreignKeyDomainResult = this.foreignKeyDescriptor.createTargetDomainResult(fetchablePath, parentTableGroup, fetchParent, creationState);
            }
        }
        finally {
            creationState.setResolvingCircularFetch(false);
        }
        return new CircularFetchImpl(this, fetchTiming, fetchablePath, fetchParent, this.isSelectByUniqueKey(this.sideNature), parentNavigablePath, foreignKeyDomainResult, creationState);
    }
    
    protected boolean isBidirectionalAttributeName(final NavigablePath parentNavigablePath, final ModelPart parentModelPart, final NavigablePath fetchablePath, final DomainResultCreationState creationState) {
        if (this.bidirectionalAttributePath == null) {
            if (parentModelPart instanceof ToOneAttributeMapping) {
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)parentModelPart;
                if (toOneAttributeMapping.bidirectionalAttributePath != null) {
                    return toOneAttributeMapping.isBidirectionalAttributeName(fetchablePath, this, parentNavigablePath, creationState);
                }
            }
            else {
                if (parentModelPart instanceof PluralAttributeMapping) {
                    return parentNavigablePath.getParent() != null && ((PluralAttributeMapping)parentModelPart).isBidirectionalAttributeName(fetchablePath, this);
                }
                if (parentModelPart instanceof EntityCollectionPart) {
                    NavigablePath parentOfParent = parentNavigablePath.getParent();
                    if (parentOfParent instanceof EntityIdentifierNavigablePath) {
                        parentOfParent = parentOfParent.getParent();
                    }
                    return parentOfParent.getParent() != null && ((PluralAttributeMapping)creationState.resolveModelPart(parentOfParent)).isBidirectionalAttributeName(fetchablePath, this);
                }
            }
            return false;
        }
        if (this.isParentEmbeddedCollectionPart(creationState, parentNavigablePath.getParent())) {
            return false;
        }
        if (this.cardinality == Cardinality.MANY_TO_ONE) {
            final NavigablePath grandparentNavigablePath = parentNavigablePath.getParent();
            if (!parentNavigablePath.getLocalName().equals(CollectionPart.Nature.ELEMENT.getName()) || grandparentNavigablePath == null || !grandparentNavigablePath.isSuffix(this.bidirectionalAttributePath)) {
                return false;
            }
            final NavigablePath parentPath = grandparentNavigablePath.getParent();
            if (parentPath == null) {
                return grandparentNavigablePath.getFullPath().equals(this.entityMappingType.findByPath(this.bidirectionalAttributePath).getNavigableRole().getFullPath());
            }
            if (parentPath.getParent() == null) {
                final String entityName = this.entityMappingType.getPartName();
                return parentPath.getFullPath().startsWith(entityName) && (parentPath.getFullPath().length() == entityName.length() || parentPath.getFullPath().charAt(entityName.length()) == '(');
            }
            return parentPath.getLocalName().equals(this.navigableRole.getLocalName());
        }
        else {
            NavigablePath navigablePath = parentNavigablePath.trimSuffix(this.bidirectionalAttributePath);
            if (navigablePath != null) {
                final String localName = navigablePath.getLocalName();
                if (localName.equals("{id}") || localName.equals("{fk}") || localName.equals("{fk-target}")) {
                    navigablePath = navigablePath.getParent();
                }
                return creationState.resolveModelPart(navigablePath).getPartMappingType() == this.entityMappingType;
            }
            return false;
        }
    }
    
    private boolean isParentEmbeddedCollectionPart(final DomainResultCreationState creationState, NavigablePath parentNavigablePath) {
        while (parentNavigablePath != null) {
            final ModelPart parentModelPart = creationState.resolveModelPart(parentNavigablePath);
            if (parentModelPart instanceof EmbeddedCollectionPart) {
                return true;
            }
            if (!(parentModelPart instanceof EmbeddableValuedModelPart)) {
                return false;
            }
            parentNavigablePath = parentNavigablePath.getParent();
        }
        return false;
    }
    
    private Fetch createCircularBiDirectionalFetch(final NavigablePath fetchablePath, final FetchParent fetchParent, final NavigablePath parentNavigablePath, final FetchTiming fetchTiming, final DomainResultCreationState creationState) {
        FetchParent realFetchParent;
        for (realFetchParent = fetchParent; realFetchParent.getNavigablePath() != parentNavigablePath; realFetchParent = ((Fetch)fetchParent).getFetchParent()) {}
        NavigablePath referencedNavigablePath;
        boolean hasBidirectionalFetchParent;
        if (parentNavigablePath.getParent() == null) {
            referencedNavigablePath = parentNavigablePath;
            hasBidirectionalFetchParent = true;
        }
        else if (CollectionPart.Nature.fromNameExact(parentNavigablePath.getLocalName()) != null) {
            referencedNavigablePath = this.getReferencedNavigablePath(creationState, parentNavigablePath.getParent());
            hasBidirectionalFetchParent = (fetchParent instanceof Fetch && ((Fetch)fetchParent).getFetchParent() instanceof Fetch);
        }
        else {
            referencedNavigablePath = this.getReferencedNavigablePath(creationState, parentNavigablePath);
            hasBidirectionalFetchParent = (fetchParent instanceof Fetch);
        }
        if (referencedNavigablePath != null) {
            DomainResult<?> keyDomainResult;
            if (this.sideNature == ForeignKeyDescriptor.Nature.KEY && !this.isKeyTableNullable) {
                keyDomainResult = this.foreignKeyDescriptor.createKeyDomainResult(fetchablePath, this.createTableGroupForDelayedFetch(fetchablePath, creationState.getSqlAstCreationState().getFromClauseAccess().findTableGroup(realFetchParent.getNavigablePath()), null, creationState), fetchParent, creationState);
            }
            else {
                keyDomainResult = null;
            }
            if (hasBidirectionalFetchParent) {
                return new CircularBiDirectionalFetchImpl(FetchTiming.IMMEDIATE, fetchablePath, fetchParent, this, referencedNavigablePath, keyDomainResult);
            }
            final FromClauseAccess fromClauseAccess = creationState.getSqlAstCreationState().getFromClauseAccess();
            final TableGroup tableGroup = fromClauseAccess.getTableGroup(referencedNavigablePath);
            fromClauseAccess.registerTableGroup(fetchablePath, tableGroup);
            creationState.getSqlAstCreationState().registerEntityNameUsage(tableGroup, EntityNameUse.PROJECTION, this.entityMappingType.getEntityName());
            return this.buildEntityFetchJoined(fetchParent, this, tableGroup, keyDomainResult, false, fetchablePath, creationState);
        }
        else {
            final FromClauseAccess fromClauseAccess2 = creationState.getSqlAstCreationState().getFromClauseAccess();
            final TableGroup parentTableGroup = fromClauseAccess2.getTableGroup(parentNavigablePath);
            DomainResult<?> domainResult;
            if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
                domainResult = this.foreignKeyDescriptor.createKeyDomainResult(fetchablePath, this.createTableGroupForDelayedFetch(fetchablePath, parentTableGroup, null, creationState), fetchParent, creationState);
            }
            else {
                domainResult = this.foreignKeyDescriptor.createTargetDomainResult(fetchablePath, parentTableGroup, fetchParent, creationState);
            }
            if (fetchTiming == FetchTiming.IMMEDIATE) {
                return this.buildEntityFetchSelect(fetchParent, this, fetchablePath, domainResult, this.isSelectByUniqueKey(this.sideNature), false, creationState);
            }
            if (this.entityMappingType.isConcreteProxy() && this.sideNature == ForeignKeyDescriptor.Nature.TARGET) {
                this.createTableGroupForDelayedFetch(fetchablePath, parentTableGroup, null, creationState);
            }
            return this.buildEntityDelayedFetch(fetchParent, this, fetchablePath, domainResult, this.isSelectByUniqueKey(this.sideNature), creationState);
        }
    }
    
    protected EntityFetch buildEntityDelayedFetch(final FetchParent fetchParent, final ToOneAttributeMapping fetchedAttribute, final NavigablePath navigablePath, final DomainResult<?> keyResult, final boolean selectByUniqueKey, final DomainResultCreationState creationState) {
        return new EntityDelayedFetchImpl(fetchParent, fetchedAttribute, navigablePath, keyResult, selectByUniqueKey, creationState);
    }
    
    protected EntityFetch buildEntityFetchSelect(final FetchParent fetchParent, final ToOneAttributeMapping fetchedAttribute, final NavigablePath navigablePath, final DomainResult<?> keyResult, final boolean selectByUniqueKey, final boolean isAffectedByFilter, final DomainResultCreationState creationState) {
        return new EntityFetchSelectImpl(fetchParent, fetchedAttribute, navigablePath, keyResult, selectByUniqueKey, isAffectedByFilter, creationState);
    }
    
    protected EntityFetch buildEntityFetchJoined(final FetchParent fetchParent, final ToOneAttributeMapping toOneMapping, final TableGroup tableGroup, final DomainResult<?> keyResult, final boolean isAffectedByFilter, final NavigablePath navigablePath, final DomainResultCreationState creationState) {
        return new EntityFetchJoinedImpl(fetchParent, toOneMapping, tableGroup, keyResult, isAffectedByFilter, navigablePath, creationState);
    }
    
    private NavigablePath getReferencedNavigablePath(final DomainResultCreationState creationState, final NavigablePath parentNavigablePath) {
        NavigablePath referencedNavigablePath = parentNavigablePath.getParent();
        for (MappingType partMappingType = creationState.resolveModelPart(referencedNavigablePath).getPartMappingType(); !(partMappingType instanceof EntityMappingType) || (partMappingType != this.entityMappingType && !this.entityMappingType.getEntityPersister().isSubclassEntityName(partMappingType.getMappedJavaType().getTypeName()) && !((EntityMappingType)partMappingType).getEntityPersister().isSubclassEntityName(this.entityMappingType.getEntityName())); partMappingType = creationState.resolveModelPart(referencedNavigablePath).getPartMappingType()) {
            referencedNavigablePath = referencedNavigablePath.getParent();
            if (referencedNavigablePath == null) {
                return null;
            }
        }
        return referencedNavigablePath;
    }
    
    @Override
    public EntityFetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final FromClauseAccess fromClauseAccess = sqlAstCreationState.getFromClauseAccess();
        final TableGroup parentTableGroup = fromClauseAccess.getTableGroup(fetchParent.getNavigablePath());
        final NavigablePath parentNavigablePath = fetchablePath.getParent();
        assert parentNavigablePath.equals(fetchParent.getNavigablePath()) || (fetchParent.getNavigablePath() instanceof TreatedNavigablePath && parentNavigablePath.equals(fetchParent.getNavigablePath().getRealParent()));
        final ForeignKeyDescriptor.Nature resolvingKeySideOfForeignKey = creationState.getCurrentlyResolvingForeignKeyPart();
        ForeignKeyDescriptor.Nature side;
        if (resolvingKeySideOfForeignKey == ForeignKeyDescriptor.Nature.KEY && this.sideNature == ForeignKeyDescriptor.Nature.TARGET) {
            side = ForeignKeyDescriptor.Nature.KEY;
        }
        else {
            side = this.sideNature;
        }
        if ((fetchTiming == FetchTiming.IMMEDIATE && selected) || this.needsJoinFetch(side)) {
            final TableGroup tableGroup = this.determineTableGroupForFetch(fetchablePath, fetchParent, parentTableGroup, resultVariable, fromClauseAccess, creationState);
            return this.withRegisteredAssociationKeys(() -> {
                final boolean affectedByEnabledFilters = this.isAffectedByEnabledFilters(creationState);
                DomainResult<?> keyResult2 = null;
                if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
                    if (this.hasNotFoundAction() || !this.isInternalLoadNullable || affectedByEnabledFilters) {
                        keyResult2 = this.foreignKeyDescriptor.createKeyDomainResult(fetchablePath, tableGroup, fetchParent, creationState);
                    }
                }
                else if (this.hasNotFoundAction() || this.getAssociatedEntityMappingType().getSoftDeleteMapping() != null) {
                    keyResult2 = this.foreignKeyDescriptor.createTargetDomainResult(fetchablePath, parentTableGroup, fetchParent, creationState);
                }
                return this.buildEntityFetchJoined(fetchParent, this, tableGroup, keyResult2, affectedByEnabledFilters, fetchablePath, creationState);
            }, creationState);
        }
        DomainResult<?> keyResult;
        if (side == ForeignKeyDescriptor.Nature.KEY) {
            final TableGroup tableGroup2 = (this.sideNature == ForeignKeyDescriptor.Nature.KEY) ? this.createTableGroupForDelayedFetch(fetchablePath, parentTableGroup, null, creationState) : parentTableGroup;
            keyResult = this.foreignKeyDescriptor.createKeyDomainResult(fetchablePath, tableGroup2, fetchParent, creationState);
        }
        else {
            final TableGroup tableGroup2 = (this.sideNature == ForeignKeyDescriptor.Nature.TARGET) ? parentTableGroup : this.createTableGroupForDelayedFetch(fetchablePath, parentTableGroup, null, creationState);
            keyResult = this.foreignKeyDescriptor.createTargetDomainResult(fetchablePath, tableGroup2, fetchParent, creationState);
        }
        final boolean selectByUniqueKey = this.isSelectByUniqueKey(side);
        if (this.needsImmediateFetch(fetchTiming)) {
            return this.buildEntityFetchSelect(fetchParent, this, fetchablePath, keyResult, selectByUniqueKey, this.isAffectedByEnabledFilters(creationState), creationState);
        }
        if (this.entityMappingType.isConcreteProxy() && this.sideNature == ForeignKeyDescriptor.Nature.TARGET) {
            this.createTableGroupForDelayedFetch(fetchablePath, parentTableGroup, null, creationState);
        }
        return this.buildEntityDelayedFetch(fetchParent, this, fetchablePath, keyResult, selectByUniqueKey, creationState);
    }
    
    private boolean needsJoinFetch(final ForeignKeyDescriptor.Nature side) {
        if (side == ForeignKeyDescriptor.Nature.TARGET) {
            final EntityIdentifierMapping identifier = this.entityMappingType.getIdentifierMapping();
            final ValuedModelPart targetPart = this.foreignKeyDescriptor.getTargetPart();
            if (identifier != targetPart) {
                return identifier.getExpressibleJavaType().getJavaTypeClass() != targetPart.getExpressibleJavaType().getJavaTypeClass();
            }
        }
        return false;
    }
    
    private boolean isAffectedByEnabledFilters(final DomainResultCreationState creationState) {
        final LoadQueryInfluencers loadQueryInfluencers = creationState.getSqlAstCreationState().getLoadQueryInfluencers();
        return this.entityMappingType.isAffectedByEnabledFilters(loadQueryInfluencers, true);
    }
    
    private boolean needsImmediateFetch(final FetchTiming fetchTiming) {
        return fetchTiming == FetchTiming.IMMEDIATE || (!this.entityMappingType.isConcreteProxy() && (this.hasNotFoundAction() || this.entityMappingType.getSoftDeleteMapping() != null || (!this.entityMappingType.getEntityPersister().isInstrumented() && this.cardinality == Cardinality.ONE_TO_ONE && this.isOptional)));
    }
    
    private TableGroup determineTableGroupForFetch(final NavigablePath fetchablePath, final FetchParent fetchParent, final TableGroup parentTableGroup, final String resultVariable, final FromClauseAccess fromClauseAccess, final DomainResultCreationState creationState) {
        final FetchableContainer parentEntityType = fetchParent.getReferencedMappingType();
        SqlAstJoinType joinType;
        if (parentEntityType instanceof JoinedSubclassEntityPersister && ((JoinedSubclassEntityPersister)parentEntityType).findDeclaredAttributeMapping(this.getPartName()) == null) {
            joinType = this.getJoinTypeForFetch(fetchablePath, parentTableGroup);
        }
        else {
            joinType = null;
        }
        final TableGroup existingTableGroup = fromClauseAccess.findTableGroupForGetOrCreate(fetchablePath);
        if (existingTableGroup != null && existingTableGroup.getModelPart() == this) {
            return existingTableGroup;
        }
        TableGroup leftJoined = null;
        for (final TableGroupJoin tableGroupJoin : parentTableGroup.getTableGroupJoins()) {
            if (tableGroupJoin.getJoinedGroup().getModelPart() == this) {
                switch (tableGroupJoin.getJoinType()) {
                    case INNER: {
                        if (tableGroupJoin.getNavigablePath().pathsMatch(fetchablePath)) {
                            return tableGroupJoin.getJoinedGroup();
                        }
                        continue;
                    }
                    case LEFT: {
                        if (tableGroupJoin.getNavigablePath().pathsMatch(fetchablePath) && this.isSimpleJoinPredicate(tableGroupJoin.getPredicate())) {
                            leftJoined = tableGroupJoin.getJoinedGroup();
                            continue;
                        }
                        continue;
                    }
                }
            }
        }
        if (leftJoined != null) {
            return leftJoined;
        }
        final TableGroupJoin tableGroupJoin2 = this.createTableGroupJoin(fetchablePath, parentTableGroup, resultVariable, null, joinType, true, false, creationState.getSqlAstCreationState());
        parentTableGroup.addTableGroupJoin(tableGroupJoin2);
        final TableGroup joinedGroup = tableGroupJoin2.getJoinedGroup();
        fromClauseAccess.registerTableGroup(fetchablePath, joinedGroup);
        return joinedGroup;
    }
    
    private TableGroup createTableGroupForDelayedFetch(final NavigablePath fetchablePath, final TableGroup parentTableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final TableGroup compatibleTableGroup = parentTableGroup.findCompatibleJoinedGroup(this, SqlAstJoinType.LEFT);
        if (compatibleTableGroup != null) {
            return compatibleTableGroup;
        }
        final TableGroupJoin tableGroupJoin = this.createTableGroupJoin(fetchablePath, parentTableGroup, resultVariable, null, SqlAstJoinType.LEFT, false, false, creationState.getSqlAstCreationState());
        parentTableGroup.addTableGroupJoin(tableGroupJoin);
        creationState.getSqlAstCreationState().getFromClauseAccess().registerTableGroup(fetchablePath, tableGroupJoin.getJoinedGroup());
        return tableGroupJoin.getJoinedGroup();
    }
    
    private boolean isSelectByUniqueKey(final ForeignKeyDescriptor.Nature side) {
        if (this.referencedPropertyName == null) {
            return false;
        }
        if (side == ForeignKeyDescriptor.Nature.KEY) {
            return !this.foreignKeyDescriptor.getNavigableRole().equals(this.entityMappingType.getIdentifierMapping().getNavigableRole());
        }
        return this.bidirectionalAttributePath != null && (!(this.entityMappingType.getIdentifierMapping() instanceof SingleAttributeIdentifierMapping) || !this.targetKeyPropertyNames.contains(this.entityMappingType.getIdentifierMapping().getAttributeName()));
    }
    
    @Override
    public <T> DomainResult<T> createSnapshotDomainResult(final NavigablePath navigablePath, final TableGroup parentTableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
            return this.foreignKeyDescriptor.getKeyPart().createDomainResult(navigablePath, parentTableGroup, resultVariable, creationState);
        }
        return new NullDomainResult(this.foreignKeyDescriptor.getKeyPart().getJavaType());
    }
    
    private EntityFetch withRegisteredAssociationKeys(final Supplier<EntityFetch> fetchCreator, final DomainResultCreationState creationState) {
        final boolean added = creationState.registerVisitedAssociationKey(this.foreignKeyDescriptor.getAssociationKey());
        AssociationKey additionalAssociationKey = null;
        if (this.cardinality == Cardinality.LOGICAL_ONE_TO_ONE && this.bidirectionalAttributePath != null) {
            final ModelPart bidirectionalModelPart = this.entityMappingType.findByPath(this.bidirectionalAttributePath);
            if (bidirectionalModelPart instanceof ToOneAttributeMapping) {
                assert bidirectionalModelPart.getPartMappingType() == this.declaringTableGroupProducer;
                final ToOneAttributeMapping bidirectionalAttribute = (ToOneAttributeMapping)bidirectionalModelPart;
                final AssociationKey secondKey = bidirectionalAttribute.getForeignKeyDescriptor().getAssociationKey();
                if (creationState.registerVisitedAssociationKey(secondKey)) {
                    additionalAssociationKey = secondKey;
                }
            }
        }
        try {
            return fetchCreator.get();
        }
        finally {
            if (added) {
                creationState.removeVisitedAssociationKey(this.foreignKeyDescriptor.getAssociationKey());
            }
            if (additionalAssociationKey != null) {
                creationState.removeVisitedAssociationKey(additionalAssociationKey);
            }
        }
    }
    
    @Override
    public SqlAstJoinType getDefaultSqlAstJoinType(final TableGroup parentTableGroup) {
        if (this.isKeyTableNullable || this.isNullable) {
            return SqlAstJoinType.LEFT;
        }
        if (parentTableGroup.getModelPart() instanceof CollectionPart) {
            return SqlAstJoinType.LEFT;
        }
        if (parentTableGroup.canUseInnerJoins()) {
            final Class<?> attributeDeclaringType = this.declaringTableGroupProducer.getJavaType().getJavaTypeClass();
            final Class<?> parentTableGroupType = parentTableGroup.getModelPart().getJavaType().getJavaTypeClass();
            if (attributeDeclaringType.isAssignableFrom(parentTableGroupType)) {
                return SqlAstJoinType.INNER;
            }
        }
        return SqlAstJoinType.LEFT;
    }
    
    @Override
    public boolean isSimpleJoinPredicate(final Predicate predicate) {
        return predicate == null || this.foreignKeyDescriptor.isSimpleJoinPredicate(predicate);
    }
    
    @Override
    public boolean containsTableReference(final String tableExpression) {
        return this.getEntityMappingType().containsTableReference(tableExpression);
    }
    
    @Override
    public int getNumberOfFetchables() {
        return this.getEntityMappingType().getNumberOfFetchables();
    }
    
    @Override
    public Fetchable getFetchable(final int position) {
        return this.getEntityMappingType().getFetchable(position);
    }
    
    @Override
    public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
        assert !(lhs instanceof PluralTableGroup);
        final FromClauseAccess fromClauseAccess = creationState.getFromClauseAccess();
        final SqlAstJoinType joinType = this.determineSqlJoinType(lhs, requestedJoinType, fetched);
        TableGroup tableGroup = null;
        if (!addsPredicate && (joinType == SqlAstJoinType.INNER || joinType == SqlAstJoinType.LEFT)) {
            TableGroup parentTableGroup = lhs;
            ModelPartContainer parentContainer = lhs.getModelPart();
            StringBuilder embeddablePathSb = null;
            while (!(parentContainer instanceof CollectionPart) && parentContainer instanceof EmbeddableValuedModelPart) {
                if (embeddablePathSb == null) {
                    embeddablePathSb = new StringBuilder();
                }
                embeddablePathSb.insert(0, parentContainer.getPartName());
                final NavigablePath parentNavigablePath = parentTableGroup.getNavigablePath();
                tableGroup = fromClauseAccess.findTableGroup(parentNavigablePath.getParent());
                if (tableGroup == null) {
                    assert parentNavigablePath.getLocalName().equals("{fk}") || parentNavigablePath.getLocalName().equals("{fk-target}");
                    break;
                }
                else {
                    parentTableGroup = tableGroup;
                    parentContainer = tableGroup.getModelPart();
                }
            }
            if (CollectionPart.Nature.ELEMENT.getName().equals(parentTableGroup.getNavigablePath().getLocalName())) {
                final NavigablePath parentParentPath = parentTableGroup.getNavigablePath().getParent();
                final PluralTableGroup pluralTableGroup = (PluralTableGroup)fromClauseAccess.findTableGroup(parentParentPath);
                if (pluralTableGroup != null) {
                    final String indexPropertyName = pluralTableGroup.getModelPart().getIndexMetadata().getIndexPropertyName();
                    String pathName;
                    if (embeddablePathSb != null) {
                        pathName = embeddablePathSb.append(this.getAttributeName()).toString();
                    }
                    else {
                        pathName = this.getAttributeName();
                    }
                    if (pathName.equals(indexPropertyName)) {
                        final TableGroup indexTableGroup = pluralTableGroup.getIndexTableGroup();
                        this.initializeIfNeeded(lhs, requestedJoinType, indexTableGroup);
                        return new TableGroupJoin(navigablePath, joinType, new MappedByTableGroup(navigablePath, this, indexTableGroup, fetched, pluralTableGroup, this), null);
                    }
                }
            }
        }
        final LazyTableGroup lazyTableGroup = this.createRootTableGroupJoin(navigablePath, lhs, explicitSourceAlias, explicitSqlAliasBase, requestedJoinType, fetched, null, creationState);
        final TableGroupJoin join = new TableGroupJoin(navigablePath, (requestedJoinType == null && !lazyTableGroup.canUseInnerJoins()) ? SqlAstJoinType.LEFT : joinType, lazyTableGroup, null);
        final TableReference lhsTableReference = lhs.resolveTableReference(navigablePath, this, this.identifyingColumnsTableExpression);
        lazyTableGroup.setTableGroupInitializerCallback(tableGroup -> {
            TableReference targetTableReference;
            TableReference keyTableReference;
            if (this.sideNature == ForeignKeyDescriptor.Nature.TARGET) {
                targetTableReference = lhsTableReference;
                keyTableReference = tableGroup.resolveTableReference(this.foreignKeyDescriptor.getKeyTable());
            }
            else {
                targetTableReference = tableGroup.resolveTableReference(this.foreignKeyDescriptor.getTargetTable());
                keyTableReference = lhsTableReference;
            }
            join.applyPredicate(this.foreignKeyDescriptor.generateJoinPredicate(targetTableReference, keyTableReference, creationState));
            if (this.getAssociatedEntityMappingType().getEntityPersister().hasFilterForLoadByKey()) {
                this.getAssociatedEntityMappingType();
                Objects.requireNonNull(join);
                final EntityMappingType entityMappingType;
                entityMappingType.applyBaseRestrictions(join::applyPredicate, tableGroup, true, creationState.getLoadQueryInfluencers().getEnabledFilters(), creationState.applyOnlyLoadByKeyFilters(), null, creationState);
            }
            this.getAssociatedEntityMappingType();
            Objects.requireNonNull(join);
            final EntityMappingType entityMappingType2;
            entityMappingType2.applyWhereRestrictions(join::applyPredicate, tableGroup, true, creationState);
            if (this.getAssociatedEntityMappingType().getSuperMappingType() != null && !creationState.supportsEntityNameUsage()) {
                this.getAssociatedEntityMappingType().applyDiscriminator(null, null, tableGroup, creationState);
            }
            final SoftDeleteMapping softDeleteMapping = this.getAssociatedEntityMappingType().getSoftDeleteMapping();
            if (softDeleteMapping != null) {
                final TableReference tableReference = lazyTableGroup.resolveTableReference(navigablePath, this.getAssociatedEntityMappingType().getSoftDeleteTableDetails().getTableName());
                join.applyPredicate(SoftDeleteHelper.createNonSoftDeletedRestriction(tableReference, softDeleteMapping, creationState.getSqlExpressionResolver()));
            }
            return;
        });
        return join;
    }
    
    @Override
    public SqlAstJoinType determineSqlJoinType(final TableGroup lhs, final SqlAstJoinType requestedJoinType, final boolean fetched) {
        if (requestedJoinType != null) {
            return requestedJoinType;
        }
        if (fetched) {
            return this.getDefaultSqlAstJoinType(lhs);
        }
        return SqlAstJoinType.INNER;
    }
    
    @Override
    public LazyTableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        final SqlAliasBase sqlAliasBase = SqlAliasBase.from(explicitSqlAliasBase, explicitSourceAlias, this, creationState.getSqlAliasBaseGenerator());
        final SoftDeleteMapping softDeleteMapping = this.getAssociatedEntityMappingType().getSoftDeleteMapping();
        final SqlAstJoinType currentlyProcessingJoinType = (creationState instanceof SqmToSqlAstConverter) ? ((SqmToSqlAstConverter)creationState).getCurrentlyProcessingJoinType() : null;
        final boolean canUseInnerJoin = (currentlyProcessingJoinType == null || currentlyProcessingJoinType == SqlAstJoinType.INNER) && this.determineSqlJoinType(lhs, requestedJoinType, fetched) == SqlAstJoinType.INNER;
        TableGroup realParentTableGroup = lhs;
        final FromClauseAccess fromClauseAccess = creationState.getFromClauseAccess();
        TableGroup tableGroup = null;
        while (realParentTableGroup.getModelPart() instanceof EmbeddableValuedModelPart) {
            final NavigablePath parentNavigablePath = realParentTableGroup.getNavigablePath();
            tableGroup = fromClauseAccess.findTableGroup(parentNavigablePath.getParent());
            if (tableGroup == null) {
                assert parentNavigablePath.getLocalName().equals("{fk}") || parentNavigablePath.getLocalName().equals("{fk-target}");
                realParentTableGroup = null;
                break;
            }
            else {
                realParentTableGroup = tableGroup;
            }
        }
        TableGroupProducer tableGroupProducer;
        if (requestedJoinType != null && realParentTableGroup instanceof CorrelatedTableGroup) {
            tableGroupProducer = this.entityMappingType;
        }
        else {
            tableGroupProducer = this;
        }
        final LazyTableGroup lazyTableGroup = new LazyTableGroup(canUseInnerJoin, navigablePath, fetched, () -> this.createTableGroupInternal(canUseInnerJoin, navigablePath, fetched, null, sqlAliasBase, creationState), this, tableGroupProducer, explicitSourceAlias, sqlAliasBase, creationState.getCreationContext().getSessionFactory(), lhs);
        if (predicateConsumer != null) {
            final TableReference lhsTableReference = lhs.resolveTableReference(navigablePath, this.identifyingColumnsTableExpression);
            lazyTableGroup.setTableGroupInitializerCallback(tableGroup -> predicateConsumer.accept(this.foreignKeyDescriptor.generateJoinPredicate((this.sideNature == ForeignKeyDescriptor.Nature.TARGET) ? lhsTableReference : tableGroup.getPrimaryTableReference(), (this.sideNature == ForeignKeyDescriptor.Nature.TARGET) ? tableGroup.getPrimaryTableReference() : lhsTableReference, creationState)));
            if (fetched && softDeleteMapping != null) {
                final TableReference tableReference = lazyTableGroup.resolveTableReference(navigablePath, this.getAssociatedEntityMappingType().getSoftDeleteTableDetails().getTableName());
                predicateConsumer.accept(SoftDeleteHelper.createNonSoftDeletedRestriction(tableReference, softDeleteMapping, creationState.getSqlExpressionResolver()));
            }
        }
        if (requestedJoinType != null && realParentTableGroup instanceof CorrelatedTableGroup) {
            lazyTableGroup.getPrimaryTableReference();
        }
        else {
            this.initializeIfNeeded(lhs, requestedJoinType, lazyTableGroup);
        }
        return lazyTableGroup;
    }
    
    @Override
    public boolean canUseParentTableGroup(final TableGroupProducer producer, final NavigablePath navigablePath, final ValuedModelPart valuedModelPart) {
        return producer == this && this.sideNature == ForeignKeyDescriptor.Nature.KEY && this.foreignKeyDescriptor.isKeyPart(valuedModelPart);
    }
    
    private void initializeIfNeeded(final TableGroup lhs, final SqlAstJoinType sqlAstJoinType, final TableGroup tableGroup) {
        if (sqlAstJoinType == SqlAstJoinType.INNER && (this.isNullable || !lhs.canUseInnerJoins())) {
            if (this.hasJoinTable) {
                final TableReference lhsTableReference = lhs.resolveTableReference(tableGroup.getNavigablePath(), this.identifyingColumnsTableExpression);
                final List<TableReferenceJoin> tableReferenceJoins = lhs.getTableReferenceJoins();
                for (int i = 0; i < tableReferenceJoins.size(); ++i) {
                    final TableReferenceJoin tableReferenceJoin = tableReferenceJoins.get(i);
                    if (tableReferenceJoin.getJoinType() != SqlAstJoinType.INNER && tableReferenceJoin.getJoinedTableReference() == lhsTableReference) {
                        tableReferenceJoins.set(i, new TableReferenceJoin(true, tableReferenceJoin.getJoinedTableReference(), tableReferenceJoin.getPredicate()));
                        return;
                    }
                }
                throw new AssertionFailure("Couldn't find table reference join for join table: " + lhsTableReference);
            }
            tableGroup.getPrimaryTableReference();
        }
    }
    
    private SqlAstJoinType getJoinTypeForFetch(final NavigablePath navigablePath, final TableGroup tableGroup) {
        for (final TableGroupJoin tableGroupJoin : tableGroup.getTableGroupJoins()) {
            if (tableGroupJoin.getNavigablePath().equals(navigablePath)) {
                return tableGroupJoin.getJoinType();
            }
        }
        return null;
    }
    
    public TableGroup createTableGroupInternal(final boolean canUseInnerJoins, final NavigablePath navigablePath, final boolean fetched, final String sourceAlias, final SqlAliasBase sqlAliasBase, final SqlAstCreationState creationState) {
        final TableReference primaryTableReference2;
        final TableReference primaryTableReference = primaryTableReference2 = this.getEntityMappingType().createPrimaryTableReference(sqlAliasBase, creationState);
        final boolean realTableGroup = true;
        final EntityMappingType rootEntityDescriptor = this.getEntityMappingType().getRootEntityDescriptor();
        Objects.requireNonNull(rootEntityDescriptor);
        return new StandardTableGroup(canUseInnerJoins, navigablePath, (TableGroupProducer)this, fetched, sourceAlias, primaryTableReference2, realTableGroup, sqlAliasBase, rootEntityDescriptor::containsTableReference, (tableExpression, tg) -> this.getEntityMappingType().createTableReferenceJoin(tableExpression, sqlAliasBase, primaryTableReference, creationState), creationState.getCreationContext().getSessionFactory());
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.sqlAliasStem;
    }
    
    public boolean isNullable() {
        return this.isNullable;
    }
    
    public boolean isLazy() {
        return this.isLazy;
    }
    
    @Override
    public boolean isOptional() {
        return this.isOptional;
    }
    
    public boolean isInternalLoadNullable() {
        return this.isInternalLoadNullable;
    }
    
    public NotFoundAction getNotFoundAction() {
        return this.notFoundAction;
    }
    
    public boolean isIgnoreNotFound() {
        return this.notFoundAction == NotFoundAction.IGNORE;
    }
    
    public boolean hasNotFoundAction() {
        return this.notFoundAction != null;
    }
    
    @Override
    public boolean isUnwrapProxy() {
        return this.unwrapProxy;
    }
    
    @Override
    public EntityMappingType getAssociatedEntityMappingType() {
        return this.getEntityMappingType();
    }
    
    @Override
    public ModelPart getKeyTargetMatchPart() {
        return this.foreignKeyDescriptor.getPart(this.sideNature);
    }
    
    @Override
    public String toString() {
        return "ToOneAttributeMapping(" + this.navigableRole + ")@" + System.identityHashCode(this);
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        if (this.cardinality == Cardinality.ONE_TO_ONE && this.sideNature == ForeignKeyDescriptor.Nature.TARGET) {
            return 0;
        }
        final Object value = this.extractValue(domainValue, session);
        return this.foreignKeyDescriptor.breakDownJdbcValues(value, offset, x, y, valueConsumer, session);
    }
    
    protected Object extractValue(Object domainValue, final SharedSessionContractImplementor session) {
        if (domainValue == null) {
            return null;
        }
        if (this.referencedPropertyName == null) {
            return this.foreignKeyDescriptor.getAssociationKeyFromSide(domainValue, this.sideNature.inverse(), session);
        }
        domainValue = this.lazyInitialize(domainValue);
        assert this.getAssociatedEntityMappingType().getRepresentationStrategy().getInstantiator().isInstance(domainValue, session.getSessionFactory());
        return extractAttributePathValue(domainValue, this.getAssociatedEntityMappingType(), this.referencedPropertyName);
    }
    
    protected Object lazyInitialize(final Object domainValue) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(domainValue);
        if (lazyInitializer != null) {
            return lazyInitializer.getImplementation();
        }
        return domainValue;
    }
    
    protected static Object extractAttributePathValue(final Object domainValue, final EntityMappingType entityType, final String attributePath) {
        if (!attributePath.contains(".")) {
            return entityType.findAttributeMapping(attributePath).getValue(domainValue);
        }
        Object value = domainValue;
        ManagedMappingType managedType = entityType;
        final String[] pathParts = attributePath.split("\\.");
        for (int i = 0; i < pathParts.length; ++i) {
            assert managedType != null;
            final String pathPart = pathParts[i];
            final AttributeMapping attributeMapping = managedType.findAttributeMapping(pathPart);
            value = attributeMapping.getValue(value);
            if (attributeMapping.getMappedType() instanceof ManagedMappingType) {
                managedType = (ManagedMappingType)attributeMapping.getMappedType();
            }
            else {
                managedType = null;
            }
        }
        return value;
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
            return this.foreignKeyDescriptor.visitKeySelectables(offset, consumer);
        }
        return 0;
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
            this.foreignKeyDescriptor.getKeyPart().applySqlSelections(navigablePath, tableGroup, creationState);
        }
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
            this.foreignKeyDescriptor.getKeyPart().applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
        }
    }
    
    @Override
    public String getContainingTableExpression() {
        if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
            return this.foreignKeyDescriptor.getKeyTable();
        }
        return this.foreignKeyDescriptor.getTargetTable();
    }
    
    @Override
    public int getJdbcTypeCount() {
        if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
            return this.foreignKeyDescriptor.getJdbcTypeCount();
        }
        return 0;
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.foreignKeyDescriptor.getJdbcMapping(index);
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        if (this.sideNature == ForeignKeyDescriptor.Nature.KEY) {
            return this.foreignKeyDescriptor.getSelectable(columnIndex);
        }
        return null;
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.foreignKeyDescriptor.forEachJdbcType(offset, action);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.foreignKeyDescriptor.disassemble(this.foreignKeyDescriptor.getAssociationKeyFromSide(value, this.sideNature.inverse(), session), session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        Object cacheValue;
        if (value != null && this.foreignKeyDescriptor.getJavaType().getJavaTypeClass() == value.getClass()) {
            cacheValue = value;
        }
        else {
            cacheValue = this.foreignKeyDescriptor.getAssociationKeyFromSide(value, this.sideNature.inverse(), session);
        }
        this.foreignKeyDescriptor.addToCacheKey(cacheKey, cacheValue, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.foreignKeyDescriptor.forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> consumer, final SharedSessionContractImplementor session) {
        return this.foreignKeyDescriptor.forEachDisassembledJdbcValue(this.foreignKeyDescriptor.disassemble(this.foreignKeyDescriptor.getAssociationKeyFromSide(value, this.sideNature.inverse(), session), session), offset, x, y, consumer, session);
    }
    
    public enum Cardinality
    {
        ONE_TO_ONE, 
        MANY_TO_ONE, 
        LOGICAL_ONE_TO_ONE;
    }
    
    public static class NullDomainResult implements DomainResult
    {
        private final DomainResultAssembler resultAssembler;
        private final JavaType<?> resultJavaType;
        
        public NullDomainResult(final JavaType<?> javaType) {
            this.resultAssembler = new NullValueAssembler(javaType);
            this.resultJavaType = javaType;
        }
        
        @Override
        public String getResultVariable() {
            return null;
        }
        
        @Override
        public DomainResultAssembler createResultAssembler(final InitializerParent parent, final AssemblerCreationState creationState) {
            return this.resultAssembler;
        }
        
        @Override
        public JavaType<?> getResultJavaType() {
            return this.resultJavaType;
        }
        
        @Override
        public void collectValueIndexesToCache(final BitSet valueIndexes) {
        }
    }
}
