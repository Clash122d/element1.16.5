// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class ComparisonPredicate implements Predicate
{
    private final Expression leftHandExpression;
    private final ComparisonOperator operator;
    private final Expression rightHandExpression;
    private final JdbcMappingContainer expressionType;
    
    public ComparisonPredicate(final Expression leftHandExpression, final ComparisonOperator operator, final Expression rightHandExpression) {
        this(leftHandExpression, operator, rightHandExpression, null);
    }
    
    public ComparisonPredicate(final Expression leftHandExpression, final ComparisonOperator operator, final Expression rightHandExpression, final JdbcMappingContainer expressionType) {
        this.leftHandExpression = leftHandExpression;
        this.operator = operator;
        this.rightHandExpression = rightHandExpression;
        this.expressionType = expressionType;
    }
    
    public Expression getLeftHandExpression() {
        return this.leftHandExpression;
    }
    
    public Expression getRightHandExpression() {
        return this.rightHandExpression;
    }
    
    public ComparisonOperator getOperator() {
        return this.operator;
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitRelationalPredicate(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expressionType;
    }
}
