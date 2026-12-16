// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.impl;

import net.skinsrestorer.shadow.mariadb.util.log.Loggers;
import java.util.concurrent.ConcurrentHashMap;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import java.util.concurrent.Executor;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Arrays;
import net.skinsrestorer.shadow.mariadb.message.client.RedoableWithPrepareClientMessage;
import net.skinsrestorer.shadow.mariadb.Statement;
import net.skinsrestorer.shadow.mariadb.client.Completion;
import java.util.List;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.message.client.ChangeDbPacket;
import java.util.Objects;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;
import net.skinsrestorer.shadow.mariadb.message.client.QueryPacket;
import net.skinsrestorer.shadow.mariadb.client.context.RedoContext;
import java.sql.SQLTransientConnectionException;
import java.util.Optional;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Map;
import java.sql.SQLNonTransientConnectionException;
import java.sql.SQLException;
import java.util.concurrent.locks.ReentrantLock;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.util.log.Logger;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import java.util.concurrent.ConcurrentMap;
import net.skinsrestorer.shadow.mariadb.client.Client;

public class MultiPrimaryClient implements Client
{
    protected static final ConcurrentMap<HostAddress, Long> denyList;
    private static final Logger logger;
    protected final long deniedListTimeout;
    protected final Configuration conf;
    protected final ReentrantLock lock;
    protected boolean closed;
    protected Client currentClient;
    
    public MultiPrimaryClient(final Configuration conf, final ReentrantLock lock) throws SQLException {
        this.closed = false;
        this.conf = conf;
        this.lock = lock;
        this.deniedListTimeout = Long.parseLong(conf.nonMappedOptions().getProperty("deniedListTimeout", "60000"));
        this.currentClient = this.connectHost(false, false);
    }
    
    protected Client connectHost(final boolean readOnly, final boolean failFast) throws SQLException {
        SQLNonTransientConnectionException lastSqle = null;
        int maxRetries = this.conf.retriesAllDown();
        Optional<HostAddress> host;
        while ((host = this.conf.haMode().getAvailableHost(this.conf.addresses(), MultiPrimaryClient.denyList, !readOnly)).isPresent() && maxRetries > 0) {
            try {
                return this.conf.transactionReplay() ? new ReplayClient(this.conf, host.get(), this.lock, false) : new StandardClient(this.conf, host.get(), this.lock, false);
            }
            catch (final SQLNonTransientConnectionException sqle) {
                lastSqle = sqle;
                MultiPrimaryClient.denyList.putIfAbsent(host.get(), System.currentTimeMillis() + this.deniedListTimeout);
                --maxRetries;
                continue;
            }
            break;
        }
        if (failFast) {
            throw (lastSqle != null) ? lastSqle : new SQLNonTransientConnectionException("all hosts are blacklisted");
        }
        if (MultiPrimaryClient.denyList.entrySet().stream().noneMatch(e -> this.conf.addresses().contains(e.getKey()) && e.getKey().primary != readOnly)) {
            throw new SQLNonTransientConnectionException(String.format("No %s host defined", readOnly ? "replica" : "primary"));
        }
        while (maxRetries > 0) {
            try {
                host = MultiPrimaryClient.denyList.entrySet().stream().sorted((Comparator<? super Object>)Map.Entry.comparingByValue()).filter(e -> this.conf.addresses().contains(e.getKey()) && e.getKey().primary != readOnly).findFirst().map((Function<? super Object, ? extends HostAddress>)Map.Entry::getKey);
                if (host.isPresent()) {
                    final Client client = this.conf.transactionReplay() ? new ReplayClient(this.conf, host.get(), this.lock, false) : new StandardClient(this.conf, host.get(), this.lock, false);
                    MultiPrimaryClient.denyList.remove(host.get());
                    return client;
                }
                --maxRetries;
            }
            catch (final SQLNonTransientConnectionException sqle) {
                lastSqle = sqle;
                host.ifPresent(hostAddress -> MultiPrimaryClient.denyList.putIfAbsent(hostAddress, System.currentTimeMillis() + this.deniedListTimeout));
                if (--maxRetries <= 0) {
                    continue;
                }
                try {
                    Thread.sleep(250L);
                }
                catch (final InterruptedException ex) {}
            }
        }
        throw (lastSqle != null) ? lastSqle : new SQLNonTransientConnectionException("No host");
    }
    
    protected Client reConnect() throws SQLException {
        MultiPrimaryClient.denyList.putIfAbsent(this.currentClient.getHostAddress(), System.currentTimeMillis() + this.deniedListTimeout);
        MultiPrimaryClient.logger.info("Connection error on {}", this.currentClient.getHostAddress());
        try {
            final Client oldClient = this.currentClient;
            oldClient.getContext().resetPrepareCache();
            this.currentClient = this.connectHost(false, false);
            this.syncNewState(oldClient);
            return oldClient;
        }
        catch (final SQLNonTransientConnectionException sqle) {
            this.currentClient = null;
            this.closed = true;
            throw sqle;
        }
    }
    
