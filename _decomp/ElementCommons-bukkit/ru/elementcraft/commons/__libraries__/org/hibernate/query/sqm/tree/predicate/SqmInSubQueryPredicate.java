// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaInPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class SqmInSubQueryPredicate<T> extends AbstractNegatableSqmPredicate implements SqmInPredicate<T>
{
    private final SqmExpression<T> testExpression;
    private final SqmSubQuery<T> subQueryExpression;
    
    public SqmInSubQueryPredicate(final SqmExpression<T> testExpression, final SqmSubQuery<T> subQueryExpression, final NodeBuilder nodeBuilder) {
        this(testExpression, subQueryExpression, false, nodeBuilder);
    }
    
    public SqmInSubQueryPredicate(final SqmExpression<T> testExpression, final SqmSubQuery<T> subQueryExpression, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        TypecheckUtil.assertComparable(this.testExpression = testExpression, this.subQueryExpression = subQueryExpression, nodeBuilder.getSessionFactory());
        final SqmExpressible<?> expressibleType = QueryHelper.highestPrecedenceType2(testExpression.getExpressible(), subQueryExpression.getExpressible());
        testExpression.applyInferableType(expressibleType);
        subQueryExpression.applyInferableType(expressibleType);
    }
    
    @Override
    public SqmInSubQueryPredicate<T> copy(final SqmCopyContext context) {
        final SqmInSubQueryPredicate<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmInSubQueryPredicate<T> predicate = context.registerCopy(this, new SqmInSubQueryPredicate((SqmExpression<Object>)this.testExpression.copy(context), (SqmSubQuery<Object>)this.subQueryExpression.copy(context), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    @Override
    public SqmExpression<T> getTestExpression() {
        return this.testExpression;
    }
    
    @Override
    public SqmExpression<T> getExpression() {
        return this.getTestExpression();
    }
    
    public SqmSubQuery<T> getSubQueryExpression() {
        return this.subQueryExpression;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitInSubQueryPredicate(this);
    }
    
    @Override
    public SqmInPredicate<T> value(final Object value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SqmInPredicate<T> value(final Expression value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SqmInPredicate<T> value(final JpaExpression<? extends T> value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.testExpression.appendHqlString(sb);
        if (this.isNegated()) {
            sb.append(" not");
        }
        sb.append(" in ");
        this.subQueryExpression.appendHqlString(sb);
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmInSubQueryPredicate<Object>(this.testExpression, this.subQueryExpression, !this.isNegated(), this.nodeBuilder());
    }
}
