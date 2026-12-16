// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;

public class Distinct implements Expression, SqlExpressible, SqlAstNode
{
    private final Expression expression;
    
    public Distinct(final Expression expression) {
        this.expression = expression;
    }
    
    public Expression getExpression() {
        return this.expression;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        if (this.expression instanceof SqlExpressible) {
            return ((SqlExpressible)this.expression).getJdbcMapping();
        }
        if (this.getExpressionType() instanceof SqlExpressible) {
            return ((SqlExpressible)this.getExpressionType()).getJdbcMapping();
        }
        if (this.getExpressionType() == null) {
            return null;
        }
        assert this.getExpressionType().getJdbcTypeCount() == 1;
        return this.getExpressionType().getSingleJdbcMapping();
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expression.getExpressionType();
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitDistinct(this);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
}
