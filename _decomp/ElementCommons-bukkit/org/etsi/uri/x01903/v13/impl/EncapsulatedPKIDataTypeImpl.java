// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.EncapsulatedPKIDataType;
import org.apache.xmlbeans.impl.values.JavaBase64HolderEx;

public class EncapsulatedPKIDataTypeImpl extends JavaBase64HolderEx implements EncapsulatedPKIDataType
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName ENCODING$2;
    
    public EncapsulatedPKIDataTypeImpl(final SchemaType sType) {
        super(sType, true);
    }
    
    protected EncapsulatedPKIDataTypeImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ID$0);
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
            target = (XmlID)this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ID$0) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(EncapsulatedPKIDataTypeImpl.ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ID$0);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(EncapsulatedPKIDataTypeImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(EncapsulatedPKIDataTypeImpl.ID$0);
        }
    }
    
    @Override
    public String getEncoding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ENCODING$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetEncoding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ENCODING$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetEncoding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ENCODING$2) != null;
        }
    }
    
    @Override
    public void setEncoding(final String encoding) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ENCODING$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(EncapsulatedPKIDataTypeImpl.ENCODING$2);
            }
            target.setStringValue(encoding);
        }
    }
    
    @Override
    public void xsetEncoding(final XmlAnyURI encoding) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(EncapsulatedPKIDataTypeImpl.ENCODING$2);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(EncapsulatedPKIDataTypeImpl.ENCODING$2);
            }
            target.set(encoding);
        }
    }
    
    @Override
    public void unsetEncoding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(EncapsulatedPKIDataTypeImpl.ENCODING$2);
        }
    }
    
    static {
        ID$0 = new QName("", "Id");
        ENCODING$2 = new QName("", "Encoding");
    }
}
