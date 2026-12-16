// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalDefinedName;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTExternalDefinedNameImpl extends XmlComplexContentImpl implements CTExternalDefinedName
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
    private static final QName REFERSTO$2;
    private static final QName SHEETID$4;
    
    public CTExternalDefinedNameImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.NAME$0);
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
            target = (STXstring)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.NAME$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTExternalDefinedNameImpl.NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.NAME$0);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTExternalDefinedNameImpl.NAME$0);
            }
            target.set(name);
        }
    }
    
    @Override
    public String getRefersTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.REFERSTO$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetRefersTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.REFERSTO$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetRefersTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTExternalDefinedNameImpl.REFERSTO$2) != null;
        }
    }
    
    @Override
    public void setRefersTo(final String refersTo) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.REFERSTO$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTExternalDefinedNameImpl.REFERSTO$2);
            }
            target.setStringValue(refersTo);
        }
    }
    
    @Override
    public void xsetRefersTo(final STXstring refersTo) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.REFERSTO$2);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTExternalDefinedNameImpl.REFERSTO$2);
            }
            target.set(refersTo);
        }
    }
    
    @Override
    public void unsetRefersTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTExternalDefinedNameImpl.REFERSTO$2);
        }
    }
    
    @Override
    public long getSheetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.SHEETID$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetSheetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.SHEETID$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetSheetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTExternalDefinedNameImpl.SHEETID$4) != null;
        }
    }
    
    @Override
    public void setSheetId(final long sheetId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.SHEETID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTExternalDefinedNameImpl.SHEETID$4);
            }
            target.setLongValue(sheetId);
        }
    }
    
    @Override
    public void xsetSheetId(final XmlUnsignedInt sheetId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTExternalDefinedNameImpl.SHEETID$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTExternalDefinedNameImpl.SHEETID$4);
            }
            target.set(sheetId);
        }
    }
    
    @Override
    public void unsetSheetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTExternalDefinedNameImpl.SHEETID$4);
        }
    }
    
    static {
        NAME$0 = new QName("", "name");
        REFERSTO$2 = new QName("", "refersTo");
        SHEETID$4 = new QName("", "sheetId");
    }
}
