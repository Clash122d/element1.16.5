// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.PageSheetType;

public class PageSheetTypeImpl extends SheetTypeImpl implements PageSheetType
{
    private static final long serialVersionUID = 1L;
    private static final QName UNIQUEID$0;
    
    public PageSheetTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageSheetTypeImpl.UNIQUEID$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(PageSheetTypeImpl.UNIQUEID$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(PageSheetTypeImpl.UNIQUEID$0) != null;
        }
    }
    
    @Override
    public void setUniqueID(final String uniqueID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(PageSheetTypeImpl.UNIQUEID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(PageSheetTypeImpl.UNIQUEID$0);
            }
            target.setStringValue(uniqueID);
        }
    }
    
    @Override
    public void xsetUniqueID(final XmlString uniqueID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(PageSheetTypeImpl.UNIQUEID$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(PageSheetTypeImpl.UNIQUEID$0);
            }
            target.set(uniqueID);
        }
    }
    
    @Override
    public void unsetUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(PageSheetTypeImpl.UNIQUEID$0);
        }
    }
    
    static {
        UNIQUEID$0 = new QName("", "UniqueID");
    }
}
