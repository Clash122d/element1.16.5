// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import java.util.Collections;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import java.util.WeakHashMap;
import javax.xml.namespace.QName;
import java.util.Map;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;

public final class XMLSecNamespaceImpl extends XMLSecEventBaseImpl implements XMLSecNamespace
{
    private static final Map<String, Map<String, XMLSecNamespace>> XMLSEC_NS_MAP;
    private String prefix;
    private final String uri;
    private QName qName;
    
    private XMLSecNamespaceImpl(final String prefix, final String uri) {
        this.prefix = prefix;
        this.uri = uri;
    }
    
    public static XMLSecNamespace getInstance(final String prefix, final String uri) {
        String prefixToUse = prefix;
        if (prefixToUse == null) {
            prefixToUse = "";
        }
        String uriToUse = uri;
        if (uriToUse == null) {
            uriToUse = "";
        }
        Map<String, XMLSecNamespace> nsMap = XMLSecNamespaceImpl.XMLSEC_NS_MAP.get(prefixToUse);
        if (nsMap == null) {
            nsMap = new WeakHashMap<String, XMLSecNamespace>();
            final XMLSecNamespace xmlSecNamespace = new XMLSecNamespaceImpl(prefixToUse, uriToUse);
            nsMap.put(uriToUse, xmlSecNamespace);
            XMLSecNamespaceImpl.XMLSEC_NS_MAP.put(prefixToUse, nsMap);
            return xmlSecNamespace;
        }
        XMLSecNamespace xmlSecNamespace = nsMap.get(uriToUse);
        if (xmlSecNamespace != null) {
            return xmlSecNamespace;
        }
        xmlSecNamespace = new XMLSecNamespaceImpl(prefixToUse, uriToUse);
        nsMap.put(uriToUse, xmlSecNamespace);
        return xmlSecNamespace;
    }
    
    @Override
    public int compareTo(final XMLSecNamespace o) {
        return this.prefix.compareTo(o.getPrefix());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof XMLSecNamespace)) {
            return false;
        }
        final XMLSecNamespace comparableNamespace = (XMLSecNamespace)obj;
        return comparableNamespace.hashCode() == this.hashCode() && comparableNamespace.getPrefix().equals(this.prefix);
    }
    
    @Override
    public int hashCode() {
        return this.prefix.hashCode();
    }
    
    @Override
    public QName getName() {
        if (this.qName == null) {
            this.qName = new QName("http://www.w3.org/2000/xmlns/", this.prefix);
        }
        return this.qName;
    }
    
    @Override
    public String getValue() {
        return this.uri;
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
    public String getNamespaceURI() {
        return this.uri;
    }
    
    @Override
    public String getPrefix() {
        return this.prefix;
    }
    
    @Override
    public boolean isDefaultNamespaceDeclaration() {
        return this.prefix.length() == 0;
    }
    
    @Override
    public int getEventType() {
        return 13;
    }
    
    @Override
    public boolean isNamespace() {
        return true;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            writer.write("xmlns");
            if (this.getPrefix() != null && !this.getPrefix().isEmpty()) {
                writer.write(58);
                writer.write(this.getPrefix());
            }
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
    
    @Override
    public String toString() {
        if (this.prefix == null || this.prefix.isEmpty()) {
            return "xmlns=\"" + this.uri + "\"";
        }
        return "xmlns:" + this.prefix + "=\"" + this.uri + "\"";
    }
    
    static {
        XMLSEC_NS_MAP = Collections.synchronizedMap(new WeakHashMap<String, Map<String, XMLSecNamespace>>());
    }
}
