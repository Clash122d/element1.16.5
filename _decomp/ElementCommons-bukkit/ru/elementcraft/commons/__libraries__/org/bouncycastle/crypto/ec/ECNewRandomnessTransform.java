// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.FixedPointCombMultiplier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECMultiplier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECAlgorithms;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoServicesRegistrar;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import java.math.BigInteger;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPublicKeyParameters;

public class ECNewRandomnessTransform implements ECPairFactorTransform
{
    private ECPublicKeyParameters key;
    private SecureRandom random;
    private BigInteger lastK;
    
    public void init(final CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithRandom) {
            final ParametersWithRandom parametersWithRandom = (ParametersWithRandom)cipherParameters;
            if (!(parametersWithRandom.getParameters() instanceof ECPublicKeyParameters)) {
                throw new IllegalArgumentException("ECPublicKeyParameters are required for new randomness transform.");
            }
            this.key = (ECPublicKeyParameters)parametersWithRandom.getParameters();
            this.random = parametersWithRandom.getRandom();
        }
        else {
            if (!(cipherParameters instanceof ECPublicKeyParameters)) {
                throw new IllegalArgumentException("ECPublicKeyParameters are required for new randomness transform.");
            }
            this.key = (ECPublicKeyParameters)cipherParameters;
            this.random = CryptoServicesRegistrar.getSecureRandom();
        }
    }
    
    public ECPair transform(final ECPair ecPair) {
        if (this.key == null) {
            throw new IllegalStateException("ECNewRandomnessTransform not initialised");
        }
        final ECDomainParameters parameters = this.key.getParameters();
        final BigInteger n = parameters.getN();
        final ECMultiplier basePointMultiplier = this.createBasePointMultiplier();
        final BigInteger generateK = ECUtil.generateK(n, this.random);
        final ECPoint[] array = { basePointMultiplier.multiply(parameters.getG(), generateK).add(ECAlgorithms.cleanPoint(parameters.getCurve(), ecPair.getX())), this.key.getQ().multiply(generateK).add(ECAlgorithms.cleanPoint(parameters.getCurve(), ecPair.getY())) };
        parameters.getCurve().normalizeAll(array);
        this.lastK = generateK;
        return new ECPair(array[0], array[1]);
    }
    
    public BigInteger getTransformValue() {
        return this.lastK;
    }
    
    protected ECMultiplier createBasePointMultiplier() {
        return new FixedPointCombMultiplier();
    }
}
