// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.apache.xmlbeans.impl.soap.SOAPHeaderElement;
import org.apache.xmlbeans.impl.soap.Name;
import java.util.Iterator;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.soap.SOAPHeader;

class SoapHeaderXobj extends SoapElementXobj implements SOAPHeader
{
    SoapHeaderXobj(final Locale l, final QName name) {
        super(l, name);
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new SoapHeaderXobj(l, this._name);
    }
    
    @Override
    public Iterator examineAllHeaderElements() {
        return DomImpl.soapHeader_examineAllHeaderElements(this);
    }
    
    @Override
    public Iterator extractAllHeaderElements() {
        return DomImpl.soapHeader_extractAllHeaderElements(this);
    }
    
    @Override
    public Iterator examineHeaderElements(final String actor) {
        return DomImpl.soapHeader_examineHeaderElements(this, actor);
    }
    
    @Override
    public Iterator examineMustUnderstandHeaderElements(final String mustUnderstandString) {
        return DomImpl.soapHeader_examineMustUnderstandHeaderElements(this, mustUnderstandString);
    }
    
    @Override
    public Iterator extractHeaderElements(final String actor) {
        return DomImpl.soapHeader_extractHeaderElements(this, actor);
    }
    
    @Override
    public SOAPHeaderElement addHeaderElement(final Name name) {
        return DomImpl.soapHeader_addHeaderElement(this, name);
    }
}
