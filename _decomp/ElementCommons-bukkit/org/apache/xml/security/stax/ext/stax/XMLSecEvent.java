// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext.stax;

import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.Characters;
import javax.xml.namespace.QName;
import java.util.List;
import javax.xml.stream.events.XMLEvent;

public interface XMLSecEvent extends XMLEvent
{
    void setParentXMLSecStartElement(final XMLSecStartElement p0);
    
    XMLSecStartElement getParentXMLSecStartElement();
    
    int getDocumentLevel();
    
    void getElementPath(final List<QName> p0);
    
    List<QName> getElementPath();
    
    XMLSecStartElement getStartElementAtLevel(final int p0);
    
    XMLSecStartElement asStartElement();
    
    XMLSecEndElement asEndElement();
    
    XMLSecCharacters asCharacters();
}
