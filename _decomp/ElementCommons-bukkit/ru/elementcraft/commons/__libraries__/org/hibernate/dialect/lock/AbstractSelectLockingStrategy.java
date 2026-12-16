// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.SQLException;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleObjectStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.SimpleSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Lockable;

public abstract class AbstractSelectLockingStrategy implements LockingStrategy
{
    private final Lockable lockable;
    private final LockMode lockMode;
    private final String waitForeverSql;
    private String noWaitSql;
    private String skipLockedSql;
    
    protected AbstractSelectLockingStrategy(final Lockable lockable, final LockMode lockMode) {
        this.lockable = lockable;
        this.lockMode = lockMode;
        this.waitForeverSql = this.generateLockString(-1);
    }
    
    protected Lockable getLockable() {
        return this.lockable;
    }
    
    protected LockMode getLockMode() {
        return this.lockMode;
    }
    
    protected String generateLockString(final int lockTimeout) {
        final SessionFactoryImplementor factory = this.lockable.getFactory();
        final LockOptions lockOptions = new LockOptions(this.lockMode);
        lockOptions.setTimeOut(lockTimeout);
        final SimpleSelect select = new SimpleSelect(factory).setLockOptions(lockOptions).setTableName(this.lockable.getRootTableName()).addColumn(this.lockable.getRootTableIdentifierColumnNames()[0]).addRestriction(this.lockable.getRootTableIdentifierColumnNames());
        if (this.lockable.isVersioned()) {
            select.addRestriction(this.lockable.getVersionColumnName());
        }
        if (factory.getSessionFactoryOptions().isCommentsEnabled()) {
            select.setComment(this.lockMode + " lock " + this.lockable.getEntityName());
        }
        return select.toStatementString();
    }
    
    @Override
    public void lock(final Object id, final Object version, final Object object, final int timeout, final EventSource session) throws StaleObjectStateException, JDBCException {
        final String sql = this.determineSql(timeout);
        final SessionFactoryImplementor factory = session.getFactory();
        final Lockable lockable = this.getLockable();
        try {
            final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
            final PreparedStatement st = jdbcCoordinator.getStatementPreparer().prepareStatement(sql);
            try {
                lockable.getIdentifierType().nullSafeSet(st, id, 1, session);
                if (lockable.isVersioned()) {
                    lockable.getVersionType().nullSafeSet(st, version, lockable.getIdentifierType().getColumnSpan(factory) + 1, session);
                }
                final ResultSet rs = jdbcCoordinator.getResultSetReturn().extract(st, sql);
                try {
                    if (!rs.next()) {
                        final StatisticsImplementor statistics = factory.getStatistics();
                        if (statistics.isStatisticsEnabled()) {
                            statistics.optimisticFailure(lockable.getEntityName());
                        }
                        throw new StaleObjectStateException(lockable.getEntityName(), id);
                    }
                }
                finally {
                    jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(rs, st);
                }
            }
            finally {
                jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(st);
                jdbcCoordinator.afterStatementExecution();
            }
        }
        catch (final SQLException sqle) {
            throw this.convertException(object, this.jdbcException(id, session, sqle, sql));
        }
    }
    
    private JDBCException jdbcException(final Object id, final EventSource session, final SQLException sqle, final String sql) {
        return session.getJdbcServices().getSqlExceptionHelper().convert(sqle, "could not lock: " + MessageHelper.infoString(this.lockable, id, session.getFactory()), sql);
    }
    
    protected HibernateException convertException(final Object entity, final JDBCException ex) {
        return ex;
    }
    
    protected String determineSql(final int timeout) {
        switch (timeout) {
            case -1: {
                return this.waitForeverSql;
            }
            case 0: {
                return this.getNoWaitSql();
            }
            case -2: {
                return this.getSkipLockedSql();
            }
            default: {
                return this.generateLockString(timeout);
            }
        }
    }
    
    protected String getNoWaitSql() {
        if (this.noWaitSql == null) {
            this.noWaitSql = this.generateLockString(0);
        }
        return this.noWaitSql;
    }
    
    protected String getSkipLockedSql() {
        if (this.skipLockedSql == null) {
            this.skipLockedSql = this.generateLockString(-2);
        }
        return this.skipLockedSql;
    }
}
