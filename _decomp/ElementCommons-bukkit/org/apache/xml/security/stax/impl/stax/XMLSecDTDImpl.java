// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import java.util.Collections;
import java.util.List;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.stax.XMLSecDTD;

public class XMLSecDTDImpl extends XMLSecEventBaseImpl implements XMLSecDTD
{
    private final String dtd;
    
    public XMLSecDTDImpl(final String dtd, final XMLSecStartElement parentXmlSecStartElement) {
        this.dtd = dtd;
        this.setParentXMLSecStartElement(parentXmlSecStartElement);
    }
    
    @Override
    public String getDocumentTypeDeclaration() {
        return this.dtd;
    }
    
    @Override
    public Object getProcessedDTD() {
        return null;
    }
    
    @Override
    public List getNotations() {
        return Collections.emptyList();
    }
    
    @Override
    public List getEntities() {
        return Collections.emptyList();
    }
    
    @Override
    public int getEventType() {
        return 11;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            writer.write(this.getDocumentTypeDeclaration());
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
}
