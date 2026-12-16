// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;

public class FilterJdbcParameter implements JdbcParameter, JdbcParameterBinder
{
    private final JdbcMapping jdbcMapping;
    private final Object jdbcParameterValue;
    
    public FilterJdbcParameter(final JdbcMapping jdbcMapping, final Object jdbcParameterValue) {
        this.jdbcMapping = jdbcMapping;
        this.jdbcParameterValue = jdbcParameterValue;
    }
    
    @Override
    public JdbcParameterBinder getParameterBinder() {
        return this;
    }
    
    @Override
    public void bindParameterValue(final PreparedStatement statement, final int startPosition, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) throws SQLException {
        this.jdbcMapping.getJdbcValueBinder().bind(statement, this.jdbcMapping.convertToRelationalValue(this.jdbcParameterValue), startPosition, executionContext.getSession());
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.jdbcMapping;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        throw new IllegalStateException();
    }
}
