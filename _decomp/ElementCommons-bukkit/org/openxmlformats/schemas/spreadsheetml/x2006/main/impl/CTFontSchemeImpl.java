// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFontScheme;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontScheme;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFontSchemeImpl extends XmlComplexContentImpl implements CTFontScheme
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTFontSchemeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STFontScheme.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontSchemeImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STFontScheme.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STFontScheme xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFontScheme target = null;
            target = (STFontScheme)this.get_store().find_attribute_user(CTFontSchemeImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STFontScheme.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontSchemeImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontSchemeImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STFontScheme val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFontScheme target = null;
            target = (STFontScheme)this.get_store().find_attribute_user(CTFontSchemeImpl.VAL$0);
            if (target == null) {
                target = (STFontScheme)this.get_store().add_attribute_user(CTFontSchemeImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
