// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl.SocketUtility;
import java.util.List;
import java.util.Arrays;
import javax.net.ssl.SSLSocket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Credential;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.CredentialPlugin;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.SslMode;
import java.sql.SQLNonTransientConnectionException;
import java.net.SocketTimeoutException;
import java.sql.SQLTimeoutException;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.SocketHelper;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.ConfigurableSocketFactory;
import javax.net.SocketFactory;
import java.sql.SQLException;
import java.io.IOException;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl.SocketHandlerFunction;

public final class ConnectionHelper
{
    private static final SocketHandlerFunction socketHandler;
    
    public static Socket createSocket(final Configuration conf, final HostAddress hostAddress) throws IOException, SQLException {
        return ConnectionHelper.socketHandler.apply(conf, hostAddress);
    }
    
    public static Socket standardSocket(final Configuration conf, final HostAddress hostAddress) throws IOException, SQLException {
        final String socketFactoryName = conf.socketFactory();
        if (socketFactoryName != null) {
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
            final Socket socket = createSocket(conf, hostAddress);
            SocketHelper.setSocketOption(conf, socket);
            if (!socket.isConnected()) {
                final InetSocketAddress sockAddr = (hostAddress.pipe == null && hostAddress.localSocket == null) ? new InetSocketAddress(hostAddress.host, hostAddress.port) : null;
                socket.connect(sockAddr, conf.connectTimeout());
            }
            return socket;
        }
        catch (final SocketTimeoutException ste) {
            throw new SQLTimeoutException(String.format("Socket timeout when connecting to %s. %s", hostAddress, ste.getMessage()), "08000", ste);
        }
        catch (final IOException ioe) {
            throw new SQLNonTransientConnectionException(String.format("Socket fail to connect to %s. %s", hostAddress, ioe.getMessage()), "08000", ioe);
        }
    }
    
    public static long initializeClientCapabilities(final Configuration configuration, final long serverCapabilities, final HostAddress hostAddress) {
        long capabilities = initializeBaseCapabilities();
        capabilities = applyOptionalCapabilities(capabilities, configuration);
        capabilities = applyTechnicalCapabilities(capabilities, configuration);
        capabilities = applyConnectionCapabilities(capabilities, configuration, hostAddress);
        return capabilities & serverCapabilities;
    }
    
    private static long initializeBaseCapabilities() {
        return 12493568L;
    }
    
    private static long applyOptionalCapabilities(long capabilities, final Configuration configuration) {
        if (getBooleanProperty(configuration, "enableBulkUnitResult", true)) {
            capabilities |= 0x2000000000L;
        }
        if (getBooleanProperty(configuration, "disableSessionTracking", false)) {
            capabilities &= 0xFFFFFFFFFF7FFFFFL;
        }
        if (shouldEnableMetadataCache(configuration)) {
            capabilities |= 0x1000000000L;
        }
        if (getBooleanProperty(configuration, "interactiveClient", false)) {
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
        return capabilities;
    }
    
    private static long applyTechnicalCapabilities(long capabilities, final Configuration configuration) {
        if (getBooleanProperty(configuration, "extendedTypeInfo", true)) {
            capabilities |= 0x800000000L;
        }
        if (getBooleanProperty(configuration, "deprecateEof", true)) {
            capabilities |= 0x1000000L;
        }
        if (configuration.useCompression()) {
            capabilities |= 0x20L;
        }
        return capabilities;
    }
    
    private static long applyConnectionCapabilities(long capabilities, final Configuration configuration, final HostAddress hostAddress) {
        if (shouldConnectWithDb(configuration, hostAddress)) {
            capabilities |= 0x8L;
        }
        if (shouldEnableSsl(configuration, hostAddress)) {
            capabilities |= 0x800L;
        }
        if (!configuration.disconnectOnExpiredPasswords()) {
            capabilities |= 0x400000L;
        }
        return capabilities;
    }
    
    private static boolean getBooleanProperty(final Configuration configuration, final String propertyName, final boolean defaultValue) {
        return Boolean.parseBoolean(configuration.nonMappedOptions().getProperty(propertyName, String.valueOf(defaultValue)));
    }
    
    private static boolean shouldEnableMetadataCache(final Configuration configuration) {
        return configuration.useServerPrepStmts() && getBooleanProperty(configuration, "enableSkipMeta", true);
    }
    
    private static boolean shouldConnectWithDb(final Configuration configuration, final HostAddress hostAddress) {
        return configuration.database() != null && (!configuration.createDatabaseIfNotExist() || (configuration.createDatabaseIfNotExist() && hostAddress != null && !hostAddress.primary));
    }
    
    private static boolean shouldEnableSsl(final Configuration configuration, final HostAddress hostAddress) {
        final SslMode sslMode = (hostAddress.sslMode == null) ? configuration.sslMode() : hostAddress.sslMode;
        return sslMode != SslMode.DISABLE;
    }
    
    public static Credential loadCredential(final CredentialPlugin credentialPlugin, final Configuration configuration, final HostAddress hostAddress) throws SQLException {
        if (credentialPlugin != null) {
            return credentialPlugin.initialize(configuration, configuration.user(), hostAddress).get();
        }
        return new Credential(configuration.user(), configuration.password());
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
