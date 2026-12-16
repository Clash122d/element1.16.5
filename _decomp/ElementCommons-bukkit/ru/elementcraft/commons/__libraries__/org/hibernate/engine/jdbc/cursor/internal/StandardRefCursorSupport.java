// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.internal;

import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.spi.RefCursorSupport;

public class StandardRefCursorSupport implements RefCursorSupport
{
    private static final Logger log;
    private final JdbcServices jdbcServices;
    
    public StandardRefCursorSupport(final JdbcServices jdbcServices) {
        this.jdbcServices = jdbcServices;
    }
    
    @Override
    public void registerRefCursorParameter(final CallableStatement statement, final int position) {
        try {
            statement.registerOutParameter(position, this.refCursorTypeCode());
        }
        catch (final SQLException e) {
            throw this.jdbcServices.getSqlExceptionHelper().convert(e, "Error registering REF_CURSOR parameter [" + position);
        }
    }
    
    @Override
    public void registerRefCursorParameter(final CallableStatement statement, final String name) {
        try {
            statement.registerOutParameter(name, this.refCursorTypeCode());
        }
        catch (final SQLException e) {
            throw this.jdbcServices.getSqlExceptionHelper().convert(e, "Error registering REF_CURSOR parameter [" + name);
        }
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final int position) {
        try {
            return statement.getObject(position, ResultSet.class);
        }
        catch (final Exception e) {
            throw new HibernateException("Unexpected error extracting REF_CURSOR parameter [" + position, (Throwable)e);
        }
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final String name) {
        try {
            return statement.getObject(name, ResultSet.class);
        }
        catch (final Exception e) {
            throw new HibernateException("Unexpected error extracting REF_CURSOR parameter [" + name, (Throwable)e);
        }
    }
    
    public static boolean supportsRefCursors(final DatabaseMetaData meta) {
        try {
            final boolean mightSupportIt = meta.supportsRefCursors();
            return (!mightSupportIt || !"Oracle JDBC driver".equals(meta.getDriverName()) || meta.getDriverMajorVersion() >= 19) && mightSupportIt;
        }
        catch (final Exception throwable) {
            StandardRefCursorSupport.log.debug("Unexpected error trying to gauge level of JDBC REF_CURSOR support : " + throwable.getMessage());
            return false;
        }
    }
    
    private int refCursorTypeCode() {
        return 2012;
    }
    
    static {
        log = Logger.getLogger(StandardRefCursorSupport.class);
    }
}
