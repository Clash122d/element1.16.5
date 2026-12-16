// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import java.security.KeyFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.security.InvalidKeyException;
import java.security.spec.KeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.spec.X509EncodedKeySpec;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.CertificationRequest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;
import java.util.Hashtable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.PKCS10CertificationRequest;

public class JcaPKCS10CertificationRequest extends PKCS10CertificationRequest
{
    private static Hashtable keyAlgorithms;
    private JcaJceHelper helper;
    
    public JcaPKCS10CertificationRequest(final CertificationRequest certificationRequest) {
        super(certificationRequest);
        this.helper = new DefaultJcaJceHelper();
    }
    
    public JcaPKCS10CertificationRequest(final byte[] array) throws IOException {
        super(array);
        this.helper = new DefaultJcaJceHelper();
    }
    
    public JcaPKCS10CertificationRequest(final PKCS10CertificationRequest pkcs10CertificationRequest) {
        super(pkcs10CertificationRequest.toASN1Structure());
        this.helper = new DefaultJcaJceHelper();
    }
    
    public JcaPKCS10CertificationRequest setProvider(final String s) {
        this.helper = new NamedJcaJceHelper(s);
        return this;
    }
    
    public JcaPKCS10CertificationRequest setProvider(final Provider provider) {
        this.helper = new ProviderJcaJceHelper(provider);
        return this;
    }
    
    public PublicKey getPublicKey() throws InvalidKeyException, NoSuchAlgorithmException {
        try {
            final SubjectPublicKeyInfo subjectPublicKeyInfo = this.getSubjectPublicKeyInfo();
            final X509EncodedKeySpec keySpec = new X509EncodedKeySpec(subjectPublicKeyInfo.getEncoded());
            KeyFactory keyFactory;
            try {
                keyFactory = this.helper.createKeyFactory(subjectPublicKeyInfo.getAlgorithm().getAlgorithm().getId());
            }
            catch (final NoSuchAlgorithmException ex) {
                if (JcaPKCS10CertificationRequest.keyAlgorithms.get(subjectPublicKeyInfo.getAlgorithm().getAlgorithm()) == null) {
                    throw ex;
                }
                keyFactory = this.helper.createKeyFactory(JcaPKCS10CertificationRequest.keyAlgorithms.get(subjectPublicKeyInfo.getAlgorithm().getAlgorithm()));
            }
            return keyFactory.generatePublic(keySpec);
        }
        catch (final InvalidKeySpecException ex2) {
            throw new InvalidKeyException("error decoding public key");
        }
        catch (final IOException ex3) {
            throw new InvalidKeyException("error extracting key encoding");
        }
        catch (final NoSuchProviderException ex4) {
            throw new NoSuchAlgorithmException("cannot find provider: " + ex4.getMessage());
        }
    }
    
    static {
        (JcaPKCS10CertificationRequest.keyAlgorithms = new Hashtable()).put(PKCSObjectIdentifiers.rsaEncryption, "RSA");
        JcaPKCS10CertificationRequest.keyAlgorithms.put(X9ObjectIdentifiers.id_dsa, "DSA");
    }
}
