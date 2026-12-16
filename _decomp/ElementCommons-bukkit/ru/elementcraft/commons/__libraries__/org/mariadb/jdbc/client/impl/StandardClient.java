// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import java.net.SocketException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.QuitPacket;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result.StreamingResult;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.ClosePreparePacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.ServerPreparedStatement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.PrepareResultPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.MaxAllowedPacketException;
import java.sql.SQLNonTransientConnectionException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.Security;
import java.time.ZoneOffset;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Completion;
import java.util.List;
import java.sql.ResultSet;
import java.util.Collection;
import java.util.Arrays;
import java.util.Collections;
import java.util.ArrayList;
import java.time.DateTimeException;
import java.time.ZoneId;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.QueryPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result.Result;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl.PacketReader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl.PacketWriter;
import java.util.regex.Matcher;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.StringUtils;
import java.security.MessageDigest;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPluginFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl.UnixDomainSocket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.OkPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.AuthenticationPluginLoader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.AuthSwitchPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.NativePasswordPlugin;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon.ClearPasswordPlugin;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.HandshakeResponse;
import java.sql.SQLTimeoutException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.CredentialPlugin;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Credential;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.context.BaseContext;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.context.RedoContext;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ErrorPacket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import javax.net.ssl.SSLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.tls.MariaDbX509EphemeralTrustingManager;
import java.security.NoSuchAlgorithmException;
import java.security.KeyManagementException;
import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.client.SslRequestPacket;
import javax.net.ssl.TrustManager;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.TlsSocketPlugin;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.tls.TlsSocketPluginLoader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.SslMode;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl.CompressInputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl.CompressOutputStream;
import javax.net.ssl.SSLSocket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.InitialHandshakePacket;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedInputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl.ReadAheadBufferedStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.sql.SQLException;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ClientMessage;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPlugin;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableByte;
import java.net.Socket;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Client;

public class StandardClient implements Client, AutoCloseable
{
    private static final Logger logger;
    protected final ExceptionFactory exceptionFactory;
    private static final Pattern REDIRECT_PATTERN;
    private Socket socket;
    private final MutableByte sequence;
    private final MutableByte compressionSequence;
    private final ClosableLock lock;
    private Configuration conf;
    private AuthenticationPlugin authPlugin;
    private HostAddress hostAddress;
    private final boolean disablePipeline;
    protected Context context;
    protected Writer writer;
    private boolean closed;
    private Reader reader;
    private byte[] certFingerprint;
    private Statement streamStmt;
    private ClientMessage streamMsg;
    private int socketTimeout;
    private final Consumer<String> redirectConsumer;
    
    public StandardClient(final Configuration conf, final HostAddress hostAddress, final ClosableLock lock, final boolean skipPostCommands) throws SQLException {
        this.sequence = new MutableByte();
        this.compressionSequence = new MutableByte();
        this.closed = false;
        this.certFingerprint = null;
        this.streamStmt = null;
        this.streamMsg = null;
        this.redirectConsumer = this::redirect;
        this.conf = conf;
        this.lock = lock;
        this.hostAddress = hostAddress;
        this.exceptionFactory = new ExceptionFactory(conf, hostAddress);
        this.disablePipeline = conf.disablePipeline();
        this.socketTimeout = conf.socketTimeout();
        this.socket = ConnectionHelper.connectSocket(conf, hostAddress);
        try {
            this.setupConnection(skipPostCommands);
        }
        catch (final SQLException e) {
            this.handleConnectionError(e);
        }
        catch (final SocketTimeoutException e2) {
            this.handleTimeoutError(e2);
        }
        catch (final IOException e3) {
            this.handleIOError(e3);
        }
    }
    
