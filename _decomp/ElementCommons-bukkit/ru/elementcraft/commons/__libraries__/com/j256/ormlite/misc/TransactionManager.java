// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.sql.Savepoint;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import java.sql.SQLException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;

public class TransactionManager
{
    private static final Logger logger;
    private static final String SAVE_POINT_PREFIX = "ORMLITE";
    private ConnectionSource connectionSource;
    private static final AtomicInteger savePointCounter;
    private static final ThreadLocal<TransactionLevel> transactionLevelThreadLocal;
    
    public TransactionManager() {
    }
    
    public TransactionManager(final ConnectionSource connectionSource) {
        this.connectionSource = connectionSource;
        this.initialize();
    }
    
    public void initialize() {
        if (this.connectionSource == null) {
            throw new IllegalStateException("dataSource was not set on " + this.getClass().getSimpleName());
        }
    }
    
    public <T> T callInTransaction(final Callable<T> callable) throws SQLException {
        return callInTransaction(this.connectionSource, callable);
    }
    
    public <T> T callInTransaction(final String tableName, final Callable<T> callable) throws SQLException {
        return callInTransaction(tableName, this.connectionSource, callable);
    }
    
    public static <T> T callInTransaction(final ConnectionSource connectionSource, final Callable<T> callable) throws SQLException {
        return callInTransaction(null, connectionSource, callable);
    }
    
    public static <T> T callInTransaction(final String tableName, final ConnectionSource connectionSource, final Callable<T> callable) throws SQLException {
        final DatabaseConnection connection = connectionSource.getReadWriteConnection(tableName);
        boolean saved = false;
        try {
            saved = connectionSource.saveSpecialConnection(connection);
            return callInTransaction(connection, saved, connectionSource.getDatabaseType(), callable);
        }
        finally {
            if (saved) {
                connectionSource.clearSpecialConnection(connection);
            }
            connectionSource.releaseConnection(connection);
        }
    }
    
    public static <T> T callInTransaction(final DatabaseConnection connection, final DatabaseType databaseType, final Callable<T> callable) throws SQLException {
        return callInTransaction(connection, false, databaseType, callable);
    }
    
    public static <T> T callInTransaction(final DatabaseConnection connection, final boolean saved, final DatabaseType databaseType, final Callable<T> callable) throws SQLException {
        boolean restoreAutoCommit = false;
        TransactionLevel levelCount = TransactionManager.transactionLevelThreadLocal.get();
        try {
            boolean hasSavePoint = false;
            Savepoint savePoint = null;
            if (saved || databaseType.isNestedSavePointsSupported()) {
                if (connection.isAutoCommitSupported() && connection.isAutoCommit()) {
                    connection.setAutoCommit(false);
                    restoreAutoCommit = true;
                    TransactionManager.logger.trace("had to set auto-commit to false");
                }
                savePoint = connection.setSavePoint("ORMLITE" + TransactionManager.savePointCounter.incrementAndGet());
                if (savePoint == null) {
                    TransactionManager.logger.trace("started savePoint transaction");
                }
                else {
                    TransactionManager.logger.trace("started savePoint transaction {}", savePoint.getSavepointName());
                }
                hasSavePoint = true;
            }
            try {
                levelCount.incrementAndGet();
                final T result = callable.call();
                final int level = levelCount.decrementAndGet();
                levelCount = null;
                if (level <= 0) {
                    TransactionManager.transactionLevelThreadLocal.remove();
                }
                if (hasSavePoint) {
                    if (level <= 0) {
                        commit(connection, savePoint);
                    }
                    else {
                        release(connection, savePoint);
                    }
                }
                return result;
            }
            catch (final Exception e) {
                if (levelCount != null && levelCount.decrementAndGet() <= 0) {
                    TransactionManager.transactionLevelThreadLocal.remove();
                }
                if (hasSavePoint) {
                    try {
                        rollBack(connection, savePoint);
                    }
                    catch (final SQLException e2) {
                        TransactionManager.logger.error(e, "after commit exception, rolling back to save-point also threw exception");
                    }
                }
                if (e instanceof SQLException) {
                    throw (SQLException)e;
                }
                throw new SQLException("Transaction callable threw non-SQL exception", e);
            }
        }
        finally {
            if (restoreAutoCommit) {
                connection.setAutoCommit(true);
                TransactionManager.logger.trace("restored auto-commit to true");
            }
        }
    }
    
    public void setConnectionSource(final ConnectionSource connectionSource) {
        this.connectionSource = connectionSource;
    }
    
    private static void commit(final DatabaseConnection connection, final Savepoint savePoint) throws SQLException {
        final String name = (savePoint == null) ? null : savePoint.getSavepointName();
        connection.commit(savePoint);
        if (name == null) {
            TransactionManager.logger.trace("committed savePoint transaction");
        }
        else {
            TransactionManager.logger.trace("committed savePoint transaction {}", name);
        }
    }
    
    private static void release(final DatabaseConnection connection, final Savepoint savePoint) throws SQLException {
        final String name = (savePoint == null) ? null : savePoint.getSavepointName();
        connection.releaseSavePoint(savePoint);
        if (name == null) {
            TransactionManager.logger.trace("released savePoint transaction");
        }
        else {
            TransactionManager.logger.trace("released savePoint transaction {}", name);
        }
    }
    
    private static void rollBack(final DatabaseConnection connection, final Savepoint savePoint) throws SQLException {
        final String name = (savePoint == null) ? null : savePoint.getSavepointName();
        connection.rollback(savePoint);
        if (name == null) {
            TransactionManager.logger.trace("rolled back savePoint transaction");
        }
        else {
            TransactionManager.logger.trace("rolled back savePoint transaction {}", name);
        }
    }
    
    static {
        logger = LoggerFactory.getLogger(TransactionManager.class);
        savePointCounter = new AtomicInteger();
        transactionLevelThreadLocal = new ThreadLocal<TransactionLevel>() {
            @Override
            protected TransactionLevel initialValue() {
                return new TransactionLevel();
            }
        };
    }
    
    private static class TransactionLevel
    {
        int counter;
        
        int incrementAndGet() {
            return ++this.counter;
        }
        
        int decrementAndGet() {
            return --this.counter;
        }
    }
}
