// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTextAlignment;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextAlignment;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextAlignmentImpl extends XmlComplexContentImpl implements CTTextAlignment
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTTextAlignmentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STTextAlignment.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextAlignmentImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STTextAlignment.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextAlignment xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextAlignment target = null;
            target = (STTextAlignment)this.get_store().find_attribute_user(CTTextAlignmentImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STTextAlignment.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextAlignmentImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextAlignmentImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STTextAlignment val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextAlignment target = null;
            target = (STTextAlignment)this.get_store().find_attribute_user(CTTextAlignmentImpl.VAL$0);
            if (target == null) {
                target = (STTextAlignment)this.get_store().add_attribute_user(CTTextAlignmentImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
    }
}
