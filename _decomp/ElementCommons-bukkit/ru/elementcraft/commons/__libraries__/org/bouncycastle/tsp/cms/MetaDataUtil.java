// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.Attributes;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1String;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.MetaData;

class MetaDataUtil
{
    private final MetaData metaData;
    
    MetaDataUtil(final MetaData metaData) {
        this.metaData = metaData;
    }
    
    void initialiseMessageImprintDigestCalculator(final DigestCalculator digestCalculator) throws CMSException {
        if (this.metaData != null && this.metaData.isHashProtected()) {
            try {
                digestCalculator.getOutputStream().write(this.metaData.getEncoded("DER"));
            }
            catch (final IOException ex) {
                throw new CMSException("unable to initialise calculator from metaData: " + ex.getMessage(), ex);
            }
        }
    }
    
    String getFileName() {
        if (this.metaData != null) {
            return this.convertString(this.metaData.getFileName());
        }
        return null;
    }
    
    String getMediaType() {
        if (this.metaData != null) {
            return this.convertString(this.metaData.getMediaType());
        }
        return null;
    }
    
    Attributes getOtherMetaData() {
        if (this.metaData != null) {
            return this.metaData.getOtherMetaData();
        }
        return null;
    }
    
    private String convertString(final ASN1String asn1String) {
        if (asn1String != null) {
            return asn1String.toString();
        }
        return null;
    }
}
