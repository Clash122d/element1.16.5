// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class InSubQueryPredicate extends AbstractPredicate
{
    private final Expression testExpression;
    private final SelectStatement subQuery;
    
    public InSubQueryPredicate(final Expression testExpression, final QueryPart subQuery, final boolean negated) {
        this(testExpression, new SelectStatement(subQuery), negated, null);
    }
    
    public InSubQueryPredicate(final Expression testExpression, final SelectStatement subQuery, final boolean negated, final JdbcMappingContainer expressionType) {
        super(expressionType, negated);
        this.testExpression = testExpression;
        this.subQuery = subQuery;
    }
    
    public Expression getTestExpression() {
        return this.testExpression;
    }
    
    public SelectStatement getSubQuery() {
        return this.subQuery;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitInSubQueryPredicate(this);
    }
}
