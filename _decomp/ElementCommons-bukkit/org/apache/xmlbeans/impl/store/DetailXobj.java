// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import java.util.Iterator;
import org.apache.xmlbeans.impl.soap.DetailEntry;
import org.apache.xmlbeans.impl.soap.Name;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.soap.Detail;

class DetailXobj extends SoapFaultElementXobj implements Detail
{
    DetailXobj(final Locale l, final QName name) {
        super(l, name);
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new DetailXobj(l, this._name);
    }
    
    @Override
    public DetailEntry addDetailEntry(final Name name) {
        return DomImpl.detail_addDetailEntry(this, name);
    }
    
    @Override
    public Iterator getDetailEntries() {
        return DomImpl.detail_getDetailEntries(this);
    }
}
