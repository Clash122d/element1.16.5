// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.etsi.uri.x01903.v13.UnsignedDataObjectPropertiesType;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.UnsignedSignaturePropertiesType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.UnsignedPropertiesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class UnsignedPropertiesTypeImpl extends XmlComplexContentImpl implements UnsignedPropertiesType
{
    private static final long serialVersionUID = 1L;
    private static final QName UNSIGNEDSIGNATUREPROPERTIES$0;
    private static final QName UNSIGNEDDATAOBJECTPROPERTIES$2;
    private static final QName ID$4;
    
    public UnsignedPropertiesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public UnsignedSignaturePropertiesType getUnsignedSignatureProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            UnsignedSignaturePropertiesType target = null;
            target = (UnsignedSignaturePropertiesType)this.get_store().find_element_user(UnsignedPropertiesTypeImpl.UNSIGNEDSIGNATUREPROPERTIES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUnsignedSignatureProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedPropertiesTypeImpl.UNSIGNEDSIGNATUREPROPERTIES$0) != 0;
        }
    }
    
    @Override
    public void setUnsignedSignatureProperties(final UnsignedSignaturePropertiesType unsignedSignatureProperties) {
        this.generatedSetterHelperImpl(unsignedSignatureProperties, UnsignedPropertiesTypeImpl.UNSIGNEDSIGNATUREPROPERTIES$0, 0, (short)1);
    }
    
    @Override
    public UnsignedSignaturePropertiesType addNewUnsignedSignatureProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            UnsignedSignaturePropertiesType target = null;
            target = (UnsignedSignaturePropertiesType)this.get_store().add_element_user(UnsignedPropertiesTypeImpl.UNSIGNEDSIGNATUREPROPERTIES$0);
            return target;
        }
    }
    
    @Override
    public void unsetUnsignedSignatureProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedPropertiesTypeImpl.UNSIGNEDSIGNATUREPROPERTIES$0, 0);
        }
    }
    
    @Override
    public UnsignedDataObjectPropertiesType getUnsignedDataObjectProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            UnsignedDataObjectPropertiesType target = null;
            target = (UnsignedDataObjectPropertiesType)this.get_store().find_element_user(UnsignedPropertiesTypeImpl.UNSIGNEDDATAOBJECTPROPERTIES$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUnsignedDataObjectProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedPropertiesTypeImpl.UNSIGNEDDATAOBJECTPROPERTIES$2) != 0;
        }
    }
    
    @Override
    public void setUnsignedDataObjectProperties(final UnsignedDataObjectPropertiesType unsignedDataObjectProperties) {
        this.generatedSetterHelperImpl((XmlObject)unsignedDataObjectProperties, UnsignedPropertiesTypeImpl.UNSIGNEDDATAOBJECTPROPERTIES$2, 0, (short)1);
    }
    
    @Override
    public UnsignedDataObjectPropertiesType addNewUnsignedDataObjectProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            UnsignedDataObjectPropertiesType target = null;
            target = (UnsignedDataObjectPropertiesType)this.get_store().add_element_user(UnsignedPropertiesTypeImpl.UNSIGNEDDATAOBJECTPROPERTIES$2);
            return target;
        }
    }
    
    @Override
    public void unsetUnsignedDataObjectProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedPropertiesTypeImpl.UNSIGNEDDATAOBJECTPROPERTIES$2, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(UnsignedPropertiesTypeImpl.ID$4);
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
            target = (XmlID)this.get_store().find_attribute_user(UnsignedPropertiesTypeImpl.ID$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(UnsignedPropertiesTypeImpl.ID$4) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(UnsignedPropertiesTypeImpl.ID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(UnsignedPropertiesTypeImpl.ID$4);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(UnsignedPropertiesTypeImpl.ID$4);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(UnsignedPropertiesTypeImpl.ID$4);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(UnsignedPropertiesTypeImpl.ID$4);
        }
    }
    
    static {
        UNSIGNEDSIGNATUREPROPERTIES$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "UnsignedSignatureProperties");
        UNSIGNEDDATAOBJECTPROPERTIES$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "UnsignedDataObjectProperties");
        ID$4 = new QName("", "Id");
    }
}