    private void setupConnection(final boolean skipPostCommands) throws SQLException, IOException {
        OutputStream out = this.socket.getOutputStream();
        InputStream in = this.conf.useReadAheadInput() ? new ReadAheadBufferedStream(this.socket.getInputStream()) : new BufferedInputStream(this.socket.getInputStream(), 16384);
        this.assignStream(out, in, this.conf, null);
        this.configureTimeout();
        final InitialHandshakePacket handshake = this.handleServerHandshake();
        final long clientCapabilities = this.setupClientCapabilities(handshake);
        final SSLSocket sslSocket = this.handleSSLConnection(handshake, clientCapabilities);
        if (sslSocket != null) {
            out = new BufferedOutputStream(sslSocket.getOutputStream(), 16384);
            in = (this.conf.useReadAheadInput() ? new ReadAheadBufferedStream(sslSocket.getInputStream()) : new BufferedInputStream(sslSocket.getInputStream(), 16384));
            this.assignStream(out, in, this.conf, handshake.getThreadId());
        }
        this.handleAuthentication(handshake, clientCapabilities);
        this.setupCompression(in, out, clientCapabilities, handshake.getThreadId());
        if (!skipPostCommands) {
            this.postConnectionQueries();
        }
        this.setSocketTimeout(this.conf.socketTimeout());
    }
    
    private void setupCompression(final InputStream in, final OutputStream out, final long clientCapabilities, final long threadId) {
        if ((clientCapabilities & 0x20L) != 0x0L) {
            this.assignStream(new CompressOutputStream(out, this.compressionSequence), new CompressInputStream(in, this.compressionSequence), this.conf, threadId);
        }
    }
    
    private SSLSocket handleSSLConnection(final InitialHandshakePacket handshake, final long clientCapabilities) throws SQLException, IOException {
        this.updateThreadIds(handshake);
        final Configuration conf = this.context.getConf();
        final SslMode sslMode = this.determineSslMode(conf);
        if (sslMode == SslMode.DISABLE) {
            return null;
        }
        this.validateServerSslCapability();
        this.sendSslRequest(handshake, clientCapabilities);
        final TlsSocketPlugin socketPlugin = TlsSocketPluginLoader.get(conf.tlsSocketType());
        final TrustManager[] trustManagers = socketPlugin.getTrustManager(conf, this.context.getExceptionFactory(), this.hostAddress);
        final SSLSocket sslSocket = this.createSslSocket(conf, socketPlugin, trustManagers);
        this.configureSslSocket(sslSocket, conf);
        this.handleSslHandshake(sslSocket, trustManagers);
        if (this.requiresHostnameVerification(sslMode)) {
            this.verifyHostname(sslSocket, socketPlugin);
        }
        return sslSocket;
    }
    
    private void updateThreadIds(final InitialHandshakePacket handshake) {
        this.reader.setServerThreadId(handshake.getThreadId(), this.hostAddress);
        this.writer.setServerThreadId(handshake.getThreadId(), this.hostAddress);
    }
    
    private SslMode determineSslMode(final Configuration conf) {
        return (this.hostAddress.sslMode == null) ? conf.sslMode() : this.hostAddress.sslMode;
    }
    
    private void validateServerSslCapability() throws SQLException {
        if (!this.context.hasServerCapability(2048L)) {
            throw this.context.getExceptionFactory().create("Trying to connect with ssl, but ssl not enabled in the server", "08000");
        }
    }
    
    private void sendSslRequest(final InitialHandshakePacket handshake, final long clientCapabilities) throws IOException {
        SslRequestPacket.create(clientCapabilities | 0x800L, (byte)handshake.getDefaultCollation()).encode(this.writer, this.context);
    }
    
    private SSLSocket createSslSocket(final Configuration conf, final TlsSocketPlugin socketPlugin, final TrustManager[] trustManagers) throws SQLException, IOException {
        try {
            final SSLContext sslContext = SSLContext.getInstance("TLSv1.2");
            sslContext.init(socketPlugin.getKeyManager(conf, this.context.getExceptionFactory()), trustManagers, null);
            return socketPlugin.createSocket(this.socket, sslContext.getSocketFactory());
        }
        catch (final KeyManagementException e) {
            throw this.context.getExceptionFactory().create("Could not initialize SSL context", "08000", e);
        }
        catch (final NoSuchAlgorithmException e2) {
            throw this.context.getExceptionFactory().create("SSLContext TLS Algorithm not unknown", "08000", e2);
        }
    }
    
    private void configureSslSocket(final SSLSocket sslSocket, final Configuration conf) throws SQLException {
        ConnectionHelper.enabledSslProtocolSuites(sslSocket, conf);
        ConnectionHelper.enabledSslCipherSuites(sslSocket, conf);
        sslSocket.setUseClientMode(true);
    }
    
