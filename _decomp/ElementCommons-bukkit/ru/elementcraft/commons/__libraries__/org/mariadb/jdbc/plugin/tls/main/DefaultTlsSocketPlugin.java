// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.tls.main;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import javax.net.ssl.SSLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.tls.HostnameVerifier;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLSession;
import java.util.Iterator;
import java.util.Collection;
import java.util.UUID;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateException;
import java.security.NoSuchAlgorithmException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.tls.MariaDbX509EphemeralTrustingManager;
import javax.net.ssl.TrustManagerFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.tls.MariaDbX509TrustingManager;
import javax.net.ssl.X509TrustManager;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.SslMode;
import javax.net.ssl.TrustManager;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import java.io.File;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.net.URI;
import java.sql.SQLException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.tls.MariaDbX509KeyManager;
import java.security.KeyStore;
import javax.net.ssl.KeyManager;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.TlsSocketPlugin;

public class DefaultTlsSocketPlugin implements TlsSocketPlugin
{
    private static final Logger logger;
    
    private static KeyManager loadClientCerts(final String keyStoreUrl, final String keyStorePassword, final String keyPassword, final String storeType, final ExceptionFactory exceptionFactory) throws SQLException {
        try (final InputStream inStream = loadFromUrl(keyStoreUrl)) {
            final char[] keyStorePasswordChars = (char[])((keyStorePassword == null) ? null : (keyStorePassword.equals("") ? null : keyStorePassword.toCharArray()));
            final char[] keyStoreChars = (char[])((keyPassword == null) ? keyStorePasswordChars : (keyPassword.equals("") ? null : keyPassword.toCharArray()));
            final KeyStore ks = KeyStore.getInstance((storeType != null) ? storeType : KeyStore.getDefaultType());
            ks.load(inStream, keyStorePasswordChars);
            return new MariaDbX509KeyManager(ks, keyStoreChars);
        }
        catch (final IOException | GeneralSecurityException ex) {
            throw exceptionFactory.create("Failed to read keyStore file. Option keyStore=" + keyStoreUrl, "08000", ex);
        }
    }
    
    private static InputStream loadFromUrl(final String keyStoreUrl) throws FileNotFoundException {
        try {
            return new URI(keyStoreUrl).toURL().openStream();
        }
        catch (final Exception exception) {
            return new FileInputStream(keyStoreUrl);
        }
    }
    
    private static InputStream getInputStreamFromPath(final String path) throws IOException {
        try {
            return new URI(path).toURL().openStream();
        }
        catch (final Exception e) {
            if (path.startsWith("-----")) {
                return new ByteArrayInputStream(path.getBytes());
            }
            final File f = new File(path);
            if (f.exists() && !f.isDirectory()) {
                return f.toURI().toURL().openStream();
            }
            throw new IOException(String.format("File not found for option `serverSslCert` (value: '%s')", path), e);
        }
    }
    
    @Override
    public String type() {
        return "DEFAULT";
    }
    
