// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;

public class SelfRenderingSqlFragmentExpression implements SelfRenderingExpression
{
    private final String expression;
    
    public SelfRenderingSqlFragmentExpression(final String expression) {
        this.expression = expression;
    }
    
    public String getExpression() {
        return this.expression;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return null;
    }
    
    @Override
    public void renderToSql(final SqlAppender sqlAppender, final SqlAstTranslator<?> walker, final SessionFactoryImplementor sessionFactory) {
        sqlAppender.append(this.expression);
    }
}
