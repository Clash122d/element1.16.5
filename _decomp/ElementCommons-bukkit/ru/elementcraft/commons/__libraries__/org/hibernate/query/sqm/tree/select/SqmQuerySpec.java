// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEmbeddedValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAliasedNodeRef;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryStructure;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClauseContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClauseContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;

public class SqmQuerySpec<T> extends SqmQueryPart<T> implements SqmNode, SqmFromClauseContainer, SqmWhereClauseContainer, JpaQueryStructure<T>
{
    private SqmFromClause fromClause;
    private SqmSelectClause selectClause;
    private SqmWhereClause whereClause;
    private boolean hasPositionalGroupItem;
    private List<SqmExpression<?>> groupByClauseExpressions;
    private SqmPredicate havingClausePredicate;
    
    public SqmQuerySpec(final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.groupByClauseExpressions = Collections.emptyList();
        this.fromClause = new SqmFromClause();
    }
    
    public SqmQuerySpec(final SqmQuerySpec<T> original, final SqmCopyContext context) {
        super(original, context);
        this.groupByClauseExpressions = Collections.emptyList();
        this.fromClause = original.fromClause.copy(context);
        if (original.selectClause != null) {
            this.selectClause = original.selectClause.copy(context);
        }
        if (original.whereClause != null) {
            this.whereClause = original.whereClause.copy(context);
        }
        this.hasPositionalGroupItem = original.hasPositionalGroupItem;
        if (!original.groupByClauseExpressions.isEmpty()) {
            this.groupByClauseExpressions = new ArrayList<SqmExpression<?>>(original.groupByClauseExpressions.size());
            for (final SqmExpression<?> groupByClauseExpression : original.groupByClauseExpressions) {
                this.groupByClauseExpressions.add(groupByClauseExpression.copy(context));
            }
        }
        if (original.havingClausePredicate != null) {
            this.havingClausePredicate = original.havingClausePredicate.copy(context);
        }
    }
    
    @Override
    public SqmQuerySpec<T> copy(final SqmCopyContext context) {
        final SqmQuerySpec<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmQuerySpec<T> querySpec = context.registerCopy(this, new SqmQuerySpec(this.nodeBuilder()));
        querySpec.fromClause = this.fromClause.copy(context);
        if (this.selectClause != null) {
            querySpec.selectClause = this.selectClause.copy(context);
        }
        if (this.whereClause != null) {
            querySpec.whereClause = this.whereClause.copy(context);
        }
        querySpec.hasPositionalGroupItem = this.hasPositionalGroupItem;
        if (!this.groupByClauseExpressions.isEmpty()) {
            querySpec.groupByClauseExpressions = new ArrayList<SqmExpression<?>>(this.groupByClauseExpressions.size());
            for (final SqmExpression<?> groupByClauseExpression : this.groupByClauseExpressions) {
                querySpec.groupByClauseExpressions.add(groupByClauseExpression.copy(context));
            }
        }
        if (this.havingClausePredicate != null) {
            querySpec.havingClausePredicate = this.havingClausePredicate.copy(context);
        }
        this.copyTo(querySpec, context);
        return querySpec;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitQuerySpec(this);
    }
    
