// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.KEKRecipientInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.RecipientInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.SymmetricKeyWrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.KEKIdentifier;

public abstract class KEKRecipientInfoGenerator implements RecipientInfoGenerator
{
    private final KEKIdentifier kekIdentifier;
    protected final SymmetricKeyWrapper wrapper;
    
    protected KEKRecipientInfoGenerator(final KEKIdentifier kekIdentifier, final SymmetricKeyWrapper wrapper) {
        this.kekIdentifier = kekIdentifier;
        this.wrapper = wrapper;
    }
    
    public final RecipientInfo generate(final GenericKey genericKey) throws CMSException {
        try {
            return new RecipientInfo(new KEKRecipientInfo(this.kekIdentifier, this.wrapper.getAlgorithmIdentifier(), new DEROctetString(this.wrapper.generateWrappedKey(genericKey))));
        }
        catch (final OperatorException ex) {
            throw new CMSException("exception wrapping content key: " + ex.getMessage(), ex);
        }
    }
}
