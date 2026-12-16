// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;

public class SqmCorrelatedSingularJoin<O, T> extends SqmSingularJoin<O, T> implements SqmCorrelation<O, T>
{
    private final SqmCorrelatedRootJoin<O> correlatedRootJoin;
    private final SqmSingularJoin<O, T> correlationParent;
    
    public SqmCorrelatedSingularJoin(final SqmSingularJoin<O, T> correlationParent) {
        super(correlationParent.getLhs(), correlationParent.getNavigablePath(), (SingularPersistentAttribute<Object, T>)correlationParent.getAttribute(), correlationParent.getExplicitAlias(), SqmJoinType.INNER, false, correlationParent.nodeBuilder());
        this.correlatedRootJoin = SqmCorrelatedRootJoin.create(correlationParent, this);
        this.correlationParent = correlationParent;
    }
    
    private SqmCorrelatedSingularJoin(final SqmFrom<?, O> lhs, final SingularPersistentAttribute<O, T> joinedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder, final SqmCorrelatedRootJoin<O> correlatedRootJoin, final SqmSingularJoin<O, T> correlationParent) {
        super(lhs, correlationParent.getNavigablePath(), joinedNavigable, alias, joinType, fetched, nodeBuilder);
        this.correlatedRootJoin = correlatedRootJoin;
        this.correlationParent = correlationParent;
    }
    
    @Override
    public SqmCorrelatedSingularJoin<O, T> copy(final SqmCopyContext context) {
        final SqmCorrelatedSingularJoin<O, T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCorrelatedSingularJoin<O, T> path = context.registerCopy(this, new SqmCorrelatedSingularJoin((SqmFrom<?, Object>)this.getLhs().copy(context), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder(), (SqmCorrelatedRootJoin<Object>)this.correlatedRootJoin.copy(context), (SqmSingularJoin<Object, Object>)this.correlationParent.copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmSingularJoin<O, T> getCorrelationParent() {
        return this.correlationParent;
    }
    
    @Override
    public SqmPath<T> getWrappedPath() {
        return (SqmPath<T>)this.correlationParent;
    }
    
    @Override
    public boolean isCorrelated() {
        return true;
    }
    
    @Override
    public SqmRoot<O> getCorrelatedRoot() {
        return this.correlatedRootJoin;
    }
    
    @Override
    public SqmCorrelatedSingularJoin<O, T> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        final SqmPathRegistry pathRegistry = creationProcessingState.getPathRegistry();
        return new SqmCorrelatedSingularJoin<O, T>(pathRegistry.findFromByPath(this.getLhs().getNavigablePath()), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder(), pathRegistry.findFromByPath(this.correlatedRootJoin.getNavigablePath()), pathRegistry.findFromByPath(this.correlationParent.getNavigablePath()));
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitCorrelatedSingularJoin(this);
    }
}
