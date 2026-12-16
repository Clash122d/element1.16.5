// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BagPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;

public class SqmCorrelatedBagJoin<O, T> extends SqmBagJoin<O, T> implements SqmCorrelation<O, T>
{
    private final SqmCorrelatedRootJoin<O> correlatedRootJoin;
    private final SqmBagJoin<O, T> correlationParent;
    
    public SqmCorrelatedBagJoin(final SqmBagJoin<O, T> correlationParent) {
        super(correlationParent.getLhs(), correlationParent.getNavigablePath(), (BagPersistentAttribute<Object, T>)correlationParent.getAttribute(), correlationParent.getExplicitAlias(), SqmJoinType.INNER, false, correlationParent.nodeBuilder());
        this.correlatedRootJoin = SqmCorrelatedRootJoin.create(correlationParent, this);
        this.correlationParent = correlationParent;
    }
    
    private SqmCorrelatedBagJoin(final SqmFrom<?, O> lhs, final BagPersistentAttribute<O, T> attribute, final String alias, final SqmJoinType sqmJoinType, final boolean fetched, final NodeBuilder nodeBuilder, final SqmCorrelatedRootJoin<O> correlatedRootJoin, final SqmBagJoin<O, T> correlationParent) {
        super(lhs, correlationParent.getNavigablePath(), attribute, alias, sqmJoinType, fetched, nodeBuilder);
        this.correlatedRootJoin = correlatedRootJoin;
        this.correlationParent = correlationParent;
    }
    
    @Override
    public SqmCorrelatedBagJoin<O, T> copy(final SqmCopyContext context) {
        final SqmCorrelatedBagJoin<O, T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCorrelatedBagJoin<O, T> path = context.registerCopy(this, new SqmCorrelatedBagJoin((SqmFrom<?, Object>)this.getLhs().copy(context), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder(), (SqmCorrelatedRootJoin<Object>)this.correlatedRootJoin.copy(context), (SqmBagJoin<Object, Object>)this.correlationParent.copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitCorrelatedBagJoin(this);
    }
    
    @Override
    public SqmBagJoin<O, T> getCorrelationParent() {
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
    public SqmCorrelatedBagJoin<O, T> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        final SqmPathRegistry pathRegistry = creationProcessingState.getPathRegistry();
        return new SqmCorrelatedBagJoin<O, T>(pathRegistry.findFromByPath(this.getLhs().getNavigablePath()), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder(), pathRegistry.findFromByPath(this.correlatedRootJoin.getNavigablePath()), pathRegistry.findFromByPath(this.correlationParent.getNavigablePath()));
    }
}
