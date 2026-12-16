// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontSize;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFontSizeImpl extends XmlComplexContentImpl implements CTFontSize
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTFontSizeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public double getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontSizeImpl.VAL$0);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTFontSizeImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final double val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontSizeImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontSizeImpl.VAL$0);
            }
            target.setDoubleValue(val);
        }
    }
    
    @Override
    public void xsetVal(final XmlDouble val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTFontSizeImpl.VAL$0);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTFontSizeImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
