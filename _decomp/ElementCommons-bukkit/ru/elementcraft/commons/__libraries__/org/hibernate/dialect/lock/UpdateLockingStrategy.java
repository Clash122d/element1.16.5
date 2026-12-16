// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Update;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleObjectStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Lockable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class UpdateLockingStrategy implements LockingStrategy
{
    private static final CoreMessageLogger LOG;
    private final Lockable lockable;
    private final LockMode lockMode;
    private final String sql;
    
    public UpdateLockingStrategy(final Lockable lockable, final LockMode lockMode) {
        this.lockable = lockable;
        this.lockMode = lockMode;
        if (lockMode.lessThan(LockMode.WRITE)) {
            throw new HibernateException("[" + lockMode + "] not valid for update statement");
        }
        if (!lockable.isVersioned()) {
            UpdateLockingStrategy.LOG.writeLocksNotSupported(lockable.getEntityName());
            this.sql = null;
        }
        else {
            this.sql = this.generateLockString();
        }
    }
    
    @Override
    public void lock(final Object id, final Object version, final Object object, final int timeout, final EventSource session) throws StaleObjectStateException, JDBCException {
        final String lockableEntityName = this.lockable.getEntityName();
        if (!this.lockable.isVersioned()) {
            throw new HibernateException("write locks via update not supported for non-versioned entities [" + lockableEntityName);
        }
        final SessionFactoryImplementor factory = session.getFactory();
        try {
            final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
            final PreparedStatement st = jdbcCoordinator.getStatementPreparer().prepareStatement(this.sql);
            try {
                final BasicType<?> lockableVersionType = this.lockable.getVersionType();
                lockableVersionType.nullSafeSet(st, version, 1, session);
                int offset = 2;
                final Type lockableIdentifierType = this.lockable.getIdentifierType();
                lockableIdentifierType.nullSafeSet(st, id, offset, session);
                offset += lockableIdentifierType.getColumnSpan(factory);
                if (this.lockable.isVersioned()) {
                    lockableVersionType.nullSafeSet(st, version, offset, session);
                }
                final int affected = jdbcCoordinator.getResultSetReturn().executeUpdate(st, this.sql);
                if (affected < 0) {
                    final StatisticsImplementor statistics = factory.getStatistics();
                    if (statistics.isStatisticsEnabled()) {
                        statistics.optimisticFailure(lockableEntityName);
                    }
                    throw new StaleObjectStateException(lockableEntityName, id);
                }
            }
            finally {
                jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(st);
                jdbcCoordinator.afterStatementExecution();
            }
        }
        catch (final SQLException sqle) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(sqle, "could not lock: " + MessageHelper.infoString(this.lockable, id, session.getFactory()), this.sql);
        }
    }
    
    protected String generateLockString() {
        final SessionFactoryImplementor factory = this.lockable.getFactory();
        final Update update = new Update(factory);
        update.setTableName(this.lockable.getRootTableName());
        update.addAssignment(this.lockable.getVersionColumnName());
        update.addRestriction(this.lockable.getRootTableIdentifierColumnNames());
        update.addRestriction(this.lockable.getVersionColumnName());
        if (factory.getSessionFactoryOptions().isCommentsEnabled()) {
            update.setComment(this.lockMode + " lock " + this.lockable.getEntityName());
        }
        return update.toStatementString();
    }
    
    protected LockMode getLockMode() {
        return this.lockMode;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, UpdateLockingStrategy.class.getName());
    }
}