    protected void replayIfPossible(final Client oldClient, final boolean canRedo) throws SQLException {
        if (oldClient != null) {
            if ((oldClient.getContext().getServerStatus() & 0x1) > 0) {
                if (!this.conf.transactionReplay()) {
                    throw new SQLTransientConnectionException(String.format("Driver has reconnect connection after a communications link failure with %s. In progress transaction was lost", oldClient.getHostAddress()), "25S03");
                }
                this.executeTransactionReplay(oldClient);
            }
            else if (!canRedo) {
                throw new SQLTransientConnectionException(String.format("Driver has reconnect connection after a communications link failure with %s", oldClient.getHostAddress()), "25S03");
            }
        }
    }
    
    protected void executeTransactionReplay(final Client oldCli) throws SQLException {
        final RedoContext ctx = (RedoContext)oldCli.getContext();
        if (ctx.getTransactionSaver().isDirty()) {
            ctx.getTransactionSaver().clear();
            throw new SQLTransientConnectionException(String.format("Driver has reconnect connection after a communications link failure with %s. In progress transaction was too big to be replayed, and was lost", oldCli.getHostAddress()), "25S03");
        }
        ((ReplayClient)this.currentClient).transactionReplay(ctx.getTransactionSaver());
    }
    
    public void syncNewState(final Client oldCli) throws SQLException {
        final Context oldCtx = oldCli.getContext();
        this.currentClient.getExceptionFactory().setConnection(oldCli.getExceptionFactory());
        if ((oldCtx.getStateFlag() & 0x8) > 0 && (oldCtx.getServerStatus() & 0x2) != (this.currentClient.getContext().getServerStatus() & 0x2)) {
            this.currentClient.getContext().addStateFlag(8);
            this.currentClient.execute(new QueryPacket("set autocommit=" + (((oldCtx.getServerStatus() & 0x2) > 0) ? "1" : "0")), true);
        }
        if ((oldCtx.getStateFlag() & 0x2) > 0 && !Objects.equals(this.currentClient.getContext().getDatabase(), oldCtx.getDatabase())) {
            this.currentClient.getContext().addStateFlag(2);
            if (oldCtx.getDatabase() != null) {
                this.currentClient.execute(new ChangeDbPacket(oldCtx.getDatabase()), true);
            }
            this.currentClient.getContext().setDatabase(oldCtx.getDatabase());
        }
        if ((oldCtx.getStateFlag() & 0x1) > 0) {
            this.currentClient.setSocketTimeout(oldCli.getSocketTimeout());
        }
        if ((oldCtx.getStateFlag() & 0x4) > 0 && !this.currentClient.getHostAddress().primary && this.currentClient.getContext().getVersion().versionGreaterOrEqual(5, 6, 5)) {
            this.currentClient.execute(new QueryPacket("SET SESSION TRANSACTION READ ONLY"), true);
        }
        if ((oldCtx.getStateFlag() & 0x10) > 0 && !oldCtx.getTransactionIsolationLevel().equals(this.currentClient.getContext().getTransactionIsolationLevel())) {
            String query = "SET SESSION TRANSACTION ISOLATION LEVEL";
            switch (oldCtx.getTransactionIsolationLevel()) {
                case 1: {
                    query += " READ UNCOMMITTED";
                    break;
                }
                case 2: {
                    query += " READ COMMITTED";
                    break;
                }
                case 4: {
                    query += " REPEATABLE READ";
                    break;
                }
                case 8: {
                    query += " SERIALIZABLE";
                    break;
                }
            }
            this.currentClient.getContext().setTransactionIsolationLevel(oldCtx.getTransactionIsolationLevel());
            this.currentClient.execute(new QueryPacket(query), true);
        }
    }
    
    @Override
    public List<Completion> execute(final ClientMessage message, final boolean canRedo) throws SQLException {
        return this.execute(message, null, 0, 0L, 1007, 1003, false, canRedo);
    }
    
    @Override
    public List<Completion> execute(final ClientMessage message, final Statement stmt, final boolean canRedo) throws SQLException {
        return this.execute(message, stmt, 0, 0L, 1007, 1003, false, canRedo);
    }
    
    @Override
    public List<Completion> execute(final ClientMessage message, final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final boolean canRedo) throws SQLException {
        if (this.closed) {
            throw new SQLNonTransientConnectionException("Connection is closed", "08000", 1220);
        }
        try {
            return this.currentClient.execute(message, stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, canRedo);
        }
        catch (final SQLNonTransientConnectionException e) {
            final HostAddress hostAddress = this.currentClient.getHostAddress();
            final Client oldClient = this.reConnect();
            if (message instanceof QueryPacket && ((QueryPacket)message).isCommit()) {
                throw new SQLTransientConnectionException(String.format("Driver has reconnect connection after a communications failure with %s during a COMMIT statement", hostAddress), "25S03");
            }
            this.replayIfPossible(oldClient, canRedo);
            if (message instanceof RedoableWithPrepareClientMessage) {
                ((RedoableWithPrepareClientMessage)message).rePrepare(this.currentClient);
            }
            return this.currentClient.execute(message, stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, canRedo);
        }
    }
    
