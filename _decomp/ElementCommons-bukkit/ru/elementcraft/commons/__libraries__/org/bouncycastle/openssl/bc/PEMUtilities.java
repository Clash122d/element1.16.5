// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Integers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import java.util.HashSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.OpenSSLPBEParametersGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PEMException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithIV;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.BlockCipherPadding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BufferedBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.OFBBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.CFBBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.CBCBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.AESEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.EncryptionException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.RC2Engine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RC2Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.BlowfishEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.DESEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.DESedeEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.PKCS7Padding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.PBEParametersGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.PKCS5S2ParametersGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA1Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import java.util.Set;
import java.util.Map;

class PEMUtilities
{
    private static final Map KEYSIZES;
    private static final Set PKCS5_SCHEME_1;
    private static final Set PKCS5_SCHEME_2;
    
    static int getKeySize(final String str) {
        if (!PEMUtilities.KEYSIZES.containsKey(str)) {
            throw new IllegalStateException("no key size for algorithm: " + str);
        }
        return PEMUtilities.KEYSIZES.get(str);
    }
    
    static boolean isPKCS5Scheme1(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return PEMUtilities.PKCS5_SCHEME_1.contains(asn1ObjectIdentifier);
    }
    
    static boolean isPKCS5Scheme2(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return PEMUtilities.PKCS5_SCHEME_2.contains(asn1ObjectIdentifier);
    }
    
    public static boolean isPKCS12(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return asn1ObjectIdentifier.getId().startsWith(PKCSObjectIdentifiers.pkcs_12PbeIds.getId());
    }
    
    public static KeyParameter generateSecretKeyForPKCS5Scheme2(final String s, final char[] array, final byte[] array2, final int n) {
        final PKCS5S2ParametersGenerator pkcs5S2ParametersGenerator = new PKCS5S2ParametersGenerator(new SHA1Digest());
        pkcs5S2ParametersGenerator.init(PBEParametersGenerator.PKCS5PasswordToBytes(array), array2, n);
        return (KeyParameter)pkcs5S2ParametersGenerator.generateDerivedParameters(getKeySize(s));
    }
    
    static byte[] crypt(final boolean b, final byte[] array, final char[] array2, final String s, final byte[] array3) throws PEMException {
        byte[] array4 = array3;
        String s2 = "CBC";
        PKCS7Padding pkcs7Padding = new PKCS7Padding();
        if (s.endsWith("-CFB")) {
            s2 = "CFB";
            pkcs7Padding = null;
        }
        if (s.endsWith("-ECB") || "DES-EDE".equals(s) || "DES-EDE3".equals(s)) {
            s2 = "ECB";
            array4 = null;
        }
        if (s.endsWith("-OFB")) {
            s2 = "OFB";
            pkcs7Padding = null;
        }
        KeyParameter keyParameter;
        BlockCipher blockCipher;
        if (s.startsWith("DES-EDE")) {
            keyParameter = getKey(array2, 24, array3, !s.startsWith("DES-EDE3"));
            blockCipher = new DESedeEngine();
        }
        else if (s.startsWith("DES-")) {
            keyParameter = getKey(array2, 8, array3);
            blockCipher = new DESEngine();
        }
        else if (s.startsWith("BF-")) {
            keyParameter = getKey(array2, 16, array3);
            blockCipher = new BlowfishEngine();
        }
        else if (s.startsWith("RC2-")) {
            int n = 128;
            if (s.startsWith("RC2-40-")) {
                n = 40;
            }
            else if (s.startsWith("RC2-64-")) {
                n = 64;
            }
            keyParameter = new RC2Parameters(getKey(array2, n / 8, array3).getKey(), n);
            blockCipher = new RC2Engine();
        }
        else {
            if (!s.startsWith("AES-")) {
                throw new EncryptionException("unknown encryption with private key: " + s);
            }
            byte[] array5 = array3;
            if (array5.length > 8) {
                array5 = new byte[8];
                System.arraycopy(array3, 0, array5, 0, 8);
            }
            int n2;
            if (s.startsWith("AES-128-")) {
                n2 = 128;
            }
            else if (s.startsWith("AES-192-")) {
                n2 = 192;
            }
            else {
                if (!s.startsWith("AES-256-")) {
                    throw new EncryptionException("unknown AES encryption with private key: " + s);
                }
                n2 = 256;
            }
            keyParameter = getKey(array2, n2 / 8, array5);
            blockCipher = new AESEngine();
        }
        if (s2.equals("CBC")) {
            blockCipher = new CBCBlockCipher(blockCipher);
        }
        else if (s2.equals("CFB")) {
            blockCipher = new CFBBlockCipher(blockCipher, blockCipher.getBlockSize() * 8);
        }
        else if (s2.equals("OFB")) {
            blockCipher = new OFBBlockCipher(blockCipher, blockCipher.getBlockSize() * 8);
        }
        try {
            BufferedBlockCipher bufferedBlockCipher;
            if (pkcs7Padding == null) {
                bufferedBlockCipher = new BufferedBlockCipher(blockCipher);
            }
            else {
                bufferedBlockCipher = new PaddedBufferedBlockCipher(blockCipher, pkcs7Padding);
            }
            if (array4 == null) {
                bufferedBlockCipher.init(b, keyParameter);
            }
            else {
                bufferedBlockCipher.init(b, new ParametersWithIV(keyParameter, array4));
            }
            final byte[] array6 = new byte[bufferedBlockCipher.getOutputSize(array.length)];
            final int processBytes = bufferedBlockCipher.processBytes(array, 0, array.length, array6, 0);
            final int n3 = processBytes + bufferedBlockCipher.doFinal(array6, processBytes);
            if (n3 == array6.length) {
                return array6;
            }
            final byte[] array7 = new byte[n3];
            System.arraycopy(array6, 0, array7, 0, n3);
            return array7;
        }
        catch (final Exception ex) {
            throw new EncryptionException("exception using cipher - please check password and data.", (Throwable)ex);
        }
    }
    
