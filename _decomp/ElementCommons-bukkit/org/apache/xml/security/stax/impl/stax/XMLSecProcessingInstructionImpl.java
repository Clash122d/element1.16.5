// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.stax.XMLSecProcessingInstruction;

public class XMLSecProcessingInstructionImpl extends XMLSecEventBaseImpl implements XMLSecProcessingInstruction
{
    private final String data;
    private final String target;
    
    public XMLSecProcessingInstructionImpl(final String target, final String data, final XMLSecStartElement parentXmlSecStartElement) {
        this.target = target;
        this.data = data;
        this.setParentXMLSecStartElement(parentXmlSecStartElement);
    }
    
    @Override
    public String getTarget() {
        return this.target;
    }
    
    @Override
    public String getData() {
        return this.data;
    }
    
    @Override
    public int getEventType() {
        return 3;
    }
    
    @Override
    public boolean isProcessingInstruction() {
        return true;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            writer.write("<?");
            writer.write(this.getTarget());
            final String data = this.getData();
            if (data != null && !data.isEmpty()) {
                writer.write(32);
                writer.write(data);
            }
            writer.write("?>");
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
}
