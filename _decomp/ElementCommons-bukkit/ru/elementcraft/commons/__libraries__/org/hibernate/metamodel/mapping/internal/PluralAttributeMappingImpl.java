// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.CollectionTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.OneToManyTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.internal.TableGroupJoinHelper;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.PredicateCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.EagerCollectionFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.SelectEagerCollectionFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.DelayedCollectionFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.CollectionDomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation.CollectionMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.OrderByFragmentTranslator;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SoftDeletable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeletableModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SoftDeleteHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasStemHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.OrderByFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionIdentifierDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionMappingType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.internal.FetchProfileAffectee;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;

public class PluralAttributeMappingImpl extends AbstractAttributeMapping implements PluralAttributeMapping, FetchProfileAffectee, FetchOptions
{
    private static final Logger log;
    private final CollectionMappingType collectionMappingType;
    private final String referencedPropertyName;
    private final String mapKeyPropertyName;
    private final CollectionPart elementDescriptor;
    private final CollectionPart indexDescriptor;
    private final CollectionIdentifierDescriptor identifierDescriptor;
    private final FetchTiming fetchTiming;
    private final FetchStyle fetchStyle;
    private final SoftDeleteMapping softDeleteMapping;
    private Boolean hasSoftDelete;
    private final String bidirectionalAttributeName;
    private final CollectionPersister collectionDescriptor;
    private final String separateCollectionTable;
    private final String sqlAliasStem;
    private final IndexMetadata indexMetadata;
    private ForeignKeyDescriptor fkDescriptor;
    private OrderByFragment orderByFragment;
    private OrderByFragment manyToManyOrderByFragment;
    
    public PluralAttributeMappingImpl(final String attributeName, final Collection bootDescriptor, final PropertyAccess propertyAccess, final AttributeMetadata attributeMetadata, final CollectionMappingType<?> collectionMappingType, final int stateArrayPosition, final int fetchableIndex, final CollectionPart elementDescriptor, final CollectionPart indexDescriptor, final CollectionIdentifierDescriptor identifierDescriptor, final FetchTiming fetchTiming, final FetchStyle fetchStyle, final CascadeStyle cascadeStyle, final ManagedMappingType declaringType, final CollectionPersister collectionDescriptor, final MappingModelCreationProcess creationProcess) {
        super(attributeName, fetchableIndex, declaringType, attributeMetadata, stateArrayPosition, propertyAccess);
        this.collectionMappingType = collectionMappingType;
        this.elementDescriptor = elementDescriptor;
        this.indexDescriptor = indexDescriptor;
        this.identifierDescriptor = identifierDescriptor;
        this.fetchTiming = fetchTiming;
        this.fetchStyle = fetchStyle;
        this.collectionDescriptor = collectionDescriptor;
        this.referencedPropertyName = bootDescriptor.getReferencedPropertyName();
        if (bootDescriptor instanceof Map) {
            this.mapKeyPropertyName = ((Map)bootDescriptor).getMapKeyPropertyName();
        }
        else {
            this.mapKeyPropertyName = null;
        }
        this.bidirectionalAttributeName = StringHelper.subStringNullIfEmpty(bootDescriptor.getMappedByProperty(), '.');
        this.sqlAliasStem = SqlAliasStemHelper.INSTANCE.generateStemFromAttributeName(attributeName);
        if (bootDescriptor.isOneToMany()) {
            this.separateCollectionTable = null;
        }
        else {
            this.separateCollectionTable = ((Joinable)collectionDescriptor).getTableName();
        }
        int baseIndex;
        if (bootDescriptor instanceof List) {
            baseIndex = ((List)bootDescriptor).getBaseIndex();
        }
        else {
            baseIndex = -1;
        }
        this.indexMetadata = new IndexMetadata() {
            @Override
            public CollectionPart getIndexDescriptor() {
                return indexDescriptor;
            }
            
            @Override
            public int getListIndexBase() {
                return baseIndex;
            }
            
            @Override
            public String getIndexPropertyName() {
                return PluralAttributeMappingImpl.this.mapKeyPropertyName;
            }
        };
        this.softDeleteMapping = SoftDeleteHelper.resolveSoftDeleteMapping(this, bootDescriptor, this.getSeparateCollectionTable(), creationProcess.getCreationContext().getDialect());
        injectAttributeMapping(elementDescriptor, indexDescriptor, collectionDescriptor, this);
    }
    
