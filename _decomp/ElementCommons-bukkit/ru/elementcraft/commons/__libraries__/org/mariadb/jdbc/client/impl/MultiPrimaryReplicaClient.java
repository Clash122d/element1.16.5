// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Completion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;
import java.sql.SQLNonTransientConnectionException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Client;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;

public class MultiPrimaryReplicaClient extends MultiPrimaryClient
{
    private static final Logger logger;
    protected long waitTimeout;
    private Client replicaClient;
    private Client primaryClient;
    private boolean requestReadOnly;
    private long nextTryReplica;
    private long nextTryPrimary;
    
    public MultiPrimaryReplicaClient(final Configuration conf, final ClosableLock lock) throws SQLException {
        super(conf, lock);
        this.nextTryReplica = -1L;
        this.nextTryPrimary = -1L;
        this.primaryClient = this.currentClient;
        this.waitTimeout = Long.parseLong(conf.nonMappedOptions().getProperty("waitReconnectTimeout", "30000"));
        try {
            this.replicaClient = this.connectHost(true, false);
        }
        catch (final SQLException e) {
            this.replicaClient = null;
            this.nextTryReplica = System.currentTimeMillis() + this.waitTimeout;
        }
    }
    
    private void reconnectIfNeeded() {
        if (!this.closed) {
            if (this.primaryClient == null && this.nextTryPrimary < System.currentTimeMillis()) {
                try {
                    this.primaryClient = this.connectHost(false, true);
                    this.nextTryPrimary = -1L;
                }
                catch (final SQLException e) {
                    this.nextTryPrimary = System.currentTimeMillis() + this.waitTimeout;
                }
            }
            if (this.replicaClient == null && this.nextTryReplica < System.currentTimeMillis()) {
                try {
                    this.replicaClient = this.connectHost(true, true);
                    this.nextTryReplica = -1L;
                    if (this.requestReadOnly) {
                        this.syncNewState(this.primaryClient);
                        this.currentClient = this.replicaClient;
                    }
                }
                catch (final SQLException e) {
                    this.nextTryReplica = System.currentTimeMillis() + this.waitTimeout;
                }
            }
        }
    }
    
    @Override
    protected Client reConnect() throws SQLException {
        MultiPrimaryReplicaClient.denyList.putIfAbsent(this.currentClient.getHostAddress(), System.currentTimeMillis() + this.deniedListTimeout);
        MultiPrimaryReplicaClient.logger.info("Connection error on {}", this.currentClient.getHostAddress());
        try {
            final Client oldClient = this.currentClient;
            if (oldClient.isPrimary()) {
                this.primaryClient = null;
            }
            else {
                this.replicaClient = null;
            }
            oldClient.getContext().resetPrepareCache();
            Label_0280: {
                try {
                    this.currentClient = this.connectHost(this.requestReadOnly, this.requestReadOnly);
                    if (this.requestReadOnly) {
                        this.nextTryReplica = -1L;
                        this.replicaClient = this.currentClient;
                    }
                    else {
                        this.nextTryPrimary = -1L;
                        this.primaryClient = this.currentClient;
                    }
                }
                catch (final SQLNonTransientConnectionException e) {
                    if (this.requestReadOnly) {
                        this.nextTryReplica = System.currentTimeMillis() + this.waitTimeout;
                        if (this.primaryClient != null) {
                            this.currentClient = this.primaryClient;
                            break Label_0280;
                        }
                        try {
                            this.primaryClient = this.connectHost(false, false);
                            this.currentClient = this.primaryClient;
                            this.nextTryPrimary = -1L;
                            break Label_0280;
                        }
                        catch (final SQLNonTransientConnectionException ee) {
                            this.closed = true;
                            throw new SQLNonTransientConnectionException(String.format("Driver has failed to reconnect connection after a communications failure with %s", oldClient.getHostAddress()), "08000");
                        }
                    }
                    throw new SQLNonTransientConnectionException(String.format("Driver has failed to reconnect master connection after a communications failure with %s", oldClient.getHostAddress()), "08000");
                }
            }
            this.syncNewState(oldClient);
            return this.requestReadOnly ? null : oldClient;
        }
        catch (final SQLNonTransientConnectionException sqle) {
            this.currentClient = null;
            this.closed = true;
            if (this.replicaClient != null) {
                this.replicaClient.close();
            }
            throw sqle;
        }
    }
    
