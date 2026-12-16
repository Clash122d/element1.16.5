// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.OpenSSHPrivateKeyUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.OpenSSHPrivateKeySpec;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.OpenSSHPublicKeyUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.OpenSSHPublicKeySpec;
import java.security.interfaces.DSAPrivateKey;
import java.security.spec.DSAPrivateKeySpec;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.security.spec.KeySpec;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;

public class KeyFactorySpi extends BaseKeyFactorySpi
{
    @Override
    protected KeySpec engineGetKeySpec(final Key key, final Class clazz) throws InvalidKeySpecException {
        if (clazz.isAssignableFrom(DSAPublicKeySpec.class) && key instanceof DSAPublicKey) {
            final DSAPublicKey dsaPublicKey = (DSAPublicKey)key;
            return new DSAPublicKeySpec(dsaPublicKey.getY(), dsaPublicKey.getParams().getP(), dsaPublicKey.getParams().getQ(), dsaPublicKey.getParams().getG());
        }
        if (clazz.isAssignableFrom(DSAPrivateKeySpec.class) && key instanceof DSAPrivateKey) {
            final DSAPrivateKey dsaPrivateKey = (DSAPrivateKey)key;
            return new DSAPrivateKeySpec(dsaPrivateKey.getX(), dsaPrivateKey.getParams().getP(), dsaPrivateKey.getParams().getQ(), dsaPrivateKey.getParams().getG());
        }
        if (clazz.isAssignableFrom(OpenSSHPublicKeySpec.class) && key instanceof DSAPublicKey) {
            final DSAPublicKey dsaPublicKey2 = (DSAPublicKey)key;
            try {
                return new OpenSSHPublicKeySpec(OpenSSHPublicKeyUtil.encodePublicKey(new DSAPublicKeyParameters(dsaPublicKey2.getY(), new DSAParameters(dsaPublicKey2.getParams().getP(), dsaPublicKey2.getParams().getQ(), dsaPublicKey2.getParams().getG()))));
            }
            catch (final IOException ex) {
                throw new IllegalArgumentException("unable to produce encoding: " + ex.getMessage());
            }
        }
        if (clazz.isAssignableFrom(OpenSSHPrivateKeySpec.class) && key instanceof DSAPrivateKey) {
            final DSAPrivateKey dsaPrivateKey2 = (DSAPrivateKey)key;
            try {
                return new OpenSSHPrivateKeySpec(OpenSSHPrivateKeyUtil.encodePrivateKey(new DSAPrivateKeyParameters(dsaPrivateKey2.getX(), new DSAParameters(dsaPrivateKey2.getParams().getP(), dsaPrivateKey2.getParams().getQ(), dsaPrivateKey2.getParams().getG()))));
            }
            catch (final IOException ex2) {
                throw new IllegalArgumentException("unable to produce encoding: " + ex2.getMessage());
            }
        }
        if (clazz.isAssignableFrom(ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.OpenSSHPublicKeySpec.class) && key instanceof DSAPublicKey) {
            final DSAPublicKey dsaPublicKey3 = (DSAPublicKey)key;
            try {
                return new ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.OpenSSHPublicKeySpec(OpenSSHPublicKeyUtil.encodePublicKey(new DSAPublicKeyParameters(dsaPublicKey3.getY(), new DSAParameters(dsaPublicKey3.getParams().getP(), dsaPublicKey3.getParams().getQ(), dsaPublicKey3.getParams().getG()))));
            }
            catch (final IOException ex3) {
                throw new IllegalArgumentException("unable to produce encoding: " + ex3.getMessage());
            }
        }
        if (clazz.isAssignableFrom(ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.OpenSSHPrivateKeySpec.class) && key instanceof DSAPrivateKey) {
            final DSAPrivateKey dsaPrivateKey3 = (DSAPrivateKey)key;
            try {
                return new ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.OpenSSHPrivateKeySpec(OpenSSHPrivateKeyUtil.encodePrivateKey(new DSAPrivateKeyParameters(dsaPrivateKey3.getX(), new DSAParameters(dsaPrivateKey3.getParams().getP(), dsaPrivateKey3.getParams().getQ(), dsaPrivateKey3.getParams().getG()))));
            }
            catch (final IOException ex4) {
                throw new IllegalArgumentException("unable to produce encoding: " + ex4.getMessage());
            }
        }
        return super.engineGetKeySpec(key, clazz);
    }
    
