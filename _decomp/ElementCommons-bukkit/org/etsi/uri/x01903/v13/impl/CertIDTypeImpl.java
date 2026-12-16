// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.SimpleValue;
import org.w3.x2000.x09.xmldsig.X509IssuerSerialType;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.DigestAlgAndValueType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.CertIDType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CertIDTypeImpl extends XmlComplexContentImpl implements CertIDType
{
    private static final long serialVersionUID = 1L;
    private static final QName CERTDIGEST$0;
    private static final QName ISSUERSERIAL$2;
    private static final QName URI$4;
    
    public CertIDTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public DigestAlgAndValueType getCertDigest() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestAlgAndValueType target = null;
            target = (DigestAlgAndValueType)this.get_store().find_element_user(CertIDTypeImpl.CERTDIGEST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCertDigest(final DigestAlgAndValueType certDigest) {
        this.generatedSetterHelperImpl(certDigest, CertIDTypeImpl.CERTDIGEST$0, 0, (short)1);
    }
    
    @Override
    public DigestAlgAndValueType addNewCertDigest() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestAlgAndValueType target = null;
            target = (DigestAlgAndValueType)this.get_store().add_element_user(CertIDTypeImpl.CERTDIGEST$0);
            return target;
        }
    }
    
    @Override
    public X509IssuerSerialType getIssuerSerial() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            X509IssuerSerialType target = null;
            target = (X509IssuerSerialType)this.get_store().find_element_user(CertIDTypeImpl.ISSUERSERIAL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setIssuerSerial(final X509IssuerSerialType issuerSerial) {
        this.generatedSetterHelperImpl(issuerSerial, CertIDTypeImpl.ISSUERSERIAL$2, 0, (short)1);
    }
    
    @Override
    public X509IssuerSerialType addNewIssuerSerial() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            X509IssuerSerialType target = null;
            target = (X509IssuerSerialType)this.get_store().add_element_user(CertIDTypeImpl.ISSUERSERIAL$2);
            return target;
        }
    }
    
    @Override
    public String getURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CertIDTypeImpl.URI$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(CertIDTypeImpl.URI$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CertIDTypeImpl.URI$4) != null;
        }
    }
    
    @Override
    public void setURI(final String uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CertIDTypeImpl.URI$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CertIDTypeImpl.URI$4);
            }
            target.setStringValue(uri);
        }
    }
    
    @Override
    public void xsetURI(final XmlAnyURI uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(CertIDTypeImpl.URI$4);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(CertIDTypeImpl.URI$4);
            }
            target.set(uri);
        }
    }
    
    @Override
    public void unsetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CertIDTypeImpl.URI$4);
        }
    }
    
    static {
        CERTDIGEST$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CertDigest");
        ISSUERSERIAL$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "IssuerSerial");
        URI$4 = new QName("", "URI");
    }
}
