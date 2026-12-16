// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SetOperator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryGroup;

public class SqmQueryGroup<T> extends SqmQueryPart<T> implements JpaQueryGroup<T>
{
    private final List<SqmQueryPart<T>> queryParts;
    private SetOperator setOperator;
    
    public SqmQueryGroup(final SqmQueryPart<T> queryPart) {
        this(queryPart.nodeBuilder(), null, CollectionHelper.listOf(queryPart));
    }
    
    public SqmQueryGroup(final NodeBuilder nodeBuilder, final SetOperator setOperator, final List<SqmQueryPart<T>> queryParts) {
        super(nodeBuilder);
        this.setOperator = setOperator;
        this.queryParts = queryParts;
    }
    
    @Override
    public SqmQueryPart<T> copy(final SqmCopyContext context) {
        final SqmQueryGroup<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmQueryPart<T>> queryParts = new ArrayList<SqmQueryPart<T>>(this.queryParts.size());
        for (final SqmQueryPart<T> queryPart : this.queryParts) {
            queryParts.add(queryPart.copy(context));
        }
        final SqmQueryGroup<T> queryGroup = context.registerCopy(this, new SqmQueryGroup(this.nodeBuilder(), this.setOperator, (List<SqmQueryPart<Object>>)queryParts));
        this.copyTo(queryGroup, context);
        return queryGroup;
    }
    
    public List<SqmQueryPart<T>> queryParts() {
        return this.queryParts;
    }
    
    @Override
    public SqmQuerySpec<T> getFirstQuerySpec() {
        return this.queryParts.get(0).getFirstQuerySpec();
    }
    
    @Override
    public SqmQuerySpec<T> getLastQuerySpec() {
        return this.queryParts.get(this.queryParts.size() - 1).getLastQuerySpec();
    }
    
    @Override
    public boolean isSimpleQueryPart() {
        return this.setOperator == null && this.queryParts.size() == 1 && this.queryParts.get(0).isSimpleQueryPart();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitQueryGroup(this);
    }
    
    @Override
    public List<SqmQueryPart<T>> getQueryParts() {
        return Collections.unmodifiableList((List<? extends SqmQueryPart<T>>)this.queryParts);
    }
    
    @Override
    public SetOperator getSetOperator() {
        return this.setOperator;
    }
    
    @Override
    public void setSetOperator(final SetOperator setOperator) {
        if (setOperator == null) {
            throw new IllegalArgumentException();
        }
        this.setOperator = setOperator;
    }
    
    @Override
    public SqmQueryGroup<T> setSortSpecifications(final List<? extends JpaOrder> sortSpecifications) {
        super.setSortSpecifications(sortSpecifications);
        return this;
    }
    
    @Override
    public SqmQueryGroup<T> setOffset(final JpaExpression<? extends Number> offset) {
        super.setOffset(offset);
        return this;
    }
    
    @Override
    public SqmQueryGroup<T> setFetch(final JpaExpression<? extends Number> fetch) {
        super.setFetch(fetch);
        return this;
    }
    
    @Override
    public SqmQueryGroup<T> setFetch(final JpaExpression<? extends Number> fetch, final FetchClauseType fetchClauseType) {
        super.setFetch(fetch, fetchClauseType);
        return this;
    }
    
    @Override
    public void validateQueryStructureAndFetchOwners() {
        final SqmQuerySpec<T> firstQuerySpec = this.getFirstQuerySpec();
        firstQuerySpec.validateFetchOwners();
        final List<SqmSelection<?>> firstSelections = firstQuerySpec.getSelectClause().getSelections();
        final int firstSelectionSize = firstSelections.size();
        final List<SqmTypedNode<?>> typedNodes = new ArrayList<SqmTypedNode<?>>(firstSelectionSize);
        for (int i = 0; i < firstSelectionSize; ++i) {
            typedNodes.add(firstSelections.get(i).getSelectableNode());
        }
        this.validateQueryGroupFetchStructure(typedNodes);
    }
    
