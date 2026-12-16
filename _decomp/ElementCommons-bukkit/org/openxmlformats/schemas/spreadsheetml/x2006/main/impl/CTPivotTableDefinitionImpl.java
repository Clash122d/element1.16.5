// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColHierarchiesUsage;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRowHierarchiesUsage;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotFilters;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotTableStyle;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotHierarchies;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTChartFormats;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTConditionalFormats;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFormats;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataFields;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageFields;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColItems;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColFields;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRowItems;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRowFields;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotFields;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTLocation;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotTableDefinition;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPivotTableDefinitionImpl extends XmlComplexContentImpl implements CTPivotTableDefinition
{
    private static final long serialVersionUID = 1L;
    private static final QName LOCATION$0;
    private static final QName PIVOTFIELDS$2;
    private static final QName ROWFIELDS$4;
    private static final QName ROWITEMS$6;
    private static final QName COLFIELDS$8;
    private static final QName COLITEMS$10;
    private static final QName PAGEFIELDS$12;
    private static final QName DATAFIELDS$14;
    private static final QName FORMATS$16;
    private static final QName CONDITIONALFORMATS$18;
    private static final QName CHARTFORMATS$20;
    private static final QName PIVOTHIERARCHIES$22;
    private static final QName PIVOTTABLESTYLEINFO$24;
    private static final QName FILTERS$26;
    private static final QName ROWHIERARCHIESUSAGE$28;
    private static final QName COLHIERARCHIESUSAGE$30;
    private static final QName EXTLST$32;
    private static final QName NAME$34;
    private static final QName CACHEID$36;
    private static final QName DATAONROWS$38;
    private static final QName DATAPOSITION$40;
    private static final QName AUTOFORMATID$42;
    private static final QName APPLYNUMBERFORMATS$44;
    private static final QName APPLYBORDERFORMATS$46;
    private static final QName APPLYFONTFORMATS$48;
    private static final QName APPLYPATTERNFORMATS$50;
    private static final QName APPLYALIGNMENTFORMATS$52;
    private static final QName APPLYWIDTHHEIGHTFORMATS$54;
    private static final QName DATACAPTION$56;
    private static final QName GRANDTOTALCAPTION$58;
    private static final QName ERRORCAPTION$60;
    private static final QName SHOWERROR$62;
    private static final QName MISSINGCAPTION$64;
    private static final QName SHOWMISSING$66;
    private static final QName PAGESTYLE$68;
    private static final QName PIVOTTABLESTYLE$70;
    private static final QName VACATEDSTYLE$72;
    private static final QName TAG$74;
    private static final QName UPDATEDVERSION$76;
    private static final QName MINREFRESHABLEVERSION$78;
    private static final QName ASTERISKTOTALS$80;
    private static final QName SHOWITEMS$82;
    private static final QName EDITDATA$84;
    private static final QName DISABLEFIELDLIST$86;
    private static final QName SHOWCALCMBRS$88;
    private static final QName VISUALTOTALS$90;
    private static final QName SHOWMULTIPLELABEL$92;
    private static final QName SHOWDATADROPDOWN$94;
    private static final QName SHOWDRILL$96;
    private static final QName PRINTDRILL$98;
    private static final QName SHOWMEMBERPROPERTYTIPS$100;
    private static final QName SHOWDATATIPS$102;
    private static final QName ENABLEWIZARD$104;
    private static final QName ENABLEDRILL$106;
    private static final QName ENABLEFIELDPROPERTIES$108;
    private static final QName PRESERVEFORMATTING$110;
    private static final QName USEAUTOFORMATTING$112;
    private static final QName PAGEWRAP$114;
    private static final QName PAGEOVERTHENDOWN$116;
    private static final QName SUBTOTALHIDDENITEMS$118;
    private static final QName ROWGRANDTOTALS$120;
    private static final QName COLGRANDTOTALS$122;
    private static final QName FIELDPRINTTITLES$124;
    private static final QName ITEMPRINTTITLES$126;
    private static final QName MERGEITEM$128;
    private static final QName SHOWDROPZONES$130;
    private static final QName CREATEDVERSION$132;
    private static final QName INDENT$134;
    private static final QName SHOWEMPTYROW$136;
    private static final QName SHOWEMPTYCOL$138;
    private static final QName SHOWHEADERS$140;
    private static final QName COMPACT$142;
    private static final QName OUTLINE$144;
    private static final QName OUTLINEDATA$146;
    private static final QName COMPACTDATA$148;
    private static final QName PUBLISHED$150;
    private static final QName GRIDDROPZONES$152;
    private static final QName IMMERSIVE$154;
    private static final QName MULTIPLEFIELDFILTERS$156;
    private static final QName CHARTFORMAT$158;
    private static final QName ROWHEADERCAPTION$160;
    private static final QName COLHEADERCAPTION$162;
    private static final QName FIELDLISTSORTASCENDING$164;
    private static final QName MDXSUBQUERIES$166;
    private static final QName CUSTOMLISTSORT$168;
    
    public CTPivotTableDefinitionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTLocation getLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLocation target = null;
            target = (CTLocation)this.get_store().find_element_user(CTPivotTableDefinitionImpl.LOCATION$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setLocation(final CTLocation location) {
        this.generatedSetterHelperImpl(location, CTPivotTableDefinitionImpl.LOCATION$0, 0, (short)1);
    }
    
    @Override
    public CTLocation addNewLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLocation target = null;
            target = (CTLocation)this.get_store().add_element_user(CTPivotTableDefinitionImpl.LOCATION$0);
            return target;
        }
    }
    
    @Override
    public CTPivotFields getPivotFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotFields target = null;
            target = (CTPivotFields)this.get_store().find_element_user(CTPivotTableDefinitionImpl.PIVOTFIELDS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivotFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.PIVOTFIELDS$2) != 0;
        }
    }
    
    @Override
    public void setPivotFields(final CTPivotFields pivotFields) {
        this.generatedSetterHelperImpl(pivotFields, CTPivotTableDefinitionImpl.PIVOTFIELDS$2, 0, (short)1);
    }
    
    @Override
    public CTPivotFields addNewPivotFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotFields target = null;
            target = (CTPivotFields)this.get_store().add_element_user(CTPivotTableDefinitionImpl.PIVOTFIELDS$2);
            return target;
        }
    }
    
    @Override
    public void unsetPivotFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.PIVOTFIELDS$2, 0);
        }
    }
    
    @Override
    public CTRowFields getRowFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRowFields target = null;
            target = (CTRowFields)this.get_store().find_element_user(CTPivotTableDefinitionImpl.ROWFIELDS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRowFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.ROWFIELDS$4) != 0;
        }
    }
    
    @Override
    public void setRowFields(final CTRowFields rowFields) {
        this.generatedSetterHelperImpl(rowFields, CTPivotTableDefinitionImpl.ROWFIELDS$4, 0, (short)1);
    }
    
    @Override
    public CTRowFields addNewRowFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRowFields target = null;
            target = (CTRowFields)this.get_store().add_element_user(CTPivotTableDefinitionImpl.ROWFIELDS$4);
            return target;
        }
    }
    
    @Override
    public void unsetRowFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.ROWFIELDS$4, 0);
        }
    }
    
    @Override
    public CTRowItems getRowItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRowItems target = null;
            target = (CTRowItems)this.get_store().find_element_user(CTPivotTableDefinitionImpl.ROWITEMS$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRowItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.ROWITEMS$6) != 0;
        }
    }
    
    @Override
    public void setRowItems(final CTRowItems rowItems) {
        this.generatedSetterHelperImpl((XmlObject)rowItems, CTPivotTableDefinitionImpl.ROWITEMS$6, 0, (short)1);
    }
    
    @Override
    public CTRowItems addNewRowItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRowItems target = null;
            target = (CTRowItems)this.get_store().add_element_user(CTPivotTableDefinitionImpl.ROWITEMS$6);
            return target;
        }
    }
    
    @Override
    public void unsetRowItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.ROWITEMS$6, 0);
        }
    }
    
    @Override
    public CTColFields getColFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColFields target = null;
            target = (CTColFields)this.get_store().find_element_user(CTPivotTableDefinitionImpl.COLFIELDS$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.COLFIELDS$8) != 0;
        }
    }
    
    @Override
    public void setColFields(final CTColFields colFields) {
        this.generatedSetterHelperImpl(colFields, CTPivotTableDefinitionImpl.COLFIELDS$8, 0, (short)1);
    }
    
    @Override
    public CTColFields addNewColFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColFields target = null;
            target = (CTColFields)this.get_store().add_element_user(CTPivotTableDefinitionImpl.COLFIELDS$8);
            return target;
        }
    }
    
    @Override
    public void unsetColFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.COLFIELDS$8, 0);
        }
    }
    
    @Override
    public CTColItems getColItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColItems target = null;
            target = (CTColItems)this.get_store().find_element_user(CTPivotTableDefinitionImpl.COLITEMS$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.COLITEMS$10) != 0;
        }
    }
    
    @Override
    public void setColItems(final CTColItems colItems) {
        this.generatedSetterHelperImpl((XmlObject)colItems, CTPivotTableDefinitionImpl.COLITEMS$10, 0, (short)1);
    }
    
    @Override
    public CTColItems addNewColItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColItems target = null;
            target = (CTColItems)this.get_store().add_element_user(CTPivotTableDefinitionImpl.COLITEMS$10);
            return target;
        }
    }
    
    @Override
    public void unsetColItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.COLITEMS$10, 0);
        }
    }
    
    @Override
    public CTPageFields getPageFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageFields target = null;
            target = (CTPageFields)this.get_store().find_element_user(CTPivotTableDefinitionImpl.PAGEFIELDS$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.PAGEFIELDS$12) != 0;
        }
    }
    
    @Override
    public void setPageFields(final CTPageFields pageFields) {
        this.generatedSetterHelperImpl(pageFields, CTPivotTableDefinitionImpl.PAGEFIELDS$12, 0, (short)1);
    }
    
    @Override
    public CTPageFields addNewPageFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageFields target = null;
            target = (CTPageFields)this.get_store().add_element_user(CTPivotTableDefinitionImpl.PAGEFIELDS$12);
            return target;
        }
    }
    
    @Override
    public void unsetPageFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.PAGEFIELDS$12, 0);
        }
    }
    
    @Override
    public CTDataFields getDataFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataFields target = null;
            target = (CTDataFields)this.get_store().find_element_user(CTPivotTableDefinitionImpl.DATAFIELDS$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDataFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.DATAFIELDS$14) != 0;
        }
    }
    
    @Override
    public void setDataFields(final CTDataFields dataFields) {
        this.generatedSetterHelperImpl(dataFields, CTPivotTableDefinitionImpl.DATAFIELDS$14, 0, (short)1);
    }
    
    @Override
    public CTDataFields addNewDataFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataFields target = null;
            target = (CTDataFields)this.get_store().add_element_user(CTPivotTableDefinitionImpl.DATAFIELDS$14);
            return target;
        }
    }
    
    @Override
    public void unsetDataFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.DATAFIELDS$14, 0);
        }
    }
    
    @Override
    public CTFormats getFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormats target = null;
            target = (CTFormats)this.get_store().find_element_user(CTPivotTableDefinitionImpl.FORMATS$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.FORMATS$16) != 0;
        }
    }
    
    @Override
    public void setFormats(final CTFormats formats) {
        this.generatedSetterHelperImpl((XmlObject)formats, CTPivotTableDefinitionImpl.FORMATS$16, 0, (short)1);
    }
    
    @Override
    public CTFormats addNewFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormats target = null;
            target = (CTFormats)this.get_store().add_element_user(CTPivotTableDefinitionImpl.FORMATS$16);
            return target;
        }
    }
    
    @Override
    public void unsetFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.FORMATS$16, 0);
        }
    }
    
    @Override
    public CTConditionalFormats getConditionalFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConditionalFormats target = null;
            target = (CTConditionalFormats)this.get_store().find_element_user(CTPivotTableDefinitionImpl.CONDITIONALFORMATS$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetConditionalFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.CONDITIONALFORMATS$18) != 0;
        }
    }
    
    @Override
    public void setConditionalFormats(final CTConditionalFormats conditionalFormats) {
        this.generatedSetterHelperImpl((XmlObject)conditionalFormats, CTPivotTableDefinitionImpl.CONDITIONALFORMATS$18, 0, (short)1);
    }
    
    @Override
    public CTConditionalFormats addNewConditionalFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConditionalFormats target = null;
            target = (CTConditionalFormats)this.get_store().add_element_user(CTPivotTableDefinitionImpl.CONDITIONALFORMATS$18);
            return target;
        }
    }
    
    @Override
    public void unsetConditionalFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.CONDITIONALFORMATS$18, 0);
        }
    }
    
    @Override
    public CTChartFormats getChartFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartFormats target = null;
            target = (CTChartFormats)this.get_store().find_element_user(CTPivotTableDefinitionImpl.CHARTFORMATS$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetChartFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.CHARTFORMATS$20) != 0;
        }
    }
    
    @Override
    public void setChartFormats(final CTChartFormats chartFormats) {
        this.generatedSetterHelperImpl((XmlObject)chartFormats, CTPivotTableDefinitionImpl.CHARTFORMATS$20, 0, (short)1);
    }
    
    @Override
    public CTChartFormats addNewChartFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartFormats target = null;
            target = (CTChartFormats)this.get_store().add_element_user(CTPivotTableDefinitionImpl.CHARTFORMATS$20);
            return target;
        }
    }
    
    @Override
    public void unsetChartFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.CHARTFORMATS$20, 0);
        }
    }
    
    @Override
    public CTPivotHierarchies getPivotHierarchies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotHierarchies target = null;
            target = (CTPivotHierarchies)this.get_store().find_element_user(CTPivotTableDefinitionImpl.PIVOTHIERARCHIES$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivotHierarchies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.PIVOTHIERARCHIES$22) != 0;
        }
    }
    
    @Override
    public void setPivotHierarchies(final CTPivotHierarchies pivotHierarchies) {
        this.generatedSetterHelperImpl((XmlObject)pivotHierarchies, CTPivotTableDefinitionImpl.PIVOTHIERARCHIES$22, 0, (short)1);
    }
    
    @Override
    public CTPivotHierarchies addNewPivotHierarchies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotHierarchies target = null;
            target = (CTPivotHierarchies)this.get_store().add_element_user(CTPivotTableDefinitionImpl.PIVOTHIERARCHIES$22);
            return target;
        }
    }
    
    @Override
    public void unsetPivotHierarchies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.PIVOTHIERARCHIES$22, 0);
        }
    }
    
    @Override
    public CTPivotTableStyle getPivotTableStyleInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotTableStyle target = null;
            target = (CTPivotTableStyle)this.get_store().find_element_user(CTPivotTableDefinitionImpl.PIVOTTABLESTYLEINFO$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivotTableStyleInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.PIVOTTABLESTYLEINFO$24) != 0;
        }
    }
    
    @Override
    public void setPivotTableStyleInfo(final CTPivotTableStyle pivotTableStyleInfo) {
        this.generatedSetterHelperImpl(pivotTableStyleInfo, CTPivotTableDefinitionImpl.PIVOTTABLESTYLEINFO$24, 0, (short)1);
    }
    
    @Override
    public CTPivotTableStyle addNewPivotTableStyleInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotTableStyle target = null;
            target = (CTPivotTableStyle)this.get_store().add_element_user(CTPivotTableDefinitionImpl.PIVOTTABLESTYLEINFO$24);
            return target;
        }
    }
    
    @Override
    public void unsetPivotTableStyleInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.PIVOTTABLESTYLEINFO$24, 0);
        }
    }
    
    @Override
    public CTPivotFilters getFilters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotFilters target = null;
            target = (CTPivotFilters)this.get_store().find_element_user(CTPivotTableDefinitionImpl.FILTERS$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFilters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.FILTERS$26) != 0;
        }
    }
    
    @Override
    public void setFilters(final CTPivotFilters filters) {
        this.generatedSetterHelperImpl((XmlObject)filters, CTPivotTableDefinitionImpl.FILTERS$26, 0, (short)1);
    }
    
    @Override
    public CTPivotFilters addNewFilters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotFilters target = null;
            target = (CTPivotFilters)this.get_store().add_element_user(CTPivotTableDefinitionImpl.FILTERS$26);
            return target;
        }
    }
    
    @Override
    public void unsetFilters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.FILTERS$26, 0);
        }
    }
    
    @Override
    public CTRowHierarchiesUsage getRowHierarchiesUsage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRowHierarchiesUsage target = null;
            target = (CTRowHierarchiesUsage)this.get_store().find_element_user(CTPivotTableDefinitionImpl.ROWHIERARCHIESUSAGE$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRowHierarchiesUsage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.ROWHIERARCHIESUSAGE$28) != 0;
        }
    }
    
    @Override
    public void setRowHierarchiesUsage(final CTRowHierarchiesUsage rowHierarchiesUsage) {
        this.generatedSetterHelperImpl((XmlObject)rowHierarchiesUsage, CTPivotTableDefinitionImpl.ROWHIERARCHIESUSAGE$28, 0, (short)1);
    }
    
    @Override
    public CTRowHierarchiesUsage addNewRowHierarchiesUsage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRowHierarchiesUsage target = null;
            target = (CTRowHierarchiesUsage)this.get_store().add_element_user(CTPivotTableDefinitionImpl.ROWHIERARCHIESUSAGE$28);
            return target;
        }
    }
    
    @Override
    public void unsetRowHierarchiesUsage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.ROWHIERARCHIESUSAGE$28, 0);
        }
    }
    
    @Override
    public CTColHierarchiesUsage getColHierarchiesUsage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColHierarchiesUsage target = null;
            target = (CTColHierarchiesUsage)this.get_store().find_element_user(CTPivotTableDefinitionImpl.COLHIERARCHIESUSAGE$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColHierarchiesUsage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.COLHIERARCHIESUSAGE$30) != 0;
        }
    }
    
    @Override
    public void setColHierarchiesUsage(final CTColHierarchiesUsage colHierarchiesUsage) {
        this.generatedSetterHelperImpl((XmlObject)colHierarchiesUsage, CTPivotTableDefinitionImpl.COLHIERARCHIESUSAGE$30, 0, (short)1);
    }
    
    @Override
    public CTColHierarchiesUsage addNewColHierarchiesUsage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColHierarchiesUsage target = null;
            target = (CTColHierarchiesUsage)this.get_store().add_element_user(CTPivotTableDefinitionImpl.COLHIERARCHIESUSAGE$30);
            return target;
        }
    }
    
    @Override
    public void unsetColHierarchiesUsage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.COLHIERARCHIESUSAGE$30, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTPivotTableDefinitionImpl.EXTLST$32, 0);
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
            return this.get_store().count_elements(CTPivotTableDefinitionImpl.EXTLST$32) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTPivotTableDefinitionImpl.EXTLST$32, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTPivotTableDefinitionImpl.EXTLST$32);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotTableDefinitionImpl.EXTLST$32, 0);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.NAME$34);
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
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.NAME$34);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.NAME$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.NAME$34);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.NAME$34);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.NAME$34);
            }
            target.set(name);
        }
    }
    
    @Override
    public long getCacheId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CACHEID$36);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCacheId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CACHEID$36);
            return target;
        }
    }
    
    @Override
    public void setCacheId(final long cacheId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CACHEID$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.CACHEID$36);
            }
            target.setLongValue(cacheId);
        }
    }
    
    @Override
    public void xsetCacheId(final XmlUnsignedInt cacheId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CACHEID$36);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.CACHEID$36);
            }
            target.set(cacheId);
        }
    }
    
    @Override
    public boolean getDataOnRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAONROWS$38);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.DATAONROWS$38);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDataOnRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAONROWS$38);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.DATAONROWS$38);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDataOnRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAONROWS$38) != null;
        }
    }
    
    @Override
    public void setDataOnRows(final boolean dataOnRows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAONROWS$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.DATAONROWS$38);
            }
            target.setBooleanValue(dataOnRows);
        }
    }
    
    @Override
    public void xsetDataOnRows(final XmlBoolean dataOnRows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAONROWS$38);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.DATAONROWS$38);
            }
            target.set(dataOnRows);
        }
    }
    
    @Override
    public void unsetDataOnRows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.DATAONROWS$38);
        }
    }
    
    @Override
    public long getDataPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAPOSITION$40);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetDataPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAPOSITION$40);
            return target;
        }
    }
    
    @Override
    public boolean isSetDataPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAPOSITION$40) != null;
        }
    }
    
    @Override
    public void setDataPosition(final long dataPosition) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAPOSITION$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.DATAPOSITION$40);
            }
            target.setLongValue(dataPosition);
        }
    }
    
    @Override
    public void xsetDataPosition(final XmlUnsignedInt dataPosition) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATAPOSITION$40);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.DATAPOSITION$40);
            }
            target.set(dataPosition);
        }
    }
    
    @Override
    public void unsetDataPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.DATAPOSITION$40);
        }
    }
    
    @Override
    public long getAutoFormatId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.AUTOFORMATID$42);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetAutoFormatId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.AUTOFORMATID$42);
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoFormatId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.AUTOFORMATID$42) != null;
        }
    }
    
    @Override
    public void setAutoFormatId(final long autoFormatId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.AUTOFORMATID$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.AUTOFORMATID$42);
            }
            target.setLongValue(autoFormatId);
        }
    }
    
    @Override
    public void xsetAutoFormatId(final XmlUnsignedInt autoFormatId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.AUTOFORMATID$42);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.AUTOFORMATID$42);
            }
            target.set(autoFormatId);
        }
    }
    
    @Override
    public void unsetAutoFormatId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.AUTOFORMATID$42);
        }
    }
    
    @Override
    public boolean getApplyNumberFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYNUMBERFORMATS$44);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyNumberFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYNUMBERFORMATS$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyNumberFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYNUMBERFORMATS$44) != null;
        }
    }
    
    @Override
    public void setApplyNumberFormats(final boolean applyNumberFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYNUMBERFORMATS$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYNUMBERFORMATS$44);
            }
            target.setBooleanValue(applyNumberFormats);
        }
    }
    
    @Override
    public void xsetApplyNumberFormats(final XmlBoolean applyNumberFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYNUMBERFORMATS$44);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYNUMBERFORMATS$44);
            }
            target.set(applyNumberFormats);
        }
    }
    
    @Override
    public void unsetApplyNumberFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.APPLYNUMBERFORMATS$44);
        }
    }
    
    @Override
    public boolean getApplyBorderFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYBORDERFORMATS$46);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyBorderFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYBORDERFORMATS$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyBorderFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYBORDERFORMATS$46) != null;
        }
    }
    
    @Override
    public void setApplyBorderFormats(final boolean applyBorderFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYBORDERFORMATS$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYBORDERFORMATS$46);
            }
            target.setBooleanValue(applyBorderFormats);
        }
    }
    
    @Override
    public void xsetApplyBorderFormats(final XmlBoolean applyBorderFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYBORDERFORMATS$46);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYBORDERFORMATS$46);
            }
            target.set(applyBorderFormats);
        }
    }
    
    @Override
    public void unsetApplyBorderFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.APPLYBORDERFORMATS$46);
        }
    }
    
    @Override
    public boolean getApplyFontFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYFONTFORMATS$48);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyFontFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYFONTFORMATS$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyFontFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYFONTFORMATS$48) != null;
        }
    }
    
    @Override
    public void setApplyFontFormats(final boolean applyFontFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYFONTFORMATS$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYFONTFORMATS$48);
            }
            target.setBooleanValue(applyFontFormats);
        }
    }
    
    @Override
    public void xsetApplyFontFormats(final XmlBoolean applyFontFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYFONTFORMATS$48);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYFONTFORMATS$48);
            }
            target.set(applyFontFormats);
        }
    }
    
    @Override
    public void unsetApplyFontFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.APPLYFONTFORMATS$48);
        }
    }
    
    @Override
    public boolean getApplyPatternFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYPATTERNFORMATS$50);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyPatternFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYPATTERNFORMATS$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyPatternFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYPATTERNFORMATS$50) != null;
        }
    }
    
    @Override
    public void setApplyPatternFormats(final boolean applyPatternFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYPATTERNFORMATS$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYPATTERNFORMATS$50);
            }
            target.setBooleanValue(applyPatternFormats);
        }
    }
    
    @Override
    public void xsetApplyPatternFormats(final XmlBoolean applyPatternFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYPATTERNFORMATS$50);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYPATTERNFORMATS$50);
            }
            target.set(applyPatternFormats);
        }
    }
    
    @Override
    public void unsetApplyPatternFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.APPLYPATTERNFORMATS$50);
        }
    }
    
    @Override
    public boolean getApplyAlignmentFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYALIGNMENTFORMATS$52);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyAlignmentFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYALIGNMENTFORMATS$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyAlignmentFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYALIGNMENTFORMATS$52) != null;
        }
    }
    
    @Override
    public void setApplyAlignmentFormats(final boolean applyAlignmentFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYALIGNMENTFORMATS$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYALIGNMENTFORMATS$52);
            }
            target.setBooleanValue(applyAlignmentFormats);
        }
    }
    
    @Override
    public void xsetApplyAlignmentFormats(final XmlBoolean applyAlignmentFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYALIGNMENTFORMATS$52);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYALIGNMENTFORMATS$52);
            }
            target.set(applyAlignmentFormats);
        }
    }
    
    @Override
    public void unsetApplyAlignmentFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.APPLYALIGNMENTFORMATS$52);
        }
    }
    
    @Override
    public boolean getApplyWidthHeightFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYWIDTHHEIGHTFORMATS$54);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyWidthHeightFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYWIDTHHEIGHTFORMATS$54);
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyWidthHeightFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYWIDTHHEIGHTFORMATS$54) != null;
        }
    }
    
    @Override
    public void setApplyWidthHeightFormats(final boolean applyWidthHeightFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYWIDTHHEIGHTFORMATS$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYWIDTHHEIGHTFORMATS$54);
            }
            target.setBooleanValue(applyWidthHeightFormats);
        }
    }
    
    @Override
    public void xsetApplyWidthHeightFormats(final XmlBoolean applyWidthHeightFormats) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.APPLYWIDTHHEIGHTFORMATS$54);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.APPLYWIDTHHEIGHTFORMATS$54);
            }
            target.set(applyWidthHeightFormats);
        }
    }
    
    @Override
    public void unsetApplyWidthHeightFormats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.APPLYWIDTHHEIGHTFORMATS$54);
        }
    }
    
    @Override
    public String getDataCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATACAPTION$56);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetDataCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATACAPTION$56);
            return target;
        }
    }
    
    @Override
    public void setDataCaption(final String dataCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATACAPTION$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.DATACAPTION$56);
            }
            target.setStringValue(dataCaption);
        }
    }
    
    @Override
    public void xsetDataCaption(final STXstring dataCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DATACAPTION$56);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.DATACAPTION$56);
            }
            target.set(dataCaption);
        }
    }
    
    @Override
    public String getGrandTotalCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRANDTOTALCAPTION$58);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetGrandTotalCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRANDTOTALCAPTION$58);
            return target;
        }
    }
    
    @Override
    public boolean isSetGrandTotalCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRANDTOTALCAPTION$58) != null;
        }
    }
    
    @Override
    public void setGrandTotalCaption(final String grandTotalCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRANDTOTALCAPTION$58);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.GRANDTOTALCAPTION$58);
            }
            target.setStringValue(grandTotalCaption);
        }
    }
    
    @Override
    public void xsetGrandTotalCaption(final STXstring grandTotalCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRANDTOTALCAPTION$58);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.GRANDTOTALCAPTION$58);
            }
            target.set(grandTotalCaption);
        }
    }
    
    @Override
    public void unsetGrandTotalCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.GRANDTOTALCAPTION$58);
        }
    }
    
    @Override
    public String getErrorCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ERRORCAPTION$60);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetErrorCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ERRORCAPTION$60);
            return target;
        }
    }
    
    @Override
    public boolean isSetErrorCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ERRORCAPTION$60) != null;
        }
    }
    
    @Override
    public void setErrorCaption(final String errorCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ERRORCAPTION$60);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ERRORCAPTION$60);
            }
            target.setStringValue(errorCaption);
        }
    }
    
    @Override
    public void xsetErrorCaption(final STXstring errorCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ERRORCAPTION$60);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ERRORCAPTION$60);
            }
            target.set(errorCaption);
        }
    }
    
    @Override
    public void unsetErrorCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.ERRORCAPTION$60);
        }
    }
    
    @Override
    public boolean getShowError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWERROR$62);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWERROR$62);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWERROR$62);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWERROR$62);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWERROR$62) != null;
        }
    }
    
    @Override
    public void setShowError(final boolean showError) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWERROR$62);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWERROR$62);
            }
            target.setBooleanValue(showError);
        }
    }
    
    @Override
    public void xsetShowError(final XmlBoolean showError) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWERROR$62);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWERROR$62);
            }
            target.set(showError);
        }
    }
    
    @Override
    public void unsetShowError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWERROR$62);
        }
    }
    
    @Override
    public String getMissingCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MISSINGCAPTION$64);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetMissingCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MISSINGCAPTION$64);
            return target;
        }
    }
    
    @Override
    public boolean isSetMissingCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MISSINGCAPTION$64) != null;
        }
    }
    
    @Override
    public void setMissingCaption(final String missingCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MISSINGCAPTION$64);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MISSINGCAPTION$64);
            }
            target.setStringValue(missingCaption);
        }
    }
    
    @Override
    public void xsetMissingCaption(final STXstring missingCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MISSINGCAPTION$64);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MISSINGCAPTION$64);
            }
            target.set(missingCaption);
        }
    }
    
    @Override
    public void unsetMissingCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.MISSINGCAPTION$64);
        }
    }
    
    @Override
    public boolean getShowMissing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMISSING$66);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWMISSING$66);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowMissing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMISSING$66);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWMISSING$66);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowMissing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMISSING$66) != null;
        }
    }
    
    @Override
    public void setShowMissing(final boolean showMissing) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMISSING$66);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWMISSING$66);
            }
            target.setBooleanValue(showMissing);
        }
    }
    
    @Override
    public void xsetShowMissing(final XmlBoolean showMissing) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMISSING$66);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWMISSING$66);
            }
            target.set(showMissing);
        }
    }
    
    @Override
    public void unsetShowMissing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWMISSING$66);
        }
    }
    
    @Override
    public String getPageStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGESTYLE$68);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetPageStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGESTYLE$68);
            return target;
        }
    }
    
    @Override
    public boolean isSetPageStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGESTYLE$68) != null;
        }
    }
    
    @Override
    public void setPageStyle(final String pageStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGESTYLE$68);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PAGESTYLE$68);
            }
            target.setStringValue(pageStyle);
        }
    }
    
    @Override
    public void xsetPageStyle(final STXstring pageStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGESTYLE$68);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PAGESTYLE$68);
            }
            target.set(pageStyle);
        }
    }
    
    @Override
    public void unsetPageStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.PAGESTYLE$68);
        }
    }
    
    @Override
    public String getPivotTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PIVOTTABLESTYLE$70);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetPivotTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PIVOTTABLESTYLE$70);
            return target;
        }
    }
    
    @Override
    public boolean isSetPivotTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PIVOTTABLESTYLE$70) != null;
        }
    }
    
    @Override
    public void setPivotTableStyle(final String pivotTableStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PIVOTTABLESTYLE$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PIVOTTABLESTYLE$70);
            }
            target.setStringValue(pivotTableStyle);
        }
    }
    
    @Override
    public void xsetPivotTableStyle(final STXstring pivotTableStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PIVOTTABLESTYLE$70);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PIVOTTABLESTYLE$70);
            }
            target.set(pivotTableStyle);
        }
    }
    
    @Override
    public void unsetPivotTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.PIVOTTABLESTYLE$70);
        }
    }
    
    @Override
    public String getVacatedStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VACATEDSTYLE$72);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetVacatedStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VACATEDSTYLE$72);
            return target;
        }
    }
    
    @Override
    public boolean isSetVacatedStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VACATEDSTYLE$72) != null;
        }
    }
    
    @Override
    public void setVacatedStyle(final String vacatedStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VACATEDSTYLE$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.VACATEDSTYLE$72);
            }
            target.setStringValue(vacatedStyle);
        }
    }
    
    @Override
    public void xsetVacatedStyle(final STXstring vacatedStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VACATEDSTYLE$72);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.VACATEDSTYLE$72);
            }
            target.set(vacatedStyle);
        }
    }
    
    @Override
    public void unsetVacatedStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.VACATEDSTYLE$72);
        }
    }
    
    @Override
    public String getTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.TAG$74);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.TAG$74);
            return target;
        }
    }
    
    @Override
    public boolean isSetTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.TAG$74) != null;
        }
    }
    
    @Override
    public void setTag(final String tag) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.TAG$74);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.TAG$74);
            }
            target.setStringValue(tag);
        }
    }
    
    @Override
    public void xsetTag(final STXstring tag) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.TAG$74);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.TAG$74);
            }
            target.set(tag);
        }
    }
    
    @Override
    public void unsetTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.TAG$74);
        }
    }
    
    @Override
    public short getUpdatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.UPDATEDVERSION$76);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.UPDATEDVERSION$76);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetUpdatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.UPDATEDVERSION$76);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTPivotTableDefinitionImpl.UPDATEDVERSION$76);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUpdatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.UPDATEDVERSION$76) != null;
        }
    }
    
    @Override
    public void setUpdatedVersion(final short updatedVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.UPDATEDVERSION$76);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.UPDATEDVERSION$76);
            }
            target.setShortValue(updatedVersion);
        }
    }
    
    @Override
    public void xsetUpdatedVersion(final XmlUnsignedByte updatedVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.UPDATEDVERSION$76);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.UPDATEDVERSION$76);
            }
            target.set(updatedVersion);
        }
    }
    
    @Override
    public void unsetUpdatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.UPDATEDVERSION$76);
        }
    }
    
    @Override
    public short getMinRefreshableVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetMinRefreshableVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinRefreshableVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78) != null;
        }
    }
    
    @Override
    public void setMinRefreshableVersion(final short minRefreshableVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78);
            }
            target.setShortValue(minRefreshableVersion);
        }
    }
    
    @Override
    public void xsetMinRefreshableVersion(final XmlUnsignedByte minRefreshableVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78);
            }
            target.set(minRefreshableVersion);
        }
    }
    
    @Override
    public void unsetMinRefreshableVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.MINREFRESHABLEVERSION$78);
        }
    }
    
    @Override
    public boolean getAsteriskTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAsteriskTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAsteriskTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80) != null;
        }
    }
    
    @Override
    public void setAsteriskTotals(final boolean asteriskTotals) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80);
            }
            target.setBooleanValue(asteriskTotals);
        }
    }
    
    @Override
    public void xsetAsteriskTotals(final XmlBoolean asteriskTotals) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80);
            }
            target.set(asteriskTotals);
        }
    }
    
    @Override
    public void unsetAsteriskTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.ASTERISKTOTALS$80);
        }
    }
    
    @Override
    public boolean getShowItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWITEMS$82);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWITEMS$82);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWITEMS$82);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWITEMS$82);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWITEMS$82) != null;
        }
    }
    
    @Override
    public void setShowItems(final boolean showItems) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWITEMS$82);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWITEMS$82);
            }
            target.setBooleanValue(showItems);
        }
    }
    
    @Override
    public void xsetShowItems(final XmlBoolean showItems) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWITEMS$82);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWITEMS$82);
            }
            target.set(showItems);
        }
    }
    
    @Override
    public void unsetShowItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWITEMS$82);
        }
    }
    
    @Override
    public boolean getEditData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.EDITDATA$84);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.EDITDATA$84);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEditData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.EDITDATA$84);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.EDITDATA$84);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEditData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.EDITDATA$84) != null;
        }
    }
    
    @Override
    public void setEditData(final boolean editData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.EDITDATA$84);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.EDITDATA$84);
            }
            target.setBooleanValue(editData);
        }
    }
    
    @Override
    public void xsetEditData(final XmlBoolean editData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.EDITDATA$84);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.EDITDATA$84);
            }
            target.set(editData);
        }
    }
    
    @Override
    public void unsetEditData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.EDITDATA$84);
        }
    }
    
    @Override
    public boolean getDisableFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDisableFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDisableFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86) != null;
        }
    }
    
    @Override
    public void setDisableFieldList(final boolean disableFieldList) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86);
            }
            target.setBooleanValue(disableFieldList);
        }
    }
    
    @Override
    public void xsetDisableFieldList(final XmlBoolean disableFieldList) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86);
            }
            target.set(disableFieldList);
        }
    }
    
    @Override
    public void unsetDisableFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.DISABLEFIELDLIST$86);
        }
    }
    
    @Override
    public boolean getShowCalcMbrs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowCalcMbrs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowCalcMbrs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88) != null;
        }
    }
    
    @Override
    public void setShowCalcMbrs(final boolean showCalcMbrs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88);
            }
            target.setBooleanValue(showCalcMbrs);
        }
    }
    
    @Override
    public void xsetShowCalcMbrs(final XmlBoolean showCalcMbrs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88);
            }
            target.set(showCalcMbrs);
        }
    }
    
    @Override
    public void unsetShowCalcMbrs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWCALCMBRS$88);
        }
    }
    
    @Override
    public boolean getVisualTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VISUALTOTALS$90);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.VISUALTOTALS$90);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetVisualTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VISUALTOTALS$90);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.VISUALTOTALS$90);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVisualTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VISUALTOTALS$90) != null;
        }
    }
    
    @Override
    public void setVisualTotals(final boolean visualTotals) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VISUALTOTALS$90);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.VISUALTOTALS$90);
            }
            target.setBooleanValue(visualTotals);
        }
    }
    
    @Override
    public void xsetVisualTotals(final XmlBoolean visualTotals) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.VISUALTOTALS$90);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.VISUALTOTALS$90);
            }
            target.set(visualTotals);
        }
    }
    
    @Override
    public void unsetVisualTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.VISUALTOTALS$90);
        }
    }
    
    @Override
    public boolean getShowMultipleLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowMultipleLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowMultipleLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92) != null;
        }
    }
    
    @Override
    public void setShowMultipleLabel(final boolean showMultipleLabel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92);
            }
            target.setBooleanValue(showMultipleLabel);
        }
    }
    
    @Override
    public void xsetShowMultipleLabel(final XmlBoolean showMultipleLabel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92);
            }
            target.set(showMultipleLabel);
        }
    }
    
    @Override
    public void unsetShowMultipleLabel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWMULTIPLELABEL$92);
        }
    }
    
    @Override
    public boolean getShowDataDropDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowDataDropDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowDataDropDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94) != null;
        }
    }
    
    @Override
    public void setShowDataDropDown(final boolean showDataDropDown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94);
            }
            target.setBooleanValue(showDataDropDown);
        }
    }
    
    @Override
    public void xsetShowDataDropDown(final XmlBoolean showDataDropDown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94);
            }
            target.set(showDataDropDown);
        }
    }
    
    @Override
    public void unsetShowDataDropDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWDATADROPDOWN$94);
        }
    }
    
    @Override
    public boolean getShowDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDRILL$96);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWDRILL$96);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDRILL$96);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWDRILL$96);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDRILL$96) != null;
        }
    }
    
    @Override
    public void setShowDrill(final boolean showDrill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDRILL$96);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWDRILL$96);
            }
            target.setBooleanValue(showDrill);
        }
    }
    
    @Override
    public void xsetShowDrill(final XmlBoolean showDrill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDRILL$96);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWDRILL$96);
            }
            target.set(showDrill);
        }
    }
    
    @Override
    public void unsetShowDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWDRILL$96);
        }
    }
    
    @Override
    public boolean getPrintDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRINTDRILL$98);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PRINTDRILL$98);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPrintDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRINTDRILL$98);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PRINTDRILL$98);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrintDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRINTDRILL$98) != null;
        }
    }
    
    @Override
    public void setPrintDrill(final boolean printDrill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRINTDRILL$98);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PRINTDRILL$98);
            }
            target.setBooleanValue(printDrill);
        }
    }
    
    @Override
    public void xsetPrintDrill(final XmlBoolean printDrill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRINTDRILL$98);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PRINTDRILL$98);
            }
            target.set(printDrill);
        }
    }
    
    @Override
    public void unsetPrintDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.PRINTDRILL$98);
        }
    }
    
    @Override
    public boolean getShowMemberPropertyTips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowMemberPropertyTips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowMemberPropertyTips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100) != null;
        }
    }
    
    @Override
    public void setShowMemberPropertyTips(final boolean showMemberPropertyTips) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100);
            }
            target.setBooleanValue(showMemberPropertyTips);
        }
    }
    
    @Override
    public void xsetShowMemberPropertyTips(final XmlBoolean showMemberPropertyTips) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100);
            }
            target.set(showMemberPropertyTips);
        }
    }
    
    @Override
    public void unsetShowMemberPropertyTips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWMEMBERPROPERTYTIPS$100);
        }
    }
    
    @Override
    public boolean getShowDataTips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATATIPS$102);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWDATATIPS$102);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowDataTips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATATIPS$102);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWDATATIPS$102);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowDataTips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATATIPS$102) != null;
        }
    }
    
    @Override
    public void setShowDataTips(final boolean showDataTips) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATATIPS$102);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWDATATIPS$102);
            }
            target.setBooleanValue(showDataTips);
        }
    }
    
    @Override
    public void xsetShowDataTips(final XmlBoolean showDataTips) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDATATIPS$102);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWDATATIPS$102);
            }
            target.set(showDataTips);
        }
    }
    
    @Override
    public void unsetShowDataTips() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWDATATIPS$102);
        }
    }
    
    @Override
    public boolean getEnableWizard() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEWIZARD$104);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ENABLEWIZARD$104);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEnableWizard() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEWIZARD$104);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ENABLEWIZARD$104);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEnableWizard() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEWIZARD$104) != null;
        }
    }
    
    @Override
    public void setEnableWizard(final boolean enableWizard) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEWIZARD$104);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ENABLEWIZARD$104);
            }
            target.setBooleanValue(enableWizard);
        }
    }
    
    @Override
    public void xsetEnableWizard(final XmlBoolean enableWizard) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEWIZARD$104);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ENABLEWIZARD$104);
            }
            target.set(enableWizard);
        }
    }
    
    @Override
    public void unsetEnableWizard() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.ENABLEWIZARD$104);
        }
    }
    
    @Override
    public boolean getEnableDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEDRILL$106);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ENABLEDRILL$106);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEnableDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEDRILL$106);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ENABLEDRILL$106);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEnableDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEDRILL$106) != null;
        }
    }
    
    @Override
    public void setEnableDrill(final boolean enableDrill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEDRILL$106);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ENABLEDRILL$106);
            }
            target.setBooleanValue(enableDrill);
        }
    }
    
    @Override
    public void xsetEnableDrill(final XmlBoolean enableDrill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEDRILL$106);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ENABLEDRILL$106);
            }
            target.set(enableDrill);
        }
    }
    
    @Override
    public void unsetEnableDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.ENABLEDRILL$106);
        }
    }
    
    @Override
    public boolean getEnableFieldProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEnableFieldProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEnableFieldProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108) != null;
        }
    }
    
    @Override
    public void setEnableFieldProperties(final boolean enableFieldProperties) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108);
            }
            target.setBooleanValue(enableFieldProperties);
        }
    }
    
    @Override
    public void xsetEnableFieldProperties(final XmlBoolean enableFieldProperties) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108);
            }
            target.set(enableFieldProperties);
        }
    }
    
    @Override
    public void unsetEnableFieldProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.ENABLEFIELDPROPERTIES$108);
        }
    }
    
    @Override
    public boolean getPreserveFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPreserveFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPreserveFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110) != null;
        }
    }
    
    @Override
    public void setPreserveFormatting(final boolean preserveFormatting) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110);
            }
            target.setBooleanValue(preserveFormatting);
        }
    }
    
    @Override
    public void xsetPreserveFormatting(final XmlBoolean preserveFormatting) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110);
            }
            target.set(preserveFormatting);
        }
    }
    
    @Override
    public void unsetPreserveFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.PRESERVEFORMATTING$110);
        }
    }
    
    @Override
    public boolean getUseAutoFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUseAutoFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUseAutoFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112) != null;
        }
    }
    
    @Override
    public void setUseAutoFormatting(final boolean useAutoFormatting) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112);
            }
            target.setBooleanValue(useAutoFormatting);
        }
    }
    
    @Override
    public void xsetUseAutoFormatting(final XmlBoolean useAutoFormatting) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112);
            }
            target.set(useAutoFormatting);
        }
    }
    
    @Override
    public void unsetUseAutoFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.USEAUTOFORMATTING$112);
        }
    }
    
    @Override
    public long getPageWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEWRAP$114);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PAGEWRAP$114);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetPageWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEWRAP$114);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PAGEWRAP$114);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEWRAP$114) != null;
        }
    }
    
    @Override
    public void setPageWrap(final long pageWrap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEWRAP$114);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PAGEWRAP$114);
            }
            target.setLongValue(pageWrap);
        }
    }
    
    @Override
    public void xsetPageWrap(final XmlUnsignedInt pageWrap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEWRAP$114);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PAGEWRAP$114);
            }
            target.set(pageWrap);
        }
    }
    
    @Override
    public void unsetPageWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.PAGEWRAP$114);
        }
    }
    
    @Override
    public boolean getPageOverThenDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPageOverThenDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageOverThenDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116) != null;
        }
    }
    
    @Override
    public void setPageOverThenDown(final boolean pageOverThenDown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116);
            }
            target.setBooleanValue(pageOverThenDown);
        }
    }
    
    @Override
    public void xsetPageOverThenDown(final XmlBoolean pageOverThenDown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116);
            }
            target.set(pageOverThenDown);
        }
    }
    
    @Override
    public void unsetPageOverThenDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.PAGEOVERTHENDOWN$116);
        }
    }
    
    @Override
    public boolean getSubtotalHiddenItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSubtotalHiddenItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSubtotalHiddenItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118) != null;
        }
    }
    
    @Override
    public void setSubtotalHiddenItems(final boolean subtotalHiddenItems) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118);
            }
            target.setBooleanValue(subtotalHiddenItems);
        }
    }
    
    @Override
    public void xsetSubtotalHiddenItems(final XmlBoolean subtotalHiddenItems) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118);
            }
            target.set(subtotalHiddenItems);
        }
    }
    
    @Override
    public void unsetSubtotalHiddenItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SUBTOTALHIDDENITEMS$118);
        }
    }
    
    @Override
    public boolean getRowGrandTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRowGrandTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRowGrandTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120) != null;
        }
    }
    
    @Override
    public void setRowGrandTotals(final boolean rowGrandTotals) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120);
            }
            target.setBooleanValue(rowGrandTotals);
        }
    }
    
    @Override
    public void xsetRowGrandTotals(final XmlBoolean rowGrandTotals) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120);
            }
            target.set(rowGrandTotals);
        }
    }
    
    @Override
    public void unsetRowGrandTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.ROWGRANDTOTALS$120);
        }
    }
    
    @Override
    public boolean getColGrandTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetColGrandTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColGrandTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122) != null;
        }
    }
    
    @Override
    public void setColGrandTotals(final boolean colGrandTotals) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122);
            }
            target.setBooleanValue(colGrandTotals);
        }
    }
    
    @Override
    public void xsetColGrandTotals(final XmlBoolean colGrandTotals) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122);
            }
            target.set(colGrandTotals);
        }
    }
    
    @Override
    public void unsetColGrandTotals() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.COLGRANDTOTALS$122);
        }
    }
    
    @Override
    public boolean getFieldPrintTitles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFieldPrintTitles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFieldPrintTitles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124) != null;
        }
    }
    
    @Override
    public void setFieldPrintTitles(final boolean fieldPrintTitles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124);
            }
            target.setBooleanValue(fieldPrintTitles);
        }
    }
    
    @Override
    public void xsetFieldPrintTitles(final XmlBoolean fieldPrintTitles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124);
            }
            target.set(fieldPrintTitles);
        }
    }
    
    @Override
    public void unsetFieldPrintTitles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.FIELDPRINTTITLES$124);
        }
    }
    
    @Override
    public boolean getItemPrintTitles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetItemPrintTitles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetItemPrintTitles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126) != null;
        }
    }
    
    @Override
    public void setItemPrintTitles(final boolean itemPrintTitles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126);
            }
            target.setBooleanValue(itemPrintTitles);
        }
    }
    
    @Override
    public void xsetItemPrintTitles(final XmlBoolean itemPrintTitles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126);
            }
            target.set(itemPrintTitles);
        }
    }
    
    @Override
    public void unsetItemPrintTitles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.ITEMPRINTTITLES$126);
        }
    }
    
    @Override
    public boolean getMergeItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MERGEITEM$128);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.MERGEITEM$128);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMergeItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MERGEITEM$128);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.MERGEITEM$128);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMergeItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MERGEITEM$128) != null;
        }
    }
    
    @Override
    public void setMergeItem(final boolean mergeItem) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MERGEITEM$128);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MERGEITEM$128);
            }
            target.setBooleanValue(mergeItem);
        }
    }
    
    @Override
    public void xsetMergeItem(final XmlBoolean mergeItem) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MERGEITEM$128);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MERGEITEM$128);
            }
            target.set(mergeItem);
        }
    }
    
    @Override
    public void unsetMergeItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.MERGEITEM$128);
        }
    }
    
    @Override
    public boolean getShowDropZones() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDROPZONES$130);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWDROPZONES$130);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowDropZones() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDROPZONES$130);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWDROPZONES$130);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowDropZones() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDROPZONES$130) != null;
        }
    }
    
    @Override
    public void setShowDropZones(final boolean showDropZones) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDROPZONES$130);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWDROPZONES$130);
            }
            target.setBooleanValue(showDropZones);
        }
    }
    
    @Override
    public void xsetShowDropZones(final XmlBoolean showDropZones) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWDROPZONES$130);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWDROPZONES$130);
            }
            target.set(showDropZones);
        }
    }
    
    @Override
    public void unsetShowDropZones() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWDROPZONES$130);
        }
    }
    
    @Override
    public short getCreatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CREATEDVERSION$132);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.CREATEDVERSION$132);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetCreatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CREATEDVERSION$132);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTPivotTableDefinitionImpl.CREATEDVERSION$132);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCreatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CREATEDVERSION$132) != null;
        }
    }
    
    @Override
    public void setCreatedVersion(final short createdVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CREATEDVERSION$132);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.CREATEDVERSION$132);
            }
            target.setShortValue(createdVersion);
        }
    }
    
    @Override
    public void xsetCreatedVersion(final XmlUnsignedByte createdVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CREATEDVERSION$132);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.CREATEDVERSION$132);
            }
            target.set(createdVersion);
        }
    }
    
    @Override
    public void unsetCreatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.CREATEDVERSION$132);
        }
    }
    
    @Override
    public long getIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.INDENT$134);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.INDENT$134);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.INDENT$134);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPivotTableDefinitionImpl.INDENT$134);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.INDENT$134) != null;
        }
    }
    
    @Override
    public void setIndent(final long indent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.INDENT$134);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.INDENT$134);
            }
            target.setLongValue(indent);
        }
    }
    
    @Override
    public void xsetIndent(final XmlUnsignedInt indent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.INDENT$134);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.INDENT$134);
            }
            target.set(indent);
        }
    }
    
    @Override
    public void unsetIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.INDENT$134);
        }
    }
    
    @Override
    public boolean getShowEmptyRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowEmptyRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowEmptyRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136) != null;
        }
    }
    
    @Override
    public void setShowEmptyRow(final boolean showEmptyRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136);
            }
            target.setBooleanValue(showEmptyRow);
        }
    }
    
    @Override
    public void xsetShowEmptyRow(final XmlBoolean showEmptyRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136);
            }
            target.set(showEmptyRow);
        }
    }
    
    @Override
    public void unsetShowEmptyRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWEMPTYROW$136);
        }
    }
    
    @Override
    public boolean getShowEmptyCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowEmptyCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowEmptyCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138) != null;
        }
    }
    
    @Override
    public void setShowEmptyCol(final boolean showEmptyCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138);
            }
            target.setBooleanValue(showEmptyCol);
        }
    }
    
    @Override
    public void xsetShowEmptyCol(final XmlBoolean showEmptyCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138);
            }
            target.set(showEmptyCol);
        }
    }
    
    @Override
    public void unsetShowEmptyCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWEMPTYCOL$138);
        }
    }
    
    @Override
    public boolean getShowHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWHEADERS$140);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWHEADERS$140);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWHEADERS$140);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.SHOWHEADERS$140);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWHEADERS$140) != null;
        }
    }
    
    @Override
    public void setShowHeaders(final boolean showHeaders) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWHEADERS$140);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWHEADERS$140);
            }
            target.setBooleanValue(showHeaders);
        }
    }
    
    @Override
    public void xsetShowHeaders(final XmlBoolean showHeaders) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.SHOWHEADERS$140);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.SHOWHEADERS$140);
            }
            target.set(showHeaders);
        }
    }
    
    @Override
    public void unsetShowHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.SHOWHEADERS$140);
        }
    }
    
    @Override
    public boolean getCompact() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACT$142);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.COMPACT$142);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCompact() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACT$142);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.COMPACT$142);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCompact() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACT$142) != null;
        }
    }
    
    @Override
    public void setCompact(final boolean compact) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACT$142);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.COMPACT$142);
            }
            target.setBooleanValue(compact);
        }
    }
    
    @Override
    public void xsetCompact(final XmlBoolean compact) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACT$142);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.COMPACT$142);
            }
            target.set(compact);
        }
    }
    
    @Override
    public void unsetCompact() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.COMPACT$142);
        }
    }
    
    @Override
    public boolean getOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINE$144);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.OUTLINE$144);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINE$144);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.OUTLINE$144);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINE$144) != null;
        }
    }
    
    @Override
    public void setOutline(final boolean outline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINE$144);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.OUTLINE$144);
            }
            target.setBooleanValue(outline);
        }
    }
    
    @Override
    public void xsetOutline(final XmlBoolean outline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINE$144);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.OUTLINE$144);
            }
            target.set(outline);
        }
    }
    
    @Override
    public void unsetOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.OUTLINE$144);
        }
    }
    
    @Override
    public boolean getOutlineData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINEDATA$146);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.OUTLINEDATA$146);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetOutlineData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINEDATA$146);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.OUTLINEDATA$146);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutlineData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINEDATA$146) != null;
        }
    }
    
    @Override
    public void setOutlineData(final boolean outlineData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINEDATA$146);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.OUTLINEDATA$146);
            }
            target.setBooleanValue(outlineData);
        }
    }
    
    @Override
    public void xsetOutlineData(final XmlBoolean outlineData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.OUTLINEDATA$146);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.OUTLINEDATA$146);
            }
            target.set(outlineData);
        }
    }
    
    @Override
    public void unsetOutlineData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.OUTLINEDATA$146);
        }
    }
    
    @Override
    public boolean getCompactData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACTDATA$148);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.COMPACTDATA$148);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCompactData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACTDATA$148);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.COMPACTDATA$148);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCompactData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACTDATA$148) != null;
        }
    }
    
    @Override
    public void setCompactData(final boolean compactData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACTDATA$148);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.COMPACTDATA$148);
            }
            target.setBooleanValue(compactData);
        }
    }
    
    @Override
    public void xsetCompactData(final XmlBoolean compactData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COMPACTDATA$148);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.COMPACTDATA$148);
            }
            target.set(compactData);
        }
    }
    
    @Override
    public void unsetCompactData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.COMPACTDATA$148);
        }
    }
    
    @Override
    public boolean getPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PUBLISHED$150);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PUBLISHED$150);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PUBLISHED$150);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.PUBLISHED$150);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PUBLISHED$150) != null;
        }
    }
    
    @Override
    public void setPublished(final boolean published) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PUBLISHED$150);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PUBLISHED$150);
            }
            target.setBooleanValue(published);
        }
    }
    
    @Override
    public void xsetPublished(final XmlBoolean published) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.PUBLISHED$150);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.PUBLISHED$150);
            }
            target.set(published);
        }
    }
    
    @Override
    public void unsetPublished() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.PUBLISHED$150);
        }
    }
    
    @Override
    public boolean getGridDropZones() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRIDDROPZONES$152);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.GRIDDROPZONES$152);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetGridDropZones() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRIDDROPZONES$152);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.GRIDDROPZONES$152);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGridDropZones() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRIDDROPZONES$152) != null;
        }
    }
    
    @Override
    public void setGridDropZones(final boolean gridDropZones) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRIDDROPZONES$152);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.GRIDDROPZONES$152);
            }
            target.setBooleanValue(gridDropZones);
        }
    }
    
    @Override
    public void xsetGridDropZones(final XmlBoolean gridDropZones) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.GRIDDROPZONES$152);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.GRIDDROPZONES$152);
            }
            target.set(gridDropZones);
        }
    }
    
    @Override
    public void unsetGridDropZones() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.GRIDDROPZONES$152);
        }
    }
    
    @Override
    public boolean getImmersive() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.IMMERSIVE$154);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.IMMERSIVE$154);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetImmersive() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.IMMERSIVE$154);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.IMMERSIVE$154);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetImmersive() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.IMMERSIVE$154) != null;
        }
    }
    
    @Override
    public void setImmersive(final boolean immersive) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.IMMERSIVE$154);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.IMMERSIVE$154);
            }
            target.setBooleanValue(immersive);
        }
    }
    
    @Override
    public void xsetImmersive(final XmlBoolean immersive) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.IMMERSIVE$154);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.IMMERSIVE$154);
            }
            target.set(immersive);
        }
    }
    
    @Override
    public void unsetImmersive() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.IMMERSIVE$154);
        }
    }
    
    @Override
    public boolean getMultipleFieldFilters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMultipleFieldFilters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMultipleFieldFilters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156) != null;
        }
    }
    
    @Override
    public void setMultipleFieldFilters(final boolean multipleFieldFilters) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156);
            }
            target.setBooleanValue(multipleFieldFilters);
        }
    }
    
    @Override
    public void xsetMultipleFieldFilters(final XmlBoolean multipleFieldFilters) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156);
            }
            target.set(multipleFieldFilters);
        }
    }
    
    @Override
    public void unsetMultipleFieldFilters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.MULTIPLEFIELDFILTERS$156);
        }
    }
    
    @Override
    public long getChartFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CHARTFORMAT$158);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.CHARTFORMAT$158);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetChartFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CHARTFORMAT$158);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPivotTableDefinitionImpl.CHARTFORMAT$158);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetChartFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CHARTFORMAT$158) != null;
        }
    }
    
    @Override
    public void setChartFormat(final long chartFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CHARTFORMAT$158);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.CHARTFORMAT$158);
            }
            target.setLongValue(chartFormat);
        }
    }
    
    @Override
    public void xsetChartFormat(final XmlUnsignedInt chartFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CHARTFORMAT$158);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.CHARTFORMAT$158);
            }
            target.set(chartFormat);
        }
    }
    
    @Override
    public void unsetChartFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.CHARTFORMAT$158);
        }
    }
    
    @Override
    public String getRowHeaderCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWHEADERCAPTION$160);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetRowHeaderCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWHEADERCAPTION$160);
            return target;
        }
    }
    
    @Override
    public boolean isSetRowHeaderCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWHEADERCAPTION$160) != null;
        }
    }
    
    @Override
    public void setRowHeaderCaption(final String rowHeaderCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWHEADERCAPTION$160);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ROWHEADERCAPTION$160);
            }
            target.setStringValue(rowHeaderCaption);
        }
    }
    
    @Override
    public void xsetRowHeaderCaption(final STXstring rowHeaderCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.ROWHEADERCAPTION$160);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.ROWHEADERCAPTION$160);
            }
            target.set(rowHeaderCaption);
        }
    }
    
    @Override
    public void unsetRowHeaderCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.ROWHEADERCAPTION$160);
        }
    }
    
    @Override
    public String getColHeaderCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLHEADERCAPTION$162);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetColHeaderCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLHEADERCAPTION$162);
            return target;
        }
    }
    
    @Override
    public boolean isSetColHeaderCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLHEADERCAPTION$162) != null;
        }
    }
    
    @Override
    public void setColHeaderCaption(final String colHeaderCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLHEADERCAPTION$162);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.COLHEADERCAPTION$162);
            }
            target.setStringValue(colHeaderCaption);
        }
    }
    
    @Override
    public void xsetColHeaderCaption(final STXstring colHeaderCaption) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.COLHEADERCAPTION$162);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.COLHEADERCAPTION$162);
            }
            target.set(colHeaderCaption);
        }
    }
    
    @Override
    public void unsetColHeaderCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.COLHEADERCAPTION$162);
        }
    }
    
    @Override
    public boolean getFieldListSortAscending() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFieldListSortAscending() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFieldListSortAscending() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164) != null;
        }
    }
    
    @Override
    public void setFieldListSortAscending(final boolean fieldListSortAscending) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164);
            }
            target.setBooleanValue(fieldListSortAscending);
        }
    }
    
    @Override
    public void xsetFieldListSortAscending(final XmlBoolean fieldListSortAscending) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164);
            }
            target.set(fieldListSortAscending);
        }
    }
    
    @Override
    public void unsetFieldListSortAscending() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.FIELDLISTSORTASCENDING$164);
        }
    }
    
    @Override
    public boolean getMdxSubqueries() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMdxSubqueries() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMdxSubqueries() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166) != null;
        }
    }
    
    @Override
    public void setMdxSubqueries(final boolean mdxSubqueries) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166);
            }
            target.setBooleanValue(mdxSubqueries);
        }
    }
    
    @Override
    public void xsetMdxSubqueries(final XmlBoolean mdxSubqueries) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166);
            }
            target.set(mdxSubqueries);
        }
    }
    
    @Override
    public void unsetMdxSubqueries() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.MDXSUBQUERIES$166);
        }
    }
    
    @Override
    public boolean getCustomListSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCustomListSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomListSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168) != null;
        }
    }
    
    @Override
    public void setCustomListSort(final boolean customListSort) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168);
            }
            target.setBooleanValue(customListSort);
        }
    }
    
    @Override
    public void xsetCustomListSort(final XmlBoolean customListSort) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168);
            }
            target.set(customListSort);
        }
    }
    
    @Override
    public void unsetCustomListSort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotTableDefinitionImpl.CUSTOMLISTSORT$168);
        }
    }
    
    static {
        LOCATION$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "location");
        PIVOTFIELDS$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pivotFields");
        ROWFIELDS$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "rowFields");
        ROWITEMS$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "rowItems");
        COLFIELDS$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "colFields");
        COLITEMS$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "colItems");
        PAGEFIELDS$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pageFields");
        DATAFIELDS$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dataFields");
        FORMATS$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "formats");
        CONDITIONALFORMATS$18 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "conditionalFormats");
        CHARTFORMATS$20 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "chartFormats");
        PIVOTHIERARCHIES$22 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pivotHierarchies");
        PIVOTTABLESTYLEINFO$24 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pivotTableStyleInfo");
        FILTERS$26 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "filters");
        ROWHIERARCHIESUSAGE$28 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "rowHierarchiesUsage");
        COLHIERARCHIESUSAGE$30 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "colHierarchiesUsage");
        EXTLST$32 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        NAME$34 = new QName("", "name");
        CACHEID$36 = new QName("", "cacheId");
        DATAONROWS$38 = new QName("", "dataOnRows");
        DATAPOSITION$40 = new QName("", "dataPosition");
        AUTOFORMATID$42 = new QName("", "autoFormatId");
        APPLYNUMBERFORMATS$44 = new QName("", "applyNumberFormats");
        APPLYBORDERFORMATS$46 = new QName("", "applyBorderFormats");
        APPLYFONTFORMATS$48 = new QName("", "applyFontFormats");
        APPLYPATTERNFORMATS$50 = new QName("", "applyPatternFormats");
        APPLYALIGNMENTFORMATS$52 = new QName("", "applyAlignmentFormats");
        APPLYWIDTHHEIGHTFORMATS$54 = new QName("", "applyWidthHeightFormats");
        DATACAPTION$56 = new QName("", "dataCaption");
        GRANDTOTALCAPTION$58 = new QName("", "grandTotalCaption");
        ERRORCAPTION$60 = new QName("", "errorCaption");
        SHOWERROR$62 = new QName("", "showError");
        MISSINGCAPTION$64 = new QName("", "missingCaption");
        SHOWMISSING$66 = new QName("", "showMissing");
        PAGESTYLE$68 = new QName("", "pageStyle");
        PIVOTTABLESTYLE$70 = new QName("", "pivotTableStyle");
        VACATEDSTYLE$72 = new QName("", "vacatedStyle");
        TAG$74 = new QName("", "tag");
        UPDATEDVERSION$76 = new QName("", "updatedVersion");
        MINREFRESHABLEVERSION$78 = new QName("", "minRefreshableVersion");
        ASTERISKTOTALS$80 = new QName("", "asteriskTotals");
        SHOWITEMS$82 = new QName("", "showItems");
        EDITDATA$84 = new QName("", "editData");
        DISABLEFIELDLIST$86 = new QName("", "disableFieldList");
        SHOWCALCMBRS$88 = new QName("", "showCalcMbrs");
        VISUALTOTALS$90 = new QName("", "visualTotals");
        SHOWMULTIPLELABEL$92 = new QName("", "showMultipleLabel");
        SHOWDATADROPDOWN$94 = new QName("", "showDataDropDown");
        SHOWDRILL$96 = new QName("", "showDrill");
        PRINTDRILL$98 = new QName("", "printDrill");
        SHOWMEMBERPROPERTYTIPS$100 = new QName("", "showMemberPropertyTips");
        SHOWDATATIPS$102 = new QName("", "showDataTips");
        ENABLEWIZARD$104 = new QName("", "enableWizard");
        ENABLEDRILL$106 = new QName("", "enableDrill");
        ENABLEFIELDPROPERTIES$108 = new QName("", "enableFieldProperties");
        PRESERVEFORMATTING$110 = new QName("", "preserveFormatting");
        USEAUTOFORMATTING$112 = new QName("", "useAutoFormatting");
        PAGEWRAP$114 = new QName("", "pageWrap");
        PAGEOVERTHENDOWN$116 = new QName("", "pageOverThenDown");
        SUBTOTALHIDDENITEMS$118 = new QName("", "subtotalHiddenItems");
        ROWGRANDTOTALS$120 = new QName("", "rowGrandTotals");
        COLGRANDTOTALS$122 = new QName("", "colGrandTotals");
        FIELDPRINTTITLES$124 = new QName("", "fieldPrintTitles");
        ITEMPRINTTITLES$126 = new QName("", "itemPrintTitles");
        MERGEITEM$128 = new QName("", "mergeItem");
        SHOWDROPZONES$130 = new QName("", "showDropZones");
        CREATEDVERSION$132 = new QName("", "createdVersion");
        INDENT$134 = new QName("", "indent");
        SHOWEMPTYROW$136 = new QName("", "showEmptyRow");
        SHOWEMPTYCOL$138 = new QName("", "showEmptyCol");
        SHOWHEADERS$140 = new QName("", "showHeaders");
        COMPACT$142 = new QName("", "compact");
        OUTLINE$144 = new QName("", "outline");
        OUTLINEDATA$146 = new QName("", "outlineData");
        COMPACTDATA$148 = new QName("", "compactData");
        PUBLISHED$150 = new QName("", "published");
        GRIDDROPZONES$152 = new QName("", "gridDropZones");
        IMMERSIVE$154 = new QName("", "immersive");
        MULTIPLEFIELDFILTERS$156 = new QName("", "multipleFieldFilters");
        CHARTFORMAT$158 = new QName("", "chartFormat");
        ROWHEADERCAPTION$160 = new QName("", "rowHeaderCaption");
        COLHEADERCAPTION$162 = new QName("", "colHeaderCaption");
        FIELDLISTSORTASCENDING$164 = new QName("", "fieldListSortAscending");
        MDXSUBQUERIES$166 = new QName("", "mdxSubqueries");
        CUSTOMLISTSORT$168 = new QName("", "customListSort");
    }
}
