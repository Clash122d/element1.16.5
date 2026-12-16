// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import org.xml.sax.SAXException;
import org.xml.sax.Attributes;
import java.net.URI;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.ContentHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.xmlgraphics.util.QName;
import org.apache.xmlgraphics.util.XMLizable;

public class XMPProperty implements XMLizable
{
    private QName name;
    private Object value;
    private String xmllang;
    private Map qualifiers;
    
    public XMPProperty(final QName name, final Object value) {
        this.name = name;
        this.value = value;
    }
    
    public QName getName() {
        return this.name;
    }
    
    public String getNamespace() {
        return this.getName().getNamespaceURI();
    }
    
    public void setValue(final Object value) {
        this.value = value;
    }
    
    public Object getValue() {
        return this.value;
    }
    
    public void setXMLLang(final String lang) {
        this.xmllang = lang;
    }
    
    public String getXMLLang() {
        return this.xmllang;
    }
    
    public boolean isArray() {
        return this.value instanceof XMPArray;
    }
    
    public XMPArray getArrayValue() {
        return this.isArray() ? ((XMPArray)this.value) : null;
    }
    
    public XMPArray convertSimpleValueToArray(final XMPArrayType type) {
        if (this.getArrayValue() == null) {
            final XMPArray array = new XMPArray(type);
            if (this.getXMLLang() != null) {
                array.add(this.getValue().toString(), this.getXMLLang());
            }
            else {
                array.add(this.getValue());
            }
            this.setValue(array);
            this.setXMLLang(null);
            return array;
        }
        return this.getArrayValue();
    }
    
    public PropertyAccess getStructureValue() {
        return (this.value instanceof XMPStructure) ? ((XMPStructure)this.value) : null;
    }
    
    private boolean hasPropertyQualifiers() {
        return this.qualifiers == null || this.qualifiers.size() == 0;
    }
    
    public boolean isQualifiedProperty() {
        final PropertyAccess props = this.getStructureValue();
        if (props != null) {
            final XMPProperty rdfValue = props.getValueProperty();
            return rdfValue != null;
        }
        return this.hasPropertyQualifiers();
    }
    
    public void simplify() {
        final PropertyAccess props = this.getStructureValue();
        if (props != null) {
            final XMPProperty rdfValue = props.getValueProperty();
            if (rdfValue != null) {
                if (this.hasPropertyQualifiers()) {
                    throw new IllegalStateException("Illegal internal state (qualifiers present on non-simplified property)");
                }
                final XMPProperty prop = new XMPProperty(this.getName(), rdfValue);
                for (final QName name : props) {
                    if (!XMPConstants.RDF_VALUE.equals(name)) {
                        prop.setPropertyQualifier(name, props.getProperty(name));
                    }
                }
                props.setProperty(prop);
            }
        }
    }
    
    private void setPropertyQualifier(final QName name, final XMPProperty property) {
        if (this.qualifiers == null) {
            this.qualifiers = new HashMap();
        }
        this.qualifiers.put(name, property);
    }
    
    private String getEffectiveQName() {
        String prefix = this.getName().getPrefix();
        if (prefix == null || "".equals(prefix)) {
            final XMPSchema schema = XMPSchemaRegistry.getInstance().getSchema(this.getNamespace());
            prefix = schema.getPreferredPrefix();
        }
        return prefix + ":" + this.getName().getLocalName();
    }
    
    @Override
    public void toSAX(final ContentHandler handler) throws SAXException {
        final AttributesImpl atts = new AttributesImpl();
        final String qName = this.getEffectiveQName();
        if (this.value instanceof URI) {
            atts.addAttribute("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "resource", "rdf:resource", "CDATA", ((URI)this.value).toString());
        }
        handler.startElement(this.getName().getNamespaceURI(), this.getName().getLocalName(), qName, atts);
        if (this.value instanceof XMPComplexValue) {
            final XMPComplexValue cv = (XMPComplexValue)this.value;
            cv.toSAX(handler);
        }
        else if (!(this.value instanceof URI)) {
            final char[] chars = this.value.toString().toCharArray();
            handler.characters(chars, 0, chars.length);
        }
        handler.endElement(this.getName().getNamespaceURI(), this.getName().getLocalName(), qName);
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("XMP Property ");
        sb.append(this.getName()).append(": ");
        sb.append(this.getValue());
        return sb.toString();
    }
}
