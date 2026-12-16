// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.impl;

import net.skinsrestorer.shadow.mariadb.util.log.Loggers;
import java.net.SocketException;
import net.skinsrestorer.shadow.mariadb.message.client.QuitPacket;
import java.util.concurrent.Executor;
import java.net.SocketTimeoutException;
import net.skinsrestorer.shadow.mariadb.client.result.StreamingResult;
import net.skinsrestorer.shadow.mariadb.message.client.ClosePreparePacket;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import java.util.Iterator;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;
import net.skinsrestorer.shadow.mariadb.message.server.PrepareResultPacket;
import net.skinsrestorer.shadow.mariadb.export.MaxAllowedPacketException;
import java.sql.SQLNonTransientConnectionException;
import java.time.ZoneOffset;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.time.Instant;
import java.time.DateTimeException;
import java.time.ZoneId;
import java.util.TimeZone;
import net.skinsrestorer.shadow.mariadb.util.Security;
import net.skinsrestorer.shadow.mariadb.client.Completion;
import java.util.List;
import java.sql.ResultSet;
import java.util.Collection;
import java.util.Arrays;
import java.util.Collections;
import java.util.ArrayList;
import net.skinsrestorer.shadow.mariadb.message.client.QueryPacket;
import net.skinsrestorer.shadow.mariadb.client.result.Result;
import net.skinsrestorer.shadow.mariadb.client.socket.impl.PacketReader;
import net.skinsrestorer.shadow.mariadb.client.socket.impl.PacketWriter;
import net.skinsrestorer.shadow.mariadb.plugin.Credential;
import net.skinsrestorer.shadow.mariadb.plugin.CredentialPlugin;
import javax.net.ssl.SSLSocket;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import java.sql.SQLException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import net.skinsrestorer.shadow.mariadb.client.socket.impl.CompressInputStream;
import net.skinsrestorer.shadow.mariadb.client.socket.impl.CompressOutputStream;
import net.skinsrestorer.shadow.mariadb.message.client.HandshakeResponse;
import java.io.BufferedOutputStream;
import net.skinsrestorer.shadow.mariadb.client.context.BaseContext;
import net.skinsrestorer.shadow.mariadb.client.PrepareCache;
import net.skinsrestorer.shadow.mariadb.client.context.RedoContext;
import net.skinsrestorer.shadow.mariadb.message.server.InitialHandshakePacket;
import net.skinsrestorer.shadow.mariadb.message.server.ErrorPacket;
import java.io.BufferedInputStream;
import net.skinsrestorer.shadow.mariadb.client.socket.impl.ReadAheadBufferedStream;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;
import net.skinsrestorer.shadow.mariadb.Statement;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.Configuration;
import java.util.concurrent.locks.ReentrantLock;
import net.skinsrestorer.shadow.mariadb.client.util.MutableByte;
import java.net.Socket;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import net.skinsrestorer.shadow.mariadb.util.log.Logger;
import net.skinsrestorer.shadow.mariadb.client.Client;

public class StandardClient implements Client, AutoCloseable
{
    private static final Logger logger;
    protected final ExceptionFactory exceptionFactory;
    private final Socket socket;
    private final MutableByte sequence;
    private final MutableByte compressionSequence;
    private final ReentrantLock lock;
    private final Configuration conf;
    private final HostAddress hostAddress;
    private final boolean disablePipeline;
    protected Context context;
    protected Writer writer;
    private boolean closed;
    private Reader reader;
    private Statement streamStmt;
    private ClientMessage streamMsg;
    private int socketTimeout;
    
