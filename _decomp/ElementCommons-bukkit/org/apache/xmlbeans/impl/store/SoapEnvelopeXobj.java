// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.apache.xmlbeans.impl.soap.Name;
import org.apache.xmlbeans.impl.soap.SOAPHeader;
import org.apache.xmlbeans.impl.soap.SOAPException;
import org.apache.xmlbeans.impl.soap.SOAPBody;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.soap.SOAPEnvelope;

class SoapEnvelopeXobj extends SoapElementXobj implements SOAPEnvelope
{
    SoapEnvelopeXobj(final Locale l, final QName name) {
        super(l, name);
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new SoapEnvelopeXobj(l, this._name);
    }
    
    @Override
    public SOAPBody addBody() throws SOAPException {
        return DomImpl._soapEnvelope_addBody(this);
    }
    
    @Override
    public SOAPBody getBody() throws SOAPException {
        return DomImpl._soapEnvelope_getBody(this);
    }
    
    @Override
    public SOAPHeader getHeader() throws SOAPException {
        return DomImpl._soapEnvelope_getHeader(this);
    }
    
    @Override
    public SOAPHeader addHeader() throws SOAPException {
        return DomImpl._soapEnvelope_addHeader(this);
    }
    
    @Override
    public Name createName(final String localName) {
        return DomImpl._soapEnvelope_createName(this, localName);
    }
    
    @Override
    public Name createName(final String localName, final String prefix, final String namespaceURI) {
        return DomImpl._soapEnvelope_createName(this, localName, prefix, namespaceURI);
    }
}
