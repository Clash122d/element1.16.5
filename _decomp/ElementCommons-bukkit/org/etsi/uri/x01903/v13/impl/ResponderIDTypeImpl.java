// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlBase64Binary;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.ResponderIDType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ResponderIDTypeImpl extends XmlComplexContentImpl implements ResponderIDType
{
    private static final long serialVersionUID = 1L;
    private static final QName BYNAME$0;
    private static final QName BYKEY$2;
    
    public ResponderIDTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getByName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(ResponderIDTypeImpl.BYNAME$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetByName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(ResponderIDTypeImpl.BYNAME$0, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetByName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ResponderIDTypeImpl.BYNAME$0) != 0;
        }
    }
    
    @Override
    public void setByName(final String byName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(ResponderIDTypeImpl.BYNAME$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(ResponderIDTypeImpl.BYNAME$0);
            }
            target.setStringValue(byName);
        }
    }
    
    @Override
    public void xsetByName(final XmlString byName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(ResponderIDTypeImpl.BYNAME$0, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(ResponderIDTypeImpl.BYNAME$0);
            }
            target.set(byName);
        }
    }
    
    @Override
    public void unsetByName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ResponderIDTypeImpl.BYNAME$0, 0);
        }
    }
    
    @Override
    public byte[] getByKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(ResponderIDTypeImpl.BYKEY$2, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetByKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(ResponderIDTypeImpl.BYKEY$2, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetByKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ResponderIDTypeImpl.BYKEY$2) != 0;
        }
    }
    
    @Override
    public void setByKey(final byte[] byKey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(ResponderIDTypeImpl.BYKEY$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(ResponderIDTypeImpl.BYKEY$2);
            }
            target.setByteArrayValue(byKey);
        }
    }
    
    @Override
    public void xsetByKey(final XmlBase64Binary byKey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(ResponderIDTypeImpl.BYKEY$2, 0);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_element_user(ResponderIDTypeImpl.BYKEY$2);
            }
            target.set(byKey);
        }
    }
    
    @Override
    public void unsetByKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ResponderIDTypeImpl.BYKEY$2, 0);
        }
    }
    
    static {
        BYNAME$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "ByName");
        BYKEY$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "ByKey");
    }
}
