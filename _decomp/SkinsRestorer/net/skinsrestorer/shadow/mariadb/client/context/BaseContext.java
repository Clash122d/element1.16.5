// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.context;

import net.skinsrestorer.shadow.mariadb.message.server.InitialHandshakePacket;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.client.PrepareCache;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import java.util.function.Function;
import net.skinsrestorer.shadow.mariadb.client.ServerVersion;
import net.skinsrestorer.shadow.mariadb.client.Context;

public class BaseContext implements Context
{
    private final long serverCapabilities;
    private final long clientCapabilities;
    private final byte[] seed;
    private final ServerVersion version;
    private final boolean eofDeprecated;
    private final boolean skipMeta;
    private final Function<ReadableByteBuf, ColumnDecoder> columnDecoderFunction;
    private final Configuration conf;
    private final ExceptionFactory exceptionFactory;
    private final PrepareCache prepareCache;
    private final HostAddress hostAddress;
    protected int serverStatus;
    private Long autoIncrement;
    private long threadId;
    private String charset;
    private String database;
    private Integer transactionIsolationLevel;
    private int warning;
    private int stateFlag;
    
    public BaseContext(final HostAddress hostAddress, final InitialHandshakePacket handshake, final long clientCapabilities, final Configuration conf, final ExceptionFactory exceptionFactory, final PrepareCache prepareCache) {
        this.stateFlag = 0;
        this.hostAddress = hostAddress;
        this.threadId = handshake.getThreadId();
        this.seed = handshake.getSeed();
        this.serverCapabilities = handshake.getCapabilities();
        this.serverStatus = handshake.getServerStatus();
        this.version = handshake.getVersion();
        this.clientCapabilities = clientCapabilities;
        this.eofDeprecated = this.hasClientCapability(16777216L);
        this.skipMeta = this.hasClientCapability(68719476736L);
        this.columnDecoderFunction = (this.hasClientCapability(34359738368L) ? ColumnDecoder::decode : ColumnDecoder::decodeStd);
        this.conf = conf;
        this.database = conf.database();
        this.exceptionFactory = exceptionFactory;
        this.prepareCache = prepareCache;
    }
    
    @Override
    public long getThreadId() {
        return this.threadId;
    }
    
    @Override
    public void setThreadId(final long connectionId) {
        this.threadId = connectionId;
    }
    
    @Override
    public byte[] getSeed() {
        return this.seed;
    }
    
    @Override
    public boolean hasServerCapability(final long flag) {
        return (this.serverCapabilities & flag) > 0L;
    }
    
    @Override
    public boolean hasClientCapability(final long flag) {
        return (this.clientCapabilities & flag) > 0L;
    }
    
    @Override
    public boolean permitPipeline() {
        return !this.conf.disablePipeline() && (this.clientCapabilities & 0x400000000L) > 0L;
    }
    
    @Override
    public int getServerStatus() {
        return this.serverStatus;
    }
    
    @Override
    public void setServerStatus(final int serverStatus) {
        this.serverStatus = serverStatus;
    }
    
    @Override
    public String getDatabase() {
        return this.database;
    }
    
    @Override
    public void setDatabase(final String database) {
        this.database = database;
    }
    
    @Override
    public ServerVersion getVersion() {
        return this.version;
    }
    
    @Override
    public boolean isEofDeprecated() {
        return this.eofDeprecated;
    }
    
    @Override
    public Function<ReadableByteBuf, ColumnDecoder> getColumnDecoderFunction() {
        return this.columnDecoderFunction;
    }
    
    @Override
    public boolean canSkipMeta() {
        return this.skipMeta;
    }
    
    @Override
    public int getWarning() {
        return this.warning;
    }
    
    @Override
    public void setWarning(final int warning) {
        this.warning = warning;
    }
    
    @Override
    public ExceptionFactory getExceptionFactory() {
        return this.exceptionFactory;
    }
    
    @Override
    public Configuration getConf() {
        return this.conf;
    }
    
    @Override
    public Integer getTransactionIsolationLevel() {
        return this.transactionIsolationLevel;
    }
    
    @Override
    public void setTransactionIsolationLevel(final int transactionIsolationLevel) {
        this.transactionIsolationLevel = transactionIsolationLevel;
    }
    
    @Override
    public PrepareCache getPrepareCache() {
        return this.prepareCache;
    }
    
    @Override
    public void resetPrepareCache() {
        if (this.prepareCache != null) {
            this.prepareCache.reset();
        }
    }
    
    @Override
    public int getStateFlag() {
        return this.stateFlag;
    }
    
    @Override
    public void resetStateFlag() {
        this.stateFlag = 0;
    }
    
    @Override
    public void addStateFlag(final int state) {
        this.stateFlag |= state;
    }
    
    @Override
    public void setTreadsConnected(final long threadsConnected) {
        if (this.hostAddress != null) {
            this.hostAddress.setThreadsConnected(threadsConnected);
        }
    }
    
    @Override
    public Long getAutoIncrement() {
        return this.autoIncrement;
    }
    
    @Override
    public void setAutoIncrement(final long autoIncrement) {
        this.autoIncrement = autoIncrement;
    }
    
    @Override
    public String getCharset() {
        return this.charset;
    }
    
    @Override
    public void setCharset(final String charset) {
        this.charset = charset;
    }
}
