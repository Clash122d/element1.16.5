// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class InListPredicate extends AbstractPredicate
{
    private final Expression testExpression;
    private final List<Expression> listExpressions;
    
    public InListPredicate(final Expression testExpression) {
        this(testExpression, new ArrayList<Expression>());
    }
    
    public InListPredicate(final Expression testExpression, final boolean negated, final JdbcMappingContainer expressionType) {
        this(testExpression, new ArrayList<Expression>(), negated, expressionType);
    }
    
    public InListPredicate(final Expression testExpression, final Expression... listExpressions) {
        this(testExpression, ArrayHelper.toExpandableList(listExpressions));
    }
    
    public InListPredicate(final Expression testExpression, final List<Expression> listExpressions) {
        this(testExpression, listExpressions, false, null);
    }
    
    public InListPredicate(final Expression testExpression, final List<Expression> listExpressions, final boolean negated, final JdbcMappingContainer expressionType) {
        super(expressionType, negated);
        this.testExpression = testExpression;
        this.listExpressions = listExpressions;
    }
    
    public Expression getTestExpression() {
        return this.testExpression;
    }
    
    public List<Expression> getListExpressions() {
        return this.listExpressions;
    }
    
    public void addExpression(final Expression expression) {
        this.listExpressions.add(expression);
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitInListPredicate(this);
    }
}
