// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class LikePredicate extends AbstractPredicate
{
    private final Expression matchExpression;
    private final Expression pattern;
    private final Expression escapeCharacter;
    private final boolean isCaseSensitive;
    
    public LikePredicate(final Expression matchExpression, final Expression pattern) {
        this(matchExpression, pattern, null);
    }
    
    public LikePredicate(final Expression matchExpression, final Expression pattern, final Expression escapeCharacter) {
        this(matchExpression, pattern, escapeCharacter, false);
    }
    
    public LikePredicate(final Expression matchExpression, final Expression pattern, final Expression escapeCharacter, final boolean negated) {
        this(matchExpression, pattern, escapeCharacter, negated, true, null);
    }
    
    public LikePredicate(final Expression matchExpression, final Expression pattern, final Expression escapeCharacter, final boolean negated, final boolean isCaseSensitive, final JdbcMappingContainer expressionType) {
        super(expressionType, negated);
        this.matchExpression = matchExpression;
        this.pattern = pattern;
        this.escapeCharacter = escapeCharacter;
        this.isCaseSensitive = isCaseSensitive;
    }
    
    public Expression getMatchExpression() {
        return this.matchExpression;
    }
    
    public Expression getPattern() {
        return this.pattern;
    }
    
    public Expression getEscapeCharacter() {
        return this.escapeCharacter;
    }
    
    public boolean isCaseSensitive() {
        return this.isCaseSensitive;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitLikePredicate(this);
    }
}
