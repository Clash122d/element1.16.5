// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFontFamily;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontFamily;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFontFamilyImpl extends XmlComplexContentImpl implements CTFontFamily
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTFontFamilyImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public int getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontFamilyImpl.VAL$0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STFontFamily xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFontFamily target = null;
            target = (STFontFamily)this.get_store().find_attribute_user(CTFontFamilyImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final int val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontFamilyImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontFamilyImpl.VAL$0);
            }
            target.setIntValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STFontFamily val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFontFamily target = null;
            target = (STFontFamily)this.get_store().find_attribute_user(CTFontFamilyImpl.VAL$0);
            if (target == null) {
                target = (STFontFamily)this.get_store().add_attribute_user(CTFontFamilyImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
