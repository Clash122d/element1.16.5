// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaInPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class SqmInListPredicate<T> extends AbstractNegatableSqmPredicate implements SqmInPredicate<T>
{
    private final SqmExpression<T> testExpression;
    private final List<SqmExpression<T>> listExpressions;
    
    public SqmInListPredicate(final SqmExpression<T> testExpression, final NodeBuilder nodeBuilder) {
        this(testExpression, (List)new ArrayList(), nodeBuilder);
    }
    
    public SqmInListPredicate(final SqmExpression<T> testExpression, final NodeBuilder nodeBuilder, final SqmExpression<T>... listExpressions) {
        this(testExpression, ArrayHelper.toExpandableList(listExpressions), nodeBuilder);
    }
    
    public SqmInListPredicate(final SqmExpression<T> testExpression, final List<? extends SqmExpression<T>> listExpressions, final NodeBuilder nodeBuilder) {
        this(testExpression, listExpressions, false, nodeBuilder);
    }
    
    public SqmInListPredicate(final SqmExpression<T> testExpression, final List<? extends SqmExpression<T>> listExpressions, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        this.testExpression = testExpression;
        this.listExpressions = (List<SqmExpression<T>>)listExpressions;
        for (final SqmExpression<T> listExpression : listExpressions) {
            this.implyListElementType(listExpression);
        }
    }
    
    @Override
    public SqmInListPredicate<T> copy(final SqmCopyContext context) {
        final SqmInListPredicate<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmExpression<T>> listExpressions = new ArrayList<SqmExpression<T>>(this.listExpressions.size());
        for (final SqmExpression<T> listExpression : this.listExpressions) {
            listExpressions.add(listExpression.copy(context));
        }
        final SqmInListPredicate<T> predicate = context.registerCopy(this, new SqmInListPredicate((SqmExpression<Object>)this.testExpression.copy(context), (List<? extends SqmExpression<Object>>)listExpressions, this.isNegated(), this.nodeBuilder()));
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
    
    @Override
    public SqmInPredicate<T> value(final Object value) {
        if (value instanceof Collection) {
            for (final T v : (Collection)value) {
                this.addExpression(this.nodeBuilder().value(v, (SqmExpression<? extends T>)this.testExpression));
            }
        }
        else {
            this.addExpression(this.nodeBuilder().value(value, this.testExpression));
        }
        return this;
    }
    
    @Override
    public SqmInPredicate<T> value(final Expression<? extends T> value) {
        this.addExpression((SqmExpression)value);
        return this;
    }
    
    @Override
    public SqmInPredicate<T> value(final JpaExpression<? extends T> value) {
        this.addExpression((SqmExpression)value);
        return this;
    }
    
    public List<? extends SqmExpression<T>> getListExpressions() {
        return this.listExpressions;
    }
    
    public void addExpression(final SqmExpression<T> expression) {
        this.implyListElementType(expression);
        this.listExpressions.add(expression);
    }
    
    private void implyListElementType(final SqmExpression<?> expression) {
        TypecheckUtil.assertComparable(this.getTestExpression(), expression, this.nodeBuilder().getSessionFactory());
        expression.applyInferableType(QueryHelper.highestPrecedenceType2(this.getTestExpression().getExpressible(), expression.getExpressible()));
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitInListPredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.testExpression.appendHqlString(sb);
        if (this.isNegated()) {
            sb.append(" not");
        }
        sb.append(" in (");
        this.listExpressions.get(0).appendHqlString(sb);
        for (int i = 1; i < this.listExpressions.size(); ++i) {
            sb.append(", ");
            this.listExpressions.get(i).appendHqlString(sb);
        }
        sb.append(')');
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmInListPredicate<Object>(this.testExpression, this.listExpressions, !this.isNegated(), this.nodeBuilder());
    }
}
