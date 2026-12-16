// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.InvalidCipherTextException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.AsymmetricKeyWrapper;

public abstract class BcAsymmetricKeyWrapper extends AsymmetricKeyWrapper
{
    private AsymmetricKeyParameter publicKey;
    private SecureRandom random;
    
    public BcAsymmetricKeyWrapper(final AlgorithmIdentifier algorithmIdentifier, final AsymmetricKeyParameter publicKey) {
        super(algorithmIdentifier);
        this.publicKey = publicKey;
    }
    
    public BcAsymmetricKeyWrapper setSecureRandom(final SecureRandom random) {
        this.random = random;
        return this;
    }
    
    public byte[] generateWrappedKey(final GenericKey genericKey) throws OperatorException {
        final AsymmetricBlockCipher asymmetricWrapper = this.createAsymmetricWrapper(this.getAlgorithmIdentifier().getAlgorithm());
        CipherParameters publicKey = this.publicKey;
        if (this.random != null) {
            publicKey = new ParametersWithRandom(publicKey, this.random);
        }
        try {
            final byte[] keyBytes = OperatorUtils.getKeyBytes(genericKey);
            asymmetricWrapper.init(true, publicKey);
            return asymmetricWrapper.processBlock(keyBytes, 0, keyBytes.length);
        }
        catch (final InvalidCipherTextException ex) {
            throw new OperatorException("unable to encrypt contents key", ex);
        }
    }
    
    protected abstract AsymmetricBlockCipher createAsymmetricWrapper(final ASN1ObjectIdentifier p0);
}
