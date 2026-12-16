// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.Data;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSSignedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSTime;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSRequestInformationBuilder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.ServiceType;

public class VSDRequestBuilder extends DVCSRequestBuilder
{
    public VSDRequestBuilder() {
        super(new DVCSRequestInformationBuilder(ServiceType.VSD));
    }
    
    public void setRequestTime(final Date date) {
        this.requestInformationBuilder.setRequestTime(new DVCSTime(date));
    }
    
    public DVCSRequest build(final CMSSignedData cmsSignedData) throws DVCSException {
        try {
            return this.createDVCRequest(new Data(cmsSignedData.getEncoded()));
        }
        catch (final IOException ex) {
            throw new DVCSException("Failed to encode CMS signed data", ex);
        }
    }
}
