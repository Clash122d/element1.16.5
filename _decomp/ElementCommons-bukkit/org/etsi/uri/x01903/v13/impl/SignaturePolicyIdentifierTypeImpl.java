// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.SignaturePolicyIdType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.SignaturePolicyIdentifierType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SignaturePolicyIdentifierTypeImpl extends XmlComplexContentImpl implements SignaturePolicyIdentifierType
{
    private static final long serialVersionUID = 1L;
    private static final QName SIGNATUREPOLICYID$0;
    private static final QName SIGNATUREPOLICYIMPLIED$2;
    
    public SignaturePolicyIdentifierTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public SignaturePolicyIdType getSignaturePolicyId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignaturePolicyIdType target = null;
            target = (SignaturePolicyIdType)this.get_store().find_element_user(SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYID$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSignaturePolicyId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYID$0) != 0;
        }
    }
    
    @Override
    public void setSignaturePolicyId(final SignaturePolicyIdType signaturePolicyId) {
        this.generatedSetterHelperImpl((XmlObject)signaturePolicyId, SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYID$0, 0, (short)1);
    }
    
    @Override
    public SignaturePolicyIdType addNewSignaturePolicyId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignaturePolicyIdType target = null;
            target = (SignaturePolicyIdType)this.get_store().add_element_user(SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYID$0);
            return target;
        }
    }
    
    @Override
    public void unsetSignaturePolicyId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYID$0, 0);
        }
    }
    
    @Override
    public XmlObject getSignaturePolicyImplied() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlObject target = null;
            target = (XmlObject)this.get_store().find_element_user(SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYIMPLIED$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSignaturePolicyImplied() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYIMPLIED$2) != 0;
        }
    }
    
    @Override
    public void setSignaturePolicyImplied(final XmlObject signaturePolicyImplied) {
        this.generatedSetterHelperImpl(signaturePolicyImplied, SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYIMPLIED$2, 0, (short)1);
    }
    
    @Override
    public XmlObject addNewSignaturePolicyImplied() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlObject target = null;
            target = (XmlObject)this.get_store().add_element_user(SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYIMPLIED$2);
            return target;
        }
    }
    
    @Override
    public void unsetSignaturePolicyImplied() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignaturePolicyIdentifierTypeImpl.SIGNATUREPOLICYIMPLIED$2, 0);
        }
    }
    
    static {
        SIGNATUREPOLICYID$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SignaturePolicyId");
        SIGNATUREPOLICYIMPLIED$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SignaturePolicyImplied");
    }
}
