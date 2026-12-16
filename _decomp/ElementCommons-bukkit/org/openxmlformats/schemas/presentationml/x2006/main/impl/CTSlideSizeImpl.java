// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.presentationml.x2006.main.STSlideSizeType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.STSlideSizeCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideSize;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSlideSizeImpl extends XmlComplexContentImpl implements CTSlideSize
{
    private static final long serialVersionUID = 1L;
    private static final QName CX$0;
    private static final QName CY$2;
    private static final QName TYPE$4;
    
    public CTSlideSizeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public int getCx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideSizeImpl.CX$0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STSlideSizeCoordinate xgetCx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideSizeCoordinate target = null;
            target = (STSlideSizeCoordinate)this.get_store().find_attribute_user(CTSlideSizeImpl.CX$0);
            return target;
        }
    }
    
    @Override
    public void setCx(final int cx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideSizeImpl.CX$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideSizeImpl.CX$0);
            }
            target.setIntValue(cx);
        }
    }
    
    @Override
    public void xsetCx(final STSlideSizeCoordinate cx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideSizeCoordinate target = null;
            target = (STSlideSizeCoordinate)this.get_store().find_attribute_user(CTSlideSizeImpl.CX$0);
            if (target == null) {
                target = (STSlideSizeCoordinate)this.get_store().add_attribute_user(CTSlideSizeImpl.CX$0);
            }
            target.set(cx);
        }
    }
    
    @Override
    public int getCy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideSizeImpl.CY$2);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STSlideSizeCoordinate xgetCy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideSizeCoordinate target = null;
            target = (STSlideSizeCoordinate)this.get_store().find_attribute_user(CTSlideSizeImpl.CY$2);
            return target;
        }
    }
    
    @Override
    public void setCy(final int cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideSizeImpl.CY$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideSizeImpl.CY$2);
            }
            target.setIntValue(cy);
        }
    }
    
    @Override
    public void xsetCy(final STSlideSizeCoordinate cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideSizeCoordinate target = null;
            target = (STSlideSizeCoordinate)this.get_store().find_attribute_user(CTSlideSizeImpl.CY$2);
            if (target == null) {
                target = (STSlideSizeCoordinate)this.get_store().add_attribute_user(CTSlideSizeImpl.CY$2);
            }
            target.set(cy);
        }
    }
    
    @Override
    public STSlideSizeType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideSizeImpl.TYPE$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSlideSizeImpl.TYPE$4);
            }
            if (target == null) {
                return null;
            }
            return (STSlideSizeType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STSlideSizeType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideSizeType target = null;
            target = (STSlideSizeType)this.get_store().find_attribute_user(CTSlideSizeImpl.TYPE$4);
            if (target == null) {
                target = (STSlideSizeType)this.get_default_attribute_value(CTSlideSizeImpl.TYPE$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideSizeImpl.TYPE$4) != null;
        }
    }
    
    @Override
    public void setType(final STSlideSizeType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideSizeImpl.TYPE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideSizeImpl.TYPE$4);
            }
            target.setEnumValue((StringEnumAbstractBase)type);
        }
    }
    
    @Override
    public void xsetType(final STSlideSizeType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideSizeType target = null;
            target = (STSlideSizeType)this.get_store().find_attribute_user(CTSlideSizeImpl.TYPE$4);
            if (target == null) {
                target = (STSlideSizeType)this.get_store().add_attribute_user(CTSlideSizeImpl.TYPE$4);
            }
            target.set((XmlObject)type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideSizeImpl.TYPE$4);
        }
    }
    
    static {
        CX$0 = new QName("", "cx");
        CY$2 = new QName("", "cy");
        TYPE$4 = new QName("", "type");
    }
}
