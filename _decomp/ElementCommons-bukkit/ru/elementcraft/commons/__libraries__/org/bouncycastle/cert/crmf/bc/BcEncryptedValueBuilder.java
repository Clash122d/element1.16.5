// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf.bc;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.PrivateKeyInfoFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf.CRMFException;
import java.security.cert.CertificateEncodingException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.EncryptedValue;
import java.security.cert.X509Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OutputEncryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.KeyWrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf.EncryptedValueBuilder;

public class BcEncryptedValueBuilder extends EncryptedValueBuilder
{
    public BcEncryptedValueBuilder(final KeyWrapper keyWrapper, final OutputEncryptor outputEncryptor) {
        super(keyWrapper, outputEncryptor);
    }
    
    public EncryptedValue build(final X509Certificate x509Certificate) throws CertificateEncodingException, CRMFException {
        return this.build(new JcaX509CertificateHolder(x509Certificate));
    }
    
    public EncryptedValue build(final AsymmetricKeyParameter asymmetricKeyParameter) throws CRMFException, IOException {
        return this.build(PrivateKeyInfoFactory.createPrivateKeyInfo(asymmetricKeyParameter));
    }
}
