// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSAlgorithm;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.CipherKeyGeneratorFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherKeyGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.AlgorithmIdentifierFactory;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.CipherFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.RC2Engine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.DESEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.DESedeEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.RFC3211WrapEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.AESEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Wrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA512Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA384Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA256Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA224Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA1Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ExtendedDigest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc.BcDigestProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import java.util.HashMap;
import java.util.Map;

class EnvelopedDataHelper
{
    protected static final Map BASE_CIPHER_NAMES;
    protected static final Map MAC_ALG_NAMES;
    private static final Map prfs;
    
    private static Map createTable() {
        final HashMap m = new HashMap();
        m.put(PKCSObjectIdentifiers.id_hmacWithSHA1, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA1Digest();
            }
        });
        m.put(PKCSObjectIdentifiers.id_hmacWithSHA224, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA224Digest();
            }
        });
        m.put(PKCSObjectIdentifiers.id_hmacWithSHA256, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA256Digest();
            }
        });
        m.put(PKCSObjectIdentifiers.id_hmacWithSHA384, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA384Digest();
            }
        });
        m.put(PKCSObjectIdentifiers.id_hmacWithSHA512, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA512Digest();
            }
        });
        return Collections.unmodifiableMap((Map<?, ?>)m);
    }
    
    static ExtendedDigest getPRF(final AlgorithmIdentifier algorithmIdentifier) throws OperatorCreationException {
        return EnvelopedDataHelper.prfs.get(algorithmIdentifier.getAlgorithm()).get(null);
    }
    
    static Wrapper createRFC3211Wrapper(final ASN1ObjectIdentifier obj) throws CMSException {
        if (NISTObjectIdentifiers.id_aes128_CBC.equals(obj) || NISTObjectIdentifiers.id_aes192_CBC.equals(obj) || NISTObjectIdentifiers.id_aes256_CBC.equals(obj)) {
            return new RFC3211WrapEngine(new AESEngine());
        }
        if (PKCSObjectIdentifiers.des_EDE3_CBC.equals(obj)) {
            return new RFC3211WrapEngine(new DESedeEngine());
        }
        if (OIWObjectIdentifiers.desCBC.equals(obj)) {
            return new RFC3211WrapEngine(new DESEngine());
        }
        if (PKCSObjectIdentifiers.RC2_CBC.equals(obj)) {
            return new RFC3211WrapEngine(new RC2Engine());
        }
        throw new CMSException("cannot recognise wrapper: " + obj);
    }
    
    static Object createContentCipher(final boolean b, final CipherParameters cipherParameters, final AlgorithmIdentifier algorithmIdentifier) throws CMSException {
        try {
            return CipherFactory.createContentCipher(b, cipherParameters, algorithmIdentifier);
        }
        catch (final IllegalArgumentException ex) {
            throw new CMSException(ex.getMessage(), ex);
        }
    }
    
    AlgorithmIdentifier generateEncryptionAlgID(final ASN1ObjectIdentifier asn1ObjectIdentifier, final KeyParameter keyParameter, final SecureRandom secureRandom) throws CMSException {
        try {
            return AlgorithmIdentifierFactory.generateEncryptionAlgID(asn1ObjectIdentifier, keyParameter.getKey().length * 8, secureRandom);
        }
        catch (final IllegalArgumentException ex) {
            throw new CMSException(ex.getMessage(), ex);
        }
    }
    
    CipherKeyGenerator createKeyGenerator(final ASN1ObjectIdentifier asn1ObjectIdentifier, final int n, final SecureRandom secureRandom) throws CMSException {
        try {
            return CipherKeyGeneratorFactory.createKeyGenerator(asn1ObjectIdentifier, secureRandom);
        }
        catch (final IllegalArgumentException ex) {
            throw new CMSException(ex.getMessage(), ex);
        }
    }
    
    boolean isAuthEnveloped(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return NISTObjectIdentifiers.id_aes128_GCM.equals(asn1ObjectIdentifier) || NISTObjectIdentifiers.id_aes192_GCM.equals(asn1ObjectIdentifier) || NISTObjectIdentifiers.id_aes256_GCM.equals(asn1ObjectIdentifier);
    }
    
    static {
        BASE_CIPHER_NAMES = new HashMap();
        MAC_ALG_NAMES = new HashMap();
        prfs = createTable();
        EnvelopedDataHelper.BASE_CIPHER_NAMES.put(CMSAlgorithm.DES_EDE3_CBC, "DESEDE");
        EnvelopedDataHelper.BASE_CIPHER_NAMES.put(CMSAlgorithm.AES128_CBC, "AES");
        EnvelopedDataHelper.BASE_CIPHER_NAMES.put(CMSAlgorithm.AES192_CBC, "AES");
        EnvelopedDataHelper.BASE_CIPHER_NAMES.put(CMSAlgorithm.AES256_CBC, "AES");
        EnvelopedDataHelper.MAC_ALG_NAMES.put(CMSAlgorithm.DES_EDE3_CBC, "DESEDEMac");
        EnvelopedDataHelper.MAC_ALG_NAMES.put(CMSAlgorithm.AES128_CBC, "AESMac");
        EnvelopedDataHelper.MAC_ALG_NAMES.put(CMSAlgorithm.AES192_CBC, "AESMac");
        EnvelopedDataHelper.MAC_ALG_NAMES.put(CMSAlgorithm.AES256_CBC, "AESMac");
        EnvelopedDataHelper.MAC_ALG_NAMES.put(CMSAlgorithm.RC2_CBC, "RC2Mac");
    }
}
