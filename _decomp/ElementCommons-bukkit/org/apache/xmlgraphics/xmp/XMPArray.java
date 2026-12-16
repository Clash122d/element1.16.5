// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import org.xml.sax.SAXException;
import java.net.URI;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.ContentHandler;
import java.util.ArrayList;
import java.util.List;

public class XMPArray extends XMPComplexValue
{
    private XMPArrayType type;
    private List values;
    private List xmllang;
    
    public XMPArray(final XMPArrayType type) {
        this.values = new ArrayList();
        this.xmllang = new ArrayList();
        this.type = type;
    }
    
    public XMPArrayType getType() {
        return this.type;
    }
    
    public Object getValue(final int idx) {
        return this.values.get(idx);
    }
    
    public XMPStructure getStructure(final int idx) {
        return this.values.get(idx);
    }
    
    @Override
    public Object getSimpleValue() {
        if (this.values.size() == 1) {
            return this.getValue(0);
        }
        if (this.values.size() > 1) {
            return this.getLangValue("x-default");
        }
        return null;
    }
    
    private String getParentLanguage(final String lang) {
        if (lang == null) {
            return null;
        }
        final int pos = lang.indexOf(45);
        if (pos > 0) {
            final String parent = lang.substring(0, pos);
            return parent;
        }
        return null;
    }
    
    public String getLangValue(final String lang) {
        String v = null;
        String valueForParentLanguage = null;
        for (int i = 0, c = this.values.size(); i < c; ++i) {
            final String l = this.xmllang.get(i);
            if ((l == null && lang == null) || (l != null && l.equals(lang))) {
                v = this.values.get(i).toString();
                break;
            }
            if (l != null && lang != null) {
                final String parent = this.getParentLanguage(l);
                if (parent != null && parent.equals(lang)) {
                    valueForParentLanguage = this.values.get(i).toString();
                }
            }
        }
        if (lang != null && v == null && valueForParentLanguage != null) {
            v = valueForParentLanguage;
        }
        if (lang == null && v == null) {
            v = this.getLangValue("x-default");
            if (v == null && this.values.size() > 0) {
                v = this.getValue(0).toString();
            }
        }
        return v;
    }
    
    public String removeLangValue(String lang) {
        if (lang == null || "".equals(lang)) {
            lang = "x-default";
        }
        for (int i = 0, c = this.values.size(); i < c; ++i) {
            final String l = this.xmllang.get(i);
            if (("x-default".equals(lang) && l == null) || lang.equals(l)) {
                final String value = this.values.remove(i);
                this.xmllang.remove(i);
                return value;
            }
        }
        return null;
    }
    
    public void add(final Object value) {
        this.values.add(value);
        this.xmllang.add(null);
    }
    
    public boolean remove(final String value) {
        final int idx = this.values.indexOf(value);
        if (idx >= 0) {
            this.values.remove(idx);
            this.xmllang.remove(idx);
            return true;
        }
        return false;
    }
    
    public void add(final String value, final String lang) {
        this.values.add(value);
        this.xmllang.add(lang);
    }
    
    public int getSize() {
        return this.values.size();
    }
    
    public boolean isEmpty() {
        return this.getSize() == 0;
    }
    
    public Object[] toObjectArray() {
        final Object[] res = new Object[this.getSize()];
        for (int i = 0, c = res.length; i < c; ++i) {
            res[i] = this.getValue(i);
        }
        return res;
    }
    
    @Override
    public void toSAX(final ContentHandler handler) throws SAXException {
        final AttributesImpl atts = new AttributesImpl();
        handler.startElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", this.type.getName(), "rdf:" + this.type.getName(), atts);
        for (int i = 0, c = this.values.size(); i < c; ++i) {
            final String lang = this.xmllang.get(i);
            atts.clear();
            final Object v = this.values.get(i);
            if (lang != null) {
                atts.addAttribute("http://www.w3.org/XML/1998/namespace", "lang", "xml:lang", "CDATA", lang);
            }
            if (v instanceof URI) {
                atts.addAttribute("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "resource", "rdf:resource", "CDATA", ((URI)v).toString());
            }
            handler.startElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "li", "rdf:li", atts);
            if (v instanceof XMPComplexValue) {
                ((XMPComplexValue)v).toSAX(handler);
            }
            else if (!(v instanceof URI)) {
                final String value = this.values.get(i);
                final char[] chars = value.toCharArray();
                handler.characters(chars, 0, chars.length);
            }
            handler.endElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "li", "rdf:li");
        }
        handler.endElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", this.type.getName(), "rdf:" + this.type.getName());
    }
    
    @Override
    public String toString() {
        return "XMP array: " + this.type + ", " + this.getSize();
    }
}
