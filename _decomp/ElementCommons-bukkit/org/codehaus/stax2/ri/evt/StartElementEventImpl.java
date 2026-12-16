// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import java.util.List;
import org.codehaus.stax2.ri.EmptyIterator;
import org.codehaus.stax2.XMLStreamWriter2;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import java.util.Iterator;
import org.codehaus.stax2.ri.EmptyNamespaceContext;
import javax.xml.stream.Location;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.events.Namespace;
import javax.xml.stream.events.Attribute;
import java.util.ArrayList;
import javax.xml.namespace.QName;
import javax.xml.stream.events.StartElement;

public class StartElementEventImpl extends BaseEventImpl implements StartElement
{
    protected final QName _name;
    protected final ArrayList<Attribute> _attrs;
    protected final ArrayList<Namespace> _nsDecls;
    protected NamespaceContext _parentNsCtxt;
    NamespaceContext _actualNsCtxt;
    
    protected StartElementEventImpl(final Location loc, final QName name, final ArrayList<Attribute> attrs, final ArrayList<Namespace> nsDecls, final NamespaceContext parentNsCtxt) {
        super(loc);
        this._actualNsCtxt = null;
        this._name = name;
        this._attrs = attrs;
        this._nsDecls = nsDecls;
        this._parentNsCtxt = ((parentNsCtxt == null) ? EmptyNamespaceContext.getInstance() : parentNsCtxt);
    }
    
    public static StartElementEventImpl construct(final Location loc, final QName name, final Iterator<?> attrIt, final Iterator<?> nsDeclIt, final NamespaceContext nsCtxt) {
        ArrayList<Attribute> attrs;
        if (attrIt == null || !attrIt.hasNext()) {
            attrs = null;
        }
        else {
            attrs = new ArrayList<Attribute>();
            do {
                attrs.add((Attribute)attrIt.next());
            } while (attrIt.hasNext());
        }
        ArrayList<Namespace> nsDecls;
        if (nsDeclIt == null || !nsDeclIt.hasNext()) {
            nsDecls = null;
        }
        else {
            nsDecls = new ArrayList<Namespace>();
            do {
                nsDecls.add((Namespace)nsDeclIt.next());
            } while (nsDeclIt.hasNext());
        }
        return new StartElementEventImpl(loc, name, attrs, nsDecls, nsCtxt);
    }
    
    @Override
    public StartElement asStartElement() {
        return this;
    }
    
    @Override
    public int getEventType() {
        return 1;
    }
    
    @Override
    public boolean isStartElement() {
        return true;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer w) throws XMLStreamException {
        try {
            w.write(60);
            final String prefix = this._name.getPrefix();
            if (prefix != null && prefix.length() > 0) {
                w.write(prefix);
                w.write(58);
            }
            w.write(this._name.getLocalPart());
            if (this._nsDecls != null) {
                for (int i = 0, len = this._nsDecls.size(); i < len; ++i) {
                    w.write(32);
                    this._nsDecls.get(i).writeAsEncodedUnicode(w);
                }
            }
            if (this._attrs != null) {
                for (int i = 0, len = this._attrs.size(); i < len; ++i) {
                    final Attribute attr = this._attrs.get(i);
                    if (attr.isSpecified()) {
                        w.write(32);
                        attr.writeAsEncodedUnicode(w);
                    }
                }
            }
            w.write(62);
        }
        catch (final IOException ie) {
            throw new XMLStreamException(ie);
        }
    }
    
    @Override
    public void writeUsing(final XMLStreamWriter2 sw) throws XMLStreamException {
        final QName n = this._name;
        sw.writeStartElement(n.getPrefix(), n.getLocalPart(), n.getNamespaceURI());
        if (this._nsDecls != null) {
            for (int i = 0, len = this._nsDecls.size(); i < len; ++i) {
                final Namespace ns = this._nsDecls.get(i);
                final String prefix = ns.getPrefix();
                final String uri = ns.getNamespaceURI();
                if (prefix == null || prefix.length() == 0) {
                    sw.writeDefaultNamespace(uri);
                }
                else {
                    sw.writeNamespace(prefix, uri);
                }
            }
        }
        if (this._attrs != null) {
            for (int i = 0, len = this._attrs.size(); i < len; ++i) {
                final Attribute attr = this._attrs.get(i);
                if (attr.isSpecified()) {
                    final QName name = attr.getName();
                    sw.writeAttribute(name.getPrefix(), name.getNamespaceURI(), name.getLocalPart(), attr.getValue());
                }
            }
        }
    }
    
    @Override
    public final QName getName() {
        return this._name;
    }
    
    @Override
    public Iterator<Namespace> getNamespaces() {
        if (this._nsDecls == null) {
            return EmptyIterator.getInstance();
        }
        return this._nsDecls.iterator();
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        if (this._actualNsCtxt == null) {
            if (this._nsDecls == null) {
                this._actualNsCtxt = this._parentNsCtxt;
            }
            else {
                this._actualNsCtxt = MergedNsContext.construct(this._parentNsCtxt, this._nsDecls);
            }
        }
        return this._actualNsCtxt;
    }
    
    @Override
    public String getNamespaceURI(String prefix) {
        if (this._nsDecls != null) {
            if (prefix == null) {
                prefix = "";
            }
            for (int i = 0, len = this._nsDecls.size(); i < len; ++i) {
                final Namespace ns = this._nsDecls.get(i);
                String thisPrefix = ns.getPrefix();
                if (thisPrefix == null) {
                    thisPrefix = "";
                }
                if (prefix.equals(thisPrefix)) {
                    return ns.getNamespaceURI();
                }
            }
        }
        return null;
    }
    
    @Override
    public Attribute getAttributeByName(final QName nameIn) {
        if (this._attrs == null) {
            return null;
        }
        final String ln = nameIn.getLocalPart();
        final String uri = nameIn.getNamespaceURI();
        final int len = this._attrs.size();
        final boolean notInNs = uri == null || uri.length() == 0;
        for (int i = 0; i < len; ++i) {
            final Attribute attr = this._attrs.get(i);
            final QName name = attr.getName();
            if (name.getLocalPart().equals(ln)) {
                final String thisUri = name.getNamespaceURI();
                if (notInNs) {
                    if (thisUri == null || thisUri.length() == 0) {
                        return attr;
                    }
                }
                else if (uri.equals(thisUri)) {
                    return attr;
                }
            }
        }
        return null;
    }
    
    @Override
    public Iterator<Attribute> getAttributes() {
        if (this._attrs == null) {
            return EmptyIterator.getInstance();
        }
        return this._attrs.iterator();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof StartElement)) {
            return false;
        }
        final StartElement other = (StartElement)o;
        return this._name.equals(other.getName()) && BaseEventImpl.iteratedEquals(this.getNamespaces(), other.getNamespaces()) && BaseEventImpl.iteratedEquals(this.getAttributes(), other.getAttributes());
    }
    
    @Override
    public int hashCode() {
        int hash = this._name.hashCode();
        hash = BaseEventImpl.addHash(this.getNamespaces(), hash);
        hash = BaseEventImpl.addHash(this.getAttributes(), hash);
        return hash;
    }
}
