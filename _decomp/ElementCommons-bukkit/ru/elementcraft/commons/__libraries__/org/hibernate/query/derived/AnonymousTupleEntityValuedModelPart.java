// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityRowIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityAssociationMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.OneToManyCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SingleAttributeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.LazyTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;

@Incubating
public class AnonymousTupleEntityValuedModelPart implements EntityValuedModelPart, EntityMappingType, TableGroupJoinProducer, ValuedModelPart, LazyTableGroup.ParentTableGroupUseChecker
{
    private final EntityIdentifierMapping identifierMapping;
    private final DomainType<?> domainType;
    private final String componentName;
    private final EntityValuedModelPart delegate;
    private final Set<String> targetKeyPropertyNames;
    private final int fetchableIndex;
    
    public AnonymousTupleEntityValuedModelPart(final EntityIdentifierMapping identifierMapping, final DomainType<?> domainType, final String componentName, final EntityValuedModelPart delegate, final int fetchableIndex) {
        this.identifierMapping = identifierMapping;
        this.domainType = domainType;
        this.componentName = componentName;
        this.delegate = delegate;
        final EntityPersister persister = ((EntityMappingType)delegate.getPartMappingType()).getEntityPersister();
        final Set<String> targetKeyPropertyNames = new HashSet<String>();
        targetKeyPropertyNames.add("{id}");
        ToOneAttributeMapping.addPrefixedPropertyNames(targetKeyPropertyNames, persister.getIdentifierPropertyName(), persister.getIdentifierType(), persister.getFactory());
        this.targetKeyPropertyNames = targetKeyPropertyNames;
        this.fetchableIndex = fetchableIndex;
    }
    
    public ModelPart getForeignKeyPart() {
        return this.identifierMapping;
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        if (this.identifierMapping instanceof SingleAttributeIdentifierMapping) {
            if (this.identifierMapping.getAttributeName().equals(name)) {
                return this.identifierMapping;
            }
        }
        else {
            final ModelPart subPart = ((CompositeIdentifierMapping)this.identifierMapping).getPartMappingType().findSubPart(name, treatTargetType);
            if (subPart != null) {
                return subPart;
            }
        }
        return this.delegate.findSubPart(name, treatTargetType);
    }
    
