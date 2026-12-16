// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyleInfo;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableStyleInfoImpl extends XmlComplexContentImpl implements CTTableStyleInfo
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
    private static final QName SHOWFIRSTCOLUMN$2;
    private static final QName SHOWLASTCOLUMN$4;
    private static final QName SHOWROWSTRIPES$6;
    private static final QName SHOWCOLUMNSTRIPES$8;
    
    public CTTableStyleInfoImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.NAME$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableStyleInfoImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleInfoImpl.NAME$0) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.NAME$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleInfoImpl.NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableStyleInfoImpl.NAME$0);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableStyleInfoImpl.NAME$0);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleInfoImpl.NAME$0);
        }
    }
    
    @Override
    public boolean getShowFirstColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWFIRSTCOLUMN$2);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowFirstColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWFIRSTCOLUMN$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowFirstColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWFIRSTCOLUMN$2) != null;
        }
    }
    
    @Override
    public void setShowFirstColumn(final boolean showFirstColumn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWFIRSTCOLUMN$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleInfoImpl.SHOWFIRSTCOLUMN$2);
            }
            target.setBooleanValue(showFirstColumn);
        }
    }
    
    @Override
    public void xsetShowFirstColumn(final XmlBoolean showFirstColumn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWFIRSTCOLUMN$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableStyleInfoImpl.SHOWFIRSTCOLUMN$2);
            }
            target.set(showFirstColumn);
        }
    }
    
    @Override
    public void unsetShowFirstColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleInfoImpl.SHOWFIRSTCOLUMN$2);
        }
    }
    
    @Override
    public boolean getShowLastColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWLASTCOLUMN$4);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowLastColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWLASTCOLUMN$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowLastColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWLASTCOLUMN$4) != null;
        }
    }
    
    @Override
    public void setShowLastColumn(final boolean showLastColumn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWLASTCOLUMN$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleInfoImpl.SHOWLASTCOLUMN$4);
            }
            target.setBooleanValue(showLastColumn);
        }
    }
    
    @Override
    public void xsetShowLastColumn(final XmlBoolean showLastColumn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWLASTCOLUMN$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableStyleInfoImpl.SHOWLASTCOLUMN$4);
            }
            target.set(showLastColumn);
        }
    }
    
    @Override
    public void unsetShowLastColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleInfoImpl.SHOWLASTCOLUMN$4);
        }
    }
    
    @Override
    public boolean getShowRowStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWROWSTRIPES$6);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowRowStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWROWSTRIPES$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowRowStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWROWSTRIPES$6) != null;
        }
    }
    
    @Override
    public void setShowRowStripes(final boolean showRowStripes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWROWSTRIPES$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleInfoImpl.SHOWROWSTRIPES$6);
            }
            target.setBooleanValue(showRowStripes);
        }
    }
    
    @Override
    public void xsetShowRowStripes(final XmlBoolean showRowStripes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWROWSTRIPES$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableStyleInfoImpl.SHOWROWSTRIPES$6);
            }
            target.set(showRowStripes);
        }
    }
    
    @Override
    public void unsetShowRowStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleInfoImpl.SHOWROWSTRIPES$6);
        }
    }
    
    @Override
    public boolean getShowColumnStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWCOLUMNSTRIPES$8);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowColumnStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWCOLUMNSTRIPES$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowColumnStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWCOLUMNSTRIPES$8) != null;
        }
    }
    
    @Override
    public void setShowColumnStripes(final boolean showColumnStripes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWCOLUMNSTRIPES$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleInfoImpl.SHOWCOLUMNSTRIPES$8);
            }
            target.setBooleanValue(showColumnStripes);
        }
    }
    
    @Override
    public void xsetShowColumnStripes(final XmlBoolean showColumnStripes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleInfoImpl.SHOWCOLUMNSTRIPES$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableStyleInfoImpl.SHOWCOLUMNSTRIPES$8);
            }
            target.set(showColumnStripes);
        }
    }
    
    @Override
    public void unsetShowColumnStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleInfoImpl.SHOWCOLUMNSTRIPES$8);
        }
    }
    
    static {
        NAME$0 = new QName("", "name");
        SHOWFIRSTCOLUMN$2 = new QName("", "showFirstColumn");
        SHOWLASTCOLUMN$4 = new QName("", "showLastColumn");
        SHOWROWSTRIPES$6 = new QName("", "showRowStripes");
        SHOWCOLUMNSTRIPES$8 = new QName("", "showColumnStripes");
    }
}
