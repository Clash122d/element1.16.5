// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.serializer;

import java.util.ArrayList;
import org.xml.sax.SAXException;
import org.xml.sax.ContentHandler;
import java.util.Enumeration;
import java.util.Hashtable;

public class NamespaceMappings
{
    private int count;
    private Hashtable m_namespaces;
    private Stack m_nodeStack;
    private static final String EMPTYSTRING = "";
    private static final String XML_PREFIX = "xml";
    
    public NamespaceMappings() {
        this.count = 0;
        this.m_namespaces = new Hashtable();
        this.m_nodeStack = new Stack();
        this.initNamespaces();
    }
    
    private void initNamespaces() {
        MappingRecord nn = new MappingRecord("", "", -1);
        Stack stack = this.createPrefixStack("");
        stack.push(nn);
        nn = new MappingRecord("xml", "http://www.w3.org/XML/1998/namespace", -1);
        stack = this.createPrefixStack("xml");
        stack.push(nn);
    }
    
    public String lookupNamespace(final String prefix) {
        String uri = null;
        final Stack stack = this.getPrefixStack(prefix);
        if (stack != null && !stack.isEmpty()) {
            uri = ((MappingRecord)stack.peek()).m_uri;
        }
        if (uri == null) {
            uri = "";
        }
        return uri;
    }
    
    MappingRecord getMappingFromPrefix(final String prefix) {
        final Stack stack = this.m_namespaces.get(prefix);
        return (stack != null && !stack.isEmpty()) ? ((MappingRecord)stack.peek()) : null;
    }
    
    public String lookupPrefix(final String uri) {
        String foundPrefix = null;
        final Enumeration prefixes = this.m_namespaces.keys();
        while (prefixes.hasMoreElements()) {
            final String prefix = prefixes.nextElement();
            final String uri2 = this.lookupNamespace(prefix);
            if (uri2 != null && uri2.equals(uri)) {
                foundPrefix = prefix;
                break;
            }
        }
        return foundPrefix;
    }
    
    MappingRecord getMappingFromURI(final String uri) {
        MappingRecord foundMap = null;
        final Enumeration prefixes = this.m_namespaces.keys();
        while (prefixes.hasMoreElements()) {
            final String prefix = prefixes.nextElement();
            final MappingRecord map2 = this.getMappingFromPrefix(prefix);
            if (map2 != null && map2.m_uri.equals(uri)) {
                foundMap = map2;
                break;
            }
        }
        return foundMap;
    }
    
    boolean popNamespace(final String prefix) {
        if (prefix.startsWith("xml")) {
            return false;
        }
        final Stack stack;
        if ((stack = this.getPrefixStack(prefix)) != null) {
            stack.pop();
            return true;
        }
        return false;
    }
    
    public boolean pushNamespace(final String prefix, final String uri, final int elemDepth) {
        if (prefix.startsWith("xml")) {
            return false;
        }
        Stack stack;
        if ((stack = this.m_namespaces.get(prefix)) == null) {
            this.m_namespaces.put(prefix, stack = new Stack());
        }
        if (!stack.empty()) {
            final MappingRecord mr = (MappingRecord)stack.peek();
            if (uri.equals(mr.m_uri) || elemDepth == mr.m_declarationDepth) {
                return false;
            }
        }
        final MappingRecord map = new MappingRecord(prefix, uri, elemDepth);
        stack.push(map);
        this.m_nodeStack.push(map);
        return true;
    }
    
    void popNamespaces(final int elemDepth, final ContentHandler saxHandler) {
        while (!this.m_nodeStack.isEmpty()) {
            final MappingRecord map = (MappingRecord)this.m_nodeStack.peek();
            final int depth = map.m_declarationDepth;
            if (elemDepth < 1 || map.m_declarationDepth < elemDepth) {
                return;
            }
            final MappingRecord nm1 = (MappingRecord)this.m_nodeStack.pop();
            final String prefix = map.m_prefix;
            final Stack prefixStack = this.getPrefixStack(prefix);
            final MappingRecord nm2 = (MappingRecord)prefixStack.peek();
            if (nm1 != nm2) {
                continue;
            }
            prefixStack.pop();
            if (saxHandler == null) {
                continue;
            }
            try {
                saxHandler.endPrefixMapping(prefix);
            }
            catch (final SAXException ex) {}
        }
    }
    
