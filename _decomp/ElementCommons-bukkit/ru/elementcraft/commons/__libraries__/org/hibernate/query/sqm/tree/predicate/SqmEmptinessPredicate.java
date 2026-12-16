// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;

public class SqmEmptinessPredicate extends AbstractNegatableSqmPredicate
{
    private final SqmPluralValuedSimplePath<?> pluralPath;
    
    public SqmEmptinessPredicate(final SqmPluralValuedSimplePath pluralPath, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        this.pluralPath = pluralPath;
    }
    
    @Override
    public SqmEmptinessPredicate copy(final SqmCopyContext context) {
        final SqmEmptinessPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmEmptinessPredicate predicate = context.registerCopy(this, new SqmEmptinessPredicate(this.pluralPath.copy(context), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmPluralValuedSimplePath<?> getPluralPath() {
        return this.pluralPath;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitIsEmptyPredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.pluralPath.appendHqlString(sb);
        if (this.isNegated()) {
            sb.append(" is not empty");
        }
        else {
            sb.append(" is empty");
        }
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmEmptinessPredicate(this.pluralPath, !this.isNegated(), this.nodeBuilder());
    }
}
