// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedHpsMeasure;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSignedHpsMeasure;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSignedHpsMeasureImpl extends XmlComplexContentImpl implements CTSignedHpsMeasure
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTSignedHpsMeasureImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignedHpsMeasureImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STSignedHpsMeasure xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedHpsMeasure target = null;
            target = (STSignedHpsMeasure)this.get_store().find_attribute_user(CTSignedHpsMeasureImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final Object val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignedHpsMeasureImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignedHpsMeasureImpl.VAL$0);
            }
            target.setObjectValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STSignedHpsMeasure val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedHpsMeasure target = null;
            target = (STSignedHpsMeasure)this.get_store().find_attribute_user(CTSignedHpsMeasureImpl.VAL$0);
            if (target == null) {
                target = (STSignedHpsMeasure)this.get_store().add_attribute_user(CTSignedHpsMeasureImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
    }
}
