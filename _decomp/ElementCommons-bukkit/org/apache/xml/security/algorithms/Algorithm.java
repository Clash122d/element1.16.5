// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.algorithms;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.SignatureElementProxy;

public abstract class Algorithm extends SignatureElementProxy
{
    public Algorithm(final Document doc, final String algorithmURI) {
        super(doc);
        this.setAlgorithmURI(algorithmURI);
    }
    
    public Algorithm(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public String getAlgorithmURI() {
        return this.getLocalAttribute("Algorithm");
    }
    
    protected void setAlgorithmURI(final String algorithmURI) {
        if (algorithmURI != null) {
            this.setLocalAttribute("Algorithm", algorithmURI);
        }
    }
}
