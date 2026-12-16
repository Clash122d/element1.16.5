// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;

public class TemporaryTableColumn
{
    private final TemporaryTable containingTable;
    private final String columnName;
    private final JdbcMapping jdbcMapping;
    private final String sqlTypeName;
    private final Size size;
    private final boolean nullable;
    private final boolean primaryKey;
    
    public TemporaryTableColumn(final TemporaryTable containingTable, final String columnName, final JdbcMapping jdbcMapping, final String sqlTypeName, final Size size, final boolean nullable) {
        this(containingTable, columnName, jdbcMapping, sqlTypeName, size, nullable, false);
    }
    
    public TemporaryTableColumn(final TemporaryTable containingTable, final String columnName, final JdbcMapping jdbcMapping, final String sqlTypeName, final Size size, final boolean nullable, final boolean primaryKey) {
        this.containingTable = containingTable;
        this.columnName = columnName;
        this.jdbcMapping = jdbcMapping;
        this.sqlTypeName = sqlTypeName;
        this.size = size;
        this.nullable = nullable;
        this.primaryKey = primaryKey;
    }
    
    public TemporaryTable getContainingTable() {
        return this.containingTable;
    }
    
    public String getColumnName() {
        return this.columnName;
    }
    
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
    
    public String getDefaultValue() {
        return null;
    }
    
    public String getSqlTypeDefinition() {
        return this.sqlTypeName;
    }
    
    public Size getSize() {
        return this.size;
    }
    
    public boolean isNullable() {
        return this.nullable;
    }
    
    public boolean isPrimaryKey() {
        return this.primaryKey;
    }
}
