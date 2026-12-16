// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.gmss;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.util.KeyUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.GMSSPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.ParSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.encoders.Hex;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.gmss.GMSSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.gmss.GMSSParameters;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;

public class BCGMSSPublicKey implements CipherParameters, PublicKey
{
    private static final long serialVersionUID = 1L;
    private byte[] publicKeyBytes;
    private GMSSParameters gmssParameterSet;
    private GMSSParameters gmssParams;
    
    public BCGMSSPublicKey(final byte[] publicKeyBytes, final GMSSParameters gmssParameterSet) {
        this.gmssParameterSet = gmssParameterSet;
        this.publicKeyBytes = publicKeyBytes;
    }
    
    public BCGMSSPublicKey(final GMSSPublicKeyParameters gmssPublicKeyParameters) {
        this(gmssPublicKeyParameters.getPublicKey(), gmssPublicKeyParameters.getParameters());
    }
    
    public String getAlgorithm() {
        return "GMSS";
    }
    
    public byte[] getPublicKeyBytes() {
        return this.publicKeyBytes;
    }
    
    public GMSSParameters getParameterSet() {
        return this.gmssParameterSet;
    }
    
    @Override
    public String toString() {
        String str = "GMSS public key : " + new String(Hex.encode(this.publicKeyBytes)) + "\nHeight of Trees: \n";
        for (int i = 0; i < this.gmssParameterSet.getHeightOfTrees().length; ++i) {
            str = str + "Layer " + i + " : " + this.gmssParameterSet.getHeightOfTrees()[i] + " WinternitzParameter: " + this.gmssParameterSet.getWinternitzParameter()[i] + " K: " + this.gmssParameterSet.getK()[i] + "\n";
        }
        return str;
    }
    
    public byte[] getEncoded() {
        return KeyUtil.getEncodedSubjectPublicKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.gmss, new ParSet(this.gmssParameterSet.getNumOfLayers(), this.gmssParameterSet.getHeightOfTrees(), this.gmssParameterSet.getWinternitzParameter(), this.gmssParameterSet.getK()).toASN1Primitive()), new GMSSPublicKey(this.publicKeyBytes));
    }
    
    public String getFormat() {
        return "X.509";
    }
}
