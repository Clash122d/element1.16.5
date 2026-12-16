// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class AliasedExpression implements SelfRenderingExpression
{
    private final Expression expression;
    private final String alias;
    
    public AliasedExpression(final Expression expression, final String alias) {
        this.expression = expression;
        this.alias = alias;
    }
    
    @Override
    public void renderToSql(final SqlAppender sqlAppender, final SqlAstTranslator<?> walker, final SessionFactoryImplementor sessionFactory) {
        this.expression.accept(walker);
        sqlAppender.appendSql(' ');
        sqlAppender.appendSql(this.alias);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expression.getExpressionType();
    }
}
