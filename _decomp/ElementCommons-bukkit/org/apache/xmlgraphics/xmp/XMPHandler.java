// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import java.net.URISyntaxException;
import java.net.URI;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.apache.xmlgraphics.util.QName;
import java.util.Stack;
import org.xml.sax.helpers.DefaultHandler;

public class XMPHandler extends DefaultHandler
{
    private Metadata meta;
    private StringBuffer content;
    private Stack attributesStack;
    private Stack nestingInfoStack;
    private Stack contextStack;
    
    public XMPHandler() {
        this.content = new StringBuffer();
        this.attributesStack = new Stack();
        this.nestingInfoStack = new Stack();
        this.contextStack = new Stack();
    }
    
    public Metadata getMetadata() {
        return this.meta;
    }
    
    private boolean hasComplexContent() {
        final Object obj = this.contextStack.peek();
        return !(obj instanceof QName);
    }
    
    private PropertyAccess getCurrentProperties() {
        final Object obj = this.contextStack.peek();
        if (obj instanceof PropertyAccess) {
            return (PropertyAccess)obj;
        }
        return null;
    }
    
    private QName getCurrentPropName() {
        final Object obj = this.contextStack.peek();
        if (obj instanceof QName) {
            return (QName)obj;
        }
        return null;
    }
    
    private QName popCurrentPropName() throws SAXException {
        final Object obj = this.contextStack.pop();
        this.nestingInfoStack.pop();
        if (obj instanceof QName) {
            return (QName)obj;
        }
        throw new SAXException("Invalid XMP structure. Property name expected");
    }
    
    private XMPStructure getCurrentStructure() {
        final Object obj = this.contextStack.peek();
        if (obj instanceof XMPStructure) {
            return (XMPStructure)obj;
        }
        return null;
    }
    
    private XMPArray getCurrentArray(final boolean required) throws SAXException {
        final Object obj = this.contextStack.peek();
        if (obj instanceof XMPArray) {
            return (XMPArray)obj;
        }
        if (required) {
            throw new SAXException("Invalid XMP structure. Not in array");
        }
        return null;
    }
    
    @Override
    public void startElement(final String uri, final String localName, final String qName, final Attributes attributes) throws SAXException {
        super.startElement(uri, localName, qName, attributes);
        this.content.setLength(0);
        this.attributesStack.push(new AttributesImpl(attributes));
        if ("adobe:ns:meta/".equals(uri)) {
            if (!"xmpmeta".equals(localName)) {
                throw new SAXException("Expected x:xmpmeta element, not " + qName);
            }
            if (this.meta != null) {
                throw new SAXException("Invalid XMP document. Root already received earlier.");
            }
            this.meta = new Metadata();
            this.contextStack.push(this.meta);
            this.nestingInfoStack.push("metadata");
        }
        else if ("http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(uri)) {
            if ("RDF".equals(localName)) {
                if (this.meta == null) {
                    this.meta = new Metadata();
                    this.contextStack.push(this.meta);
                    this.nestingInfoStack.push("metadata");
                }
            }
            else if ("Description".equals(localName)) {
                final String about = attributes.getValue("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "about");
                for (int i = 0, c = attributes.getLength(); i < c; ++i) {
                    final String ns = attributes.getURI(i);
                    if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(ns)) {
                        if (!"http://www.w3.org/2000/xmlns/".equals(ns)) {
                            if (!"".equals(ns)) {
                                final String qn = attributes.getQName(i);
                                final String v = attributes.getValue(i);
                                final XMPProperty prop = new XMPProperty(new QName(ns, qn), v);
                                this.getCurrentProperties().setProperty(prop);
                            }
                        }
                    }
                }
                if (!this.contextStack.peek().equals(this.meta)) {
                    if (about != null) {
                        throw new SAXException("Nested rdf:Description elements may not have an about property");
                    }
                    this.startStructure();
                }
            }
            else if ("Seq".equals(localName)) {
                final XMPArray array = new XMPArray(XMPArrayType.SEQ);
                this.contextStack.push(array);
                this.nestingInfoStack.push("Seq");
            }
            else if ("Bag".equals(localName)) {
                final XMPArray array = new XMPArray(XMPArrayType.BAG);
                this.contextStack.push(array);
                this.nestingInfoStack.push("Bag");
            }
            else if ("Alt".equals(localName)) {
                final XMPArray array = new XMPArray(XMPArrayType.ALT);
                this.contextStack.push(array);
                this.nestingInfoStack.push("Alt");
            }
            else if (!"li".equals(localName)) {
                if (!"value".equals(localName)) {
                    throw new SAXException("Unexpected element in the RDF namespace: " + localName);
                }
                final QName name = new QName(uri, qName);
                this.contextStack.push(name);
                this.nestingInfoStack.push("prop:" + name);
            }
        }
        else {
            if (this.getCurrentPropName() != null) {
                this.startStructure();
            }
            final QName name = new QName(uri, qName);
            this.contextStack.push(name);
            this.nestingInfoStack.push("prop:" + name);
        }
    }
    
