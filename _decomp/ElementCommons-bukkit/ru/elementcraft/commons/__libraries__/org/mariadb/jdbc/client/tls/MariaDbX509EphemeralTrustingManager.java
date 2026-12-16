// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.tls;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.cert.CertificateEncodingException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

public class MariaDbX509EphemeralTrustingManager implements X509TrustManager
{
    X509TrustManager internal;
    byte[] fingerprint;
    
    public MariaDbX509EphemeralTrustingManager(final X509TrustManager javaTrustManager) {
        this.fingerprint = null;
        this.internal = javaTrustManager;
    }
    
    @Override
    public void checkClientTrusted(final X509Certificate[] x509Certificates, final String string) throws CertificateException {
        this.internal.checkClientTrusted(x509Certificates, string);
    }
    
    @Override
    public void checkServerTrusted(final X509Certificate[] x509Certificates, final String authType) throws CertificateException {
        try {
            this.internal.checkServerTrusted(x509Certificates, authType);
        }
        catch (final CertificateExpiredException e) {
            throw e;
        }
        catch (final CertificateException e2) {
            if (x509Certificates == null || x509Certificates.length < 1) {
                throw e2;
            }
            try {
                this.fingerprint = getThumbprint(x509Certificates[0], "SHA-256");
            }
            catch (final NoSuchAlgorithmException | CertificateEncodingException ex) {
                throw e2;
            }
        }
    }
    
    public byte[] getFingerprint() {
        return this.fingerprint;
    }
    
    private static byte[] getThumbprint(final X509Certificate cert, final String algorithm) throws NoSuchAlgorithmException, CertificateEncodingException {
        final MessageDigest md = MessageDigest.getInstance(algorithm);
        final byte[] der = cert.getEncoded();
        md.update(der);
        return md.digest();
    }
    
    @Override
    public X509Certificate[] getAcceptedIssuers() {
        return null;
    }
}
