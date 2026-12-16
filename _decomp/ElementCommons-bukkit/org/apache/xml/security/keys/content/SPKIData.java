// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.SignatureElementProxy;

public class SPKIData extends SignatureElementProxy implements KeyInfoContent
{
    public SPKIData(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    @Override
    public String getBaseLocalName() {
        return "SPKIData";
    }
}
