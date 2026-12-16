// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.Data;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSRequestInformationBuilder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.ServiceType;

public class CPDRequestBuilder extends DVCSRequestBuilder
{
    public CPDRequestBuilder() {
        super(new DVCSRequestInformationBuilder(ServiceType.CPD));
    }
    
    public DVCSRequest build(final byte[] array) throws DVCSException {
        return this.createDVCRequest(new Data(array));
    }
}
