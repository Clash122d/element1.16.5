// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.jcajce;

import java.security.cert.CertificateException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentVerifierProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509ContentVerifierProviderBuilder;

public class JcaX509ContentVerifierProviderBuilder implements X509ContentVerifierProviderBuilder
{
    private JcaContentVerifierProviderBuilder builder;
    
    public JcaX509ContentVerifierProviderBuilder() {
        this.builder = new JcaContentVerifierProviderBuilder();
    }
    
    public JcaX509ContentVerifierProviderBuilder setProvider(final Provider provider) {
        this.builder.setProvider(provider);
        return this;
    }
    
    public JcaX509ContentVerifierProviderBuilder setProvider(final String provider) {
        this.builder.setProvider(provider);
        return this;
    }
    
    public ContentVerifierProvider build(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws OperatorCreationException {
        return this.builder.build(subjectPublicKeyInfo);
    }
    
    public ContentVerifierProvider build(final X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        try {
            return this.builder.build(x509CertificateHolder);
        }
        catch (final CertificateException ex) {
            throw new OperatorCreationException("Unable to process certificate: " + ex.getMessage(), ex);
        }
    }
}
