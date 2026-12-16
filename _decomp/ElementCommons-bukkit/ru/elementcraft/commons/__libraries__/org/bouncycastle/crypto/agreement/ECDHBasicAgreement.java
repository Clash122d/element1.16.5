// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECConstants;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECAlgorithms;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPublicKeyParameters;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BasicAgreement;

public class ECDHBasicAgreement implements BasicAgreement
{
    private ECPrivateKeyParameters key;
    
    public void init(final CipherParameters cipherParameters) {
        this.key = (ECPrivateKeyParameters)cipherParameters;
    }
    
    public int getFieldSize() {
        return (this.key.getParameters().getCurve().getFieldSize() + 7) / 8;
    }
    
    public BigInteger calculateAgreement(final CipherParameters cipherParameters) {
        final ECPublicKeyParameters ecPublicKeyParameters = (ECPublicKeyParameters)cipherParameters;
        final ECDomainParameters parameters = this.key.getParameters();
        if (!parameters.equals(ecPublicKeyParameters.getParameters())) {
            throw new IllegalStateException("ECDH public key has wrong domain parameters");
        }
        BigInteger val = this.key.getD();
        ECPoint ecPoint = ECAlgorithms.cleanPoint(parameters.getCurve(), ecPublicKeyParameters.getQ());
        if (ecPoint.isInfinity()) {
            throw new IllegalStateException("Infinity is not a valid public key for ECDH");
        }
        final BigInteger h = parameters.getH();
        if (!h.equals(ECConstants.ONE)) {
            val = parameters.getHInv().multiply(val).mod(parameters.getN());
            ecPoint = ECAlgorithms.referenceMultiply(ecPoint, h);
        }
        final ECPoint normalize = ecPoint.multiply(val).normalize();
        if (normalize.isInfinity()) {
            throw new IllegalStateException("Infinity is not a valid agreement value for ECDH");
        }
        return normalize.getAffineXCoord().toBigInteger();
    }
}
