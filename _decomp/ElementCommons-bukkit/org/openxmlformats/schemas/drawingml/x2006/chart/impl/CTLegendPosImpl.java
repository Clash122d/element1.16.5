// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.chart.STLegendPos;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLegendPos;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLegendPosImpl extends XmlComplexContentImpl implements CTLegendPos
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTLegendPosImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STLegendPos.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLegendPosImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTLegendPosImpl.VAL$0);
            }
            if (target == null) {
                return null;
            }
            return (STLegendPos.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STLegendPos xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLegendPos target = null;
            target = (STLegendPos)this.get_store().find_attribute_user(CTLegendPosImpl.VAL$0);
            if (target == null) {
                target = (STLegendPos)this.get_default_attribute_value(CTLegendPosImpl.VAL$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLegendPosImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final STLegendPos.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLegendPosImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLegendPosImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STLegendPos val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLegendPos target = null;
            target = (STLegendPos)this.get_store().find_attribute_user(CTLegendPosImpl.VAL$0);
            if (target == null) {
                target = (STLegendPos)this.get_store().add_attribute_user(CTLegendPosImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLegendPosImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