    private void handleSslHandshake(final SSLSocket sslSocket, final TrustManager[] trustManagers) throws IOException {
        sslSocket.startHandshake();
        if (trustManagers.length > 0 && trustManagers[0] instanceof MariaDbX509EphemeralTrustingManager) {
            this.certFingerprint = ((MariaDbX509EphemeralTrustingManager)trustManagers[0]).getFingerprint();
        }
    }
    
    private boolean requiresHostnameVerification(final SslMode sslMode) {
        return this.certFingerprint == null && sslMode == SslMode.VERIFY_FULL && this.hostAddress.host != null;
    }
    
    private void verifyHostname(final SSLSocket sslSocket, final TlsSocketPlugin socketPlugin) throws SQLException {
        try {
            socketPlugin.verify(this.hostAddress.host, sslSocket.getSession(), this.context.getThreadId());
        }
        catch (final SSLException ex) {
            throw this.context.getExceptionFactory().create("SSL hostname verification failed : " + ex.getMessage() + "\nThis verification can be disabled using the sslMode to VERIFY_CA but won't prevent man-in-the-middle attacks anymore", "08006");
        }
    }
    
    private void configureTimeout() throws SQLException {
        if (this.conf.connectTimeout() > 0) {
            this.setSocketTimeout(this.conf.connectTimeout());
        }
        else if (this.conf.socketTimeout() > 0) {
            this.setSocketTimeout(this.conf.socketTimeout());
        }
    }
    
    private InitialHandshakePacket handleServerHandshake() throws SQLException, IOException {
        final ReadableByteBuf buf = this.reader.readReusablePacket(StandardClient.logger.isTraceEnabled());
        if (buf.getByte() == -1) {
            this.throwHandshakeError(buf);
        }
        return InitialHandshakePacket.decode(buf);
    }
    
    private void throwHandshakeError(final ReadableByteBuf buf) throws SQLException {
        final ErrorPacket errorPacket = new ErrorPacket(buf, null);
        throw this.exceptionFactory.create(errorPacket.getMessage(), errorPacket.getSqlState(), errorPacket.getErrorCode());
    }
    
    private long setupClientCapabilities(final InitialHandshakePacket handshake) {
        this.exceptionFactory.setThreadId(handshake.getThreadId());
        final long capabilities = ConnectionHelper.initializeClientCapabilities(this.conf, handshake.getCapabilities(), this.hostAddress);
        this.initializeContext(handshake, capabilities);
        this.reader.setServerThreadId(handshake.getThreadId(), this.hostAddress);
        this.writer.setServerThreadId(handshake.getThreadId(), this.hostAddress);
        return capabilities;
    }
    
    private void initializeContext(final InitialHandshakePacket handshake, final long clientCapabilities) {
        final PrepareCache cache = this.conf.cachePrepStmts() ? new PrepareCache(this.conf.prepStmtCacheSize(), this) : null;
        this.context = (this.conf.transactionReplay() ? new RedoContext(this.hostAddress, handshake, clientCapabilities, this.conf, this.exceptionFactory, cache) : new BaseContext(this.hostAddress, handshake, clientCapabilities, this.conf, this.exceptionFactory, cache));
    }
    
    private void handleAuthentication(final InitialHandshakePacket handshake, final long clientCapabilities) throws IOException, SQLException {
        final String authType = this.determineAuthType(handshake);
        final Credential credential = ConnectionHelper.loadCredential(this.conf.credentialPlugin(), this.conf, this.hostAddress);
        this.sendHandshakeResponse(handshake, clientCapabilities, credential, authType);
        this.createAuthPlugin(handshake, credential, authType);
        this.writer.flush();
        this.authenticationHandler(credential, this.hostAddress);
    }
    
    private String determineAuthType(final InitialHandshakePacket handshake) {
        String authType = handshake.getAuthenticationPluginType();
        final CredentialPlugin credPlugin = this.conf.credentialPlugin();
        if (credPlugin != null && credPlugin.defaultAuthenticationPluginType() != null) {
            authType = credPlugin.defaultAuthenticationPluginType();
        }
        return authType;
    }
    
    private void handleConnectionError(final SQLException e) throws SQLException {
        this.destroySocket();
        throw e;
    }
    
    private void handleTimeoutError(final SocketTimeoutException e) throws SQLTimeoutException {
        this.destroySocket();
        throw new SQLTimeoutException(String.format("Socket timeout when connecting to %s. %s", this.hostAddress, e.getMessage()), "08000", e);
    }
    
