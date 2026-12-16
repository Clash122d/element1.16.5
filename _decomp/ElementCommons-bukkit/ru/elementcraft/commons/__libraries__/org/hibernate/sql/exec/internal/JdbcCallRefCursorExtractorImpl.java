// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.spi.RefCursorSupport;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallRefCursorExtractor;

public class JdbcCallRefCursorExtractorImpl implements JdbcCallRefCursorExtractor
{
    private final int jdbcParameterPosition;
    
    public JdbcCallRefCursorExtractorImpl(final int jdbcParameterPosition) {
        this.jdbcParameterPosition = jdbcParameterPosition;
    }
    
    @Override
    public ResultSet extractResultSet(final CallableStatement callableStatement, final SharedSessionContractImplementor session) {
        final boolean supportsNamedParameters = session.getJdbcServices().getJdbcEnvironment().getExtractedDatabaseMetaData().supportsNamedParameters();
        return session.getFactory().getServiceRegistry().requireService(RefCursorSupport.class).getResultSet(callableStatement, this.jdbcParameterPosition);
    }
}
