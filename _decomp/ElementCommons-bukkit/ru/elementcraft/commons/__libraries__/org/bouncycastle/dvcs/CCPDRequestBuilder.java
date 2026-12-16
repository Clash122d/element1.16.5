// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.Data;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSRequestInformationBuilder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.ServiceType;

public class CCPDRequestBuilder extends DVCSRequestBuilder
{
    public CCPDRequestBuilder() {
        super(new DVCSRequestInformationBuilder(ServiceType.CCPD));
    }
    
    public DVCSRequest build(final MessageImprint messageImprint) throws DVCSException {
        return this.createDVCRequest(new Data(messageImprint.toASN1Structure()));
    }
}
