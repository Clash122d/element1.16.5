// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.jcajce;

import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

class NamedCertHelper extends CertHelper
{
    private final String providerName;
    
    NamedCertHelper(final String providerName) {
        this.providerName = providerName;
    }
    
    @Override
    protected CertificateFactory createCertificateFactory(final String type) throws CertificateException, NoSuchProviderException {
        return CertificateFactory.getInstance(type, this.providerName);
    }
}
