// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;

public class ExistsPredicate implements Predicate
{
    private final boolean negated;
    private final SelectStatement expression;
    private final JdbcMappingContainer expressionType;
    
    public ExistsPredicate(final QueryPart expression, final boolean negated, final JdbcMappingContainer expressionType) {
        this(new SelectStatement(expression), negated, expressionType);
    }
    
    public ExistsPredicate(final SelectStatement expression, final boolean negated, final JdbcMappingContainer expressionType) {
        this.negated = negated;
        this.expression = expression;
        this.expressionType = expressionType;
    }
    
    public SelectStatement getExpression() {
        return this.expression;
    }
    
    public boolean isNegated() {
        return this.negated;
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitExistsPredicate(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expressionType;
    }
}