    public StandardClient(final Configuration conf, final HostAddress hostAddress, final ReentrantLock lock, final boolean skipPostCommands) throws SQLException {
        this.sequence = new MutableByte();
        this.compressionSequence = new MutableByte();
        this.closed = false;
        this.streamStmt = null;
        this.streamMsg = null;
        this.conf = conf;
        this.lock = lock;
        this.hostAddress = hostAddress;
        this.exceptionFactory = new ExceptionFactory(conf, hostAddress);
        this.disablePipeline = conf.disablePipeline();
        final String host = (hostAddress != null) ? hostAddress.host : null;
        this.socketTimeout = conf.socketTimeout();
        this.socket = ConnectionHelper.connectSocket(conf, hostAddress);
        try {
            OutputStream out = this.socket.getOutputStream();
            InputStream in = conf.useReadAheadInput() ? new ReadAheadBufferedStream(this.socket.getInputStream()) : new BufferedInputStream(this.socket.getInputStream(), 16384);
            this.assignStream(out, in, conf, null);
            if (conf.connectTimeout() > 0) {
                this.setSocketTimeout(conf.connectTimeout());
            }
            else if (conf.socketTimeout() > 0) {
                this.setSocketTimeout(conf.socketTimeout());
            }
            final ReadableByteBuf buf = this.reader.readReusablePacket(StandardClient.logger.isTraceEnabled());
            if (buf.getByte() == -1) {
                final ErrorPacket errorPacket = new ErrorPacket(buf, null);
                throw this.exceptionFactory.create(errorPacket.getMessage(), errorPacket.getSqlState(), errorPacket.getErrorCode());
            }
            final InitialHandshakePacket handshake = InitialHandshakePacket.decode(buf);
            this.exceptionFactory.setThreadId(handshake.getThreadId());
            final long clientCapabilities = ConnectionHelper.initializeClientCapabilities(conf, handshake.getCapabilities(), hostAddress);
            Context context;
            if (conf.transactionReplay()) {
                final InitialHandshakePacket handshake2;
                final long clientCapabilities2;
                final ExceptionFactory exceptionFactory;
                final net.skinsrestorer.shadow.mariadb.client.impl.PrepareCache prepareCache;
                context = new RedoContext(hostAddress, handshake2, clientCapabilities2, conf, exceptionFactory, prepareCache);
                handshake2 = handshake;
                clientCapabilities2 = clientCapabilities;
                exceptionFactory = this.exceptionFactory;
                prepareCache = new net.skinsrestorer.shadow.mariadb.client.impl.PrepareCache(conf.prepStmtCacheSize(), this);
            }
            else {
                final BaseContext baseContext;
                context = baseContext;
                baseContext = new BaseContext(hostAddress, handshake, clientCapabilities, conf, this.exceptionFactory, conf.cachePrepStmts() ? new net.skinsrestorer.shadow.mariadb.client.impl.PrepareCache(conf.prepStmtCacheSize(), this) : null);
            }
            this.context = context;
            this.reader.setServerThreadId(handshake.getThreadId(), hostAddress);
            this.writer.setServerThreadId(handshake.getThreadId(), hostAddress);
            final SSLSocket sslSocket = ConnectionHelper.sslWrapper(hostAddress, this.socket, clientCapabilities, (byte)handshake.getDefaultCollation(), this.context, this.writer);
            if (sslSocket != null) {
                out = new BufferedOutputStream(sslSocket.getOutputStream(), 16384);
                in = (conf.useReadAheadInput() ? new ReadAheadBufferedStream(sslSocket.getInputStream()) : new BufferedInputStream(sslSocket.getInputStream(), 16384));
                this.assignStream(out, in, conf, handshake.getThreadId());
            }
            String authenticationPluginType = handshake.getAuthenticationPluginType();
            final CredentialPlugin credentialPlugin = conf.credentialPlugin();
            if (credentialPlugin != null && credentialPlugin.defaultAuthenticationPluginType() != null) {
                authenticationPluginType = credentialPlugin.defaultAuthenticationPluginType();
            }
            final Credential credential = ConnectionHelper.loadCredential(credentialPlugin, conf, hostAddress);
            new HandshakeResponse(credential, authenticationPluginType, this.context.getSeed(), conf, host, clientCapabilities, (byte)handshake.getDefaultCollation()).encode(this.writer, this.context);
            this.writer.flush();
            ConnectionHelper.authenticationHandler(credential, this.writer, this.reader, this.context);
            if ((clientCapabilities & 0x20L) != 0x0L) {
                this.assignStream(new CompressOutputStream(out, this.compressionSequence), new CompressInputStream(in, this.compressionSequence), conf, handshake.getThreadId());
            }
            if (!skipPostCommands) {
                this.postConnectionQueries();
            }
            this.setSocketTimeout(conf.socketTimeout());
        }
        catch (final IOException ioException) {
            this.destroySocket();
            String errorMsg = String.format("Could not connect to %s:%s : %s", host, this.socket.getPort(), ioException.getMessage());
            if (host == null) {
                errorMsg = String.format("Could not connect to socket : %s", ioException.getMessage());
            }
            throw this.exceptionFactory.create(errorMsg, "08000", ioException);
        }
        catch (final SQLException sqlException) {
            this.destroySocket();
            throw sqlException;
        }
    }
    
