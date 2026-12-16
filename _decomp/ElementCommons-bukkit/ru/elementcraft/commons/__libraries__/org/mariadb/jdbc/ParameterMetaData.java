// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;

public class ParameterMetaData implements java.sql.ParameterMetaData
{
    private final ColumnDecoder[] params;
    private final ExceptionFactory exceptionFactory;
    
    protected ParameterMetaData(final ExceptionFactory exceptionFactory, final ColumnDecoder[] params) {
        this.params = params;
        this.exceptionFactory = exceptionFactory;
    }
    
    @Override
    public int getParameterCount() {
        return this.params.length;
    }
    
    private void checkIndex(final int index) throws SQLException {
        if (index < 1 || index > this.params.length) {
            throw new SQLException(String.format("Wrong index position. Is %s but must be in 1-%s range", index, this.params.length));
        }
    }
    
    @Override
    public int isNullable(final int idx) throws SQLException {
        this.checkIndex(idx);
        return 1;
    }
    
    @Override
    public boolean isSigned(final int idx) throws SQLException {
        this.checkIndex(idx);
        return this.params[idx - 1].isSigned();
    }
    
    @Override
    public int getPrecision(final int idx) throws SQLException {
        this.checkIndex(idx);
        return this.params[idx - 1].getPrecision();
    }
    
    @Override
    public int getScale(final int idx) throws SQLException {
        this.checkIndex(idx);
        return this.params[idx - 1].getDecimals();
    }
    
    @Override
    public int getParameterType(final int idx) throws SQLException {
        this.checkIndex(idx);
        throw this.exceptionFactory.create("Getting parameter type metadata are not supported", "0A000", -1);
    }
    
    @Override
    public String getParameterTypeName(final int idx) throws SQLException {
        this.checkIndex(idx);
        final DataType type = this.params[idx - 1].getType();
        return (type == null) ? null : type.name();
    }
    
    @Override
    public String getParameterClassName(final int idx) throws SQLException {
        this.checkIndex(idx);
        throw this.exceptionFactory.create("Unknown parameter metadata class name", "0A000");
    }
    
    @Override
    public int getParameterMode(final int idx) throws SQLException {
        this.checkIndex(idx);
        return 1;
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