    private void handleIOError(final IOException e) throws SQLException {
        this.destroySocket();
        throw this.exceptionFactory.create(String.format("Could not connect to %s : %s", this.hostAddress, e.getMessage()), "08000", e);
    }
    
    private void sendHandshakeResponse(final InitialHandshakePacket handshake, final long clientCapabilities, final Credential credential, final String authType) throws IOException {
        new HandshakeResponse(credential, authType, this.context.getSeed(), this.conf, this.hostAddress.host, clientCapabilities, (byte)handshake.getDefaultCollation()).encode(this.writer, this.context);
    }
    
    private void createAuthPlugin(final InitialHandshakePacket handshake, final Credential credential, final String authType) {
        this.authPlugin = ("mysql_clear_password".equals(authType) ? new ClearPasswordPlugin(credential.getPassword()) : new NativePasswordPlugin(credential.getPassword(), handshake.getSeed()));
    }
    
    public void authenticationHandler(final Credential credential, final HostAddress hostAddress) throws IOException, SQLException {
        this.writer.permitTrace(true);
        final Configuration conf = this.context.getConf();
        ReadableByteBuf buf = this.reader.readReusablePacket();
        while (true) {
            switch (buf.getByte() & 0xFF) {
                case 254: {
                    final AuthSwitchPacket authSwitchPacket = AuthSwitchPacket.decode(buf);
                    final AuthenticationPluginFactory authPluginFactory = AuthenticationPluginLoader.get(authSwitchPacket.getPlugin(), conf);
                    if (authPluginFactory.requireSsl() && !this.context.hasClientCapability(2048L)) {
                        throw this.context.getExceptionFactory().create("Cannot use authentication plugin " + authPluginFactory.type() + " if SSL is not enabled.", "08000");
                    }
                    this.authPlugin = authPluginFactory.initialize(credential.getPassword(), authSwitchPacket.getSeed(), conf, hostAddress);
                    buf = this.authPlugin.process(this.writer, this.reader, this.context);
                    continue;
                }
                case 255: {
                    final ErrorPacket errorPacket = new ErrorPacket(buf, this.context);
                    throw this.context.getExceptionFactory().create(errorPacket.getMessage(), errorPacket.getSqlState(), errorPacket.getErrorCode());
                }
                case 0: {
                    final OkPacket okPacket = OkPacket.parseWithInfo(buf, this.context);
                    Label_0443: {
                        if (this.certFingerprint != null) {
                            if (this.socket instanceof UnixDomainSocket) {
                                break Label_0443;
                            }
                            if (!this.authPlugin.isMitMProof() || credential.getPassword() == null || credential.getPassword().isEmpty() || !validateFingerPrint(this.authPlugin, okPacket.getInfo(), this.certFingerprint, credential, this.context.getSeed())) {
                                throw this.context.getExceptionFactory().create("Self signed certificates. Either set sslMode=trust, use password with a MitM-Proof authentication plugin or provide server certificate to client", "08000");
                            }
                        }
                        if (this.context.getRedirectUrl() != null && conf.permitRedirect()) {
                            this.redirect(this.context.getRedirectUrl());
                        }
                    }
                    this.writer.permitTrace(true);
                    return;
                }
                default: {
                    throw this.context.getExceptionFactory().create("unexpected data during authentication (header=" + buf.getUnsignedByte(), "08000");
                }
            }
        }
    }
    
    private static boolean validateFingerPrint(final AuthenticationPlugin authPlugin, final byte[] validationHash, final byte[] fingerPrint, final Credential credential, final byte[] seed) {
        if (validationHash.length == 0) {
            return false;
        }
        try {
            assert validationHash[0] == 1;
            final byte[] hash = authPlugin.hash(credential);
            final MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(hash);
            messageDigest.update(seed);
            messageDigest.update(fingerPrint);
            final byte[] digest = messageDigest.digest();
            final String hashHex = StringUtils.byteArrayToHexString(digest);
            final String serverValidationHex = new String(validationHash, 1, validationHash.length - 1, StandardCharsets.US_ASCII);
            return hashHex.equals(serverValidationHex);
        }
        catch (final NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 MessageDigest expected to be not available", e);
        }
    }
    