    protected PluralAttributeMappingImpl(final PluralAttributeMappingImpl original) {
        super(original);
        this.collectionMappingType = original.collectionMappingType;
        this.elementDescriptor = original.elementDescriptor;
        this.indexDescriptor = original.indexDescriptor;
        this.identifierDescriptor = original.identifierDescriptor;
        this.fetchTiming = original.fetchTiming;
        this.fetchStyle = original.fetchStyle;
        this.softDeleteMapping = original.softDeleteMapping;
        this.hasSoftDelete = original.hasSoftDelete;
        this.collectionDescriptor = original.collectionDescriptor;
        this.referencedPropertyName = original.referencedPropertyName;
        this.mapKeyPropertyName = original.mapKeyPropertyName;
        this.bidirectionalAttributeName = original.bidirectionalAttributeName;
        this.sqlAliasStem = original.sqlAliasStem;
        this.separateCollectionTable = original.separateCollectionTable;
        this.indexMetadata = original.indexMetadata;
        this.fkDescriptor = original.fkDescriptor;
        this.orderByFragment = original.orderByFragment;
        this.manyToManyOrderByFragment = original.manyToManyOrderByFragment;
        injectAttributeMapping(this.elementDescriptor, this.indexDescriptor, this.collectionDescriptor, this);
    }
    
    private static void injectAttributeMapping(final CollectionPart elementDescriptor, final CollectionPart indexDescriptor, final CollectionPersister collectionDescriptor, final PluralAttributeMapping mapping) {
        if (collectionDescriptor instanceof Aware) {
            ((Aware)collectionDescriptor).injectAttributeMapping(mapping);
        }
        if (elementDescriptor instanceof Aware) {
            ((Aware)elementDescriptor).injectAttributeMapping(mapping);
        }
        if (indexDescriptor instanceof Aware) {
            ((Aware)indexDescriptor).injectAttributeMapping(mapping);
        }
    }
    
    @Override
    public boolean isBidirectionalAttributeName(final NavigablePath fetchablePath, final ToOneAttributeMapping modelPart) {
        if (this.bidirectionalAttributeName == null) {
            return this.fkDescriptor.getTargetPart() == modelPart.getForeignKeyDescriptor().getTargetPart();
        }
        return fetchablePath.getLocalName().endsWith(this.bidirectionalAttributeName);
    }
    
    public void finishInitialization(final Property bootProperty, final Collection bootDescriptor, final MappingModelCreationProcess creationProcess) {
        final boolean hasOrder = bootDescriptor.getOrderBy() != null;
        final boolean hasManyToManyOrder = bootDescriptor.getManyToManyOrdering() != null;
        if (hasOrder || hasManyToManyOrder) {
            final CollectionPersister collectionDescriptor = this.collectionDescriptor;
            Objects.requireNonNull(collectionDescriptor);
            final TranslationContext context = collectionDescriptor::getFactory;
            if (hasOrder) {
                if (PluralAttributeMappingImpl.log.isDebugEnabled()) {
                    PluralAttributeMappingImpl.log.debugf("Translating order-by fragment [%s] for collection role : %s", bootDescriptor.getOrderBy(), this.collectionDescriptor.getRole());
                }
                this.orderByFragment = OrderByFragmentTranslator.translate(bootDescriptor.getOrderBy(), this, context);
            }
            if (hasManyToManyOrder) {
                if (PluralAttributeMappingImpl.log.isDebugEnabled()) {
                    PluralAttributeMappingImpl.log.debugf("Translating many-to-many order-by fragment [%s] for collection role : %s", bootDescriptor.getOrderBy(), this.collectionDescriptor.getRole());
                }
                this.manyToManyOrderByFragment = OrderByFragmentTranslator.translate(bootDescriptor.getManyToManyOrdering(), this, context);
            }
        }
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.getCollectionDescriptor().getNavigableRole();
    }
    
