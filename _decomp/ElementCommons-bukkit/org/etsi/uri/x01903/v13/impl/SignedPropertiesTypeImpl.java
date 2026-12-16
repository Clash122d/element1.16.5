// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.etsi.uri.x01903.v13.SignedDataObjectPropertiesType;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.SignedSignaturePropertiesType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.SignedPropertiesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SignedPropertiesTypeImpl extends XmlComplexContentImpl implements SignedPropertiesType
{
    private static final long serialVersionUID = 1L;
    private static final QName SIGNEDSIGNATUREPROPERTIES$0;
    private static final QName SIGNEDDATAOBJECTPROPERTIES$2;
    private static final QName ID$4;
    
    public SignedPropertiesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public SignedSignaturePropertiesType getSignedSignatureProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignedSignaturePropertiesType target = null;
            target = (SignedSignaturePropertiesType)this.get_store().find_element_user(SignedPropertiesTypeImpl.SIGNEDSIGNATUREPROPERTIES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSignedSignatureProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignedPropertiesTypeImpl.SIGNEDSIGNATUREPROPERTIES$0) != 0;
        }
    }
    
    @Override
    public void setSignedSignatureProperties(final SignedSignaturePropertiesType signedSignatureProperties) {
        this.generatedSetterHelperImpl(signedSignatureProperties, SignedPropertiesTypeImpl.SIGNEDSIGNATUREPROPERTIES$0, 0, (short)1);
    }
    
    @Override
    public SignedSignaturePropertiesType addNewSignedSignatureProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignedSignaturePropertiesType target = null;
            target = (SignedSignaturePropertiesType)this.get_store().add_element_user(SignedPropertiesTypeImpl.SIGNEDSIGNATUREPROPERTIES$0);
            return target;
        }
    }
    
    @Override
    public void unsetSignedSignatureProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignedPropertiesTypeImpl.SIGNEDSIGNATUREPROPERTIES$0, 0);
        }
    }
    
    @Override
    public SignedDataObjectPropertiesType getSignedDataObjectProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignedDataObjectPropertiesType target = null;
            target = (SignedDataObjectPropertiesType)this.get_store().find_element_user(SignedPropertiesTypeImpl.SIGNEDDATAOBJECTPROPERTIES$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSignedDataObjectProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignedPropertiesTypeImpl.SIGNEDDATAOBJECTPROPERTIES$2) != 0;
        }
    }
    
    @Override
    public void setSignedDataObjectProperties(final SignedDataObjectPropertiesType signedDataObjectProperties) {
        this.generatedSetterHelperImpl((XmlObject)signedDataObjectProperties, SignedPropertiesTypeImpl.SIGNEDDATAOBJECTPROPERTIES$2, 0, (short)1);
    }
    
    @Override
    public SignedDataObjectPropertiesType addNewSignedDataObjectProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignedDataObjectPropertiesType target = null;
            target = (SignedDataObjectPropertiesType)this.get_store().add_element_user(SignedPropertiesTypeImpl.SIGNEDDATAOBJECTPROPERTIES$2);
            return target;
        }
    }
    
    @Override
    public void unsetSignedDataObjectProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignedPropertiesTypeImpl.SIGNEDDATAOBJECTPROPERTIES$2, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SignedPropertiesTypeImpl.ID$4);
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
            target = (XmlID)this.get_store().find_attribute_user(SignedPropertiesTypeImpl.ID$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(SignedPropertiesTypeImpl.ID$4) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SignedPropertiesTypeImpl.ID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SignedPropertiesTypeImpl.ID$4);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(SignedPropertiesTypeImpl.ID$4);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(SignedPropertiesTypeImpl.ID$4);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(SignedPropertiesTypeImpl.ID$4);
        }
    }
    
    static {
        SIGNEDSIGNATUREPROPERTIES$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SignedSignatureProperties");
        SIGNEDDATAOBJECTPROPERTIES$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SignedDataObjectProperties");
        ID$4 = new QName("", "Id");
    }
}
