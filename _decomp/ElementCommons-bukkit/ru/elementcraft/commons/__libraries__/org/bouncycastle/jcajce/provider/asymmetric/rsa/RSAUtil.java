// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.rsa;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Fingerprint;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAKeyParameters;
import java.security.interfaces.RSAPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class RSAUtil
{
    public static final ASN1ObjectIdentifier[] rsaOids;
    
    public static boolean isRsaOid(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        for (int i = 0; i != RSAUtil.rsaOids.length; ++i) {
            if (asn1ObjectIdentifier.equals(RSAUtil.rsaOids[i])) {
                return true;
            }
        }
        return false;
    }
    
    static RSAKeyParameters generatePublicKeyParameter(final RSAPublicKey rsaPublicKey) {
        if (rsaPublicKey instanceof BCRSAPublicKey) {
            return ((BCRSAPublicKey)rsaPublicKey).engineGetKeyParameters();
        }
        return new RSAKeyParameters(false, rsaPublicKey.getModulus(), rsaPublicKey.getPublicExponent());
    }
    
    static RSAKeyParameters generatePrivateKeyParameter(final RSAPrivateKey rsaPrivateKey) {
        if (rsaPrivateKey instanceof BCRSAPrivateKey) {
            return ((BCRSAPrivateKey)rsaPrivateKey).engineGetKeyParameters();
        }
        if (rsaPrivateKey instanceof RSAPrivateCrtKey) {
            final RSAPrivateCrtKey rsaPrivateCrtKey = (RSAPrivateCrtKey)rsaPrivateKey;
            return new RSAPrivateCrtKeyParameters(rsaPrivateCrtKey.getModulus(), rsaPrivateCrtKey.getPublicExponent(), rsaPrivateCrtKey.getPrivateExponent(), rsaPrivateCrtKey.getPrimeP(), rsaPrivateCrtKey.getPrimeQ(), rsaPrivateCrtKey.getPrimeExponentP(), rsaPrivateCrtKey.getPrimeExponentQ(), rsaPrivateCrtKey.getCrtCoefficient());
        }
        return new RSAKeyParameters(true, rsaPrivateKey.getModulus(), rsaPrivateKey.getPrivateExponent());
    }
    
    static String generateKeyFingerprint(final BigInteger bigInteger) {
        return new Fingerprint(bigInteger.toByteArray()).toString();
    }
    
    static String generateExponentFingerprint(final BigInteger bigInteger) {
        return new Fingerprint(bigInteger.toByteArray(), 32).toString();
    }
    
    static {
        rsaOids = new ASN1ObjectIdentifier[] { PKCSObjectIdentifiers.rsaEncryption, X509ObjectIdentifiers.id_ea_rsa, PKCSObjectIdentifiers.id_RSAES_OAEP, PKCSObjectIdentifiers.id_RSASSA_PSS };
    }
}
