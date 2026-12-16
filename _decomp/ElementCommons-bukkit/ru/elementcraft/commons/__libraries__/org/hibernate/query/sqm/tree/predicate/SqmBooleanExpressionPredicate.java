// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class SqmBooleanExpressionPredicate extends AbstractNegatableSqmPredicate
{
    private final SqmExpression<Boolean> booleanExpression;
    
    public SqmBooleanExpressionPredicate(final SqmExpression<Boolean> booleanExpression, final NodeBuilder nodeBuilder) {
        this(booleanExpression, false, nodeBuilder);
    }
    
    public SqmBooleanExpressionPredicate(final SqmExpression<Boolean> booleanExpression, final boolean negated, final NodeBuilder nodeBuilder) {
        super(booleanExpression.getExpressible(), negated, nodeBuilder);
        assert booleanExpression.getNodeType() != null;
        final Class<?> expressionJavaType = booleanExpression.getNodeType().getExpressibleJavaType().getJavaTypeClass();
        assert Boolean.TYPE.equals(expressionJavaType) || Boolean.class.equals(expressionJavaType);
        this.booleanExpression = booleanExpression;
    }
    
    @Override
    public SqmBooleanExpressionPredicate copy(final SqmCopyContext context) {
        final SqmBooleanExpressionPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmBooleanExpressionPredicate predicate = context.registerCopy(this, new SqmBooleanExpressionPredicate(this.booleanExpression.copy(context), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmExpression<Boolean> getBooleanExpression() {
        return this.booleanExpression;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitBooleanExpressionPredicate(this);
    }
    
    @Override
    public List<Expression<Boolean>> getExpressions() {
        final List<Expression<Boolean>> expressions = new ArrayList<Expression<Boolean>>(1);
        expressions.add(this.booleanExpression);
        return expressions;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.booleanExpression.appendHqlString(sb);
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmBooleanExpressionPredicate(this.booleanExpression, !this.isNegated(), this.nodeBuilder());
    }
    
    @Override
    public String toString() {
        if (this.isNegated()) {
            return "SqmBooleanExpressionPredicate( (not) " + this.booleanExpression + " )";
        }
        return "SqmBooleanExpressionPredicate( " + this.booleanExpression + " )";
    }
}
