// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.mceliece;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece.McEliecePrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece.McEliecePublicKeyParameters;
import java.security.KeyPair;
import java.security.InvalidAlgorithmParameterException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece.McElieceKeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece.McElieceParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.spec.McElieceKeyGenParameterSpec;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece.McElieceKeyPairGenerator;
import java.security.KeyPairGenerator;

public class McElieceKeyPairGeneratorSpi extends KeyPairGenerator
{
    McElieceKeyPairGenerator kpg;
    
    public McElieceKeyPairGeneratorSpi() {
        super("McEliece");
    }
    
    @Override
    public void initialize(final AlgorithmParameterSpec algorithmParameterSpec, final SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        this.kpg = new McElieceKeyPairGenerator();
        final McElieceKeyGenParameterSpec mcElieceKeyGenParameterSpec = (McElieceKeyGenParameterSpec)algorithmParameterSpec;
        this.kpg.init(new McElieceKeyGenerationParameters(secureRandom, new McElieceParameters(mcElieceKeyGenParameterSpec.getM(), mcElieceKeyGenParameterSpec.getT())));
    }
    
    @Override
    public void initialize(final int n, final SecureRandom secureRandom) {
        final McElieceKeyGenParameterSpec mcElieceKeyGenParameterSpec = new McElieceKeyGenParameterSpec();
        try {
            this.initialize(mcElieceKeyGenParameterSpec, secureRandom);
        }
        catch (final InvalidAlgorithmParameterException ex) {}
    }
    
    @Override
    public KeyPair generateKeyPair() {
        final AsymmetricCipherKeyPair generateKeyPair = this.kpg.generateKeyPair();
        return new KeyPair(new BCMcEliecePublicKey((McEliecePublicKeyParameters)generateKeyPair.getPublic()), new BCMcEliecePrivateKey((McEliecePrivateKeyParameters)generateKeyPair.getPrivate()));
    }
}
