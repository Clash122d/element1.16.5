// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class NullnessPredicate extends AbstractPredicate
{
    private final Expression expression;
    
    public NullnessPredicate(final Expression expression) {
        this(expression, false, null);
    }
    
    public NullnessPredicate(final Expression expression, final boolean negated) {
        this(expression, negated, null);
    }
    
    public NullnessPredicate(final Expression expression, final boolean negated, final JdbcMappingContainer expressionType) {
        super(expressionType, negated);
        this.expression = expression;
    }
    
    public Expression getExpression() {
        return this.expression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitNullnessPredicate(this);
    }
}
