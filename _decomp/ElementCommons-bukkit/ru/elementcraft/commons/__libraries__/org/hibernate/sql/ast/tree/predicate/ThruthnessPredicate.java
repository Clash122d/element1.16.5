// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class ThruthnessPredicate extends AbstractPredicate
{
    private final Expression expression;
    private final boolean value;
    
    public ThruthnessPredicate(final Expression expression, final boolean value, final boolean negated, final JdbcMappingContainer expressionType) {
        super(expressionType, negated);
        this.expression = expression;
        this.value = value;
    }
    
    public boolean getBooleanValue() {
        return this.value;
    }
    
    public Expression getExpression() {
        return this.expression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitThruthnessPredicate(this);
    }
}
