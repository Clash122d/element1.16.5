// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTblWidth;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STMeasurementOrPercent;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTblWidthImpl extends XmlComplexContentImpl implements CTTblWidth
{
    private static final long serialVersionUID = 1L;
    private static final QName W$0;
    private static final QName TYPE$2;
    
    public CTTblWidthImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTblWidthImpl.W$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STMeasurementOrPercent xgetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STMeasurementOrPercent target = null;
            target = (STMeasurementOrPercent)this.get_store().find_attribute_user(CTTblWidthImpl.W$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTblWidthImpl.W$0) != null;
        }
    }
    
    @Override
    public void setW(final Object w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTblWidthImpl.W$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTblWidthImpl.W$0);
            }
            target.setObjectValue(w);
        }
    }
    
    @Override
    public void xsetW(final STMeasurementOrPercent w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STMeasurementOrPercent target = null;
            target = (STMeasurementOrPercent)this.get_store().find_attribute_user(CTTblWidthImpl.W$0);
            if (target == null) {
                target = (STMeasurementOrPercent)this.get_store().add_attribute_user(CTTblWidthImpl.W$0);
            }
            target.set(w);
        }
    }
    
    @Override
    public void unsetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTblWidthImpl.W$0);
        }
    }
    
    @Override
    public STTblWidth.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTblWidthImpl.TYPE$2);
            if (target == null) {
                return null;
            }
            return (STTblWidth.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTblWidth xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTblWidth target = null;
            target = (STTblWidth)this.get_store().find_attribute_user(CTTblWidthImpl.TYPE$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTblWidthImpl.TYPE$2) != null;
        }
    }
    
    @Override
    public void setType(final STTblWidth.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTblWidthImpl.TYPE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTblWidthImpl.TYPE$2);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STTblWidth type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTblWidth target = null;
            target = (STTblWidth)this.get_store().find_attribute_user(CTTblWidthImpl.TYPE$2);
            if (target == null) {
                target = (STTblWidth)this.get_store().add_attribute_user(CTTblWidthImpl.TYPE$2);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTblWidthImpl.TYPE$2);
        }
    }
    
    static {
        W$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "w");
        TYPE$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "type");
    }
}
