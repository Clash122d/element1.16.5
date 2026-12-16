// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDxfId;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STTableType;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyleInfo;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumns;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSortState;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTAutoFilter;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTable;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableImpl extends XmlComplexContentImpl implements CTTable
{
    private static final long serialVersionUID = 1L;
    private static final QName AUTOFILTER$0;
    private static final QName SORTSTATE$2;
    private static final QName TABLECOLUMNS$4;
    private static final QName TABLESTYLEINFO$6;
    private static final QName EXTLST$8;
    private static final QName ID$10;
    private static final QName NAME$12;
    private static final QName DISPLAYNAME$14;
    private static final QName COMMENT$16;
    private static final QName REF$18;
    private static final QName TABLETYPE$20;
    private static final QName HEADERROWCOUNT$22;
    private static final QName INSERTROW$24;
    private static final QName INSERTROWSHIFT$26;
    private static final QName TOTALSROWCOUNT$28;
    private static final QName TOTALSROWSHOWN$30;
    private static final QName PUBLISHED$32;
    private static final QName HEADERROWDXFID$34;
    private static final QName DATADXFID$36;
    private static final QName TOTALSROWDXFID$38;
    private static final QName HEADERROWBORDERDXFID$40;
    private static final QName TABLEBORDERDXFID$42;
    private static final QName TOTALSROWBORDERDXFID$44;
    private static final QName HEADERROWCELLSTYLE$46;
    private static final QName DATACELLSTYLE$48;
    private static final QName TOTALSROWCELLSTYLE$50;
    private static final QName CONNECTIONID$52;
    
    public CTTableImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTAutoFilter getAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAutoFilter target = null;
            target = (CTAutoFilter)this.get_store().find_element_user(CTTableImpl.AUTOFILTER$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableImpl.AUTOFILTER$0) != 0;
        }
    }
    
    @Override
    public void setAutoFilter(final CTAutoFilter autoFilter) {
        this.generatedSetterHelperImpl(autoFilter, CTTableImpl.AUTOFILTER$0, 0, (short)1);
    }
    
    @Override
    public CTAutoFilter addNewAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAutoFilter target = null;
            target = (CTAutoFilter)this.get_store().add_element_user(CTTableImpl.AUTOFILTER$0);
            return target;
        }
    }
    
    @Override
    public void unsetAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableImpl.AUTOFILTER$0, 0);
        }
    }
    
    @Override
    public CTSortState getSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSortState target = null;
            target = (CTSortState)this.get_store().find_element_user(CTTableImpl.SORTSTATE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableImpl.SORTSTATE$2) != 0;
        }
    }
    
    @Override
    public void setSortState(final CTSortState sortState) {
        this.generatedSetterHelperImpl((XmlObject)sortState, CTTableImpl.SORTSTATE$2, 0, (short)1);
    }
    
    @Override
    public CTSortState addNewSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSortState target = null;
            target = (CTSortState)this.get_store().add_element_user(CTTableImpl.SORTSTATE$2);
            return target;
        }
    }
    
    @Override
    public void unsetSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableImpl.SORTSTATE$2, 0);
        }
    }
    
    @Override
    public CTTableColumns getTableColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableColumns target = null;
            target = (CTTableColumns)this.get_store().find_element_user(CTTableImpl.TABLECOLUMNS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setTableColumns(final CTTableColumns tableColumns) {
        this.generatedSetterHelperImpl(tableColumns, CTTableImpl.TABLECOLUMNS$4, 0, (short)1);
    }
    
    @Override
    public CTTableColumns addNewTableColumns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableColumns target = null;
            target = (CTTableColumns)this.get_store().add_element_user(CTTableImpl.TABLECOLUMNS$4);
            return target;
        }
    }
    
    @Override
    public CTTableStyleInfo getTableStyleInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleInfo target = null;
            target = (CTTableStyleInfo)this.get_store().find_element_user(CTTableImpl.TABLESTYLEINFO$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTableStyleInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableImpl.TABLESTYLEINFO$6) != 0;
        }
    }
    
    @Override
    public void setTableStyleInfo(final CTTableStyleInfo tableStyleInfo) {
        this.generatedSetterHelperImpl(tableStyleInfo, CTTableImpl.TABLESTYLEINFO$6, 0, (short)1);
    }
    
    @Override
    public CTTableStyleInfo addNewTableStyleInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleInfo target = null;
            target = (CTTableStyleInfo)this.get_store().add_element_user(CTTableImpl.TABLESTYLEINFO$6);
            return target;
        }
    }
    
    @Override
    public void unsetTableStyleInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableImpl.TABLESTYLEINFO$6, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTTableImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTTableImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTTableImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTTableImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableImpl.EXTLST$8, 0);
        }
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.ID$10);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableImpl.ID$10);
            return target;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.ID$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.ID$10);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableImpl.ID$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableImpl.ID$10);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.NAME$12);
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
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.NAME$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.NAME$12) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.NAME$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.NAME$12);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.NAME$12);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableImpl.NAME$12);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.NAME$12);
        }
    }
    
    @Override
    public String getDisplayName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.DISPLAYNAME$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetDisplayName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.DISPLAYNAME$14);
            return target;
        }
    }
    
    @Override
    public void setDisplayName(final String displayName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.DISPLAYNAME$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.DISPLAYNAME$14);
            }
            target.setStringValue(displayName);
        }
    }
    
    @Override
    public void xsetDisplayName(final STXstring displayName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.DISPLAYNAME$14);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableImpl.DISPLAYNAME$14);
            }
            target.set(displayName);
        }
    }
    
    @Override
    public String getComment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.COMMENT$16);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetComment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.COMMENT$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetComment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.COMMENT$16) != null;
        }
    }
    
    @Override
    public void setComment(final String comment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.COMMENT$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.COMMENT$16);
            }
            target.setStringValue(comment);
        }
    }
    
    @Override
    public void xsetComment(final STXstring comment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.COMMENT$16);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableImpl.COMMENT$16);
            }
            target.set(comment);
        }
    }
    
    @Override
    public void unsetComment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.COMMENT$16);
        }
    }
    
    @Override
    public String getRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.REF$18);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRef xgetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTTableImpl.REF$18);
            return target;
        }
    }
    
    @Override
    public void setRef(final String ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.REF$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.REF$18);
            }
            target.setStringValue(ref);
        }
    }
    
    @Override
    public void xsetRef(final STRef ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTTableImpl.REF$18);
            if (target == null) {
                target = (STRef)this.get_store().add_attribute_user(CTTableImpl.REF$18);
            }
            target.set(ref);
        }
    }
    
    @Override
    public STTableType.Enum getTableType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TABLETYPE$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableImpl.TABLETYPE$20);
            }
            if (target == null) {
                return null;
            }
            return (STTableType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTableType xgetTableType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTableType target = null;
            target = (STTableType)this.get_store().find_attribute_user(CTTableImpl.TABLETYPE$20);
            if (target == null) {
                target = (STTableType)this.get_default_attribute_value(CTTableImpl.TABLETYPE$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTableType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.TABLETYPE$20) != null;
        }
    }
    
    @Override
    public void setTableType(final STTableType.Enum tableType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TABLETYPE$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.TABLETYPE$20);
            }
            target.setEnumValue((StringEnumAbstractBase)tableType);
        }
    }
    
    @Override
    public void xsetTableType(final STTableType tableType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTableType target = null;
            target = (STTableType)this.get_store().find_attribute_user(CTTableImpl.TABLETYPE$20);
            if (target == null) {
                target = (STTableType)this.get_store().add_attribute_user(CTTableImpl.TABLETYPE$20);
            }
            target.set((XmlObject)tableType);
        }
    }
    
    @Override
    public void unsetTableType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.TABLETYPE$20);
        }
    }
    
    @Override
    public long getHeaderRowCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.HEADERROWCOUNT$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableImpl.HEADERROWCOUNT$22);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetHeaderRowCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableImpl.HEADERROWCOUNT$22);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTTableImpl.HEADERROWCOUNT$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaderRowCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.HEADERROWCOUNT$22) != null;
        }
    }
    
    @Override
    public void setHeaderRowCount(final long headerRowCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.HEADERROWCOUNT$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.HEADERROWCOUNT$22);
            }
            target.setLongValue(headerRowCount);
        }
    }
    
    @Override
    public void xsetHeaderRowCount(final XmlUnsignedInt headerRowCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableImpl.HEADERROWCOUNT$22);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableImpl.HEADERROWCOUNT$22);
            }
            target.set(headerRowCount);
        }
    }
    
    @Override
    public void unsetHeaderRowCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.HEADERROWCOUNT$22);
        }
    }
    
    @Override
    public boolean getInsertRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.INSERTROW$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableImpl.INSERTROW$24);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetInsertRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableImpl.INSERTROW$24);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTableImpl.INSERTROW$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsertRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.INSERTROW$24) != null;
        }
    }
    
    @Override
    public void setInsertRow(final boolean insertRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.INSERTROW$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.INSERTROW$24);
            }
            target.setBooleanValue(insertRow);
        }
    }
    
    @Override
    public void xsetInsertRow(final XmlBoolean insertRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableImpl.INSERTROW$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableImpl.INSERTROW$24);
            }
            target.set(insertRow);
        }
    }
    
    @Override
    public void unsetInsertRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.INSERTROW$24);
        }
    }
    
    @Override
    public boolean getInsertRowShift() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.INSERTROWSHIFT$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableImpl.INSERTROWSHIFT$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetInsertRowShift() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableImpl.INSERTROWSHIFT$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTableImpl.INSERTROWSHIFT$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsertRowShift() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.INSERTROWSHIFT$26) != null;
        }
    }
    
    @Override
    public void setInsertRowShift(final boolean insertRowShift) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.INSERTROWSHIFT$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.INSERTROWSHIFT$26);
            }
            target.setBooleanValue(insertRowShift);
        }
    }
    
    @Override
    public void xsetInsertRowShift(final XmlBoolean insertRowShift) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableImpl.INSERTROWSHIFT$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableImpl.INSERTROWSHIFT$26);
            }
            target.set(insertRowShift);
        }
    }
    
    @Override
    public void unsetInsertRowShift() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.INSERTROWSHIFT$26);
        }
    }
    
    @Override
    public long getTotalsRowCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCOUNT$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableImpl.TOTALSROWCOUNT$28);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetTotalsRowCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCOUNT$28);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTTableImpl.TOTALSROWCOUNT$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCOUNT$28) != null;
        }
    }
    
    @Override
    public void setTotalsRowCount(final long totalsRowCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCOUNT$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWCOUNT$28);
            }
            target.setLongValue(totalsRowCount);
        }
    }
    
    @Override
    public void xsetTotalsRowCount(final XmlUnsignedInt totalsRowCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCOUNT$28);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWCOUNT$28);
            }
            target.set(totalsRowCount);
        }
    }
    
    @Override
    public void unsetTotalsRowCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.TOTALSROWCOUNT$28);
        }
    }
    
    @Override
    public boolean getTotalsRowShown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWSHOWN$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableImpl.TOTALSROWSHOWN$30);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetTotalsRowShown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWSHOWN$30);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTableImpl.TOTALSROWSHOWN$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowShown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.TOTALSROWSHOWN$30) != null;
        }
    }
    
    @Override
    public void setTotalsRowShown(final boolean totalsRowShown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWSHOWN$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWSHOWN$30);
            }
            target.setBooleanValue(totalsRowShown);
        }
    }
    
    @Override
    public void xsetTotalsRowShown(final XmlBoolean totalsRowShown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWSHOWN$30);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWSHOWN$30);
            }
            target.set(totalsRowShown);
        }
    }
    
    @Override
    public void unsetTotalsRowShown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.TOTALSROWSHOWN$30);
        }
    }
    
    @Override
    public boolean getPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.PUBLISHED$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableImpl.PUBLISHED$32);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableImpl.PUBLISHED$32);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTableImpl.PUBLISHED$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.PUBLISHED$32) != null;
        }
    }
    
    @Override
    public void setPublished(final boolean published) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.PUBLISHED$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.PUBLISHED$32);
            }
            target.setBooleanValue(published);
        }
    }
    
    @Override
    public void xsetPublished(final XmlBoolean published) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableImpl.PUBLISHED$32);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableImpl.PUBLISHED$32);
            }
            target.set(published);
        }
    }
    
    @Override
    public void unsetPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.PUBLISHED$32);
        }
    }
    
    @Override
    public long getHeaderRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.HEADERROWDXFID$34);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetHeaderRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.HEADERROWDXFID$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaderRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.HEADERROWDXFID$34) != null;
        }
    }
    
    @Override
    public void setHeaderRowDxfId(final long headerRowDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.HEADERROWDXFID$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.HEADERROWDXFID$34);
            }
            target.setLongValue(headerRowDxfId);
        }
    }
    
    @Override
    public void xsetHeaderRowDxfId(final STDxfId headerRowDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.HEADERROWDXFID$34);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableImpl.HEADERROWDXFID$34);
            }
            target.set(headerRowDxfId);
        }
    }
    
    @Override
    public void unsetHeaderRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.HEADERROWDXFID$34);
        }
    }
    
    @Override
    public long getDataDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.DATADXFID$36);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetDataDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.DATADXFID$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetDataDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.DATADXFID$36) != null;
        }
    }
    
    @Override
    public void setDataDxfId(final long dataDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.DATADXFID$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.DATADXFID$36);
            }
            target.setLongValue(dataDxfId);
        }
    }
    
    @Override
    public void xsetDataDxfId(final STDxfId dataDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.DATADXFID$36);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableImpl.DATADXFID$36);
            }
            target.set(dataDxfId);
        }
    }
    
    @Override
    public void unsetDataDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.DATADXFID$36);
        }
    }
    
    @Override
    public long getTotalsRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWDXFID$38);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetTotalsRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWDXFID$38);
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.TOTALSROWDXFID$38) != null;
        }
    }
    
    @Override
    public void setTotalsRowDxfId(final long totalsRowDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWDXFID$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWDXFID$38);
            }
            target.setLongValue(totalsRowDxfId);
        }
    }
    
    @Override
    public void xsetTotalsRowDxfId(final STDxfId totalsRowDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWDXFID$38);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWDXFID$38);
            }
            target.set(totalsRowDxfId);
        }
    }
    
    @Override
    public void unsetTotalsRowDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.TOTALSROWDXFID$38);
        }
    }
    
    @Override
    public long getHeaderRowBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.HEADERROWBORDERDXFID$40);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetHeaderRowBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.HEADERROWBORDERDXFID$40);
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaderRowBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.HEADERROWBORDERDXFID$40) != null;
        }
    }
    
    @Override
    public void setHeaderRowBorderDxfId(final long headerRowBorderDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.HEADERROWBORDERDXFID$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.HEADERROWBORDERDXFID$40);
            }
            target.setLongValue(headerRowBorderDxfId);
        }
    }
    
    @Override
    public void xsetHeaderRowBorderDxfId(final STDxfId headerRowBorderDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.HEADERROWBORDERDXFID$40);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableImpl.HEADERROWBORDERDXFID$40);
            }
            target.set(headerRowBorderDxfId);
        }
    }
    
    @Override
    public void unsetHeaderRowBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.HEADERROWBORDERDXFID$40);
        }
    }
    
    @Override
    public long getTableBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TABLEBORDERDXFID$42);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetTableBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.TABLEBORDERDXFID$42);
            return target;
        }
    }
    
    @Override
    public boolean isSetTableBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.TABLEBORDERDXFID$42) != null;
        }
    }
    
    @Override
    public void setTableBorderDxfId(final long tableBorderDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TABLEBORDERDXFID$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.TABLEBORDERDXFID$42);
            }
            target.setLongValue(tableBorderDxfId);
        }
    }
    
    @Override
    public void xsetTableBorderDxfId(final STDxfId tableBorderDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.TABLEBORDERDXFID$42);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableImpl.TABLEBORDERDXFID$42);
            }
            target.set(tableBorderDxfId);
        }
    }
    
    @Override
    public void unsetTableBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.TABLEBORDERDXFID$42);
        }
    }
    
    @Override
    public long getTotalsRowBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWBORDERDXFID$44);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDxfId xgetTotalsRowBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWBORDERDXFID$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.TOTALSROWBORDERDXFID$44) != null;
        }
    }
    
    @Override
    public void setTotalsRowBorderDxfId(final long totalsRowBorderDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWBORDERDXFID$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWBORDERDXFID$44);
            }
            target.setLongValue(totalsRowBorderDxfId);
        }
    }
    
    @Override
    public void xsetTotalsRowBorderDxfId(final STDxfId totalsRowBorderDxfId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDxfId target = null;
            target = (STDxfId)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWBORDERDXFID$44);
            if (target == null) {
                target = (STDxfId)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWBORDERDXFID$44);
            }
            target.set(totalsRowBorderDxfId);
        }
    }
    
    @Override
    public void unsetTotalsRowBorderDxfId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.TOTALSROWBORDERDXFID$44);
        }
    }
    
    @Override
    public String getHeaderRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.HEADERROWCELLSTYLE$46);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetHeaderRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.HEADERROWCELLSTYLE$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaderRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.HEADERROWCELLSTYLE$46) != null;
        }
    }
    
    @Override
    public void setHeaderRowCellStyle(final String headerRowCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.HEADERROWCELLSTYLE$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.HEADERROWCELLSTYLE$46);
            }
            target.setStringValue(headerRowCellStyle);
        }
    }
    
    @Override
    public void xsetHeaderRowCellStyle(final STXstring headerRowCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.HEADERROWCELLSTYLE$46);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableImpl.HEADERROWCELLSTYLE$46);
            }
            target.set(headerRowCellStyle);
        }
    }
    
    @Override
    public void unsetHeaderRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.HEADERROWCELLSTYLE$46);
        }
    }
    
    @Override
    public String getDataCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.DATACELLSTYLE$48);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetDataCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.DATACELLSTYLE$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetDataCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.DATACELLSTYLE$48) != null;
        }
    }
    
    @Override
    public void setDataCellStyle(final String dataCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.DATACELLSTYLE$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.DATACELLSTYLE$48);
            }
            target.setStringValue(dataCellStyle);
        }
    }
    
    @Override
    public void xsetDataCellStyle(final STXstring dataCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.DATACELLSTYLE$48);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableImpl.DATACELLSTYLE$48);
            }
            target.set(dataCellStyle);
        }
    }
    
    @Override
    public void unsetDataCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.DATACELLSTYLE$48);
        }
    }
    
    @Override
    public String getTotalsRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCELLSTYLE$50);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetTotalsRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCELLSTYLE$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetTotalsRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCELLSTYLE$50) != null;
        }
    }
    
    @Override
    public void setTotalsRowCellStyle(final String totalsRowCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCELLSTYLE$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWCELLSTYLE$50);
            }
            target.setStringValue(totalsRowCellStyle);
        }
    }
    
    @Override
    public void xsetTotalsRowCellStyle(final STXstring totalsRowCellStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTTableImpl.TOTALSROWCELLSTYLE$50);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTTableImpl.TOTALSROWCELLSTYLE$50);
            }
            target.set(totalsRowCellStyle);
        }
    }
    
    @Override
    public void unsetTotalsRowCellStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.TOTALSROWCELLSTYLE$50);
        }
    }
    
    @Override
    public long getConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.CONNECTIONID$52);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableImpl.CONNECTIONID$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableImpl.CONNECTIONID$52) != null;
        }
    }
    
    @Override
    public void setConnectionId(final long connectionId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableImpl.CONNECTIONID$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableImpl.CONNECTIONID$52);
            }
            target.setLongValue(connectionId);
        }
    }
    
    @Override
    public void xsetConnectionId(final XmlUnsignedInt connectionId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableImpl.CONNECTIONID$52);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableImpl.CONNECTIONID$52);
            }
            target.set(connectionId);
        }
    }
    
    @Override
    public void unsetConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableImpl.CONNECTIONID$52);
        }
    }
    
    static {
        AUTOFILTER$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "autoFilter");
        SORTSTATE$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sortState");
        TABLECOLUMNS$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tableColumns");
        TABLESTYLEINFO$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tableStyleInfo");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        ID$10 = new QName("", "id");
        NAME$12 = new QName("", "name");
        DISPLAYNAME$14 = new QName("", "displayName");
        COMMENT$16 = new QName("", "comment");
        REF$18 = new QName("", "ref");
        TABLETYPE$20 = new QName("", "tableType");
        HEADERROWCOUNT$22 = new QName("", "headerRowCount");
        INSERTROW$24 = new QName("", "insertRow");
        INSERTROWSHIFT$26 = new QName("", "insertRowShift");
        TOTALSROWCOUNT$28 = new QName("", "totalsRowCount");
        TOTALSROWSHOWN$30 = new QName("", "totalsRowShown");
        PUBLISHED$32 = new QName("", "published");
        HEADERROWDXFID$34 = new QName("", "headerRowDxfId");
        DATADXFID$36 = new QName("", "dataDxfId");
        TOTALSROWDXFID$38 = new QName("", "totalsRowDxfId");
        HEADERROWBORDERDXFID$40 = new QName("", "headerRowBorderDxfId");
        TABLEBORDERDXFID$42 = new QName("", "tableBorderDxfId");
        TOTALSROWBORDERDXFID$44 = new QName("", "totalsRowBorderDxfId");
        HEADERROWCELLSTYLE$46 = new QName("", "headerRowCellStyle");
        DATACELLSTYLE$48 = new QName("", "dataCellStyle");
        TOTALSROWCELLSTYLE$50 = new QName("", "totalsRowCellStyle");
        CONNECTIONID$52 = new QName("", "connectionId");
    }
}
