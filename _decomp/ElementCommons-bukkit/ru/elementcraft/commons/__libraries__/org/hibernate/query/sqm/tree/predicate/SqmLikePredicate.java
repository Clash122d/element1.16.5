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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class SqmLikePredicate extends AbstractNegatableSqmPredicate
{
    private final SqmExpression<?> matchExpression;
    private final SqmExpression<?> pattern;
    private final SqmExpression<?> escapeCharacter;
    private final boolean isCaseSensitive;
    
    public SqmLikePredicate(final SqmExpression<?> matchExpression, final SqmExpression<?> pattern, final SqmExpression<?> escapeCharacter, final NodeBuilder nodeBuilder) {
        this(matchExpression, pattern, escapeCharacter, false, nodeBuilder);
    }
    
    public SqmLikePredicate(final SqmExpression<?> matchExpression, final SqmExpression<?> pattern, final SqmExpression<?> escapeCharacter, final boolean negated, final NodeBuilder nodeBuilder) {
        this(matchExpression, pattern, escapeCharacter, negated, true, nodeBuilder);
    }
    
    public SqmLikePredicate(final SqmExpression<?> matchExpression, final SqmExpression<?> pattern, final SqmExpression<?> escapeCharacter, final boolean negated, final boolean isCaseSensitive, final NodeBuilder nodeBuilder) {
        super(negated, nodeBuilder);
        this.matchExpression = matchExpression;
        this.pattern = pattern;
        this.escapeCharacter = escapeCharacter;
        this.isCaseSensitive = isCaseSensitive;
        final SqmExpressible<?> expressibleType = QueryHelper.highestPrecedenceType(matchExpression.getExpressible(), pattern.getExpressible());
        TypecheckUtil.assertString(matchExpression);
        TypecheckUtil.assertString(pattern);
        matchExpression.applyInferableType(expressibleType);
        pattern.applyInferableType(expressibleType);
        if (escapeCharacter != null) {
            escapeCharacter.applyInferableType(nodeBuilder.getCharacterType());
        }
    }
    
    public SqmLikePredicate(final SqmExpression<?> matchExpression, final SqmExpression<?> pattern, final NodeBuilder nodeBuilder) {
        this(matchExpression, pattern, null, nodeBuilder);
    }
    
    public SqmLikePredicate(final SqmExpression<?> matchExpression, final SqmExpression<?> pattern, final boolean negated, final boolean isCaseSensitive, final NodeBuilder nodeBuilder) {
        this(matchExpression, pattern, null, negated, isCaseSensitive, nodeBuilder);
    }
    
    @Override
    public SqmLikePredicate copy(final SqmCopyContext context) {
        final SqmLikePredicate existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmLikePredicate predicate = context.registerCopy(this, new SqmLikePredicate(this.matchExpression.copy(context), this.pattern.copy(context), (this.escapeCharacter == null) ? null : this.escapeCharacter.copy(context), this.isNegated(), this.isCaseSensitive, this.nodeBuilder()));
        this.copyTo(predicate, context);
        return predicate;
    }
    
    public SqmExpression<?> getMatchExpression() {
        return this.matchExpression;
    }
    
    public SqmExpression<?> getPattern() {
        return this.pattern;
    }
    
    public SqmExpression<?> getEscapeCharacter() {
        return this.escapeCharacter;
    }
    
    public boolean isCaseSensitive() {
        return this.isCaseSensitive;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitLikePredicate(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.matchExpression.appendHqlString(sb);
        if (this.isNegated()) {
            sb.append(" not");
        }
        sb.append(" like ");
        this.pattern.appendHqlString(sb);
        if (this.escapeCharacter != null) {
            sb.append(" escape ");
            this.escapeCharacter.appendHqlString(sb);
        }
    }
    
    @Override
    protected SqmNegatablePredicate createNegatedNode() {
        return new SqmLikePredicate(this.matchExpression, this.pattern, this.escapeCharacter, !this.isNegated(), this.isCaseSensitive, this.nodeBuilder());
    }
}
