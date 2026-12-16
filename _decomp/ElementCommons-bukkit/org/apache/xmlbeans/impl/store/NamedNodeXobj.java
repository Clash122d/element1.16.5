// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

abstract class NamedNodeXobj extends NodeXobj
{
    boolean _canHavePrefixUri;
    
    NamedNodeXobj(final Locale l, final int kind, final int domType) {
        super(l, kind, domType);
        this._canHavePrefixUri = true;
    }
    
    @Override
    public boolean nodeCanHavePrefixUri() {
        return this._canHavePrefixUri;
    }
}
