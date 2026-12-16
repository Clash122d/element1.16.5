// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECAlgorithms;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithUKM;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;

public class ECVKOAgreement
{
    private final Digest digest;
    private ECPrivateKeyParameters key;
    private BigInteger ukm;
    
    public ECVKOAgreement(final Digest digest) {
        this.digest = digest;
    }
    
    public void init(final CipherParameters cipherParameters) {
        final ParametersWithUKM parametersWithUKM = (ParametersWithUKM)cipherParameters;
        this.key = (ECPrivateKeyParameters)parametersWithUKM.getParameters();
        this.ukm = toInteger(parametersWithUKM.getUKM());
    }
    
    public int getFieldSize() {
        return (this.key.getParameters().getCurve().getFieldSize() + 7) / 8;
    }
    
    public byte[] calculateAgreement(final CipherParameters cipherParameters) {
        final ECPublicKeyParameters ecPublicKeyParameters = (ECPublicKeyParameters)cipherParameters;
        final ECDomainParameters parameters = this.key.getParameters();
        if (!parameters.equals(ecPublicKeyParameters.getParameters())) {
            throw new IllegalStateException("ECVKO public key has wrong domain parameters");
        }
        final BigInteger mod = parameters.getH().multiply(this.ukm).multiply(this.key.getD()).mod(parameters.getN());
        final ECPoint cleanPoint = ECAlgorithms.cleanPoint(parameters.getCurve(), ecPublicKeyParameters.getQ());
        if (cleanPoint.isInfinity()) {
            throw new IllegalStateException("Infinity is not a valid public key for ECDHC");
        }
        final ECPoint normalize = cleanPoint.multiply(mod).normalize();
        if (normalize.isInfinity()) {
            throw new IllegalStateException("Infinity is not a valid agreement value for ECVKO");
        }
        return this.fromPoint(normalize);
    }
    
    private static BigInteger toInteger(final byte[] array) {
        final byte[] magnitude = new byte[array.length];
        for (int i = 0; i != magnitude.length; ++i) {
            magnitude[i] = array[array.length - i - 1];
        }
        return new BigInteger(1, magnitude);
    }
    
    private byte[] fromPoint(final ECPoint ecPoint) {
        final BigInteger bigInteger = ecPoint.getAffineXCoord().toBigInteger();
        final BigInteger bigInteger2 = ecPoint.getAffineYCoord().toBigInteger();
        int n;
        if (bigInteger.toByteArray().length > 33) {
            n = 64;
        }
        else {
            n = 32;
        }
        final byte[] array = new byte[2 * n];
        final byte[] unsignedByteArray = BigIntegers.asUnsignedByteArray(n, bigInteger);
        final byte[] unsignedByteArray2 = BigIntegers.asUnsignedByteArray(n, bigInteger2);
        for (int i = 0; i != n; ++i) {
            array[i] = unsignedByteArray[n - i - 1];
        }
        for (int j = 0; j != n; ++j) {
            array[n + j] = unsignedByteArray2[n - j - 1];
        }
        this.digest.update(array, 0, array.length);
        final byte[] array2 = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(array2, 0);
        return array2;
    }
}
