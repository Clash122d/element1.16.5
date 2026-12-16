// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.STAxisUnit;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxisUnit;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAxisUnitImpl extends XmlComplexContentImpl implements CTAxisUnit
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTAxisUnitImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public double getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAxisUnitImpl.VAL$0);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public STAxisUnit xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAxisUnit target = null;
            target = (STAxisUnit)this.get_store().find_attribute_user(CTAxisUnitImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final double val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAxisUnitImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAxisUnitImpl.VAL$0);
            }
            target.setDoubleValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STAxisUnit val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAxisUnit target = null;
            target = (STAxisUnit)this.get_store().find_attribute_user(CTAxisUnitImpl.VAL$0);
            if (target == null) {
                target = (STAxisUnit)this.get_store().add_attribute_user(CTAxisUnitImpl.VAL$0);
            }
            target.set((XmlObject)val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
