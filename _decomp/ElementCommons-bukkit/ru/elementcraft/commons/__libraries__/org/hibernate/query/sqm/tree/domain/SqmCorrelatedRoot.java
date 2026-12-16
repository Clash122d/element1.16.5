// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;

public class SqmCorrelatedRoot<T> extends SqmRoot<T> implements SqmPathWrapper<T, T>, SqmCorrelation<T, T>
{
    private final SqmRoot<T> correlationParent;
    
    public SqmCorrelatedRoot(final SqmRoot<T> correlationParent) {
        super(correlationParent.getNavigablePath(), correlationParent.getModel(), correlationParent.getExplicitAlias(), correlationParent.nodeBuilder());
        this.correlationParent = correlationParent;
    }
    
    @Override
    public SqmCorrelatedRoot<T> copy(final SqmCopyContext context) {
        final SqmCorrelatedRoot<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCorrelatedRoot<T> path = context.registerCopy(this, new SqmCorrelatedRoot((SqmRoot<Object>)this.correlationParent.copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmRoot<T> getCorrelationParent() {
        return this.correlationParent;
    }
    
    @Override
    public SqmPath<T> getWrappedPath() {
        return (SqmPath<T>)this.getCorrelationParent();
    }
    
    @Override
    public String getExplicitAlias() {
        return this.correlationParent.getExplicitAlias();
    }
    
    @Override
    public void setExplicitAlias(final String explicitAlias) {
        throw new UnsupportedOperationException("Can't set alias on a correlated root");
    }
    
    @Override
    public JpaSelection<T> alias(final String name) {
        this.setAlias(name);
        return (JpaSelection<T>)this;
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
        return walker.visitCorrelatedRoot(this);
    }
}
