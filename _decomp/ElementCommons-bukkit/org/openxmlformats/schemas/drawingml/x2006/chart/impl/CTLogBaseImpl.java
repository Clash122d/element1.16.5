// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.STLogBase;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLogBase;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLogBaseImpl extends XmlComplexContentImpl implements CTLogBase
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTLogBaseImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public double getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLogBaseImpl.VAL$0);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public STLogBase xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLogBase target = null;
            target = (STLogBase)this.get_store().find_attribute_user(CTLogBaseImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final double val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLogBaseImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLogBaseImpl.VAL$0);
            }
            target.setDoubleValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STLogBase val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLogBase target = null;
            target = (STLogBase)this.get_store().find_attribute_user(CTLogBaseImpl.VAL$0);
            if (target == null) {
                target = (STLogBase)this.get_store().add_attribute_user(CTLogBaseImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
