// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHKeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;

public class DHBasicKeyPairGenerator implements AsymmetricCipherKeyPairGenerator
{
    private DHKeyGenerationParameters param;
    
    public void init(final KeyGenerationParameters keyGenerationParameters) {
        this.param = (DHKeyGenerationParameters)keyGenerationParameters;
    }
    
    public AsymmetricCipherKeyPair generateKeyPair() {
        final DHKeyGeneratorHelper instance = DHKeyGeneratorHelper.INSTANCE;
        final DHParameters parameters = this.param.getParameters();
        final BigInteger calculatePrivate = instance.calculatePrivate(parameters, this.param.getRandom());
        return new AsymmetricCipherKeyPair(new DHPublicKeyParameters(instance.calculatePublic(parameters, calculatePrivate), parameters), new DHPrivateKeyParameters(calculatePrivate, parameters));
    }
}
