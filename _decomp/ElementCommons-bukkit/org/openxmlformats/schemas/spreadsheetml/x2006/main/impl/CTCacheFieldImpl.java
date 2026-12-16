// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STNumFmtId;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTX;
import java.util.List;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFieldGroup;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSharedItems;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCacheField;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCacheFieldImpl extends XmlComplexContentImpl implements CTCacheField
{
    private static final long serialVersionUID = 1L;
    private static final QName SHAREDITEMS$0;
    private static final QName FIELDGROUP$2;
    private static final QName MPMAP$4;
    private static final QName EXTLST$6;
    private static final QName NAME$8;
    private static final QName CAPTION$10;
    private static final QName PROPERTYNAME$12;
    private static final QName SERVERFIELD$14;
    private static final QName UNIQUELIST$16;
    private static final QName NUMFMTID$18;
    private static final QName FORMULA$20;
    private static final QName SQLTYPE$22;
    private static final QName HIERARCHY$24;
    private static final QName LEVEL$26;
    private static final QName DATABASEFIELD$28;
    private static final QName MAPPINGCOUNT$30;
    private static final QName MEMBERPROPERTYFIELD$32;
    
    public CTCacheFieldImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSharedItems getSharedItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSharedItems target = null;
            target = (CTSharedItems)this.get_store().find_element_user(CTCacheFieldImpl.SHAREDITEMS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSharedItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCacheFieldImpl.SHAREDITEMS$0) != 0;
        }
    }
    
    @Override
    public void setSharedItems(final CTSharedItems sharedItems) {
        this.generatedSetterHelperImpl(sharedItems, CTCacheFieldImpl.SHAREDITEMS$0, 0, (short)1);
    }
    
    @Override
    public CTSharedItems addNewSharedItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSharedItems target = null;
            target = (CTSharedItems)this.get_store().add_element_user(CTCacheFieldImpl.SHAREDITEMS$0);
            return target;
        }
    }
    
    @Override
    public void unsetSharedItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCacheFieldImpl.SHAREDITEMS$0, 0);
        }
    }
    
    @Override
    public CTFieldGroup getFieldGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFieldGroup target = null;
            target = (CTFieldGroup)this.get_store().find_element_user(CTCacheFieldImpl.FIELDGROUP$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFieldGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCacheFieldImpl.FIELDGROUP$2) != 0;
        }
    }
    
    @Override
    public void setFieldGroup(final CTFieldGroup fieldGroup) {
        this.generatedSetterHelperImpl((XmlObject)fieldGroup, CTCacheFieldImpl.FIELDGROUP$2, 0, (short)1);
    }
    
    @Override
    public CTFieldGroup addNewFieldGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFieldGroup target = null;
            target = (CTFieldGroup)this.get_store().add_element_user(CTCacheFieldImpl.FIELDGROUP$2);
            return target;
        }
    }
    
    @Override
    public void unsetFieldGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCacheFieldImpl.FIELDGROUP$2, 0);
        }
    }
    
    @Override
    public List<CTX> getMpMapList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MpMapList extends AbstractList<CTX>
            {
                @Override
                public CTX get(final int i) {
                    return CTCacheFieldImpl.this.getMpMapArray(i);
                }
                
                @Override
                public CTX set(final int i, final CTX o) {
                    final CTX old = CTCacheFieldImpl.this.getMpMapArray(i);
                    CTCacheFieldImpl.this.setMpMapArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTX o) {
                    CTCacheFieldImpl.this.insertNewMpMap(i).set((XmlObject)o);
                }
                
                @Override
                public CTX remove(final int i) {
                    final CTX old = CTCacheFieldImpl.this.getMpMapArray(i);
                    CTCacheFieldImpl.this.removeMpMap(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCacheFieldImpl.this.sizeOfMpMapArray();
                }
            }
            return new MpMapList();
        }
    }
    
    @Override
    public CTX[] getMpMapArray() {
        return this.getXmlObjectArray(CTCacheFieldImpl.MPMAP$4, new CTX[0]);
    }
    
    @Override
    public CTX getMpMapArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTX target = null;
            target = (CTX)this.get_store().find_element_user(CTCacheFieldImpl.MPMAP$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMpMapArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCacheFieldImpl.MPMAP$4);
        }
    }
    
    @Override
    public void setMpMapArray(final CTX[] mpMapArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])mpMapArray, CTCacheFieldImpl.MPMAP$4);
    }
    
    @Override
    public void setMpMapArray(final int i, final CTX mpMap) {
        this.generatedSetterHelperImpl((XmlObject)mpMap, CTCacheFieldImpl.MPMAP$4, i, (short)2);
    }
    
    @Override
    public CTX insertNewMpMap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTX target = null;
            target = (CTX)this.get_store().insert_element_user(CTCacheFieldImpl.MPMAP$4, i);
            return target;
        }
    }
    
    @Override
    public CTX addNewMpMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTX target = null;
            target = (CTX)this.get_store().add_element_user(CTCacheFieldImpl.MPMAP$4);
            return target;
        }
    }
    
    @Override
    public void removeMpMap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCacheFieldImpl.MPMAP$4, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCacheFieldImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTCacheFieldImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTCacheFieldImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCacheFieldImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCacheFieldImpl.EXTLST$6, 0);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.NAME$8);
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
            target = (STXstring)this.get_store().find_attribute_user(CTCacheFieldImpl.NAME$8);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.NAME$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.NAME$8);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTCacheFieldImpl.NAME$8);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTCacheFieldImpl.NAME$8);
            }
            target.set(name);
        }
    }
    
    @Override
    public String getCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.CAPTION$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTCacheFieldImpl.CAPTION$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.CAPTION$10) != null;
        }
    }
    
    @Override
    public void setCaption(final String caption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.CAPTION$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.CAPTION$10);
            }
            target.setStringValue(caption);
        }
    }
    
    @Override
    public void xsetCaption(final STXstring caption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTCacheFieldImpl.CAPTION$10);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTCacheFieldImpl.CAPTION$10);
            }
            target.set(caption);
        }
    }
    
    @Override
    public void unsetCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.CAPTION$10);
        }
    }
    
    @Override
    public String getPropertyName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.PROPERTYNAME$12);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetPropertyName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTCacheFieldImpl.PROPERTYNAME$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetPropertyName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.PROPERTYNAME$12) != null;
        }
    }
    
    @Override
    public void setPropertyName(final String propertyName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.PROPERTYNAME$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.PROPERTYNAME$12);
            }
            target.setStringValue(propertyName);
        }
    }
    
    @Override
    public void xsetPropertyName(final STXstring propertyName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTCacheFieldImpl.PROPERTYNAME$12);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTCacheFieldImpl.PROPERTYNAME$12);
            }
            target.set(propertyName);
        }
    }
    
    @Override
    public void unsetPropertyName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.PROPERTYNAME$12);
        }
    }
    
    @Override
    public boolean getServerField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.SERVERFIELD$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCacheFieldImpl.SERVERFIELD$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetServerField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCacheFieldImpl.SERVERFIELD$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCacheFieldImpl.SERVERFIELD$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetServerField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.SERVERFIELD$14) != null;
        }
    }
    
    @Override
    public void setServerField(final boolean serverField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.SERVERFIELD$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.SERVERFIELD$14);
            }
            target.setBooleanValue(serverField);
        }
    }
    
    @Override
    public void xsetServerField(final XmlBoolean serverField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCacheFieldImpl.SERVERFIELD$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCacheFieldImpl.SERVERFIELD$14);
            }
            target.set(serverField);
        }
    }
    
    @Override
    public void unsetServerField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.SERVERFIELD$14);
        }
    }
    
    @Override
    public boolean getUniqueList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.UNIQUELIST$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCacheFieldImpl.UNIQUELIST$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUniqueList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCacheFieldImpl.UNIQUELIST$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCacheFieldImpl.UNIQUELIST$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUniqueList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.UNIQUELIST$16) != null;
        }
    }
    
    @Override
    public void setUniqueList(final boolean uniqueList) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.UNIQUELIST$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.UNIQUELIST$16);
            }
            target.setBooleanValue(uniqueList);
        }
    }
    
    @Override
    public void xsetUniqueList(final XmlBoolean uniqueList) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCacheFieldImpl.UNIQUELIST$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCacheFieldImpl.UNIQUELIST$16);
            }
            target.set(uniqueList);
        }
    }
    
    @Override
    public void unsetUniqueList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.UNIQUELIST$16);
        }
    }
    
    @Override
    public long getNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.NUMFMTID$18);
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
            target = (STNumFmtId)this.get_store().find_attribute_user(CTCacheFieldImpl.NUMFMTID$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.NUMFMTID$18) != null;
        }
    }
    
    @Override
    public void setNumFmtId(final long numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.NUMFMTID$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.NUMFMTID$18);
            }
            target.setLongValue(numFmtId);
        }
    }
    
    @Override
    public void xsetNumFmtId(final STNumFmtId numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumFmtId target = null;
            target = (STNumFmtId)this.get_store().find_attribute_user(CTCacheFieldImpl.NUMFMTID$18);
            if (target == null) {
                target = (STNumFmtId)this.get_store().add_attribute_user(CTCacheFieldImpl.NUMFMTID$18);
            }
            target.set(numFmtId);
        }
    }
    
    @Override
    public void unsetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.NUMFMTID$18);
        }
    }
    
    @Override
    public String getFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.FORMULA$20);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTCacheFieldImpl.FORMULA$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.FORMULA$20) != null;
        }
    }
    
    @Override
    public void setFormula(final String formula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.FORMULA$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.FORMULA$20);
            }
            target.setStringValue(formula);
        }
    }
    
    @Override
    public void xsetFormula(final STXstring formula) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTCacheFieldImpl.FORMULA$20);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTCacheFieldImpl.FORMULA$20);
            }
            target.set(formula);
        }
    }
    
    @Override
    public void unsetFormula() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.FORMULA$20);
        }
    }
    
    @Override
    public int getSqlType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.SQLTYPE$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCacheFieldImpl.SQLTYPE$22);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetSqlType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCacheFieldImpl.SQLTYPE$22);
            if (target == null) {
                target = (XmlInt)this.get_default_attribute_value(CTCacheFieldImpl.SQLTYPE$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSqlType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.SQLTYPE$22) != null;
        }
    }
    
    @Override
    public void setSqlType(final int sqlType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.SQLTYPE$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.SQLTYPE$22);
            }
            target.setIntValue(sqlType);
        }
    }
    
    @Override
    public void xsetSqlType(final XmlInt sqlType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCacheFieldImpl.SQLTYPE$22);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTCacheFieldImpl.SQLTYPE$22);
            }
            target.set(sqlType);
        }
    }
    
    @Override
    public void unsetSqlType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.SQLTYPE$22);
        }
    }
    
    @Override
    public int getHierarchy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.HIERARCHY$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCacheFieldImpl.HIERARCHY$24);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetHierarchy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCacheFieldImpl.HIERARCHY$24);
            if (target == null) {
                target = (XmlInt)this.get_default_attribute_value(CTCacheFieldImpl.HIERARCHY$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHierarchy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.HIERARCHY$24) != null;
        }
    }
    
    @Override
    public void setHierarchy(final int hierarchy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.HIERARCHY$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.HIERARCHY$24);
            }
            target.setIntValue(hierarchy);
        }
    }
    
    @Override
    public void xsetHierarchy(final XmlInt hierarchy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCacheFieldImpl.HIERARCHY$24);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTCacheFieldImpl.HIERARCHY$24);
            }
            target.set(hierarchy);
        }
    }
    
    @Override
    public void unsetHierarchy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.HIERARCHY$24);
        }
    }
    
    @Override
    public long getLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.LEVEL$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCacheFieldImpl.LEVEL$26);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCacheFieldImpl.LEVEL$26);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTCacheFieldImpl.LEVEL$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.LEVEL$26) != null;
        }
    }
    
    @Override
    public void setLevel(final long level) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.LEVEL$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.LEVEL$26);
            }
            target.setLongValue(level);
        }
    }
    
    @Override
    public void xsetLevel(final XmlUnsignedInt level) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCacheFieldImpl.LEVEL$26);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCacheFieldImpl.LEVEL$26);
            }
            target.set(level);
        }
    }
    
    @Override
    public void unsetLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.LEVEL$26);
        }
    }
    
    @Override
    public boolean getDatabaseField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.DATABASEFIELD$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCacheFieldImpl.DATABASEFIELD$28);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDatabaseField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCacheFieldImpl.DATABASEFIELD$28);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCacheFieldImpl.DATABASEFIELD$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDatabaseField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.DATABASEFIELD$28) != null;
        }
    }
    
    @Override
    public void setDatabaseField(final boolean databaseField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.DATABASEFIELD$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.DATABASEFIELD$28);
            }
            target.setBooleanValue(databaseField);
        }
    }
    
    @Override
    public void xsetDatabaseField(final XmlBoolean databaseField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCacheFieldImpl.DATABASEFIELD$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCacheFieldImpl.DATABASEFIELD$28);
            }
            target.set(databaseField);
        }
    }
    
    @Override
    public void unsetDatabaseField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.DATABASEFIELD$28);
        }
    }
    
    @Override
    public long getMappingCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.MAPPINGCOUNT$30);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetMappingCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCacheFieldImpl.MAPPINGCOUNT$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetMappingCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.MAPPINGCOUNT$30) != null;
        }
    }
    
    @Override
    public void setMappingCount(final long mappingCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.MAPPINGCOUNT$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.MAPPINGCOUNT$30);
            }
            target.setLongValue(mappingCount);
        }
    }
    
    @Override
    public void xsetMappingCount(final XmlUnsignedInt mappingCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCacheFieldImpl.MAPPINGCOUNT$30);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCacheFieldImpl.MAPPINGCOUNT$30);
            }
            target.set(mappingCount);
        }
    }
    
    @Override
    public void unsetMappingCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.MAPPINGCOUNT$30);
        }
    }
    
    @Override
    public boolean getMemberPropertyField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMemberPropertyField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMemberPropertyField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32) != null;
        }
    }
    
    @Override
    public void setMemberPropertyField(final boolean memberPropertyField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32);
            }
            target.setBooleanValue(memberPropertyField);
        }
    }
    
    @Override
    public void xsetMemberPropertyField(final XmlBoolean memberPropertyField) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32);
            }
            target.set(memberPropertyField);
        }
    }
    
    @Override
    public void unsetMemberPropertyField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldImpl.MEMBERPROPERTYFIELD$32);
        }
    }
    
    static {
        SHAREDITEMS$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sharedItems");
        FIELDGROUP$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "fieldGroup");
        MPMAP$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "mpMap");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        NAME$8 = new QName("", "name");
        CAPTION$10 = new QName("", "caption");
        PROPERTYNAME$12 = new QName("", "propertyName");
        SERVERFIELD$14 = new QName("", "serverField");
        UNIQUELIST$16 = new QName("", "uniqueList");
        NUMFMTID$18 = new QName("", "numFmtId");
        FORMULA$20 = new QName("", "formula");
        SQLTYPE$22 = new QName("", "sqlType");
        HIERARCHY$24 = new QName("", "hierarchy");
        LEVEL$26 = new QName("", "level");
        DATABASEFIELD$28 = new QName("", "databaseField");
        MAPPINGCOUNT$30 = new QName("", "mappingCount");
        MEMBERPROPERTYFIELD$32 = new QName("", "memberPropertyField");
    }
}
