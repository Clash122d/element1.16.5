// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.SimpleValue;
import org.etsi.uri.x01903.v13.UnsignedPropertiesType;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.SignedPropertiesType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.QualifyingPropertiesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class QualifyingPropertiesTypeImpl extends XmlComplexContentImpl implements QualifyingPropertiesType
{
    private static final long serialVersionUID = 1L;
    private static final QName SIGNEDPROPERTIES$0;
    private static final QName UNSIGNEDPROPERTIES$2;
    private static final QName TARGET$4;
    private static final QName ID$6;
    
    public QualifyingPropertiesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public SignedPropertiesType getSignedProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignedPropertiesType target = null;
            target = (SignedPropertiesType)this.get_store().find_element_user(QualifyingPropertiesTypeImpl.SIGNEDPROPERTIES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSignedProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(QualifyingPropertiesTypeImpl.SIGNEDPROPERTIES$0) != 0;
        }
    }
    
    @Override
    public void setSignedProperties(final SignedPropertiesType signedProperties) {
        this.generatedSetterHelperImpl(signedProperties, QualifyingPropertiesTypeImpl.SIGNEDPROPERTIES$0, 0, (short)1);
    }
    
    @Override
    public SignedPropertiesType addNewSignedProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignedPropertiesType target = null;
            target = (SignedPropertiesType)this.get_store().add_element_user(QualifyingPropertiesTypeImpl.SIGNEDPROPERTIES$0);
            return target;
        }
    }
    
    @Override
    public void unsetSignedProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(QualifyingPropertiesTypeImpl.SIGNEDPROPERTIES$0, 0);
        }
    }
    
    @Override
    public UnsignedPropertiesType getUnsignedProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            UnsignedPropertiesType target = null;
            target = (UnsignedPropertiesType)this.get_store().find_element_user(QualifyingPropertiesTypeImpl.UNSIGNEDPROPERTIES$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUnsignedProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(QualifyingPropertiesTypeImpl.UNSIGNEDPROPERTIES$2) != 0;
        }
    }
    
    @Override
    public void setUnsignedProperties(final UnsignedPropertiesType unsignedProperties) {
        this.generatedSetterHelperImpl(unsignedProperties, QualifyingPropertiesTypeImpl.UNSIGNEDPROPERTIES$2, 0, (short)1);
    }
    
    @Override
    public UnsignedPropertiesType addNewUnsignedProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            UnsignedPropertiesType target = null;
            target = (UnsignedPropertiesType)this.get_store().add_element_user(QualifyingPropertiesTypeImpl.UNSIGNEDPROPERTIES$2);
            return target;
        }
    }
    
    @Override
    public void unsetUnsignedProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(QualifyingPropertiesTypeImpl.UNSIGNEDPROPERTIES$2, 0);
        }
    }
    
    @Override
    public String getTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(QualifyingPropertiesTypeImpl.TARGET$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(QualifyingPropertiesTypeImpl.TARGET$4);
            return target;
        }
    }
    
    @Override
    public void setTarget(final String targetValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(QualifyingPropertiesTypeImpl.TARGET$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(QualifyingPropertiesTypeImpl.TARGET$4);
            }
            target.setStringValue(targetValue);
        }
    }
    
    @Override
    public void xsetTarget(final XmlAnyURI targetValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(QualifyingPropertiesTypeImpl.TARGET$4);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(QualifyingPropertiesTypeImpl.TARGET$4);
            }
            target.set(targetValue);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(QualifyingPropertiesTypeImpl.ID$6);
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
            target = (XmlID)this.get_store().find_attribute_user(QualifyingPropertiesTypeImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(QualifyingPropertiesTypeImpl.ID$6) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(QualifyingPropertiesTypeImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(QualifyingPropertiesTypeImpl.ID$6);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(QualifyingPropertiesTypeImpl.ID$6);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(QualifyingPropertiesTypeImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(QualifyingPropertiesTypeImpl.ID$6);
        }
    }
    
    static {
        SIGNEDPROPERTIES$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SignedProperties");
        UNSIGNEDPROPERTIES$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "UnsignedProperties");
        TARGET$4 = new QName("", "Target");
        ID$6 = new QName("", "Id");
    }
}
