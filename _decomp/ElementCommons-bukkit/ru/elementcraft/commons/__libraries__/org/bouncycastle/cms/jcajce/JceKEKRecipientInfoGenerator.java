// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce;

import java.security.SecureRandom;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.OtherKeyAttribute;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1GeneralizedTime;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.SymmetricKeyWrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce.JceSymmetricKeyWrapper;
import javax.crypto.SecretKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.KEKIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.KEKRecipientInfoGenerator;

public class JceKEKRecipientInfoGenerator extends KEKRecipientInfoGenerator
{
    public JceKEKRecipientInfoGenerator(final KEKIdentifier kekIdentifier, final SecretKey secretKey) {
        super(kekIdentifier, new JceSymmetricKeyWrapper(secretKey));
    }
    
    public JceKEKRecipientInfoGenerator(final byte[] array, final SecretKey secretKey) {
        this(new KEKIdentifier(array, null, null), secretKey);
    }
    
    public JceKEKRecipientInfoGenerator setProvider(final Provider provider) {
        ((JceSymmetricKeyWrapper)this.wrapper).setProvider(provider);
        return this;
    }
    
    public JceKEKRecipientInfoGenerator setProvider(final String provider) {
        ((JceSymmetricKeyWrapper)this.wrapper).setProvider(provider);
        return this;
    }
    
    public JceKEKRecipientInfoGenerator setSecureRandom(final SecureRandom secureRandom) {
        ((JceSymmetricKeyWrapper)this.wrapper).setSecureRandom(secureRandom);
        return this;
    }
}
