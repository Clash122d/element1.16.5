// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig.impl;

import org.apache.xmlbeans.XmlObject;
import org.w3.x2000.x09.xmldsig.SignatureType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.w3.x2000.x09.xmldsig.SignatureDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SignatureDocumentImpl extends XmlComplexContentImpl implements SignatureDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName SIGNATURE$0;
    
    public SignatureDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public SignatureType getSignature() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignatureType target = null;
            target = (SignatureType)this.get_store().find_element_user(SignatureDocumentImpl.SIGNATURE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSignature(final SignatureType signature) {
        this.generatedSetterHelperImpl(signature, SignatureDocumentImpl.SIGNATURE$0, 0, (short)1);
    }
    
    @Override
    public SignatureType addNewSignature() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignatureType target = null;
            target = (SignatureType)this.get_store().add_element_user(SignatureDocumentImpl.SIGNATURE$0);
            return target;
        }
    }
    
    static {
        SIGNATURE$0 = new QName("http://www.w3.org/2000/09/xmldsig#", "Signature");
    }
}
