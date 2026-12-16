// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STNumFmtId;
import org.apache.xmlbeans.XmlInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STShowDataAs;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataConsolidateFunction;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataField;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDataFieldImpl extends XmlComplexContentImpl implements CTDataField
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName NAME$2;
    private static final QName FLD$4;
    private static final QName SUBTOTAL$6;
    private static final QName SHOWDATAAS$8;
    private static final QName BASEFIELD$10;
    private static final QName BASEITEM$12;
    private static final QName NUMFMTID$14;
    
    public CTDataFieldImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTDataFieldImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTDataFieldImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTDataFieldImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTDataFieldImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDataFieldImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.NAME$2);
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
            target = (STXstring)this.get_store().find_attribute_user(CTDataFieldImpl.NAME$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataFieldImpl.NAME$2) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.NAME$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataFieldImpl.NAME$2);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDataFieldImpl.NAME$2);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDataFieldImpl.NAME$2);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataFieldImpl.NAME$2);
        }
    }
    
    @Override
    public long getFld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.FLD$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataFieldImpl.FLD$4);
            return target;
        }
    }
    
    @Override
    public void setFld(final long fld) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.FLD$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataFieldImpl.FLD$4);
            }
            target.setLongValue(fld);
        }
    }
    
    @Override
    public void xsetFld(final XmlUnsignedInt fld) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataFieldImpl.FLD$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDataFieldImpl.FLD$4);
            }
            target.set(fld);
        }
    }
    
    @Override
    public STDataConsolidateFunction.Enum getSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.SUBTOTAL$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataFieldImpl.SUBTOTAL$6);
            }
            if (target == null) {
                return null;
            }
            return (STDataConsolidateFunction.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STDataConsolidateFunction xgetSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataConsolidateFunction target = null;
            target = (STDataConsolidateFunction)this.get_store().find_attribute_user(CTDataFieldImpl.SUBTOTAL$6);
            if (target == null) {
                target = (STDataConsolidateFunction)this.get_default_attribute_value(CTDataFieldImpl.SUBTOTAL$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataFieldImpl.SUBTOTAL$6) != null;
        }
    }
    
    @Override
    public void setSubtotal(final STDataConsolidateFunction.Enum subtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.SUBTOTAL$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataFieldImpl.SUBTOTAL$6);
            }
            target.setEnumValue(subtotal);
        }
    }
    
    @Override
    public void xsetSubtotal(final STDataConsolidateFunction subtotal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDataConsolidateFunction target = null;
            target = (STDataConsolidateFunction)this.get_store().find_attribute_user(CTDataFieldImpl.SUBTOTAL$6);
            if (target == null) {
                target = (STDataConsolidateFunction)this.get_store().add_attribute_user(CTDataFieldImpl.SUBTOTAL$6);
            }
            target.set(subtotal);
        }
    }
    
    @Override
    public void unsetSubtotal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataFieldImpl.SUBTOTAL$6);
        }
    }
    
    @Override
    public STShowDataAs.Enum getShowDataAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.SHOWDATAAS$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataFieldImpl.SHOWDATAAS$8);
            }
            if (target == null) {
                return null;
            }
            return (STShowDataAs.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STShowDataAs xgetShowDataAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShowDataAs target = null;
            target = (STShowDataAs)this.get_store().find_attribute_user(CTDataFieldImpl.SHOWDATAAS$8);
            if (target == null) {
                target = (STShowDataAs)this.get_default_attribute_value(CTDataFieldImpl.SHOWDATAAS$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowDataAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataFieldImpl.SHOWDATAAS$8) != null;
        }
    }
    
    @Override
    public void setShowDataAs(final STShowDataAs.Enum showDataAs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.SHOWDATAAS$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataFieldImpl.SHOWDATAAS$8);
            }
            target.setEnumValue((StringEnumAbstractBase)showDataAs);
        }
    }
    
    @Override
    public void xsetShowDataAs(final STShowDataAs showDataAs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShowDataAs target = null;
            target = (STShowDataAs)this.get_store().find_attribute_user(CTDataFieldImpl.SHOWDATAAS$8);
            if (target == null) {
                target = (STShowDataAs)this.get_store().add_attribute_user(CTDataFieldImpl.SHOWDATAAS$8);
            }
            target.set((XmlObject)showDataAs);
        }
    }
    
    @Override
    public void unsetShowDataAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataFieldImpl.SHOWDATAAS$8);
        }
    }
    
    @Override
    public int getBaseField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.BASEFIELD$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataFieldImpl.BASEFIELD$10);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetBaseField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTDataFieldImpl.BASEFIELD$10);
            if (target == null) {
                target = (XmlInt)this.get_default_attribute_value(CTDataFieldImpl.BASEFIELD$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBaseField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataFieldImpl.BASEFIELD$10) != null;
        }
    }
    
    @Override
    public void setBaseField(final int baseField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.BASEFIELD$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataFieldImpl.BASEFIELD$10);
            }
            target.setIntValue(baseField);
        }
    }
    
    @Override
    public void xsetBaseField(final XmlInt baseField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTDataFieldImpl.BASEFIELD$10);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTDataFieldImpl.BASEFIELD$10);
            }
            target.set(baseField);
        }
    }
    
    @Override
    public void unsetBaseField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataFieldImpl.BASEFIELD$10);
        }
    }
    
    @Override
    public long getBaseItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.BASEITEM$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataFieldImpl.BASEITEM$12);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetBaseItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataFieldImpl.BASEITEM$12);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTDataFieldImpl.BASEITEM$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBaseItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataFieldImpl.BASEITEM$12) != null;
        }
    }
    
    @Override
    public void setBaseItem(final long baseItem) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.BASEITEM$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataFieldImpl.BASEITEM$12);
            }
            target.setLongValue(baseItem);
        }
    }
    
    @Override
    public void xsetBaseItem(final XmlUnsignedInt baseItem) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataFieldImpl.BASEITEM$12);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDataFieldImpl.BASEITEM$12);
            }
            target.set(baseItem);
        }
    }
    
    @Override
    public void unsetBaseItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataFieldImpl.BASEITEM$12);
        }
    }
    
    @Override
    public long getNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.NUMFMTID$14);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STNumFmtId xgetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumFmtId target = null;
            target = (STNumFmtId)this.get_store().find_attribute_user(CTDataFieldImpl.NUMFMTID$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataFieldImpl.NUMFMTID$14) != null;
        }
    }
    
    @Override
    public void setNumFmtId(final long numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldImpl.NUMFMTID$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataFieldImpl.NUMFMTID$14);
            }
            target.setLongValue(numFmtId);
        }
    }
    
    @Override
    public void xsetNumFmtId(final STNumFmtId numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumFmtId target = null;
            target = (STNumFmtId)this.get_store().find_attribute_user(CTDataFieldImpl.NUMFMTID$14);
            if (target == null) {
                target = (STNumFmtId)this.get_store().add_attribute_user(CTDataFieldImpl.NUMFMTID$14);
            }
            target.set(numFmtId);
        }
    }
    
    @Override
    public void unsetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataFieldImpl.NUMFMTID$14);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        NAME$2 = new QName("", "name");
        FLD$4 = new QName("", "fld");
        SUBTOTAL$6 = new QName("", "subtotal");
        SHOWDATAAS$8 = new QName("", "showDataAs");
        BASEFIELD$10 = new QName("", "baseField");
        BASEITEM$12 = new QName("", "baseItem");
        NUMFMTID$14 = new QName("", "numFmtId");
    }
}
