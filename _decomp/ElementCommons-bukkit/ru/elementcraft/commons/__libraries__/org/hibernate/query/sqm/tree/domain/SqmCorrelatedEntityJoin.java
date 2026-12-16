// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;

public class SqmCorrelatedEntityJoin<T> extends SqmEntityJoin<T> implements SqmCorrelation<T, T>
{
    private final SqmCorrelatedRootJoin<T> correlatedRootJoin;
    private final SqmEntityJoin<T> correlationParent;
    
    public SqmCorrelatedEntityJoin(final SqmEntityJoin<T> correlationParent) {
        super(correlationParent.getNavigablePath(), correlationParent.getReferencedPathSource(), correlationParent.getExplicitAlias(), SqmJoinType.INNER, correlationParent.getRoot());
        this.correlatedRootJoin = SqmCorrelatedRootJoin.create(correlationParent, this);
        this.correlationParent = correlationParent;
    }
    
    public SqmCorrelatedEntityJoin(final EntityDomainType<T> joinedEntityDescriptor, final String alias, final SqmJoinType joinType, final SqmRoot<?> sqmRoot, final SqmCorrelatedRootJoin<T> correlatedRootJoin, final SqmEntityJoin<T> correlationParent) {
        super(correlationParent.getNavigablePath(), joinedEntityDescriptor, alias, joinType, sqmRoot);
        this.correlatedRootJoin = correlatedRootJoin;
        this.correlationParent = correlationParent;
    }
    
    @Override
    public SqmCorrelatedEntityJoin<T> copy(final SqmCopyContext context) {
        final SqmCorrelatedEntityJoin<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCorrelatedEntityJoin<T> path = context.registerCopy(this, new SqmCorrelatedEntityJoin(this.getReferencedPathSource(), this.getExplicitAlias(), this.getSqmJoinType(), this.getRoot().copy(context), (SqmCorrelatedRootJoin<Object>)this.correlatedRootJoin.copy(context), (SqmEntityJoin<Object>)this.correlationParent.copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmRoot<?> findRoot() {
        return this.getCorrelatedRoot();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitCorrelatedEntityJoin(this);
    }
    
    @Override
    public SqmEntityJoin<T> getCorrelationParent() {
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
    public SqmRoot<T> getCorrelatedRoot() {
        return this.correlatedRootJoin;
    }
    
    @Override
    public SqmCorrelatedEntityJoin<T> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        final SqmPathRegistry pathRegistry = creationProcessingState.getPathRegistry();
        return new SqmCorrelatedEntityJoin<T>(this.getReferencedPathSource(), this.getExplicitAlias(), this.getSqmJoinType(), pathRegistry.findFromByPath(this.getRoot().getNavigablePath()), pathRegistry.findFromByPath(this.correlatedRootJoin.getNavigablePath()), pathRegistry.findFromByPath(this.correlationParent.getNavigablePath()));
    }
}
