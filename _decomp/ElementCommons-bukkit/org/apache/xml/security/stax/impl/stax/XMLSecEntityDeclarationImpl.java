// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import org.apache.xml.security.stax.ext.stax.XMLSecEntityDeclaration;

public class XMLSecEntityDeclarationImpl extends XMLSecEventBaseImpl implements XMLSecEntityDeclaration
{
    private String name;
    
    public XMLSecEntityDeclarationImpl(final String name) {
        this.name = name;
    }
    
    @Override
    public String getPublicId() {
        return null;
    }
    
    @Override
    public String getSystemId() {
        return null;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String getNotationName() {
        return null;
    }
    
    @Override
    public String getReplacementText() {
        return null;
    }
    
    @Override
    public String getBaseURI() {
        return null;
    }
    
    @Override
    public int getEventType() {
        return 15;
    }
    
    @Override
    public boolean isEntityReference() {
        return true;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            writer.write("<!ENTITY ");
            writer.write(this.getName());
            writer.write(" \"");
            final String replacementText = this.getReplacementText();
            if (replacementText != null) {
                writer.write(replacementText);
            }
            writer.write("\">");
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
}
