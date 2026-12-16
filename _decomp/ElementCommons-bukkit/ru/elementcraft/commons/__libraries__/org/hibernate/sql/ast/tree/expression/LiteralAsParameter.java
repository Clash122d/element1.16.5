// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

public class LiteralAsParameter<T> implements SelfRenderingExpression
{
    private final Literal literal;
    private final String parameterMarker;
    
    public LiteralAsParameter(final Literal literal, final String parameterMarker) {
        this.literal = literal;
        this.parameterMarker = parameterMarker;
    }
    
    @Override
    public void renderToSql(final SqlAppender sqlAppender, final SqlAstTranslator<?> walker, final SessionFactoryImplementor sessionFactory) {
        sqlAppender.append(this.parameterMarker);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.literal.getExpressionType();
    }
    
    public Literal getLiteral() {
        return this.literal;
    }
}
