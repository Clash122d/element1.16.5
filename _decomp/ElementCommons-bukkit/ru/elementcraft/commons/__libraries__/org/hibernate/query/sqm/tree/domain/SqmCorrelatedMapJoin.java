// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MapPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;

public class SqmCorrelatedMapJoin<O, K, V> extends SqmMapJoin<O, K, V> implements SqmCorrelation<O, V>
{
    private final SqmCorrelatedRootJoin<O> correlatedRootJoin;
    private final SqmMapJoin<O, K, V> correlationParent;
    
    public SqmCorrelatedMapJoin(final SqmMapJoin<O, K, V> correlationParent) {
        super(correlationParent.getLhs(), correlationParent.getNavigablePath(), (MapPersistentAttribute<Object, K, V>)correlationParent.getAttribute(), correlationParent.getExplicitAlias(), SqmJoinType.INNER, false, correlationParent.nodeBuilder());
        this.correlatedRootJoin = SqmCorrelatedRootJoin.create(correlationParent, this);
        this.correlationParent = correlationParent;
    }
    
    private SqmCorrelatedMapJoin(final SqmFrom<?, O> lhs, final MapPersistentAttribute<O, K, V> attribute, final String alias, final SqmJoinType sqmJoinType, final boolean fetched, final NodeBuilder nodeBuilder, final SqmCorrelatedRootJoin<O> correlatedRootJoin, final SqmMapJoin<O, K, V> correlationParent) {
        super(lhs, correlationParent.getNavigablePath(), attribute, alias, sqmJoinType, fetched, nodeBuilder);
        this.correlatedRootJoin = correlatedRootJoin;
        this.correlationParent = correlationParent;
    }
    
    @Override
    public SqmCorrelatedMapJoin<O, K, V> copy(final SqmCopyContext context) {
        final SqmCorrelatedMapJoin<O, K, V> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCorrelatedMapJoin<O, K, V> path = context.registerCopy(this, new SqmCorrelatedMapJoin((SqmFrom<?, Object>)this.getLhs().copy(context), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder(), (SqmCorrelatedRootJoin<Object>)this.correlatedRootJoin.copy(context), (SqmMapJoin<Object, Object, Object>)this.correlationParent.copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmMapJoin<O, K, V> getCorrelationParent() {
        return this.correlationParent;
    }
    
    @Override
    public SqmPath<V> getWrappedPath() {
        return (SqmPath<V>)this.correlationParent;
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
    public SqmCorrelatedMapJoin<O, K, V> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        final SqmPathRegistry pathRegistry = creationProcessingState.getPathRegistry();
        return new SqmCorrelatedMapJoin<O, K, V>(pathRegistry.findFromByPath(this.getLhs().getNavigablePath()), this.getAttribute(), this.getExplicitAlias(), this.getSqmJoinType(), this.isFetched(), this.nodeBuilder(), pathRegistry.findFromByPath(this.correlatedRootJoin.getNavigablePath()), pathRegistry.findFromByPath(this.correlationParent.getNavigablePath()));
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitCorrelatedMapJoin(this);
    }
}