    @Override
    protected Key engineTranslateKey(final Key key) throws InvalidKeyException {
        if (key instanceof DSAPublicKey) {
            return new BCDSAPublicKey((DSAPublicKey)key);
        }
        if (key instanceof DSAPrivateKey) {
            return new BCDSAPrivateKey((DSAPrivateKey)key);
        }
        throw new InvalidKeyException("key type unknown");
    }
    
    public PrivateKey generatePrivate(final PrivateKeyInfo privateKeyInfo) throws IOException {
        final ASN1ObjectIdentifier algorithm = privateKeyInfo.getPrivateKeyAlgorithm().getAlgorithm();
        if (DSAUtil.isDsaOid(algorithm)) {
            return new BCDSAPrivateKey(privateKeyInfo);
        }
        throw new IOException("algorithm identifier " + algorithm + " in key not recognised");
    }
    
    public PublicKey generatePublic(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        final ASN1ObjectIdentifier algorithm = subjectPublicKeyInfo.getAlgorithm().getAlgorithm();
        if (DSAUtil.isDsaOid(algorithm)) {
            return new BCDSAPublicKey(subjectPublicKeyInfo);
        }
        throw new IOException("algorithm identifier " + algorithm + " in key not recognised");
    }
    
    @Override
    protected PrivateKey engineGeneratePrivate(final KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof DSAPrivateKeySpec) {
            return new BCDSAPrivateKey((DSAPrivateKeySpec)keySpec);
        }
        if (!(keySpec instanceof OpenSSHPrivateKeySpec)) {
            return super.engineGeneratePrivate(keySpec);
        }
        final AsymmetricKeyParameter privateKeyBlob = OpenSSHPrivateKeyUtil.parsePrivateKeyBlob(((OpenSSHPrivateKeySpec)keySpec).getEncoded());
        if (privateKeyBlob instanceof DSAPrivateKeyParameters) {
            return this.engineGeneratePrivate(new DSAPrivateKeySpec(((DSAPrivateKeyParameters)privateKeyBlob).getX(), ((DSAPrivateKeyParameters)privateKeyBlob).getParameters().getP(), ((DSAPrivateKeyParameters)privateKeyBlob).getParameters().getQ(), ((DSAPrivateKeyParameters)privateKeyBlob).getParameters().getG()));
        }
        throw new IllegalArgumentException("openssh private key is not dsa privare key");
    }
    
    @Override
    protected PublicKey engineGeneratePublic(final KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof DSAPublicKeySpec) {
            try {
                return new BCDSAPublicKey((DSAPublicKeySpec)keySpec);
            }
            catch (final Exception ex) {
                throw new InvalidKeySpecException("invalid KeySpec: " + ex.getMessage()) {
                    @Override
                    public Throwable getCause() {
                        return ex;
                    }
                };
            }
        }
        if (!(keySpec instanceof OpenSSHPublicKeySpec)) {
            return super.engineGeneratePublic(keySpec);
        }
        final AsymmetricKeyParameter publicKey = OpenSSHPublicKeyUtil.parsePublicKey(((OpenSSHPublicKeySpec)keySpec).getEncoded());
        if (publicKey instanceof DSAPublicKeyParameters) {
            return this.engineGeneratePublic(new DSAPublicKeySpec(((DSAPublicKeyParameters)publicKey).getY(), ((DSAPublicKeyParameters)publicKey).getParameters().getP(), ((DSAPublicKeyParameters)publicKey).getParameters().getQ(), ((DSAPublicKeyParameters)publicKey).getParameters().getG()));
        }
        throw new IllegalArgumentException("openssh public key is not dsa public key");
    }
}