    private void assignStream(final OutputStream out, final InputStream in, final Configuration conf, final Long threadId) {
        (this.writer = new PacketWriter(out, conf.maxQuerySizeToLog(), conf.maxAllowedPacket(), this.sequence, this.compressionSequence)).setServerThreadId(threadId, this.hostAddress);
        (this.reader = new PacketReader(in, conf, this.sequence)).setServerThreadId(threadId, this.hostAddress);
    }
    
    protected void destroySocket() {
        this.closed = true;
        try {
            this.reader.close();
        }
        catch (final IOException ex) {}
        try {
            this.writer.close();
        }
        catch (final IOException ex2) {}
        try {
            this.socket.close();
        }
        catch (final IOException ex3) {}
    }
    
    private String handleTimezone() throws SQLException {
        if (!"disable".equalsIgnoreCase(this.conf.timezone())) {
            String timeZone = null;
            try {
                final Result res = this.execute(new QueryPacket("SELECT @@time_zone, @@system_time_zone"), true).get(0);
                res.next();
                timeZone = res.getString(1);
                if ("SYSTEM".equals(timeZone)) {
                    timeZone = res.getString(2);
                }
            }
            catch (final SQLException sqle) {
                final Result res2 = this.execute(new QueryPacket("SHOW VARIABLES WHERE Variable_name in ('system_time_zone','time_zone')"), true).get(0);
                String systemTimeZone = null;
                while (res2.next()) {
                    if ("system_time_zone".equals(res2.getString(1))) {
                        systemTimeZone = res2.getString(2);
                    }
                    else {
                        timeZone = res2.getString(2);
                    }
                }
                if ("SYSTEM".equals(timeZone)) {
                    timeZone = systemTimeZone;
                }
            }
            return timeZone;
        }
        return null;
    }
    
