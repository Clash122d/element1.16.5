// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import org.xml.sax.SAXException;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.ContentHandler;
import java.util.Iterator;
import org.apache.xmlgraphics.util.QName;
import java.util.HashMap;
import java.util.Map;

public class XMPStructure extends XMPComplexValue implements PropertyAccess
{
    private Map properties;
    
    public XMPStructure() {
        this.properties = new HashMap();
    }
    
    @Override
    public Object getSimpleValue() {
        return null;
    }
    
    @Override
    public void setProperty(final XMPProperty prop) {
        this.properties.put(prop.getName(), prop);
    }
    
    @Override
    public XMPProperty getProperty(final String uri, final String localName) {
        return this.getProperty(new QName(uri, localName));
    }
    
    @Override
    public XMPProperty getValueProperty() {
        return this.getProperty(XMPConstants.RDF_VALUE);
    }
    
    @Override
    public XMPProperty getProperty(final QName name) {
        final XMPProperty prop = this.properties.get(name);
        return prop;
    }
    
    @Override
    public XMPProperty removeProperty(final QName name) {
        return this.properties.remove(name);
    }
    
    @Override
    public int getPropertyCount() {
        return this.properties.size();
    }
    
    @Override
    public Iterator iterator() {
        return this.properties.keySet().iterator();
    }
    
    @Override
    public void toSAX(final ContentHandler handler) throws SAXException {
        final AttributesImpl atts = new AttributesImpl();
        atts.clear();
        handler.startElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "RDF", "rdf:Description", atts);
        for (final Object o : this.properties.values()) {
            final XMPProperty prop = (XMPProperty)o;
            prop.toSAX(handler);
        }
        handler.endElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "RDF", "rdf:Description");
    }
    
    @Override
    public String toString() {
        return "XMP structure: " + this.getPropertyCount();
    }
}