    public String generateNextPrefix() {
        return "ns" + this.count++;
    }
    
    public Object clone() throws CloneNotSupportedException {
        final NamespaceMappings clone = new NamespaceMappings();
        clone.m_nodeStack = (Stack)this.m_nodeStack.clone();
        clone.count = this.count;
        clone.m_namespaces = (Hashtable)this.m_namespaces.clone();
        clone.count = this.count;
        return clone;
    }
    
    final void reset() {
        this.count = 0;
        this.m_namespaces.clear();
        this.m_nodeStack.clear();
        this.initNamespaces();
    }
    
    private Stack getPrefixStack(final String prefix) {
        final Stack fs = this.m_namespaces.get(prefix);
        return fs;
    }
    
    private Stack createPrefixStack(final String prefix) {
        final Stack fs = new Stack();
        this.m_namespaces.put(prefix, fs);
        return fs;
    }
    
    public String[] lookupAllPrefixes(final String uri) {
        final ArrayList foundPrefixes = new ArrayList();
        final Enumeration prefixes = this.m_namespaces.keys();
        while (prefixes.hasMoreElements()) {
            final String prefix = prefixes.nextElement();
            final String uri2 = this.lookupNamespace(prefix);
            if (uri2 != null && uri2.equals(uri)) {
                foundPrefixes.add(prefix);
            }
        }
        final String[] prefixArray = new String[foundPrefixes.size()];
        foundPrefixes.toArray(prefixArray);
        return prefixArray;
    }
    
    static class MappingRecord
    {
        final String m_prefix;
        final String m_uri;
        final int m_declarationDepth;
        
        MappingRecord(final String prefix, final String uri, final int depth) {
            this.m_prefix = prefix;
            this.m_uri = ((uri == null) ? "" : uri);
            this.m_declarationDepth = depth;
        }
    }
    
    private class Stack
    {
        private int top;
        private int max;
        Object[] m_stack;
        
        public Object clone() throws CloneNotSupportedException {
            final Stack clone = new Stack();
            clone.max = this.max;
            clone.top = this.top;
            clone.m_stack = new Object[clone.max];
            for (int i = 0; i <= this.top; ++i) {
                clone.m_stack[i] = this.m_stack[i];
            }
            return clone;
        }
        
        public Stack() {
            this.top = -1;
            this.max = 20;
            this.m_stack = new Object[this.max];
        }
        
        public Object push(final Object o) {
            ++this.top;
            if (this.max <= this.top) {
                final int newMax = 2 * this.max + 1;
                final Object[] newArray = new Object[newMax];
                System.arraycopy(this.m_stack, 0, newArray, 0, this.max);
                this.max = newMax;
                this.m_stack = newArray;
            }
            return this.m_stack[this.top] = o;
        }
        
        public Object pop() {
            Object o;
            if (0 <= this.top) {
                o = this.m_stack[this.top];
                --this.top;
            }
            else {
                o = null;
            }
            return o;
        }
        
        public Object peek() {
            Object o;
            if (0 <= this.top) {
                o = this.m_stack[this.top];
            }
            else {
                o = null;
            }
            return o;
        }
        
        public Object peek(final int idx) {
            return this.m_stack[idx];
        }
        
        public boolean isEmpty() {
            return this.top < 0;
        }
        
        public boolean empty() {
            return this.top < 0;
        }
        
        public void clear() {
            for (int i = 0; i <= this.top; ++i) {
                this.m_stack[i] = null;
            }
            this.top = -1;
        }
        
        public Object getElement(final int index) {
            return this.m_stack[index];
        }
    }
}
