// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.cmp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp.CertConfirmContent;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp.CertStatus;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculatorProvider;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DefaultDigestAlgorithmIdentifierFinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;

public class CertificateConfirmationContentBuilder
{
    private DigestAlgorithmIdentifierFinder digestAlgFinder;
    private List acceptedCerts;
    private List acceptedReqIds;
    
    public CertificateConfirmationContentBuilder() {
        this(new DefaultDigestAlgorithmIdentifierFinder());
    }
    
    public CertificateConfirmationContentBuilder(final DigestAlgorithmIdentifierFinder digestAlgFinder) {
        this.acceptedCerts = new ArrayList();
        this.acceptedReqIds = new ArrayList();
        this.digestAlgFinder = digestAlgFinder;
    }
    
    public CertificateConfirmationContentBuilder addAcceptedCertificate(final X509CertificateHolder x509CertificateHolder, final BigInteger bigInteger) {
        this.acceptedCerts.add(x509CertificateHolder);
        this.acceptedReqIds.add(bigInteger);
        return this;
    }
    
    public CertificateConfirmationContent build(final DigestCalculatorProvider digestCalculatorProvider) throws CMPException {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        for (int i = 0; i != this.acceptedCerts.size(); ++i) {
            final X509CertificateHolder x509CertificateHolder = this.acceptedCerts.get(i);
            final BigInteger bigInteger = this.acceptedReqIds.get(i);
            final AlgorithmIdentifier find = this.digestAlgFinder.find(x509CertificateHolder.toASN1Structure().getSignatureAlgorithm());
            if (find == null) {
                throw new CMPException("cannot find algorithm for digest from signature");
            }
            DigestCalculator value;
            try {
                value = digestCalculatorProvider.get(find);
            }
            catch (final OperatorCreationException ex) {
                throw new CMPException("unable to create digest: " + ex.getMessage(), ex);
            }
            CMPUtil.derEncodeToStream(x509CertificateHolder.toASN1Structure(), value.getOutputStream());
            asn1EncodableVector.add(new CertStatus(value.getDigest(), bigInteger));
        }
        return new CertificateConfirmationContent(CertConfirmContent.getInstance(new DERSequence(asn1EncodableVector)), this.digestAlgFinder);
    }
}
