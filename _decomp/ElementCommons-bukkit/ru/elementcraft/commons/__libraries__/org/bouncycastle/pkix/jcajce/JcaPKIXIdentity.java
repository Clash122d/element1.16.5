// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkix.jcajce;

import java.security.cert.CertificateEncodingException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import java.security.cert.X509Certificate;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pkix.PKIXIdentity;

public class JcaPKIXIdentity extends PKIXIdentity
{
    private final PrivateKey privKey;
    private final X509Certificate[] certs;
    
    private static PrivateKeyInfo getPrivateKeyInfo(final PrivateKey privateKey) {
        try {
            return PrivateKeyInfo.getInstance(privateKey.getEncoded());
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    private static X509CertificateHolder[] getCertificates(final X509Certificate[] array) {
        final X509CertificateHolder[] array2 = new X509CertificateHolder[array.length];
        try {
            for (int i = 0; i != array2.length; ++i) {
                array2[i] = new JcaX509CertificateHolder(array[i]);
            }
            return array2;
        }
        catch (final CertificateEncodingException ex) {
            throw new IllegalArgumentException("Unable to process certificates: " + ex.getMessage());
        }
    }
    
    public JcaPKIXIdentity(final PrivateKey privKey, final X509Certificate[] array) {
        super(getPrivateKeyInfo(privKey), getCertificates(array));
        this.privKey = privKey;
        System.arraycopy(array, 0, this.certs = new X509Certificate[array.length], 0, array.length);
    }
    
    public JcaPKIXIdentity(final PrivateKey privateKey, final X509Certificate x509Certificate) {
        this(privateKey, new X509Certificate[] { x509Certificate });
    }
    
    public PrivateKey getPrivateKey() {
        return this.privKey;
    }
    
    public X509Certificate getX509Certificate() {
        return this.certs[0];
    }
    
    public X509Certificate[] getX509CertificateChain() {
        final X509Certificate[] array = new X509Certificate[this.certs.length];
        System.arraycopy(this.certs, 0, array, 0, array.length);
        return array;
    }
}
