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
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class SqmMemberOfPredicate extends AbstractNegatableSqmPredicate
{
    private final SqmExpression<?> leftHandExpression;
    private final SqmPluralValuedSimplePath<?> pluralPath;
    
    public SqmMemberOfPredicate(final SqmExpression<?> leftHandExpression, final SqmPluralValuedSimplePath<?> pluralPath, final NodeBuilder nodeBuilder) {
        this(leftHandExpression, pluralPath, false, nodeBuilder);
    }
    
    public SqmMemberOfPredicate(final SqmExpression<?> leftHandExpression, final SqmPluralValuedSimplePath<?> pluralPath, final boolean negated, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        this.pluralPath = pluralPath;
        this.leftHandExpression = leftHandExpression;
        final SimpleDomainType<?> simpleDomainType = pluralPath.getPluralAttribute().getElementType();
        if (!TypecheckUtil.areTypesComparable(leftHandExpression.getNodeType(), simpleDomainType, nodeBuilder.getSessionFactory())) {
            throw new SemanticException(String.format("Cannot compare left expression of type '%s' with right expression of type '%s'", leftHandExpression.getNodeType().getTypeName(), pluralPath.getNodeType().getTypeName()));
        }
        leftHandExpression.applyInferableType(simpleDomainType);
    }
    
    @Override
    public SqmMemberOfPredicate copy(final SqmCopyContext context) {
        final SqmMemberOfPredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmMemberOfPredicate predicate = context.registerCopy(this, new SqmMemberOfPredicate(this.leftHandExpression.copy(context), this.pluralPath.copy(context), this.isNegated(), this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmExpression<?> getLeftHandExpression() {
        return this.leftHandExpression;
    }
    
    public SqmPluralValuedSimplePath<?> getPluralPath() {
        return this.pluralPath;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitMemberOfPredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.leftHandExpression.appendHqlString(sb);
        if (this.isNegated()) {
            sb.append(" not");
        }
        sb.append(" member of ");
        this.pluralPath.appendHqlString(sb);
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmMemberOfPredicate(this.leftHandExpression, this.pluralPath, !this.isNegated(), this.nodeBuilder());
    }
}
