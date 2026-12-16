// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STLineEndLength;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineEndWidth;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineEndType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineEndProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLineEndPropertiesImpl extends XmlComplexContentImpl implements CTLineEndProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName TYPE$0;
    private static final QName W$2;
    private static final QName LEN$4;
    
    public CTLineEndPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STLineEndType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.TYPE$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTLineEndPropertiesImpl.TYPE$0);
            }
            if (target == null) {
                return null;
            }
            return (STLineEndType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STLineEndType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineEndType target = null;
            target = (STLineEndType)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.TYPE$0);
            if (target == null) {
                target = (STLineEndType)this.get_default_attribute_value(CTLineEndPropertiesImpl.TYPE$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLineEndPropertiesImpl.TYPE$0) != null;
        }
    }
    
    @Override
    public void setType(final STLineEndType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.TYPE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLineEndPropertiesImpl.TYPE$0);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STLineEndType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineEndType target = null;
            target = (STLineEndType)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.TYPE$0);
            if (target == null) {
                target = (STLineEndType)this.get_store().add_attribute_user(CTLineEndPropertiesImpl.TYPE$0);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLineEndPropertiesImpl.TYPE$0);
        }
    }
    
    @Override
    public STLineEndWidth.Enum getW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.W$2);
            if (target == null) {
                return null;
            }
            return (STLineEndWidth.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STLineEndWidth xgetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineEndWidth target = null;
            target = (STLineEndWidth)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.W$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLineEndPropertiesImpl.W$2) != null;
        }
    }
    
    @Override
    public void setW(final STLineEndWidth.Enum w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.W$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLineEndPropertiesImpl.W$2);
            }
            target.setEnumValue(w);
        }
    }
    
    @Override
    public void xsetW(final STLineEndWidth w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineEndWidth target = null;
            target = (STLineEndWidth)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.W$2);
            if (target == null) {
                target = (STLineEndWidth)this.get_store().add_attribute_user(CTLineEndPropertiesImpl.W$2);
            }
            target.set(w);
        }
    }
    
    @Override
    public void unsetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLineEndPropertiesImpl.W$2);
        }
    }
    
    @Override
    public STLineEndLength.Enum getLen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.LEN$4);
            if (target == null) {
                return null;
            }
            return (STLineEndLength.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STLineEndLength xgetLen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineEndLength target = null;
            target = (STLineEndLength)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.LEN$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetLen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLineEndPropertiesImpl.LEN$4) != null;
        }
    }
    
    @Override
    public void setLen(final STLineEndLength.Enum len) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.LEN$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLineEndPropertiesImpl.LEN$4);
            }
            target.setEnumValue(len);
        }
    }
    
    @Override
    public void xsetLen(final STLineEndLength len) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineEndLength target = null;
            target = (STLineEndLength)this.get_store().find_attribute_user(CTLineEndPropertiesImpl.LEN$4);
            if (target == null) {
                target = (STLineEndLength)this.get_store().add_attribute_user(CTLineEndPropertiesImpl.LEN$4);
            }
            target.set(len);
        }
    }
    
    @Override
    public void unsetLen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLineEndPropertiesImpl.LEN$4);
        }
    }
    
    static {
        TYPE$0 = new QName("", "type");
        W$2 = new QName("", "w");
        LEN$4 = new QName("", "len");
    }
}
