// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.apache.xmlbeans.impl.soap.SOAPElement;
import org.apache.xmlbeans.impl.soap.Text;

class SaajCdataNode extends CdataNode implements Text
{
    public SaajCdataNode(final Locale l) {
        super(l);
    }
    
    @Override
    public boolean isComment() {
        return DomImpl._soapText_isComment(this);
    }
    
    @Override
    public void detachNode() {
        DomImpl._soapNode_detachNode(this);
    }
    
    @Override
    public void recycleNode() {
        DomImpl._soapNode_recycleNode(this);
    }
    
    @Override
    public String getValue() {
        return DomImpl._soapNode_getValue(this);
    }
    
    @Override
    public void setValue(final String value) {
        DomImpl._soapNode_setValue(this, value);
    }
    
    @Override
    public SOAPElement getParentElement() {
        return DomImpl._soapNode_getParentElement(this);
    }
    
    @Override
    public void setParentElement(final SOAPElement p) {
        DomImpl._soapNode_setParentElement(this, p);
    }
}
