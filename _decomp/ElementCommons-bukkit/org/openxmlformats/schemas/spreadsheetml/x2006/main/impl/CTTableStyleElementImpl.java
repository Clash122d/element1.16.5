// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDxfId;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STTableStyleType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyleElement;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableStyleElementImpl extends XmlComplexContentImpl implements CTTableStyleElement
{
    private static final long serialVersionUID = 1L;
    private static final QName TYPE$0;
    private static final QName SIZE$2;
    private static final QName DXFID$4;
    
    public CTTableStyleElementImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STTableStyleType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleElementImpl.TYPE$0);
            if (target == null) {
                return null;
            }
            return (STTableStyleType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTableStyleType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTableStyleType target = null;
            target = (STTableStyleType)this.get_store().find_attribute_user(CTTableStyleElementImpl.TYPE$0);
            return target;
        }
    }
    
    @Override
    public void setType(final STTableStyleType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleElementImpl.TYPE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleElementImpl.TYPE$0);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STTableStyleType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTableStyleType target = null;
            target = (STTableStyleType)this.get_store().find_attribute_user(CTTableStyleElementImpl.TYPE$0);
            if (target == null) {
                target = (STTableStyleType)this.get_store().add_attribute_user(CTTableStyleElementImpl.TYPE$0);
            }
            target.set(type);
        }
    }
    
    @Override
    public long getSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleElementImpl.SIZE$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableStyleElementImpl.SIZE$2);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableStyleElementImpl.SIZE$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTTableStyleElementImpl.SIZE$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleElementImpl.SIZE$2) != null;
        }
    }
    
    @Override
    public void setSize(final long size) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleElementImpl.SIZE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleElementImpl.SIZE$2);
            }
            target.setLongValue(size);
        }
    }
    
    @Override
    public void xsetSize(final XmlUnsignedInt size) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableStyleElementImpl.SIZE$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableStyleElementImpl.SIZE$2);
            }
            target.set(size);
        }
    }
    
    @Override
    public void unsetSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleElementImpl.SIZE$2);
        }
    }
    
    @Override
    public long getDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleElementImpl.DXFID$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableStyleElementImpl.DXFID$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleElementImpl.DXFID$4) != null;
        }
    }
    
    @Override
    public void setDxfId(final long dxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleElementImpl.DXFID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleElementImpl.DXFID$4);
            }
            target.setLongValue(dxfId);
        }
    }
    
    @Override
    public void xsetDxfId(final STDxfId dxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableStyleElementImpl.DXFID$4);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableStyleElementImpl.DXFID$4);
            }
            target.set(dxfId);
        }
    }
    
    @Override
    public void unsetDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleElementImpl.DXFID$4);
        }
    }
    
    static {
        TYPE$0 = new QName("", "type");
        SIZE$2 = new QName("", "size");
        DXFID$4 = new QName("", "dxfId");
    }
}