    private void validateQueryGroupFetchStructure(final List<? extends SqmTypedNode<?>> typedNodes) {
        final int firstSelectionSize = typedNodes.size();
        for (int i = 0; i < this.queryParts.size(); ++i) {
            final SqmQueryPart<T> queryPart = this.queryParts.get(i);
            if (queryPart instanceof SqmQueryGroup) {
                ((SqmQueryGroup)queryPart).validateQueryGroupFetchStructure(typedNodes);
            }
            else {
                final SqmQuerySpec<?> querySpec = (SqmQuerySpec)queryPart;
                final List<SqmSelection<?>> selections = querySpec.getSelectClause().getSelections();
                if (firstSelectionSize != selections.size()) {
                    throw new SemanticException("All query parts in a query group must have the same arity");
                }
                for (int j = 0; j < firstSelectionSize; ++j) {
                    final SqmTypedNode<?> firstSqmSelection = (SqmTypedNode<?>)typedNodes.get(j);
                    final JavaType<?> firstJavaType = firstSqmSelection.getNodeJavaType();
                    final JavaType<?> nodeJavaType = selections.get(j).getNodeJavaType();
                    if (nodeJavaType != null && firstJavaType != null && firstJavaType != nodeJavaType) {
                        throw new SemanticException("Select items of the same index must have the same java type across all query parts");
                    }
                    if (firstSqmSelection instanceof SqmFrom) {
                        final SqmFrom<?, ?> firstFrom = (SqmFrom)firstSqmSelection;
                        final SqmFrom<?, ?> from = (SqmFrom<?, ?>)selections.get(j).getSelectableNode();
                        this.validateFetchesMatch(firstFrom, from);
                    }
                }
            }
        }
    }
    
    private void validateFetchesMatch(final SqmFrom<?, ?> firstFrom, final SqmFrom<?, ?> from) {
        final Iterator<? extends SqmJoin<?, ?>> firstJoinIter = firstFrom.getSqmJoins().iterator();
        final Iterator<? extends SqmJoin<?, ?>> joinIter = from.getSqmJoins().iterator();
        while (firstJoinIter.hasNext()) {
            final SqmJoin<?, ?> firstSqmJoin = (SqmJoin<?, ?>)firstJoinIter.next();
            if (firstSqmJoin instanceof SqmAttributeJoin) {
                final SqmAttributeJoin<?, ?> firstAttrJoin = (SqmAttributeJoin)firstSqmJoin;
                if (!firstAttrJoin.isFetched()) {
                    continue;
                }
                SqmAttributeJoin<?, ?> matchingAttrJoin = null;
                while (joinIter.hasNext()) {
                    final SqmJoin<?, ?> sqmJoin = (SqmJoin<?, ?>)joinIter.next();
                    if (sqmJoin instanceof SqmAttributeJoin) {
                        final SqmAttributeJoin<?, ?> attrJoin = (SqmAttributeJoin)sqmJoin;
                        if (attrJoin.isFetched()) {
                            matchingAttrJoin = attrJoin;
                            break;
                        }
                        continue;
                    }
                }
                if (matchingAttrJoin == null || firstAttrJoin.getModel() != matchingAttrJoin.getModel()) {
                    throw new SemanticException("All query parts in a query group must have the same join fetches in the same order");
                }
                this.validateFetchesMatch(firstAttrJoin, matchingAttrJoin);
            }
        }
        while (joinIter.hasNext()) {
            final SqmJoin<?, ?> sqmJoin2 = (SqmJoin<?, ?>)joinIter.next();
            if (sqmJoin2 instanceof SqmAttributeJoin) {
                final SqmAttributeJoin<?, ?> attrJoin2 = (SqmAttributeJoin)sqmJoin2;
                if (attrJoin2.isFetched()) {
                    throw new SemanticException("All query parts in a query group must have the same join fetches in the same order");
                }
                continue;
            }
        }
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        appendQueryPart(this.queryParts.get(0), sb);
        for (int i = 1; i < this.queryParts.size(); ++i) {
            sb.append(' ');
            sb.append(this.setOperator.sqlString());
            sb.append(' ');
            appendQueryPart(this.queryParts.get(i), sb);
        }
        super.appendHqlString(sb);
    }
    
    private static void appendQueryPart(final SqmQueryPart<?> queryPart, final StringBuilder sb) {
        final boolean needsParenthesis = !queryPart.isSimpleQueryPart();
        if (needsParenthesis) {
            sb.append('(');
        }
        queryPart.appendHqlString(sb);
        if (needsParenthesis) {
            sb.append(')');
        }
    }
}
