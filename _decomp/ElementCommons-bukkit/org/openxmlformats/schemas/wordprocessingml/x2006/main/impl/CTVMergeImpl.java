// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STMerge;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVMerge;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTVMergeImpl extends XmlComplexContentImpl implements CTVMerge
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTVMergeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STMerge.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVMergeImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STMerge.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STMerge xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STMerge target = null;
            target = (STMerge)this.get_store().find_attribute_user(CTVMergeImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTVMergeImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final STMerge.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVMergeImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTVMergeImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STMerge val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STMerge target = null;
            target = (STMerge)this.get_store().find_attribute_user(CTVMergeImpl.VAL$0);
            if (target == null) {
                target = (STMerge)this.get_store().add_attribute_user(CTVMergeImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTVMergeImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
    }
}
