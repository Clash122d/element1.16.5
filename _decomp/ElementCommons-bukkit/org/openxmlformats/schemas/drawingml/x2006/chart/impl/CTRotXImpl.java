// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.STRotX;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRotX;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRotXImpl extends XmlComplexContentImpl implements CTRotX
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTRotXImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public byte getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRotXImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRotXImpl.VAL$0);
            }
            if (target == null) {
                return 0;
            }
            return target.getByteValue();
        }
    }
    
    @Override
    public STRotX xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRotX target = null;
            target = (STRotX)this.get_store().find_attribute_user(CTRotXImpl.VAL$0);
            if (target == null) {
                target = (STRotX)this.get_default_attribute_value(CTRotXImpl.VAL$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRotXImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final byte val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRotXImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRotXImpl.VAL$0);
            }
            target.setByteValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STRotX val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRotX target = null;
            target = (STRotX)this.get_store().find_attribute_user(CTRotXImpl.VAL$0);
            if (target == null) {
                target = (STRotX)this.get_store().add_attribute_user(CTRotXImpl.VAL$0);
            }
            target.set((XmlObject)val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRotXImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
