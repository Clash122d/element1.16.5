// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextBulletSizePercent;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletSizePercent;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextBulletSizePercentImpl extends XmlComplexContentImpl implements CTTextBulletSizePercent
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTTextBulletSizePercentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBulletSizePercentImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STTextBulletSizePercent xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextBulletSizePercent target = null;
            target = (STTextBulletSizePercent)this.get_store().find_attribute_user(CTTextBulletSizePercentImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final String val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBulletSizePercentImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBulletSizePercentImpl.VAL$0);
            }
            target.setStringValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STTextBulletSizePercent val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextBulletSizePercent target = null;
            target = (STTextBulletSizePercent)this.get_store().find_attribute_user(CTTextBulletSizePercentImpl.VAL$0);
            if (target == null) {
                target = (STTextBulletSizePercent)this.get_store().add_attribute_user(CTTextBulletSizePercentImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
