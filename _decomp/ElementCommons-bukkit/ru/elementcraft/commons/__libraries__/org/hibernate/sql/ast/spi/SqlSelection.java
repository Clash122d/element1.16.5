// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public interface SqlSelection extends SqlAstNode
{
    ValueExtractor getJdbcValueExtractor();
    
    int getValuesArrayPosition();
    
    default int getJdbcResultSetIndex() {
        return this.getValuesArrayPosition() + 1;
    }
    
    Expression getExpression();
    
    JdbcMappingContainer getExpressionType();
    
    boolean isVirtual();
    
    void accept(final SqlAstWalker p0);
    
    SqlSelection resolve(final JdbcValuesMetadata p0, final SessionFactoryImplementor p1);
}
