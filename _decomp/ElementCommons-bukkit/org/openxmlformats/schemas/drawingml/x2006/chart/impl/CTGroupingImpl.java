// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.chart.STGrouping;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTGrouping;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGroupingImpl extends XmlComplexContentImpl implements CTGrouping
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTGroupingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STGrouping.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupingImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGroupingImpl.VAL$0);
            }
            if (target == null) {
                return null;
            }
            return (STGrouping.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STGrouping xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGrouping target = null;
            target = (STGrouping)this.get_store().find_attribute_user(CTGroupingImpl.VAL$0);
            if (target == null) {
                target = (STGrouping)this.get_default_attribute_value(CTGroupingImpl.VAL$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupingImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final STGrouping.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupingImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupingImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STGrouping val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGrouping target = null;
            target = (STGrouping)this.get_store().find_attribute_user(CTGroupingImpl.VAL$0);
            if (target == null) {
                target = (STGrouping)this.get_store().add_attribute_user(CTGroupingImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupingImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
