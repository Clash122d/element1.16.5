// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import java.sql.ResultSetMetaData;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public final class JdbcResultSetMetaData extends TraceObject implements ResultSetMetaData
{
    private final String catalog;
    private final JdbcResultSet rs;
    private final JdbcPreparedStatement prep;
    private final ResultInterface result;
    private final int columnCount;
    
    JdbcResultSetMetaData(final JdbcResultSet rs, final JdbcPreparedStatement prep, final ResultInterface result, final String catalog, final Trace trace, final int n) {
        this.setTrace(trace, 5, n);
        this.catalog = catalog;
        this.rs = rs;
        this.prep = prep;
        this.result = result;
        this.columnCount = result.getVisibleColumnCount();
    }
    
    @Override
    public int getColumnCount() throws SQLException {
        try {
            this.debugCodeCall("getColumnCount");
            this.checkClosed();
            return this.columnCount;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getColumnLabel(final int n) throws SQLException {
        try {
            return this.result.getAlias(this.getColumn("getColumnLabel", n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getColumnName(final int n) throws SQLException {
        try {
            return this.result.getColumnName(this.getColumn("getColumnName", n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getColumnType(final int n) throws SQLException {
        try {
            return DataType.convertTypeToSQLType(this.result.getColumnType(this.getColumn("getColumnType", n)));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getColumnTypeName(final int n) throws SQLException {
        try {
            return this.result.getColumnType(this.getColumn("getColumnTypeName", n)).getDeclaredTypeName();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getSchemaName(final int n) throws SQLException {
        try {
            final String schemaName = this.result.getSchemaName(this.getColumn("getSchemaName", n));
            return (schemaName == null) ? "" : schemaName;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getTableName(final int n) throws SQLException {
        try {
            final String tableName = this.result.getTableName(this.getColumn("getTableName", n));
            return (tableName == null) ? "" : tableName;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getCatalogName(final int n) throws SQLException {
        try {
            this.getColumn("getCatalogName", n);
            return (this.catalog == null) ? "" : this.catalog;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isAutoIncrement(final int n) throws SQLException {
        try {
            return this.result.isIdentity(this.getColumn("isAutoIncrement", n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isCaseSensitive(final int n) throws SQLException {
        try {
            this.getColumn("isCaseSensitive", n);
            return true;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isSearchable(final int n) throws SQLException {
        try {
            this.getColumn("isSearchable", n);
            return true;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isCurrency(final int n) throws SQLException {
        try {
            this.getColumn("isCurrency", n);
            return false;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int isNullable(final int n) throws SQLException {
        try {
            return this.result.getNullable(this.getColumn("isNullable", n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isSigned(final int n) throws SQLException {
        try {
            return DataType.isNumericType(this.result.getColumnType(this.getColumn("isSigned", n)).getValueType());
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isReadOnly(final int n) throws SQLException {
        try {
            this.getColumn("isReadOnly", n);
            return false;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isWritable(final int n) throws SQLException {
        try {
            this.getColumn("isWritable", n);
            return true;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isDefinitelyWritable(final int n) throws SQLException {
        try {
            this.getColumn("isDefinitelyWritable", n);
            return false;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getColumnClassName(final int n) throws SQLException {
        try {
            return ValueToObjectConverter.getDefaultClass(this.result.getColumnType(this.getColumn("getColumnClassName", n)).getValueType(), true).getName();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getPrecision(final int n) throws SQLException {
        try {
            return MathUtils.convertLongToInt(this.result.getColumnType(this.getColumn("getPrecision", n)).getPrecision());
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getScale(final int n) throws SQLException {
        try {
            return this.result.getColumnType(this.getColumn("getScale", n)).getScale();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getColumnDisplaySize(final int n) throws SQLException {
        try {
            return this.result.getColumnType(this.getColumn("getColumnDisplaySize", n)).getDisplaySize();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void checkClosed() {
        if (this.rs != null) {
            this.rs.checkClosed();
        }
        if (this.prep != null) {
            this.prep.checkClosed();
        }
    }
    
    private int getColumn(final String s, final int i) {
        this.debugCodeCall(s, i);
        this.checkClosed();
        if (i < 1 || i > this.columnCount) {
            throw DbException.getInvalidValueException("columnIndex", i);
        }
        return i - 1;
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) throws SQLException {
        try {
            if (this.isWrapperFor(clazz)) {
                return (T)this;
            }
            throw DbException.getInvalidValueException("iface", clazz);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> clazz) throws SQLException {
        return clazz != null && clazz.isAssignableFrom(this.getClass());
    }
    
    @Override
    public String toString() {
        return this.getTraceObjectName() + ": columns=" + this.columnCount;
    }
}
