// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.internal;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.spi.RefCursorSupport;

public class FallbackRefCursorSupport implements RefCursorSupport
{
    private final JdbcServices jdbcServices;
    
    public FallbackRefCursorSupport(final JdbcServices jdbcServices) {
        this.jdbcServices = jdbcServices;
    }
    
    @Override
    public void registerRefCursorParameter(final CallableStatement statement, final int position) {
        try {
            this.jdbcServices.getDialect().registerResultSetOutParameter(statement, position);
        }
        catch (final SQLException e) {
            throw this.jdbcServices.getSqlExceptionHelper().convert(e, "Error asking dialect to register ref cursor parameter [" + position);
        }
    }
    
    @Override
    public void registerRefCursorParameter(final CallableStatement statement, final String name) {
        try {
            this.jdbcServices.getDialect().registerResultSetOutParameter(statement, name);
        }
        catch (final SQLException e) {
            throw this.jdbcServices.getSqlExceptionHelper().convert(e, "Error asking dialect to register ref cursor parameter [" + name);
        }
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final int position) {
        try {
            return this.jdbcServices.getDialect().getResultSet(statement, position);
        }
        catch (final SQLException e) {
            throw this.jdbcServices.getSqlExceptionHelper().convert(e, "Error asking dialect to extract ResultSet from CallableStatement parameter [" + position);
        }
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final String name) {
        try {
            return this.jdbcServices.getDialect().getResultSet(statement, name);
        }
        catch (final SQLException e) {
            throw this.jdbcServices.getSqlExceptionHelper().convert(e, "Error asking dialect to extract ResultSet from CallableStatement parameter [" + name);
        }
    }
}
