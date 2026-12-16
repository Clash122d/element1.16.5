// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STTextBulletStartAtNum;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAutonumberScheme;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextAutonumberBullet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextAutonumberBulletImpl extends XmlComplexContentImpl implements CTTextAutonumberBullet
{
    private static final long serialVersionUID = 1L;
    private static final QName TYPE$0;
    private static final QName STARTAT$2;
    
    public CTTextAutonumberBulletImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STTextAutonumberScheme.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextAutonumberBulletImpl.TYPE$0);
            if (target == null) {
                return null;
            }
            return (STTextAutonumberScheme.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextAutonumberScheme xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextAutonumberScheme target = null;
            target = (STTextAutonumberScheme)this.get_store().find_attribute_user(CTTextAutonumberBulletImpl.TYPE$0);
            return target;
        }
    }
    
    @Override
    public void setType(final STTextAutonumberScheme.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextAutonumberBulletImpl.TYPE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextAutonumberBulletImpl.TYPE$0);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STTextAutonumberScheme type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextAutonumberScheme target = null;
            target = (STTextAutonumberScheme)this.get_store().find_attribute_user(CTTextAutonumberBulletImpl.TYPE$0);
            if (target == null) {
                target = (STTextAutonumberScheme)this.get_store().add_attribute_user(CTTextAutonumberBulletImpl.TYPE$0);
            }
            target.set(type);
        }
    }
    
    @Override
    public int getStartAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextAutonumberBulletImpl.STARTAT$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextAutonumberBulletImpl.STARTAT$2);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STTextBulletStartAtNum xgetStartAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextBulletStartAtNum target = null;
            target = (STTextBulletStartAtNum)this.get_store().find_attribute_user(CTTextAutonumberBulletImpl.STARTAT$2);
            if (target == null) {
                target = (STTextBulletStartAtNum)this.get_default_attribute_value(CTTextAutonumberBulletImpl.STARTAT$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStartAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextAutonumberBulletImpl.STARTAT$2) != null;
        }
    }
    
    @Override
    public void setStartAt(final int startAt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextAutonumberBulletImpl.STARTAT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextAutonumberBulletImpl.STARTAT$2);
            }
            target.setIntValue(startAt);
        }
    }
    
    @Override
    public void xsetStartAt(final STTextBulletStartAtNum startAt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextBulletStartAtNum target = null;
            target = (STTextBulletStartAtNum)this.get_store().find_attribute_user(CTTextAutonumberBulletImpl.STARTAT$2);
            if (target == null) {
                target = (STTextBulletStartAtNum)this.get_store().add_attribute_user(CTTextAutonumberBulletImpl.STARTAT$2);
            }
            target.set(startAt);
        }
    }
    
    @Override
    public void unsetStartAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextAutonumberBulletImpl.STARTAT$2);
        }
    }
    
    static {
        TYPE$0 = new QName("", "type");
        STARTAT$2 = new QName("", "startAt");
    }
}
