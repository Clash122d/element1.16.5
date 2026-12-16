// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.etsi.uri.x01903.v13.SignerRoleType;
import org.etsi.uri.x01903.v13.SignatureProductionPlaceType;
import org.etsi.uri.x01903.v13.SignaturePolicyIdentifierType;
import org.etsi.uri.x01903.v13.CertIDListType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlDateTime;
import org.apache.xmlbeans.SimpleValue;
import java.util.Calendar;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.SignedSignaturePropertiesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SignedSignaturePropertiesTypeImpl extends XmlComplexContentImpl implements SignedSignaturePropertiesType
{
    private static final long serialVersionUID = 1L;
    private static final QName SIGNINGTIME$0;
    private static final QName SIGNINGCERTIFICATE$2;
    private static final QName SIGNATUREPOLICYIDENTIFIER$4;
    private static final QName SIGNATUREPRODUCTIONPLACE$6;
    private static final QName SIGNERROLE$8;
    private static final QName ID$10;
    
    public SignedSignaturePropertiesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Calendar getSigningTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(SignedSignaturePropertiesTypeImpl.SIGNINGTIME$0, 0);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public XmlDateTime xgetSigningTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(SignedSignaturePropertiesTypeImpl.SIGNINGTIME$0, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetSigningTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignedSignaturePropertiesTypeImpl.SIGNINGTIME$0) != 0;
        }
    }
    
    @Override
    public void setSigningTime(final Calendar signingTime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(SignedSignaturePropertiesTypeImpl.SIGNINGTIME$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(SignedSignaturePropertiesTypeImpl.SIGNINGTIME$0);
            }
            target.setCalendarValue(signingTime);
        }
    }
    
    @Override
    public void xsetSigningTime(final XmlDateTime signingTime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(SignedSignaturePropertiesTypeImpl.SIGNINGTIME$0, 0);
            if (target == null) {
                target = (XmlDateTime)this.get_store().add_element_user(SignedSignaturePropertiesTypeImpl.SIGNINGTIME$0);
            }
            target.set(signingTime);
        }
    }
    
    @Override
    public void unsetSigningTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignedSignaturePropertiesTypeImpl.SIGNINGTIME$0, 0);
        }
    }
    
    @Override
    public CertIDListType getSigningCertificate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertIDListType target = null;
            target = (CertIDListType)this.get_store().find_element_user(SignedSignaturePropertiesTypeImpl.SIGNINGCERTIFICATE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSigningCertificate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignedSignaturePropertiesTypeImpl.SIGNINGCERTIFICATE$2) != 0;
        }
    }
    
    @Override
    public void setSigningCertificate(final CertIDListType signingCertificate) {
        this.generatedSetterHelperImpl(signingCertificate, SignedSignaturePropertiesTypeImpl.SIGNINGCERTIFICATE$2, 0, (short)1);
    }
    
    @Override
    public CertIDListType addNewSigningCertificate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertIDListType target = null;
            target = (CertIDListType)this.get_store().add_element_user(SignedSignaturePropertiesTypeImpl.SIGNINGCERTIFICATE$2);
            return target;
        }
    }
    
    @Override
    public void unsetSigningCertificate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignedSignaturePropertiesTypeImpl.SIGNINGCERTIFICATE$2, 0);
        }
    }
    
    @Override
    public SignaturePolicyIdentifierType getSignaturePolicyIdentifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignaturePolicyIdentifierType target = null;
            target = (SignaturePolicyIdentifierType)this.get_store().find_element_user(SignedSignaturePropertiesTypeImpl.SIGNATUREPOLICYIDENTIFIER$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSignaturePolicyIdentifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignedSignaturePropertiesTypeImpl.SIGNATUREPOLICYIDENTIFIER$4) != 0;
        }
    }
    
    @Override
    public void setSignaturePolicyIdentifier(final SignaturePolicyIdentifierType signaturePolicyIdentifier) {
        this.generatedSetterHelperImpl(signaturePolicyIdentifier, SignedSignaturePropertiesTypeImpl.SIGNATUREPOLICYIDENTIFIER$4, 0, (short)1);
    }
    
    @Override
    public SignaturePolicyIdentifierType addNewSignaturePolicyIdentifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignaturePolicyIdentifierType target = null;
            target = (SignaturePolicyIdentifierType)this.get_store().add_element_user(SignedSignaturePropertiesTypeImpl.SIGNATUREPOLICYIDENTIFIER$4);
            return target;
        }
    }
    
    @Override
    public void unsetSignaturePolicyIdentifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignedSignaturePropertiesTypeImpl.SIGNATUREPOLICYIDENTIFIER$4, 0);
        }
    }
    
    @Override
    public SignatureProductionPlaceType getSignatureProductionPlace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignatureProductionPlaceType target = null;
            target = (SignatureProductionPlaceType)this.get_store().find_element_user(SignedSignaturePropertiesTypeImpl.SIGNATUREPRODUCTIONPLACE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSignatureProductionPlace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignedSignaturePropertiesTypeImpl.SIGNATUREPRODUCTIONPLACE$6) != 0;
        }
    }
    
    @Override
    public void setSignatureProductionPlace(final SignatureProductionPlaceType signatureProductionPlace) {
        this.generatedSetterHelperImpl((XmlObject)signatureProductionPlace, SignedSignaturePropertiesTypeImpl.SIGNATUREPRODUCTIONPLACE$6, 0, (short)1);
    }
    
    @Override
    public SignatureProductionPlaceType addNewSignatureProductionPlace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignatureProductionPlaceType target = null;
            target = (SignatureProductionPlaceType)this.get_store().add_element_user(SignedSignaturePropertiesTypeImpl.SIGNATUREPRODUCTIONPLACE$6);
            return target;
        }
    }
    
    @Override
    public void unsetSignatureProductionPlace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignedSignaturePropertiesTypeImpl.SIGNATUREPRODUCTIONPLACE$6, 0);
        }
    }
    
    @Override
    public SignerRoleType getSignerRole() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignerRoleType target = null;
            target = (SignerRoleType)this.get_store().find_element_user(SignedSignaturePropertiesTypeImpl.SIGNERROLE$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSignerRole() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignedSignaturePropertiesTypeImpl.SIGNERROLE$8) != 0;
        }
    }
    
    @Override
    public void setSignerRole(final SignerRoleType signerRole) {
        this.generatedSetterHelperImpl(signerRole, SignedSignaturePropertiesTypeImpl.SIGNERROLE$8, 0, (short)1);
    }
    
    @Override
    public SignerRoleType addNewSignerRole() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignerRoleType target = null;
            target = (SignerRoleType)this.get_store().add_element_user(SignedSignaturePropertiesTypeImpl.SIGNERROLE$8);
            return target;
        }
    }
    
    @Override
    public void unsetSignerRole() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignedSignaturePropertiesTypeImpl.SIGNERROLE$8, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SignedSignaturePropertiesTypeImpl.ID$10);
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
            target = (XmlID)this.get_store().find_attribute_user(SignedSignaturePropertiesTypeImpl.ID$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(SignedSignaturePropertiesTypeImpl.ID$10) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SignedSignaturePropertiesTypeImpl.ID$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SignedSignaturePropertiesTypeImpl.ID$10);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(SignedSignaturePropertiesTypeImpl.ID$10);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(SignedSignaturePropertiesTypeImpl.ID$10);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(SignedSignaturePropertiesTypeImpl.ID$10);
        }
    }
    
    static {
        SIGNINGTIME$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SigningTime");
        SIGNINGCERTIFICATE$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SigningCertificate");
        SIGNATUREPOLICYIDENTIFIER$4 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SignaturePolicyIdentifier");
        SIGNATUREPRODUCTIONPLACE$6 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SignatureProductionPlace");
        SIGNERROLE$8 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SignerRole");
        ID$10 = new QName("", "Id");
    }
}
