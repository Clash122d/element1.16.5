// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

import org.w3c.dom.Attr;

class NameSpaceSymbEntry implements Cloneable
{
    final String prefix;
    final String uri;
    final Attr n;
    String lastrendered;
    boolean rendered;
    
    NameSpaceSymbEntry(final String name, final Attr n, final boolean rendered, final String prefix) {
        this.lastrendered = null;
        this.rendered = false;
        this.uri = name;
        this.rendered = rendered;
        this.n = n;
        this.prefix = prefix;
    }
    
    public NameSpaceSymbEntry clone() {
        try {
            return (NameSpaceSymbEntry)super.clone();
        }
        catch (final CloneNotSupportedException e) {
            return null;
        }
    }
}
