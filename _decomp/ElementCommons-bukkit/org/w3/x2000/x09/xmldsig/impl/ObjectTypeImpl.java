// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig.impl;

import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.w3.x2000.x09.xmldsig.ObjectType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ObjectTypeImpl extends XmlComplexContentImpl implements ObjectType
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName MIMETYPE$2;
    private static final QName ENCODING$4;
    
    public ObjectTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ObjectTypeImpl.ID$0);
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
            target = (XmlID)this.get_store().find_attribute_user(ObjectTypeImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ObjectTypeImpl.ID$0) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ObjectTypeImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ObjectTypeImpl.ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(ObjectTypeImpl.ID$0);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(ObjectTypeImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ObjectTypeImpl.ID$0);
        }
    }
    
    @Override
    public String getMimeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ObjectTypeImpl.MIMETYPE$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetMimeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ObjectTypeImpl.MIMETYPE$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetMimeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ObjectTypeImpl.MIMETYPE$2) != null;
        }
    }
    
    @Override
    public void setMimeType(final String mimeType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ObjectTypeImpl.MIMETYPE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ObjectTypeImpl.MIMETYPE$2);
            }
            target.setStringValue(mimeType);
        }
    }
    
    @Override
    public void xsetMimeType(final XmlString mimeType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ObjectTypeImpl.MIMETYPE$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(ObjectTypeImpl.MIMETYPE$2);
            }
            target.set(mimeType);
        }
    }
    
    @Override
    public void unsetMimeType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ObjectTypeImpl.MIMETYPE$2);
        }
    }
    
    @Override
    public String getEncoding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ObjectTypeImpl.ENCODING$4);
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
            target = (XmlAnyURI)this.get_store().find_attribute_user(ObjectTypeImpl.ENCODING$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetEncoding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ObjectTypeImpl.ENCODING$4) != null;
        }
    }
    
    @Override
    public void setEncoding(final String encoding) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ObjectTypeImpl.ENCODING$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ObjectTypeImpl.ENCODING$4);
            }
            target.setStringValue(encoding);
        }
    }
    
    @Override
    public void xsetEncoding(final XmlAnyURI encoding) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(ObjectTypeImpl.ENCODING$4);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(ObjectTypeImpl.ENCODING$4);
            }
            target.set(encoding);
        }
    }
    
    @Override
    public void unsetEncoding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ObjectTypeImpl.ENCODING$4);
        }
    }
    
    static {
        ID$0 = new QName("", "Id");
        MIMETYPE$2 = new QName("", "MimeType");
        ENCODING$4 = new QName("", "Encoding");
    }
}
