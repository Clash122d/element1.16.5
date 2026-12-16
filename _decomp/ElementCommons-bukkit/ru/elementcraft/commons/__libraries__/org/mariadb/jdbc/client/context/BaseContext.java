// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.context;

import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.InitialHandshakePacket;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.PrepareCache;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ServerVersion;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;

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
    private final boolean canUseTransactionIsolation;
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
    private String redirectUrl;
    private TimeZone connectionTimeZone;
    
    public BaseContext(final HostAddress hostAddress, final InitialHandshakePacket handshake, final long clientCapabilities, final Configuration conf, final ExceptionFactory exceptionFactory, final PrepareCache prepareCache) {
        this.stateFlag = 0;
        this.redirectUrl = null;
        this.connectionTimeZone = null;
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
        this.canUseTransactionIsolation = ((this.version.isMariaDBServer() && this.version.versionGreaterOrEqual(11, 1, 1)) || (!this.version.isMariaDBServer() && ((this.version.getMajorVersion() >= 8 && this.version.versionGreaterOrEqual(8, 0, 3)) || (this.version.getMajorVersion() < 8 && this.version.versionGreaterOrEqual(5, 7, 20)))));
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
    public void setTransactionIsolationLevel(final Integer transactionIsolationLevel) {
        this.transactionIsolationLevel = transactionIsolationLevel;
    }
    
    @Override
    public Prepare getPrepareCacheCmd(final String sql, final BasePreparedStatement preparedStatement) {
        return this.prepareCache.get(this.database + "|" + sql, preparedStatement);
    }
    
    @Override
    public Prepare putPrepareCacheCmd(final String sql, final Prepare result, final BasePreparedStatement preparedStatement) {
        return this.prepareCache.put(this.database + "|" + sql, result, preparedStatement);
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
    
    @Override
    public String getRedirectUrl() {
        return this.redirectUrl;
    }
    
    @Override
    public boolean canUseTransactionIsolation() {
        return this.canUseTransactionIsolation;
    }
    
    @Override
    public void setRedirectUrl(final String redirectUrl) {
        this.redirectUrl = redirectUrl;
    }
    
    @Override
    public TimeZone getConnectionTimeZone() {
        return this.connectionTimeZone;
    }
    
    @Override
    public void setConnectionTimeZone(final TimeZone connectionTimeZone) {
        this.connectionTimeZone = connectionTimeZone;
    }
    
    @Override
    public Calendar getDefaultCalendar() {
        return this.conf.preserveInstants() ? Calendar.getInstance(this.connectionTimeZone) : Calendar.getInstance();
    }
}
