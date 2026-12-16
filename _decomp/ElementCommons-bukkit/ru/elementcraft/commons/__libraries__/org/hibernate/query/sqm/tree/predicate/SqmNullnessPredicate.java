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

public class SqmNullnessPredicate extends AbstractNegatableSqmPredicate
{
    private final SqmExpression<?> expression;
    
    public SqmNullnessPredicate(final SqmExpression<?> expression, final NodeBuilder nodeBuilder) {
        this(expression, false, nodeBuilder);
    }
    
    public SqmNullnessPredicate(final SqmExpression<?> expression, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        this.expression = expression;
    }
    
    @Override
    public SqmNullnessPredicate copy(final SqmCopyContext context) {
        final SqmNullnessPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmNullnessPredicate predicate = context.registerCopy(this, new SqmNullnessPredicate(this.expression.copy(context), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmExpression<?> getExpression() {
        return this.expression;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitIsNullPredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.expression.appendHqlString(sb);
        if (this.isNegated()) {
            sb.append(" is not null");
        }
        else {
            sb.append(" is null");
        }
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmNullnessPredicate(this.expression, !this.isNegated(), this.nodeBuilder());
    }
}