    public void redirect(final String redirectUrl) {
        if (this.conf.permitRedirect() && redirectUrl != null) {
            if ((this.context.getServerStatus() & 0x1) == 0x0) {
                this.context.setRedirectUrl(null);
                final Matcher matcher = StandardClient.REDIRECT_PATTERN.matcher(redirectUrl);
                if (!matcher.matches()) {
                    StandardClient.logger.error("error parsing redirection string '" + redirectUrl + "'. format must be 'mariadb/mysql://[<user>[:<password>]@]<host>[:<port>]/[<db>[?<opt1>=<value1>[&<opt2>=<value2>]]]'");
                    return;
                }
                try {
                    final String redirectHost = (matcher.group(7) != null) ? URLDecoder.decode(matcher.group(7), "utf8") : matcher.group(6);
                    final int redirectPort = (matcher.group(9) != null) ? Integer.parseInt(matcher.group(9)) : 3306;
                    if (this.getHostAddress() != null && redirectHost.equals(this.getHostAddress().host) && redirectPort == this.getHostAddress().port) {
                        return;
                    }
                    final String redirectUser = matcher.group(3);
                    final String redirectPwd = matcher.group(5);
                    final Configuration.Builder redirectConfBuilder = this.context.getConf().toBuilder().addresses(HostAddress.from(redirectHost, redirectPort, true));
                    if (redirectUser != null) {
                        redirectConfBuilder.user(redirectUser);
                    }
                    if (redirectPwd != null) {
                        redirectConfBuilder.password(redirectPwd);
                    }
                    try {
                        final Configuration redirectConf = redirectConfBuilder.build();
                        final HostAddress redirectHostAddress = redirectConf.addresses().get(0);
                        final StandardClient redirectClient = new StandardClient(redirectConf, redirectHostAddress, this.lock, false);
                        this.close();
                        StandardClient.logger.info("redirecting connection " + this.hostAddress + " to " + redirectUrl);
                        this.closed = false;
                        this.socket = redirectClient.socket;
                        this.conf = redirectConf;
                        this.hostAddress = redirectHostAddress;
                        this.context = redirectClient.context;
                        this.writer = redirectClient.writer;
                        this.reader = redirectClient.reader;
                    }
                    catch (final SQLException e) {
                        StandardClient.logger.error("fail to redirect to '" + redirectUrl + "'");
                    }
                }
                catch (final UnsupportedEncodingException ex) {}
            }
            else {
                this.context.setRedirectUrl(redirectUrl);
            }
        }
        else {
            this.context.setRedirectUrl(null);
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
    
    private void handleTimezone() throws SQLException {
        if (this.conf.connectionTimeZone() == null || "LOCAL".equalsIgnoreCase(this.conf.connectionTimeZone())) {
            this.context.setConnectionTimeZone(TimeZone.getDefault());
        }
        else {
            String zoneId = this.conf.connectionTimeZone();
            if ("SERVER".equalsIgnoreCase(zoneId)) {
                try {
                    final Result res = this.execute(new QueryPacket("SELECT @@time_zone, @@system_time_zone"), true).get(0);
                    res.next();
                    zoneId = res.getString(1);
                    if ("SYSTEM".equals(zoneId)) {
                        zoneId = res.getString(2);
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
                            zoneId = res2.getString(2);
                        }
                    }
                    if ("SYSTEM".equals(zoneId)) {
                        zoneId = systemTimeZone;
                    }
                }
            }
            try {
                this.context.setConnectionTimeZone(TimeZone.getTimeZone(ZoneId.of(zoneId).normalized()));
            }
            catch (final DateTimeException e) {
                try {
                    this.context.setConnectionTimeZone(TimeZone.getTimeZone(ZoneId.of(zoneId, ZoneId.SHORT_IDS).normalized()));
                }
                catch (final DateTimeException e2) {
                    throw new SQLException(String.format("Unknown zoneId %s", zoneId), e);
                }
            }
        }
    }
    
    private void postConnectionQueries() throws SQLException {
        final List<String> commands = new ArrayList<String>();
        final List<String> galeraAllowedStates = (this.conf.galeraAllowedState() == null) ? Collections.emptyList() : Arrays.asList(this.conf.galeraAllowedState().split(","));
        if (this.hostAddress != null && Boolean.TRUE.equals(this.hostAddress.primary) && !galeraAllowedStates.isEmpty()) {
            commands.add("show status like 'wsrep_local_state'");
        }
        this.handleTimezone();
        final String sessionVariableQuery = this.createSessionVariableQuery(this.context);
        if (sessionVariableQuery != null) {
            commands.add(sessionVariableQuery);
        }
        if (this.conf.database() != null && this.conf.createDatabaseIfNotExist() && (this.hostAddress == null || this.hostAddress.primary)) {
            final String escapedDb = this.conf.database().replace("`", "``");
            commands.add(String.format("CREATE DATABASE IF NOT EXISTS `%s`", escapedDb));
            commands.add(String.format("USE `%s`", escapedDb));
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
                if (!this.conf.disconnectOnExpiredPasswords() && (sqlException.getErrorCode() == 1862 || sqlException.getErrorCode() == 1820)) {
                    StandardClient.logger.info("connected in sandbox mode. only password change is permitted");
                    return;
                }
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
    
    public String createSessionVariableQuery(final Context context) {
        final List<String> sessionCommands = new ArrayList<String>();
        this.addAutoCommitCommand(context, sessionCommands);
        this.addTruncationCommand(sessionCommands);
        this.addSessionTrackingCommand(context, sessionCommands);
        this.addTimeZoneCommand(context, sessionCommands);
        this.addTransactionIsolationCommand(context, sessionCommands);
        this.addReadOnlyCommand(context, sessionCommands);
        this.addCharsetCommand(context, sessionCommands);
        this.addCustomSessionVariables(sessionCommands);
        return this.buildFinalQuery(sessionCommands);
    }
    
    private void addAutoCommitCommand(final Context context, final List<String> commands) {
        final boolean canRelyOnConnectionFlag = this.isReliableConnectionFlag(context);
        if (this.isAutoCommitUpdateRequired(context, canRelyOnConnectionFlag)) {
            final boolean autoCommitValue = this.conf.autocommit() == null || this.conf.autocommit();
            commands.add("autocommit=" + (autoCommitValue ? "1" : "0"));
        }
    }
    
    private boolean isReliableConnectionFlag(final Context context) {
        return context.getVersion().isMariaDBServer() && (context.getVersion().versionFixedMajorMinorGreaterOrEqual(10, 4, 33) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(10, 5, 24) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(10, 6, 17) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(10, 11, 7) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(11, 0, 5) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(11, 1, 4) || context.getVersion().versionFixedMajorMinorGreaterOrEqual(11, 2, 3));
    }
    
    private boolean isAutoCommitUpdateRequired(final Context context, final boolean canRelyOnConnectionFlag) {
        return (this.conf.autocommit() == null && (context.getServerStatus() & 0x2) == 0x0) || (this.conf.autocommit() != null && !canRelyOnConnectionFlag) || (this.conf.autocommit() != null && canRelyOnConnectionFlag && (context.getServerStatus() & 0x2) > 0 != this.conf.autocommit());
    }
    
    private void addTruncationCommand(final List<String> commands) {
        if (this.conf.jdbcCompliantTruncation()) {
            commands.add("sql_mode=CONCAT(@@sql_mode,',STRICT_TRANS_TABLES')");
        }
    }
    
    private void addSessionTrackingCommand(final Context context, final List<String> commands) {
        if (!this.isSessionTrackingSupported(context)) {
            return;
        }
        final StringBuilder concatValues = new StringBuilder(",").append(context.canUseTransactionIsolation() ? "transaction_isolation" : "tx_isolation");
        if (this.conf.returnMultiValuesGeneratedIds()) {
            concatValues.append(",auto_increment_increment");
        }
        commands.add("session_track_system_variables = CONCAT(@@global.session_track_system_variables,'" + (Object)concatValues + "')");
    }
    
    private boolean isSessionTrackingSupported(final Context context) {
        return context.hasClientCapability(8388608L) && ((context.getVersion().isMariaDBServer() && context.getVersion().versionGreaterOrEqual(10, 2, 2)) || context.getVersion().versionGreaterOrEqual(5, 7, 0));
    }
    
    private void addTimeZoneCommand(final Context context, final List<String> commands) {
        if (!Boolean.TRUE.equals(this.conf.forceConnectionTimeZoneToSession())) {
            return;
        }
        final TimeZone connectionTz = context.getConnectionTimeZone();
        final ZoneId connectionZoneId = connectionTz.toZoneId();
        if (connectionZoneId.normalized().equals(TimeZone.getDefault().toZoneId())) {
            return;
        }
        if (connectionZoneId.getRules().isFixedOffset()) {
            this.addFixedOffsetTimeZone(connectionZoneId, commands);
        }
        else {
            commands.add("time_zone='" + connectionZoneId.normalized() + "'");
        }
    }
    
    private void addFixedOffsetTimeZone(final ZoneId connectionZoneId, final List<String> commands) {
        final ZoneOffset zoneOffset = connectionZoneId.getRules().getOffset(Instant.now());
        if (zoneOffset.getTotalSeconds() == 0) {
            commands.add("time_zone='+00:00'");
        }
        else {
            commands.add("time_zone='" + zoneOffset.getId() + "'");
        }
    }
    
    private void addTransactionIsolationCommand(final Context context, final List<String> commands) {
        if (this.conf.transactionIsolation() != null) {
            final String isolationVariable = context.canUseTransactionIsolation() ? "transaction_isolation" : "tx_isolation";
            commands.add(String.format("@@session.%s='%s'", isolationVariable, this.conf.transactionIsolation().getValue()));
        }
    }
    
    private void addReadOnlyCommand(final Context context, final List<String> commands) {
        if (this.hostAddress != null && !this.hostAddress.primary && context.getVersion().versionGreaterOrEqual(5, 6, 5)) {
            final String readOnlyVariable = context.canUseTransactionIsolation() ? "transaction_read_only" : "tx_read_only";
            commands.add(String.format("@@session.%s=1", readOnlyVariable));
        }
    }
    
    private void addCharsetCommand(final Context context, final List<String> commands) {
        if (!this.isDefaultCharsetSufficient(context)) {
            final StringBuilder charsetCommand = new StringBuilder("NAMES utf8mb4");
            if (this.conf.connectionCollation() != null) {
                charsetCommand.append(" COLLATE ").append(this.conf.connectionCollation());
            }
            commands.add(charsetCommand.toString());
        }
    }
    
    private boolean isDefaultCharsetSufficient(final Context context) {
        return context.getCharset() != null && "utf8mb4".equals(context.getCharset()) && this.conf.connectionCollation() == null;
    }
    
    private void addCustomSessionVariables(final List<String> commands) {
        if (this.conf.sessionVariables() != null) {
            commands.add(Security.parseSessionVariables(this.conf.sessionVariables()));
        }
    }
    
    private String buildFinalQuery(final List<String> commands) {
        return commands.isEmpty() ? null : ("set " + String.join(",", commands));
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
        catch (final MaxAllowedPacketException maxException) {
            if (maxException.isMustReconnect()) {
                this.destroySocket();
                throw this.exceptionFactory.withSql(message.description()).create("Packet too big for current server max_allowed_packet value", "08000", maxException);
            }
            throw this.exceptionFactory.withSql(message.description()).create("Packet too big for current server max_allowed_packet value", "HZ000", maxException);
        }
        catch (final IOException ioException) {
            this.destroySocket();
            throw this.exceptionFactory.withSql(message.description()).create("Socket error", "08000", ioException);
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
                            ((PrepareResultPacket)result).decrementUse(this, (BasePreparedStatement)stmt);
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
            final Completion completion = message.readPacket(stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, this.reader, this.writer, this.context, this.exceptionFactory, this.lock, traceEnable, message, this.redirectConsumer);
            if (completion instanceof StreamingResult && !((StreamingResult)completion).loaded()) {
                this.streamStmt = stmt;
                this.streamMsg = message;
            }
            return completion;
        }
        catch (final SocketTimeoutException ste) {
            this.destroySocket();
            throw this.exceptionFactory.withSql(message.description()).create("Socket timout error", "08000", ste);
        }
        catch (final IOException ioException) {
            this.destroySocket();
            throw this.exceptionFactory.withSql(message.description()).create("Socket error", "08000", ioException);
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
                try (final StandardClient cli = new StandardClient(this.conf, this.hostAddress, new ClosableLock(), true)) {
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
        REDIRECT_PATTERN = Pattern.compile("(mariadb|mysql):\\/\\/(([^/@:]+)?(:([^/]+))?@)?(([^/:]+)(:([0-9]+))?)(\\/([^?]+)(\\?(.*))?)?$", 34);
    }
}