    @Override
    public TrustManager[] getTrustManager(final Configuration conf, final ExceptionFactory exceptionFactory, final HostAddress hostAddress) throws SQLException {
        TrustManager[] trustManager = null;
        final SslMode sslMode = (hostAddress.sslMode == null) ? conf.sslMode() : hostAddress.sslMode;
        if (sslMode == SslMode.TRUST) {
            trustManager = new X509TrustManager[] { new MariaDbX509TrustingManager() };
        }
        else {
            Label_0643: {
                if (conf.serverSslCert() == null) {
                    if (conf.trustStore() == null) {
                        if (conf.fallbackToSystemTrustStore()) {
                            try {
                                final TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                                tmf.init((KeyStore)null);
                                for (final TrustManager tm : tmf.getTrustManagers()) {
                                    if (tm instanceof X509TrustManager) {
                                        trustManager = new X509TrustManager[] { new MariaDbX509EphemeralTrustingManager((X509TrustManager)tm) };
                                        break;
                                    }
                                }
                            }
                            catch (final Exception ex) {}
                        }
                        break Label_0643;
                    }
                }
                KeyStore ks;
                try {
                    ks = KeyStore.getInstance((conf.trustStoreType() != null) ? conf.trustStoreType() : KeyStore.getDefaultType());
                }
                catch (final GeneralSecurityException generalSecurityEx) {
                    throw exceptionFactory.create("Failed to create keystore instance", "08000", generalSecurityEx);
                }
                if (conf.trustStore() != null) {
                    InputStream inStream;
                    try {
                        inStream = loadFromUrl(conf.trustStore());
                    }
                    catch (final IOException ioexception) {
                        try {
                            inStream = new FileInputStream(conf.trustStore());
                        }
                        catch (final FileNotFoundException fileNotFoundEx) {
                            throw new SQLException("Failed to find trustStore file. trustStore=" + conf.trustStore(), "08000", fileNotFoundEx);
                        }
                    }
                    try {
                        ks.load(inStream, (char[])((conf.trustStorePassword() == null) ? null : conf.trustStorePassword().toCharArray()));
                    }
                    catch (final IOException | NoSuchAlgorithmException | CertificateException ioEx) {
                        throw exceptionFactory.create("Failed load keyStore", "08000", ioEx);
                    }
                    finally {
                        try {
                            inStream.close();
                        }
                        catch (final IOException ex2) {}
                    }
                }
                else {
                    try (final InputStream inStream = getInputStreamFromPath(conf.serverSslCert())) {
                        ks.load(null);
                        final CertificateFactory cf = CertificateFactory.getInstance("X.509");
                        final Collection<? extends Certificate> caList = cf.generateCertificates(inStream);
                        for (final Certificate ca : caList) {
                            ks.setCertificateEntry(UUID.randomUUID().toString(), ca);
                        }
                    }
                    catch (final IOException ioEx2) {
                        throw exceptionFactory.create("Failed load keyStore", "08000", ioEx2);
                    }
                    catch (final GeneralSecurityException generalSecurityEx) {
                        throw exceptionFactory.create("Failed to store certificate from serverSslCert into a keyStore", "08000", generalSecurityEx);
                    }
                }
                try {
                    final TrustManagerFactory tmf2 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    tmf2.init(ks);
                    for (final TrustManager tm2 : tmf2.getTrustManagers()) {
                        if (tm2 instanceof X509TrustManager) {
                            trustManager = new X509TrustManager[] { (X509TrustManager)tm2 };
                            break;
                        }
                    }
                    for (final TrustManager tm2 : tmf2.getTrustManagers()) {
                        if (tm2 instanceof X509TrustManager) {
                            trustManager = new X509TrustManager[] { (X509TrustManager)tm2 };
                            break;
                        }
                    }
                }
                catch (final GeneralSecurityException generalSecurityEx) {
                    throw exceptionFactory.create("Failed to load certificates from serverSslCert/trustStore", "08000", generalSecurityEx);
                }
            }
            if (trustManager == null) {
                throw new SQLException("No X509TrustManager found");
            }
        }
        return trustManager;
    }
    
    @Override
    public KeyManager[] getKeyManager(final Configuration conf, final ExceptionFactory exceptionFactory) throws SQLException {
        KeyManager[] keyManager = null;
        if (conf.keyStore() != null) {
            keyManager = new KeyManager[] { loadClientCerts(conf.keyStore(), conf.keyStorePassword(), conf.keyPassword(), conf.keyStoreType(), exceptionFactory) };
        }
        else if (conf.fallbackToSystemKeyStore()) {
            final String keyStore = System.getProperty("javax.net.ssl.keyStore");
            final String keyStorePassword = System.getProperty("javax.net.ssl.keyStorePassword", conf.keyStorePassword());
            final String keyStoreType = System.getProperty("javax.net.ssl.keyStoreType", conf.keyStoreType());
            if (keyStore != null) {
                try {
                    keyManager = new KeyManager[] { loadClientCerts(keyStore, keyStorePassword, keyStorePassword, keyStoreType, exceptionFactory) };
                }
                catch (final SQLException queryException) {
                    keyManager = null;
                    DefaultTlsSocketPlugin.logger.error("Error loading key manager from system properties", queryException);
                }
            }
        }
        return keyManager;
    }
    
    @Override
    public void verify(final String host, final SSLSession session, final long serverThreadId) throws SSLException {
        try {
            final Certificate[] certs = session.getPeerCertificates();
            final X509Certificate cert = (X509Certificate)certs[0];
            HostnameVerifier.verify(host, cert, serverThreadId);
        }
        catch (final SSLException ex) {
            DefaultTlsSocketPlugin.logger.info(ex.getMessage(), ex);
            throw ex;
        }
    }
    
    static {
        logger = Loggers.getLogger(DefaultTlsSocketPlugin.class);
    }
}
