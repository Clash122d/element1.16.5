// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumberOrPercent;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STZoom;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTZoom;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTZoomImpl extends XmlComplexContentImpl implements CTZoom
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName PERCENT$2;
    
    public CTZoomImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STZoom.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTZoomImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STZoom.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STZoom xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STZoom target = null;
            target = (STZoom)this.get_store().find_attribute_user(CTZoomImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTZoomImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final STZoom.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTZoomImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTZoomImpl.VAL$0);
            }
            target.setEnumValue((StringEnumAbstractBase)val);
        }
    }
    
    @Override
    public void xsetVal(final STZoom val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STZoom target = null;
            target = (STZoom)this.get_store().find_attribute_user(CTZoomImpl.VAL$0);
            if (target == null) {
                target = (STZoom)this.get_store().add_attribute_user(CTZoomImpl.VAL$0);
            }
            target.set((XmlObject)val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTZoomImpl.VAL$0);
        }
    }
    
    @Override
    public Object getPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTZoomImpl.PERCENT$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STDecimalNumberOrPercent xgetPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumberOrPercent target = null;
            target = (STDecimalNumberOrPercent)this.get_store().find_attribute_user(CTZoomImpl.PERCENT$2);
            return target;
        }
    }
    
    @Override
    public void setPercent(final Object percent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTZoomImpl.PERCENT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTZoomImpl.PERCENT$2);
            }
            target.setObjectValue(percent);
        }
    }
    
    @Override
    public void xsetPercent(final STDecimalNumberOrPercent percent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumberOrPercent target = null;
            target = (STDecimalNumberOrPercent)this.get_store().find_attribute_user(CTZoomImpl.PERCENT$2);
            if (target == null) {
                target = (STDecimalNumberOrPercent)this.get_store().add_attribute_user(CTZoomImpl.PERCENT$2);
            }
            target.set(percent);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        PERCENT$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "percent");
    }
}
