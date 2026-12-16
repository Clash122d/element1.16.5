// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSheetState;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetImpl extends XmlComplexContentImpl implements CTSheet
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
    private static final QName SHEETID$2;
    private static final QName STATE$4;
    private static final QName ID$6;
    
    public CTSheetImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetImpl.NAME$0);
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
            target = (STXstring)this.get_store().find_attribute_user(CTSheetImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetImpl.NAME$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetImpl.NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTSheetImpl.NAME$0);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTSheetImpl.NAME$0);
            }
            target.set(name);
        }
    }
    
    @Override
    public long getSheetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetImpl.SHEETID$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetImpl.SHEETID$2);
            return target;
        }
    }
    
    @Override
    public void setSheetId(final long sheetId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetImpl.SHEETID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetImpl.SHEETID$2);
            }
            target.setLongValue(sheetId);
        }
    }
    
    @Override
    public void xsetSheetId(final XmlUnsignedInt sheetId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetImpl.SHEETID$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSheetImpl.SHEETID$2);
            }
            target.set(sheetId);
        }
    }
    
    @Override
    public STSheetState.Enum getState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetImpl.STATE$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetImpl.STATE$4);
            }
            if (target == null) {
                return null;
            }
            return (STSheetState.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STSheetState xgetState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSheetState target = null;
            target = (STSheetState)this.get_store().find_attribute_user(CTSheetImpl.STATE$4);
            if (target == null) {
                target = (STSheetState)this.get_default_attribute_value(CTSheetImpl.STATE$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetImpl.STATE$4) != null;
        }
    }
    
    @Override
    public void setState(final STSheetState.Enum state) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetImpl.STATE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetImpl.STATE$4);
            }
            target.setEnumValue(state);
        }
    }
    
    @Override
    public void xsetState(final STSheetState state) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSheetState target = null;
            target = (STSheetState)this.get_store().find_attribute_user(CTSheetImpl.STATE$4);
            if (target == null) {
                target = (STSheetState)this.get_store().add_attribute_user(CTSheetImpl.STATE$4);
            }
            target.set(state);
        }
    }
    
    @Override
    public void unsetState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetImpl.STATE$4);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetImpl.ID$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTSheetImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetImpl.ID$6);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTSheetImpl.ID$6);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTSheetImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    static {
        NAME$0 = new QName("", "name");
        SHEETID$2 = new QName("", "sheetId");
        STATE$4 = new QName("", "state");
        ID$6 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
