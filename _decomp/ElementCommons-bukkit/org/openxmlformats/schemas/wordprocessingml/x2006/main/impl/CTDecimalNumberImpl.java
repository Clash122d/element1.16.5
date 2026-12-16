// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import org.apache.xmlbeans.SimpleValue;
import java.math.BigInteger;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDecimalNumberImpl extends XmlComplexContentImpl implements CTDecimalNumber
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTDecimalNumberImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public BigInteger getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDecimalNumberImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTDecimalNumberImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final BigInteger val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDecimalNumberImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDecimalNumberImpl.VAL$0);
            }
            target.setBigIntegerValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STDecimalNumber val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTDecimalNumberImpl.VAL$0);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTDecimalNumberImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
    }
}
