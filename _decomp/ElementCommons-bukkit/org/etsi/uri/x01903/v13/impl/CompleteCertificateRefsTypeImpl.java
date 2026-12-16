// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.CertIDListType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.CompleteCertificateRefsType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CompleteCertificateRefsTypeImpl extends XmlComplexContentImpl implements CompleteCertificateRefsType
{
    private static final long serialVersionUID = 1L;
    private static final QName CERTREFS$0;
    private static final QName ID$2;
    
    public CompleteCertificateRefsTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CertIDListType getCertRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertIDListType target = null;
            target = (CertIDListType)this.get_store().find_element_user(CompleteCertificateRefsTypeImpl.CERTREFS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCertRefs(final CertIDListType certRefs) {
        this.generatedSetterHelperImpl(certRefs, CompleteCertificateRefsTypeImpl.CERTREFS$0, 0, (short)1);
    }
    
    @Override
    public CertIDListType addNewCertRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertIDListType target = null;
            target = (CertIDListType)this.get_store().add_element_user(CompleteCertificateRefsTypeImpl.CERTREFS$0);
            return target;
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CompleteCertificateRefsTypeImpl.ID$2);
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
            target = (XmlID)this.get_store().find_attribute_user(CompleteCertificateRefsTypeImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CompleteCertificateRefsTypeImpl.ID$2) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CompleteCertificateRefsTypeImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CompleteCertificateRefsTypeImpl.ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(CompleteCertificateRefsTypeImpl.ID$2);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(CompleteCertificateRefsTypeImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CompleteCertificateRefsTypeImpl.ID$2);
        }
    }
    
    static {
        CERTREFS$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CertRefs");
        ID$2 = new QName("", "Id");
    }
}
