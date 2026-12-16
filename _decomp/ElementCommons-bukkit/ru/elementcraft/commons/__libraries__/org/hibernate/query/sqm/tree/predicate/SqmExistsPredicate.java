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

public class SqmExistsPredicate extends AbstractNegatableSqmPredicate
{
    private final SqmExpression<?> expression;
    
    public SqmExistsPredicate(final SqmExpression<?> expression, final NodeBuilder nodeBuilder) {
        this(expression, false, nodeBuilder);
    }
    
    public SqmExistsPredicate(final SqmExpression<?> expression, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        (this.expression = expression).applyInferableType(expression.getNodeType());
    }
    
    @Override
    public SqmExistsPredicate copy(final SqmCopyContext context) {
        final SqmExistsPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmExistsPredicate predicate = context.registerCopy(this, new SqmExistsPredicate(this.expression.copy(context), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmExpression<?> getExpression() {
        return this.expression;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitExistsPredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        if (this.isNegated()) {
            sb.append("not exists ");
        }
        else {
            sb.append("exists ");
        }
        this.expression.appendHqlString(sb);
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmExistsPredicate(this.expression, !this.isNegated(), this.nodeBuilder());
    }
}
