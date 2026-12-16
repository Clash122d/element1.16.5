// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.xpackage.x2006.digitalSignature.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.xpackage.x2006.digitalSignature.CTSignatureTime;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.xpackage.x2006.digitalSignature.SignatureTimeDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SignatureTimeDocumentImpl extends XmlComplexContentImpl implements SignatureTimeDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName SIGNATURETIME$0;
    
    public SignatureTimeDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSignatureTime getSignatureTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureTime target = null;
            target = (CTSignatureTime)this.get_store().find_element_user(SignatureTimeDocumentImpl.SIGNATURETIME$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSignatureTime(final CTSignatureTime signatureTime) {
        this.generatedSetterHelperImpl(signatureTime, SignatureTimeDocumentImpl.SIGNATURETIME$0, 0, (short)1);
    }
    
    @Override
    public CTSignatureTime addNewSignatureTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureTime target = null;
            target = (CTSignatureTime)this.get_store().add_element_user(SignatureTimeDocumentImpl.SIGNATURETIME$0);
            return target;
        }
    }
    
    static {
        SIGNATURETIME$0 = new QName("http://schemas.openxmlformats.org/package/2006/digital-signature", "SignatureTime");
    }
}
