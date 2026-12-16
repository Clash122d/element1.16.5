// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.soap.SOAPFaultElement;

class SoapFaultElementXobj extends SoapElementXobj implements SOAPFaultElement
{
    SoapFaultElementXobj(final Locale l, final QName name) {
        super(l, name);
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new SoapFaultElementXobj(l, this._name);
    }
}
