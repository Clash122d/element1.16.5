// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;

public class SqmWhereClause
{
    private final NodeBuilder nodeBuilder;
    private SqmPredicate predicate;
    
    public SqmWhereClause(final NodeBuilder nodeBuilder) {
        this.nodeBuilder = nodeBuilder;
    }
    
    public SqmWhereClause(final SqmPredicate predicate, final NodeBuilder nodeBuilder) {
        this.nodeBuilder = nodeBuilder;
        this.predicate = predicate;
    }
    
    public SqmWhereClause copy(final SqmCopyContext context) {
        return new SqmWhereClause((this.predicate == null) ? null : this.predicate.copy(context), this.nodeBuilder);
    }
    
    public SqmPredicate getPredicate() {
        return this.predicate;
    }
    
    public void setPredicate(final SqmPredicate predicate) {
        this.predicate = predicate;
    }
    
    public void applyPredicate(final SqmPredicate predicate) {
        if (this.predicate == null) {
            this.predicate = predicate;
        }
        else {
            this.predicate = this.nodeBuilder.and((Expression<Boolean>)this.predicate, (Expression<Boolean>)predicate);
        }
    }
    
    public void applyPredicates(final SqmPredicate... predicates) {
        for (final SqmPredicate sqmPredicate : predicates) {
            this.applyPredicate(sqmPredicate);
        }
    }
    
    public void applyPredicates(final Collection<SqmPredicate> predicates) {
        for (final SqmPredicate sqmPredicate : predicates) {
            this.applyPredicate(sqmPredicate);
        }
    }
    
    @Override
    public String toString() {
        return "where " + this.predicate;
    }
}
