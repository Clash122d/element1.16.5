// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.soap.SOAPHeaderElement;

class SoapHeaderElementXobj extends SoapElementXobj implements SOAPHeaderElement
{
    SoapHeaderElementXobj(final Locale l, final QName name) {
        super(l, name);
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new SoapHeaderElementXobj(l, this._name);
    }
    
    @Override
    public void setMustUnderstand(final boolean mustUnderstand) {
        DomImpl.soapHeaderElement_setMustUnderstand(this, mustUnderstand);
    }
    
    @Override
    public boolean getMustUnderstand() {
        return DomImpl.soapHeaderElement_getMustUnderstand(this);
    }
    
    @Override
    public void setActor(final String actor) {
        DomImpl.soapHeaderElement_setActor(this, actor);
    }
    
    @Override
    public String getActor() {
        return DomImpl.soapHeaderElement_getActor(this);
    }
}
