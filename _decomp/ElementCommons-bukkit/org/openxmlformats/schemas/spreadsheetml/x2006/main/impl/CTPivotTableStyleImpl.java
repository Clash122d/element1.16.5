// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotTableStyle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPivotTableStyleImpl extends XmlComplexContentImpl implements CTPivotTableStyle
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
    private static final QName SHOWROWHEADERS$2;
    private static final QName SHOWCOLHEADERS$4;
    private static final QName SHOWROWSTRIPES$6;
    private static final QName SHOWCOLSTRIPES$8;
    private static final QName SHOWLASTCOLUMN$10;
    
    public CTPivotTableStyleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.NAME$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPivotTableStyleImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableStyleImpl.NAME$0) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.NAME$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableStyleImpl.NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPivotTableStyleImpl.NAME$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPivotTableStyleImpl.NAME$0);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableStyleImpl.NAME$0);
        }
    }
    
    @Override
    public boolean getShowRowHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWHEADERS$2);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowRowHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWHEADERS$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowRowHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWHEADERS$2) != null;
        }
    }
    
    @Override
    public void setShowRowHeaders(final boolean showRowHeaders) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWHEADERS$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWROWHEADERS$2);
            }
            target.setBooleanValue(showRowHeaders);
        }
    }
    
    @Override
    public void xsetShowRowHeaders(final XmlBoolean showRowHeaders) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWHEADERS$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWROWHEADERS$2);
            }
            target.set(showRowHeaders);
        }
    }
    
    @Override
    public void unsetShowRowHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableStyleImpl.SHOWROWHEADERS$2);
        }
    }
    
    @Override
    public boolean getShowColHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLHEADERS$4);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowColHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLHEADERS$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowColHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLHEADERS$4) != null;
        }
    }
    
    @Override
    public void setShowColHeaders(final boolean showColHeaders) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLHEADERS$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWCOLHEADERS$4);
            }
            target.setBooleanValue(showColHeaders);
        }
    }
    
    @Override
    public void xsetShowColHeaders(final XmlBoolean showColHeaders) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLHEADERS$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWCOLHEADERS$4);
            }
            target.set(showColHeaders);
        }
    }
    
    @Override
    public void unsetShowColHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableStyleImpl.SHOWCOLHEADERS$4);
        }
    }
    
    @Override
    public boolean getShowRowStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWSTRIPES$6);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowRowStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWSTRIPES$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowRowStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWSTRIPES$6) != null;
        }
    }
    
    @Override
    public void setShowRowStripes(final boolean showRowStripes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWSTRIPES$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWROWSTRIPES$6);
            }
            target.setBooleanValue(showRowStripes);
        }
    }
    
    @Override
    public void xsetShowRowStripes(final XmlBoolean showRowStripes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWROWSTRIPES$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWROWSTRIPES$6);
            }
            target.set(showRowStripes);
        }
    }
    
    @Override
    public void unsetShowRowStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableStyleImpl.SHOWROWSTRIPES$6);
        }
    }
    
    @Override
    public boolean getShowColStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLSTRIPES$8);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowColStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLSTRIPES$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowColStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLSTRIPES$8) != null;
        }
    }
    
    @Override
    public void setShowColStripes(final boolean showColStripes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLSTRIPES$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWCOLSTRIPES$8);
            }
            target.setBooleanValue(showColStripes);
        }
    }
    
    @Override
    public void xsetShowColStripes(final XmlBoolean showColStripes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWCOLSTRIPES$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWCOLSTRIPES$8);
            }
            target.set(showColStripes);
        }
    }
    
    @Override
    public void unsetShowColStripes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableStyleImpl.SHOWCOLSTRIPES$8);
        }
    }
    
    @Override
    public boolean getShowLastColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWLASTCOLUMN$10);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowLastColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWLASTCOLUMN$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowLastColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWLASTCOLUMN$10) != null;
        }
    }
    
    @Override
    public void setShowLastColumn(final boolean showLastColumn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWLASTCOLUMN$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWLASTCOLUMN$10);
            }
            target.setBooleanValue(showLastColumn);
        }
    }
    
    @Override
    public void xsetShowLastColumn(final XmlBoolean showLastColumn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableStyleImpl.SHOWLASTCOLUMN$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableStyleImpl.SHOWLASTCOLUMN$10);
            }
            target.set(showLastColumn);
        }
    }
    
    @Override
    public void unsetShowLastColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableStyleImpl.SHOWLASTCOLUMN$10);
        }
    }
    
    static {
        NAME$0 = new QName("", "name");
        SHOWROWHEADERS$2 = new QName("", "showRowHeaders");
        SHOWCOLHEADERS$4 = new QName("", "showColHeaders");
        SHOWROWSTRIPES$6 = new QName("", "showRowStripes");
        SHOWCOLSTRIPES$8 = new QName("", "showColStripes");
        SHOWLASTCOLUMN$10 = new QName("", "showLastColumn");
    }
}
