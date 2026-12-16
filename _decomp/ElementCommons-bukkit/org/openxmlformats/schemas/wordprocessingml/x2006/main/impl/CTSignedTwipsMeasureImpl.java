// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedTwipsMeasure;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSignedTwipsMeasure;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSignedTwipsMeasureImpl extends XmlComplexContentImpl implements CTSignedTwipsMeasure
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTSignedTwipsMeasureImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignedTwipsMeasureImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STSignedTwipsMeasure xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTSignedTwipsMeasureImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final Object val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignedTwipsMeasureImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignedTwipsMeasureImpl.VAL$0);
            }
            target.setObjectValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STSignedTwipsMeasure val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSignedTwipsMeasure target = null;
            target = (STSignedTwipsMeasure)this.get_store().find_attribute_user(CTSignedTwipsMeasureImpl.VAL$0);
            if (target == null) {
                target = (STSignedTwipsMeasure)this.get_store().add_attribute_user(CTSignedTwipsMeasureImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
    }
}
