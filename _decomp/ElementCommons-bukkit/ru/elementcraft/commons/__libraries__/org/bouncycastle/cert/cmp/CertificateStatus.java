// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.cmp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculatorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp.PKIStatusInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp.CertStatus;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;

public class CertificateStatus
{
    private DigestAlgorithmIdentifierFinder digestAlgFinder;
    private CertStatus certStatus;
    
    CertificateStatus(final DigestAlgorithmIdentifierFinder digestAlgFinder, final CertStatus certStatus) {
        this.digestAlgFinder = digestAlgFinder;
        this.certStatus = certStatus;
    }
    
    public PKIStatusInfo getStatusInfo() {
        return this.certStatus.getStatusInfo();
    }
    
    public BigInteger getCertRequestID() {
        return this.certStatus.getCertReqId().getValue();
    }
    
    public boolean isVerified(final X509CertificateHolder x509CertificateHolder, final DigestCalculatorProvider digestCalculatorProvider) throws CMPException {
        final AlgorithmIdentifier find = this.digestAlgFinder.find(x509CertificateHolder.toASN1Structure().getSignatureAlgorithm());
        if (find == null) {
            throw new CMPException("cannot find algorithm for digest from signature");
        }
        DigestCalculator value;
        try {
            value = digestCalculatorProvider.get(find);
        }
        catch (final OperatorCreationException ex) {
            throw new CMPException("unable to create digester: " + ex.getMessage(), ex);
        }
        CMPUtil.derEncodeToStream(x509CertificateHolder.toASN1Structure(), value.getOutputStream());
        return Arrays.areEqual(this.certStatus.getCertHash().getOctets(), value.getDigest());
    }
}
