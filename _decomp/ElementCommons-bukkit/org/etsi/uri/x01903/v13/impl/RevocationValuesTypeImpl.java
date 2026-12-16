// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.etsi.uri.x01903.v13.OtherCertStatusValuesType;
import org.etsi.uri.x01903.v13.OCSPValuesType;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.CRLValuesType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.RevocationValuesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class RevocationValuesTypeImpl extends XmlComplexContentImpl implements RevocationValuesType
{
    private static final long serialVersionUID = 1L;
    private static final QName CRLVALUES$0;
    private static final QName OCSPVALUES$2;
    private static final QName OTHERVALUES$4;
    private static final QName ID$6;
    
    public RevocationValuesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CRLValuesType getCRLValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CRLValuesType target = null;
            target = (CRLValuesType)this.get_store().find_element_user(RevocationValuesTypeImpl.CRLVALUES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCRLValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RevocationValuesTypeImpl.CRLVALUES$0) != 0;
        }
    }
    
    @Override
    public void setCRLValues(final CRLValuesType crlValues) {
        this.generatedSetterHelperImpl(crlValues, RevocationValuesTypeImpl.CRLVALUES$0, 0, (short)1);
    }
    
    @Override
    public CRLValuesType addNewCRLValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CRLValuesType target = null;
            target = (CRLValuesType)this.get_store().add_element_user(RevocationValuesTypeImpl.CRLVALUES$0);
            return target;
        }
    }
    
    @Override
    public void unsetCRLValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RevocationValuesTypeImpl.CRLVALUES$0, 0);
        }
    }
    
    @Override
    public OCSPValuesType getOCSPValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OCSPValuesType target = null;
            target = (OCSPValuesType)this.get_store().find_element_user(RevocationValuesTypeImpl.OCSPVALUES$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOCSPValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RevocationValuesTypeImpl.OCSPVALUES$2) != 0;
        }
    }
    
    @Override
    public void setOCSPValues(final OCSPValuesType ocspValues) {
        this.generatedSetterHelperImpl(ocspValues, RevocationValuesTypeImpl.OCSPVALUES$2, 0, (short)1);
    }
    
    @Override
    public OCSPValuesType addNewOCSPValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OCSPValuesType target = null;
            target = (OCSPValuesType)this.get_store().add_element_user(RevocationValuesTypeImpl.OCSPVALUES$2);
            return target;
        }
    }
    
    @Override
    public void unsetOCSPValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RevocationValuesTypeImpl.OCSPVALUES$2, 0);
        }
    }
    
    @Override
    public OtherCertStatusValuesType getOtherValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OtherCertStatusValuesType target = null;
            target = (OtherCertStatusValuesType)this.get_store().find_element_user(RevocationValuesTypeImpl.OTHERVALUES$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOtherValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RevocationValuesTypeImpl.OTHERVALUES$4) != 0;
        }
    }
    
    @Override
    public void setOtherValues(final OtherCertStatusValuesType otherValues) {
        this.generatedSetterHelperImpl((XmlObject)otherValues, RevocationValuesTypeImpl.OTHERVALUES$4, 0, (short)1);
    }
    
    @Override
    public OtherCertStatusValuesType addNewOtherValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OtherCertStatusValuesType target = null;
            target = (OtherCertStatusValuesType)this.get_store().add_element_user(RevocationValuesTypeImpl.OTHERVALUES$4);
            return target;
        }
    }
    
    @Override
    public void unsetOtherValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RevocationValuesTypeImpl.OTHERVALUES$4, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RevocationValuesTypeImpl.ID$6);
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
            target = (XmlID)this.get_store().find_attribute_user(RevocationValuesTypeImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(RevocationValuesTypeImpl.ID$6) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RevocationValuesTypeImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(RevocationValuesTypeImpl.ID$6);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(RevocationValuesTypeImpl.ID$6);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(RevocationValuesTypeImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(RevocationValuesTypeImpl.ID$6);
        }
    }
    
    static {
        CRLVALUES$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CRLValues");
        OCSPVALUES$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "OCSPValues");
        OTHERVALUES$4 = new QName("http://uri.etsi.org/01903/v1.3.2#", "OtherValues");
        ID$6 = new QName("", "Id");
    }
}