    @Override
    public CollectionMappingType getMappedType() {
        return this.collectionMappingType;
    }
    
    @Override
    public ForeignKeyDescriptor getKeyDescriptor() {
        return this.fkDescriptor;
    }
    
    @Override
    public CollectionPersister getCollectionDescriptor() {
        return this.collectionDescriptor;
    }
    
    @Override
    public CollectionPart getElementDescriptor() {
        return this.elementDescriptor;
    }
    
    @Override
    public CollectionPart getIndexDescriptor() {
        return this.indexDescriptor;
    }
    
    @Override
    public IndexMetadata getIndexMetadata() {
        return this.indexMetadata;
    }
    
    @Override
    public CollectionIdentifierDescriptor getIdentifierDescriptor() {
        return this.identifierDescriptor;
    }
    
    @Override
    public SoftDeleteMapping getSoftDeleteMapping() {
        return this.softDeleteMapping;
    }
    
    @Override
    public TableDetails getSoftDeleteTableDetails() {
        return ((CollectionMutationTarget)this.getCollectionDescriptor()).getCollectionTableMapping();
    }
    
    @Override
    public OrderByFragment getOrderByFragment() {
        return this.orderByFragment;
    }
    
    @Override
    public OrderByFragment getManyToManyOrderByFragment() {
        return this.manyToManyOrderByFragment;
    }
    
    @Override
    public String getSeparateCollectionTable() {
        return this.separateCollectionTable;
    }
    
    @Override
    public boolean containsTableReference(final String tableExpression) {
        return tableExpression.equals(this.separateCollectionTable);
    }
    
    @Override
    public Generator getGenerator() {
        return null;
    }
    
