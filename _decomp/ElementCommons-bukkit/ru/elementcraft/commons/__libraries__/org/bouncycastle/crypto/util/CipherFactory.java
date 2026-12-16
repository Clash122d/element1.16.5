// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.StreamCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.io.CipherOutputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.BlockCipherPadding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.PKCS7Padding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.CAST5Engine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.RC2Engine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.DESEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.DESedeEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.CBCBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.GCMBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.AESEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.AEADBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BufferedBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AEADParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.GCMParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RC2Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.RC2CBCParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.CAST5CBCParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithIV;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.kisa.KISAObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Null;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.RC4Engine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;

public class CipherFactory
{
    private static final short[] rc2Ekb;
    
    public static Object createContentCipher(final boolean b, final CipherParameters cipherParameters, final AlgorithmIdentifier algorithmIdentifier) throws IllegalArgumentException {
        final ASN1ObjectIdentifier algorithm = algorithmIdentifier.getAlgorithm();
        if (algorithm.equals(PKCSObjectIdentifiers.rc4)) {
            final RC4Engine rc4Engine = new RC4Engine();
            rc4Engine.init(b, cipherParameters);
            return rc4Engine;
        }
        if (!algorithm.equals(NISTObjectIdentifiers.id_aes128_GCM) && !algorithm.equals(NISTObjectIdentifiers.id_aes192_GCM) && !algorithm.equals(NISTObjectIdentifiers.id_aes256_GCM)) {
            final BufferedBlockCipher cipher = createCipher(algorithmIdentifier.getAlgorithm());
            final ASN1Primitive asn1Primitive = algorithmIdentifier.getParameters().toASN1Primitive();
            if (asn1Primitive != null && !(asn1Primitive instanceof ASN1Null)) {
                if (algorithm.equals(PKCSObjectIdentifiers.des_EDE3_CBC) || algorithm.equals(AlgorithmIdentifierFactory.IDEA_CBC) || algorithm.equals(NISTObjectIdentifiers.id_aes128_CBC) || algorithm.equals(NISTObjectIdentifiers.id_aes192_CBC) || algorithm.equals(NISTObjectIdentifiers.id_aes256_CBC) || algorithm.equals(NTTObjectIdentifiers.id_camellia128_cbc) || algorithm.equals(NTTObjectIdentifiers.id_camellia192_cbc) || algorithm.equals(NTTObjectIdentifiers.id_camellia256_cbc) || algorithm.equals(KISAObjectIdentifiers.id_seedCBC) || algorithm.equals(OIWObjectIdentifiers.desCBC)) {
                    cipher.init(b, new ParametersWithIV(cipherParameters, ASN1OctetString.getInstance(asn1Primitive).getOctets()));
                }
                else if (algorithm.equals(AlgorithmIdentifierFactory.CAST5_CBC)) {
                    cipher.init(b, new ParametersWithIV(cipherParameters, CAST5CBCParameters.getInstance(asn1Primitive).getIV()));
                }
                else {
                    if (!algorithm.equals(PKCSObjectIdentifiers.RC2_CBC)) {
                        throw new IllegalArgumentException("cannot match parameters");
                    }
                    final RC2CBCParameter instance = RC2CBCParameter.getInstance(asn1Primitive);
                    cipher.init(b, new ParametersWithIV(new RC2Parameters(((KeyParameter)cipherParameters).getKey(), CipherFactory.rc2Ekb[instance.getRC2ParameterVersion().intValue()]), instance.getIV()));
                }
            }
            else if (algorithm.equals(PKCSObjectIdentifiers.des_EDE3_CBC) || algorithm.equals(AlgorithmIdentifierFactory.IDEA_CBC) || algorithm.equals(AlgorithmIdentifierFactory.CAST5_CBC)) {
                cipher.init(b, new ParametersWithIV(cipherParameters, new byte[8]));
            }
            else {
                cipher.init(b, cipherParameters);
            }
            return cipher;
        }
        final AEADBlockCipher aeadCipher = createAEADCipher(algorithmIdentifier.getAlgorithm());
        final GCMParameters instance2 = GCMParameters.getInstance(algorithmIdentifier.getParameters());
        if (!(cipherParameters instanceof KeyParameter)) {
            throw new IllegalArgumentException("key data must be accessible for GCM operation");
        }
        aeadCipher.init(b, new AEADParameters((KeyParameter)cipherParameters, instance2.getIcvLen() * 8, instance2.getNonce()));
        return aeadCipher;
    }
    
