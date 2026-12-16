// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.sql.ResultSet;
import java.util.ArrayList;
import javax.transaction.xa.XAException;
import javax.transaction.xa.XAResource;
import javax.sql.ConnectionEvent;
import java.sql.SQLException;
import java.util.Iterator;
import javax.sql.StatementEvent;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.StringUtils;
import javax.transaction.xa.Xid;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.sql.StatementEventListener;
import javax.sql.ConnectionEventListener;
import java.util.List;
import javax.sql.XAConnection;
import javax.sql.PooledConnection;

public class MariaDbPoolConnection implements PooledConnection, XAConnection
{
    private final Connection connection;
    private final List<ConnectionEventListener> connectionEventListeners;
    private final List<StatementEventListener> statementEventListeners;
    
    public MariaDbPoolConnection(final Connection connection) {
        (this.connection = connection).setPoolConnection(this);
        this.statementEventListeners = new CopyOnWriteArrayList<StatementEventListener>();
        this.connectionEventListeners = new CopyOnWriteArrayList<ConnectionEventListener>();
    }
    
    public static String xidToString(final Xid xid) {
        return "0x" + StringUtils.byteArrayToHexString(xid.getGlobalTransactionId()) + ",0x" + StringUtils.byteArrayToHexString(xid.getBranchQualifier()) + ",0x" + Integer.toHexString(xid.getFormatId());
    }
    
    @Override
    public Connection getConnection() {
        return this.connection;
    }
    
    @Override
    public void addConnectionEventListener(final ConnectionEventListener listener) {
        this.connectionEventListeners.add(listener);
    }
    
    @Override
    public void removeConnectionEventListener(final ConnectionEventListener listener) {
        this.connectionEventListeners.remove(listener);
    }
    
    @Override
    public void addStatementEventListener(final StatementEventListener listener) {
        this.statementEventListeners.add(listener);
    }
    
    @Override
    public void removeStatementEventListener(final StatementEventListener listener) {
        this.statementEventListeners.remove(listener);
    }
    
    public void fireStatementClosed(final PreparedStatement statement) {
        final StatementEvent event = new StatementEvent(this, statement);
        for (final StatementEventListener listener : this.statementEventListeners) {
            listener.statementClosed(event);
        }
    }
    
    public void fireStatementErrorOccurred(final PreparedStatement statement, final SQLException returnEx) {
        final StatementEvent event = new StatementEvent(this, statement, returnEx);
        for (final StatementEventListener listener : this.statementEventListeners) {
            listener.statementErrorOccurred(event);
        }
    }
    
    public void fireConnectionClosed(final ConnectionEvent event) {
        for (final ConnectionEventListener listener : this.connectionEventListeners) {
            listener.connectionClosed(event);
        }
    }
    
    public void fireConnectionErrorOccurred(final SQLException returnEx) {
        final ConnectionEvent event = new ConnectionEvent(this, returnEx);
        for (final ConnectionEventListener listener : this.connectionEventListeners) {
            listener.connectionErrorOccurred(event);
        }
    }
    
    @Override
    public void close() throws SQLException {
        this.fireConnectionClosed(new ConnectionEvent(this));
    }
    
    protected void realClose() throws SQLException {
        this.connection.setPoolConnection(null);
        this.connection.close();
    }
    
    @Override
    public XAResource getXAResource() {
        return new MariaDbXAResource();
    }
    
    protected static XAException mapXaException(final SQLException sqle) {
        int xaErrorCode = 0;
        switch (sqle.getErrorCode()) {
            case 1397: {
                xaErrorCode = -4;
                break;
            }
            case 1398: {
                xaErrorCode = -5;
                break;
            }
            case 1399: {
                xaErrorCode = -7;
                break;
            }
            case 1400: {
                xaErrorCode = -9;
                break;
            }
            case 1401: {
                xaErrorCode = -3;
                break;
            }
            case 1440: {
                xaErrorCode = -8;
                break;
            }
            case 1402: {
                xaErrorCode = 100;
                break;
            }
            case 1613: {
                xaErrorCode = 106;
                break;
            }
            case 1614: {
                xaErrorCode = 102;
                break;
            }
            default: {
                xaErrorCode = 0;
                break;
            }
        }
        final XAException xaException = new XAException(sqle.getMessage());
        xaException.errorCode = xaErrorCode;
        xaException.initCause(sqle);
        return xaException;
    }
    
