// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.w3c.dom.Document;
import org.apache.xmlbeans.impl.soap.SOAPBodyElement;
import org.apache.xmlbeans.impl.soap.Name;
import org.apache.xmlbeans.impl.soap.SOAPException;
import org.apache.xmlbeans.impl.soap.SOAPFault;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.soap.SOAPBody;

class SoapBodyXobj extends SoapElementXobj implements SOAPBody
{
    SoapBodyXobj(final Locale l, final QName name) {
        super(l, name);
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new SoapBodyXobj(l, this._name);
    }
    
    @Override
    public boolean hasFault() {
        return DomImpl.soapBody_hasFault(this);
    }
    
    @Override
    public SOAPFault addFault() throws SOAPException {
        return DomImpl.soapBody_addFault(this);
    }
    
    @Override
    public SOAPFault getFault() {
        return DomImpl.soapBody_getFault(this);
    }
    
    @Override
    public SOAPBodyElement addBodyElement(final Name name) {
        return DomImpl.soapBody_addBodyElement(this, name);
    }
    
    @Override
    public SOAPBodyElement addDocument(final Document document) {
        return DomImpl.soapBody_addDocument(this, document);
    }
    
    @Override
    public SOAPFault addFault(final Name name, final String s) throws SOAPException {
        return DomImpl.soapBody_addFault(this, name, s);
    }
    
    @Override
    public SOAPFault addFault(final Name faultCode, final String faultString, final java.util.Locale locale) throws SOAPException {
        return DomImpl.soapBody_addFault(this, faultCode, faultString, locale);
    }
}
