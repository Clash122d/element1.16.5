// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc.BcRSAAsymmetricKeyUnwrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.KeyTransRecipient;

public abstract class BcKeyTransRecipient implements KeyTransRecipient
{
    private AsymmetricKeyParameter recipientKey;
    
    public BcKeyTransRecipient(final AsymmetricKeyParameter recipientKey) {
        this.recipientKey = recipientKey;
    }
    
    protected CipherParameters extractSecretKey(final AlgorithmIdentifier algorithmIdentifier, final AlgorithmIdentifier algorithmIdentifier2, final byte[] array) throws CMSException {
        final BcRSAAsymmetricKeyUnwrapper bcRSAAsymmetricKeyUnwrapper = new BcRSAAsymmetricKeyUnwrapper(algorithmIdentifier, this.recipientKey);
        try {
            return CMSUtils.getBcKey(bcRSAAsymmetricKeyUnwrapper.generateUnwrappedKey(algorithmIdentifier2, array));
        }
        catch (final OperatorException ex) {
            throw new CMSException("exception unwrapping key: " + ex.getMessage(), ex);
        }
    }
}
