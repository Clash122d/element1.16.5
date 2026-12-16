// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext.stax;

import java.util.List;
import javax.xml.stream.events.StartElement;

public interface XMLSecStartElement extends XMLSecEvent, StartElement
{
    XMLSecNamespace getElementNamespace();
    
    void getNamespacesFromCurrentScope(final List<XMLSecNamespace> p0);
    
    List<XMLSecNamespace> getOnElementDeclaredNamespaces();
    
    void addNamespace(final XMLSecNamespace p0);
    
    void getAttributesFromCurrentScope(final List<XMLSecAttribute> p0);
    
    List<XMLSecAttribute> getOnElementDeclaredAttributes();
    
    void addAttribute(final XMLSecAttribute p0);
    
    XMLSecStartElement asStartElement();
}
