// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.AsymmetricKeyWrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc.BcAsymmetricKeyWrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.KeyTransRecipientInfoGenerator;

public abstract class BcKeyTransRecipientInfoGenerator extends KeyTransRecipientInfoGenerator
{
    public BcKeyTransRecipientInfoGenerator(final X509CertificateHolder x509CertificateHolder, final BcAsymmetricKeyWrapper bcAsymmetricKeyWrapper) {
        super(new IssuerAndSerialNumber(x509CertificateHolder.toASN1Structure()), bcAsymmetricKeyWrapper);
    }
    
    public BcKeyTransRecipientInfoGenerator(final byte[] array, final BcAsymmetricKeyWrapper bcAsymmetricKeyWrapper) {
        super(array, bcAsymmetricKeyWrapper);
    }
}