    private static AEADBlockCipher createAEADCipher(final ASN1ObjectIdentifier obj) {
        if (NISTObjectIdentifiers.id_aes128_GCM.equals(obj) || NISTObjectIdentifiers.id_aes192_GCM.equals(obj) || NISTObjectIdentifiers.id_aes256_GCM.equals(obj)) {
            return new GCMBlockCipher(new AESEngine());
        }
        throw new IllegalArgumentException("cannot recognise cipher: " + obj);
    }
    
    private static BufferedBlockCipher createCipher(final ASN1ObjectIdentifier obj) throws IllegalArgumentException {
        CBCBlockCipher cbcBlockCipher;
        if (NISTObjectIdentifiers.id_aes128_CBC.equals(obj) || NISTObjectIdentifiers.id_aes192_CBC.equals(obj) || NISTObjectIdentifiers.id_aes256_CBC.equals(obj)) {
            cbcBlockCipher = new CBCBlockCipher(new AESEngine());
        }
        else if (PKCSObjectIdentifiers.des_EDE3_CBC.equals(obj)) {
            cbcBlockCipher = new CBCBlockCipher(new DESedeEngine());
        }
        else if (OIWObjectIdentifiers.desCBC.equals(obj)) {
            cbcBlockCipher = new CBCBlockCipher(new DESEngine());
        }
        else if (PKCSObjectIdentifiers.RC2_CBC.equals(obj)) {
            cbcBlockCipher = new CBCBlockCipher(new RC2Engine());
        }
        else {
            if (!MiscObjectIdentifiers.cast5CBC.equals(obj)) {
                throw new IllegalArgumentException("cannot recognise cipher: " + obj);
            }
            cbcBlockCipher = new CBCBlockCipher(new CAST5Engine());
        }
        return new PaddedBufferedBlockCipher(cbcBlockCipher, new PKCS7Padding());
    }
    
    public static CipherOutputStream createOutputStream(final OutputStream outputStream, final Object obj) {
        if (obj instanceof BufferedBlockCipher) {
            return new CipherOutputStream(outputStream, (BufferedBlockCipher)obj);
        }
        if (obj instanceof StreamCipher) {
            return new CipherOutputStream(outputStream, (StreamCipher)obj);
        }
        if (obj instanceof AEADBlockCipher) {
            return new CipherOutputStream(outputStream, (AEADBlockCipher)obj);
        }
        throw new IllegalArgumentException("unknown cipher object: " + obj);
    }
    
    static {
        rc2Ekb = new short[] { 93, 190, 155, 139, 17, 153, 110, 77, 89, 243, 133, 166, 63, 183, 131, 197, 228, 115, 107, 58, 104, 90, 192, 71, 160, 100, 52, 12, 241, 208, 82, 165, 185, 30, 150, 67, 65, 216, 212, 44, 219, 248, 7, 119, 42, 202, 235, 239, 16, 28, 22, 13, 56, 114, 47, 137, 193, 249, 128, 196, 109, 174, 48, 61, 206, 32, 99, 254, 230, 26, 199, 184, 80, 232, 36, 23, 252, 37, 111, 187, 106, 163, 68, 83, 217, 162, 1, 171, 188, 182, 31, 152, 238, 154, 167, 45, 79, 158, 142, 172, 224, 198, 73, 70, 41, 244, 148, 138, 175, 225, 91, 195, 179, 123, 87, 209, 124, 156, 237, 135, 64, 140, 226, 203, 147, 20, 201, 97, 46, 229, 204, 246, 94, 168, 92, 214, 117, 141, 98, 149, 88, 105, 118, 161, 74, 181, 85, 9, 120, 51, 130, 215, 221, 121, 245, 27, 11, 222, 38, 33, 40, 116, 4, 151, 86, 223, 60, 240, 55, 57, 220, 255, 6, 164, 234, 66, 8, 218, 180, 113, 176, 207, 18, 122, 78, 250, 108, 29, 132, 0, 200, 127, 145, 69, 170, 43, 194, 177, 143, 213, 186, 242, 173, 25, 178, 103, 54, 247, 15, 10, 146, 125, 227, 157, 233, 144, 62, 35, 39, 102, 19, 236, 129, 21, 189, 34, 191, 159, 126, 169, 81, 75, 76, 251, 2, 211, 112, 134, 49, 231, 59, 5, 3, 84, 96, 72, 101, 24, 210, 205, 95, 50, 136, 14, 53, 253 };
    }
}