    private void startStructure() {
        final XMPStructure struct = new XMPStructure();
        this.contextStack.push(struct);
        this.nestingInfoStack.push("struct");
    }
    
    @Override
    public void endElement(final String uri, final String localName, final String qName) throws SAXException {
        final Attributes atts = this.attributesStack.pop();
        if (!"adobe:ns:meta/".equals(uri)) {
            if ("http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(uri) && !"value".equals(localName)) {
                if ("li".equals(localName)) {
                    final XMPStructure struct = this.getCurrentStructure();
                    if (struct != null) {
                        this.contextStack.pop();
                        this.nestingInfoStack.pop();
                        this.getCurrentArray(true).add(struct);
                    }
                    else {
                        final String s = this.content.toString().trim();
                        if (s.length() > 0) {
                            final String lang = atts.getValue("http://www.w3.org/XML/1998/namespace", "lang");
                            if (lang != null) {
                                this.getCurrentArray(true).add(s, lang);
                            }
                            else {
                                this.getCurrentArray(true).add(s);
                            }
                        }
                        else {
                            final String res = atts.getValue("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "resource");
                            if (res != null) {
                                try {
                                    final URI resource = new URI(res);
                                    this.getCurrentArray(true).add(resource);
                                }
                                catch (final URISyntaxException e) {
                                    throw new SAXException("rdf:resource value is not a well-formed URI", e);
                                }
                            }
                        }
                    }
                }
                else if ("Description".equals(localName)) {}
            }
            else {
                XMPProperty prop;
                if (this.hasComplexContent()) {
                    final Object obj = this.contextStack.pop();
                    this.nestingInfoStack.pop();
                    final QName name = this.popCurrentPropName();
                    if (!(obj instanceof XMPComplexValue)) {
                        throw new UnsupportedOperationException("NYI");
                    }
                    final XMPComplexValue complexValue = (XMPComplexValue)obj;
                    prop = new XMPProperty(name, complexValue);
                }
                else {
                    final QName name = this.popCurrentPropName();
                    final String s2 = this.content.toString().trim();
                    prop = new XMPProperty(name, s2);
                    final String lang2 = atts.getValue("http://www.w3.org/XML/1998/namespace", "lang");
                    final String res2 = atts.getValue("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "resource");
                    if (lang2 != null) {
                        prop.setXMLLang(lang2);
                    }
                    if (res2 != null) {
                        try {
                            final URI resource2 = new URI(res2);
                            prop.setValue(resource2);
                        }
                        catch (final URISyntaxException e2) {
                            throw new SAXException("rdf:resource value is not a well-formed URI", e2);
                        }
                    }
                }
                if (prop.getName() == null) {
                    throw new IllegalStateException("No content in XMP property");
                }
                assert this.getCurrentProperties() != null : "no current property";
                this.getCurrentProperties().setProperty(prop);
            }
        }
        this.content.setLength(0);
        super.endElement(uri, localName, qName);
    }
    
    @Override
    public void characters(final char[] ch, final int start, final int length) throws SAXException {
        this.content.append(ch, start, length);
    }
}
