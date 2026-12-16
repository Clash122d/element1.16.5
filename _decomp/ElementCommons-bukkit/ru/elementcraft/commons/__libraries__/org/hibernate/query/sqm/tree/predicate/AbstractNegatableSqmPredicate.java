// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;

public abstract class AbstractNegatableSqmPredicate extends AbstractSqmPredicate implements SqmNegatablePredicate
{
    private boolean negated;
    
    public AbstractNegatableSqmPredicate(final NodeBuilder nodeBuilder) {
        this(false, nodeBuilder);
    }
    
    public AbstractNegatableSqmPredicate(final boolean negated, final NodeBuilder nodeBuilder) {
        this(nodeBuilder.getBooleanType(), negated, nodeBuilder);
    }
    
    public AbstractNegatableSqmPredicate(final SqmExpressible<Boolean> type, final boolean negated, final NodeBuilder nodeBuilder) {
        super(type, nodeBuilder);
        this.negated = negated;
    }
    
    @Override
    public boolean isNegated() {
        return this.negated;
    }
    
    @Override
    public void negate() {
        this.negated = !this.negated;
    }
    
    protected abstract SqmNegatablePredicate createNegatedNode();
    
    @Override
    public SqmNegatablePredicate not() {
        return this.createNegatedNode();
    }
}
