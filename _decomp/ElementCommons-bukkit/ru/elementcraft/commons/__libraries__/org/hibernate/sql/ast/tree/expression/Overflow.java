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

public class Overflow implements Expression, SqlExpressible, SqlAstNode
{
    private final Expression separatorExpression;
    private final Expression fillerExpression;
    private final boolean withCount;
    
    public Overflow(final Expression separatorExpression, final Expression fillerExpression, final boolean withCount) {
        this.separatorExpression = separatorExpression;
        this.fillerExpression = fillerExpression;
        this.withCount = withCount;
    }
    
    public Expression getSeparatorExpression() {
        return this.separatorExpression;
    }
    
    public Expression getFillerExpression() {
        return this.fillerExpression;
    }
    
    public boolean isWithCount() {
        return this.withCount;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return ((SqlExpressible)this.separatorExpression).getJdbcMapping();
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.separatorExpression.getExpressionType();
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitOverflow(this);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
}
