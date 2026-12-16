// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.etsi.uri.x01903.v13.OtherCertStatusRefsType;
import org.etsi.uri.x01903.v13.OCSPRefsType;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.CRLRefsType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.CompleteRevocationRefsType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CompleteRevocationRefsTypeImpl extends XmlComplexContentImpl implements CompleteRevocationRefsType
{
    private static final long serialVersionUID = 1L;
    private static final QName CRLREFS$0;
    private static final QName OCSPREFS$2;
    private static final QName OTHERREFS$4;
    private static final QName ID$6;
    
    public CompleteRevocationRefsTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CRLRefsType getCRLRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CRLRefsType target = null;
            target = (CRLRefsType)this.get_store().find_element_user(CompleteRevocationRefsTypeImpl.CRLREFS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCRLRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CompleteRevocationRefsTypeImpl.CRLREFS$0) != 0;
        }
    }
    
    @Override
    public void setCRLRefs(final CRLRefsType crlRefs) {
        this.generatedSetterHelperImpl(crlRefs, CompleteRevocationRefsTypeImpl.CRLREFS$0, 0, (short)1);
    }
    
    @Override
    public CRLRefsType addNewCRLRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CRLRefsType target = null;
            target = (CRLRefsType)this.get_store().add_element_user(CompleteRevocationRefsTypeImpl.CRLREFS$0);
            return target;
        }
    }
    
    @Override
    public void unsetCRLRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CompleteRevocationRefsTypeImpl.CRLREFS$0, 0);
        }
    }
    
    @Override
    public OCSPRefsType getOCSPRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OCSPRefsType target = null;
            target = (OCSPRefsType)this.get_store().find_element_user(CompleteRevocationRefsTypeImpl.OCSPREFS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOCSPRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CompleteRevocationRefsTypeImpl.OCSPREFS$2) != 0;
        }
    }
    
    @Override
    public void setOCSPRefs(final OCSPRefsType ocspRefs) {
        this.generatedSetterHelperImpl(ocspRefs, CompleteRevocationRefsTypeImpl.OCSPREFS$2, 0, (short)1);
    }
    
    @Override
    public OCSPRefsType addNewOCSPRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OCSPRefsType target = null;
            target = (OCSPRefsType)this.get_store().add_element_user(CompleteRevocationRefsTypeImpl.OCSPREFS$2);
            return target;
        }
    }
    
    @Override
    public void unsetOCSPRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CompleteRevocationRefsTypeImpl.OCSPREFS$2, 0);
        }
    }
    
    @Override
    public OtherCertStatusRefsType getOtherRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OtherCertStatusRefsType target = null;
            target = (OtherCertStatusRefsType)this.get_store().find_element_user(CompleteRevocationRefsTypeImpl.OTHERREFS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOtherRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CompleteRevocationRefsTypeImpl.OTHERREFS$4) != 0;
        }
    }
    
    @Override
    public void setOtherRefs(final OtherCertStatusRefsType otherRefs) {
        this.generatedSetterHelperImpl((XmlObject)otherRefs, CompleteRevocationRefsTypeImpl.OTHERREFS$4, 0, (short)1);
    }
    
    @Override
    public OtherCertStatusRefsType addNewOtherRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OtherCertStatusRefsType target = null;
            target = (OtherCertStatusRefsType)this.get_store().add_element_user(CompleteRevocationRefsTypeImpl.OTHERREFS$4);
            return target;
        }
    }
    
    @Override
    public void unsetOtherRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CompleteRevocationRefsTypeImpl.OTHERREFS$4, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CompleteRevocationRefsTypeImpl.ID$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlID xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(CompleteRevocationRefsTypeImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CompleteRevocationRefsTypeImpl.ID$6) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CompleteRevocationRefsTypeImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CompleteRevocationRefsTypeImpl.ID$6);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(CompleteRevocationRefsTypeImpl.ID$6);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(CompleteRevocationRefsTypeImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CompleteRevocationRefsTypeImpl.ID$6);
        }
    }
    
    static {
        CRLREFS$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CRLRefs");
        OCSPREFS$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "OCSPRefs");
        OTHERREFS$4 = new QName("http://uri.etsi.org/01903/v1.3.2#", "OtherRefs");
        ID$6 = new QName("", "Id");
    }
}
