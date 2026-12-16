// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;

public class XMLSecAttributeImpl extends XMLSecEventBaseImpl implements XMLSecAttribute
{
    private final QName name;
    private final String value;
    private XMLSecNamespace attributeNamespace;
    
    public XMLSecAttributeImpl(final QName name, final String value) {
        this.name = name;
        this.value = value;
    }
    
    @Override
    public int compareTo(final XMLSecAttribute o) {
        final int namespacePartCompare = this.name.getNamespaceURI().compareTo(o.getName().getNamespaceURI());
        if (namespacePartCompare != 0) {
            return namespacePartCompare;
        }
        return this.name.getLocalPart().compareTo(o.getName().getLocalPart());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof XMLSecAttribute)) {
            return false;
        }
        final XMLSecAttribute comparableAttribute = (XMLSecAttribute)obj;
        return comparableAttribute.hashCode() == this.hashCode() && comparableAttribute.getName().getLocalPart().equals(this.name.getLocalPart());
    }
    
    @Override
    public int hashCode() {
        return this.name.getLocalPart().hashCode();
    }
    
    @Override
    public XMLSecNamespace getAttributeNamespace() {
        if (this.attributeNamespace == null) {
            this.attributeNamespace = XMLSecNamespaceImpl.getInstance(this.name.getPrefix(), this.name.getNamespaceURI());
        }
        return this.attributeNamespace;
    }
    
    @Override
    public QName getName() {
        return this.name;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String getDTDType() {
        return "CDATA";
    }
    
    @Override
    public boolean isSpecified() {
        return true;
    }
    
    @Override
    public int getEventType() {
        return 10;
    }
    
    @Override
    public boolean isAttribute() {
        return true;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            final String prefix = this.getName().getPrefix();
            if (prefix != null && !prefix.isEmpty()) {
                writer.write(prefix);
                writer.write(58);
            }
            writer.write(this.getName().getLocalPart());
            writer.write("=\"");
            this.writeEncoded(writer, this.getValue());
            writer.write("\"");
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
    
    private void writeEncoded(final Writer writer, final String text) throws IOException {
        final int length = text.length();
        int i = 0;
        int idx = 0;
        while (i < length) {
            final char c = text.charAt(i);
            if (c == '&') {
                writer.write(text, idx, i - idx);
                writer.write("&amp;");
                idx = i + 1;
            }
            else if (c == '\"') {
                writer.write(text, idx, i - idx);
                writer.write("&quot;");
                idx = i + 1;
            }
            ++i;
        }
        writer.write(text, idx, length - idx);
    }
}
