// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.AbstractSqmExpression;

public abstract class AbstractSqmPredicate extends AbstractSqmExpression<Boolean> implements SqmPredicate
{
    public AbstractSqmPredicate(final SqmExpressible<Boolean> type, final NodeBuilder criteriaBuilder) {
        super(type, criteriaBuilder);
    }
    
    @Override
    public Predicate.BooleanOperator getOperator() {
        return Predicate.BooleanOperator.AND;
    }
    
    @Override
    public List<Expression<Boolean>> getExpressions() {
        return new ArrayList<Expression<Boolean>>(0);
    }
}
