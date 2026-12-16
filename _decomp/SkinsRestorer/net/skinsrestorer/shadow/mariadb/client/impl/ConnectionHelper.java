// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.impl;

import net.skinsrestorer.shadow.mariadb.client.socket.impl.SocketUtility;
import java.util.List;
import java.util.Arrays;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import net.skinsrestorer.shadow.mariadb.plugin.TlsSocketPlugin;
import javax.net.ssl.SSLException;
import net.skinsrestorer.shadow.mariadb.plugin.tls.TlsSocketPluginLoader;
import net.skinsrestorer.shadow.mariadb.message.client.SslRequestPacket;
import javax.net.ssl.SSLSocket;
import net.skinsrestorer.shadow.mariadb.plugin.CredentialPlugin;
import net.skinsrestorer.shadow.mariadb.plugin.AuthenticationPlugin;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.message.server.OkPacket;
import net.skinsrestorer.shadow.mariadb.message.server.ErrorPacket;
import net.skinsrestorer.shadow.mariadb.plugin.authentication.AuthenticationPluginLoader;
import net.skinsrestorer.shadow.mariadb.message.server.AuthSwitchPacket;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.plugin.Credential;
import net.skinsrestorer.shadow.mariadb.export.SslMode;
import java.sql.SQLNonTransientConnectionException;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import net.skinsrestorer.shadow.mariadb.client.SocketHelper;
import java.lang.reflect.Constructor;
import net.skinsrestorer.shadow.mariadb.util.ConfigurableSocketFactory;
import javax.net.SocketFactory;
import java.sql.SQLException;
import java.io.IOException;
import java.net.Socket;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.socket.impl.SocketHandlerFunction;

public final class ConnectionHelper
{
    private static final SocketHandlerFunction socketHandler;
    
    public static Socket createSocket(final Configuration conf, final HostAddress hostAddress) throws IOException, SQLException {
        return ConnectionHelper.socketHandler.apply(conf, hostAddress);
    }
    
    public static Socket standardSocket(final Configuration conf, final HostAddress hostAddress) throws IOException, SQLException {
        final String socketFactoryName = conf.socketFactory();
        if (socketFactoryName != null) {
            if (hostAddress == null) {
                throw new SQLException("hostname must be set to connect socket");
            }
            try {
                final Class<SocketFactory> socketFactoryClass = (Class<SocketFactory>)Class.forName(socketFactoryName, false, ConnectionHelper.class.getClassLoader());
                if (!SocketFactory.class.isAssignableFrom(socketFactoryClass)) {
                    throw new IOException("Wrong Socket factory implementation '" + conf.socketFactory() + "'");
                }
                final Constructor<? extends SocketFactory> constructor = socketFactoryClass.getConstructor((Class<?>[])new Class[0]);
                final SocketFactory socketFactory = (SocketFactory)constructor.newInstance(new Object[0]);
                if (socketFactory instanceof ConfigurableSocketFactory) {
                    ((ConfigurableSocketFactory)socketFactory).setConfiguration(conf, hostAddress.host);
                }
                return socketFactory.createSocket();
            }
            catch (final Exception exp) {
                throw new IOException("Socket factory failed to initialized with option \"socketFactory\" set to \"" + conf.socketFactory() + "\"", exp);
            }
        }
        final SocketFactory socketFactory = SocketFactory.getDefault();
        return socketFactory.createSocket();
    }
    
    public static Socket connectSocket(final Configuration conf, final HostAddress hostAddress) throws SQLException {
        try {
            if (conf.pipe() == null && conf.localSocket() == null && hostAddress == null) {
                throw new SQLException("hostname must be set to connect socket if not using local socket or pipe");
            }
            final Socket socket = createSocket(conf, hostAddress);
            SocketHelper.setSocketOption(conf, socket);
            if (!socket.isConnected()) {
                final InetSocketAddress sockAddr = (conf.pipe() == null && conf.localSocket() == null) ? new InetSocketAddress(hostAddress.host, hostAddress.port) : null;
                socket.connect(sockAddr, conf.connectTimeout());
            }
            return socket;
        }
        catch (final IOException ioe) {
            throw new SQLNonTransientConnectionException(String.format("Socket fail to connect to host:%s. %s", (hostAddress == null) ? conf.localSocket() : hostAddress, ioe.getMessage()), "08000", ioe);
        }
    }
    
    public static long initializeClientCapabilities(final Configuration configuration, final long serverCapabilities, final HostAddress hostAddress) {
        long capabilities = 12493568L;
        if (configuration.useServerPrepStmts() && Boolean.parseBoolean(configuration.nonMappedOptions().getProperty("enableSkipMeta", "true"))) {
            capabilities |= 0x1000000000L;
        }
        if (Boolean.parseBoolean(configuration.nonMappedOptions().getProperty("interactiveClient", "false"))) {
            capabilities |= 0x400L;
        }
        if (configuration.useBulkStmts() || configuration.useBulkStmtsForInserts()) {
            capabilities |= 0x400000000L;
        }
        if (!configuration.useAffectedRows()) {
            capabilities |= 0x2L;
        }
        if (configuration.allowMultiQueries()) {
            capabilities |= 0x10000L;
        }
        if (configuration.allowLocalInfile()) {
            capabilities |= 0x80L;
        }
        final boolean extendedTypeInfo = Boolean.parseBoolean(configuration.nonMappedOptions().getProperty("extendedTypeInfo", "true"));
        if (extendedTypeInfo) {
            capabilities |= 0x800000000L;
        }
        final boolean deprecateEof = Boolean.parseBoolean(configuration.nonMappedOptions().getProperty("deprecateEof", "true"));
        if (deprecateEof) {
            capabilities |= 0x1000000L;
        }
        if (configuration.useCompression()) {
            capabilities |= 0x20L;
        }
        if (configuration.database() != null && (!configuration.createDatabaseIfNotExist() || (configuration.createDatabaseIfNotExist() && hostAddress != null && !hostAddress.primary))) {
            capabilities |= 0x8L;
        }
        if (configuration.sslMode() != SslMode.DISABLE) {
            capabilities |= 0x800L;
        }
        return capabilities & serverCapabilities;
    }
    