    private void postConnectionQueries() throws SQLException {
        final List<String> commands = new ArrayList<String>();
        final List<String> galeraAllowedStates = (this.conf.galeraAllowedState() == null) ? Collections.emptyList() : Arrays.asList(this.conf.galeraAllowedState().split(","));
        if (this.hostAddress != null && Boolean.TRUE.equals(this.hostAddress.primary) && !galeraAllowedStates.isEmpty()) {
            commands.add("show status like 'wsrep_local_state'");
        }
        final String serverTz = (this.conf.timezone() != null) ? this.handleTimezone() : null;
        final String sessionVariableQuery = this.createSessionVariableQuery(serverTz, this.context);
        if (sessionVariableQuery != null) {
            commands.add(sessionVariableQuery);
        }
        if (this.hostAddress != null && !this.hostAddress.primary && this.context.getVersion().versionGreaterOrEqual(5, 6, 5)) {
            commands.add("SET SESSION TRANSACTION READ ONLY");
        }
        if (this.conf.database() != null && this.conf.createDatabaseIfNotExist() && (this.hostAddress == null || this.hostAddress.primary)) {
            final String escapedDb = this.conf.database().replace("`", "``");
            commands.add(String.format("CREATE DATABASE IF NOT EXISTS `%s`", escapedDb));
            commands.add(String.format("USE `%s`", escapedDb));
        }
        if (this.context.getCharset() == null || !"utf8mb4".equals(this.context.getCharset())) {
            commands.add("SET NAMES utf8mb4");
        }
        if (this.conf.initSql() != null) {
            commands.add(this.conf.initSql());
        }
        if (this.conf.nonMappedOptions().containsKey("initSql")) {
            final String[] initialCommands = this.conf.nonMappedOptions().get("initSql").toString().split(";");
            Collections.addAll(commands, initialCommands);
        }
        if (!commands.isEmpty()) {
            try {
                final ClientMessage[] msgs = new ClientMessage[commands.size()];
                for (int i = 0; i < commands.size(); ++i) {
                    msgs[i] = new QueryPacket(commands.get(i));
                }
                final List<Completion> res = this.executePipeline(msgs, null, 0, 0L, 1007, 1003, false, true);
                if (this.hostAddress != null && Boolean.TRUE.equals(this.hostAddress.primary) && !galeraAllowedStates.isEmpty()) {
                    final ResultSet rs = (ResultSet)res.get(0);
                    if (!rs.next()) {
                        throw this.exceptionFactory.create("fail to validate Galera state (unknown 'wsrep_local_state' state)");
                    }
                    if (!galeraAllowedStates.contains(rs.getString(2))) {
                        throw this.exceptionFactory.create(String.format("fail to validate Galera state (State is %s)", rs.getString(2)));
                    }
                    res.remove(0);
                }
            }
            catch (final SQLException sqlException) {
                if (this.conf.timezone() != null && !"disable".equalsIgnoreCase(this.conf.timezone())) {
                    throw this.exceptionFactory.create(String.format("Setting configured timezone '%s' fail on server.\nLook at https://mariadb.com/kb/en/mysql_tzinfo_to_sql/ to load tz data on server, or set timezone=disable to disable setting client timezone.", this.conf.timezone()), "HY000", sqlException);
                }
                throw this.exceptionFactory.create("Initialization command fail", "08000", sqlException);
            }
            if (this.conf.returnMultiValuesGeneratedIds()) {
                final ClientMessage query = new QueryPacket("SELECT @@auto_increment_increment");
                final List<Completion> res2 = this.execute(query, true);
                final ResultSet rs = (ResultSet)res2.get(0);
                if (rs.next()) {
                    this.context.setAutoIncrement(rs.getLong(1));
                }
            }
        }
    }
    
