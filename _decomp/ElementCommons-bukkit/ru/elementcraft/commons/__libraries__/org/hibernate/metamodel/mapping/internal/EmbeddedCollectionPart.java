// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardVirtualTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.PluralTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.EmbeddableFetchImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.EmbeddableResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBasicImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;

public class EmbeddedCollectionPart implements CollectionPart, EmbeddableValuedFetchable, FetchOptions
{
    private final NavigableRole navigableRole;
    private final CollectionPersister collectionDescriptor;
    private final Nature nature;
    private final EmbeddableMappingType embeddableMappingType;
    private final String containingTableExpression;
    private final PropertyAccess parentInjectionAttributePropertyAccess;
    private final String sqlAliasStem;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public EmbeddedCollectionPart(final CollectionPersister collectionDescriptor, final Nature nature, final EmbeddableMappingType embeddableMappingType, final String parentInjectionAttributeName, final String containingTableExpression, final String sqlAliasStem) {
        this.navigableRole = collectionDescriptor.getNavigableRole().appendContainer(nature.getName());
        this.collectionDescriptor = collectionDescriptor;
        this.nature = nature;
        if (parentInjectionAttributeName != null) {
            this.parentInjectionAttributePropertyAccess = PropertyAccessStrategyBasicImpl.INSTANCE.buildPropertyAccess(embeddableMappingType.getMappedJavaType().getJavaTypeClass(), parentInjectionAttributeName, true);
        }
        else {
            this.parentInjectionAttributePropertyAccess = null;
        }
        this.embeddableMappingType = embeddableMappingType;
        this.containingTableExpression = containingTableExpression;
        this.sqlAliasStem = sqlAliasStem;
    }
    
    @Override
    public PluralAttributeMapping getCollectionAttribute() {
        return this.collectionDescriptor.getAttributeMapping();
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        this.resolveTableGroup(navigablePath, creationState);
        return new EmbeddableResultImpl<T>(navigablePath, this, resultVariable, creationState);
    }
    
    @Override
    public Nature getNature() {
        return this.nature;
    }
    
    @Override
    public EmbeddableMappingType getEmbeddableTypeDescriptor() {
        return this.embeddableMappingType;
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this.getEmbeddableTypeDescriptor();
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.containingTableExpression;
    }
    
    @Override
    public PropertyAccess getParentInjectionAttributePropertyAccess() {
        return this.parentInjectionAttributePropertyAccess;
    }
    
    @Override
    public String getFetchableName() {
        return this.getNature().getName();
    }
    
    @Override
    public int getFetchableKey() {
        return (this.nature != Nature.INDEX && this.collectionDescriptor.hasIndex()) ? 1 : 0;
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public String toString() {
        return "EmbeddedCollectionPart(" + this.getNavigableRole() + ")@" + System.identityHashCode(this);
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        this.resolveTableGroup(fetchablePath, creationState);
        return new EmbeddableFetchImpl(fetchablePath, this, fetchParent, FetchTiming.IMMEDIATE, selected, creationState);
    }
    
    private TableGroup resolveTableGroup(final NavigablePath fetchablePath, final DomainResultCreationState creationState) {
        final FromClauseAccess fromClauseAccess = creationState.getSqlAstCreationState().getFromClauseAccess();
        return fromClauseAccess.resolveTableGroup(fetchablePath, np -> {
            final PluralTableGroup parentTableGroup = (PluralTableGroup)fromClauseAccess.getTableGroup(np.getParent());
            switch (this.nature) {
                case ELEMENT: {
                    return parentTableGroup.getElementTableGroup();
                }
                case INDEX: {
                    return parentTableGroup.getIndexTableGroup();
                }
                default: {
                    throw new IllegalStateException("Could not find table group for: " + np);
                }
            }
        });
    }
    
    @Override
    public SqlTuple toSqlExpression(final TableGroup tableGroup, final Clause clause, final SqmToSqlAstConverter walker, final SqlAstCreationState sqlAstCreationState) {
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final List<Expression> expressions = new ArrayList<Expression>();
        this.getEmbeddableTypeDescriptor().forEachSelectable((columnIndex, selection) -> {
            if (!EmbeddedCollectionPart.$assertionsDisabled && !this.containingTableExpression.equals(selection.getContainingTableExpression())) {
                throw new AssertionError();
            }
            else {
                final TableReference tableReference = tableGroup.resolveTableReference(tableGroup.getNavigablePath().append(this.getNavigableRole().getNavigableName()), this, selection.getContainingTableExpression());
                expressions.add(sqlExpressionResolver.resolveSqlExpression(tableReference, selection));
                return;
            }
        });
        return new SqlTuple(expressions, this);
    }
    
    @Override
    public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
        final SqlAstJoinType joinType = Objects.requireNonNullElse(requestedJoinType, SqlAstJoinType.INNER);
        final TableGroup tableGroup = this.createRootTableGroupJoin(navigablePath, lhs, explicitSourceAlias, explicitSqlAliasBase, requestedJoinType, fetched, null, creationState);
        return new TableGroupJoin(navigablePath, joinType, tableGroup, null);
    }
    
    @Override
    public TableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType sqlAstJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        assert lhs.getModelPart() instanceof PluralAttributeMapping;
        return new StandardVirtualTableGroup(navigablePath, this, lhs, fetched);
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.sqlAliasStem;
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        return this.getEmbeddableTypeDescriptor().findSubPart(name, treatTargetType);
    }
    
    @Override
    public void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        this.getEmbeddableTypeDescriptor().visitSubParts(consumer, treatTargetType);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.embeddableMappingType.applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.embeddableMappingType.applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public JavaType<?> getExpressibleJavaType() {
        return this.getJavaType();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.collectionDescriptor.getAttributeMapping().findContainingEntityMapping();
    }
    
    @Override
    public FetchStyle getStyle() {
        return FetchStyle.JOIN;
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
    
    @Override
    public boolean containsTableReference(final String tableExpression) {
        if (this.collectionDescriptor.isOneToMany()) {
            return ((EntityCollectionPart)this.collectionDescriptor.getAttributeMapping().getElementDescriptor()).getPartMappingType().containsTableReference(tableExpression);
        }
        return this.collectionDescriptor.getAttributeMapping().containsTableReference(tableExpression);
    }
}
