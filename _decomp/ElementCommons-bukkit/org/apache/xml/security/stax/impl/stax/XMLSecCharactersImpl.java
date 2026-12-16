// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import javax.xml.stream.events.Characters;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.stax.XMLSecCharacters;

public class XMLSecCharactersImpl extends XMLSecEventBaseImpl implements XMLSecCharacters
{
    private String data;
    private char[] text;
    private final boolean isCData;
    private final boolean isIgnorableWhiteSpace;
    private final boolean isWhiteSpace;
    
    public XMLSecCharactersImpl(final String data, final boolean isCData, final boolean isIgnorableWhiteSpace, final boolean isWhiteSpace, final XMLSecStartElement parentXmlSecStartElement) {
        this.data = data;
        this.isCData = isCData;
        this.isIgnorableWhiteSpace = isIgnorableWhiteSpace;
        this.isWhiteSpace = isWhiteSpace;
        this.setParentXMLSecStartElement(parentXmlSecStartElement);
    }
    
    public XMLSecCharactersImpl(final char[] text, final boolean isCData, final boolean isIgnorableWhiteSpace, final boolean isWhiteSpace, final XMLSecStartElement parentXmlSecStartElement) {
        this.text = text;
        this.isCData = isCData;
        this.isIgnorableWhiteSpace = isIgnorableWhiteSpace;
        this.isWhiteSpace = isWhiteSpace;
        this.setParentXMLSecStartElement(parentXmlSecStartElement);
    }
    
    @Override
    public String getData() {
        if (this.data == null) {
            this.data = new String(this.text);
        }
        return this.data;
    }
    
    @Override
    public char[] getText() {
        if (this.text == null) {
            this.text = this.data.toCharArray();
        }
        return this.text;
    }
    
    @Override
    public boolean isWhiteSpace() {
        return this.isWhiteSpace;
    }
    
    @Override
    public boolean isCData() {
        return this.isCData;
    }
    
    @Override
    public boolean isIgnorableWhiteSpace() {
        return this.isIgnorableWhiteSpace;
    }
    
    @Override
    public int getEventType() {
        if (this.isCData) {
            return 12;
        }
        return 4;
    }
    
    @Override
    public boolean isCharacters() {
        return true;
    }
    
    @Override
    public XMLSecCharacters asCharacters() {
        return this;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            if (this.isCData) {
                writer.write("<![CDATA[");
                writer.write(this.getText());
                writer.write("]]>");
            }
            else {
                this.writeEncoded(writer, this.getText());
            }
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
    
    private void writeEncoded(final Writer writer, final char[] text) throws IOException {
        final int length = text.length;
        int i = 0;
        int idx = 0;
        while (i < length) {
            final char c = text[i];
            switch (c) {
                case '<': {
                    writer.write(text, idx, i - idx);
                    writer.write("&lt;");
                    idx = i + 1;
                    break;
                }
                case '>': {
                    writer.write(text, idx, i - idx);
                    writer.write("&gt;");
                    idx = i + 1;
                    break;
                }
                case '&': {
                    writer.write(text, idx, i - idx);
                    writer.write("&amp;");
                    idx = i + 1;
                    break;
                }
            }
            ++i;
        }
        writer.write(text, idx, length - idx);
    }
}
