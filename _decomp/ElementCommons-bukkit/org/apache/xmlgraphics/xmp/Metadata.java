// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import org.xml.sax.SAXException;
import java.util.Set;
import java.util.HashSet;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.ContentHandler;
import org.apache.xmlgraphics.xmp.merge.PropertyMerger;
import org.apache.xmlgraphics.xmp.merge.MergeRuleSet;
import java.util.List;
import java.util.Iterator;
import org.apache.xmlgraphics.util.QName;
import java.util.HashMap;
import java.util.Map;
import org.apache.xmlgraphics.util.XMLizable;

public class Metadata implements XMLizable, PropertyAccess
{
    private Map properties;
    
    public Metadata() {
        this.properties = new HashMap();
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
    public XMPProperty getProperty(final QName name) {
        final XMPProperty prop = this.properties.get(name);
        return prop;
    }
    
    @Override
    public XMPProperty removeProperty(final QName name) {
        return this.properties.remove(name);
    }
    
    @Override
    public XMPProperty getValueProperty() {
        return this.getProperty(XMPConstants.RDF_VALUE);
    }
    
    @Override
    public int getPropertyCount() {
        return this.properties.size();
    }
    
    @Override
    public Iterator iterator() {
        return this.properties.keySet().iterator();
    }
    
    public void mergeInto(final Metadata target, final List<Class> exclude) {
        final XMPSchemaRegistry registry = XMPSchemaRegistry.getInstance();
        for (final Object o : this.properties.values()) {
            final XMPProperty prop = (XMPProperty)o;
            final XMPSchema schema = registry.getSchema(prop.getNamespace());
            if (!exclude.contains(schema.getClass())) {
                final MergeRuleSet rules = schema.getDefaultMergeRuleSet();
                final PropertyMerger merger = rules.getPropertyMergerFor(prop);
                merger.merge(prop, target);
            }
        }
    }
    
    @Override
    public void toSAX(final ContentHandler handler) throws SAXException {
        final AttributesImpl atts = new AttributesImpl();
        handler.startPrefixMapping("x", "adobe:ns:meta/");
        handler.startElement("adobe:ns:meta/", "xmpmeta", "x:xmpmeta", atts);
        handler.startPrefixMapping("rdf", "http://www.w3.org/1999/02/22-rdf-syntax-ns#");
        handler.startElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "RDF", "rdf:RDF", atts);
        final Set namespaces = new HashSet();
        for (final QName n : this.properties.keySet()) {
            namespaces.add(n.getNamespaceURI());
        }
        for (final String ns : namespaces) {
            final XMPSchema schema = XMPSchemaRegistry.getInstance().getSchema(ns);
            String prefix = (schema != null) ? schema.getPreferredPrefix() : null;
            boolean first = true;
            boolean empty = true;
            for (final Object o : this.properties.values()) {
                final XMPProperty prop = (XMPProperty)o;
                if (prop.getName().getNamespaceURI().equals(ns)) {
                    if (first) {
                        if (prefix == null) {
                            prefix = prop.getName().getPrefix();
                        }
                        atts.clear();
                        atts.addAttribute("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "about", "rdf:about", "CDATA", "");
                        if (prefix != null) {
                            handler.startPrefixMapping(prefix, ns);
                        }
                        handler.startElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "Description", "rdf:Description", atts);
                        empty = false;
                        first = false;
                    }
                    prop.toSAX(handler);
                }
            }
            if (!empty) {
                handler.endElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "Description", "rdf:Description");
                if (prefix == null) {
                    continue;
                }
                handler.endPrefixMapping(prefix);
            }
        }
        handler.endElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "RDF", "rdf:RDF");
        handler.endPrefixMapping("rdf");
        handler.endElement("adobe:ns:meta/", "xmpmeta", "x:xmpmeta");
        handler.endPrefixMapping("x");
    }
}
