// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.InvalidCipherTextException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Wrapper;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.SymmetricKeyUnwrapper;

public class BcSymmetricKeyUnwrapper extends SymmetricKeyUnwrapper
{
    private SecureRandom random;
    private Wrapper wrapper;
    private KeyParameter wrappingKey;
    
    public BcSymmetricKeyUnwrapper(final AlgorithmIdentifier algorithmIdentifier, final Wrapper wrapper, final KeyParameter wrappingKey) {
        super(algorithmIdentifier);
        this.wrapper = wrapper;
        this.wrappingKey = wrappingKey;
    }
    
    public BcSymmetricKeyUnwrapper setSecureRandom(final SecureRandom random) {
        this.random = random;
        return this;
    }
    
    public GenericKey generateUnwrappedKey(final AlgorithmIdentifier algorithmIdentifier, final byte[] array) throws OperatorException {
        this.wrapper.init(false, this.wrappingKey);
        try {
            return new GenericKey(algorithmIdentifier, this.wrapper.unwrap(array, 0, array.length));
        }
        catch (final InvalidCipherTextException ex) {
            throw new OperatorException("unable to unwrap key: " + ex.getMessage(), ex);
        }
    }
}
