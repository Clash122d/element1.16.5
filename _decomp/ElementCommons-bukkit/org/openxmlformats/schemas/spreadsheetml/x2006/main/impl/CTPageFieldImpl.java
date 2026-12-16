// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageField;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPageFieldImpl extends XmlComplexContentImpl implements CTPageField
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName FLD$2;
    private static final QName ITEM$4;
    private static final QName HIER$6;
    private static final QName NAME$8;
    private static final QName CAP$10;
    
    public CTPageFieldImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTPageFieldImpl.EXTLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPageFieldImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTPageFieldImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTPageFieldImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPageFieldImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public int getFld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.FLD$2);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetFld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPageFieldImpl.FLD$2);
            return target;
        }
    }
    
    @Override
    public void setFld(final int fld) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.FLD$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageFieldImpl.FLD$2);
            }
            target.setIntValue(fld);
        }
    }
    
    @Override
    public void xsetFld(final XmlInt fld) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPageFieldImpl.FLD$2);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTPageFieldImpl.FLD$2);
            }
            target.set(fld);
        }
    }
    
    @Override
    public long getItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.ITEM$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageFieldImpl.ITEM$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageFieldImpl.ITEM$4) != null;
        }
    }
    
    @Override
    public void setItem(final long item) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.ITEM$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageFieldImpl.ITEM$4);
            }
            target.setLongValue(item);
        }
    }
    
    @Override
    public void xsetItem(final XmlUnsignedInt item) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageFieldImpl.ITEM$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageFieldImpl.ITEM$4);
            }
            target.set(item);
        }
    }
    
    @Override
    public void unsetItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageFieldImpl.ITEM$4);
        }
    }
    
    @Override
    public int getHier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.HIER$6);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetHier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPageFieldImpl.HIER$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetHier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageFieldImpl.HIER$6) != null;
        }
    }
    
    @Override
    public void setHier(final int hier) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.HIER$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageFieldImpl.HIER$6);
            }
            target.setIntValue(hier);
        }
    }
    
    @Override
    public void xsetHier(final XmlInt hier) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPageFieldImpl.HIER$6);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTPageFieldImpl.HIER$6);
            }
            target.set(hier);
        }
    }
    
    @Override
    public void unsetHier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageFieldImpl.HIER$6);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.NAME$8);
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
            target = (STXstring)this.get_store().find_attribute_user(CTPageFieldImpl.NAME$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageFieldImpl.NAME$8) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.NAME$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageFieldImpl.NAME$8);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPageFieldImpl.NAME$8);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPageFieldImpl.NAME$8);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageFieldImpl.NAME$8);
        }
    }
    
    @Override
    public String getCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.CAP$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPageFieldImpl.CAP$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageFieldImpl.CAP$10) != null;
        }
    }
    
    @Override
    public void setCap(final String cap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldImpl.CAP$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageFieldImpl.CAP$10);
            }
            target.setStringValue(cap);
        }
    }
    
    @Override
    public void xsetCap(final STXstring cap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPageFieldImpl.CAP$10);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPageFieldImpl.CAP$10);
            }
            target.set(cap);
        }
    }
    
    @Override
    public void unsetCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageFieldImpl.CAP$10);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        FLD$2 = new QName("", "fld");
        ITEM$4 = new QName("", "item");
        HIER$6 = new QName("", "hier");
        NAME$8 = new QName("", "name");
        CAP$10 = new QName("", "cap");
    }
}
