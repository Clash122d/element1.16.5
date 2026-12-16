// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUnderlineValues;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTUnderlineProperty;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTUnderlinePropertyImpl extends XmlComplexContentImpl implements CTUnderlineProperty
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTUnderlinePropertyImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STUnderlineValues.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTUnderlinePropertyImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTUnderlinePropertyImpl.VAL$0);
            }
            if (target == null) {
                return null;
            }
            return (STUnderlineValues.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STUnderlineValues xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnderlineValues target = null;
            target = (STUnderlineValues)this.get_store().find_attribute_user(CTUnderlinePropertyImpl.VAL$0);
            if (target == null) {
                target = (STUnderlineValues)this.get_default_attribute_value(CTUnderlinePropertyImpl.VAL$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTUnderlinePropertyImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final STUnderlineValues.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTUnderlinePropertyImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTUnderlinePropertyImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STUnderlineValues val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnderlineValues target = null;
            target = (STUnderlineValues)this.get_store().find_attribute_user(CTUnderlinePropertyImpl.VAL$0);
            if (target == null) {
                target = (STUnderlineValues)this.get_store().add_attribute_user(CTUnderlinePropertyImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTUnderlinePropertyImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
