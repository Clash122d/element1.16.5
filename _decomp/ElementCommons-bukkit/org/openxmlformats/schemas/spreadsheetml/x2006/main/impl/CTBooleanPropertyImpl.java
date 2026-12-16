// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBooleanProperty;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBooleanPropertyImpl extends XmlComplexContentImpl implements CTBooleanProperty
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTBooleanPropertyImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public boolean getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBooleanPropertyImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBooleanPropertyImpl.VAL$0);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBooleanPropertyImpl.VAL$0);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBooleanPropertyImpl.VAL$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBooleanPropertyImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final boolean val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBooleanPropertyImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBooleanPropertyImpl.VAL$0);
            }
            target.setBooleanValue(val);
        }
    }
    
    @Override
    public void xsetVal(final XmlBoolean val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBooleanPropertyImpl.VAL$0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBooleanPropertyImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBooleanPropertyImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
