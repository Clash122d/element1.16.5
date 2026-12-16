// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.tls.main;

import net.skinsrestorer.shadow.mariadb.util.log.Loggers;
import javax.net.ssl.SSLException;
import net.skinsrestorer.shadow.mariadb.client.tls.HostnameVerifier;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLSession;
import java.util.Iterator;
import java.util.Collection;
import javax.net.ssl.TrustManager;
import java.security.NoSuchAlgorithmException;
import java.security.KeyManagementException;
import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import java.util.UUID;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import net.skinsrestorer.shadow.mariadb.client.tls.MariaDbX509TrustingManager;
import javax.net.ssl.X509TrustManager;
import net.skinsrestorer.shadow.mariadb.export.SslMode;
import javax.net.ssl.SSLSocketFactory;
import net.skinsrestorer.shadow.mariadb.Configuration;
import java.io.File;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.net.URI;
import java.sql.SQLException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.tls.MariaDbX509KeyManager;
import java.security.KeyStore;
import javax.net.ssl.KeyManager;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import net.skinsrestorer.shadow.mariadb.util.log.Logger;
import net.skinsrestorer.shadow.mariadb.plugin.TlsSocketPlugin;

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
    public SSLSocketFactory getSocketFactory(final Configuration conf, final ExceptionFactory exceptionFactory) throws SQLException {
        TrustManager[] trustManager = null;
        KeyManager[] keyManager = null;
        if (conf.sslMode() == SslMode.TRUST) {
            trustManager = new X509TrustManager[] { new MariaDbX509TrustingManager() };
        }
        else if (conf.serverSslCert() != null) {
            KeyStore ks;
            try {
                ks = KeyStore.getInstance((conf.trustStoreType() != null) ? conf.trustStoreType() : KeyStore.getDefaultType());
            }
            catch (final GeneralSecurityException generalSecurityEx) {
                throw exceptionFactory.create("Failed to create keystore instance", "08000", generalSecurityEx);
            }
            try (final InputStream inStream = getInputStreamFromPath(conf.serverSslCert())) {
                ks.load(null);
                final CertificateFactory cf = CertificateFactory.getInstance("X.509");
                final Collection<? extends Certificate> caList = cf.generateCertificates(inStream);
                for (final Certificate ca : caList) {
                    ks.setCertificateEntry(UUID.randomUUID().toString(), ca);
                }
                final TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                tmf.init(ks);
                for (final TrustManager tm : tmf.getTrustManagers()) {
                    if (tm instanceof X509TrustManager) {
                        trustManager = new X509TrustManager[] { (X509TrustManager)tm };
                        break;
                    }
                }
                if (trustManager == null) {
                    throw new SQLException("No X509TrustManager found");
                }
            }
            catch (final IOException ioEx) {
                throw exceptionFactory.create("Failed load keyStore", "08000", ioEx);
            }
            catch (final GeneralSecurityException generalSecurityEx) {
                throw exceptionFactory.create("Failed to store certificate from serverSslCert into a keyStore", "08000", generalSecurityEx);
            }
        }
        if (conf.keyStore() != null) {
            keyManager = new KeyManager[] { loadClientCerts(conf.keyStore(), conf.keyStorePassword(), conf.keyPassword(), conf.keyStoreType(), exceptionFactory) };
        }
        else {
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
        try {
            final SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(keyManager, trustManager, null);
            return sslContext.getSocketFactory();
        }
        catch (final KeyManagementException keyManagementEx) {
            throw exceptionFactory.create("Could not initialize SSL context", "08000", keyManagementEx);
        }
        catch (final NoSuchAlgorithmException noSuchAlgorithmEx) {
            throw exceptionFactory.create("SSLContext TLS Algorithm not unknown", "08000", noSuchAlgorithmEx);
        }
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