    public static void authenticationHandler(final Credential credential, final Writer writer, final Reader reader, final Context context) throws IOException, SQLException {
        writer.permitTrace(true);
        final Configuration conf = context.getConf();
        ReadableByteBuf buf = reader.readReusablePacket();
        while (true) {
            switch (buf.getByte() & 0xFF) {
                case 254: {
                    final AuthSwitchPacket authSwitchPacket = AuthSwitchPacket.decode(buf);
                    final AuthenticationPlugin authenticationPlugin = AuthenticationPluginLoader.get(authSwitchPacket.getPlugin(), conf);
                    authenticationPlugin.initialize(credential.getPassword(), authSwitchPacket.getSeed(), conf);
                    buf = authenticationPlugin.process(writer, reader, context);
                    continue;
                }
                case 255: {
                    final ErrorPacket errorPacket = new ErrorPacket(buf, context);
                    throw context.getExceptionFactory().create(errorPacket.getMessage(), errorPacket.getSqlState(), errorPacket.getErrorCode());
                }
                case 0: {
                    new OkPacket(buf, context);
                    writer.permitTrace(true);
                    return;
                }
                default: {
                    throw context.getExceptionFactory().create("unexpected data during authentication (header=" + buf.getUnsignedByte(), "08000");
                }
            }
        }
    }
    
    public static Credential loadCredential(final CredentialPlugin credentialPlugin, final Configuration configuration, final HostAddress hostAddress) throws SQLException {
        if (credentialPlugin != null) {
            return credentialPlugin.initialize(configuration, configuration.user(), hostAddress).get();
        }
        return new Credential(configuration.user(), configuration.password());
    }
    
    public static SSLSocket sslWrapper(final HostAddress hostAddress, final Socket socket, long clientCapabilities, final byte exchangeCharset, final Context context, final Writer writer) throws IOException, SQLException {
        final Configuration conf = context.getConf();
        if (conf.sslMode() == SslMode.DISABLE) {
            return null;
        }
        if (!context.hasServerCapability(2048L)) {
            throw context.getExceptionFactory().create("Trying to connect with ssl, but ssl not enabled in the server", "08000");
        }
        clientCapabilities |= 0x800L;
        SslRequestPacket.create(clientCapabilities, exchangeCharset).encode(writer, context);
        final TlsSocketPlugin socketPlugin = TlsSocketPluginLoader.get(conf.tlsSocketType());
        final SSLSocketFactory sslSocketFactory = socketPlugin.getSocketFactory(conf, context.getExceptionFactory());
        final SSLSocket sslSocket = socketPlugin.createSocket(socket, sslSocketFactory);
        enabledSslProtocolSuites(sslSocket, conf);
        enabledSslCipherSuites(sslSocket, conf);
        sslSocket.setUseClientMode(true);
        sslSocket.startHandshake();
        if (conf.sslMode() == SslMode.VERIFY_FULL && hostAddress != null) {
            final SSLSession session = sslSocket.getSession();
            try {
                socketPlugin.verify(hostAddress.host, session, context.getThreadId());
            }
            catch (final SSLException ex) {
                throw context.getExceptionFactory().create("SSL hostname verification failed : " + ex.getMessage() + "\nThis verification can be disabled using the sslMode to VERIFY_CA but won't prevent man-in-the-middle attacks anymore", "08006");
            }
        }
        return sslSocket;
    }
    
    static void enabledSslProtocolSuites(final SSLSocket sslSocket, final Configuration conf) throws SQLException {
        if (conf.enabledSslProtocolSuites() != null) {
            final List<String> possibleProtocols = Arrays.asList(sslSocket.getSupportedProtocols());
            final String[] split;
            final String[] protocols = split = conf.enabledSslProtocolSuites().split("[,;\\s]+");
            for (final String protocol : split) {
                if (!possibleProtocols.contains(protocol)) {
                    throw new SQLException("Unsupported SSL protocol '" + protocol + "'. Supported protocols : " + possibleProtocols.toString().replace("[", "").replace("]", ""));
                }
            }
            sslSocket.setEnabledProtocols(protocols);
        }
    }
    
    static void enabledSslCipherSuites(final SSLSocket sslSocket, final Configuration conf) throws SQLException {
        if (conf.enabledSslCipherSuites() != null) {
            final List<String> possibleCiphers = Arrays.asList(sslSocket.getSupportedCipherSuites());
            final String[] split;
            final String[] ciphers = split = conf.enabledSslCipherSuites().split("[,;\\s]+");
            for (final String cipher : split) {
                if (!possibleCiphers.contains(cipher)) {
                    throw new SQLException("Unsupported SSL cipher '" + cipher + "'. Supported ciphers : " + possibleCiphers.toString().replace("[", "").replace("]", ""));
                }
            }
            sslSocket.setEnabledCipherSuites(ciphers);
        }
    }
    
    static {
        SocketHandlerFunction init;
        try {
            init = SocketUtility.getSocketHandler();
        }
        catch (final Throwable t) {
            init = ConnectionHelper::standardSocket;
        }
        socketHandler = init;
    }
}