    @Override
    public List<Completion> executePipeline(final ClientMessage[] messages, final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final boolean canRedo) throws SQLException {
        if (this.closed) {
            throw new SQLNonTransientConnectionException("Connection is closed", "08000", 1220);
        }
        try {
            return this.currentClient.executePipeline(messages, stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, canRedo);
        }
        catch (final SQLException e) {
            if (e instanceof SQLNonTransientConnectionException || (e.getCause() != null && e.getCause() instanceof SQLNonTransientConnectionException)) {
                final Client oldClient = this.reConnect();
                this.replayIfPossible(oldClient, canRedo);
                final Stream<ClientMessage> stream = Arrays.stream(messages);
                final Class<RedoableWithPrepareClientMessage> obj = RedoableWithPrepareClientMessage.class;
                Objects.requireNonNull(obj);
                final Stream<ClientMessage> filter = stream.filter(obj::isInstance);
                final Class<RedoableWithPrepareClientMessage> obj2 = RedoableWithPrepareClientMessage.class;
                Objects.requireNonNull(obj2);
                filter.map((Function<? super ClientMessage, ?>)obj2::cast).forEach(rd -> {
                    try {
                        rd.rePrepare(this.currentClient);
                    }
                    catch (final SQLException ex) {}
                    return;
                });
                return this.currentClient.executePipeline(messages, stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, canRedo);
            }
            throw e;
        }
    }
    
    @Override
    public void readStreamingResults(final List<Completion> completions, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion) throws SQLException {
        if (this.closed) {
            throw new SQLNonTransientConnectionException("Connection is closed", "08000", 1220);
        }
        try {
            this.currentClient.readStreamingResults(completions, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion);
        }
        catch (final SQLNonTransientConnectionException e) {
            try {
                this.reConnect();
            }
            catch (final SQLException e2) {
                throw this.getExceptionFactory().create("Socket error during result streaming", e2.getSQLState(), e2);
            }
            throw this.getExceptionFactory().create("Socket error during result streaming", "HY000", e);
        }
    }
    
    @Override
    public void closePrepare(final Prepare prepare) throws SQLException {
        if (this.closed) {
            throw new SQLNonTransientConnectionException("Connection is closed", "08000", 1220);
        }
        try {
            this.currentClient.closePrepare(prepare);
        }
        catch (final SQLNonTransientConnectionException e) {
            this.reConnect();
        }
    }
    
    @Override
    public void abort(final Executor executor) throws SQLException {
        if (this.closed) {
            throw new SQLNonTransientConnectionException("Connection is closed", "08000", 1220);
        }
        this.currentClient.abort(executor);
    }
    
    @Override
    public void close() throws SQLException {
        this.closed = true;
        if (this.currentClient != null) {
            this.currentClient.close();
        }
    }
    
    @Override
    public void setReadOnly(final boolean readOnly) throws SQLException {
        if (this.closed) {
            throw new SQLNonTransientConnectionException("Connection is closed", "08000", 1220);
        }
    }
    
    @Override
    public int getSocketTimeout() {
        return this.currentClient.getSocketTimeout();
    }
    
    @Override
    public void setSocketTimeout(final int milliseconds) throws SQLException {
        if (this.closed) {
            throw new SQLNonTransientConnectionException("Connection is closed", "08000", 1220);
        }
        try {
            this.currentClient.setSocketTimeout(milliseconds);
        }
        catch (final SQLNonTransientConnectionException e) {
            this.reConnect();
            this.currentClient.setSocketTimeout(milliseconds);
        }
    }
    
    @Override
    public boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public Context getContext() {
        return this.currentClient.getContext();
    }
    
    @Override
    public ExceptionFactory getExceptionFactory() {
        return this.currentClient.getExceptionFactory();
    }
    
    @Override
    public HostAddress getHostAddress() {
        return this.currentClient.getHostAddress();
    }
    
    @Override
    public String getSocketIp() {
        return this.currentClient.getSocketIp();
    }
    
    @Override
    public boolean isPrimary() {
        return true;
    }
    
    @Override
    public void reset() {
        this.currentClient.getContext().resetStateFlag();
        this.currentClient.getContext().resetPrepareCache();
    }
    
    static {
        denyList = new ConcurrentHashMap<HostAddress, Long>();
        logger = Loggers.getLogger(MultiPrimaryClient.class);
    }
}
