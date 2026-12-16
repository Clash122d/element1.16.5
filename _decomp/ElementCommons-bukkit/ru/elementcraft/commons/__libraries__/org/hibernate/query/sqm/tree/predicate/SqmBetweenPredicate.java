// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class SqmBetweenPredicate extends AbstractNegatableSqmPredicate
{
    private final SqmExpression<?> expression;
    private final SqmExpression<?> lowerBound;
    private final SqmExpression<?> upperBound;
    
    public SqmBetweenPredicate(final SqmExpression<?> expression, final SqmExpression<?> lowerBound, final SqmExpression<?> upperBound, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        this.expression = expression;
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        TypecheckUtil.assertComparable(expression, lowerBound, nodeBuilder.getSessionFactory());
        TypecheckUtil.assertComparable(expression, upperBound, nodeBuilder.getSessionFactory());
        final SqmExpressible<?> expressibleType = QueryHelper.highestPrecedenceType(expression.getExpressible(), lowerBound.getExpressible(), upperBound.getExpressible());
        expression.applyInferableType(expressibleType);
        lowerBound.applyInferableType(expressibleType);
        upperBound.applyInferableType(expressibleType);
    }
    
    @Override
    public SqmBetweenPredicate copy(final SqmCopyContext context) {
        final SqmBetweenPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmBetweenPredicate predicate = context.registerCopy(this, new SqmBetweenPredicate(this.expression.copy(context), this.lowerBound.copy(context), this.upperBound.copy(context), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmExpression<?> getExpression() {
        return this.expression;
    }
    
    public SqmExpression<?> getLowerBound() {
        return this.lowerBound;
    }
    
    public SqmExpression<?> getUpperBound() {
        return this.upperBound;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitBetweenPredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.expression.appendHqlString(sb);
        if (this.isNegated()) {
            sb.append(" not");
        }
        sb.append(" between ");
        this.lowerBound.appendHqlString(sb);
        sb.append(" and ");
        this.upperBound.appendHqlString(sb);
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmBetweenPredicate(this.expression, this.lowerBound, this.upperBound, !this.isNegated(), this.nodeBuilder());
    }
}
