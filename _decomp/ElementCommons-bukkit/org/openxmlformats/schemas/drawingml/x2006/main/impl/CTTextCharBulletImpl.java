// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharBullet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextCharBulletImpl extends XmlComplexContentImpl implements CTTextCharBullet
{
    private static final long serialVersionUID = 1L;
    private static final QName CHAR$0;
    
    public CTTextCharBulletImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharBulletImpl.CHAR$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextCharBulletImpl.CHAR$0);
            return target;
        }
    }
    
    @Override
    public void setChar(final String xchar) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharBulletImpl.CHAR$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharBulletImpl.CHAR$0);
            }
            target.setStringValue(xchar);
        }
    }
    
    @Override
    public void xsetChar(final XmlString xchar) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextCharBulletImpl.CHAR$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTextCharBulletImpl.CHAR$0);
            }
            target.set(xchar);
        }
    }
    
    static {
        CHAR$0 = new QName("", "char");
    }
}
