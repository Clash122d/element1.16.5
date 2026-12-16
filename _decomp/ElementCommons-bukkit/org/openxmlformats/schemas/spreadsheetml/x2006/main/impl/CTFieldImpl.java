// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTField;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFieldImpl extends XmlComplexContentImpl implements CTField
{
    private static final long serialVersionUID = 1L;
    private static final QName X$0;
    
    public CTFieldImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public int getX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFieldImpl.X$0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTFieldImpl.X$0);
            return target;
        }
    }
    
    @Override
    public void setX(final int x) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFieldImpl.X$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFieldImpl.X$0);
            }
            target.setIntValue(x);
        }
    }
    
    @Override
    public void xsetX(final XmlInt x) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTFieldImpl.X$0);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTFieldImpl.X$0);
            }
            target.set(x);
        }
    }
    
    static {
        X$0 = new QName("", "x");
    }
}
