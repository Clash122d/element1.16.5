// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import java.sql.ParameterMetaData;

public class SimpleParameterMetaData implements ParameterMetaData
{
    private final int paramCount;
    private final ExceptionFactory exceptionFactory;
    
    protected SimpleParameterMetaData(final ExceptionFactory exceptionFactory, final int paramCount) {
        this.exceptionFactory = exceptionFactory;
        this.paramCount = paramCount;
    }
    
    @Override
    public int getParameterCount() {
        return this.paramCount;
    }
    
    private void checkIndex(final int index) throws SQLException {
        if (index < 1 || index > this.paramCount) {
            throw this.exceptionFactory.create(String.format("Wrong index position. Is %s but must be in 1-%s range", index, this.paramCount));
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
        return true;
    }
    
    @Override
    public int getPrecision(final int idx) throws SQLException {
        this.checkIndex(idx);
        throw this.exceptionFactory.create("Unknown parameter metadata precision");
    }
    
    @Override
    public int getScale(final int idx) throws SQLException {
        this.checkIndex(idx);
        throw this.exceptionFactory.create("Unknown parameter metadata scale");
    }
    
    @Override
    public int getParameterType(final int idx) throws SQLException {
        this.checkIndex(idx);
        throw this.exceptionFactory.create("Getting parameter type metadata is not supported", "0A000", -1);
    }
    
    @Override
    public String getParameterTypeName(final int idx) throws SQLException {
        this.checkIndex(idx);
        throw this.exceptionFactory.create("Unknown parameter metadata type name");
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
