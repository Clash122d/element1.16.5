// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.STGapAmount;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTGapAmount;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGapAmountImpl extends XmlComplexContentImpl implements CTGapAmount
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTGapAmountImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGapAmountImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGapAmountImpl.VAL$0);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STGapAmount xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGapAmount target = null;
            target = (STGapAmount)this.get_store().find_attribute_user(CTGapAmountImpl.VAL$0);
            if (target == null) {
                target = (STGapAmount)this.get_default_attribute_value(CTGapAmountImpl.VAL$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGapAmountImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final Object val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGapAmountImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGapAmountImpl.VAL$0);
            }
            target.setObjectValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STGapAmount val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGapAmount target = null;
            target = (STGapAmount)this.get_store().find_attribute_user(CTGapAmountImpl.VAL$0);
            if (target == null) {
                target = (STGapAmount)this.get_store().add_attribute_user(CTGapAmountImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGapAmountImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
