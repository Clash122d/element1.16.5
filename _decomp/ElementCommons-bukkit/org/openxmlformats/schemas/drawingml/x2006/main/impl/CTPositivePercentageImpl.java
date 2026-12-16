// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositivePercentage;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositivePercentage;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPositivePercentageImpl extends XmlComplexContentImpl implements CTPositivePercentage
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTPositivePercentageImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPositivePercentageImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPositivePercentage xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTPositivePercentageImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final Object val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPositivePercentageImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPositivePercentageImpl.VAL$0);
            }
            target.setObjectValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STPositivePercentage val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTPositivePercentageImpl.VAL$0);
            if (target == null) {
                target = (STPositivePercentage)this.get_store().add_attribute_user(CTPositivePercentageImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
