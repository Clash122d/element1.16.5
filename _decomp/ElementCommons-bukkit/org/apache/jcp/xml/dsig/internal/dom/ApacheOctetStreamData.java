// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.io.IOException;
import org.apache.xml.security.signature.XMLSignatureInput;
import javax.xml.crypto.OctetStreamData;

public class ApacheOctetStreamData extends OctetStreamData implements ApacheData
{
    private XMLSignatureInput xi;
    
    public ApacheOctetStreamData(final XMLSignatureInput xi) throws IOException {
        super(xi.getOctetStream(), xi.getSourceURI(), xi.getMIMEType());
        this.xi = xi;
    }
    
    @Override
    public XMLSignatureInput getXMLSignatureInput() {
        return this.xi;
    }
}
