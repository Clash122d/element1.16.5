// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class InArrayPredicate extends AbstractPredicate
{
    private final Expression testExpression;
    private final JdbcParameter arrayParameter;
    
    public InArrayPredicate(final Expression testExpression, final JdbcParameter arrayParameter, final JdbcMappingContainer expressionType) {
        super(expressionType);
        this.testExpression = testExpression;
        this.arrayParameter = arrayParameter;
    }
    
    public InArrayPredicate(final Expression testExpression, final JdbcParameter arrayParameter) {
        this(testExpression, arrayParameter, null);
    }
    
    public Expression getTestExpression() {
        return this.testExpression;
    }
    
    public JdbcParameter getArrayParameter() {
        return this.arrayParameter;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitInArrayPredicate(this);
    }
}
