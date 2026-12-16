// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;

public class SqmNegatedPredicate extends AbstractNegatableSqmPredicate
{
    private final SqmPredicate wrappedPredicate;
    
    public SqmNegatedPredicate(final SqmPredicate wrappedPredicate, final NodeBuilder nodeBuilder) {
        super(nodeBuilder);
        this.wrappedPredicate = wrappedPredicate;
    }
    
    public SqmNegatedPredicate(final SqmPredicate wrappedPredicate, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        this.wrappedPredicate = wrappedPredicate;
    }
    
    @Override
    public SqmNegatedPredicate copy(final SqmCopyContext context) {
        final SqmNegatedPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmNegatedPredicate predicate = context.registerCopy(this, new SqmNegatedPredicate(this.wrappedPredicate.copy(context), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmPredicate getWrappedPredicate() {
        return this.wrappedPredicate;
    }
    
    @Override
    public List<Expression<Boolean>> getExpressions() {
        final List<Expression<Boolean>> expressions = new ArrayList<Expression<Boolean>>(1);
        expressions.add(this.wrappedPredicate);
        return expressions;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitNegatedPredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("not (");
        this.wrappedPredicate.appendHqlString(sb);
        sb.append(')');
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmNegatedPredicate(this, this.nodeBuilder());
    }
}
