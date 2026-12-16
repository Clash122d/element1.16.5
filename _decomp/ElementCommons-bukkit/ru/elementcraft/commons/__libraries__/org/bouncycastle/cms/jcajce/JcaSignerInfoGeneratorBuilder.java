// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce;

import java.security.cert.CertificateEncodingException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import java.security.cert.X509Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.SignerInfoGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentSigner;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSAttributeTableGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSSignatureEncryptionAlgorithmFinder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.DefaultCMSSignatureEncryptionAlgorithmFinder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculatorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.SignerInfoGeneratorBuilder;

public class JcaSignerInfoGeneratorBuilder
{
    private SignerInfoGeneratorBuilder builder;
    
    public JcaSignerInfoGeneratorBuilder(final DigestCalculatorProvider digestCalculatorProvider) {
        this(digestCalculatorProvider, new DefaultCMSSignatureEncryptionAlgorithmFinder());
    }
    
    public JcaSignerInfoGeneratorBuilder(final DigestCalculatorProvider digestCalculatorProvider, final CMSSignatureEncryptionAlgorithmFinder cmsSignatureEncryptionAlgorithmFinder) {
        this.builder = new SignerInfoGeneratorBuilder(digestCalculatorProvider, cmsSignatureEncryptionAlgorithmFinder);
    }
    
    public JcaSignerInfoGeneratorBuilder setDirectSignature(final boolean directSignature) {
        this.builder.setDirectSignature(directSignature);
        return this;
    }
    
    public JcaSignerInfoGeneratorBuilder setSignedAttributeGenerator(final CMSAttributeTableGenerator signedAttributeGenerator) {
        this.builder.setSignedAttributeGenerator(signedAttributeGenerator);
        return this;
    }
    
    public JcaSignerInfoGeneratorBuilder setUnsignedAttributeGenerator(final CMSAttributeTableGenerator unsignedAttributeGenerator) {
        this.builder.setUnsignedAttributeGenerator(unsignedAttributeGenerator);
        return this;
    }
    
    public SignerInfoGenerator build(final ContentSigner contentSigner, final X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        return this.builder.build(contentSigner, x509CertificateHolder);
    }
    
    public SignerInfoGenerator build(final ContentSigner contentSigner, final byte[] array) throws OperatorCreationException {
        return this.builder.build(contentSigner, array);
    }
    
    public SignerInfoGenerator build(final ContentSigner contentSigner, final X509Certificate x509Certificate) throws OperatorCreationException, CertificateEncodingException {
        return this.build(contentSigner, new JcaX509CertificateHolder(x509Certificate));
    }
}
