// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHeightRule;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHeight;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTHeightImpl extends XmlComplexContentImpl implements CTHeight
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName HRULE$2;
    
    public CTHeightImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeightImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTwipsMeasure xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTHeightImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeightImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final Object val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeightImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeightImpl.VAL$0);
            }
            target.setObjectValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STTwipsMeasure val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTHeightImpl.VAL$0);
            if (target == null) {
                target = (STTwipsMeasure)this.get_store().add_attribute_user(CTHeightImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeightImpl.VAL$0);
        }
    }
    
    @Override
    public STHeightRule.Enum getHRule() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeightImpl.HRULE$2);
            if (target == null) {
                return null;
            }
            return (STHeightRule.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STHeightRule xgetHRule() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHeightRule target = null;
            target = (STHeightRule)this.get_store().find_attribute_user(CTHeightImpl.HRULE$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetHRule() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeightImpl.HRULE$2) != null;
        }
    }
    
    @Override
    public void setHRule(final STHeightRule.Enum hRule) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeightImpl.HRULE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeightImpl.HRULE$2);
            }
            target.setEnumValue(hRule);
        }
    }
    
    @Override
    public void xsetHRule(final STHeightRule hRule) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHeightRule target = null;
            target = (STHeightRule)this.get_store().find_attribute_user(CTHeightImpl.HRULE$2);
            if (target == null) {
                target = (STHeightRule)this.get_store().add_attribute_user(CTHeightImpl.HRULE$2);
            }
            target.set(hRule);
        }
    }
    
    @Override
    public void unsetHRule() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeightImpl.HRULE$2);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        HRULE$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hRule");
    }
}
