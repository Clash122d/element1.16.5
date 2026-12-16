// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.sql.ResultSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import javax.transaction.xa.XAException;
import java.util.HashMap;
import javax.transaction.xa.XAResource;
import java.sql.SQLException;
import javax.transaction.xa.Xid;
import java.util.Map;

public class MariaDbPoolPinnedConnection extends MariaDbPoolConnection
{
    private static final Map<Xid, Connection> xidToConnection;
    private Xid currentXid;
    
    public MariaDbPoolPinnedConnection(final Connection connection) {
        super(connection);
    }
    
    @Override
    public void close() throws SQLException {
        super.close();
        if (this.currentXid != null) {
            MariaDbPoolPinnedConnection.xidToConnection.remove(this.currentXid);
        }
    }
    
    @Override
    public XAResource getXAResource() {
        return new MariaDbXAPinnedResource();
    }
    
    static {
        xidToConnection = new HashMap<Xid, Connection>();
    }
    
    private class MariaDbXAPinnedResource implements XAResource
    {
        private void execute(final Xid xid, final String command, final boolean removeMappingAfterExecution) throws XAException {
            if (xid == null) {
                throw new XAException();
            }
            try {
                if (xid.equals(MariaDbPoolPinnedConnection.this.currentXid)) {
                    MariaDbPoolPinnedConnection.this.getConnection().createStatement().execute(command);
                }
                else {
                    Connection con = MariaDbPoolPinnedConnection.xidToConnection.get(xid);
                    if (con == null) {
                        con = MariaDbPoolPinnedConnection.this.getConnection();
                        MariaDbPoolPinnedConnection.xidToConnection.putIfAbsent(xid, con);
                        MariaDbPoolPinnedConnection.this.currentXid = xid;
                    }
                    try (final ClosableLock ignore = con.getLock().closeableLock()) {
                        con.createStatement().execute(command);
                        MariaDbPoolPinnedConnection.this.currentXid = null;
                        if (removeMappingAfterExecution) {
                            MariaDbPoolPinnedConnection.xidToConnection.remove(xid);
                        }
                    }
                }
            }
            catch (final SQLException sqle) {
                throw MariaDbPoolConnection.mapXaException(sqle);
            }
        }
        
        @Override
        public void commit(final Xid xid, final boolean onePhase) throws XAException {
            this.execute(xid, "XA COMMIT " + MariaDbPoolConnection.xidToString(xid) + (onePhase ? " ONE PHASE" : ""), true);
        }
        
        @Override
        public void end(final Xid xid, final int flags) throws XAException {
            if (flags != 67108864 && flags != 33554432 && flags != 536870912) {
                throw new XAException(-5);
            }
            this.execute(xid, "XA END " + MariaDbPoolConnection.xidToString(xid) + " " + MariaDbPoolConnection.flagsToString(flags), false);
        }
        
        @Override
        public void forget(final Xid xid) {
            MariaDbPoolPinnedConnection.xidToConnection.remove(xid);
        }
        
        @Override
        public int getTransactionTimeout() {
            return 0;
        }
        
        public Configuration getConf() {
            return MariaDbPoolPinnedConnection.this.getConnection().getContext().getConf();
        }
        
        @Override
        public boolean isSameRM(final XAResource xaResource) {
            if (xaResource instanceof MariaDbXAPinnedResource) {
                final MariaDbXAPinnedResource other = (MariaDbXAPinnedResource)xaResource;
                return other.getConf().equals(this.getConf());
            }
            return false;
        }
        
        @Override
        public int prepare(final Xid xid) throws XAException {
            this.execute(xid, "XA PREPARE " + MariaDbPoolConnection.xidToString(xid), false);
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
                final ResultSet rs = MariaDbPoolPinnedConnection.this.getConnection().createStatement().executeQuery("XA RECOVER");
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
            this.execute(xid, "XA ROLLBACK " + MariaDbPoolConnection.xidToString(xid), true);
        }
        
        @Override
        public boolean setTransactionTimeout(final int i) {
            return false;
        }
        
        @Override
        public void start(final Xid xid, final int flags) throws XAException {
            switch (flags) {
                case 2097152:
                case 134217728: {
                    this.execute(xid, "XA START " + MariaDbPoolConnection.xidToString(xid) + " RESUME", false);
                    break;
                }
                case 0: {
                    this.execute(xid, "XA START " + MariaDbPoolConnection.xidToString(xid), false);
                    break;
                }
                default: {
                    throw new XAException(-5);
                }
            }
        }
    }
}
