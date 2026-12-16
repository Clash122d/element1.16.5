// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import java.util.ArrayList;
import java.sql.ParameterMetaData;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public final class JdbcParameterMetaData extends TraceObject implements ParameterMetaData
{
    private final JdbcPreparedStatement prep;
    private final int paramCount;
    private final ArrayList<? extends ParameterInterface> parameters;
    
    JdbcParameterMetaData(final Trace trace, final JdbcPreparedStatement prep, final CommandInterface commandInterface, final int n) {
        this.setTrace(trace, 11, n);
        this.prep = prep;
        this.parameters = commandInterface.getParameters();
        this.paramCount = this.parameters.size();
    }
    
    @Override
    public int getParameterCount() throws SQLException {
        try {
            this.debugCodeCall("getParameterCount");
            this.checkClosed();
            return this.paramCount;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getParameterMode(final int n) throws SQLException {
        try {
            this.debugCodeCall("getParameterMode", n);
            this.getParameter(n);
            return 1;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getParameterType(final int n) throws SQLException {
        try {
            this.debugCodeCall("getParameterType", n);
            TypeInfo typeInfo = this.getParameter(n).getType();
            if (typeInfo.getValueType() == -1) {
                typeInfo = TypeInfo.TYPE_VARCHAR;
            }
            return DataType.convertTypeToSQLType(typeInfo);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getPrecision(final int n) throws SQLException {
        try {
            this.debugCodeCall("getPrecision", n);
            final TypeInfo type = this.getParameter(n).getType();
            return (type.getValueType() == -1) ? 0 : MathUtils.convertLongToInt(type.getPrecision());
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getScale(final int n) throws SQLException {
        try {
            this.debugCodeCall("getScale", n);
            final TypeInfo type = this.getParameter(n).getType();
            return (type.getValueType() == -1) ? 0 : type.getScale();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int isNullable(final int n) throws SQLException {
        try {
            this.debugCodeCall("isNullable", n);
            return this.getParameter(n).getNullable();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isSigned(final int n) throws SQLException {
        try {
            this.debugCodeCall("isSigned", n);
            this.getParameter(n);
            return true;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getParameterClassName(final int n) throws SQLException {
        try {
            this.debugCodeCall("getParameterClassName", n);
            int valueType = this.getParameter(n).getType().getValueType();
            if (valueType == -1) {
                valueType = 2;
            }
            return ValueToObjectConverter.getDefaultClass(valueType, true).getName();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getParameterTypeName(final int n) throws SQLException {
        try {
            this.debugCodeCall("getParameterTypeName", n);
            TypeInfo typeInfo = this.getParameter(n).getType();
            if (typeInfo.getValueType() == -1) {
                typeInfo = TypeInfo.TYPE_VARCHAR;
            }
            return typeInfo.getDeclaredTypeName();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private ParameterInterface getParameter(final int i) {
        this.checkClosed();
        if (i < 1 || i > this.paramCount) {
            throw DbException.getInvalidValueException("param", i);
        }
        return (ParameterInterface)this.parameters.get(i - 1);
    }
    
    private void checkClosed() {
        this.prep.checkClosed();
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
        return this.getTraceObjectName() + ": parameterCount=" + this.paramCount;
    }
}
