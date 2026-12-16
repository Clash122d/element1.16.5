// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.etsi.uri.x01903.v13.CRLIdentifierType;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.DigestAlgAndValueType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.CRLRefType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CRLRefTypeImpl extends XmlComplexContentImpl implements CRLRefType
{
    private static final long serialVersionUID = 1L;
    private static final QName DIGESTALGANDVALUE$0;
    private static final QName CRLIDENTIFIER$2;
    
    public CRLRefTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public DigestAlgAndValueType getDigestAlgAndValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestAlgAndValueType target = null;
            target = (DigestAlgAndValueType)this.get_store().find_element_user(CRLRefTypeImpl.DIGESTALGANDVALUE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setDigestAlgAndValue(final DigestAlgAndValueType digestAlgAndValue) {
        this.generatedSetterHelperImpl(digestAlgAndValue, CRLRefTypeImpl.DIGESTALGANDVALUE$0, 0, (short)1);
    }
    
    @Override
    public DigestAlgAndValueType addNewDigestAlgAndValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestAlgAndValueType target = null;
            target = (DigestAlgAndValueType)this.get_store().add_element_user(CRLRefTypeImpl.DIGESTALGANDVALUE$0);
            return target;
        }
    }
    
    @Override
    public CRLIdentifierType getCRLIdentifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CRLIdentifierType target = null;
            target = (CRLIdentifierType)this.get_store().find_element_user(CRLRefTypeImpl.CRLIDENTIFIER$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCRLIdentifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CRLRefTypeImpl.CRLIDENTIFIER$2) != 0;
        }
    }
    
    @Override
    public void setCRLIdentifier(final CRLIdentifierType crlIdentifier) {
        this.generatedSetterHelperImpl(crlIdentifier, CRLRefTypeImpl.CRLIDENTIFIER$2, 0, (short)1);
    }
    
    @Override
    public CRLIdentifierType addNewCRLIdentifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CRLIdentifierType target = null;
            target = (CRLIdentifierType)this.get_store().add_element_user(CRLRefTypeImpl.CRLIDENTIFIER$2);
            return target;
        }
    }
    
    @Override
    public void unsetCRLIdentifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CRLRefTypeImpl.CRLIDENTIFIER$2, 0);
        }
    }
    
    static {
        DIGESTALGANDVALUE$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "DigestAlgAndValue");
        CRLIDENTIFIER$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CRLIdentifier");
    }
}
