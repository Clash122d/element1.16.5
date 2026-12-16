// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import org.apache.xml.security.stax.ext.stax.XMLSecEndDocument;

public class XMLSecEndDocumentImpl extends XMLSecEventBaseImpl implements XMLSecEndDocument
{
    @Override
    public int getEventType() {
        return 8;
    }
    
    @Override
    public boolean isEndDocument() {
        return true;
    }
    
    @Override
    public XMLSecEndDocument asEndEndDocument() {
        return this;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
    }
}
