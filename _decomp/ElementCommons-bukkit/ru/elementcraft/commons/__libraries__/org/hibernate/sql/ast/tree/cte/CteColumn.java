// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;

public class CteColumn
{
    private final String columnExpression;
    private final JdbcMapping jdbcMapping;
    
    public CteColumn(final String columnExpression, final JdbcMapping jdbcMapping) {
        this.columnExpression = columnExpression;
        this.jdbcMapping = jdbcMapping;
    }
    
    public String getColumnExpression() {
        return this.columnExpression;
    }
    
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
}
