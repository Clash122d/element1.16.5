// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

class SoapPartDocXobj extends DocumentXobj
{
    SoapPartDom _soapPartDom;
    
    SoapPartDocXobj(final Locale l) {
        super(l);
        this._soapPartDom = new SoapPartDom(this);
    }
    
    @Override
    DomImpl.Dom getDom() {
        return this._soapPartDom;
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new SoapPartDocXobj(l);
    }
}
