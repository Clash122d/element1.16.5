// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STVerticalJc;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVerticalJc;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTVerticalJcImpl extends XmlComplexContentImpl implements CTVerticalJc
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTVerticalJcImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STVerticalJc.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVerticalJcImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STVerticalJc.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STVerticalJc xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVerticalJc target = null;
            target = (STVerticalJc)this.get_store().find_attribute_user(CTVerticalJcImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STVerticalJc.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVerticalJcImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTVerticalJcImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STVerticalJc val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVerticalJc target = null;
            target = (STVerticalJc)this.get_store().find_attribute_user(CTVerticalJcImpl.VAL$0);
            if (target == null) {
                target = (STVerticalJc)this.get_store().add_attribute_user(CTVerticalJcImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
    }
}
