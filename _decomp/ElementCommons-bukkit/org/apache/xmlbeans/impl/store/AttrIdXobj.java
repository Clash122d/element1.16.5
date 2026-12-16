// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import javax.xml.namespace.QName;

class AttrIdXobj extends AttrXobj
{
    AttrIdXobj(final Locale l, final QName name) {
        super(l, name);
    }
    
    @Override
    public boolean isId() {
        return true;
    }
}
