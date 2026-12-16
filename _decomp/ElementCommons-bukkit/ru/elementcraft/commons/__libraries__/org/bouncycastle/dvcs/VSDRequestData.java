// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.Data;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSSignedData;

public class VSDRequestData extends DVCSRequestData
{
    private CMSSignedData doc;
    
    VSDRequestData(final Data data) throws DVCSConstructionException {
        super(data);
        this.initDocument();
    }
    
    private void initDocument() throws DVCSConstructionException {
        if (this.doc == null) {
            if (this.data.getMessage() == null) {
                throw new DVCSConstructionException("DVCSRequest.data.message should be specified for VSD service");
            }
            try {
                this.doc = new CMSSignedData(this.data.getMessage().getOctets());
            }
            catch (final CMSException ex) {
                throw new DVCSConstructionException("Can't read CMS SignedData from input", ex);
            }
        }
    }
    
    public byte[] getMessage() {
        return this.data.getMessage().getOctets();
    }
    
    public CMSSignedData getParsedMessage() {
        return this.doc;
    }
}
