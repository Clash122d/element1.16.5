// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc.BcSymmetricKeyUnwrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.SymmetricKeyUnwrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.KEKRecipient;

public abstract class BcKEKRecipient implements KEKRecipient
{
    private SymmetricKeyUnwrapper unwrapper;
    
    public BcKEKRecipient(final BcSymmetricKeyUnwrapper unwrapper) {
        this.unwrapper = unwrapper;
    }
    
    protected CipherParameters extractSecretKey(final AlgorithmIdentifier algorithmIdentifier, final AlgorithmIdentifier algorithmIdentifier2, final byte[] array) throws CMSException {
        try {
            return CMSUtils.getBcKey(this.unwrapper.generateUnwrappedKey(algorithmIdentifier2, array));
        }
        catch (final OperatorException ex) {
            throw new CMSException("exception unwrapping key: " + ex.getMessage(), ex);
        }
    }
}
