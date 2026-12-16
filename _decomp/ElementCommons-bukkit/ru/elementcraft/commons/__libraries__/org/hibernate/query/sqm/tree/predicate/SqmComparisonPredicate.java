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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class SqmComparisonPredicate extends AbstractNegatableSqmPredicate
{
    private final SqmExpression<?> leftHandExpression;
    private ComparisonOperator operator;
    private final SqmExpression<?> rightHandExpression;
    
    public SqmComparisonPredicate(final SqmExpression<?> leftHandExpression, final ComparisonOperator operator, final SqmExpression<?> rightHandExpression, final NodeBuilder nodeBuilder) {
        this(leftHandExpression, operator, rightHandExpression, false, nodeBuilder);
    }
    
    private SqmComparisonPredicate(final SqmExpression<?> leftHandExpression, final ComparisonOperator operator, final SqmExpression<?> rightHandExpression, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        this.leftHandExpression = leftHandExpression;
        this.rightHandExpression = rightHandExpression;
        this.operator = operator;
        TypecheckUtil.assertComparable(leftHandExpression, rightHandExpression, nodeBuilder.getSessionFactory());
        final SqmExpressible<?> expressibleType = QueryHelper.highestPrecedenceType(leftHandExpression.getExpressible(), rightHandExpression.getExpressible());
        leftHandExpression.applyInferableType(expressibleType);
        rightHandExpression.applyInferableType(expressibleType);
    }
    
    private SqmComparisonPredicate(final SqmComparisonPredicate affirmativeForm) {
        super(true, affirmativeForm.nodeBuilder());
        this.leftHandExpression = affirmativeForm.leftHandExpression;
        this.rightHandExpression = affirmativeForm.rightHandExpression;
        this.operator = affirmativeForm.operator;
        TypecheckUtil.assertComparable(this.leftHandExpression, this.rightHandExpression, this.nodeBuilder().getSessionFactory());
    }
    
    @Override
    public SqmComparisonPredicate copy(final SqmCopyContext context) {
        final SqmComparisonPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmComparisonPredicate predicate = context.registerCopy(this, new SqmComparisonPredicate(this.leftHandExpression.copy(context), this.operator, this.rightHandExpression.copy(context), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmExpression<?> getLeftHandExpression() {
        return this.leftHandExpression;
    }
    
    public SqmExpression<?> getRightHandExpression() {
        return this.rightHandExpression;
    }
    
    public ComparisonOperator getSqmOperator() {
        return this.operator;
    }
    
    @Override
    public void negate() {
        this.operator = this.operator.negated();
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmComparisonPredicate(this);
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitComparisonPredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.leftHandExpression.appendHqlString(sb);
        sb.append(' ');
        sb.append(this.operator.sqlText());
        sb.append(' ');
        this.rightHandExpression.appendHqlString(sb);
    }
}
