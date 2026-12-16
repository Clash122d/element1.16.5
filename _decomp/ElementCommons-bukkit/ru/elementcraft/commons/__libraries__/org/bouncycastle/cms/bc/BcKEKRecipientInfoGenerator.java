// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.OtherKeyAttribute;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1GeneralizedTime;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.SymmetricKeyWrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc.BcSymmetricKeyWrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.KEKIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.KEKRecipientInfoGenerator;

public class BcKEKRecipientInfoGenerator extends KEKRecipientInfoGenerator
{
    public BcKEKRecipientInfoGenerator(final KEKIdentifier kekIdentifier, final BcSymmetricKeyWrapper bcSymmetricKeyWrapper) {
        super(kekIdentifier, bcSymmetricKeyWrapper);
    }
    
    public BcKEKRecipientInfoGenerator(final byte[] array, final BcSymmetricKeyWrapper bcSymmetricKeyWrapper) {
        this(new KEKIdentifier(array, null, null), bcSymmetricKeyWrapper);
    }
}
