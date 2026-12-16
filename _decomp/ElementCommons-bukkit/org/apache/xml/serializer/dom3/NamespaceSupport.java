// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.serializer.dom3;

import java.util.NoSuchElementException;
import java.util.Enumeration;

public class NamespaceSupport
{
    static final String PREFIX_XML;
    static final String PREFIX_XMLNS;
    public static final String XML_URI;
    public static final String XMLNS_URI;
    protected String[] fNamespace;
    protected int fNamespaceSize;
    protected int[] fContext;
    protected int fCurrentContext;
    protected String[] fPrefixes;
    
    public NamespaceSupport() {
        this.fNamespace = new String[32];
        this.fContext = new int[8];
        this.fPrefixes = new String[16];
    }
    
    public void reset() {
        this.fNamespaceSize = 0;
        this.fCurrentContext = 0;
        this.fContext[this.fCurrentContext] = this.fNamespaceSize;
        this.fNamespace[this.fNamespaceSize++] = NamespaceSupport.PREFIX_XML;
        this.fNamespace[this.fNamespaceSize++] = NamespaceSupport.XML_URI;
        this.fNamespace[this.fNamespaceSize++] = NamespaceSupport.PREFIX_XMLNS;
        this.fNamespace[this.fNamespaceSize++] = NamespaceSupport.XMLNS_URI;
        ++this.fCurrentContext;
    }
    
    public void pushContext() {
        if (this.fCurrentContext + 1 == this.fContext.length) {
            final int[] contextarray = new int[this.fContext.length * 2];
            System.arraycopy(this.fContext, 0, contextarray, 0, this.fContext.length);
            this.fContext = contextarray;
        }
        this.fContext[++this.fCurrentContext] = this.fNamespaceSize;
    }
    
    public void popContext() {
        this.fNamespaceSize = this.fContext[this.fCurrentContext--];
    }
    
    public boolean declarePrefix(final String prefix, final String uri) {
        if (prefix == NamespaceSupport.PREFIX_XML || prefix == NamespaceSupport.PREFIX_XMLNS) {
            return false;
        }
        for (int i = this.fNamespaceSize; i > this.fContext[this.fCurrentContext]; i -= 2) {
            if (this.fNamespace[i - 2].equals(prefix)) {
                this.fNamespace[i - 1] = uri;
                return true;
            }
        }
        if (this.fNamespaceSize == this.fNamespace.length) {
            final String[] namespacearray = new String[this.fNamespaceSize * 2];
            System.arraycopy(this.fNamespace, 0, namespacearray, 0, this.fNamespaceSize);
            this.fNamespace = namespacearray;
        }
        this.fNamespace[this.fNamespaceSize++] = prefix;
        this.fNamespace[this.fNamespaceSize++] = uri;
        return true;
    }
    
    public String getURI(final String prefix) {
        for (int i = this.fNamespaceSize; i > 0; i -= 2) {
            if (this.fNamespace[i - 2].equals(prefix)) {
                return this.fNamespace[i - 1];
            }
        }
        return null;
    }
    
    public String getPrefix(final String uri) {
        for (int i = this.fNamespaceSize; i > 0; i -= 2) {
            if (this.fNamespace[i - 1].equals(uri) && this.getURI(this.fNamespace[i - 2]).equals(uri)) {
                return this.fNamespace[i - 2];
            }
        }
        return null;
    }
    
    public int getDeclaredPrefixCount() {
        return (this.fNamespaceSize - this.fContext[this.fCurrentContext]) / 2;
    }
    
    public String getDeclaredPrefixAt(final int index) {
        return this.fNamespace[this.fContext[this.fCurrentContext] + index * 2];
    }
    
    public Enumeration getAllPrefixes() {
        int count = 0;
        if (this.fPrefixes.length < this.fNamespace.length / 2) {
            final String[] prefixes = new String[this.fNamespaceSize];
            this.fPrefixes = prefixes;
        }
        String prefix = null;
        boolean unique = true;
        for (int i = 2; i < this.fNamespaceSize - 2; i += 2) {
            prefix = this.fNamespace[i + 2];
            for (int k = 0; k < count; ++k) {
                if (this.fPrefixes[k] == prefix) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                this.fPrefixes[count++] = prefix;
            }
            unique = true;
        }
        return new Prefixes(this.fPrefixes, count);
    }
    
    static {
        PREFIX_XML = "xml".intern();
        PREFIX_XMLNS = "xmlns".intern();
        XML_URI = "http://www.w3.org/XML/1998/namespace".intern();
        XMLNS_URI = "http://www.w3.org/2000/xmlns/".intern();
    }
    
    protected final class Prefixes implements Enumeration
    {
        private String[] prefixes;
        private int counter;
        private int size;
        
        public Prefixes(final String[] prefixes, final int size) {
            this.counter = 0;
            this.size = 0;
            this.prefixes = prefixes;
            this.size = size;
        }
        
        public boolean hasMoreElements() {
            return this.counter < this.size;
        }
        
        public Object nextElement() {
            if (this.counter < this.size) {
                return NamespaceSupport.this.fPrefixes[this.counter++];
            }
            throw new NoSuchElementException("Illegal access to Namespace prefixes enumeration.");
        }
        
        public String toString() {
            final StringBuffer buf = new StringBuffer();
            for (int i = 0; i < this.size; ++i) {
                buf.append(this.prefixes[i]);
                buf.append(" ");
            }
            return buf.toString();
        }
    }
}
