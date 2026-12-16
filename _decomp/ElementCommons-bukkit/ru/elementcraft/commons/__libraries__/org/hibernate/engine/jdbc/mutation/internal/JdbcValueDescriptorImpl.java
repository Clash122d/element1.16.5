// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcValueDescriptor;

public class JdbcValueDescriptorImpl implements JdbcValueDescriptor
{
    private final String columnName;
    private final ParameterUsage usage;
    private final JdbcMapping jdbcMapping;
    private final int jdbcPosition;
    
    public JdbcValueDescriptorImpl(final JdbcParameterBinder jdbcParameterBinder, final int jdbcPosition) {
        this((ColumnValueParameter)jdbcParameterBinder, jdbcPosition);
    }
    
    public JdbcValueDescriptorImpl(final ColumnValueParameter columnValueParameter, final int jdbcPosition) {
        this.columnName = columnValueParameter.getColumnReference().getColumnExpression();
        this.usage = columnValueParameter.getUsage();
        this.jdbcMapping = columnValueParameter.getJdbcMapping();
        this.jdbcPosition = jdbcPosition;
    }
    
    @Override
    public String getColumnName() {
        return this.columnName;
    }
    
    @Override
    public ParameterUsage getUsage() {
        return this.usage;
    }
    
    @Override
    public int getJdbcPosition() {
        return this.jdbcPosition;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
}
