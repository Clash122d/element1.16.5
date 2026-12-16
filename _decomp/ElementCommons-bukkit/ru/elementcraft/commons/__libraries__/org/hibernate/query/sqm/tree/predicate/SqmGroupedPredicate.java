// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;

public class SqmGroupedPredicate extends AbstractSqmPredicate
{
    private final SqmPredicate subPredicate;
    
    public SqmGroupedPredicate(final SqmPredicate subPredicate, final NodeBuilder nodeBuilder) {
        super(subPredicate.getExpressible(), nodeBuilder);
        this.subPredicate = subPredicate;
    }
    
    @Override
    public SqmGroupedPredicate copy(final SqmCopyContext context) {
        final SqmGroupedPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmGroupedPredicate predicate = context.registerCopy(this, new SqmGroupedPredicate(this.subPredicate.copy(context), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmPredicate getSubPredicate() {
        return this.subPredicate;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitGroupedPredicate(this);
    }
    
    @Override
    public boolean isNegated() {
        return false;
    }
    
    @Override
    public List<Expression<Boolean>> getExpressions() {
        final List<Expression<Boolean>> expressions = new ArrayList<Expression<Boolean>>(1);
        expressions.add(this.subPredicate);
        return expressions;
    }
    
    @Override
    public SqmPredicate not() {
        return new SqmNegatedPredicate(this, this.nodeBuilder());
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append('(');
        this.subPredicate.appendHqlString(sb);
        sb.append(')');
    }
}
