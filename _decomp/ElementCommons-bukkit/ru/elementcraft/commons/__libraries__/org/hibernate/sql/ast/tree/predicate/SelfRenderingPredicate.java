// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;

public class SelfRenderingPredicate implements Predicate
{
    private final SelfRenderingExpression selfRenderingExpression;
    
    public SelfRenderingPredicate(final SelfRenderingExpression expression) {
        this.selfRenderingExpression = expression;
    }
    
    public SelfRenderingExpression getSelfRenderingExpression() {
        return this.selfRenderingExpression;
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitSelfRenderingPredicate(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.selfRenderingExpression.getExpressionType();
    }
}
