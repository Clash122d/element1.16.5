// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Update;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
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

public class PessimisticWriteUpdateLockingStrategy implements LockingStrategy
{
    private static final CoreMessageLogger LOG;
    private final Lockable lockable;
    private final LockMode lockMode;
    private final String sql;
    
    public PessimisticWriteUpdateLockingStrategy(final Lockable lockable, final LockMode lockMode) {
        this.lockable = lockable;
        this.lockMode = lockMode;
        if (lockMode.lessThan(LockMode.PESSIMISTIC_READ)) {
            throw new HibernateException("[" + lockMode + "] not valid for update statement");
        }
        if (!lockable.isVersioned()) {
            PessimisticWriteUpdateLockingStrategy.LOG.writeLocksNotSupported(lockable.getEntityName());
            this.sql = null;
        }
        else {
            this.sql = this.generateLockString();
        }
    }
    
    @Override
    public void lock(final Object id, final Object version, final Object object, final int timeout, final EventSource session) {
        if (!this.lockable.isVersioned()) {
            throw new HibernateException("write locks via update not supported for non-versioned entities [" + this.lockable.getEntityName());
        }
        final SessionFactoryImplementor factory = session.getFactory();
        try {
            try {
                final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
                final PreparedStatement st = jdbcCoordinator.getStatementPreparer().prepareStatement(this.sql);
                try {
                    this.lockable.getVersionType().nullSafeSet(st, version, 1, session);
                    int offset = 2;
                    this.lockable.getIdentifierType().nullSafeSet(st, id, offset, session);
                    offset += this.lockable.getIdentifierType().getColumnSpan(factory);
                    if (this.lockable.isVersioned()) {
                        this.lockable.getVersionType().nullSafeSet(st, version, offset, session);
                    }
                    final int affected = jdbcCoordinator.getResultSetReturn().executeUpdate(st, this.sql);
                    if (affected < 0) {
                        final StatisticsImplementor statistics = factory.getStatistics();
                        if (statistics.isStatisticsEnabled()) {
                            statistics.optimisticFailure(this.lockable.getEntityName());
                        }
                        throw new StaleObjectStateException(this.lockable.getEntityName(), id);
                    }
                }
                finally {
                    jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(st);
                    jdbcCoordinator.afterStatementExecution();
                }
            }
            catch (final SQLException e) {
                throw session.getJdbcServices().getSqlExceptionHelper().convert(e, "could not lock: " + MessageHelper.infoString(this.lockable, id, session.getFactory()), this.sql);
            }
        }
        catch (final JDBCException e2) {
            throw new PessimisticEntityLockException(object, "could not obtain pessimistic lock", e2);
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
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, PessimisticWriteUpdateLockingStrategy.class.getName());
    }
}
