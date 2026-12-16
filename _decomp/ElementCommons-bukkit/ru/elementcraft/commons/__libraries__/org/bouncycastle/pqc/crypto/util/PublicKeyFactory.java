// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSMTPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSMTParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSMTKeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSKeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.sphincs.SPHINCSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.SPHINCS256KeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla.QTESLAPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.newhope.NHPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.HSSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.LMSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Pack;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.isara.IsaraObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1InputStream;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.util.Map;

public class PublicKeyFactory
{
    private static Map converters;
    
    public static AsymmetricKeyParameter createKey(final byte[] array) throws IOException {
        return createKey(SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray(array)));
    }
    
    public static AsymmetricKeyParameter createKey(final InputStream inputStream) throws IOException {
        return createKey(SubjectPublicKeyInfo.getInstance(new ASN1InputStream(inputStream).readObject()));
    }
    
    public static AsymmetricKeyParameter createKey(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        return createKey(subjectPublicKeyInfo, null);
    }
    
    public static AsymmetricKeyParameter createKey(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
        final AlgorithmIdentifier algorithm = subjectPublicKeyInfo.getAlgorithm();
        final SubjectPublicKeyInfoConverter subjectPublicKeyInfoConverter = PublicKeyFactory.converters.get(algorithm.getAlgorithm());
        if (subjectPublicKeyInfoConverter != null) {
            return subjectPublicKeyInfoConverter.getPublicKeyParameters(subjectPublicKeyInfo, o);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + algorithm.getAlgorithm());
    }
    
    static {
        (PublicKeyFactory.converters = new HashMap()).put(PQCObjectIdentifiers.qTESLA_p_I, new QTeslaConverter());
        PublicKeyFactory.converters.put(PQCObjectIdentifiers.qTESLA_p_III, new QTeslaConverter());
        PublicKeyFactory.converters.put(PQCObjectIdentifiers.sphincs256, new SPHINCSConverter());
        PublicKeyFactory.converters.put(PQCObjectIdentifiers.newHope, new NHConverter());
        PublicKeyFactory.converters.put(PQCObjectIdentifiers.xmss, new XMSSConverter());
        PublicKeyFactory.converters.put(PQCObjectIdentifiers.xmss_mt, new XMSSMTConverter());
        PublicKeyFactory.converters.put(IsaraObjectIdentifiers.id_alg_xmss, new XMSSConverter());
        PublicKeyFactory.converters.put(IsaraObjectIdentifiers.id_alg_xmssmt, new XMSSMTConverter());
        PublicKeyFactory.converters.put(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig, new LMSConverter());
    }
    
    private static class LMSConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            byte[] array = ASN1OctetString.getInstance(subjectPublicKeyInfo.parsePublicKey()).getOctets();
            if (Pack.bigEndianToInt(array, 0) == 1) {
                return LMSPublicKeyParameters.getInstance(Arrays.copyOfRange(array, 4, array.length));
            }
            if (array.length == 64) {
                array = Arrays.copyOfRange(array, 4, array.length);
            }
            return HSSPublicKeyParameters.getInstance(array);
        }
    }
    
    private abstract static class SubjectPublicKeyInfoConverter
    {
        abstract AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo p0, final Object p1) throws IOException;
    }
    
    private static class NHConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            return new NHPublicKeyParameters(subjectPublicKeyInfo.getPublicKeyData().getBytes());
        }
    }
    
    private static class QTeslaConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            return new QTESLAPublicKeyParameters(Utils.qTeslaLookupSecurityCategory(subjectPublicKeyInfo.getAlgorithm()), subjectPublicKeyInfo.getPublicKeyData().getOctets());
        }
    }
    
    private static class SPHINCSConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            return new SPHINCSPublicKeyParameters(subjectPublicKeyInfo.getPublicKeyData().getBytes(), Utils.sphincs256LookupTreeAlgName(SPHINCS256KeyParams.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters())));
        }
    }
    
    private static class XMSSConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            final XMSSKeyParams instance = XMSSKeyParams.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            if (instance != null) {
                final ASN1ObjectIdentifier algorithm = instance.getTreeDigest().getAlgorithm();
                final XMSSPublicKey instance2 = XMSSPublicKey.getInstance(subjectPublicKeyInfo.parsePublicKey());
                return new XMSSPublicKeyParameters.Builder(new XMSSParameters(instance.getHeight(), Utils.getDigest(algorithm))).withPublicSeed(instance2.getPublicSeed()).withRoot(instance2.getRoot()).build();
            }
            final byte[] octets = ASN1OctetString.getInstance(subjectPublicKeyInfo.parsePublicKey()).getOctets();
            return new XMSSPublicKeyParameters.Builder(XMSSParameters.lookupByOID(Pack.bigEndianToInt(octets, 0))).withPublicKey(octets).build();
        }
    }
    
    private static class XMSSMTConverter extends SubjectPublicKeyInfoConverter
    {
        @Override
        AsymmetricKeyParameter getPublicKeyParameters(final SubjectPublicKeyInfo subjectPublicKeyInfo, final Object o) throws IOException {
            final XMSSMTKeyParams instance = XMSSMTKeyParams.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            if (instance != null) {
                final ASN1ObjectIdentifier algorithm = instance.getTreeDigest().getAlgorithm();
                final XMSSPublicKey instance2 = XMSSPublicKey.getInstance(subjectPublicKeyInfo.parsePublicKey());
                return new XMSSMTPublicKeyParameters.Builder(new XMSSMTParameters(instance.getHeight(), instance.getLayers(), Utils.getDigest(algorithm))).withPublicSeed(instance2.getPublicSeed()).withRoot(instance2.getRoot()).build();
            }
            final byte[] octets = ASN1OctetString.getInstance(subjectPublicKeyInfo.parsePublicKey()).getOctets();
            return new XMSSMTPublicKeyParameters.Builder(XMSSMTParameters.lookupByOID(Pack.bigEndianToInt(octets, 0))).withPublicKey(octets).build();
        }
    }
}
