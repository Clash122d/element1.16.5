// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content;

import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.SignatureElementProxy;

public class MgmtData extends SignatureElementProxy implements KeyInfoContent
{
    public MgmtData(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public MgmtData(final Document doc, final String mgmtData) {
        super(doc);
        this.addText(mgmtData);
    }
    
    public String getMgmtData() {
        return this.getTextFromTextChild();
    }
    
    @Override
    public String getBaseLocalName() {
        return "MgmtData";
    }
}
