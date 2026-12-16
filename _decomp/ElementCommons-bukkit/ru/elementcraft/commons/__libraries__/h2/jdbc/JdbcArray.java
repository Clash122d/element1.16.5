// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.result.SimpleResult;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import java.util.Map;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import java.sql.Array;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public final class JdbcArray extends TraceObject implements Array
{
    private ValueArray value;
    private final JdbcConnection conn;
    
    public JdbcArray(final JdbcConnection conn, final Value value, final int n) {
        this.setTrace(conn.getSession().getTrace(), 16, n);
        this.conn = conn;
        this.value = value.convertToAnyArray(conn);
    }
    
    @Override
    public Object getArray() throws SQLException {
        try {
            this.debugCodeCall("getArray");
            this.checkClosed();
            return this.get();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Object getArray(final Map<String, Class<?>> map) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getArray(" + TraceObject.quoteMap(map) + ')');
            }
            JdbcConnection.checkMap(map);
            this.checkClosed();
            return this.get();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Object getArray(final long lng, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getArray(" + lng + ", " + i + ')');
            }
            this.checkClosed();
            return this.get(lng, i);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Object getArray(final long lng, final int i, final Map<String, Class<?>> map) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getArray(" + lng + ", " + i + ", " + TraceObject.quoteMap(map) + ')');
            }
            this.checkClosed();
            JdbcConnection.checkMap(map);
            return this.get(lng, i);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getBaseType() throws SQLException {
        try {
            this.debugCodeCall("getBaseType");
            this.checkClosed();
            return DataType.convertTypeToSQLType(this.value.getComponentType());
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getBaseTypeName() throws SQLException {
        try {
            this.debugCodeCall("getBaseTypeName");
            this.checkClosed();
            return this.value.getComponentType().getDeclaredTypeName();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public ResultSet getResultSet() throws SQLException {
        try {
            this.debugCodeCall("getResultSet");
            this.checkClosed();
            return this.getResultSetImpl(1L, Integer.MAX_VALUE);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public ResultSet getResultSet(final Map<String, Class<?>> map) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getResultSet(" + TraceObject.quoteMap(map) + ')');
            }
            this.checkClosed();
            JdbcConnection.checkMap(map);
            return this.getResultSetImpl(1L, Integer.MAX_VALUE);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public ResultSet getResultSet(final long lng, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getResultSet(" + lng + ", " + i + ')');
            }
            this.checkClosed();
            return this.getResultSetImpl(lng, i);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public ResultSet getResultSet(final long lng, final int i, final Map<String, Class<?>> map) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getResultSet(" + lng + ", " + i + ", " + TraceObject.quoteMap(map) + ')');
            }
            this.checkClosed();
            JdbcConnection.checkMap(map);
            return this.getResultSetImpl(lng, i);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void free() {
        this.debugCodeCall("free");
        this.value = null;
    }
    
    private ResultSet getResultSetImpl(final long n, int checkRange) {
        final int nextId = TraceObject.getNextId(4);
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("INDEX", TypeInfo.TYPE_BIGINT);
        simpleResult.addColumn("VALUE", this.value.getComponentType());
        final Value[] list = this.value.getList();
        checkRange = checkRange(n, checkRange, list.length);
        for (int n2 = (int)n; n2 < n + checkRange; ++n2) {
            simpleResult.addRow(ValueBigint.get(n2), list[n2 - 1]);
        }
        return new JdbcResultSet(this.conn, null, null, simpleResult, nextId, true, false, false);
    }
    
    private void checkClosed() {
        this.conn.checkClosed();
        if (this.value == null) {
            throw DbException.get(90007);
        }
    }
    
    private Object get() {
        return ValueToObjectConverter.valueToDefaultArray(this.value, this.conn, true);
    }
    
    private Object get(final long n, int checkRange) {
        final Value[] list = this.value.getList();
        checkRange = checkRange(n, checkRange, list.length);
        final Object[] array = new Object[checkRange];
        for (int i = 0, n2 = (int)n - 1; i < checkRange; ++i, ++n2) {
            array[i] = ValueToObjectConverter.valueToDefaultObject(list[n2], this.conn, true);
        }
        return array;
    }
    
    private static int checkRange(final long l, final int n, final int i) {
        if (l < 1L || (l != 1L && l > i)) {
            throw DbException.getInvalidValueException("index (1.." + i + ')', l);
        }
        final int n2 = i - (int)l + 1;
        if (n < 0) {
            throw DbException.getInvalidValueException("count (0.." + n2 + ')', n);
        }
        return Math.min(n2, n);
    }
    
    @Override
    public String toString() {
        return (this.value == null) ? "null" : (this.getTraceObjectName() + ": " + this.value.getTraceSQL());
    }
}
