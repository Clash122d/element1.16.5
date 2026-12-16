// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.support;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import java.sql.SQLException;

public abstract class BaseConnectionSource implements ConnectionSource
{
    private ThreadLocal<NestedConnection> specialConnection;
    
    public BaseConnectionSource() {
        this.specialConnection = new ThreadLocal<NestedConnection>();
    }
    
    @Override
    public DatabaseConnection getSpecialConnection(final String tableName) {
        final NestedConnection currentSaved = this.specialConnection.get();
        if (currentSaved == null) {
            return null;
        }
        return currentSaved.connection;
    }
    
    protected DatabaseConnection getSavedConnection() {
        final NestedConnection nested = this.specialConnection.get();
        if (nested == null) {
            return null;
        }
        return nested.connection;
    }
    
    protected boolean isSavedConnection(final DatabaseConnection connection) {
        final NestedConnection currentSaved = this.specialConnection.get();
        return currentSaved != null && currentSaved.connection == connection;
    }
    
    protected boolean saveSpecial(final DatabaseConnection connection) throws SQLException {
        final NestedConnection currentSaved = this.specialConnection.get();
        if (currentSaved == null) {
            this.specialConnection.set(new NestedConnection(connection));
            return true;
        }
        if (currentSaved.connection != connection) {
            throw new SQLException("trying to save connection " + connection + " but already have saved connection " + currentSaved.connection);
        }
        currentSaved.increment();
        return false;
    }
    
    protected boolean clearSpecial(final DatabaseConnection connection, final Logger logger) {
        final NestedConnection currentSaved = this.specialConnection.get();
        boolean cleared = false;
        if (connection != null) {
            if (currentSaved == null) {
                logger.error("no connection has been saved when clear() called");
            }
            else if (currentSaved.connection == connection) {
                if (currentSaved.decrementAndGet() == 0) {
                    this.specialConnection.set(null);
                }
                cleared = true;
            }
            else {
                logger.error("connection saved {} is not the one being cleared {}", currentSaved.connection, connection);
            }
        }
        return cleared;
    }
    
    protected boolean isSingleConnection(final DatabaseConnection conn1, final DatabaseConnection conn2) throws SQLException {
        conn1.setAutoCommit(true);
        conn2.setAutoCommit(true);
        try {
            conn1.setAutoCommit(false);
            return !conn2.isAutoCommit();
        }
        finally {
            conn1.setAutoCommit(true);
        }
    }
    
    private static class NestedConnection
    {
        public final DatabaseConnection connection;
        private int nestedC;
        
        public NestedConnection(final DatabaseConnection connection) {
            this.connection = connection;
            this.nestedC = 1;
        }
        
        public void increment() {
            ++this.nestedC;
        }
        
        public int decrementAndGet() {
            return --this.nestedC;
        }
    }
}
