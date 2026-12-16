// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;

public class ResolvedSqlSelection extends SqlSelectionImpl
{
    private final BasicType<Object> resolvedType;
    
    public ResolvedSqlSelection(final int valuesArrayPosition, final Expression sqlExpression, final BasicType<Object> resolvedType) {
        super(valuesArrayPosition + 1, valuesArrayPosition, sqlExpression, null, false, resolvedType.getJdbcValueExtractor());
        this.resolvedType = resolvedType;
    }
    
    public ResolvedSqlSelection(final int jdbcPosition, final int valuesArrayPosition, final Expression sqlExpression, final BasicType<Object> resolvedType) {
        super(jdbcPosition, valuesArrayPosition, sqlExpression, null, false, resolvedType.getJdbcValueExtractor());
        this.resolvedType = resolvedType;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.resolvedType;
    }
    
    @Override
    public boolean isVirtual() {
        return false;
    }
    
    @Override
    public SqlSelection resolve(final JdbcValuesMetadata jdbcResultsMetadata, final SessionFactoryImplementor sessionFactory) {
        return this;
    }
}