    @Override
    public String getFetchableName() {
        return this.getAttributeName();
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public FetchStyle getStyle() {
        return this.fetchStyle;
    }
    
    @Override
    public FetchTiming getTiming() {
        return this.fetchTiming;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return false;
    }
    
    @Override
    public void applySoftDeleteRestrictions(final TableGroup tableGroup, final PredicateConsumer predicateConsumer) {
        if (!this.hasSoftDelete()) {
            return;
        }
        if (this.getCollectionDescriptor().isOneToMany() || this.getCollectionDescriptor().isManyToMany()) {
            final EntityCollectionPart elementDescriptor = (EntityCollectionPart)this.getElementDescriptor();
            final EntityMappingType associatedEntityDescriptor = elementDescriptor.getAssociatedEntityMappingType();
            final SoftDeleteMapping softDeleteMapping = associatedEntityDescriptor.getSoftDeleteMapping();
            if (softDeleteMapping != null) {
                final Predicate softDeleteRestriction = SoftDeleteHelper.createNonSoftDeletedRestriction(tableGroup.resolveTableReference(associatedEntityDescriptor.getSoftDeleteTableDetails().getTableName()), softDeleteMapping);
                predicateConsumer.applyPredicate(softDeleteRestriction);
            }
        }
        final SoftDeleteMapping softDeleteMapping2 = this.getSoftDeleteMapping();
        if (softDeleteMapping2 != null) {
            final Predicate softDeleteRestriction2 = SoftDeleteHelper.createNonSoftDeletedRestriction(tableGroup.resolveTableReference(this.getSoftDeleteTableDetails().getTableName()), softDeleteMapping2);
            predicateConsumer.applyPredicate(softDeleteRestriction2);
        }
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final TableGroup collectionTableGroup = creationState.getSqlAstCreationState().getFromClauseAccess().getTableGroup(navigablePath);
        assert collectionTableGroup != null;
        creationState.registerVisitedAssociationKey(this.fkDescriptor.getAssociationKey());
        return new CollectionDomainResult(navigablePath, this, resultVariable, tableGroup, creationState);
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final boolean added = creationState.registerVisitedAssociationKey(this.fkDescriptor.getAssociationKey());
        try {
            if (fetchTiming == FetchTiming.IMMEDIATE) {
                if (selected) {
                    final TableGroup collectionTableGroup = this.resolveCollectionTableGroup(fetchParent, fetchablePath, creationState, sqlAstCreationState);
                    return this.buildEagerCollectionFetch(fetchablePath, this, collectionTableGroup, this.referencedPropertyName != null, fetchParent, creationState);
                }
                return this.createSelectEagerCollectionFetch(fetchParent, fetchablePath, creationState, sqlAstCreationState);
            }
            else {
                if (this.getCollectionDescriptor().getCollectionType().hasHolder()) {
                    return this.createSelectEagerCollectionFetch(fetchParent, fetchablePath, creationState, sqlAstCreationState);
                }
                return this.createDelayedCollectionFetch(fetchParent, fetchablePath, creationState, sqlAstCreationState);
            }
        }
        finally {
            if (added) {
                creationState.removeVisitedAssociationKey(this.fkDescriptor.getAssociationKey());
            }
        }
    }
    
    protected Fetch buildDelayedCollectionFetch(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedAttribute, final FetchParent fetchParent, final DomainResult<?> collectionKeyResult, final boolean unfetched) {
        return new DelayedCollectionFetch(fetchedPath, fetchedAttribute, fetchParent, collectionKeyResult, unfetched);
    }
    
    protected Fetch buildSelectEagerCollectionFetch(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedAttribute, final DomainResult<?> collectionKeyDomainResult, final FetchParent fetchParent) {
        return new SelectEagerCollectionFetch(fetchedPath, fetchedAttribute, collectionKeyDomainResult, fetchParent);
    }
    
    protected Fetch buildEagerCollectionFetch(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedAttribute, final TableGroup collectionTableGroup, final boolean needsCollectionKeyResult, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        return new EagerCollectionFetch(fetchedPath, fetchedAttribute, collectionTableGroup, needsCollectionKeyResult, fetchParent, creationState);
    }
    
    @Override
    public Fetch resolveCircularFetch(final NavigablePath fetchablePath, final FetchParent fetchParent, final FetchTiming fetchTiming, final DomainResultCreationState creationState) {
        if (fetchTiming == FetchTiming.IMMEDIATE) {
            final boolean alreadyVisited = creationState.isAssociationKeyVisited(this.fkDescriptor.getAssociationKey());
            if (alreadyVisited) {
                return this.createSelectEagerCollectionFetch(fetchParent, fetchablePath, creationState, creationState.getSqlAstCreationState());
            }
        }
        return null;
    }
    
    private Fetch createSelectEagerCollectionFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final DomainResultCreationState creationState, final SqlAstCreationState sqlAstCreationState) {
        DomainResult<?> collectionKeyDomainResult;
        if (this.referencedPropertyName != null) {
            collectionKeyDomainResult = this.getKeyDescriptor().createTargetDomainResult(fetchablePath, sqlAstCreationState.getFromClauseAccess().getTableGroup(fetchParent.getNavigablePath()), fetchParent, creationState);
        }
        else {
            collectionKeyDomainResult = null;
        }
        return this.buildSelectEagerCollectionFetch(fetchablePath, this, collectionKeyDomainResult, fetchParent);
    }
    
    private TableGroup resolveCollectionTableGroup(final FetchParent fetchParent, final NavigablePath fetchablePath, final DomainResultCreationState creationState, final SqlAstCreationState sqlAstCreationState) {
        final FromClauseAccess fromClauseAccess = sqlAstCreationState.getFromClauseAccess();
        return fromClauseAccess.resolveTableGroup(fetchablePath, p -> {
            final TableGroup lhsTableGroup = fromClauseAccess.getTableGroup(fetchParent.getNavigablePath());
            final TableGroupJoin tableGroupJoin = this.createTableGroupJoin(fetchablePath, lhsTableGroup, null, null, SqlAstJoinType.LEFT, true, false, creationState.getSqlAstCreationState());
            lhsTableGroup.addTableGroupJoin(tableGroupJoin);
            return tableGroupJoin.getJoinedGroup();
        });
    }
    
