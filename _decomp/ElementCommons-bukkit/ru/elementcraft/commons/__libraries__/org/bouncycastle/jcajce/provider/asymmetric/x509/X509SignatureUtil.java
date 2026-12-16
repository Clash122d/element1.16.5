// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.x509;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERNull;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.encoders.Hex;
import java.security.Provider;
import java.security.Security;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.MessageDigestUtils;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.io.IOException;
import java.security.SignatureException;
import java.security.AlgorithmParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import java.security.Signature;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Null;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import java.util.Map;

class X509SignatureUtil
{
    private static final Map<ASN1ObjectIdentifier, String> algNames;
    private static final ASN1Null derNull;
    
    static boolean isCompositeAlgorithm(final AlgorithmIdentifier algorithmIdentifier) {
        return MiscObjectIdentifiers.id_alg_composite.equals(algorithmIdentifier.getAlgorithm());
    }
    
    static void setSignatureParameters(final Signature signature, final ASN1Encodable asn1Encodable) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (asn1Encodable != null && !X509SignatureUtil.derNull.equals(asn1Encodable)) {
            final AlgorithmParameters instance = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
            try {
                instance.init(asn1Encodable.toASN1Primitive().getEncoded());
            }
            catch (final IOException ex) {
                throw new SignatureException("IOException decoding parameters: " + ex.getMessage());
            }
            if (signature.getAlgorithm().endsWith("MGF1")) {
                try {
                    signature.setParameter(instance.getParameterSpec(PSSParameterSpec.class));
                }
                catch (final GeneralSecurityException ex2) {
                    throw new SignatureException("Exception extracting parameters: " + ex2.getMessage());
                }
            }
        }
    }
    
    static String getSignatureName(final AlgorithmIdentifier algorithmIdentifier) {
        final ASN1Encodable parameters = algorithmIdentifier.getParameters();
        if (parameters != null && !X509SignatureUtil.derNull.equals(parameters)) {
            if (algorithmIdentifier.getAlgorithm().equals(PKCSObjectIdentifiers.id_RSASSA_PSS)) {
                return getDigestAlgName(RSASSAPSSparams.getInstance(parameters).getHashAlgorithm().getAlgorithm()) + "withRSAandMGF1";
            }
            if (algorithmIdentifier.getAlgorithm().equals(X9ObjectIdentifiers.ecdsa_with_SHA2)) {
                return getDigestAlgName((ASN1ObjectIdentifier)ASN1Sequence.getInstance(parameters).getObjectAt(0)) + "withECDSA";
            }
        }
        final String s = X509SignatureUtil.algNames.get(algorithmIdentifier.getAlgorithm());
        if (s != null) {
            return s;
        }
        return findAlgName(algorithmIdentifier.getAlgorithm());
    }
    
    private static String getDigestAlgName(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        final String digestName = MessageDigestUtils.getDigestName(asn1ObjectIdentifier);
        final int index = digestName.indexOf(45);
        if (index > 0 && !digestName.startsWith("SHA3")) {
            return digestName.substring(0, index) + digestName.substring(index + 1);
        }
        return digestName;
    }
    
    private static String findAlgName(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        final Provider provider = Security.getProvider("BC");
        if (provider != null) {
            final String lookupAlg = lookupAlg(provider, asn1ObjectIdentifier);
            if (lookupAlg != null) {
                return lookupAlg;
            }
        }
        final Provider[] providers = Security.getProviders();
        for (int i = 0; i != providers.length; ++i) {
            if (provider != providers[i]) {
                final String lookupAlg2 = lookupAlg(providers[i], asn1ObjectIdentifier);
                if (lookupAlg2 != null) {
                    return lookupAlg2;
                }
            }
        }
        return asn1ObjectIdentifier.getId();
    }
    
    private static String lookupAlg(final Provider provider, final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        final String property = provider.getProperty("Alg.Alias.Signature." + asn1ObjectIdentifier);
        if (property != null) {
            return property;
        }
        final String property2 = provider.getProperty("Alg.Alias.Signature.OID." + asn1ObjectIdentifier);
        if (property2 != null) {
            return property2;
        }
        return null;
    }
    
    static void prettyPrintSignature(final byte[] array, final StringBuffer sb, final String s) {
        if (array.length > 20) {
            sb.append("            Signature: ").append(Hex.toHexString(array, 0, 20)).append(s);
            for (int i = 20; i < array.length; i += 20) {
                if (i < array.length - 20) {
                    sb.append("                       ").append(Hex.toHexString(array, i, 20)).append(s);
                }
                else {
                    sb.append("                       ").append(Hex.toHexString(array, i, array.length - i)).append(s);
                }
            }
        }
        else {
            sb.append("            Signature: ").append(Hex.toHexString(array)).append(s);
        }
    }
    
    static {
        (algNames = new HashMap<ASN1ObjectIdentifier, String>()).put(EdECObjectIdentifiers.id_Ed25519, "Ed25519");
        X509SignatureUtil.algNames.put(EdECObjectIdentifiers.id_Ed448, "Ed448");
        X509SignatureUtil.algNames.put(OIWObjectIdentifiers.dsaWithSHA1, "SHA1withDSA");
        X509SignatureUtil.algNames.put(X9ObjectIdentifiers.id_dsa_with_sha1, "SHA1withDSA");
        derNull = DERNull.INSTANCE;
    }
}
