// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.constants.CatalogTerm;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Column;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;

public class ResultSetMetaData implements java.sql.ResultSetMetaData
{
    private final ExceptionFactory exceptionFactory;
    private final ColumnDecoder[] fieldPackets;
    private final Configuration conf;
    private final boolean forceAlias;
    
    public ResultSetMetaData(final ExceptionFactory exceptionFactory, final ColumnDecoder[] fieldPackets, final Configuration conf, final boolean forceAlias) {
        this.exceptionFactory = exceptionFactory;
        this.fieldPackets = fieldPackets;
        this.conf = conf;
        this.forceAlias = forceAlias;
    }
    
    @Override
    public int getColumnCount() {
        return this.fieldPackets.length;
    }
    
    @Override
    public boolean isAutoIncrement(final int column) throws SQLException {
        return (this.getColumn(column).getFlags() & 0x200) != 0x0;
    }
    
    @Override
    public boolean isCaseSensitive(final int column) {
        return true;
    }
    
    @Override
    public boolean isSearchable(final int column) {
        return true;
    }
    
    @Override
    public boolean isCurrency(final int column) {
        return false;
    }
    
    @Override
    public int isNullable(final int column) throws SQLException {
        if ((this.getColumn(column).getFlags() & 0x1) == 0x0) {
            return 1;
        }
        return 0;
    }
    
    @Override
    public boolean isSigned(final int column) throws SQLException {
        return this.getColumn(column).isSigned();
    }
    
    @Override
    public int getColumnDisplaySize(final int column) throws SQLException {
        return this.getColumn(column).getDisplaySize();
    }
    
    @Override
    public String getColumnLabel(final int column) throws SQLException {
        return this.getColumn(column).getColumnAlias();
    }
    
    @Override
    public String getColumnName(final int idx) throws SQLException {
        final Column column = this.getColumn(idx);
        final String columnName = column.getColumnName();
        if ("".equals(columnName) || this.forceAlias) {
            return column.getColumnAlias();
        }
        return columnName;
    }
    
    @Override
    public String getCatalogName(final int column) throws SQLException {
        if (this.conf.useCatalogTerm() == CatalogTerm.UseSchema) {
            return this.getColumn(column).getCatalog();
        }
        return this.getColumn(column).getSchema();
    }
    
    @Override
    public int getPrecision(final int column) throws SQLException {
        return this.getColumn(column).getPrecision();
    }
    
    @Override
    public int getScale(final int index) throws SQLException {
        return this.getColumn(index).getDecimals();
    }
    
    @Override
    public String getTableName(final int column) throws SQLException {
        if (this.forceAlias) {
            return this.getColumn(column).getTableAlias();
        }
        if (this.conf.blankTableNameMeta()) {
            return "";
        }
        return this.getColumn(column).getTable();
    }
    
    @Override
    public String getSchemaName(final int column) throws SQLException {
        if (this.conf.useCatalogTerm() == CatalogTerm.UseSchema) {
            return this.getColumn(column).getSchema();
        }
        return "";
    }
    
    @Override
    public int getColumnType(final int column) throws SQLException {
        return this.getColumn(column).getColumnType(this.conf);
    }
    
    @Override
    public String getColumnTypeName(final int index) throws SQLException {
        return this.getColumn(index).getColumnTypeName(this.conf);
    }
    
    @Override
    public boolean isReadOnly(final int column) throws SQLException {
        final Column ci = this.getColumn(column);
        return ci.getColumnName().isEmpty();
    }
    
    @Override
    public boolean isWritable(final int column) throws SQLException {
        return !this.isReadOnly(column);
    }
    
    @Override
    public boolean isDefinitelyWritable(final int column) throws SQLException {
        return !this.isReadOnly(column);
    }
    
    @Override
    public String getColumnClassName(final int column) throws SQLException {
        return this.getColumn(column).defaultClassname(this.conf);
    }
    
    private ColumnDecoder getColumn(final int column) throws SQLException {
        if (column >= 1 && column <= this.fieldPackets.length) {
            return this.fieldPackets[column - 1];
        }
        throw this.exceptionFactory.create(String.format("wrong column index %s", column));
    }
    
    @Override
    public <T> T unwrap(final Class<T> iface) throws SQLException {
        if (this.isWrapperFor(iface)) {
            return iface.cast(this);
        }
        throw new SQLException("The receiver is not a wrapper for " + iface.getName());
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> iface) {
        return iface.isInstance(this);
    }
}
