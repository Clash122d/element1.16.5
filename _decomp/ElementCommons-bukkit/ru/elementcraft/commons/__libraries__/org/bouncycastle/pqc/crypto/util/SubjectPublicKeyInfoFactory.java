// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSMTPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSMTKeyParams;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSMTPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.XMSSKeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.isara.IsaraObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss.XMSSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.HSSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.Composer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.LMSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.newhope.NHPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.SPHINCS256KeyParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.sphincs.SPHINCSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla.QTESLAPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class SubjectPublicKeyInfoFactory
{
    private SubjectPublicKeyInfoFactory() {
    }
    
    public static SubjectPublicKeyInfo createSubjectPublicKeyInfo(final AsymmetricKeyParameter asymmetricKeyParameter) throws IOException {
        if (asymmetricKeyParameter instanceof QTESLAPublicKeyParameters) {
            final QTESLAPublicKeyParameters qteslaPublicKeyParameters = (QTESLAPublicKeyParameters)asymmetricKeyParameter;
            return new SubjectPublicKeyInfo(Utils.qTeslaLookupAlgID(qteslaPublicKeyParameters.getSecurityCategory()), qteslaPublicKeyParameters.getPublicData());
        }
        if (asymmetricKeyParameter instanceof SPHINCSPublicKeyParameters) {
            final SPHINCSPublicKeyParameters sphincsPublicKeyParameters = (SPHINCSPublicKeyParameters)asymmetricKeyParameter;
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.sphincs256, new SPHINCS256KeyParams(Utils.sphincs256LookupTreeAlgID(sphincsPublicKeyParameters.getTreeDigest()))), sphincsPublicKeyParameters.getKeyData());
        }
        if (asymmetricKeyParameter instanceof NHPublicKeyParameters) {
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.newHope), ((NHPublicKeyParameters)asymmetricKeyParameter).getPubData());
        }
        if (asymmetricKeyParameter instanceof LMSPublicKeyParameters) {
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig), new DEROctetString(Composer.compose().u32str(1).bytes((Encodable)asymmetricKeyParameter).build()));
        }
        if (asymmetricKeyParameter instanceof HSSPublicKeyParameters) {
            final HSSPublicKeyParameters hssPublicKeyParameters = (HSSPublicKeyParameters)asymmetricKeyParameter;
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig), new DEROctetString(Composer.compose().u32str(hssPublicKeyParameters.getL()).bytes(hssPublicKeyParameters.getLMSPublicKey()).build()));
        }
        if (asymmetricKeyParameter instanceof XMSSPublicKeyParameters) {
            final XMSSPublicKeyParameters xmssPublicKeyParameters = (XMSSPublicKeyParameters)asymmetricKeyParameter;
            final byte[] publicSeed = xmssPublicKeyParameters.getPublicSeed();
            final byte[] root = xmssPublicKeyParameters.getRoot();
            final byte[] encoded = xmssPublicKeyParameters.getEncoded();
            if (encoded.length > publicSeed.length + root.length) {
                return new SubjectPublicKeyInfo(new AlgorithmIdentifier(IsaraObjectIdentifiers.id_alg_xmss), new DEROctetString(encoded));
            }
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.xmss, new XMSSKeyParams(xmssPublicKeyParameters.getParameters().getHeight(), Utils.xmssLookupTreeAlgID(xmssPublicKeyParameters.getTreeDigest()))), new XMSSPublicKey(publicSeed, root));
        }
        else {
            if (!(asymmetricKeyParameter instanceof XMSSMTPublicKeyParameters)) {
                throw new IOException("key parameters not recognized");
            }
            final XMSSMTPublicKeyParameters xmssmtPublicKeyParameters = (XMSSMTPublicKeyParameters)asymmetricKeyParameter;
            final byte[] publicSeed2 = xmssmtPublicKeyParameters.getPublicSeed();
            final byte[] root2 = xmssmtPublicKeyParameters.getRoot();
            final byte[] encoded2 = xmssmtPublicKeyParameters.getEncoded();
            if (encoded2.length > publicSeed2.length + root2.length) {
                return new SubjectPublicKeyInfo(new AlgorithmIdentifier(IsaraObjectIdentifiers.id_alg_xmssmt), new DEROctetString(encoded2));
            }
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.xmss_mt, new XMSSMTKeyParams(xmssmtPublicKeyParameters.getParameters().getHeight(), xmssmtPublicKeyParameters.getParameters().getLayers(), Utils.xmssLookupTreeAlgID(xmssmtPublicKeyParameters.getTreeDigest()))), new XMSSMTPublicKey(xmssmtPublicKeyParameters.getPublicSeed(), xmssmtPublicKeyParameters.getRoot()));
        }
    }
}
