// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHpsMeasure;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHpsMeasure;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTHpsMeasureImpl extends XmlComplexContentImpl implements CTHpsMeasure
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTHpsMeasureImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHpsMeasureImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STHpsMeasure xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHpsMeasure target = null;
            target = (STHpsMeasure)this.get_store().find_attribute_user(CTHpsMeasureImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final Object val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHpsMeasureImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHpsMeasureImpl.VAL$0);
            }
            target.setObjectValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STHpsMeasure val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHpsMeasure target = null;
            target = (STHpsMeasure)this.get_store().find_attribute_user(CTHpsMeasureImpl.VAL$0);
            if (target == null) {
                target = (STHpsMeasure)this.get_store().add_attribute_user(CTHpsMeasureImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
    }
}
