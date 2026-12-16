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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class SqmTruthnessPredicate extends AbstractNegatableSqmPredicate
{
    private final SqmExpression<?> expression;
    private final boolean value;
    
    public SqmTruthnessPredicate(final SqmExpression<?> expression, final boolean value, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        this.expression = expression;
        this.value = value;
    }
    
    public boolean getBooleanValue() {
        return this.value;
    }
    
    @Override
    public SqmTruthnessPredicate copy(final SqmCopyContext context) {
        final SqmTruthnessPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTruthnessPredicate predicate = context.registerCopy(this, new SqmTruthnessPredicate(this.expression.copy(context), this.getBooleanValue(), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmExpression<?> getExpression() {
        return this.expression;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitIsTruePredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.expression.appendHqlString(sb);
        sb.append(" is ");
        if (this.isNegated()) {
            sb.append("not ");
        }
        sb.append(this.getBooleanValue());
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmTruthnessPredicate(this.expression, this.getBooleanValue(), !this.isNegated(), this.nodeBuilder());
    }
}
