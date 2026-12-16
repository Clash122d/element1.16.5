// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import java.util.Collection;
import java.util.ArrayList;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import javax.xml.namespace.QName;
import java.util.List;

public abstract class AbstractElementSecurityEvent extends SecurityEvent
{
    private List<QName> elementPath;
    private XMLSecEvent xmlSecEvent;
    
    public AbstractElementSecurityEvent(final SecurityEventConstants.Event securityEventType) {
        super(securityEventType);
    }
    
    public List<QName> getElementPath() {
        return this.elementPath;
    }
    
    public void setElementPath(final List<QName> elementPath) {
        this.elementPath = new ArrayList<QName>(elementPath);
    }
    
    public XMLSecEvent getXmlSecEvent() {
        return this.xmlSecEvent;
    }
    
    public void setXmlSecEvent(final XMLSecEvent xmlSecEvent) {
        this.xmlSecEvent = xmlSecEvent;
    }
}
