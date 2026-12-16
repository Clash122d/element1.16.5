// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoinedFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmQualifiedJoin;

public abstract class AbstractSqmQualifiedJoin<O, T> extends AbstractSqmJoin<O, T> implements SqmQualifiedJoin<O, T>, JpaJoinedFrom<O, T>
{
    private SqmPredicate onClausePredicate;
    
    public AbstractSqmQualifiedJoin(final NavigablePath navigablePath, final SqmPathSource<T> referencedNavigable, final SqmFrom<?, ?> lhs, final String alias, final SqmJoinType joinType, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedNavigable, lhs, alias, joinType, nodeBuilder);
    }
    
    protected void copyTo(final AbstractSqmQualifiedJoin<O, T> target, final SqmCopyContext context) {
        super.copyTo(target, context);
        target.onClausePredicate = ((this.onClausePredicate == null) ? null : this.onClausePredicate.copy(context));
    }
    
    @Override
    public JpaPredicate getOn() {
        return this.onClausePredicate;
    }
    
    @Override
    public SqmPredicate getJoinPredicate() {
        return this.onClausePredicate;
    }
    
    @Override
    public void setJoinPredicate(final SqmPredicate predicate) {
        if (AbstractSqmQualifiedJoin.log.isTraceEnabled()) {
            AbstractSqmQualifiedJoin.log.tracef("Setting join predicate [%s] (was [%s])", predicate.toString(), (this.onClausePredicate == null) ? "<null>" : this.onClausePredicate.toString());
        }
        this.onClausePredicate = predicate;
    }
    
    public void applyRestriction(final SqmPredicate restriction) {
        if (this.onClausePredicate == null) {
            this.onClausePredicate = restriction;
        }
        else {
            this.onClausePredicate = this.nodeBuilder().and((Expression<Boolean>)this.onClausePredicate, (Expression<Boolean>)restriction);
        }
    }
    
    @Override
    public JpaJoinedFrom<O, T> on(final JpaExpression<Boolean> restriction) {
        this.applyRestriction(this.nodeBuilder().wrap((Expression<Boolean>)restriction));
        return this;
    }
    
    @Override
    public JpaJoinedFrom<O, T> on(final Expression<Boolean> restriction) {
        this.applyRestriction(this.nodeBuilder().wrap(restriction));
        return this;
    }
    
    @Override
    public JpaJoinedFrom<O, T> on(final JpaPredicate... restrictions) {
        this.applyRestriction(this.nodeBuilder().wrap((Expression<Boolean>[])restrictions));
        return this;
    }
    
    @Override
    public JpaJoinedFrom<O, T> on(final Predicate... restrictions) {
        this.applyRestriction(this.nodeBuilder().wrap((Expression<Boolean>[])restrictions));
        return this;
    }
}
