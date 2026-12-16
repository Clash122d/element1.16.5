// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchedCase;

public class SqmCaseSearched<R> extends AbstractSqmExpression<R> implements JpaSearchedCase<R>
{
    private final List<WhenFragment<? extends R>> whenFragments;
    private SqmExpression<? extends R> otherwise;
    
    public SqmCaseSearched(final NodeBuilder nodeBuilder) {
        this(null, nodeBuilder);
    }
    
    public SqmCaseSearched(final SqmExpressible<R> inherentType, final NodeBuilder nodeBuilder) {
        this(inherentType, 10, nodeBuilder);
    }
    
    public SqmCaseSearched(final int estimatedWhenSize, final NodeBuilder nodeBuilder) {
        this(null, estimatedWhenSize, nodeBuilder);
    }
    
    private SqmCaseSearched(final SqmExpressible<R> inherentType, final int estimatedWhenSize, final NodeBuilder nodeBuilder) {
        super(inherentType, nodeBuilder);
        this.whenFragments = new ArrayList<WhenFragment<? extends R>>(estimatedWhenSize);
    }
    
    @Override
    public SqmCaseSearched<R> copy(final SqmCopyContext context) {
        final SqmCaseSearched<R> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCaseSearched<R> caseSearched = context.registerCopy(this, new SqmCaseSearched(this.getNodeType(), this.whenFragments.size(), this.nodeBuilder()));
        for (final WhenFragment<? extends R> whenFragment : this.whenFragments) {
            caseSearched.whenFragments.add((WhenFragment<? extends R>)new WhenFragment<R>(whenFragment.predicate.copy(context), whenFragment.result.copy(context)));
        }
        if (this.otherwise != null) {
            caseSearched.otherwise = this.otherwise.copy(context);
        }
        this.copyTo(caseSearched, context);
        return caseSearched;
    }
    
    public List<WhenFragment<? extends R>> getWhenFragments() {
        return this.whenFragments;
    }
    
    public SqmExpression<? extends R> getOtherwise() {
        return this.otherwise;
    }
    
    public SqmCaseSearched<R> when(final SqmPredicate predicate, final SqmExpression<? extends R> result) {
        this.whenFragments.add((WhenFragment<? extends R>)new WhenFragment<R>(predicate, result));
        this.applyInferableResultType(result.getNodeType());
        return this;
    }
    
    public SqmCaseSearched<R> otherwise(final SqmExpression<? extends R> otherwiseExpression) {
        this.otherwise = otherwiseExpression;
        this.applyInferableResultType(otherwiseExpression.getNodeType());
        return this;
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
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitSearchedCaseExpression(this);
    }
    
    @Override
    public String asLoggableText() {
        return "<searched-case>";
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("case");
        for (final WhenFragment<? extends R> whenFragment : this.whenFragments) {
            sb.append(" when ");
            whenFragment.predicate.appendHqlString(sb);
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
    public SqmCaseSearched<R> when(final Expression<Boolean> condition, final R result) {
        this.when(this.nodeBuilder().wrap(condition), this.nodeBuilder().value(result, this.otherwise));
        return this;
    }
    
    @Override
    public SqmCaseSearched<R> when(final Expression<Boolean> condition, final Expression<? extends R> result) {
        this.when(this.nodeBuilder().wrap(condition), (SqmExpression)result);
        return this;
    }
    
    @Override
    public SqmExpression<R> otherwise(final R result) {
        this.otherwise(this.nodeBuilder().value((R)result));
        return this;
    }
    
    @Override
    public SqmExpression<R> otherwise(final Expression<? extends R> result) {
        this.otherwise((SqmExpression)result);
        return this;
    }
    
    public static class WhenFragment<R>
    {
        private final SqmPredicate predicate;
        private final SqmExpression<R> result;
        
        public WhenFragment(final SqmPredicate predicate, final SqmExpression<R> result) {
            this.predicate = predicate;
            this.result = result;
        }
        
        public SqmPredicate getPredicate() {
            return this.predicate;
        }
        
        public SqmExpression<R> getResult() {
            return this.result;
        }
    }
}
