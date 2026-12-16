// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTUnsignedIntImpl extends XmlComplexContentImpl implements CTUnsignedInt
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTUnsignedIntImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTUnsignedIntImpl.VAL$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTUnsignedIntImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final long val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTUnsignedIntImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTUnsignedIntImpl.VAL$0);
            }
            target.setLongValue(val);
        }
    }
    
    @Override
    public void xsetVal(final XmlUnsignedInt val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTUnsignedIntImpl.VAL$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTUnsignedIntImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
