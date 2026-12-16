// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;

public class SqmCorrelatedRootJoin<T> extends SqmRoot<T> implements SqmCorrelation<T, T>
{
    public SqmCorrelatedRootJoin(final NavigablePath navigablePath, final SqmPathSource<T> referencedNavigable, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedNavigable, nodeBuilder);
    }
    
    @Override
    public SqmCorrelatedRootJoin<T> copy(final SqmCopyContext context) {
        final SqmCorrelatedRootJoin<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCorrelatedRootJoin<T> path = context.registerCopy(this, new SqmCorrelatedRootJoin(this.getNavigablePath(), this.getReferencedPathSource(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    public static <X, J extends SqmJoin<X, ?>> SqmCorrelatedRootJoin<X> create(final J correlationParent, final J correlatedJoin) {
        final SqmFrom<?, X> parentPath = (SqmFrom)correlationParent.getParentPath();
        SqmCorrelatedRootJoin<X> rootJoin;
        if (parentPath == null) {
            rootJoin = new SqmCorrelatedRootJoin<X>(correlationParent.getNavigablePath(), (SqmPathSource<X>)correlationParent.getReferencedPathSource(), correlationParent.nodeBuilder());
        }
        else {
            rootJoin = new SqmCorrelatedRootJoin<X>(parentPath.getNavigablePath(), parentPath.getReferencedPathSource(), correlationParent.nodeBuilder());
        }
        rootJoin.addSqmJoin(correlatedJoin);
        return rootJoin;
    }
    
    @Override
    public SqmRoot<T> getCorrelationParent() {
        return this;
    }
    
    @Override
    public SqmPath<T> getWrappedPath() {
        return (SqmPath<T>)this.getCorrelationParent();
    }
    
    @Override
    public boolean isCorrelated() {
        return true;
    }
    
    @Override
    public SqmRoot<T> getCorrelatedRoot() {
        return this;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitCorrelatedRootJoin(this);
    }
}
