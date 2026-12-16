// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content;

import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.SignatureElementProxy;

public class KeyName extends SignatureElementProxy implements KeyInfoContent
{
    public KeyName(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public KeyName(final Document doc, final String keyName) {
        super(doc);
        this.addText(keyName);
    }
    
    public String getKeyName() {
        return this.getTextFromTextChild();
    }
    
    @Override
    public String getBaseLocalName() {
        return "KeyName";
    }
}