    public String createSessionVariableQuery(final String serverTz, final Context context) {
        final List<String> sessionCommands = new ArrayList<String>();
        final boolean canRelyOnConnectionFlag = context.getVersion().isMariaDBServer() && (context.getVersion().versionFixedMajorMinorGreaterOrEqual(10, 4, 33) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(10, 5, 24) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(10, 6, 17) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(10, 11, 7) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(11, 0, 5) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(11, 1, 4) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(11, 2, 3));
        if ((this.conf.autocommit() == null && (context.getServerStatus() & 0x2) == 0x0) || (this.conf.autocommit() != null && !canRelyOnConnectionFlag) || (this.conf.autocommit() != null && canRelyOnConnectionFlag && (context.getServerStatus() & 0x2) > 0 != this.conf.autocommit())) {
            sessionCommands.add("autocommit=" + ((this.conf.autocommit() == null || this.conf.autocommit()) ? "1" : "0"));
        }
        if (this.conf.returnMultiValuesGeneratedIds() && ((context.getVersion().isMariaDBServer() && context.getVersion().versionGreaterOrEqual(10, 2, 2)) || context.getVersion().versionGreaterOrEqual(5, 7, 0))) {
            sessionCommands.add("session_track_system_variables = CONCAT(@@global.session_track_system_variables,',auto_increment_increment')");
        }
        if (this.conf.sessionVariables() != null) {
            sessionCommands.add(Security.parseSessionVariables(this.conf.sessionVariables()));
        }
        if (this.conf.timezone() != null && !"disable".equalsIgnoreCase(this.conf.timezone())) {
            boolean mustSetTimezone = true;
            final TimeZone connectionTz = "auto".equalsIgnoreCase(this.conf.timezone()) ? TimeZone.getDefault() : TimeZone.getTimeZone(ZoneId.of(this.conf.timezone()).normalized());
            final ZoneId clientZoneId = connectionTz.toZoneId();
            try {
                final ZoneId serverZoneId = ZoneId.of(serverTz);
                if (serverZoneId.normalized().equals(clientZoneId) || ZoneId.of(serverTz, ZoneId.SHORT_IDS).equals(clientZoneId)) {
                    mustSetTimezone = false;
                }
            }
            catch (final DateTimeException ex) {}
            if (mustSetTimezone) {
                if (clientZoneId.getRules().isFixedOffset()) {
                    final ZoneOffset zoneOffset = clientZoneId.getRules().getOffset(Instant.now());
                    if (zoneOffset.getTotalSeconds() == 0) {
                        sessionCommands.add("time_zone='+00:00'");
                    }
                    else {
                        sessionCommands.add("time_zone='" + zoneOffset.getId() + "'");
                    }
                }
                else {
                    sessionCommands.add("time_zone='" + clientZoneId.normalized() + "'");
                }
            }
        }
        if (this.conf.transactionIsolation() != null) {
            final int major = context.getVersion().getMajorVersion();
            if (!context.getVersion().isMariaDBServer() && ((major >= 8 && context.getVersion().versionGreaterOrEqual(8, 0, 3)) || (major < 8 && context.getVersion().versionGreaterOrEqual(5, 7, 20)))) {
                sessionCommands.add("@@session.transaction_isolation='" + this.conf.transactionIsolation().getValue() + "'");
            }
            else {
                sessionCommands.add("@@session.tx_isolation='" + this.conf.transactionIsolation().getValue() + "'");
            }
        }
        if (!sessionCommands.isEmpty()) {
            return "set " + sessionCommands.stream().collect((Collector<? super Object, ?, String>)Collectors.joining(","));
        }
        return null;
    }
    
    @Override
    public void setReadOnly(final boolean readOnly) throws SQLException {
        if (this.closed) {
            throw new SQLNonTransientConnectionException("Connection is closed", "08000", 1220);
        }
    }
    
