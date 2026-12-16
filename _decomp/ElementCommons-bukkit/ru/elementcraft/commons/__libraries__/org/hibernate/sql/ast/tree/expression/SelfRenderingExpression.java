// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;

public interface SelfRenderingExpression extends Expression
{
    default void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitSelfRenderingExpression(this);
    }
    
    void renderToSql(final SqlAppender p0, final SqlAstTranslator<?> p1, final SessionFactoryImplementor p2);
}
