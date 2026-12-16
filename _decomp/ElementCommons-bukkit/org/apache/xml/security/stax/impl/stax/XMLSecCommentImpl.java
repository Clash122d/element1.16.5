// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.stax.XMLSecComment;

public class XMLSecCommentImpl extends XMLSecEventBaseImpl implements XMLSecComment
{
    private final String text;
    
    public XMLSecCommentImpl(final String text, final XMLSecStartElement parentXmlSecStartElement) {
        this.text = text;
        this.setParentXMLSecStartElement(parentXmlSecStartElement);
    }
    
    @Override
    public String getText() {
        return this.text;
    }
    
    @Override
    public int getEventType() {
        return 5;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            writer.write("<!--");
            writer.write(this.getText());
            writer.write("-->");
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
}