    @Override
    public SqmQuerySpec<T> getFirstQuerySpec() {
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> getLastQuerySpec() {
        return this;
    }
    
    @Override
    public boolean isSimpleQueryPart() {
        return true;
    }
    
    @Override
    public SqmFromClause getFromClause() {
        return this.fromClause;
    }
    
    public void setFromClause(final SqmFromClause fromClause) {
        if (fromClause != null) {
            this.fromClause = fromClause;
        }
    }
    
    public boolean producesUniqueResults() {
        if (this.fromClause.getRoots().size() != 1) {
            return false;
        }
        final SqmRoot<?> sqmRoot = this.fromClause.getRoots().get(0);
        if (this.selectClause != null) {
            final List<SqmSelection<?>> selections = this.selectClause.getSelections();
            if (selections.size() != 1 || selections.get(0).getSelectableNode() != sqmRoot) {
                return false;
            }
        }
        final List<SqmFrom<?, ?>> fromNodes = new ArrayList<SqmFrom<?, ?>>(sqmRoot.getSqmJoins().size() + 1);
        fromNodes.add(sqmRoot);
        while (!fromNodes.isEmpty()) {
            final SqmFrom<?, ?> fromNode = fromNodes.remove(fromNodes.size() - 1);
            for (final SqmJoin<?, ?> sqmJoin : fromNode.getSqmJoins()) {
                if (!(sqmJoin instanceof SqmAttributeJoin)) {
                    return false;
                }
                final SqmAttributeJoin<?, ?> join = (SqmAttributeJoin)sqmJoin;
                if (join.getAttribute().isCollection()) {
                    return false;
                }
                fromNodes.add(sqmJoin);
            }
            fromNodes.addAll(fromNode.getSqmTreats());
        }
        return true;
    }
    
    public boolean containsCollectionFetches() {
        final List<SqmFrom<?, ?>> fromNodes = new ArrayList<SqmFrom<?, ?>>(this.fromClause.getRoots());
        while (!fromNodes.isEmpty()) {
            final SqmFrom<?, ?> fromNode = fromNodes.remove(fromNodes.size() - 1);
            for (final SqmJoin<?, ?> sqmJoin : fromNode.getSqmJoins()) {
                if (sqmJoin instanceof SqmAttributeJoin) {
                    final SqmAttributeJoin<?, ?> join = (SqmAttributeJoin)sqmJoin;
                    if (join.isFetched() && join.getAttribute().isCollection()) {
                        return true;
                    }
                }
                fromNodes.add(sqmJoin);
            }
            fromNodes.addAll(fromNode.getSqmTreats());
        }
        return false;
    }
    
    public SqmSelectClause getSelectClause() {
        return this.selectClause;
    }
    
    public void setSelectClause(final SqmSelectClause selectClause) {
        this.selectClause = selectClause;
    }
    
    @Override
    public SqmWhereClause getWhereClause() {
        return this.whereClause;
    }
    
    public void setWhereClause(final SqmWhereClause whereClause) {
        this.whereClause = whereClause;
    }
    
    @Override
    public void applyPredicate(final SqmPredicate predicate) {
        if (predicate == null) {
            return;
        }
        if (this.whereClause == null) {
            this.whereClause = new SqmWhereClause(this.nodeBuilder());
        }
        this.whereClause.applyPredicate(predicate);
    }
    
    public boolean hasPositionalGroupItem() {
        return this.hasPositionalGroupItem;
    }
    
    public List<SqmExpression<?>> getGroupByClauseExpressions() {
        return this.groupByClauseExpressions;
    }
    
    public void setGroupByClauseExpressions(final List<SqmExpression<?>> groupByClauseExpressions) {
        this.hasPositionalGroupItem = false;
        if (groupByClauseExpressions == null) {
            this.groupByClauseExpressions = Collections.emptyList();
        }
        else {
            this.groupByClauseExpressions = groupByClauseExpressions;
            for (int i = 0; i < groupByClauseExpressions.size(); ++i) {
                final SqmExpression<?> groupItem = groupByClauseExpressions.get(i);
                if (groupItem instanceof SqmAliasedNodeRef) {
                    this.hasPositionalGroupItem = true;
                    break;
                }
            }
        }
    }
    
    public SqmPredicate getHavingClausePredicate() {
        return this.havingClausePredicate;
    }
    
    public void setHavingClausePredicate(final SqmPredicate havingClausePredicate) {
        this.havingClausePredicate = havingClausePredicate;
    }
    
    @Override
    public boolean isDistinct() {
        assert this.getSelectClause() != null;
        return this.getSelectClause().isDistinct();
    }
    
    @Override
    public SqmQuerySpec<T> setDistinct(final boolean distinct) {
        assert this.getSelectClause() != null;
        this.getSelectClause().makeDistinct(distinct);
        return this;
    }
    
    @Override
    public JpaSelection<T> getSelection() {
        assert this.getSelectClause() != null;
        return (JpaSelection<T>)this.getSelectClause().resolveJpaSelection();
    }
    
    @Override
    public SqmQuerySpec<T> setSelection(final JpaSelection<T> selection) {
        final SqmSelectClause selectClause = this.getSelectClause();
        assert selectClause != null;
        if (selection instanceof SqmSelectClause) {
            if (selection != selectClause) {
                final SqmSelectClause sqmSelectClause = (SqmSelectClause)selection;
                final List<SqmSelection<?>> selections = sqmSelectClause.getSelections();
                selectClause.setSelection(selections.get(0).getSelectableNode());
                for (int i = 1; i < selections.size(); ++i) {
                    selectClause.addSelection(selections.get(i));
                }
            }
        }
        else {
            selectClause.setSelection((SqmSelectableNode)selection);
        }
        return this;
    }
    
    @Override
    public Set<SqmRoot<?>> getRoots() {
        assert this.getFromClause() != null;
        return new HashSet<SqmRoot<?>>(this.getFromClause().getRoots());
    }
    
    @Override
    public List<SqmRoot<?>> getRootList() {
        assert this.getFromClause() != null;
        return this.getFromClause().getRoots();
    }
    
    @Override
    public SqmQuerySpec<T> addRoot(final JpaRoot<?> root) {
        if (this.getFromClause() == null) {
            this.setFromClause(new SqmFromClause());
        }
        this.getFromClause().addRoot((SqmRoot)root);
        return this;
    }
    
    @Override
    public SqmPredicate getRestriction() {
        if (this.getWhereClause() == null) {
            return null;
        }
        return this.getWhereClause().getPredicate();
    }
    
    @Override
    public SqmQuerySpec<T> setRestriction(final JpaPredicate restriction) {
        SqmWhereClause whereClause = this.getWhereClause();
        if (whereClause == null) {
            this.setWhereClause(whereClause = new SqmWhereClause(this.nodeBuilder()));
        }
        whereClause.setPredicate((SqmPredicate)restriction);
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> setRestriction(final Expression<Boolean> restriction) {
        SqmWhereClause whereClause = this.getWhereClause();
        if (whereClause == null) {
            this.setWhereClause(whereClause = new SqmWhereClause(this.nodeBuilder()));
        }
        whereClause.setPredicate(this.nodeBuilder().wrap(restriction));
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> setRestriction(final Predicate... restrictions) {
        if (restrictions == null) {
            throw new IllegalArgumentException("The predicate array cannot be null");
        }
        if (restrictions.length == 0) {
            this.setWhereClause(null);
        }
        else {
            SqmWhereClause whereClause = this.getWhereClause();
            if (whereClause == null) {
                this.setWhereClause(whereClause = new SqmWhereClause(this.nodeBuilder()));
            }
            else {
                whereClause.setPredicate(null);
            }
            for (final Predicate restriction : restrictions) {
                whereClause.applyPredicate((SqmPredicate)restriction);
            }
        }
        return this;
    }
    
    @Override
    public List<SqmExpression<?>> getGroupingExpressions() {
        return this.groupByClauseExpressions;
    }
    
    @Override
    public SqmQuerySpec<T> setGroupingExpressions(final List<? extends JpaExpression<?>> groupExpressions) {
        this.hasPositionalGroupItem = false;
        this.groupByClauseExpressions = new ArrayList<SqmExpression<?>>(groupExpressions.size());
        for (final JpaExpression<?> groupExpression : groupExpressions) {
            if (groupExpression instanceof SqmAliasedNodeRef) {
                this.hasPositionalGroupItem = true;
            }
            this.groupByClauseExpressions.add((SqmExpression)groupExpression);
        }
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> setGroupingExpressions(final JpaExpression<?>... groupExpressions) {
        this.hasPositionalGroupItem = false;
        this.groupByClauseExpressions = new ArrayList<SqmExpression<?>>(groupExpressions.length);
        for (final JpaExpression<?> groupExpression : groupExpressions) {
            if (groupExpression instanceof SqmAliasedNodeRef) {
                this.hasPositionalGroupItem = true;
            }
            this.groupByClauseExpressions.add((SqmExpression)groupExpression);
        }
        return this;
    }
    
    @Override
    public SqmPredicate getGroupRestriction() {
        return this.havingClausePredicate;
    }
    
    @Override
    public SqmQuerySpec<T> setGroupRestriction(final JpaPredicate restriction) {
        this.havingClausePredicate = (SqmPredicate)restriction;
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> setGroupRestriction(final Expression<Boolean> restriction) {
        this.havingClausePredicate = this.nodeBuilder().wrap(restriction);
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> setGroupRestriction(final Predicate... restrictions) {
        this.havingClausePredicate = this.nodeBuilder().wrap((Expression<Boolean>[])restrictions);
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> setSortSpecifications(final List<? extends JpaOrder> sortSpecifications) {
        super.setSortSpecifications(sortSpecifications);
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> setOffset(final JpaExpression<? extends Number> offset) {
        this.setOffsetExpression((SqmExpression)offset);
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> setFetch(final JpaExpression<? extends Number> fetch) {
        this.setFetchExpression((SqmExpression)fetch);
        return this;
    }
    
    @Override
    public SqmQuerySpec<T> setFetch(final JpaExpression<? extends Number> fetch, final FetchClauseType fetchClauseType) {
        this.setFetchExpression((SqmExpression)fetch, fetchClauseType);
        return this;
    }
    
    @Override
    public void validateQueryStructureAndFetchOwners() {
        this.validateFetchOwners();
    }
    
    public void validateFetchOwners() {
        if (this.getFromClause() == null) {
            return;
        }
        final List<SqmRoot<?>> roots = this.getFromClause().getRoots();
        Set<SqmFrom<?, ?>> selectedFromSet;
        if (this.selectClause == null || this.selectClause.getSelections().isEmpty()) {
            if (CollectionHelper.isEmpty(roots)) {
                throw new SemanticException("No query roots were specified");
            }
            selectedFromSet = (Set<SqmFrom<?, ?>>)Collections.singleton((SqmFrom)roots.get(0));
        }
        else {
            selectedFromSet = new HashSet<SqmFrom<?, ?>>(this.selectClause.getSelections().size());
            for (final SqmSelection<?> selection : this.selectClause.getSelections()) {
                this.collectSelectedFromSet(selectedFromSet, selection.getSelectableNode());
            }
        }
        for (final SqmRoot<?> root : roots) {
            this.validateFetchOwners(selectedFromSet, root, root);
            for (final SqmFrom<?, ?> sqmTreat : root.getSqmTreats()) {
                this.validateFetchOwners(selectedFromSet, root, sqmTreat);
            }
        }
    }
    
    private void collectSelectedFromSet(final Set<SqmFrom<?, ?>> selectedFromSet, final SqmSelectableNode<?> selectableNode) {
        if (selectableNode instanceof SqmJpaCompoundSelection) {
            final SqmJpaCompoundSelection<?> compoundSelection = (SqmJpaCompoundSelection)selectableNode;
            for (final SqmSelectableNode<?> selectionItem : compoundSelection.getSelectionItems()) {
                this.collectSelectedFromSet(selectedFromSet, selectionItem);
            }
        }
        else if (selectableNode instanceof SqmDynamicInstantiation) {
            final SqmDynamicInstantiation<?> instantiation = (SqmDynamicInstantiation)selectableNode;
            for (final SqmDynamicInstantiationArgument<?> selectionItem2 : instantiation.getArguments()) {
                this.collectSelectedFromSet(selectedFromSet, selectionItem2.getSelectableNode());
            }
        }
        else if (selectableNode instanceof SqmFrom) {
            this.collectSelectedFromSet(selectedFromSet, (SqmFrom)selectableNode);
        }
        else if (selectableNode instanceof SqmEntityValuedSimplePath) {
            final SqmEntityValuedSimplePath<?> path = (SqmEntityValuedSimplePath)selectableNode;
            if (CollectionPart.Nature.fromNameExact(path.getReferencedPathSource().getPathName()) != null && path.getLhs() instanceof SqmFrom) {
                this.collectSelectedFromSet(selectedFromSet, (SqmFrom)path.getLhs());
            }
        }
        else if (selectableNode instanceof SqmEmbeddedValuedSimplePath) {
            final SqmEmbeddedValuedSimplePath<?> path2 = (SqmEmbeddedValuedSimplePath)selectableNode;
            this.assertEmbeddableCollections(path2.getNavigablePath(), (EmbeddableDomainType)path2.getSqmType());
        }
    }
    
    private void collectSelectedFromSet(final Set<SqmFrom<?, ?>> selectedFromSet, final SqmFrom<?, ?> sqmFrom) {
        selectedFromSet.add(sqmFrom);
        for (final SqmJoin<?, ?> sqmJoin : sqmFrom.getSqmJoins()) {
            if (sqmJoin.getReferencedPathSource().getSqmPathType() instanceof EmbeddableDomainType) {
                this.collectSelectedFromSet(selectedFromSet, sqmJoin);
            }
        }
        for (final SqmFrom<?, ?> sqmTreat : sqmFrom.getSqmTreats()) {
            this.collectSelectedFromSet(selectedFromSet, sqmTreat);
        }
    }
    
    private void validateFetchOwners(final Set<SqmFrom<?, ?>> selectedFromSet, final SqmFrom<?, ?> owner, final SqmFrom<?, ?> joinContainer) {
        for (final SqmJoin<?, ?> sqmJoin : joinContainer.getSqmJoins()) {
            if (sqmJoin instanceof SqmAttributeJoin) {
                final SqmAttributeJoin<?, ?> attributeJoin = (SqmAttributeJoin)sqmJoin;
                if (attributeJoin.isFetched()) {
                    this.assertFetchOwner(selectedFromSet, owner, sqmJoin);
                    continue;
                }
            }
            for (final SqmFrom<?, ?> sqmTreat : sqmJoin.getSqmTreats()) {
                if (sqmTreat instanceof SqmAttributeJoin) {
                    final SqmAttributeJoin<?, ?> attributeJoin2 = (SqmAttributeJoin)sqmTreat;
                    if (attributeJoin2.isFetched()) {
                        this.assertFetchOwner(selectedFromSet, owner, attributeJoin2);
                        continue;
                    }
                }
                this.validateFetchOwners(selectedFromSet, sqmJoin, sqmTreat);
            }
            this.validateFetchOwners(selectedFromSet, sqmJoin, sqmJoin);
        }
    }
    
    private void assertFetchOwner(final Set<SqmFrom<?, ?>> selectedFromSet, final SqmFrom<?, ?> owner, final SqmJoin<?, ?> fetchJoin) {
        if (!selectedFromSet.contains(owner)) {
            throw new SemanticException("Query specified join fetching, but the owner of the fetched association was not present in the select list [" + fetchJoin.asLoggableText());
        }
    }
    
    private void assertEmbeddableCollections(final NavigablePath navigablePath, final EmbeddableDomainType<?> embeddableType) {
        if (!embeddableType.getPluralAttributes().isEmpty()) {
            throw new SemanticException(String.format("Explicit selection of an embeddable containing associated collections is not supported: %s", navigablePath));
        }
        for (final SingularAttribute<?, ?> attribute : embeddableType.getSingularAttributes()) {
            if (attribute.getType() instanceof EmbeddableDomainType) {
                this.assertEmbeddableCollections(navigablePath, (EmbeddableDomainType)attribute.getType());
            }
        }
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        if (this.selectClause != null) {
            sb.append("select ");
            if (this.selectClause.isDistinct()) {
                sb.append("distinct ");
            }
            final List<SqmSelection<?>> selections = this.selectClause.getSelections();
            selections.get(0).appendHqlString(sb);
            for (int i = 1; i < selections.size(); ++i) {
                sb.append(", ");
                selections.get(i).appendHqlString(sb);
            }
        }
        if (this.fromClause != null) {
            sb.append(" from");
            this.fromClause.appendHqlString(sb);
        }
        if (this.whereClause != null && this.whereClause.getPredicate() != null) {
            sb.append(" where ");
            this.whereClause.getPredicate().appendHqlString(sb);
        }
        if (!this.groupByClauseExpressions.isEmpty()) {
            sb.append(" group by ");
            this.groupByClauseExpressions.get(0).appendHqlString(sb);
            for (int j = 1; j < this.groupByClauseExpressions.size(); ++j) {
                sb.append(", ");
                this.groupByClauseExpressions.get(j).appendHqlString(sb);
            }
        }
        if (this.havingClausePredicate != null) {
            sb.append(" having ");
            this.havingClausePredicate.appendHqlString(sb);
        }
        super.appendHqlString(sb);
    }
    
    @Internal
    public boolean whereClauseContains(final NavigablePath navigablePath, final SqmToSqlAstConverter sqlAstConverter) {
        return this.whereClause != null && this.isSameOrParent(navigablePath, sqlAstConverter.resolveMetadata(this, SqmUtil::getWhereClauseNavigablePaths));
    }
    
    @Internal
    public boolean groupByClauseContains(final NavigablePath navigablePath, final SqmToSqlAstConverter sqlAstConverter) {
        return !this.groupByClauseExpressions.isEmpty() && this.isSameOrChildren(navigablePath, sqlAstConverter.resolveMetadata(this, SqmUtil::getGroupByNavigablePaths));
    }
    
    @Internal
    public boolean orderByClauseContains(final NavigablePath navigablePath, final SqmToSqlAstConverter sqlAstConverter) {
        final SqmOrderByClause orderByClause = this.getOrderByClause();
        return orderByClause != null && !orderByClause.getSortSpecifications().isEmpty() && this.isSameOrChildren(navigablePath, sqlAstConverter.resolveMetadata(this, SqmUtil::getOrderByNavigablePaths));
    }
    
    private boolean isSameOrChildren(final NavigablePath navigablePath, final List<NavigablePath> navigablePaths) {
        for (final NavigablePath path : navigablePaths) {
            if (path.isParentOrEqual(navigablePath)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isSameOrParent(final NavigablePath navigablePath, final List<NavigablePath> navigablePaths) {
        for (final NavigablePath path : navigablePaths) {
            if (navigablePath.isParentOrEqual(path)) {
                return true;
            }
        }
        return false;
    }
}
