// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.STFirstSliceAng;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTFirstSliceAng;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFirstSliceAngImpl extends XmlComplexContentImpl implements CTFirstSliceAng
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTFirstSliceAngImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public int getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFirstSliceAngImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTFirstSliceAngImpl.VAL$0);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STFirstSliceAng xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFirstSliceAng target = null;
            target = (STFirstSliceAng)this.get_store().find_attribute_user(CTFirstSliceAngImpl.VAL$0);
            if (target == null) {
                target = (STFirstSliceAng)this.get_default_attribute_value(CTFirstSliceAngImpl.VAL$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFirstSliceAngImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final int val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFirstSliceAngImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFirstSliceAngImpl.VAL$0);
            }
            target.setIntValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STFirstSliceAng val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFirstSliceAng target = null;
            target = (STFirstSliceAng)this.get_store().find_attribute_user(CTFirstSliceAngImpl.VAL$0);
            if (target == null) {
                target = (STFirstSliceAng)this.get_store().add_attribute_user(CTFirstSliceAngImpl.VAL$0);
            }
            target.set((XmlObject)val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFirstSliceAngImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
