// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellProtection;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCellProtectionImpl extends XmlComplexContentImpl implements CTCellProtection
{
    private static final long serialVersionUID = 1L;
    private static final QName LOCKED$0;
    private static final QName HIDDEN$2;
    
    public CTCellProtectionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public boolean getLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellProtectionImpl.LOCKED$0);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellProtectionImpl.LOCKED$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellProtectionImpl.LOCKED$0) != null;
        }
    }
    
    @Override
    public void setLocked(final boolean locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellProtectionImpl.LOCKED$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellProtectionImpl.LOCKED$0);
            }
            target.setBooleanValue(locked);
        }
    }
    
    @Override
    public void xsetLocked(final XmlBoolean locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellProtectionImpl.LOCKED$0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellProtectionImpl.LOCKED$0);
            }
            target.set(locked);
        }
    }
    
    @Override
    public void unsetLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellProtectionImpl.LOCKED$0);
        }
    }
    
    @Override
    public boolean getHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellProtectionImpl.HIDDEN$2);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellProtectionImpl.HIDDEN$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellProtectionImpl.HIDDEN$2) != null;
        }
    }
    
    @Override
    public void setHidden(final boolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellProtectionImpl.HIDDEN$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellProtectionImpl.HIDDEN$2);
            }
            target.setBooleanValue(hidden);
        }
    }
    
    @Override
    public void xsetHidden(final XmlBoolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellProtectionImpl.HIDDEN$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellProtectionImpl.HIDDEN$2);
            }
            target.set(hidden);
        }
    }
    
    @Override
    public void unsetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellProtectionImpl.HIDDEN$2);
        }
    }
    
    static {
        LOCKED$0 = new QName("", "locked");
        HIDDEN$2 = new QName("", "hidden");
    }
}