    protected static String flagsToString(final int flags) {
        switch (flags) {
            case 2097152: {
                return "JOIN";
            }
            case 1073741824: {
                return "ONE PHASE";
            }
            case 134217728: {
                return "RESUME";
            }
            case 33554432: {
                return "SUSPEND";
            }
            default: {
                return "";
            }
        }
    }
    
    private class MariaDbXAResource implements XAResource
    {
        private void execute(final String command) throws XAException {
            try {
                MariaDbPoolConnection.this.connection.createStatement().execute(command);
            }
            catch (final SQLException sqle) {
                throw MariaDbPoolConnection.mapXaException(sqle);
            }
        }
        
        @Override
        public void commit(final Xid xid, final boolean onePhase) throws XAException {
            this.execute("XA COMMIT " + MariaDbPoolConnection.xidToString(xid) + (onePhase ? " ONE PHASE" : ""));
        }
        
        @Override
        public void end(final Xid xid, final int flags) throws XAException {
            if (flags != 67108864 && flags != 33554432 && flags != 536870912) {
                throw new XAException(-5);
            }
            this.execute("XA END " + MariaDbPoolConnection.xidToString(xid) + " " + MariaDbPoolConnection.flagsToString(flags));
        }
        
        @Override
        public void forget(final Xid xid) {
        }
        
        @Override
        public int getTransactionTimeout() {
            return 0;
        }
        
        public Configuration getConf() {
            return MariaDbPoolConnection.this.connection.getContext().getConf();
        }
        
        @Override
        public boolean isSameRM(final XAResource xaResource) {
            if (xaResource instanceof MariaDbXAResource) {
                final MariaDbXAResource other = (MariaDbXAResource)xaResource;
                return other.getConf().equals(this.getConf());
            }
            return false;
        }
        
        @Override
        public int prepare(final Xid xid) throws XAException {
            this.execute("XA PREPARE " + MariaDbPoolConnection.xidToString(xid));
            return 0;
        }
        
        @Override
        public Xid[] recover(final int flags) throws XAException {
            if ((flags & 0x1000000) == 0x0 && (flags & 0x800000) == 0x0 && flags != 0) {
                throw new XAException(-5);
            }
            if ((flags & 0x1000000) == 0x0) {
                return new MariaDbXid[0];
            }
            try {
                final ResultSet rs = MariaDbPoolConnection.this.connection.createStatement().executeQuery("XA RECOVER");
                final ArrayList<MariaDbXid> xidList = new ArrayList<MariaDbXid>();
                while (rs.next()) {
                    final int formatId = rs.getInt(1);
                    final int len1 = rs.getInt(2);
                    final int len2 = rs.getInt(3);
                    final byte[] arr = rs.getBytes(4);
                    final byte[] globalTransactionId = new byte[len1];
                    final byte[] branchQualifier = new byte[len2];
                    System.arraycopy(arr, 0, globalTransactionId, 0, len1);
                    System.arraycopy(arr, len1, branchQualifier, 0, len2);
                    xidList.add(new MariaDbXid(formatId, globalTransactionId, branchQualifier));
                }
                final Xid[] xids = new Xid[xidList.size()];
                xidList.toArray(xids);
                return xids;
            }
            catch (final SQLException sqle) {
                throw MariaDbPoolConnection.mapXaException(sqle);
            }
        }
        
        @Override
        public void rollback(final Xid xid) throws XAException {
            this.execute("XA ROLLBACK " + MariaDbPoolConnection.xidToString(xid));
        }
        
        @Override
        public boolean setTransactionTimeout(final int i) {
            return false;
        }
        
        @Override
        public void start(final Xid xid, final int flags) throws XAException {
            if (flags != 2097152 && flags != 134217728 && flags != 0) {
                throw new XAException(-5);
            }
            this.execute("XA START " + MariaDbPoolConnection.xidToString(xid) + " " + MariaDbPoolConnection.flagsToString(flags));
        }
    }
}