    private static KeyParameter getKey(final char[] array, final int n, final byte[] array2) throws PEMException {
        return getKey(array, n, array2, false);
    }
    
    private static KeyParameter getKey(final char[] array, final int n, final byte[] array2, final boolean b) throws PEMException {
        final OpenSSLPBEParametersGenerator openSSLPBEParametersGenerator = new OpenSSLPBEParametersGenerator();
        openSSLPBEParametersGenerator.init(PBEParametersGenerator.PKCS5PasswordToBytes(array), array2, 1);
        final KeyParameter keyParameter = (KeyParameter)openSSLPBEParametersGenerator.generateDerivedParameters(n * 8);
        if (b && keyParameter.getKey().length == 24) {
            final byte[] key = keyParameter.getKey();
            System.arraycopy(key, 0, key, 16, 8);
            return new KeyParameter(key);
        }
        return keyParameter;
    }
    
    static {
        KEYSIZES = new HashMap();
        PKCS5_SCHEME_1 = new HashSet();
        PKCS5_SCHEME_2 = new HashSet();
        PEMUtilities.PKCS5_SCHEME_1.add(PKCSObjectIdentifiers.pbeWithMD2AndDES_CBC);
        PEMUtilities.PKCS5_SCHEME_1.add(PKCSObjectIdentifiers.pbeWithMD2AndRC2_CBC);
        PEMUtilities.PKCS5_SCHEME_1.add(PKCSObjectIdentifiers.pbeWithMD5AndDES_CBC);
        PEMUtilities.PKCS5_SCHEME_1.add(PKCSObjectIdentifiers.pbeWithMD5AndRC2_CBC);
        PEMUtilities.PKCS5_SCHEME_1.add(PKCSObjectIdentifiers.pbeWithSHA1AndDES_CBC);
        PEMUtilities.PKCS5_SCHEME_1.add(PKCSObjectIdentifiers.pbeWithSHA1AndRC2_CBC);
        PEMUtilities.PKCS5_SCHEME_2.add(PKCSObjectIdentifiers.id_PBES2);
        PEMUtilities.PKCS5_SCHEME_2.add(PKCSObjectIdentifiers.des_EDE3_CBC);
        PEMUtilities.PKCS5_SCHEME_2.add(NISTObjectIdentifiers.id_aes128_CBC);
        PEMUtilities.PKCS5_SCHEME_2.add(NISTObjectIdentifiers.id_aes192_CBC);
        PEMUtilities.PKCS5_SCHEME_2.add(NISTObjectIdentifiers.id_aes256_CBC);
        PEMUtilities.KEYSIZES.put(PKCSObjectIdentifiers.des_EDE3_CBC.getId(), Integers.valueOf(192));
        PEMUtilities.KEYSIZES.put(NISTObjectIdentifiers.id_aes128_CBC.getId(), Integers.valueOf(128));
        PEMUtilities.KEYSIZES.put(NISTObjectIdentifiers.id_aes192_CBC.getId(), Integers.valueOf(192));
        PEMUtilities.KEYSIZES.put(NISTObjectIdentifiers.id_aes256_CBC.getId(), Integers.valueOf(256));
        PEMUtilities.KEYSIZES.put(PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC4.getId(), Integers.valueOf(128));
        PEMUtilities.KEYSIZES.put(PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC4, Integers.valueOf(40));
        PEMUtilities.KEYSIZES.put(PKCSObjectIdentifiers.pbeWithSHAAnd2_KeyTripleDES_CBC, Integers.valueOf(128));
        PEMUtilities.KEYSIZES.put(PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC, Integers.valueOf(192));
        PEMUtilities.KEYSIZES.put(PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC2_CBC, Integers.valueOf(128));
        PEMUtilities.KEYSIZES.put(PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC2_CBC, Integers.valueOf(40));
    }
}
