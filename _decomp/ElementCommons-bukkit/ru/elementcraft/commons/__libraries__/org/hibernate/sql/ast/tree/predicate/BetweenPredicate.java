// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class BetweenPredicate extends AbstractPredicate
{
    private final Expression expression;
    private final Expression lowerBound;
    private final Expression upperBound;
    
    public BetweenPredicate(final Expression expression, final Expression lowerBound, final Expression upperBound, final boolean negated, final JdbcMappingContainer expressionType) {
        super(expressionType, negated);
        this.expression = expression;
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
    }
    
    public Expression getExpression() {
        return this.expression;
    }
    
    public Expression getLowerBound() {
        return this.lowerBound;
    }
    
    public Expression getUpperBound() {
        return this.upperBound;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitBetweenPredicate(this);
    }
}
