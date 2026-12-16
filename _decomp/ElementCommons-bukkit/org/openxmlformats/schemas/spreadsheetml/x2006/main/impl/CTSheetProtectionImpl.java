// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBase64Binary;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUnsignedShortHex;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetProtection;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetProtectionImpl extends XmlComplexContentImpl implements CTSheetProtection
{
    private static final long serialVersionUID = 1L;
    private static final QName PASSWORD$0;
    private static final QName ALGORITHMNAME$2;
    private static final QName HASHVALUE$4;
    private static final QName SALTVALUE$6;
    private static final QName SPINCOUNT$8;
    private static final QName SHEET$10;
    private static final QName OBJECTS$12;
    private static final QName SCENARIOS$14;
    private static final QName FORMATCELLS$16;
    private static final QName FORMATCOLUMNS$18;
    private static final QName FORMATROWS$20;
    private static final QName INSERTCOLUMNS$22;
    private static final QName INSERTROWS$24;
    private static final QName INSERTHYPERLINKS$26;
    private static final QName DELETECOLUMNS$28;
    private static final QName DELETEROWS$30;
    private static final QName SELECTLOCKEDCELLS$32;
    private static final QName SORT$34;
    private static final QName AUTOFILTER$36;
    private static final QName PIVOTTABLES$38;
    private static final QName SELECTUNLOCKEDCELLS$40;
    
    public CTSheetProtectionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public byte[] getPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.PASSWORD$0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STUnsignedShortHex xgetPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedShortHex target = null;
            target = (STUnsignedShortHex)this.get_store().find_attribute_user(CTSheetProtectionImpl.PASSWORD$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.PASSWORD$0) != null;
        }
    }
    
    @Override
    public void setPassword(final byte[] password) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.PASSWORD$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.PASSWORD$0);
            }
            target.setByteArrayValue(password);
        }
    }
    
    @Override
    public void xsetPassword(final STUnsignedShortHex password) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedShortHex target = null;
            target = (STUnsignedShortHex)this.get_store().find_attribute_user(CTSheetProtectionImpl.PASSWORD$0);
            if (target == null) {
                target = (STUnsignedShortHex)this.get_store().add_attribute_user(CTSheetProtectionImpl.PASSWORD$0);
            }
            target.set(password);
        }
    }
    
    @Override
    public void unsetPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.PASSWORD$0);
        }
    }
    
    @Override
    public String getAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.ALGORITHMNAME$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTSheetProtectionImpl.ALGORITHMNAME$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.ALGORITHMNAME$2) != null;
        }
    }
    
    @Override
    public void setAlgorithmName(final String algorithmName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.ALGORITHMNAME$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.ALGORITHMNAME$2);
            }
            target.setStringValue(algorithmName);
        }
    }
    
    @Override
    public void xsetAlgorithmName(final STXstring algorithmName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTSheetProtectionImpl.ALGORITHMNAME$2);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTSheetProtectionImpl.ALGORITHMNAME$2);
            }
            target.set(algorithmName);
        }
    }
    
    @Override
    public void unsetAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.ALGORITHMNAME$2);
        }
    }
    
    @Override
    public byte[] getHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.HASHVALUE$4);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTSheetProtectionImpl.HASHVALUE$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.HASHVALUE$4) != null;
        }
    }
    
    @Override
    public void setHashValue(final byte[] hashValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.HASHVALUE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.HASHVALUE$4);
            }
            target.setByteArrayValue(hashValue);
        }
    }
    
    @Override
    public void xsetHashValue(final XmlBase64Binary hashValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTSheetProtectionImpl.HASHVALUE$4);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTSheetProtectionImpl.HASHVALUE$4);
            }
            target.set(hashValue);
        }
    }
    
    @Override
    public void unsetHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.HASHVALUE$4);
        }
    }
    
    @Override
    public byte[] getSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SALTVALUE$6);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTSheetProtectionImpl.SALTVALUE$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.SALTVALUE$6) != null;
        }
    }
    
    @Override
    public void setSaltValue(final byte[] saltValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SALTVALUE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.SALTVALUE$6);
            }
            target.setByteArrayValue(saltValue);
        }
    }
    
    @Override
    public void xsetSaltValue(final XmlBase64Binary saltValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTSheetProtectionImpl.SALTVALUE$6);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTSheetProtectionImpl.SALTVALUE$6);
            }
            target.set(saltValue);
        }
    }
    
    @Override
    public void unsetSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.SALTVALUE$6);
        }
    }
    
    @Override
    public long getSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SPINCOUNT$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetProtectionImpl.SPINCOUNT$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.SPINCOUNT$8) != null;
        }
    }
    
    @Override
    public void setSpinCount(final long spinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SPINCOUNT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.SPINCOUNT$8);
            }
            target.setLongValue(spinCount);
        }
    }
    
    @Override
    public void xsetSpinCount(final XmlUnsignedInt spinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetProtectionImpl.SPINCOUNT$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSheetProtectionImpl.SPINCOUNT$8);
            }
            target.set(spinCount);
        }
    }
    
    @Override
    public void unsetSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.SPINCOUNT$8);
        }
    }
    
    @Override
    public boolean getSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SHEET$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.SHEET$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SHEET$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.SHEET$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.SHEET$10) != null;
        }
    }
    
    @Override
    public void setSheet(final boolean sheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SHEET$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.SHEET$10);
            }
            target.setBooleanValue(sheet);
        }
    }
    
    @Override
    public void xsetSheet(final XmlBoolean sheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SHEET$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.SHEET$10);
            }
            target.set(sheet);
        }
    }
    
    @Override
    public void unsetSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.SHEET$10);
        }
    }
    
    @Override
    public boolean getObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.OBJECTS$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.OBJECTS$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.OBJECTS$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.OBJECTS$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.OBJECTS$12) != null;
        }
    }
    
    @Override
    public void setObjects(final boolean objects) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.OBJECTS$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.OBJECTS$12);
            }
            target.setBooleanValue(objects);
        }
    }
    
    @Override
    public void xsetObjects(final XmlBoolean objects) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.OBJECTS$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.OBJECTS$12);
            }
            target.set(objects);
        }
    }
    
    @Override
    public void unsetObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.OBJECTS$12);
        }
    }
    
    @Override
    public boolean getScenarios() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SCENARIOS$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.SCENARIOS$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetScenarios() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SCENARIOS$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.SCENARIOS$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetScenarios() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.SCENARIOS$14) != null;
        }
    }
    
    @Override
    public void setScenarios(final boolean scenarios) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SCENARIOS$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.SCENARIOS$14);
            }
            target.setBooleanValue(scenarios);
        }
    }
    
    @Override
    public void xsetScenarios(final XmlBoolean scenarios) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SCENARIOS$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.SCENARIOS$14);
            }
            target.set(scenarios);
        }
    }
    
    @Override
    public void unsetScenarios() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.SCENARIOS$14);
        }
    }
    
    @Override
    public boolean getFormatCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCELLS$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.FORMATCELLS$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFormatCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCELLS$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.FORMATCELLS$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFormatCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCELLS$16) != null;
        }
    }
    
    @Override
    public void setFormatCells(final boolean formatCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCELLS$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.FORMATCELLS$16);
            }
            target.setBooleanValue(formatCells);
        }
    }
    
    @Override
    public void xsetFormatCells(final XmlBoolean formatCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCELLS$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.FORMATCELLS$16);
            }
            target.set(formatCells);
        }
    }
    
    @Override
    public void unsetFormatCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.FORMATCELLS$16);
        }
    }
    
    @Override
    public boolean getFormatColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCOLUMNS$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.FORMATCOLUMNS$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFormatColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCOLUMNS$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.FORMATCOLUMNS$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFormatColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCOLUMNS$18) != null;
        }
    }
    
    @Override
    public void setFormatColumns(final boolean formatColumns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCOLUMNS$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.FORMATCOLUMNS$18);
            }
            target.setBooleanValue(formatColumns);
        }
    }
    
    @Override
    public void xsetFormatColumns(final XmlBoolean formatColumns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATCOLUMNS$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.FORMATCOLUMNS$18);
            }
            target.set(formatColumns);
        }
    }
    
    @Override
    public void unsetFormatColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.FORMATCOLUMNS$18);
        }
    }
    
    @Override
    public boolean getFormatRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATROWS$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.FORMATROWS$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFormatRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATROWS$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.FORMATROWS$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFormatRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATROWS$20) != null;
        }
    }
    
    @Override
    public void setFormatRows(final boolean formatRows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATROWS$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.FORMATROWS$20);
            }
            target.setBooleanValue(formatRows);
        }
    }
    
    @Override
    public void xsetFormatRows(final XmlBoolean formatRows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.FORMATROWS$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.FORMATROWS$20);
            }
            target.set(formatRows);
        }
    }
    
    @Override
    public void unsetFormatRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.FORMATROWS$20);
        }
    }
    
    @Override
    public boolean getInsertColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTCOLUMNS$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.INSERTCOLUMNS$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetInsertColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTCOLUMNS$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.INSERTCOLUMNS$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsertColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTCOLUMNS$22) != null;
        }
    }
    
    @Override
    public void setInsertColumns(final boolean insertColumns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTCOLUMNS$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.INSERTCOLUMNS$22);
            }
            target.setBooleanValue(insertColumns);
        }
    }
    
    @Override
    public void xsetInsertColumns(final XmlBoolean insertColumns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTCOLUMNS$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.INSERTCOLUMNS$22);
            }
            target.set(insertColumns);
        }
    }
    
    @Override
    public void unsetInsertColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.INSERTCOLUMNS$22);
        }
    }
    
    @Override
    public boolean getInsertRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTROWS$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.INSERTROWS$24);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetInsertRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTROWS$24);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.INSERTROWS$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsertRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTROWS$24) != null;
        }
    }
    
    @Override
    public void setInsertRows(final boolean insertRows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTROWS$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.INSERTROWS$24);
            }
            target.setBooleanValue(insertRows);
        }
    }
    
    @Override
    public void xsetInsertRows(final XmlBoolean insertRows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTROWS$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.INSERTROWS$24);
            }
            target.set(insertRows);
        }
    }
    
    @Override
    public void unsetInsertRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.INSERTROWS$24);
        }
    }
    
    @Override
    public boolean getInsertHyperlinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTHYPERLINKS$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.INSERTHYPERLINKS$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetInsertHyperlinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTHYPERLINKS$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.INSERTHYPERLINKS$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsertHyperlinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTHYPERLINKS$26) != null;
        }
    }
    
    @Override
    public void setInsertHyperlinks(final boolean insertHyperlinks) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTHYPERLINKS$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.INSERTHYPERLINKS$26);
            }
            target.setBooleanValue(insertHyperlinks);
        }
    }
    
    @Override
    public void xsetInsertHyperlinks(final XmlBoolean insertHyperlinks) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.INSERTHYPERLINKS$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.INSERTHYPERLINKS$26);
            }
            target.set(insertHyperlinks);
        }
    }
    
    @Override
    public void unsetInsertHyperlinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.INSERTHYPERLINKS$26);
        }
    }
    
    @Override
    public boolean getDeleteColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETECOLUMNS$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.DELETECOLUMNS$28);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDeleteColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETECOLUMNS$28);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.DELETECOLUMNS$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDeleteColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETECOLUMNS$28) != null;
        }
    }
    
    @Override
    public void setDeleteColumns(final boolean deleteColumns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETECOLUMNS$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.DELETECOLUMNS$28);
            }
            target.setBooleanValue(deleteColumns);
        }
    }
    
    @Override
    public void xsetDeleteColumns(final XmlBoolean deleteColumns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETECOLUMNS$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.DELETECOLUMNS$28);
            }
            target.set(deleteColumns);
        }
    }
    
    @Override
    public void unsetDeleteColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.DELETECOLUMNS$28);
        }
    }
    
    @Override
    public boolean getDeleteRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETEROWS$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.DELETEROWS$30);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDeleteRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETEROWS$30);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.DELETEROWS$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDeleteRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETEROWS$30) != null;
        }
    }
    
    @Override
    public void setDeleteRows(final boolean deleteRows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETEROWS$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.DELETEROWS$30);
            }
            target.setBooleanValue(deleteRows);
        }
    }
    
    @Override
    public void xsetDeleteRows(final XmlBoolean deleteRows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.DELETEROWS$30);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.DELETEROWS$30);
            }
            target.set(deleteRows);
        }
    }
    
    @Override
    public void unsetDeleteRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.DELETEROWS$30);
        }
    }
    
    @Override
    public boolean getSelectLockedCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSelectLockedCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSelectLockedCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32) != null;
        }
    }
    
    @Override
    public void setSelectLockedCells(final boolean selectLockedCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32);
            }
            target.setBooleanValue(selectLockedCells);
        }
    }
    
    @Override
    public void xsetSelectLockedCells(final XmlBoolean selectLockedCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32);
            }
            target.set(selectLockedCells);
        }
    }
    
    @Override
    public void unsetSelectLockedCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.SELECTLOCKEDCELLS$32);
        }
    }
    
    @Override
    public boolean getSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SORT$34);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.SORT$34);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SORT$34);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.SORT$34);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.SORT$34) != null;
        }
    }
    
    @Override
    public void setSort(final boolean sort) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SORT$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.SORT$34);
            }
            target.setBooleanValue(sort);
        }
    }
    
    @Override
    public void xsetSort(final XmlBoolean sort) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SORT$34);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.SORT$34);
            }
            target.set(sort);
        }
    }
    
    @Override
    public void unsetSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.SORT$34);
        }
    }
    
    @Override
    public boolean getAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.AUTOFILTER$36);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.AUTOFILTER$36);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.AUTOFILTER$36);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.AUTOFILTER$36);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.AUTOFILTER$36) != null;
        }
    }
    
    @Override
    public void setAutoFilter(final boolean autoFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.AUTOFILTER$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.AUTOFILTER$36);
            }
            target.setBooleanValue(autoFilter);
        }
    }
    
    @Override
    public void xsetAutoFilter(final XmlBoolean autoFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.AUTOFILTER$36);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.AUTOFILTER$36);
            }
            target.set(autoFilter);
        }
    }
    
    @Override
    public void unsetAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.AUTOFILTER$36);
        }
    }
    
    @Override
    public boolean getPivotTables() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.PIVOTTABLES$38);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.PIVOTTABLES$38);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPivotTables() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.PIVOTTABLES$38);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.PIVOTTABLES$38);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivotTables() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.PIVOTTABLES$38) != null;
        }
    }
    
    @Override
    public void setPivotTables(final boolean pivotTables) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.PIVOTTABLES$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.PIVOTTABLES$38);
            }
            target.setBooleanValue(pivotTables);
        }
    }
    
    @Override
    public void xsetPivotTables(final XmlBoolean pivotTables) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.PIVOTTABLES$38);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.PIVOTTABLES$38);
            }
            target.set(pivotTables);
        }
    }
    
    @Override
    public void unsetPivotTables() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.PIVOTTABLES$38);
        }
    }
    
    @Override
    public boolean getSelectUnlockedCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSelectUnlockedCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSelectUnlockedCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40) != null;
        }
    }
    
    @Override
    public void setSelectUnlockedCells(final boolean selectUnlockedCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40);
            }
            target.setBooleanValue(selectUnlockedCells);
        }
    }
    
    @Override
    public void xsetSelectUnlockedCells(final XmlBoolean selectUnlockedCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40);
            }
            target.set(selectUnlockedCells);
        }
    }
    
    @Override
    public void unsetSelectUnlockedCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetProtectionImpl.SELECTUNLOCKEDCELLS$40);
        }
    }
    
    static {
        PASSWORD$0 = new QName("", "password");
        ALGORITHMNAME$2 = new QName("", "algorithmName");
        HASHVALUE$4 = new QName("", "hashValue");
        SALTVALUE$6 = new QName("", "saltValue");
        SPINCOUNT$8 = new QName("", "spinCount");
        SHEET$10 = new QName("", "sheet");
        OBJECTS$12 = new QName("", "objects");
        SCENARIOS$14 = new QName("", "scenarios");
        FORMATCELLS$16 = new QName("", "formatCells");
        FORMATCOLUMNS$18 = new QName("", "formatColumns");
        FORMATROWS$20 = new QName("", "formatRows");
        INSERTCOLUMNS$22 = new QName("", "insertColumns");
        INSERTROWS$24 = new QName("", "insertRows");
        INSERTHYPERLINKS$26 = new QName("", "insertHyperlinks");
        DELETECOLUMNS$28 = new QName("", "deleteColumns");
        DELETEROWS$30 = new QName("", "deleteRows");
        SELECTLOCKEDCELLS$32 = new QName("", "selectLockedCells");
        SORT$34 = new QName("", "sort");
        AUTOFILTER$36 = new QName("", "autoFilter");
        PIVOTTABLES$38 = new QName("", "pivotTables");
        SELECTUNLOCKEDCELLS$40 = new QName("", "selectUnlockedCells");
    }
}
