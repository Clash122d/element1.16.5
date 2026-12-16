// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableParts;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWebPublishItems;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTControls;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOleObjects;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetBackgroundPicture;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDrawingHF;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTLegacyDrawing;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDrawing;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSmartTags;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIgnoredErrors;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellWatches;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCustomProperties;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageBreak;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHeaderFooter;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageSetup;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageMargins;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPrintOptions;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHyperlinks;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataValidations;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTConditionalFormatting;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPhoneticPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMergeCells;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCustomSheetViews;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataConsolidate;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSortState;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTAutoFilter;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTScenarios;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTProtectedRanges;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetProtection;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetCalcPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetData;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCols;
import java.util.List;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetFormatPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetViews;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetDimension;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTWorksheetImpl extends XmlComplexContentImpl implements CTWorksheet
{
    private static final long serialVersionUID = 1L;
    private static final QName SHEETPR$0;
    private static final QName DIMENSION$2;
    private static final QName SHEETVIEWS$4;
    private static final QName SHEETFORMATPR$6;
    private static final QName COLS$8;
    private static final QName SHEETDATA$10;
    private static final QName SHEETCALCPR$12;
    private static final QName SHEETPROTECTION$14;
    private static final QName PROTECTEDRANGES$16;
    private static final QName SCENARIOS$18;
    private static final QName AUTOFILTER$20;
    private static final QName SORTSTATE$22;
    private static final QName DATACONSOLIDATE$24;
    private static final QName CUSTOMSHEETVIEWS$26;
    private static final QName MERGECELLS$28;
    private static final QName PHONETICPR$30;
    private static final QName CONDITIONALFORMATTING$32;
    private static final QName DATAVALIDATIONS$34;
    private static final QName HYPERLINKS$36;
    private static final QName PRINTOPTIONS$38;
    private static final QName PAGEMARGINS$40;
    private static final QName PAGESETUP$42;
    private static final QName HEADERFOOTER$44;
    private static final QName ROWBREAKS$46;
    private static final QName COLBREAKS$48;
    private static final QName CUSTOMPROPERTIES$50;
    private static final QName CELLWATCHES$52;
    private static final QName IGNOREDERRORS$54;
    private static final QName SMARTTAGS$56;
    private static final QName DRAWING$58;
    private static final QName LEGACYDRAWING$60;
    private static final QName LEGACYDRAWINGHF$62;
    private static final QName DRAWINGHF$64;
    private static final QName PICTURE$66;
    private static final QName OLEOBJECTS$68;
    private static final QName CONTROLS$70;
    private static final QName WEBPUBLISHITEMS$72;
    private static final QName TABLEPARTS$74;
    private static final QName EXTLST$76;
    
    public CTWorksheetImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSheetPr getSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetPr target = null;
            target = (CTSheetPr)this.get_store().find_element_user(CTWorksheetImpl.SHEETPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.SHEETPR$0) != 0;
        }
    }
    
    @Override
    public void setSheetPr(final CTSheetPr sheetPr) {
        this.generatedSetterHelperImpl(sheetPr, CTWorksheetImpl.SHEETPR$0, 0, (short)1);
    }
    
    @Override
    public CTSheetPr addNewSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetPr target = null;
            target = (CTSheetPr)this.get_store().add_element_user(CTWorksheetImpl.SHEETPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.SHEETPR$0, 0);
        }
    }
    
    @Override
    public CTSheetDimension getDimension() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetDimension target = null;
            target = (CTSheetDimension)this.get_store().find_element_user(CTWorksheetImpl.DIMENSION$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDimension() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.DIMENSION$2) != 0;
        }
    }
    
    @Override
    public void setDimension(final CTSheetDimension dimension) {
        this.generatedSetterHelperImpl(dimension, CTWorksheetImpl.DIMENSION$2, 0, (short)1);
    }
    
    @Override
    public CTSheetDimension addNewDimension() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetDimension target = null;
            target = (CTSheetDimension)this.get_store().add_element_user(CTWorksheetImpl.DIMENSION$2);
            return target;
        }
    }
    
    @Override
    public void unsetDimension() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.DIMENSION$2, 0);
        }
    }
    
    @Override
    public CTSheetViews getSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetViews target = null;
            target = (CTSheetViews)this.get_store().find_element_user(CTWorksheetImpl.SHEETVIEWS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.SHEETVIEWS$4) != 0;
        }
    }
    
    @Override
    public void setSheetViews(final CTSheetViews sheetViews) {
        this.generatedSetterHelperImpl(sheetViews, CTWorksheetImpl.SHEETVIEWS$4, 0, (short)1);
    }
    
    @Override
    public CTSheetViews addNewSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetViews target = null;
            target = (CTSheetViews)this.get_store().add_element_user(CTWorksheetImpl.SHEETVIEWS$4);
            return target;
        }
    }
    
    @Override
    public void unsetSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.SHEETVIEWS$4, 0);
        }
    }
    
    @Override
    public CTSheetFormatPr getSheetFormatPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetFormatPr target = null;
            target = (CTSheetFormatPr)this.get_store().find_element_user(CTWorksheetImpl.SHEETFORMATPR$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSheetFormatPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.SHEETFORMATPR$6) != 0;
        }
    }
    
    @Override
    public void setSheetFormatPr(final CTSheetFormatPr sheetFormatPr) {
        this.generatedSetterHelperImpl(sheetFormatPr, CTWorksheetImpl.SHEETFORMATPR$6, 0, (short)1);
    }
    
    @Override
    public CTSheetFormatPr addNewSheetFormatPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetFormatPr target = null;
            target = (CTSheetFormatPr)this.get_store().add_element_user(CTWorksheetImpl.SHEETFORMATPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSheetFormatPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.SHEETFORMATPR$6, 0);
        }
    }
    
    @Override
    public List<CTCols> getColsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColsList extends AbstractList<CTCols>
            {
                @Override
                public CTCols get(final int i) {
                    return CTWorksheetImpl.this.getColsArray(i);
                }
                
                @Override
                public CTCols set(final int i, final CTCols o) {
                    final CTCols old = CTWorksheetImpl.this.getColsArray(i);
                    CTWorksheetImpl.this.setColsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCols o) {
                    CTWorksheetImpl.this.insertNewCols(i).set(o);
                }
                
                @Override
                public CTCols remove(final int i) {
                    final CTCols old = CTWorksheetImpl.this.getColsArray(i);
                    CTWorksheetImpl.this.removeCols(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTWorksheetImpl.this.sizeOfColsArray();
                }
            }
            return new ColsList();
        }
    }
    
    @Override
    public CTCols[] getColsArray() {
        return this.getXmlObjectArray(CTWorksheetImpl.COLS$8, new CTCols[0]);
    }
    
    @Override
    public CTCols getColsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCols target = null;
            target = (CTCols)this.get_store().find_element_user(CTWorksheetImpl.COLS$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfColsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.COLS$8);
        }
    }
    
    @Override
    public void setColsArray(final CTCols[] colsArray) {
        this.check_orphaned();
        this.arraySetterHelper(colsArray, CTWorksheetImpl.COLS$8);
    }
    
    @Override
    public void setColsArray(final int i, final CTCols cols) {
        this.generatedSetterHelperImpl(cols, CTWorksheetImpl.COLS$8, i, (short)2);
    }
    
    @Override
    public CTCols insertNewCols(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCols target = null;
            target = (CTCols)this.get_store().insert_element_user(CTWorksheetImpl.COLS$8, i);
            return target;
        }
    }
    
    @Override
    public CTCols addNewCols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCols target = null;
            target = (CTCols)this.get_store().add_element_user(CTWorksheetImpl.COLS$8);
            return target;
        }
    }
    
    @Override
    public void removeCols(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.COLS$8, i);
        }
    }
    
    @Override
    public CTSheetData getSheetData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetData target = null;
            target = (CTSheetData)this.get_store().find_element_user(CTWorksheetImpl.SHEETDATA$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSheetData(final CTSheetData sheetData) {
        this.generatedSetterHelperImpl(sheetData, CTWorksheetImpl.SHEETDATA$10, 0, (short)1);
    }
    
    @Override
    public CTSheetData addNewSheetData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetData target = null;
            target = (CTSheetData)this.get_store().add_element_user(CTWorksheetImpl.SHEETDATA$10);
            return target;
        }
    }
    
    @Override
    public CTSheetCalcPr getSheetCalcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetCalcPr target = null;
            target = (CTSheetCalcPr)this.get_store().find_element_user(CTWorksheetImpl.SHEETCALCPR$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSheetCalcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.SHEETCALCPR$12) != 0;
        }
    }
    
    @Override
    public void setSheetCalcPr(final CTSheetCalcPr sheetCalcPr) {
        this.generatedSetterHelperImpl(sheetCalcPr, CTWorksheetImpl.SHEETCALCPR$12, 0, (short)1);
    }
    
    @Override
    public CTSheetCalcPr addNewSheetCalcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetCalcPr target = null;
            target = (CTSheetCalcPr)this.get_store().add_element_user(CTWorksheetImpl.SHEETCALCPR$12);
            return target;
        }
    }
    
    @Override
    public void unsetSheetCalcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.SHEETCALCPR$12, 0);
        }
    }
    
    @Override
    public CTSheetProtection getSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetProtection target = null;
            target = (CTSheetProtection)this.get_store().find_element_user(CTWorksheetImpl.SHEETPROTECTION$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.SHEETPROTECTION$14) != 0;
        }
    }
    
    @Override
    public void setSheetProtection(final CTSheetProtection sheetProtection) {
        this.generatedSetterHelperImpl(sheetProtection, CTWorksheetImpl.SHEETPROTECTION$14, 0, (short)1);
    }
    
    @Override
    public CTSheetProtection addNewSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetProtection target = null;
            target = (CTSheetProtection)this.get_store().add_element_user(CTWorksheetImpl.SHEETPROTECTION$14);
            return target;
        }
    }
    
    @Override
    public void unsetSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.SHEETPROTECTION$14, 0);
        }
    }
    
    @Override
    public CTProtectedRanges getProtectedRanges() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProtectedRanges target = null;
            target = (CTProtectedRanges)this.get_store().find_element_user(CTWorksheetImpl.PROTECTEDRANGES$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProtectedRanges() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.PROTECTEDRANGES$16) != 0;
        }
    }
    
    @Override
    public void setProtectedRanges(final CTProtectedRanges protectedRanges) {
        this.generatedSetterHelperImpl((XmlObject)protectedRanges, CTWorksheetImpl.PROTECTEDRANGES$16, 0, (short)1);
    }
    
    @Override
    public CTProtectedRanges addNewProtectedRanges() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProtectedRanges target = null;
            target = (CTProtectedRanges)this.get_store().add_element_user(CTWorksheetImpl.PROTECTEDRANGES$16);
            return target;
        }
    }
    
    @Override
    public void unsetProtectedRanges() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.PROTECTEDRANGES$16, 0);
        }
    }
    
    @Override
    public CTScenarios getScenarios() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScenarios target = null;
            target = (CTScenarios)this.get_store().find_element_user(CTWorksheetImpl.SCENARIOS$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetScenarios() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.SCENARIOS$18) != 0;
        }
    }
    
    @Override
    public void setScenarios(final CTScenarios scenarios) {
        this.generatedSetterHelperImpl((XmlObject)scenarios, CTWorksheetImpl.SCENARIOS$18, 0, (short)1);
    }
    
    @Override
    public CTScenarios addNewScenarios() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScenarios target = null;
            target = (CTScenarios)this.get_store().add_element_user(CTWorksheetImpl.SCENARIOS$18);
            return target;
        }
    }
    
    @Override
    public void unsetScenarios() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.SCENARIOS$18, 0);
        }
    }
    
    @Override
    public CTAutoFilter getAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAutoFilter target = null;
            target = (CTAutoFilter)this.get_store().find_element_user(CTWorksheetImpl.AUTOFILTER$20, 0);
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
            return this.get_store().count_elements(CTWorksheetImpl.AUTOFILTER$20) != 0;
        }
    }
    
    @Override
    public void setAutoFilter(final CTAutoFilter autoFilter) {
        this.generatedSetterHelperImpl(autoFilter, CTWorksheetImpl.AUTOFILTER$20, 0, (short)1);
    }
    
    @Override
    public CTAutoFilter addNewAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAutoFilter target = null;
            target = (CTAutoFilter)this.get_store().add_element_user(CTWorksheetImpl.AUTOFILTER$20);
            return target;
        }
    }
    
    @Override
    public void unsetAutoFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.AUTOFILTER$20, 0);
        }
    }
    
    @Override
    public CTSortState getSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSortState target = null;
            target = (CTSortState)this.get_store().find_element_user(CTWorksheetImpl.SORTSTATE$22, 0);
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
            return this.get_store().count_elements(CTWorksheetImpl.SORTSTATE$22) != 0;
        }
    }
    
    @Override
    public void setSortState(final CTSortState sortState) {
        this.generatedSetterHelperImpl((XmlObject)sortState, CTWorksheetImpl.SORTSTATE$22, 0, (short)1);
    }
    
    @Override
    public CTSortState addNewSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSortState target = null;
            target = (CTSortState)this.get_store().add_element_user(CTWorksheetImpl.SORTSTATE$22);
            return target;
        }
    }
    
    @Override
    public void unsetSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.SORTSTATE$22, 0);
        }
    }
    
    @Override
    public CTDataConsolidate getDataConsolidate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataConsolidate target = null;
            target = (CTDataConsolidate)this.get_store().find_element_user(CTWorksheetImpl.DATACONSOLIDATE$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDataConsolidate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.DATACONSOLIDATE$24) != 0;
        }
    }
    
    @Override
    public void setDataConsolidate(final CTDataConsolidate dataConsolidate) {
        this.generatedSetterHelperImpl((XmlObject)dataConsolidate, CTWorksheetImpl.DATACONSOLIDATE$24, 0, (short)1);
    }
    
    @Override
    public CTDataConsolidate addNewDataConsolidate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataConsolidate target = null;
            target = (CTDataConsolidate)this.get_store().add_element_user(CTWorksheetImpl.DATACONSOLIDATE$24);
            return target;
        }
    }
    
    @Override
    public void unsetDataConsolidate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.DATACONSOLIDATE$24, 0);
        }
    }
    
    @Override
    public CTCustomSheetViews getCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomSheetViews target = null;
            target = (CTCustomSheetViews)this.get_store().find_element_user(CTWorksheetImpl.CUSTOMSHEETVIEWS$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.CUSTOMSHEETVIEWS$26) != 0;
        }
    }
    
    @Override
    public void setCustomSheetViews(final CTCustomSheetViews customSheetViews) {
        this.generatedSetterHelperImpl((XmlObject)customSheetViews, CTWorksheetImpl.CUSTOMSHEETVIEWS$26, 0, (short)1);
    }
    
    @Override
    public CTCustomSheetViews addNewCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomSheetViews target = null;
            target = (CTCustomSheetViews)this.get_store().add_element_user(CTWorksheetImpl.CUSTOMSHEETVIEWS$26);
            return target;
        }
    }
    
    @Override
    public void unsetCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.CUSTOMSHEETVIEWS$26, 0);
        }
    }
    
    @Override
    public CTMergeCells getMergeCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMergeCells target = null;
            target = (CTMergeCells)this.get_store().find_element_user(CTWorksheetImpl.MERGECELLS$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMergeCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.MERGECELLS$28) != 0;
        }
    }
    
    @Override
    public void setMergeCells(final CTMergeCells mergeCells) {
        this.generatedSetterHelperImpl(mergeCells, CTWorksheetImpl.MERGECELLS$28, 0, (short)1);
    }
    
    @Override
    public CTMergeCells addNewMergeCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMergeCells target = null;
            target = (CTMergeCells)this.get_store().add_element_user(CTWorksheetImpl.MERGECELLS$28);
            return target;
        }
    }
    
    @Override
    public void unsetMergeCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.MERGECELLS$28, 0);
        }
    }
    
    @Override
    public CTPhoneticPr getPhoneticPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhoneticPr target = null;
            target = (CTPhoneticPr)this.get_store().find_element_user(CTWorksheetImpl.PHONETICPR$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPhoneticPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.PHONETICPR$30) != 0;
        }
    }
    
    @Override
    public void setPhoneticPr(final CTPhoneticPr phoneticPr) {
        this.generatedSetterHelperImpl(phoneticPr, CTWorksheetImpl.PHONETICPR$30, 0, (short)1);
    }
    
    @Override
    public CTPhoneticPr addNewPhoneticPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhoneticPr target = null;
            target = (CTPhoneticPr)this.get_store().add_element_user(CTWorksheetImpl.PHONETICPR$30);
            return target;
        }
    }
    
    @Override
    public void unsetPhoneticPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.PHONETICPR$30, 0);
        }
    }
    
    @Override
    public List<CTConditionalFormatting> getConditionalFormattingList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ConditionalFormattingList extends AbstractList<CTConditionalFormatting>
            {
                @Override
                public CTConditionalFormatting get(final int i) {
                    return CTWorksheetImpl.this.getConditionalFormattingArray(i);
                }
                
                @Override
                public CTConditionalFormatting set(final int i, final CTConditionalFormatting o) {
                    final CTConditionalFormatting old = CTWorksheetImpl.this.getConditionalFormattingArray(i);
                    CTWorksheetImpl.this.setConditionalFormattingArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTConditionalFormatting o) {
                    CTWorksheetImpl.this.insertNewConditionalFormatting(i).set(o);
                }
                
                @Override
                public CTConditionalFormatting remove(final int i) {
                    final CTConditionalFormatting old = CTWorksheetImpl.this.getConditionalFormattingArray(i);
                    CTWorksheetImpl.this.removeConditionalFormatting(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTWorksheetImpl.this.sizeOfConditionalFormattingArray();
                }
            }
            return new ConditionalFormattingList();
        }
    }
    
    @Override
    public CTConditionalFormatting[] getConditionalFormattingArray() {
        return this.getXmlObjectArray(CTWorksheetImpl.CONDITIONALFORMATTING$32, new CTConditionalFormatting[0]);
    }
    
    @Override
    public CTConditionalFormatting getConditionalFormattingArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConditionalFormatting target = null;
            target = (CTConditionalFormatting)this.get_store().find_element_user(CTWorksheetImpl.CONDITIONALFORMATTING$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfConditionalFormattingArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.CONDITIONALFORMATTING$32);
        }
    }
    
    @Override
    public void setConditionalFormattingArray(final CTConditionalFormatting[] conditionalFormattingArray) {
        this.check_orphaned();
        this.arraySetterHelper(conditionalFormattingArray, CTWorksheetImpl.CONDITIONALFORMATTING$32);
    }
    
    @Override
    public void setConditionalFormattingArray(final int i, final CTConditionalFormatting conditionalFormatting) {
        this.generatedSetterHelperImpl(conditionalFormatting, CTWorksheetImpl.CONDITIONALFORMATTING$32, i, (short)2);
    }
    
    @Override
    public CTConditionalFormatting insertNewConditionalFormatting(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConditionalFormatting target = null;
            target = (CTConditionalFormatting)this.get_store().insert_element_user(CTWorksheetImpl.CONDITIONALFORMATTING$32, i);
            return target;
        }
    }
    
    @Override
    public CTConditionalFormatting addNewConditionalFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConditionalFormatting target = null;
            target = (CTConditionalFormatting)this.get_store().add_element_user(CTWorksheetImpl.CONDITIONALFORMATTING$32);
            return target;
        }
    }
    
    @Override
    public void removeConditionalFormatting(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.CONDITIONALFORMATTING$32, i);
        }
    }
    
    @Override
    public CTDataValidations getDataValidations() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataValidations target = null;
            target = (CTDataValidations)this.get_store().find_element_user(CTWorksheetImpl.DATAVALIDATIONS$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDataValidations() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.DATAVALIDATIONS$34) != 0;
        }
    }
    
    @Override
    public void setDataValidations(final CTDataValidations dataValidations) {
        this.generatedSetterHelperImpl(dataValidations, CTWorksheetImpl.DATAVALIDATIONS$34, 0, (short)1);
    }
    
    @Override
    public CTDataValidations addNewDataValidations() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataValidations target = null;
            target = (CTDataValidations)this.get_store().add_element_user(CTWorksheetImpl.DATAVALIDATIONS$34);
            return target;
        }
    }
    
    @Override
    public void unsetDataValidations() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.DATAVALIDATIONS$34, 0);
        }
    }
    
    @Override
    public CTHyperlinks getHyperlinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlinks target = null;
            target = (CTHyperlinks)this.get_store().find_element_user(CTWorksheetImpl.HYPERLINKS$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHyperlinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.HYPERLINKS$36) != 0;
        }
    }
    
    @Override
    public void setHyperlinks(final CTHyperlinks hyperlinks) {
        this.generatedSetterHelperImpl(hyperlinks, CTWorksheetImpl.HYPERLINKS$36, 0, (short)1);
    }
    
    @Override
    public CTHyperlinks addNewHyperlinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlinks target = null;
            target = (CTHyperlinks)this.get_store().add_element_user(CTWorksheetImpl.HYPERLINKS$36);
            return target;
        }
    }
    
    @Override
    public void unsetHyperlinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.HYPERLINKS$36, 0);
        }
    }
    
    @Override
    public CTPrintOptions getPrintOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPrintOptions target = null;
            target = (CTPrintOptions)this.get_store().find_element_user(CTWorksheetImpl.PRINTOPTIONS$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrintOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.PRINTOPTIONS$38) != 0;
        }
    }
    
    @Override
    public void setPrintOptions(final CTPrintOptions printOptions) {
        this.generatedSetterHelperImpl(printOptions, CTWorksheetImpl.PRINTOPTIONS$38, 0, (short)1);
    }
    
    @Override
    public CTPrintOptions addNewPrintOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPrintOptions target = null;
            target = (CTPrintOptions)this.get_store().add_element_user(CTWorksheetImpl.PRINTOPTIONS$38);
            return target;
        }
    }
    
    @Override
    public void unsetPrintOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.PRINTOPTIONS$38, 0);
        }
    }
    
    @Override
    public CTPageMargins getPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMargins target = null;
            target = (CTPageMargins)this.get_store().find_element_user(CTWorksheetImpl.PAGEMARGINS$40, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.PAGEMARGINS$40) != 0;
        }
    }
    
    @Override
    public void setPageMargins(final CTPageMargins pageMargins) {
        this.generatedSetterHelperImpl(pageMargins, CTWorksheetImpl.PAGEMARGINS$40, 0, (short)1);
    }
    
    @Override
    public CTPageMargins addNewPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMargins target = null;
            target = (CTPageMargins)this.get_store().add_element_user(CTWorksheetImpl.PAGEMARGINS$40);
            return target;
        }
    }
    
    @Override
    public void unsetPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.PAGEMARGINS$40, 0);
        }
    }
    
    @Override
    public CTPageSetup getPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSetup target = null;
            target = (CTPageSetup)this.get_store().find_element_user(CTWorksheetImpl.PAGESETUP$42, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.PAGESETUP$42) != 0;
        }
    }
    
    @Override
    public void setPageSetup(final CTPageSetup pageSetup) {
        this.generatedSetterHelperImpl(pageSetup, CTWorksheetImpl.PAGESETUP$42, 0, (short)1);
    }
    
    @Override
    public CTPageSetup addNewPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSetup target = null;
            target = (CTPageSetup)this.get_store().add_element_user(CTWorksheetImpl.PAGESETUP$42);
            return target;
        }
    }
    
    @Override
    public void unsetPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.PAGESETUP$42, 0);
        }
    }
    
    @Override
    public CTHeaderFooter getHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().find_element_user(CTWorksheetImpl.HEADERFOOTER$44, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.HEADERFOOTER$44) != 0;
        }
    }
    
    @Override
    public void setHeaderFooter(final CTHeaderFooter headerFooter) {
        this.generatedSetterHelperImpl(headerFooter, CTWorksheetImpl.HEADERFOOTER$44, 0, (short)1);
    }
    
    @Override
    public CTHeaderFooter addNewHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().add_element_user(CTWorksheetImpl.HEADERFOOTER$44);
            return target;
        }
    }
    
    @Override
    public void unsetHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.HEADERFOOTER$44, 0);
        }
    }
    
    @Override
    public CTPageBreak getRowBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageBreak target = null;
            target = (CTPageBreak)this.get_store().find_element_user(CTWorksheetImpl.ROWBREAKS$46, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRowBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.ROWBREAKS$46) != 0;
        }
    }
    
    @Override
    public void setRowBreaks(final CTPageBreak rowBreaks) {
        this.generatedSetterHelperImpl(rowBreaks, CTWorksheetImpl.ROWBREAKS$46, 0, (short)1);
    }
    
    @Override
    public CTPageBreak addNewRowBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageBreak target = null;
            target = (CTPageBreak)this.get_store().add_element_user(CTWorksheetImpl.ROWBREAKS$46);
            return target;
        }
    }
    
    @Override
    public void unsetRowBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.ROWBREAKS$46, 0);
        }
    }
    
    @Override
    public CTPageBreak getColBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageBreak target = null;
            target = (CTPageBreak)this.get_store().find_element_user(CTWorksheetImpl.COLBREAKS$48, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.COLBREAKS$48) != 0;
        }
    }
    
    @Override
    public void setColBreaks(final CTPageBreak colBreaks) {
        this.generatedSetterHelperImpl(colBreaks, CTWorksheetImpl.COLBREAKS$48, 0, (short)1);
    }
    
    @Override
    public CTPageBreak addNewColBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageBreak target = null;
            target = (CTPageBreak)this.get_store().add_element_user(CTWorksheetImpl.COLBREAKS$48);
            return target;
        }
    }
    
    @Override
    public void unsetColBreaks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.COLBREAKS$48, 0);
        }
    }
    
    @Override
    public CTCustomProperties getCustomProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomProperties target = null;
            target = (CTCustomProperties)this.get_store().find_element_user(CTWorksheetImpl.CUSTOMPROPERTIES$50, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.CUSTOMPROPERTIES$50) != 0;
        }
    }
    
    @Override
    public void setCustomProperties(final CTCustomProperties customProperties) {
        this.generatedSetterHelperImpl((XmlObject)customProperties, CTWorksheetImpl.CUSTOMPROPERTIES$50, 0, (short)1);
    }
    
    @Override
    public CTCustomProperties addNewCustomProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomProperties target = null;
            target = (CTCustomProperties)this.get_store().add_element_user(CTWorksheetImpl.CUSTOMPROPERTIES$50);
            return target;
        }
    }
    
    @Override
    public void unsetCustomProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.CUSTOMPROPERTIES$50, 0);
        }
    }
    
    @Override
    public CTCellWatches getCellWatches() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellWatches target = null;
            target = (CTCellWatches)this.get_store().find_element_user(CTWorksheetImpl.CELLWATCHES$52, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCellWatches() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.CELLWATCHES$52) != 0;
        }
    }
    
    @Override
    public void setCellWatches(final CTCellWatches cellWatches) {
        this.generatedSetterHelperImpl((XmlObject)cellWatches, CTWorksheetImpl.CELLWATCHES$52, 0, (short)1);
    }
    
    @Override
    public CTCellWatches addNewCellWatches() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellWatches target = null;
            target = (CTCellWatches)this.get_store().add_element_user(CTWorksheetImpl.CELLWATCHES$52);
            return target;
        }
    }
    
    @Override
    public void unsetCellWatches() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.CELLWATCHES$52, 0);
        }
    }
    
    @Override
    public CTIgnoredErrors getIgnoredErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIgnoredErrors target = null;
            target = (CTIgnoredErrors)this.get_store().find_element_user(CTWorksheetImpl.IGNOREDERRORS$54, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIgnoredErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.IGNOREDERRORS$54) != 0;
        }
    }
    
    @Override
    public void setIgnoredErrors(final CTIgnoredErrors ignoredErrors) {
        this.generatedSetterHelperImpl(ignoredErrors, CTWorksheetImpl.IGNOREDERRORS$54, 0, (short)1);
    }
    
    @Override
    public CTIgnoredErrors addNewIgnoredErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIgnoredErrors target = null;
            target = (CTIgnoredErrors)this.get_store().add_element_user(CTWorksheetImpl.IGNOREDERRORS$54);
            return target;
        }
    }
    
    @Override
    public void unsetIgnoredErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.IGNOREDERRORS$54, 0);
        }
    }
    
    @Override
    public CTSmartTags getSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTags target = null;
            target = (CTSmartTags)this.get_store().find_element_user(CTWorksheetImpl.SMARTTAGS$56, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.SMARTTAGS$56) != 0;
        }
    }
    
    @Override
    public void setSmartTags(final CTSmartTags smartTags) {
        this.generatedSetterHelperImpl((XmlObject)smartTags, CTWorksheetImpl.SMARTTAGS$56, 0, (short)1);
    }
    
    @Override
    public CTSmartTags addNewSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTags target = null;
            target = (CTSmartTags)this.get_store().add_element_user(CTWorksheetImpl.SMARTTAGS$56);
            return target;
        }
    }
    
    @Override
    public void unsetSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.SMARTTAGS$56, 0);
        }
    }
    
    @Override
    public CTDrawing getDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().find_element_user(CTWorksheetImpl.DRAWING$58, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.DRAWING$58) != 0;
        }
    }
    
    @Override
    public void setDrawing(final CTDrawing drawing) {
        this.generatedSetterHelperImpl(drawing, CTWorksheetImpl.DRAWING$58, 0, (short)1);
    }
    
    @Override
    public CTDrawing addNewDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().add_element_user(CTWorksheetImpl.DRAWING$58);
            return target;
        }
    }
    
    @Override
    public void unsetDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.DRAWING$58, 0);
        }
    }
    
    @Override
    public CTLegacyDrawing getLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().find_element_user(CTWorksheetImpl.LEGACYDRAWING$60, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.LEGACYDRAWING$60) != 0;
        }
    }
    
    @Override
    public void setLegacyDrawing(final CTLegacyDrawing legacyDrawing) {
        this.generatedSetterHelperImpl(legacyDrawing, CTWorksheetImpl.LEGACYDRAWING$60, 0, (short)1);
    }
    
    @Override
    public CTLegacyDrawing addNewLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().add_element_user(CTWorksheetImpl.LEGACYDRAWING$60);
            return target;
        }
    }
    
    @Override
    public void unsetLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.LEGACYDRAWING$60, 0);
        }
    }
    
    @Override
    public CTLegacyDrawing getLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().find_element_user(CTWorksheetImpl.LEGACYDRAWINGHF$62, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.LEGACYDRAWINGHF$62) != 0;
        }
    }
    
    @Override
    public void setLegacyDrawingHF(final CTLegacyDrawing legacyDrawingHF) {
        this.generatedSetterHelperImpl(legacyDrawingHF, CTWorksheetImpl.LEGACYDRAWINGHF$62, 0, (short)1);
    }
    
    @Override
    public CTLegacyDrawing addNewLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().add_element_user(CTWorksheetImpl.LEGACYDRAWINGHF$62);
            return target;
        }
    }
    
    @Override
    public void unsetLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.LEGACYDRAWINGHF$62, 0);
        }
    }
    
    @Override
    public CTDrawingHF getDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawingHF target = null;
            target = (CTDrawingHF)this.get_store().find_element_user(CTWorksheetImpl.DRAWINGHF$64, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.DRAWINGHF$64) != 0;
        }
    }
    
    @Override
    public void setDrawingHF(final CTDrawingHF drawingHF) {
        this.generatedSetterHelperImpl((XmlObject)drawingHF, CTWorksheetImpl.DRAWINGHF$64, 0, (short)1);
    }
    
    @Override
    public CTDrawingHF addNewDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawingHF target = null;
            target = (CTDrawingHF)this.get_store().add_element_user(CTWorksheetImpl.DRAWINGHF$64);
            return target;
        }
    }
    
    @Override
    public void unsetDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.DRAWINGHF$64, 0);
        }
    }
    
    @Override
    public CTSheetBackgroundPicture getPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetBackgroundPicture target = null;
            target = (CTSheetBackgroundPicture)this.get_store().find_element_user(CTWorksheetImpl.PICTURE$66, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.PICTURE$66) != 0;
        }
    }
    
    @Override
    public void setPicture(final CTSheetBackgroundPicture picture) {
        this.generatedSetterHelperImpl((XmlObject)picture, CTWorksheetImpl.PICTURE$66, 0, (short)1);
    }
    
    @Override
    public CTSheetBackgroundPicture addNewPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetBackgroundPicture target = null;
            target = (CTSheetBackgroundPicture)this.get_store().add_element_user(CTWorksheetImpl.PICTURE$66);
            return target;
        }
    }
    
    @Override
    public void unsetPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.PICTURE$66, 0);
        }
    }
    
    @Override
    public CTOleObjects getOleObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObjects target = null;
            target = (CTOleObjects)this.get_store().find_element_user(CTWorksheetImpl.OLEOBJECTS$68, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOleObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.OLEOBJECTS$68) != 0;
        }
    }
    
    @Override
    public void setOleObjects(final CTOleObjects oleObjects) {
        this.generatedSetterHelperImpl(oleObjects, CTWorksheetImpl.OLEOBJECTS$68, 0, (short)1);
    }
    
    @Override
    public CTOleObjects addNewOleObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObjects target = null;
            target = (CTOleObjects)this.get_store().add_element_user(CTWorksheetImpl.OLEOBJECTS$68);
            return target;
        }
    }
    
    @Override
    public void unsetOleObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.OLEOBJECTS$68, 0);
        }
    }
    
    @Override
    public CTControls getControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTControls target = null;
            target = (CTControls)this.get_store().find_element_user(CTWorksheetImpl.CONTROLS$70, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.CONTROLS$70) != 0;
        }
    }
    
    @Override
    public void setControls(final CTControls controls) {
        this.generatedSetterHelperImpl((XmlObject)controls, CTWorksheetImpl.CONTROLS$70, 0, (short)1);
    }
    
    @Override
    public CTControls addNewControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTControls target = null;
            target = (CTControls)this.get_store().add_element_user(CTWorksheetImpl.CONTROLS$70);
            return target;
        }
    }
    
    @Override
    public void unsetControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.CONTROLS$70, 0);
        }
    }
    
    @Override
    public CTWebPublishItems getWebPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWebPublishItems target = null;
            target = (CTWebPublishItems)this.get_store().find_element_user(CTWorksheetImpl.WEBPUBLISHITEMS$72, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWebPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.WEBPUBLISHITEMS$72) != 0;
        }
    }
    
    @Override
    public void setWebPublishItems(final CTWebPublishItems webPublishItems) {
        this.generatedSetterHelperImpl((XmlObject)webPublishItems, CTWorksheetImpl.WEBPUBLISHITEMS$72, 0, (short)1);
    }
    
    @Override
    public CTWebPublishItems addNewWebPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWebPublishItems target = null;
            target = (CTWebPublishItems)this.get_store().add_element_user(CTWorksheetImpl.WEBPUBLISHITEMS$72);
            return target;
        }
    }
    
    @Override
    public void unsetWebPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.WEBPUBLISHITEMS$72, 0);
        }
    }
    
    @Override
    public CTTableParts getTableParts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableParts target = null;
            target = (CTTableParts)this.get_store().find_element_user(CTWorksheetImpl.TABLEPARTS$74, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTableParts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorksheetImpl.TABLEPARTS$74) != 0;
        }
    }
    
    @Override
    public void setTableParts(final CTTableParts tableParts) {
        this.generatedSetterHelperImpl(tableParts, CTWorksheetImpl.TABLEPARTS$74, 0, (short)1);
    }
    
    @Override
    public CTTableParts addNewTableParts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableParts target = null;
            target = (CTTableParts)this.get_store().add_element_user(CTWorksheetImpl.TABLEPARTS$74);
            return target;
        }
    }
    
    @Override
    public void unsetTableParts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.TABLEPARTS$74, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTWorksheetImpl.EXTLST$76, 0);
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
            return this.get_store().count_elements(CTWorksheetImpl.EXTLST$76) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTWorksheetImpl.EXTLST$76, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTWorksheetImpl.EXTLST$76);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorksheetImpl.EXTLST$76, 0);
        }
    }
    
    static {
        SHEETPR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetPr");
        DIMENSION$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dimension");
        SHEETVIEWS$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetViews");
        SHEETFORMATPR$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetFormatPr");
        COLS$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cols");
        SHEETDATA$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetData");
        SHEETCALCPR$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetCalcPr");
        SHEETPROTECTION$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetProtection");
        PROTECTEDRANGES$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "protectedRanges");
        SCENARIOS$18 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "scenarios");
        AUTOFILTER$20 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "autoFilter");
        SORTSTATE$22 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sortState");
        DATACONSOLIDATE$24 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dataConsolidate");
        CUSTOMSHEETVIEWS$26 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "customSheetViews");
        MERGECELLS$28 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "mergeCells");
        PHONETICPR$30 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "phoneticPr");
        CONDITIONALFORMATTING$32 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "conditionalFormatting");
        DATAVALIDATIONS$34 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dataValidations");
        HYPERLINKS$36 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "hyperlinks");
        PRINTOPTIONS$38 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "printOptions");
        PAGEMARGINS$40 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pageMargins");
        PAGESETUP$42 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pageSetup");
        HEADERFOOTER$44 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "headerFooter");
        ROWBREAKS$46 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "rowBreaks");
        COLBREAKS$48 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "colBreaks");
        CUSTOMPROPERTIES$50 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "customProperties");
        CELLWATCHES$52 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cellWatches");
        IGNOREDERRORS$54 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "ignoredErrors");
        SMARTTAGS$56 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "smartTags");
        DRAWING$58 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "drawing");
        LEGACYDRAWING$60 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "legacyDrawing");
        LEGACYDRAWINGHF$62 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "legacyDrawingHF");
        DRAWINGHF$64 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "drawingHF");
        PICTURE$66 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "picture");
        OLEOBJECTS$68 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "oleObjects");
        CONTROLS$70 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "controls");
        WEBPUBLISHITEMS$72 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "webPublishItems");
        TABLEPARTS$74 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tableParts");
        EXTLST$76 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
