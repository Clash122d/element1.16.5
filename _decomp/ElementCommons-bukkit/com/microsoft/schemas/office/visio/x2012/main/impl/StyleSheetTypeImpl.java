// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.StyleSheetType;

public class StyleSheetTypeImpl extends SheetTypeImpl implements StyleSheetType
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName NAME$2;
    private static final QName NAMEU$4;
    private static final QName ISCUSTOMNAME$6;
    private static final QName ISCUSTOMNAMEU$8;
    
    public StyleSheetTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.ID$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(StyleSheetTypeImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public void setID(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(StyleSheetTypeImpl.ID$0);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetID(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(StyleSheetTypeImpl.ID$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(StyleSheetTypeImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.NAME$2);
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
            target = (XmlString)this.get_store().find_attribute_user(StyleSheetTypeImpl.NAME$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(StyleSheetTypeImpl.NAME$2) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.NAME$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(StyleSheetTypeImpl.NAME$2);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(StyleSheetTypeImpl.NAME$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(StyleSheetTypeImpl.NAME$2);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(StyleSheetTypeImpl.NAME$2);
        }
    }
    
    @Override
    public String getNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.NAMEU$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(StyleSheetTypeImpl.NAMEU$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(StyleSheetTypeImpl.NAMEU$4) != null;
        }
    }
    
    @Override
    public void setNameU(final String nameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.NAMEU$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(StyleSheetTypeImpl.NAMEU$4);
            }
            target.setStringValue(nameU);
        }
    }
    
    @Override
    public void xsetNameU(final XmlString nameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(StyleSheetTypeImpl.NAMEU$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(StyleSheetTypeImpl.NAMEU$4);
            }
            target.set(nameU);
        }
    }
    
    @Override
    public void unsetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(StyleSheetTypeImpl.NAMEU$4);
        }
    }
    
    @Override
    public boolean getIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAME$6);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAME$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAME$6) != null;
        }
    }
    
    @Override
    public void setIsCustomName(final boolean isCustomName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAME$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAME$6);
            }
            target.setBooleanValue(isCustomName);
        }
    }
    
    @Override
    public void xsetIsCustomName(final XmlBoolean isCustomName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAME$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAME$6);
            }
            target.set(isCustomName);
        }
    }
    
    @Override
    public void unsetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(StyleSheetTypeImpl.ISCUSTOMNAME$6);
        }
    }
    
    @Override
    public boolean getIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAMEU$8);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAMEU$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAMEU$8) != null;
        }
    }
    
    @Override
    public void setIsCustomNameU(final boolean isCustomNameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAMEU$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAMEU$8);
            }
            target.setBooleanValue(isCustomNameU);
        }
    }
    
    @Override
    public void xsetIsCustomNameU(final XmlBoolean isCustomNameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAMEU$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(StyleSheetTypeImpl.ISCUSTOMNAMEU$8);
            }
            target.set(isCustomNameU);
        }
    }
    
    @Override
    public void unsetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(StyleSheetTypeImpl.ISCUSTOMNAMEU$8);
        }
    }
    
    static {
        ID$0 = new QName("", "ID");
        NAME$2 = new QName("", "Name");
        NAMEU$4 = new QName("", "NameU");
        ISCUSTOMNAME$6 = new QName("", "IsCustomName");
        ISCUSTOMNAMEU$8 = new QName("", "IsCustomNameU");
    }
}