    public int sendQuery(final ClientMessage message) throws SQLException {
        this.checkNotClosed();
        try {
            if (StandardClient.logger.isDebugEnabled() && message.description() != null) {
                StandardClient.logger.debug("execute query: {}", message.description());
            }
            return message.encode(this.writer, this.context);
        }
        catch (final IOException ioException) {
            if (!(ioException instanceof MaxAllowedPacketException)) {
                this.destroySocket();
                throw this.exceptionFactory.withSql(message.description()).create("Socket error", "08000", ioException);
            }
            if (((MaxAllowedPacketException)ioException).isMustReconnect()) {
                this.destroySocket();
                throw this.exceptionFactory.withSql(message.description()).create("Packet too big for current server max_allowed_packet value", "08000", ioException);
            }
            throw this.exceptionFactory.withSql(message.description()).create("Packet too big for current server max_allowed_packet value", "HZ000", ioException);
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
    public List<Completion> executePipeline(final ClientMessage[] messages, final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final boolean canRedo) throws SQLException {
        final List<Completion> results = new ArrayList<Completion>();
        int perMsgCounter = 0;
        int readCounter = 0;
        final int[] responseMsg = new int[messages.length];
        try {
            if (this.disablePipeline) {
                for (readCounter = 0; readCounter < messages.length; ++readCounter) {
                    results.addAll(this.execute(messages[readCounter], stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, canRedo));
                }
            }
            else {
                for (int i = 0; i < messages.length; ++i) {
                    responseMsg[i] = this.sendQuery(messages[i]);
                }
                while (readCounter < messages.length) {
                    ++readCounter;
                    for (perMsgCounter = 0; perMsgCounter < responseMsg[readCounter - 1]; ++perMsgCounter) {
                        results.addAll(this.readResponse(stmt, messages[readCounter - 1], fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion));
                    }
                }
            }
            return results;
        }
        catch (final SQLException sqlException) {
            if (!this.closed) {
                results.add(null);
                ++perMsgCounter;
                while (perMsgCounter < responseMsg[readCounter - 1]) {
                    try {
                        results.addAll(this.readResponse(stmt, messages[readCounter - 1], fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion));
                    }
                    catch (final SQLException ex) {}
                    ++perMsgCounter;
                }
                for (int j = readCounter; j < messages.length; ++j) {
                    for (int k = 0; k < responseMsg[j]; ++k) {
                        try {
                            results.addAll(this.readResponse(stmt, messages[j], fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion));
                        }
                        catch (final SQLException e) {
                            results.add(null);
                        }
                    }
                }
                for (final Completion result : results) {
                    if (result instanceof PrepareResultPacket && stmt instanceof ServerPreparedStatement) {
                        try {
                            ((PrepareResultPacket)result).decrementUse(this, (ServerPreparedStatement)stmt);
                        }
                        catch (final SQLException ex2) {}
                    }
                }
            }
            int batchUpdateLength = 0;
            for (final ClientMessage message : messages) {
                batchUpdateLength += message.batchUpdateLength();
            }
            throw this.exceptionFactory.createBatchUpdate(results, batchUpdateLength, responseMsg, sqlException);
        }
    }
    
    @Override
    public List<Completion> execute(final ClientMessage message, final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final boolean canRedo) throws SQLException {
        int nbResp = this.sendQuery(message);
        if (nbResp == 1) {
            return this.readResponse(stmt, message, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion);
        }
        if (this.streamStmt != null) {
            this.streamStmt.fetchRemaining();
            this.streamStmt = null;
        }
        final List<Completion> completions = new ArrayList<Completion>();
        try {
            while (nbResp-- > 0) {
                this.readResults(stmt, message, completions, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion);
            }
            return completions;
        }
        catch (final SQLException e) {
            while (nbResp-- > 0) {
                try {
                    this.readResults(stmt, message, completions, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion);
                }
                catch (final SQLException ex) {}
            }
            throw e;
        }
    }
    
    public List<Completion> readResponse(final Statement stmt, final ClientMessage message, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion) throws SQLException {
        this.checkNotClosed();
        if (this.streamStmt != null) {
            this.streamStmt.fetchRemaining();
            this.streamStmt = null;
        }
        final List<Completion> completions = new ArrayList<Completion>();
        this.readResults(stmt, message, completions, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion);
        return completions;
    }
    
    public void readResponse(final ClientMessage message) throws SQLException {
        this.checkNotClosed();
        if (this.streamStmt != null) {
            this.streamStmt.fetchRemaining();
            this.streamStmt = null;
        }
        final List<Completion> completions = new ArrayList<Completion>();
        this.readResults(null, message, completions, 0, 0L, 1007, 1003, false);
    }
    
    @Override
    public void closePrepare(final Prepare prepare) throws SQLException {
        this.checkNotClosed();
        try {
            new ClosePreparePacket(prepare.getStatementId()).encode(this.writer, this.context);
        }
        catch (final IOException ioException) {
            this.destroySocket();
            throw this.exceptionFactory.create("Socket error during post connection queries: " + ioException.getMessage(), "08000", ioException);
        }
    }
    
    @Override
    public void readStreamingResults(final List<Completion> completions, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion) throws SQLException {
        if (this.streamStmt != null) {
            this.readResults(this.streamStmt, this.streamMsg, completions, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion);
        }
    }
    
    private void readResults(final Statement stmt, final ClientMessage message, final List<Completion> completions, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion) throws SQLException {
        completions.add(this.readPacket(stmt, message, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion));
        while ((this.context.getServerStatus() & 0x8) > 0) {
            completions.add(this.readPacket(stmt, message, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion));
        }
    }
    
    public Completion readPacket(final ClientMessage message) throws SQLException {
        return this.readPacket(null, message, 0, 0L, 1007, 1003, false);
    }
    
    public Completion readPacket(final Statement stmt, final ClientMessage message, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion) throws SQLException {
        try {
            final boolean traceEnable = StandardClient.logger.isTraceEnabled();
            final Completion completion = message.readPacket(stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, this.reader, this.writer, this.context, this.exceptionFactory, this.lock, traceEnable, message);
            if (completion instanceof StreamingResult && !((StreamingResult)completion).loaded()) {
                this.streamStmt = stmt;
                this.streamMsg = message;
            }
            return completion;
        }
        catch (final IOException ioException) {
            this.destroySocket();
            throw this.exceptionFactory.withSql(message.description()).create((ioException instanceof SocketTimeoutException) ? "Socket timout error" : "Socket error", "08000", ioException);
        }
    }
    
    protected void checkNotClosed() throws SQLException {
        if (this.closed) {
            throw this.exceptionFactory.create("Connection is closed", "08000", 1220);
        }
    }
    
    private void closeSocket() {
        try {
            try {
                final long maxCurrentMillis = System.currentTimeMillis() + 10L;
                this.socket.shutdownOutput();
                this.socket.setSoTimeout(3);
                final InputStream is = this.socket.getInputStream();
                while (is.read() != -1 && System.currentTimeMillis() < maxCurrentMillis) {}
            }
            catch (final Throwable t) {}
            this.writer.close();
            this.reader.close();
        }
        catch (final IOException ex) {}
        finally {
            try {
                this.socket.close();
            }
            catch (final IOException ex2) {}
        }
    }
    
    @Override
    public boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public Context getContext() {
        return this.context;
    }
    
    @Override
    public void abort(final Executor executor) throws SQLException {
        if (executor == null) {
            throw this.exceptionFactory.create("Cannot abort the connection: null executor passed");
        }
        final boolean lockStatus = this.lock.tryLock();
        if (!this.closed) {
            this.closed = true;
            StandardClient.logger.debug("aborting connection {}", this.context.getThreadId());
            if (!lockStatus) {
                try (final StandardClient cli = new StandardClient(this.conf, this.hostAddress, new ReentrantLock(), true)) {
                    cli.execute(new QueryPacket("KILL " + this.context.getThreadId()), false);
                }
                catch (final SQLException ex) {}
            }
            else {
                try {
                    QuitPacket.INSTANCE.encode(this.writer, this.context);
                }
                catch (final IOException ex2) {}
            }
            if (this.streamStmt != null) {
                this.streamStmt.abort();
            }
            this.closeSocket();
        }
        if (lockStatus) {
            this.lock.unlock();
        }
    }
    
    @Override
    public int getSocketTimeout() {
        return this.socketTimeout;
    }
    
    @Override
    public void setSocketTimeout(final int milliseconds) throws SQLException {
        try {
            this.socketTimeout = milliseconds;
            this.socket.setSoTimeout(milliseconds);
        }
        catch (final SocketException se) {
            throw this.exceptionFactory.create("Cannot set the network timeout", "42000", se);
        }
    }
    
    @Override
    public void close() {
        final boolean locked = this.lock.tryLock();
        if (!this.closed) {
            this.closed = true;
            try {
                QuitPacket.INSTANCE.encode(this.writer, this.context);
            }
            catch (final IOException ex) {}
            this.closeSocket();
        }
        if (locked) {
            this.lock.unlock();
        }
    }
    
    @Override
    public String getSocketIp() {
        return (this.socket.getInetAddress() == null) ? null : this.socket.getInetAddress().getHostAddress();
    }
    
    @Override
    public boolean isPrimary() {
        return this.hostAddress.primary;
    }
    
    @Override
    public ExceptionFactory getExceptionFactory() {
        return this.exceptionFactory;
    }
    
    @Override
    public HostAddress getHostAddress() {
        return this.hostAddress;
    }
    
    @Override
    public void reset() {
        this.context.resetStateFlag();
        this.context.resetPrepareCache();
    }
    
    static {
        logger = Loggers.getLogger(StandardClient.class);
    }
}
