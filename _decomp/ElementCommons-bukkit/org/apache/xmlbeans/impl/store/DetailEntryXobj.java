// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.soap.DetailEntry;

class DetailEntryXobj extends SoapElementXobj implements DetailEntry
{
    @Override
    Xobj newNode(final Locale l) {
        return new DetailEntryXobj(l, this._name);
    }
    
    DetailEntryXobj(final Locale l, final QName name) {
        super(l, name);
    }
}