    private Fetch createDelayedCollectionFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final DomainResultCreationState creationState, final SqlAstCreationState sqlAstCreationState) {
        final EntityMappingType containingEntityMapping = this.findContainingEntityMapping();
        DomainResult<?> collectionKeyDomainResult;
        boolean unfetched;
        if (fetchParent.getReferencedModePart() == containingEntityMapping && containingEntityMapping.getEntityPersister().getPropertyLaziness()[this.getStateArrayPosition()]) {
            collectionKeyDomainResult = null;
            unfetched = true;
        }
        else {
            if (this.referencedPropertyName != null) {
                collectionKeyDomainResult = this.getKeyDescriptor().createTargetDomainResult(fetchablePath, sqlAstCreationState.getFromClauseAccess().getTableGroup(fetchParent.getNavigablePath()), fetchParent, creationState);
            }
            else {
                collectionKeyDomainResult = null;
            }
            unfetched = false;
        }
        return this.buildDelayedCollectionFetch(fetchablePath, this, fetchParent, collectionKeyDomainResult, unfetched);
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.sqlAliasStem;
    }
    
    @Override
    public SqlAstJoinType getDefaultSqlAstJoinType(final TableGroup parentTableGroup) {
        return SqlAstJoinType.LEFT;
    }
    
    @Override
    public boolean isSimpleJoinPredicate(final Predicate predicate) {
        return this.fkDescriptor.isSimpleJoinPredicate(predicate);
    }
    
    @Override
    public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
        final PredicateCollector obj;
        final PredicateCollector collectionPredicateCollector = obj = new PredicateCollector();
        Objects.requireNonNull(obj);
        final TableGroup tableGroup = this.createRootTableGroupJoin(navigablePath, lhs, explicitSourceAlias, explicitSqlAliasBase, requestedJoinType, fetched, addsPredicate, obj::applyPredicate, creationState);
        PredicateCollector predicateCollector;
        if (tableGroup.getNestedTableGroupJoins().isEmpty()) {
            predicateCollector = new PredicateCollector();
        }
        else {
            predicateCollector = collectionPredicateCollector;
        }
        final CollectionPersister collectionDescriptor = this.getCollectionDescriptor();
        final PredicateCollector obj2 = predicateCollector;
        Objects.requireNonNull(obj2);
        collectionDescriptor.applyBaseRestrictions(obj2::applyPredicate, tableGroup, true, creationState.getLoadQueryInfluencers().getEnabledFilters(), false, null, creationState);
        final CollectionPersister collectionDescriptor2 = this.getCollectionDescriptor();
        final PredicateCollector obj3 = predicateCollector;
        Objects.requireNonNull(obj3);
        collectionDescriptor2.applyBaseManyToManyRestrictions(obj3::applyPredicate, tableGroup, true, creationState.getLoadQueryInfluencers().getEnabledFilters(), null, creationState);
        final PredicateCollector obj4 = predicateCollector;
        Objects.requireNonNull(obj4);
        this.applySoftDeleteRestriction(obj4::applyPredicate, tableGroup, creationState);
        if (fetched) {
            if (this.orderByFragment != null) {
                creationState.applyOrdering(tableGroup, this.orderByFragment);
            }
            if (this.manyToManyOrderByFragment != null) {
                creationState.applyOrdering(tableGroup, this.manyToManyOrderByFragment);
            }
        }
        final TableGroupJoin tableGroupJoin = new TableGroupJoin(navigablePath, this.determineSqlJoinType(lhs, requestedJoinType, fetched), tableGroup, collectionPredicateCollector.getPredicate());
        if (predicateCollector != collectionPredicateCollector) {
            final TableGroupJoin joinForPredicate = TableGroupJoinHelper.determineJoinForPredicateApply(tableGroupJoin);
            joinForPredicate.applyPredicate(predicateCollector.getPredicate());
        }
        return tableGroupJoin;
    }
    
    private boolean hasSoftDelete() {
        if (this.hasSoftDelete == null) {
            if (this.softDeleteMapping != null) {
                this.hasSoftDelete = true;
            }
            else if (this.getElementDescriptor() instanceof EntityCollectionPart) {
                final EntityMappingType associatedEntityMapping = ((EntityCollectionPart)this.getElementDescriptor()).getAssociatedEntityMappingType();
                this.hasSoftDelete = (associatedEntityMapping.getSoftDeleteMapping() != null);
            }
            else {
                this.hasSoftDelete = false;
            }
        }
        return this.hasSoftDelete;
    }
    
    private void applySoftDeleteRestriction(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        if (!this.hasSoftDelete()) {
            return;
        }
        if (this.getElementDescriptor() instanceof EntityCollectionPart) {
            final EntityMappingType entityMappingType = ((EntityCollectionPart)this.getElementDescriptor()).getAssociatedEntityMappingType();
            final SoftDeleteMapping softDeleteMapping = entityMappingType.getSoftDeleteMapping();
            if (softDeleteMapping != null) {
                final TableDetails softDeleteTable = entityMappingType.getSoftDeleteTableDetails();
                predicateConsumer.accept(SoftDeleteHelper.createNonSoftDeletedRestriction(tableGroup.resolveTableReference(softDeleteTable.getTableName()), softDeleteMapping, creationState.getSqlExpressionResolver()));
            }
        }
        final SoftDeleteMapping softDeleteMapping2 = this.getSoftDeleteMapping();
        if (softDeleteMapping2 != null) {
            final TableDetails softDeleteTable2 = this.getSoftDeleteTableDetails();
            predicateConsumer.accept(SoftDeleteHelper.createNonSoftDeletedRestriction(tableGroup.resolveTableReference(softDeleteTable2.getTableName()), softDeleteMapping2, creationState.getSqlExpressionResolver()));
        }
    }
    
    @Override
    public SqlAstJoinType determineSqlJoinType(final TableGroup lhs, final SqlAstJoinType requestedJoinType, final boolean fetched) {
        if (this.hasSoftDelete()) {
            return SqlAstJoinType.LEFT;
        }
        if (requestedJoinType != null) {
            return requestedJoinType;
        }
        if (fetched) {
            return this.getDefaultSqlAstJoinType(lhs);
        }
        return SqlAstJoinType.INNER;
    }
    
    @Override
    public TableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        return this.createRootTableGroupJoin(navigablePath, lhs, explicitSourceAlias, explicitSqlAliasBase, requestedJoinType, fetched, false, predicateConsumer, creationState);
    }
    
    private TableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        final CollectionPersister collectionDescriptor = this.getCollectionDescriptor();
        final SqlAstJoinType joinType = this.determineSqlJoinType(lhs, requestedJoinType, fetched);
        final SqlAliasBase sqlAliasBase = creationState.getSqlAliasBaseGenerator().createSqlAliasBase(this.getSqlAliasStem());
        TableGroup tableGroup;
        if (collectionDescriptor.isOneToMany()) {
            tableGroup = this.createOneToManyTableGroup(lhs.canUseInnerJoins() && joinType == SqlAstJoinType.INNER, joinType, navigablePath, fetched, addsPredicate, explicitSourceAlias, sqlAliasBase, creationState);
        }
        else {
            tableGroup = this.createCollectionTableGroup(lhs.canUseInnerJoins() && joinType == SqlAstJoinType.INNER, joinType, navigablePath, fetched, addsPredicate, explicitSourceAlias, sqlAliasBase, creationState);
        }
        if (predicateConsumer != null) {
            predicateConsumer.accept(this.getKeyDescriptor().generateJoinPredicate(lhs, tableGroup, creationState));
        }
        return tableGroup;
    }
    
    public void setForeignKeyDescriptor(final ForeignKeyDescriptor fkDescriptor) {
        this.fkDescriptor = fkDescriptor;
    }
    
    private TableGroup createOneToManyTableGroup(final boolean canUseInnerJoins, final SqlAstJoinType joinType, final NavigablePath navigablePath, final boolean fetched, final boolean addsPredicate, final String sourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstCreationState creationState) {
        final SqlAliasBase sqlAliasBase = SqlAliasBase.from(explicitSqlAliasBase, sourceAlias, this, creationState.getSqlAliasBaseGenerator());
        final TableGroup elementTableGroup = ((OneToManyCollectionPart)this.elementDescriptor).createAssociatedTableGroup(canUseInnerJoins, navigablePath.append(CollectionPart.Nature.ELEMENT.getName()), fetched, sourceAlias, sqlAliasBase, creationState);
        final OneToManyTableGroup tableGroup = new OneToManyTableGroup(this, elementTableGroup, creationState.getCreationContext().getSessionFactory());
        final boolean nestedJoin = joinType != SqlAstJoinType.INNER && (addsPredicate || this.isAffectedByEnabledFilters(creationState.getLoadQueryInfluencers(), creationState.applyOnlyLoadByKeyFilters()) || this.collectionDescriptor.hasWhereRestrictions());
        if (this.indexDescriptor instanceof TableGroupJoinProducer) {
            final TableGroupJoin tableGroupJoin = ((TableGroupJoinProducer)this.indexDescriptor).createTableGroupJoin(navigablePath.append(CollectionPart.Nature.INDEX.getName()), tableGroup, null, sqlAliasBase, joinType, fetched, false, creationState);
            tableGroup.registerIndexTableGroup(tableGroupJoin, nestedJoin);
        }
        return tableGroup;
    }
    
    private TableGroup createCollectionTableGroup(final boolean canUseInnerJoins, final SqlAstJoinType joinType, final NavigablePath navigablePath, final boolean fetched, final boolean addsPredicate, final String sourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstCreationState creationState) {
        assert !this.getCollectionDescriptor().isOneToMany();
        final SqlAliasBase sqlAliasBase = SqlAliasBase.from(explicitSqlAliasBase, sourceAlias, this, creationState.getSqlAliasBaseGenerator());
        final String collectionTableName = ((Joinable)this.collectionDescriptor).getTableName();
        final TableReference collectionTableReference = new NamedTableReference(collectionTableName, sqlAliasBase.generateNewAlias(), true);
        final CollectionTableGroup tableGroup = new CollectionTableGroup(canUseInnerJoins, navigablePath, this, fetched, sourceAlias, collectionTableReference, true, sqlAliasBase, s -> false, null, creationState.getCreationContext().getSessionFactory());
        final boolean nestedJoin = joinType != SqlAstJoinType.INNER && (addsPredicate || this.isAffectedByEnabledFilters(creationState.getLoadQueryInfluencers(), creationState.applyOnlyLoadByKeyFilters()) || this.collectionDescriptor.hasWhereRestrictions());
        if (this.elementDescriptor instanceof TableGroupJoinProducer) {
            final TableGroupJoin tableGroupJoin = ((TableGroupJoinProducer)this.elementDescriptor).createTableGroupJoin(navigablePath.append(CollectionPart.Nature.ELEMENT.getName()), tableGroup, null, sqlAliasBase, nestedJoin ? SqlAstJoinType.INNER : joinType, fetched, false, creationState);
            tableGroup.registerElementTableGroup(tableGroupJoin, nestedJoin);
        }
        if (this.indexDescriptor instanceof TableGroupJoinProducer) {
            final TableGroupJoin tableGroupJoin = ((TableGroupJoinProducer)this.indexDescriptor).createTableGroupJoin(navigablePath.append(CollectionPart.Nature.INDEX.getName()), tableGroup, null, sqlAliasBase, nestedJoin ? SqlAstJoinType.INNER : joinType, fetched, false, creationState);
            tableGroup.registerIndexTableGroup(tableGroupJoin, nestedJoin);
        }
        return tableGroup;
    }
    
    @Override
    public TableGroup createRootTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final Supplier<Consumer<Predicate>> additionalPredicateCollectorAccess, final SqlAstCreationState creationState) {
        if (this.getCollectionDescriptor().isOneToMany()) {
            return this.createOneToManyTableGroup(canUseInnerJoins, SqlAstJoinType.INNER, navigablePath, false, false, explicitSourceAlias, explicitSqlAliasBase, creationState);
        }
        return this.createCollectionTableGroup(canUseInnerJoins, SqlAstJoinType.INNER, navigablePath, false, false, explicitSourceAlias, explicitSqlAliasBase, creationState);
    }
    
    @Override
    public int getBatchSize() {
        return this.getCollectionDescriptor().getBatchSize();
    }
    
    @Override
    public boolean isAffectedByEnabledFilters(final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKeyFilters) {
        return this.getCollectionDescriptor().isAffectedByEnabledFilters(influencers, onlyApplyForLoadByKeyFilters);
    }
    
    @Override
    public boolean isAffectedByEntityGraph(final LoadQueryInfluencers influencers) {
        return this.getCollectionDescriptor().isAffectedByEntityGraph(influencers);
    }
    
    @Override
    public void registerAffectingFetchProfile(final String fetchProfileName) {
        if (this.collectionDescriptor instanceof FetchProfileAffectee) {
            ((FetchProfileAffectee)this.collectionDescriptor).registerAffectingFetchProfile(fetchProfileName);
        }
    }
    
    @Override
    public boolean isAffectedByEnabledFetchProfiles(final LoadQueryInfluencers influencers) {
        return this.getCollectionDescriptor().isAffectedByEnabledFetchProfiles(influencers);
    }
    
    @Override
    public String getRootPathName() {
        return this.getCollectionDescriptor().getRole();
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        if (this.elementDescriptor instanceof ModelPartContainer) {
            final ModelPart subPart = ((ModelPartContainer)this.elementDescriptor).findSubPart(name, null);
            if (subPart != null) {
                return subPart;
            }
        }
        final CollectionPart.Nature nature = CollectionPart.Nature.fromName(name);
        if (nature != null) {
            switch (nature) {
                case ELEMENT: {
                    return this.elementDescriptor;
                }
                case INDEX: {
                    return this.indexDescriptor;
                }
                case ID: {
                    return this.identifierDescriptor;
                }
            }
        }
        return null;
    }
    
    @Override
    public void forEachSubPart(final IndexedConsumer<ModelPart> consumer, final EntityMappingType treatTarget) {
        consumer.accept(0, this.elementDescriptor);
        int position = 1;
        if (this.indexDescriptor != null) {
            consumer.accept(position++, this.indexDescriptor);
        }
        if (this.identifierDescriptor != null) {
            consumer.accept(position + 1, this.identifierDescriptor);
        }
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.elementDescriptor.applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.elementDescriptor.applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        consumer.accept(this.elementDescriptor);
        if (this.indexDescriptor != null) {
            consumer.accept(this.indexDescriptor);
        }
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.getKeyDescriptor().getKeyTable();
    }
    
    @Override
    public int getJdbcTypeCount() {
        return 0;
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        throw new IndexOutOfBoundsException(index);
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        return null;
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return 0;
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.elementDescriptor.disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.elementDescriptor.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.elementDescriptor.forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public String toString() {
        return "PluralAttribute(" + this.getCollectionDescriptor().getRole();
    }
    
    static {
        log = Logger.getLogger(PluralAttributeMappingImpl.class);
    }
    
    public interface Aware
    {
        void injectAttributeMapping(final PluralAttributeMapping p0);
    }
}
