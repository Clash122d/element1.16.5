// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.Data;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSTime;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extension;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.TargetEtcChain;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.CertEtcToken;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSRequestInformationBuilder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.ServiceType;
import java.util.List;

public class VPKCRequestBuilder extends DVCSRequestBuilder
{
    private List chains;
    
    public VPKCRequestBuilder() {
        super(new DVCSRequestInformationBuilder(ServiceType.VPKC));
        this.chains = new ArrayList();
    }
    
    public void addTargetChain(final X509CertificateHolder x509CertificateHolder) {
        this.chains.add(new TargetEtcChain(new CertEtcToken(0, x509CertificateHolder.toASN1Structure())));
    }
    
    public void addTargetChain(final Extension extension) {
        this.chains.add(new TargetEtcChain(new CertEtcToken(extension)));
    }
    
    public void addTargetChain(final TargetChain targetChain) {
        this.chains.add(targetChain.toASN1Structure());
    }
    
    public void setRequestTime(final Date date) {
        this.requestInformationBuilder.setRequestTime(new DVCSTime(date));
    }
    
    public DVCSRequest build() throws DVCSException {
        return this.createDVCRequest(new Data(this.chains.toArray(new TargetEtcChain[this.chains.size()])));
    }
}
