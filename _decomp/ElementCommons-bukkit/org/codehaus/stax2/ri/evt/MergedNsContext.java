// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collections;
import javax.xml.stream.events.Namespace;
import java.util.List;
import javax.xml.namespace.NamespaceContext;

public class MergedNsContext implements NamespaceContext
{
    final NamespaceContext _parentCtxt;
    final List<Namespace> _namespaces;
    
    protected MergedNsContext(final NamespaceContext parentCtxt, final List<Namespace> localNs) {
        this._parentCtxt = parentCtxt;
        this._namespaces = ((localNs == null) ? Collections.emptyList() : localNs);
    }
    
    public static MergedNsContext construct(final NamespaceContext parentCtxt, final List<Namespace> localNs) {
        return new MergedNsContext(parentCtxt, localNs);
    }
    
    @Override
    public String getNamespaceURI(final String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("Illegal to pass null prefix");
        }
        for (int i = 0, len = this._namespaces.size(); i < len; ++i) {
            final Namespace ns = this._namespaces.get(i);
            if (prefix.equals(ns.getPrefix())) {
                return ns.getNamespaceURI();
            }
        }
        if (this._parentCtxt != null) {
            final String uri = this._parentCtxt.getNamespaceURI(prefix);
            if (uri != null) {
                return uri;
            }
        }
        if (prefix.equals("xml")) {
            return "http://www.w3.org/XML/1998/namespace";
        }
        if (prefix.equals("xmlns")) {
            return "http://www.w3.org/2000/xmlns/";
        }
        return null;
    }
    
    @Override
    public String getPrefix(final String nsURI) {
        if (nsURI == null || nsURI.length() == 0) {
            throw new IllegalArgumentException("Illegal to pass null/empty prefix as argument.");
        }
        for (int i = 0, len = this._namespaces.size(); i < len; ++i) {
            final Namespace ns = this._namespaces.get(i);
            if (nsURI.equals(ns.getNamespaceURI())) {
                return ns.getPrefix();
            }
        }
        if (this._parentCtxt != null) {
            final String prefix = this._parentCtxt.getPrefix(nsURI);
            if (prefix != null) {
                final String uri2 = this.getNamespaceURI(prefix);
                if (uri2.equals(nsURI)) {
                    return prefix;
                }
            }
            final Iterator<?> it = this._parentCtxt.getPrefixes(nsURI);
            while (it.hasNext()) {
                final String p2 = (String)it.next();
                if (!p2.equals(prefix)) {
                    final String uri3 = this.getNamespaceURI(p2);
                    if (uri3.equals(nsURI)) {
                        return p2;
                    }
                    continue;
                }
            }
        }
        if (nsURI.equals("http://www.w3.org/XML/1998/namespace")) {
            return "xml";
        }
        if (nsURI.equals("http://www.w3.org/2000/xmlns/")) {
            return "xmlns";
        }
        return null;
    }
    
    @Override
    public Iterator<String> getPrefixes(final String nsURI) {
        if (nsURI == null || nsURI.length() == 0) {
            throw new IllegalArgumentException("Illegal to pass null/empty prefix as argument.");
        }
        ArrayList<String> l = null;
        for (int i = 0, len = this._namespaces.size(); i < len; ++i) {
            final Namespace ns = this._namespaces.get(i);
            if (nsURI.equals(ns.getNamespaceURI())) {
                l = this.addToList(l, ns.getPrefix());
            }
        }
        if (this._parentCtxt != null) {
            final Iterator<?> it = this._parentCtxt.getPrefixes(nsURI);
            while (it.hasNext()) {
                final String p2 = (String)it.next();
                final String uri2 = this.getNamespaceURI(p2);
                if (uri2.equals(nsURI)) {
                    l = this.addToList(l, p2);
                }
            }
        }
        if (nsURI.equals("http://www.w3.org/XML/1998/namespace")) {
            l = this.addToList(l, "xml");
        }
        if (nsURI.equals("http://www.w3.org/2000/xmlns/")) {
            l = this.addToList(l, "xmlns");
        }
        return null;
    }
    
    protected <T> ArrayList<T> addToList(ArrayList<T> l, final T value) {
        if (l == null) {
            l = new ArrayList<T>();
        }
        l.add(value);
        return l;
    }
}
