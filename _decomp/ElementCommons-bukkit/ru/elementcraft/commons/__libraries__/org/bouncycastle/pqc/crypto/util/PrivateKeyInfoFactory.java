// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSMTPrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.BDS;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSPrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSMTKeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSMTPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSKeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.HSSPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.Composer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Pack;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.newhope.NHPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.SPHINCS256KeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.sphincs.SPHINCSPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla.QTESLAPrivateKeyParameters;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class PrivateKeyInfoFactory
{
    private PrivateKeyInfoFactory() {
    }
    
    public static PrivateKeyInfo createPrivateKeyInfo(final AsymmetricKeyParameter asymmetricKeyParameter) throws IOException {
        return createPrivateKeyInfo(asymmetricKeyParameter, null);
    }
    
    public static PrivateKeyInfo createPrivateKeyInfo(final AsymmetricKeyParameter asymmetricKeyParameter, final ASN1Set set) throws IOException {
        if (asymmetricKeyParameter instanceof QTESLAPrivateKeyParameters) {
            final QTESLAPrivateKeyParameters qteslaPrivateKeyParameters = (QTESLAPrivateKeyParameters)asymmetricKeyParameter;
            return new PrivateKeyInfo(Utils.qTeslaLookupAlgID(qteslaPrivateKeyParameters.getSecurityCategory()), new DEROctetString(qteslaPrivateKeyParameters.getSecret()), set);
        }
        if (asymmetricKeyParameter instanceof SPHINCSPrivateKeyParameters) {
            final SPHINCSPrivateKeyParameters sphincsPrivateKeyParameters = (SPHINCSPrivateKeyParameters)asymmetricKeyParameter;
            return new PrivateKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.sphincs256, new SPHINCS256KeyParams(Utils.sphincs256LookupTreeAlgID(sphincsPrivateKeyParameters.getTreeDigest()))), new DEROctetString(sphincsPrivateKeyParameters.getKeyData()));
        }
        if (asymmetricKeyParameter instanceof NHPrivateKeyParameters) {
            final NHPrivateKeyParameters nhPrivateKeyParameters = (NHPrivateKeyParameters)asymmetricKeyParameter;
            final AlgorithmIdentifier algorithmIdentifier = new AlgorithmIdentifier(PQCObjectIdentifiers.newHope);
            final short[] secData = nhPrivateKeyParameters.getSecData();
            final byte[] array = new byte[secData.length * 2];
            for (int i = 0; i != secData.length; ++i) {
                Pack.shortToLittleEndian(secData[i], array, i * 2);
            }
            return new PrivateKeyInfo(algorithmIdentifier, new DEROctetString(array));
        }
        if (asymmetricKeyParameter instanceof LMSPrivateKeyParameters) {
            final LMSPrivateKeyParameters lmsPrivateKeyParameters = (LMSPrivateKeyParameters)asymmetricKeyParameter;
            return new PrivateKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig), new DEROctetString(Composer.compose().u32str(1).bytes(lmsPrivateKeyParameters).build()), set, Composer.compose().u32str(1).bytes(lmsPrivateKeyParameters.getPublicKey()).build());
        }
        if (asymmetricKeyParameter instanceof HSSPrivateKeyParameters) {
            final HSSPrivateKeyParameters hssPrivateKeyParameters = (HSSPrivateKeyParameters)asymmetricKeyParameter;
            return new PrivateKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig), new DEROctetString(Composer.compose().u32str(hssPrivateKeyParameters.getL()).bytes(hssPrivateKeyParameters).build()), set, Composer.compose().u32str(hssPrivateKeyParameters.getL()).bytes(hssPrivateKeyParameters.getPublicKey().getLMSPublicKey()).build());
        }
        if (asymmetricKeyParameter instanceof XMSSPrivateKeyParameters) {
            final XMSSPrivateKeyParameters xmssPrivateKeyParameters = (XMSSPrivateKeyParameters)asymmetricKeyParameter;
            return new PrivateKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.xmss, new XMSSKeyParams(xmssPrivateKeyParameters.getParameters().getHeight(), Utils.xmssLookupTreeAlgID(xmssPrivateKeyParameters.getTreeDigest()))), xmssCreateKeyStructure(xmssPrivateKeyParameters), set);
        }
        if (asymmetricKeyParameter instanceof XMSSMTPrivateKeyParameters) {
            final XMSSMTPrivateKeyParameters xmssmtPrivateKeyParameters = (XMSSMTPrivateKeyParameters)asymmetricKeyParameter;
            return new PrivateKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.xmss_mt, new XMSSMTKeyParams(xmssmtPrivateKeyParameters.getParameters().getHeight(), xmssmtPrivateKeyParameters.getParameters().getLayers(), Utils.xmssLookupTreeAlgID(xmssmtPrivateKeyParameters.getTreeDigest()))), xmssmtCreateKeyStructure(xmssmtPrivateKeyParameters), set);
        }
        throw new IOException("key parameters not recognized");
    }
    
    private static XMSSPrivateKey xmssCreateKeyStructure(final XMSSPrivateKeyParameters xmssPrivateKeyParameters) throws IOException {
        final byte[] encoded = xmssPrivateKeyParameters.getEncoded();
        final int treeDigestSize = xmssPrivateKeyParameters.getParameters().getTreeDigestSize();
        final int height = xmssPrivateKeyParameters.getParameters().getHeight();
        final int n = 4;
        final int n2 = treeDigestSize;
        final int n3 = treeDigestSize;
        final int n4 = treeDigestSize;
        final int n5 = treeDigestSize;
        final int n6 = 0;
        final int n7 = (int)XMSSUtil.bytesToXBigEndian(encoded, n6, n);
        if (!XMSSUtil.isIndexValid(height, n7)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        final int n8 = n6 + n;
        final byte[] bytesAtOffset = XMSSUtil.extractBytesAtOffset(encoded, n8, n2);
        final int n9 = n8 + n2;
        final byte[] bytesAtOffset2 = XMSSUtil.extractBytesAtOffset(encoded, n9, n3);
        final int n10 = n9 + n3;
        final byte[] bytesAtOffset3 = XMSSUtil.extractBytesAtOffset(encoded, n10, n4);
        final int n11 = n10 + n4;
        final byte[] bytesAtOffset4 = XMSSUtil.extractBytesAtOffset(encoded, n11, n5);
        final int n12 = n11 + n5;
        final byte[] bytesAtOffset5 = XMSSUtil.extractBytesAtOffset(encoded, n12, encoded.length - n12);
        BDS bds;
        try {
            bds = (BDS)XMSSUtil.deserialize(bytesAtOffset5, BDS.class);
        }
        catch (final ClassNotFoundException ex) {
            throw new IOException("cannot parse BDS: " + ex.getMessage());
        }
        if (bds.getMaxIndex() != (1 << height) - 1) {
            return new XMSSPrivateKey(n7, bytesAtOffset, bytesAtOffset2, bytesAtOffset3, bytesAtOffset4, bytesAtOffset5, bds.getMaxIndex());
        }
        return new XMSSPrivateKey(n7, bytesAtOffset, bytesAtOffset2, bytesAtOffset3, bytesAtOffset4, bytesAtOffset5);
    }
    
    private static XMSSMTPrivateKey xmssmtCreateKeyStructure(final XMSSMTPrivateKeyParameters xmssmtPrivateKeyParameters) throws IOException {
        final byte[] encoded = xmssmtPrivateKeyParameters.getEncoded();
        final int treeDigestSize = xmssmtPrivateKeyParameters.getParameters().getTreeDigestSize();
        final int height = xmssmtPrivateKeyParameters.getParameters().getHeight();
        final int n = (height + 7) / 8;
        final int n2 = treeDigestSize;
        final int n3 = treeDigestSize;
        final int n4 = treeDigestSize;
        final int n5 = treeDigestSize;
        final int n6 = 0;
        final int n7 = (int)XMSSUtil.bytesToXBigEndian(encoded, n6, n);
        if (!XMSSUtil.isIndexValid(height, n7)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        final int n8 = n6 + n;
        final byte[] bytesAtOffset = XMSSUtil.extractBytesAtOffset(encoded, n8, n2);
        final int n9 = n8 + n2;
        final byte[] bytesAtOffset2 = XMSSUtil.extractBytesAtOffset(encoded, n9, n3);
        final int n10 = n9 + n3;
        final byte[] bytesAtOffset3 = XMSSUtil.extractBytesAtOffset(encoded, n10, n4);
        final int n11 = n10 + n4;
        final byte[] bytesAtOffset4 = XMSSUtil.extractBytesAtOffset(encoded, n11, n5);
        final int n12 = n11 + n5;
        final byte[] bytesAtOffset5 = XMSSUtil.extractBytesAtOffset(encoded, n12, encoded.length - n12);
        BDSStateMap bdsStateMap;
        try {
            bdsStateMap = (BDSStateMap)XMSSUtil.deserialize(bytesAtOffset5, BDSStateMap.class);
        }
        catch (final ClassNotFoundException ex) {
            throw new IOException("cannot parse BDSStateMap: " + ex.getMessage());
        }
        if (bdsStateMap.getMaxIndex() != (1L << height) - 1L) {
            return new XMSSMTPrivateKey(n7, bytesAtOffset, bytesAtOffset2, bytesAtOffset3, bytesAtOffset4, bytesAtOffset5, bdsStateMap.getMaxIndex());
        }
        return new XMSSMTPrivateKey(n7, bytesAtOffset, bytesAtOffset2, bytesAtOffset3, bytesAtOffset4, bytesAtOffset5);
    }
}
