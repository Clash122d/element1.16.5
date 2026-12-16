// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1BitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.HSSPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Pack;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSMTPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSMTParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSMTPrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSMTKeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.BDS;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSPrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSKeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.newhope.NHPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.sphincs.SPHINCSPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.SPHINCS256KeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla.QTESLAPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.bc.BCObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1InputStream;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class PrivateKeyFactory
{
    public static AsymmetricKeyParameter createKey(final byte[] array) throws IOException {
        return createKey(PrivateKeyInfo.getInstance(ASN1Primitive.fromByteArray(array)));
    }
    
    public static AsymmetricKeyParameter createKey(final InputStream inputStream) throws IOException {
        return createKey(PrivateKeyInfo.getInstance(new ASN1InputStream(inputStream).readObject()));
    }
    
    public static AsymmetricKeyParameter createKey(final PrivateKeyInfo privateKeyInfo) throws IOException {
        final ASN1ObjectIdentifier algorithm = privateKeyInfo.getPrivateKeyAlgorithm().getAlgorithm();
        if (algorithm.on(BCObjectIdentifiers.qTESLA)) {
            return new QTESLAPrivateKeyParameters(Utils.qTeslaLookupSecurityCategory(privateKeyInfo.getPrivateKeyAlgorithm()), ASN1OctetString.getInstance(privateKeyInfo.parsePrivateKey()).getOctets());
        }
        if (algorithm.equals(BCObjectIdentifiers.sphincs256)) {
            return new SPHINCSPrivateKeyParameters(ASN1OctetString.getInstance(privateKeyInfo.parsePrivateKey()).getOctets(), Utils.sphincs256LookupTreeAlgName(SPHINCS256KeyParams.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters())));
        }
        if (algorithm.equals(BCObjectIdentifiers.newHope)) {
            return new NHPrivateKeyParameters(convert(ASN1OctetString.getInstance(privateKeyInfo.parsePrivateKey()).getOctets()));
        }
        if (!algorithm.equals(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig)) {
            if (algorithm.equals(BCObjectIdentifiers.xmss)) {
                final XMSSKeyParams instance = XMSSKeyParams.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
                final ASN1ObjectIdentifier algorithm2 = instance.getTreeDigest().getAlgorithm();
                final XMSSPrivateKey instance2 = XMSSPrivateKey.getInstance(privateKeyInfo.parsePrivateKey());
                try {
                    final XMSSPrivateKeyParameters.Builder withRoot = new XMSSPrivateKeyParameters.Builder(new XMSSParameters(instance.getHeight(), Utils.getDigest(algorithm2))).withIndex(instance2.getIndex()).withSecretKeySeed(instance2.getSecretKeySeed()).withSecretKeyPRF(instance2.getSecretKeyPRF()).withPublicSeed(instance2.getPublicSeed()).withRoot(instance2.getRoot());
                    if (instance2.getVersion() != 0) {
                        withRoot.withMaxIndex(instance2.getMaxIndex());
                    }
                    if (instance2.getBdsState() != null) {
                        withRoot.withBDSState(((BDS)XMSSUtil.deserialize(instance2.getBdsState(), BDS.class)).withWOTSDigest(algorithm2));
                    }
                    return withRoot.build();
                }
                catch (final ClassNotFoundException ex) {
                    throw new IOException("ClassNotFoundException processing BDS state: " + ex.getMessage());
                }
            }
            if (algorithm.equals(PQCObjectIdentifiers.xmss_mt)) {
                final XMSSMTKeyParams instance3 = XMSSMTKeyParams.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
                final ASN1ObjectIdentifier algorithm3 = instance3.getTreeDigest().getAlgorithm();
                try {
                    final XMSSMTPrivateKey instance4 = XMSSMTPrivateKey.getInstance(privateKeyInfo.parsePrivateKey());
                    final XMSSMTPrivateKeyParameters.Builder withRoot2 = new XMSSMTPrivateKeyParameters.Builder(new XMSSMTParameters(instance3.getHeight(), instance3.getLayers(), Utils.getDigest(algorithm3))).withIndex(instance4.getIndex()).withSecretKeySeed(instance4.getSecretKeySeed()).withSecretKeyPRF(instance4.getSecretKeyPRF()).withPublicSeed(instance4.getPublicSeed()).withRoot(instance4.getRoot());
                    if (instance4.getVersion() != 0) {
                        withRoot2.withMaxIndex(instance4.getMaxIndex());
                    }
                    if (instance4.getBdsState() != null) {
                        withRoot2.withBDSState(((BDSStateMap)XMSSUtil.deserialize(instance4.getBdsState(), BDSStateMap.class)).withWOTSDigest(algorithm3));
                    }
                    return withRoot2.build();
                }
                catch (final ClassNotFoundException ex2) {
                    throw new IOException("ClassNotFoundException processing BDS state: " + ex2.getMessage());
                }
            }
            throw new RuntimeException("algorithm identifier in private key not recognised");
        }
        final byte[] octets = ASN1OctetString.getInstance(privateKeyInfo.parsePrivateKey()).getOctets();
        final ASN1BitString publicKeyData = privateKeyInfo.getPublicKeyData();
        if (Pack.bigEndianToInt(octets, 0) == 1) {
            if (publicKeyData != null) {
                final byte[] octets2 = publicKeyData.getOctets();
                return LMSPrivateKeyParameters.getInstance(Arrays.copyOfRange(octets, 4, octets.length), Arrays.copyOfRange(octets2, 4, octets2.length));
            }
            return LMSPrivateKeyParameters.getInstance(Arrays.copyOfRange(octets, 4, octets.length));
        }
        else {
            if (publicKeyData != null) {
                return HSSPrivateKeyParameters.getInstance(Arrays.copyOfRange(octets, 4, octets.length), publicKeyData.getOctets());
            }
            return HSSPrivateKeyParameters.getInstance(Arrays.copyOfRange(octets, 4, octets.length));
        }
    }
    
    private static short[] convert(final byte[] array) {
        final short[] array2 = new short[array.length / 2];
        for (int i = 0; i != array2.length; ++i) {
            array2[i] = Pack.littleEndianToShort(array, i * 2);
        }
        return array2;
    }
}
