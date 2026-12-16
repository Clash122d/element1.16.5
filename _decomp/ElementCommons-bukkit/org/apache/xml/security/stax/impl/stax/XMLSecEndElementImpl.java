// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import javax.xml.stream.events.EndElement;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import java.util.Iterator;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.stax.XMLSecEndElement;

public class XMLSecEndElementImpl extends XMLSecEventBaseImpl implements XMLSecEndElement
{
    private final QName elementName;
    
    public XMLSecEndElementImpl(final QName elementName, final XMLSecStartElement parentXmlSecStartElement) {
        this.elementName = elementName;
        this.setParentXMLSecStartElement(parentXmlSecStartElement);
    }
    
    @Override
    public QName getName() {
        return this.elementName;
    }
    
    @Override
    public Iterator getNamespaces() {
        return XMLSecEventBaseImpl.getEmptyIterator();
    }
    
    @Override
    public int getEventType() {
        return 2;
    }
    
    @Override
    public boolean isEndElement() {
        return true;
    }
    
    @Override
    public XMLSecEndElement asEndElement() {
        return this;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            writer.write("</");
            final String prefix = this.getName().getPrefix();
            if (prefix != null && !prefix.isEmpty()) {
                writer.write(this.getName().getPrefix());
                writer.write(58);
            }
            writer.write(this.getName().getLocalPart());
            writer.write(62);
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
}
