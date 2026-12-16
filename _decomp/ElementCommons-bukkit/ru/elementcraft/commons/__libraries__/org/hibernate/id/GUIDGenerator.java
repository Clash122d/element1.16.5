// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;

@Deprecated(since = "6.0")
public class GUIDGenerator implements IdentifierGenerator, StandardGenerator
{
    private static final CoreMessageLogger LOG;
    private static boolean WARNED;
    
    public GUIDGenerator() {
        if (!GUIDGenerator.WARNED) {
            GUIDGenerator.WARNED = true;
            GUIDGenerator.LOG.deprecatedUuidGenerator(UUIDGenerator.class.getName(), UUIDGenerationStrategy.class.getName());
        }
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object obj) throws HibernateException {
        final String sql = session.getJdbcServices().getJdbcEnvironment().getDialect().getSelectGUIDString();
        try {
            final PreparedStatement st = session.getJdbcCoordinator().getStatementPreparer().prepareStatement(sql);
            try {
                final ResultSet rs = session.getJdbcCoordinator().getResultSetReturn().extract(st, sql);
                try {
                    if (!rs.next()) {
                        throw new HibernateException("The database returned no GUID identity value");
                    }
                    final String result = rs.getString(1);
                    GUIDGenerator.LOG.guidGenerated(result);
                    return result;
                }
                finally {
                    session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(rs, st);
                }
            }
            finally {
                session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(st);
                session.getJdbcCoordinator().afterStatementExecution();
            }
        }
        catch (final SQLException sqle) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(sqle, "could not retrieve GUID", sql);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(GUIDGenerator.class);
    }
}