    @Override
    public List<Completion> execute(final ClientMessage message, final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final boolean canRedo) throws SQLException {
        this.reconnectIfNeeded();
        return super.execute(message, stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, canRedo);
    }
    
    @Override
    public List<Completion> executePipeline(final ClientMessage[] messages, final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final boolean canRedo) throws SQLException {
        this.reconnectIfNeeded();
        return super.executePipeline(messages, stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, canRedo);
    }
    
    @Override
    public void readStreamingResults(final List<Completion> completions, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion) throws SQLException {
        this.reconnectIfNeeded();
        super.readStreamingResults(completions, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion);
    }
    
    @Override
    public void closePrepare(final Prepare prepare) throws SQLException {
        this.reconnectIfNeeded();
        super.closePrepare(prepare);
    }
    
    @Override
    public void abort(final Executor executor) throws SQLException {
        this.reconnectIfNeeded();
        super.abort(executor);
    }
    
    @Override
    public void close() throws SQLException {
        if (!this.closed) {
            this.closed = true;
            try {
                if (this.primaryClient != null) {
                    this.primaryClient.close();
                }
            }
            catch (final SQLException ex) {}
            try {
                if (this.replicaClient != null) {
                    this.replicaClient.close();
                }
            }
            catch (final SQLException ex2) {}
            this.primaryClient = null;
            this.replicaClient = null;
        }
    }
    
    @Override
    public void setReadOnly(final boolean readOnly) throws SQLException {
        if (this.closed) {
            throw new SQLNonTransientConnectionException("Connection is closed", "08000", 1220);
        }
        if (readOnly) {
            if (!this.requestReadOnly) {
                if (this.replicaClient != null) {
                    this.currentClient = this.replicaClient;
                    this.syncNewState(this.primaryClient);
                }
                else if (this.nextTryReplica < System.currentTimeMillis()) {
                    try {
                        this.replicaClient = this.connectHost(true, true);
                        this.currentClient = this.replicaClient;
                        this.syncNewState(this.primaryClient);
                    }
                    catch (final SQLException e) {
                        this.nextTryReplica = System.currentTimeMillis() + this.waitTimeout;
                    }
                }
            }
        }
        else if (this.requestReadOnly) {
            if (this.primaryClient != null) {
                this.currentClient = this.primaryClient;
                this.syncNewState(this.replicaClient);
            }
            else if (this.nextTryPrimary < System.currentTimeMillis()) {
                try {
                    this.primaryClient = this.connectHost(false, false);
                    this.nextTryPrimary = -1L;
                    this.syncNewState(this.replicaClient);
                }
                catch (final SQLException e) {
                    this.nextTryPrimary = System.currentTimeMillis() + this.waitTimeout;
                    throw new SQLNonTransientConnectionException("Driver has failed to reconnect a primary connection", "08000");
                }
            }
        }
        this.requestReadOnly = readOnly;
    }
    
    @Override
    public int getSocketTimeout() {
        this.reconnectIfNeeded();
        return super.getSocketTimeout();
    }
    
    @Override
    public void setSocketTimeout(final int milliseconds) throws SQLException {
        this.reconnectIfNeeded();
        super.setSocketTimeout(milliseconds);
    }
    
    @Override
    public Context getContext() {
        this.reconnectIfNeeded();
        return super.getContext();
    }
    
    @Override
    public ExceptionFactory getExceptionFactory() {
        this.reconnectIfNeeded();
        return super.getExceptionFactory();
    }
    
    @Override
    public HostAddress getHostAddress() {
        this.reconnectIfNeeded();
        return super.getHostAddress();
    }
    
    @Override
    public boolean isPrimary() {
        return this.getHostAddress().primary;
    }
    
    @Override
    public void reset() {
        if (this.replicaClient != null) {
            this.replicaClient.getContext().resetStateFlag();
            this.replicaClient.getContext().resetPrepareCache();
        }
        if (this.primaryClient != null) {
            this.primaryClient.getContext().resetStateFlag();
            this.primaryClient.getContext().resetPrepareCache();
        }
    }
    
    static {
        logger = Loggers.getLogger(MultiPrimaryReplicaClient.class);
    }
}
