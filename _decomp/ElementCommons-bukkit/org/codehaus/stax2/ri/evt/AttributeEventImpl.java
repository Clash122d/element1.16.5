// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import org.codehaus.stax2.XMLStreamWriter2;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.io.Writer;
import javax.xml.stream.Location;
import javax.xml.namespace.QName;
import javax.xml.stream.events.Attribute;

public class AttributeEventImpl extends BaseEventImpl implements Attribute
{
    final QName mName;
    final String mValue;
    final boolean mWasSpecified;
    
    public AttributeEventImpl(final Location loc, final String localName, String uri, final String prefix, final String value, final boolean wasSpecified) {
        super(loc);
        this.mValue = value;
        if (prefix == null) {
            if (uri == null) {
                this.mName = new QName(localName);
            }
            else {
                this.mName = new QName(uri, localName);
            }
        }
        else {
            if (uri == null) {
                uri = "";
            }
            this.mName = new QName(uri, localName, prefix);
        }
        this.mWasSpecified = wasSpecified;
    }
    
    public AttributeEventImpl(final Location loc, final QName name, final String value, final boolean wasSpecified) {
        super(loc);
        this.mName = name;
        this.mValue = value;
        this.mWasSpecified = wasSpecified;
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
    public void writeAsEncodedUnicode(final Writer w) throws XMLStreamException {
        final String prefix = this.mName.getPrefix();
        try {
            if (prefix != null && prefix.length() > 0) {
                w.write(prefix);
                w.write(58);
            }
            w.write(this.mName.getLocalPart());
            w.write(61);
            w.write(34);
            writeEscapedAttrValue(w, this.mValue);
            w.write(34);
        }
        catch (final IOException ie) {
            this.throwFromIOE(ie);
        }
    }
    
    @Override
    public void writeUsing(final XMLStreamWriter2 w) throws XMLStreamException {
        final QName n = this.mName;
        w.writeAttribute(n.getPrefix(), n.getLocalPart(), n.getNamespaceURI(), this.mValue);
    }
    
    @Override
    public String getDTDType() {
        return "CDATA";
    }
    
    @Override
    public QName getName() {
        return this.mName;
    }
    
    @Override
    public String getValue() {
        return this.mValue;
    }
    
    @Override
    public boolean isSpecified() {
        return this.mWasSpecified;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof Attribute)) {
            return false;
        }
        final Attribute other = (Attribute)o;
        return this.mName.equals(other.getName()) && this.mValue.equals(other.getValue()) && this.isSpecified() == other.isSpecified() && BaseEventImpl.stringsWithNullsEqual(this.getDTDType(), other.getDTDType());
    }
    
    @Override
    public int hashCode() {
        return this.mName.hashCode() ^ this.mValue.hashCode();
    }
    
    protected static void writeEscapedAttrValue(final Writer w, final String value) throws IOException {
        int i = 0;
        final int len = value.length();
        do {
            final int start = i;
            char c = '\0';
            while (i < len) {
                c = value.charAt(i);
                if (c == '<' || c == '&') {
                    break;
                }
                if (c == '\"') {
                    break;
                }
                ++i;
            }
            final int outLen = i - start;
            if (outLen > 0) {
                w.write(value, start, outLen);
            }
            if (i < len) {
                if (c == '<') {
                    w.write("&lt;");
                }
                else if (c == '&') {
                    w.write("&amp;");
                }
                else {
                    if (c != '\"') {
                        continue;
                    }
                    w.write("&quot;");
                }
            }
        } while (++i < len);
    }
}