    @Override
    public void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        this.delegate.visitSubParts(consumer, treatTargetType);
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this;
    }
    
    @Override
    public MappingType getMappedType() {
        return this.getPartMappingType();
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.domainType.getExpressibleJavaType();
    }
    
    @Override
    public String getPartName() {
        return this.componentName;
    }
    
    @Override
    public String getContainingTableExpression() {
        return "";
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.delegate.getJdbcTypeCount();
    }
    
    @Override
    public int getNumberOfAttributeMappings() {
        return this.delegate.getEntityMappingType().getNumberOfAttributeMappings();
    }
    
    @Override
    public AttributeMapping getAttributeMapping(final int position) {
        return this.delegate.getEntityMappingType().getAttributeMapping(position);
    }
    
    @Override
    public AttributeMappingsList getAttributeMappings() {
        return this.delegate.getEntityMappingType().getAttributeMappings();
    }
    
    @Override
    public void forEachAttributeMapping(final Consumer<? super AttributeMapping> action) {
        this.delegate.getEntityMappingType().forEachAttributeMapping(action);
    }
    
    @Override
    public Object[] getValues(final Object instance) {
        return this.delegate.getEntityMappingType().getValues(instance);
    }
    
    @Override
    public Object getValue(final Object instance, final int position) {
        return this.delegate.getEntityMappingType().getValue(instance, position);
    }
    
    @Override
    public void setValues(final Object instance, final Object[] resolvedValues) {
        this.delegate.getEntityMappingType().setValues(instance, resolvedValues);
    }
    
    @Override
    public void setValue(final Object instance, final int position, final Object value) {
        this.delegate.getEntityMappingType().setValue(instance, position, value);
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.identifierMapping.getJdbcMapping(index);
    }
    
    @Override
    public JdbcMapping getSingleJdbcMapping() {
        return this.identifierMapping.getSingleJdbcMapping();
    }
    
    @Override
    public int forEachSelectable(final SelectableConsumer consumer) {
        return this.forEachSelectable(0, consumer);
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        return this.identifierMapping.forEachSelectable(offset, consumer);
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        return this.identifierMapping.getSelectable(columnIndex);
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.delegate.getJavaType();
    }
    
    @Override
    public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
        final SqlAstJoinType joinType = Objects.requireNonNullElse(requestedJoinType, SqlAstJoinType.INNER);
        final LazyTableGroup lazyTableGroup = this.createRootTableGroupJoin(navigablePath, lhs, explicitSourceAlias, explicitSqlAliasBase, requestedJoinType, fetched, (Consumer<Predicate>)null, creationState);
        final TableGroupJoin tableGroupJoin = new TableGroupJoin(navigablePath, joinType, lazyTableGroup, null);
        final LazyTableGroup lazyTableGroup2 = lazyTableGroup;
        final TableGroupJoin obj = tableGroupJoin;
        Objects.requireNonNull(obj);
        lazyTableGroup2.setTableGroupInitializerCallback(this.createTableGroupInitializerCallback(lhs, obj::applyPredicate, creationState));
        return tableGroupJoin;
    }
    
    private Consumer<TableGroup> createTableGroupInitializerCallback(final TableGroup lhs, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        final SqlExpressionResolver sqlExpressionResolver = creationState.getSqlExpressionResolver();
        List<SelectableMapping> keyMappings;
        List<SelectableMapping> targetMappings;
        if (this.delegate instanceof OneToManyCollectionPart) {
            final OneToManyCollectionPart oneToMany = (OneToManyCollectionPart)this.delegate;
            final PluralAttributeMapping pluralAttribute = oneToMany.getCollectionDescriptor().getAttributeMapping();
            final ModelPart keyPart = pluralAttribute.getKeyDescriptor().getKeyPart();
            final ModelPart keyTargetPart = pluralAttribute.getKeyDescriptor().getTargetPart();
            keyMappings = (List<SelectableMapping>)CollectionHelper.arrayList(keyPart.getJdbcTypeCount());
            keyPart.forEachSelectable((selectionIndex, selectableMapping) -> keyMappings.add(selectableMapping));
            targetMappings = (List<SelectableMapping>)CollectionHelper.arrayList(keyTargetPart.getJdbcTypeCount());
            keyTargetPart.forEachSelectable((selectionIndex, selectableMapping) -> targetMappings.add(selectableMapping));
        }
        else {
            final EntityAssociationMapping associationMapping = (EntityAssociationMapping)this.delegate;
            if (associationMapping.isReferenceToPrimaryKey() && associationMapping.getSideNature() == ForeignKeyDescriptor.Nature.KEY) {
                final ModelPart targetJoinModelPart = associationMapping.getForeignKeyDescriptor().getPart(associationMapping.getSideNature().inverse());
                targetMappings = new ArrayList<SelectableMapping>(targetJoinModelPart.getJdbcTypeCount());
                targetJoinModelPart.forEachSelectable(0, (i, selectableMapping) -> targetMappings.add(selectableMapping));
                keyMappings = new ArrayList<SelectableMapping>(targetJoinModelPart.getJdbcTypeCount());
                associationMapping.getForeignKeyDescriptor().getPart(associationMapping.getSideNature()).forEachSelectable(0, (i, selectableMapping) -> keyMappings.add(selectableMapping));
            }
            else {
                final ModelPart targetJoinModelPart = this.delegate.getEntityMappingType().getIdentifierMapping();
                targetMappings = new ArrayList<SelectableMapping>(targetJoinModelPart.getJdbcTypeCount());
                targetJoinModelPart.forEachSelectable(0, (i, selectableMapping) -> targetMappings.add(selectableMapping));
                keyMappings = targetMappings;
            }
        }
        final TableReference tableReference = lhs.getPrimaryTableReference();
        final List<ColumnReference> keyColumnReferences = new ArrayList<ColumnReference>(this.identifierMapping.getJdbcTypeCount());
        this.identifierMapping.forEachSelectable((i, selectableMapping) -> keyColumnReferences.add(sqlExpressionResolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableReference, keyMappings.get(i).getSelectionExpression(), keyMappings.get(i).getJdbcMapping()), state -> new ColumnReference(tableReference, selectableMapping))));
        if (keyMappings != targetMappings) {
            this.identifierMapping.forEachSelectable((i, selectableMapping) -> sqlExpressionResolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableReference, targetMappings.get(i).getSelectionExpression(), targetMappings.get(i).getJdbcMapping()), state -> new ColumnReference(tableReference, selectableMapping)));
        }
        final Consumer<TableGroup> tableGroupInitializerCallback = tg -> this.identifierMapping.forEachSelectable((i, selectableMapping) -> {
            final SelectableMapping targetMapping = targetMappings.get(i);
            final TableReference targetTableReference = tg.resolveTableReference(null, targetMapping.getContainingTableExpression());
            new ComparisonPredicate(keyColumnReferences.get(i), ComparisonOperator.EQUAL, new ColumnReference(targetTableReference, targetMapping));
            final ComparisonPredicate comparisonPredicate;
            predicateConsumer.accept(comparisonPredicate);
        });
        return tableGroupInitializerCallback;
    }
    
    public TableGroup createTableGroupInternal(final boolean canUseInnerJoins, final NavigablePath navigablePath, final boolean fetched, final String sourceAlias, final SqlAliasBase sqlAliasBase, final SqlAstCreationState creationState) {
        final EntityMappingType entityMappingType = this.delegate.getEntityMappingType();
        final TableReference primaryTableReference2;
        final TableReference primaryTableReference = primaryTableReference2 = entityMappingType.createPrimaryTableReference(sqlAliasBase, creationState);
        final boolean realTableGroup = true;
        final EntityMappingType rootEntityDescriptor = entityMappingType.getRootEntityDescriptor();
        Objects.requireNonNull(rootEntityDescriptor);
        return new StandardTableGroup(canUseInnerJoins, navigablePath, (TableGroupProducer)this, fetched, sourceAlias, primaryTableReference2, realTableGroup, sqlAliasBase, rootEntityDescriptor::containsTableReference, (tableExpression, tg) -> entityMappingType.createTableReferenceJoin(tableExpression, sqlAliasBase, primaryTableReference, creationState), creationState.getCreationContext().getSessionFactory());
    }
    
    @Override
    public LazyTableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType sqlAstJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        final SqlAliasBase sqlAliasBase = SqlAliasBase.from(explicitSqlAliasBase, explicitSourceAlias, this, creationState.getSqlAliasBaseGenerator());
        final boolean canUseInnerJoin = sqlAstJoinType == SqlAstJoinType.INNER || lhs.canUseInnerJoins();
        final LazyTableGroup lazyTableGroup = new LazyTableGroup(canUseInnerJoin, navigablePath, fetched, () -> this.createTableGroupInternal(canUseInnerJoin, navigablePath, fetched, null, sqlAliasBase, creationState), this, this, explicitSourceAlias, sqlAliasBase, creationState.getCreationContext().getSessionFactory(), lhs);
        if (predicateConsumer != null) {
            lazyTableGroup.setTableGroupInitializerCallback(this.createTableGroupInitializerCallback(lhs, predicateConsumer, creationState));
        }
        return lazyTableGroup;
    }
    
    @Override
    public boolean canUseParentTableGroup(final TableGroupProducer producer, final NavigablePath navigablePath, final ValuedModelPart valuedModelPart) {
        final ModelPart foreignKeyPart = this.getForeignKeyPart();
        if (foreignKeyPart instanceof AnonymousTupleNonAggregatedEntityIdentifierMapping) {
            final AnonymousTupleNonAggregatedEntityIdentifierMapping identifierMapping = (AnonymousTupleNonAggregatedEntityIdentifierMapping)foreignKeyPart;
            for (int numberOfFetchables = identifierMapping.getNumberOfFetchables(), i = 0; i < numberOfFetchables; ++i) {
                if (valuedModelPart == identifierMapping.getFetchable(i)) {
                    return true;
                }
            }
            return false;
        }
        return foreignKeyPart == valuedModelPart;
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.getPartName();
    }
    
    @Override
    public int getNumberOfFetchables() {
        return this.delegate.getNumberOfFetchables();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.delegate.getNavigableRole();
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this;
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return this.delegate.createDomainResult(navigablePath, tableGroup, resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.identifierMapping.applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.identifierMapping.applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.delegate.breakDownJdbcValues(domainValue, offset, x, y, valueConsumer, session);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.delegate.disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.delegate.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.delegate.forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> consumer, final SharedSessionContractImplementor session) {
        return this.delegate.forEachJdbcValue(value, offset, x, y, consumer, session);
    }
    
    @Override
    public boolean isExplicitPolymorphism() {
        return false;
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.delegate.forEachJdbcType(offset, action);
    }
    
    @Override
    public EntityPersister getEntityPersister() {
        return this.delegate.getEntityMappingType().getEntityPersister();
    }
    
    @Override
    public String getEntityName() {
        return this.delegate.getEntityMappingType().getEntityName();
    }
    
    @Override
    public TableDetails getMappedTableDetails() {
        return this.delegate.getEntityMappingType().getMappedTableDetails();
    }
    
    @Override
    public TableDetails getIdentifierTableDetails() {
        return this.delegate.getEntityMappingType().getIdentifierTableDetails();
    }
    
    @Override
    public void visitQuerySpaces(final Consumer<String> querySpaceConsumer) {
        this.delegate.getEntityMappingType().visitQuerySpaces(querySpaceConsumer);
    }
    
    @Override
    public AttributeMapping findDeclaredAttributeMapping(final String name) {
        return this.delegate.getEntityMappingType().findDeclaredAttributeMapping(name);
    }
    
    @Override
    public AttributeMappingsMap getDeclaredAttributeMappings() {
        return this.delegate.getEntityMappingType().getDeclaredAttributeMappings();
    }
    
    @Override
    public void visitDeclaredAttributeMappings(final Consumer<? super AttributeMapping> action) {
        this.delegate.getEntityMappingType().visitDeclaredAttributeMappings(action);
    }
    
    @Override
    public EntityIdentifierMapping getIdentifierMapping() {
        return this.delegate.getEntityMappingType().getIdentifierMapping();
    }
    
    @Override
    public EntityDiscriminatorMapping getDiscriminatorMapping() {
        return this.delegate.getEntityMappingType().getDiscriminatorMapping();
    }
    
    @Override
    public Object getDiscriminatorValue() {
        return this.delegate.getEntityMappingType().getDiscriminatorValue();
    }
    
    @Override
    public String getDiscriminatorSQLValue() {
        return this.delegate.getEntityMappingType().getDiscriminatorSQLValue();
    }
    
    @Override
    public EntityVersionMapping getVersionMapping() {
        return this.delegate.getEntityMappingType().getVersionMapping();
    }
    
    @Override
    public OptimisticLockStyle optimisticLockStyle() {
        return this.delegate.getEntityMappingType().optimisticLockStyle();
    }
    
    @Override
    public NaturalIdMapping getNaturalIdMapping() {
        return this.delegate.getEntityMappingType().getNaturalIdMapping();
    }
    
    @Override
    public EntityRowIdMapping getRowIdMapping() {
        return this.delegate.getEntityMappingType().getRowIdMapping();
    }
    
    @Override
    public SoftDeleteMapping getSoftDeleteMapping() {
        return this.delegate.getEntityMappingType().getSoftDeleteMapping();
    }
    
    @Override
    public TableDetails getSoftDeleteTableDetails() {
        return this.delegate.getEntityMappingType().getSoftDeleteTableDetails();
    }
    
    @Override
    public void visitConstraintOrderedTables(final ConstraintOrderedTableConsumer consumer) {
        this.delegate.getEntityMappingType().visitConstraintOrderedTables(consumer);
    }
    
    @Override
    public Object loadByUniqueKey(final String propertyName, final Object uniqueKey, final SharedSessionContractImplementor session) {
        return this.delegate.getEntityMappingType().loadByUniqueKey(propertyName, uniqueKey, session);
    }
    
    @Override
    public NaturalIdLoader<?> getNaturalIdLoader() {
        return this.delegate.getEntityMappingType().getNaturalIdLoader();
    }
    
    @Override
    public MultiNaturalIdLoader<?> getMultiNaturalIdLoader() {
        return this.delegate.getEntityMappingType().getMultiNaturalIdLoader();
    }
    
    @Override
    public EntityMappingType getEntityMappingType() {
        return this;
    }
    
    @Override
    public SqlAstJoinType getDefaultSqlAstJoinType(final TableGroup parentTableGroup) {
        return (this.delegate instanceof TableGroupJoinProducer) ? ((TableGroupJoinProducer)this.delegate).getDefaultSqlAstJoinType(parentTableGroup) : null;
    }
    
    @Override
    public boolean isSimpleJoinPredicate(final Predicate predicate) {
        return this.delegate instanceof TableGroupJoinProducer && ((TableGroupJoinProducer)this.delegate).isSimpleJoinPredicate(predicate);
    }
    
    @Override
    public boolean containsTableReference(final String tableExpression) {
        return ((TableGroupProducer)this.delegate).containsTableReference(tableExpression);
    }
    
    @Override
    public int getBatchSize() {
        return -1;
    }
    
    @Override
    public boolean isAffectedByInfluencers(final LoadQueryInfluencers influencers) {
        return false;
    }
    
    @Override
    public boolean isAffectedByEnabledFilters(final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKeyFilters) {
        return false;
    }
    
    @Override
    public boolean isNotAffectedByInfluencers(final LoadQueryInfluencers influencers) {
        return true;
    }
}
