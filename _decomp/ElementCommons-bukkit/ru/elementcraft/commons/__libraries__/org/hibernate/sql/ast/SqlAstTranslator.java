// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public interface SqlAstTranslator<T extends JdbcOperation> extends SqlAstWalker
{
    SessionFactoryImplementor getSessionFactory();
    
    void render(final SqlAstNode p0, final SqlAstNodeRenderingMode p1);
    
    boolean supportsFilterClause();
    
    QueryPart getCurrentQueryPart();
    
    Stack<Clause> getCurrentClauseStack();
    
    Set<String> getAffectedTableNames();
    
    T translate(final JdbcParameterBindings p0, final QueryOptions p1);
}
