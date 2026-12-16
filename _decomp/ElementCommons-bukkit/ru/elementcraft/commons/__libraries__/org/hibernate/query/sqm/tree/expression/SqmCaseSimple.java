// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSimpleCase;

public class SqmCaseSimple<T, R> extends AbstractSqmExpression<R> implements JpaSimpleCase<T, R>
{
    private final SqmExpression<T> fixture;
    private final List<WhenFragment<? extends T, ? extends R>> whenFragments;
    private SqmExpression<? extends R> otherwise;
    
    public SqmCaseSimple(final SqmExpression<T> fixture, final NodeBuilder nodeBuilder) {
        this(fixture, null, 10, nodeBuilder);
    }
    
    public SqmCaseSimple(final SqmExpression<T> fixture, final int estimatedWhenSize, final NodeBuilder nodeBuilder) {
        this(fixture, null, estimatedWhenSize, nodeBuilder);
    }
    
    public SqmCaseSimple(final SqmExpression<T> fixture, final SqmExpressible<R> inherentType, final NodeBuilder nodeBuilder) {
        this(fixture, inherentType, 10, nodeBuilder);
    }
    
    private SqmCaseSimple(final SqmExpression<T> fixture, final SqmExpressible<R> inherentType, final int estimatedWhenSize, final NodeBuilder nodeBuilder) {
        super(inherentType, nodeBuilder);
        this.whenFragments = new ArrayList<WhenFragment<? extends T, ? extends R>>(estimatedWhenSize);
        this.fixture = fixture;
    }
    
    @Override
    public SqmCaseSimple<T, R> copy(final SqmCopyContext context) {
        final SqmCaseSimple<T, R> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCaseSimple<T, R> caseSearched = context.registerCopy(this, new SqmCaseSimple((SqmExpression<Object>)this.fixture.copy(context), this.getNodeType(), this.whenFragments.size(), this.nodeBuilder()));
        for (final WhenFragment<? extends T, ? extends R> whenFragment : this.whenFragments) {
            caseSearched.whenFragments.add((WhenFragment<? extends T, ? extends R>)new WhenFragment<T, R>(whenFragment.checkValue.copy(context), whenFragment.result.copy(context)));
        }
        if (this.otherwise != null) {
            caseSearched.otherwise = this.otherwise.copy(context);
        }
        this.copyTo(caseSearched, context);
        return caseSearched;
    }
    
    public SqmExpression<T> getFixture() {
        return this.fixture;
    }
    
    public List<WhenFragment<? extends T, ? extends R>> getWhenFragments() {
        return this.whenFragments;
    }
    
    public SqmExpression<? extends R> getOtherwise() {
        return this.otherwise;
    }
    
    public void otherwise(final SqmExpression<? extends R> otherwiseExpression) {
        this.otherwise = otherwiseExpression;
        this.applyInferableResultType(otherwiseExpression.getNodeType());
    }
    
    public void when(final SqmExpression<? extends T> test, final SqmExpression<? extends R> result) {
        this.whenFragments.add((WhenFragment<? extends T, ? extends R>)new WhenFragment<T, R>(test, result));
        test.applyInferableType(this.fixture.getNodeType());
        this.applyInferableResultType(result.getNodeType());
    }
    
    private void applyInferableResultType(final SqmExpressible<?> type) {
        if (type != null) {
            final SqmExpressible<?> oldType = this.getExpressible();
            final SqmExpressible<?> newType = QueryHelper.highestPrecedenceType2(oldType, type);
            if (newType != null && newType != oldType) {
                this.internalApplyInferableType(newType);
            }
        }
    }
    
    @Override
    protected void internalApplyInferableType(final SqmExpressible<?> newType) {
        super.internalApplyInferableType(newType);
        if (this.otherwise != null) {
            this.otherwise.applyInferableType(newType);
        }
        if (this.whenFragments != null) {
            this.whenFragments.forEach(whenFragment -> whenFragment.getResult().applyInferableType(newType));
        }
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitSimpleCaseExpression(this);
    }
    
    @Override
    public String asLoggableText() {
        return "<simple-case>";
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("case ");
        this.fixture.appendHqlString(sb);
        for (final WhenFragment<? extends T, ? extends R> whenFragment : this.whenFragments) {
            sb.append(" when ");
            whenFragment.checkValue.appendHqlString(sb);
            sb.append(" then ");
            whenFragment.result.appendHqlString(sb);
        }
        if (this.otherwise != null) {
            sb.append(" else ");
            this.otherwise.appendHqlString(sb);
        }
        sb.append(" end");
    }
    
    @Override
    public JpaExpression<T> getExpression() {
        return this.getFixture();
    }
    
    @Override
    public JpaSimpleCase<T, R> when(final T condition, final R result) {
        this.when(this.nodeBuilder().value((T)condition), this.nodeBuilder().value((R)result));
        return this;
    }
    
    @Override
    public JpaSimpleCase<T, R> when(final T condition, final Expression<? extends R> result) {
        this.when(this.nodeBuilder().value(condition, (SqmExpression<? extends T>)this.fixture), (SqmExpression)result);
        return this;
    }
    
    @Override
    public JpaSimpleCase<T, R> when(final Expression<? extends T> condition, final R result) {
        this.when(condition, (Expression<? extends R>)this.nodeBuilder().value(result));
        return this;
    }
    
    @Override
    public JpaSimpleCase<T, R> when(final Expression<? extends T> condition, final Expression<? extends R> result) {
        this.when((SqmExpression)condition, (SqmExpression)result);
        return this;
    }
    
    @Override
    public JpaSimpleCase<T, R> otherwise(final R result) {
        this.otherwise(this.nodeBuilder().value((R)result));
        return this;
    }
    
    @Override
    public JpaSimpleCase<T, R> otherwise(final Expression<? extends R> result) {
        this.otherwise((SqmExpression)result);
        return this;
    }
    
    public static class WhenFragment<T, R>
    {
        private final SqmExpression<T> checkValue;
        private final SqmExpression<R> result;
        
        public WhenFragment(final SqmExpression<T> checkValue, final SqmExpression<R> result) {
            this.checkValue = checkValue;
            this.result = result;
        }
        
        public SqmExpression<T> getCheckValue() {
            return this.checkValue;
        }
        
        public SqmExpression<R> getResult() {
            return this.result;
        }
    }
}
