// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class BooleanExpressionPredicate extends AbstractPredicate
{
    private final Expression expression;
    
    public BooleanExpressionPredicate(final Expression expression) {
        super(expression.getExpressionType(), false);
        this.expression = expression;
    }
    
    public BooleanExpressionPredicate(final Expression expression, final boolean negated, final JdbcMappingContainer expressionType) {
        super(expressionType, negated);
        this.expression = expression;
    }
    
    public Expression getExpression() {
        return this.expression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitBooleanExpressionPredicate(this);
    }
}
