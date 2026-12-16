// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.dh;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.DHParametersGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider.BouncyCastleProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Integers;
import java.security.KeyPair;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.DHDomainParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;
import java.security.InvalidAlgorithmParameterException;
import javax.crypto.spec.DHParameterSpec;
import java.security.spec.AlgorithmParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoServicesRegistrar;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.DHBasicKeyPairGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHKeyGenerationParameters;
import java.util.Hashtable;
import java.security.KeyPairGenerator;

public class KeyPairGeneratorSpi extends KeyPairGenerator
{
    private static Hashtable params;
    private static Object lock;
    DHKeyGenerationParameters param;
    DHBasicKeyPairGenerator engine;
    int strength;
    SecureRandom random;
    boolean initialised;
    
    public KeyPairGeneratorSpi() {
        super("DH");
        this.engine = new DHBasicKeyPairGenerator();
        this.strength = 2048;
        this.random = CryptoServicesRegistrar.getSecureRandom();
        this.initialised = false;
    }
    
    @Override
    public void initialize(final int strength, final SecureRandom random) {
        this.strength = strength;
        this.random = random;
        this.initialised = false;
    }
    
    @Override
    public void initialize(final AlgorithmParameterSpec algorithmParameterSpec, final SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof DHParameterSpec)) {
            throw new InvalidAlgorithmParameterException("parameter object not a DHParameterSpec");
        }
        final DHParameterSpec dhParameterSpec = (DHParameterSpec)algorithmParameterSpec;
        try {
            this.param = this.convertParams(secureRandom, dhParameterSpec);
        }
        catch (final IllegalArgumentException cause) {
            throw new InvalidAlgorithmParameterException(cause.getMessage(), cause);
        }
        this.engine.init(this.param);
        this.initialised = true;
    }
    
    private DHKeyGenerationParameters convertParams(final SecureRandom secureRandom, final DHParameterSpec dhParameterSpec) {
        if (dhParameterSpec instanceof DHDomainParameterSpec) {
            return new DHKeyGenerationParameters(secureRandom, ((DHDomainParameterSpec)dhParameterSpec).getDomainParameters());
        }
        return new DHKeyGenerationParameters(secureRandom, new DHParameters(dhParameterSpec.getP(), dhParameterSpec.getG(), null, dhParameterSpec.getL()));
    }
    
    @Override
    public KeyPair generateKeyPair() {
        if (!this.initialised) {
            final Integer value = Integers.valueOf(this.strength);
            if (KeyPairGeneratorSpi.params.containsKey(value)) {
                this.param = (DHKeyGenerationParameters)KeyPairGeneratorSpi.params.get(value);
            }
            else {
                final DHParameterSpec dhDefaultParameters = BouncyCastleProvider.CONFIGURATION.getDHDefaultParameters(this.strength);
                if (dhDefaultParameters != null) {
                    this.param = this.convertParams(this.random, dhDefaultParameters);
                }
                else {
                    synchronized (KeyPairGeneratorSpi.lock) {
                        if (KeyPairGeneratorSpi.params.containsKey(value)) {
                            this.param = (DHKeyGenerationParameters)KeyPairGeneratorSpi.params.get(value);
                        }
                        else {
                            final DHParametersGenerator dhParametersGenerator = new DHParametersGenerator();
                            dhParametersGenerator.init(this.strength, PrimeCertaintyCalculator.getDefaultCertainty(this.strength), this.random);
                            this.param = new DHKeyGenerationParameters(this.random, dhParametersGenerator.generateParameters());
                            KeyPairGeneratorSpi.params.put(value, this.param);
                        }
                    }
                }
            }
            this.engine.init(this.param);
            this.initialised = true;
        }
        final AsymmetricCipherKeyPair generateKeyPair = this.engine.generateKeyPair();
        return new KeyPair(new BCDHPublicKey((DHPublicKeyParameters)generateKeyPair.getPublic()), new BCDHPrivateKey((DHPrivateKeyParameters)generateKeyPair.getPrivate()));
    }
    
    static {
        KeyPairGeneratorSpi.params = new Hashtable();
        KeyPairGeneratorSpi.lock = new Object();
    }
}
