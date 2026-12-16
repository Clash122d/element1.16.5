// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.serializer.dom3;

import java.util.Vector;
import org.w3c.dom.DOMStringList;

final class DOMStringListImpl implements DOMStringList
{
    private Vector fStrings;
    
    DOMStringListImpl() {
        this.fStrings = new Vector();
    }
    
    DOMStringListImpl(final Vector params) {
        this.fStrings = params;
    }
    
    DOMStringListImpl(final String[] params) {
        this.fStrings = new Vector();
        if (params != null) {
            for (int i = 0; i < params.length; ++i) {
                this.fStrings.add(params[i]);
            }
        }
    }
    
    public String item(final int index) {
        try {
            return this.fStrings.elementAt(index);
        }
        catch (final ArrayIndexOutOfBoundsException e) {
            return null;
        }
    }
    
    public int getLength() {
        return this.fStrings.size();
    }
    
    public boolean contains(final String param) {
        return this.fStrings.contains(param);
    }
    
    public void add(final String param) {
        this.fStrings.add(param);
    }
}
