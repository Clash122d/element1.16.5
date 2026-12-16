// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import org.apache.xml.security.stax.ext.stax.XMLSecStartDocument;

public class XMLSecStartDocumentImpl extends XMLSecEventBaseImpl implements XMLSecStartDocument
{
    private final String systemId;
    private final String characterEncodingScheme;
    private final Boolean isStandAlone;
    private final String version;
    
    public XMLSecStartDocumentImpl(final String systemId, final String characterEncodingScheme, final Boolean standAlone, final String version) {
        this.systemId = systemId;
        this.characterEncodingScheme = characterEncodingScheme;
        this.isStandAlone = standAlone;
        this.version = ((version != null) ? version : "1.0");
    }
    
    @Override
    public int getEventType() {
        return 7;
    }
    
    @Override
    public String getSystemId() {
        return (this.systemId != null) ? this.systemId : "";
    }
    
    @Override
    public String getCharacterEncodingScheme() {
        return (this.characterEncodingScheme != null) ? this.characterEncodingScheme : StandardCharsets.UTF_8.name();
    }
    
    @Override
    public boolean encodingSet() {
        return this.characterEncodingScheme != null;
    }
    
    @Override
    public boolean isStandalone() {
        return this.isStandAlone != null && this.isStandAlone;
    }
    
    @Override
    public boolean standaloneSet() {
        return this.isStandAlone != null;
    }
    
    @Override
    public String getVersion() {
        return this.version;
    }
    
    @Override
    public boolean isStartDocument() {
        return true;
    }
    
    @Override
    public XMLSecStartDocument asStartDocument() {
        return this;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            writer.write("<?xml version=\"");
            if (this.getVersion() == null || this.getVersion().isEmpty()) {
                writer.write("1.0");
            }
            else {
                writer.write(this.getVersion());
            }
            writer.write(34);
            if (this.encodingSet()) {
                writer.write(" encoding=\"");
                writer.write(this.getCharacterEncodingScheme());
                writer.write(34);
            }
            if (this.standaloneSet()) {
                if (this.isStandalone()) {
                    writer.write(" standalone=\"yes\"");
                }
                else {
                    writer.write(" standalone=\"no\"");
                }
            }
            writer.write(" ?>");
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
}
