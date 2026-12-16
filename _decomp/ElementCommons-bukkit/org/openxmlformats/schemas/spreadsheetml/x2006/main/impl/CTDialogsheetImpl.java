// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTControls;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOleObjects;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDrawingHF;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTLegacyDrawing;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDrawing;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHeaderFooter;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageSetup;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageMargins;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPrintOptions;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCustomSheetViews;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetProtection;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetFormatPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetViews;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDialogsheet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDialogsheetImpl extends XmlComplexContentImpl implements CTDialogsheet
{
    private static final long serialVersionUID = 1L;
    private static final QName SHEETPR$0;
    private static final QName SHEETVIEWS$2;
    private static final QName SHEETFORMATPR$4;
    private static final QName SHEETPROTECTION$6;
    private static final QName CUSTOMSHEETVIEWS$8;
    private static final QName PRINTOPTIONS$10;
    private static final QName PAGEMARGINS$12;
    private static final QName PAGESETUP$14;
    private static final QName HEADERFOOTER$16;
    private static final QName DRAWING$18;
    private static final QName LEGACYDRAWING$20;
    private static final QName LEGACYDRAWINGHF$22;
    private static final QName DRAWINGHF$24;
    private static final QName OLEOBJECTS$26;
    private static final QName CONTROLS$28;
    private static final QName EXTLST$30;
    
    public CTDialogsheetImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSheetPr getSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetPr target = null;
            target = (CTSheetPr)this.get_store().find_element_user(CTDialogsheetImpl.SHEETPR$0, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.SHEETPR$0) != 0;
        }
    }
    
    @Override
    public void setSheetPr(final CTSheetPr sheetPr) {
        this.generatedSetterHelperImpl(sheetPr, CTDialogsheetImpl.SHEETPR$0, 0, (short)1);
    }
    
    @Override
    public CTSheetPr addNewSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetPr target = null;
            target = (CTSheetPr)this.get_store().add_element_user(CTDialogsheetImpl.SHEETPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.SHEETPR$0, 0);
        }
    }
    
    @Override
    public CTSheetViews getSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetViews target = null;
            target = (CTSheetViews)this.get_store().find_element_user(CTDialogsheetImpl.SHEETVIEWS$2, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.SHEETVIEWS$2) != 0;
        }
    }
    
    @Override
    public void setSheetViews(final CTSheetViews sheetViews) {
        this.generatedSetterHelperImpl(sheetViews, CTDialogsheetImpl.SHEETVIEWS$2, 0, (short)1);
    }
    
    @Override
    public CTSheetViews addNewSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetViews target = null;
            target = (CTSheetViews)this.get_store().add_element_user(CTDialogsheetImpl.SHEETVIEWS$2);
            return target;
        }
    }
    
    @Override
    public void unsetSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.SHEETVIEWS$2, 0);
        }
    }
    
    @Override
    public CTSheetFormatPr getSheetFormatPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetFormatPr target = null;
            target = (CTSheetFormatPr)this.get_store().find_element_user(CTDialogsheetImpl.SHEETFORMATPR$4, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.SHEETFORMATPR$4) != 0;
        }
    }
    
    @Override
    public void setSheetFormatPr(final CTSheetFormatPr sheetFormatPr) {
        this.generatedSetterHelperImpl(sheetFormatPr, CTDialogsheetImpl.SHEETFORMATPR$4, 0, (short)1);
    }
    
    @Override
    public CTSheetFormatPr addNewSheetFormatPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetFormatPr target = null;
            target = (CTSheetFormatPr)this.get_store().add_element_user(CTDialogsheetImpl.SHEETFORMATPR$4);
            return target;
        }
    }
    
    @Override
    public void unsetSheetFormatPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.SHEETFORMATPR$4, 0);
        }
    }
    
    @Override
    public CTSheetProtection getSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetProtection target = null;
            target = (CTSheetProtection)this.get_store().find_element_user(CTDialogsheetImpl.SHEETPROTECTION$6, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.SHEETPROTECTION$6) != 0;
        }
    }
    
    @Override
    public void setSheetProtection(final CTSheetProtection sheetProtection) {
        this.generatedSetterHelperImpl(sheetProtection, CTDialogsheetImpl.SHEETPROTECTION$6, 0, (short)1);
    }
    
    @Override
    public CTSheetProtection addNewSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetProtection target = null;
            target = (CTSheetProtection)this.get_store().add_element_user(CTDialogsheetImpl.SHEETPROTECTION$6);
            return target;
        }
    }
    
    @Override
    public void unsetSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.SHEETPROTECTION$6, 0);
        }
    }
    
    @Override
    public CTCustomSheetViews getCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomSheetViews target = null;
            target = (CTCustomSheetViews)this.get_store().find_element_user(CTDialogsheetImpl.CUSTOMSHEETVIEWS$8, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.CUSTOMSHEETVIEWS$8) != 0;
        }
    }
    
    @Override
    public void setCustomSheetViews(final CTCustomSheetViews customSheetViews) {
        this.generatedSetterHelperImpl((XmlObject)customSheetViews, CTDialogsheetImpl.CUSTOMSHEETVIEWS$8, 0, (short)1);
    }
    
    @Override
    public CTCustomSheetViews addNewCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomSheetViews target = null;
            target = (CTCustomSheetViews)this.get_store().add_element_user(CTDialogsheetImpl.CUSTOMSHEETVIEWS$8);
            return target;
        }
    }
    
    @Override
    public void unsetCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.CUSTOMSHEETVIEWS$8, 0);
        }
    }
    
    @Override
    public CTPrintOptions getPrintOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPrintOptions target = null;
            target = (CTPrintOptions)this.get_store().find_element_user(CTDialogsheetImpl.PRINTOPTIONS$10, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.PRINTOPTIONS$10) != 0;
        }
    }
    
    @Override
    public void setPrintOptions(final CTPrintOptions printOptions) {
        this.generatedSetterHelperImpl(printOptions, CTDialogsheetImpl.PRINTOPTIONS$10, 0, (short)1);
    }
    
    @Override
    public CTPrintOptions addNewPrintOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPrintOptions target = null;
            target = (CTPrintOptions)this.get_store().add_element_user(CTDialogsheetImpl.PRINTOPTIONS$10);
            return target;
        }
    }
    
    @Override
    public void unsetPrintOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.PRINTOPTIONS$10, 0);
        }
    }
    
    @Override
    public CTPageMargins getPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMargins target = null;
            target = (CTPageMargins)this.get_store().find_element_user(CTDialogsheetImpl.PAGEMARGINS$12, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.PAGEMARGINS$12) != 0;
        }
    }
    
    @Override
    public void setPageMargins(final CTPageMargins pageMargins) {
        this.generatedSetterHelperImpl(pageMargins, CTDialogsheetImpl.PAGEMARGINS$12, 0, (short)1);
    }
    
    @Override
    public CTPageMargins addNewPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMargins target = null;
            target = (CTPageMargins)this.get_store().add_element_user(CTDialogsheetImpl.PAGEMARGINS$12);
            return target;
        }
    }
    
    @Override
    public void unsetPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.PAGEMARGINS$12, 0);
        }
    }
    
    @Override
    public CTPageSetup getPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSetup target = null;
            target = (CTPageSetup)this.get_store().find_element_user(CTDialogsheetImpl.PAGESETUP$14, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.PAGESETUP$14) != 0;
        }
    }
    
    @Override
    public void setPageSetup(final CTPageSetup pageSetup) {
        this.generatedSetterHelperImpl(pageSetup, CTDialogsheetImpl.PAGESETUP$14, 0, (short)1);
    }
    
    @Override
    public CTPageSetup addNewPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSetup target = null;
            target = (CTPageSetup)this.get_store().add_element_user(CTDialogsheetImpl.PAGESETUP$14);
            return target;
        }
    }
    
    @Override
    public void unsetPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.PAGESETUP$14, 0);
        }
    }
    
    @Override
    public CTHeaderFooter getHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().find_element_user(CTDialogsheetImpl.HEADERFOOTER$16, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.HEADERFOOTER$16) != 0;
        }
    }
    
    @Override
    public void setHeaderFooter(final CTHeaderFooter headerFooter) {
        this.generatedSetterHelperImpl(headerFooter, CTDialogsheetImpl.HEADERFOOTER$16, 0, (short)1);
    }
    
    @Override
    public CTHeaderFooter addNewHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().add_element_user(CTDialogsheetImpl.HEADERFOOTER$16);
            return target;
        }
    }
    
    @Override
    public void unsetHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.HEADERFOOTER$16, 0);
        }
    }
    
    @Override
    public CTDrawing getDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().find_element_user(CTDialogsheetImpl.DRAWING$18, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.DRAWING$18) != 0;
        }
    }
    
    @Override
    public void setDrawing(final CTDrawing drawing) {
        this.generatedSetterHelperImpl(drawing, CTDialogsheetImpl.DRAWING$18, 0, (short)1);
    }
    
    @Override
    public CTDrawing addNewDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().add_element_user(CTDialogsheetImpl.DRAWING$18);
            return target;
        }
    }
    
    @Override
    public void unsetDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.DRAWING$18, 0);
        }
    }
    
    @Override
    public CTLegacyDrawing getLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().find_element_user(CTDialogsheetImpl.LEGACYDRAWING$20, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.LEGACYDRAWING$20) != 0;
        }
    }
    
    @Override
    public void setLegacyDrawing(final CTLegacyDrawing legacyDrawing) {
        this.generatedSetterHelperImpl(legacyDrawing, CTDialogsheetImpl.LEGACYDRAWING$20, 0, (short)1);
    }
    
    @Override
    public CTLegacyDrawing addNewLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().add_element_user(CTDialogsheetImpl.LEGACYDRAWING$20);
            return target;
        }
    }
    
    @Override
    public void unsetLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.LEGACYDRAWING$20, 0);
        }
    }
    
    @Override
    public CTLegacyDrawing getLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().find_element_user(CTDialogsheetImpl.LEGACYDRAWINGHF$22, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.LEGACYDRAWINGHF$22) != 0;
        }
    }
    
    @Override
    public void setLegacyDrawingHF(final CTLegacyDrawing legacyDrawingHF) {
        this.generatedSetterHelperImpl(legacyDrawingHF, CTDialogsheetImpl.LEGACYDRAWINGHF$22, 0, (short)1);
    }
    
    @Override
    public CTLegacyDrawing addNewLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().add_element_user(CTDialogsheetImpl.LEGACYDRAWINGHF$22);
            return target;
        }
    }
    
    @Override
    public void unsetLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.LEGACYDRAWINGHF$22, 0);
        }
    }
    
    @Override
    public CTDrawingHF getDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawingHF target = null;
            target = (CTDrawingHF)this.get_store().find_element_user(CTDialogsheetImpl.DRAWINGHF$24, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.DRAWINGHF$24) != 0;
        }
    }
    
    @Override
    public void setDrawingHF(final CTDrawingHF drawingHF) {
        this.generatedSetterHelperImpl((XmlObject)drawingHF, CTDialogsheetImpl.DRAWINGHF$24, 0, (short)1);
    }
    
    @Override
    public CTDrawingHF addNewDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawingHF target = null;
            target = (CTDrawingHF)this.get_store().add_element_user(CTDialogsheetImpl.DRAWINGHF$24);
            return target;
        }
    }
    
    @Override
    public void unsetDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.DRAWINGHF$24, 0);
        }
    }
    
    @Override
    public CTOleObjects getOleObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObjects target = null;
            target = (CTOleObjects)this.get_store().find_element_user(CTDialogsheetImpl.OLEOBJECTS$26, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.OLEOBJECTS$26) != 0;
        }
    }
    
    @Override
    public void setOleObjects(final CTOleObjects oleObjects) {
        this.generatedSetterHelperImpl(oleObjects, CTDialogsheetImpl.OLEOBJECTS$26, 0, (short)1);
    }
    
    @Override
    public CTOleObjects addNewOleObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObjects target = null;
            target = (CTOleObjects)this.get_store().add_element_user(CTDialogsheetImpl.OLEOBJECTS$26);
            return target;
        }
    }
    
    @Override
    public void unsetOleObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.OLEOBJECTS$26, 0);
        }
    }
    
    @Override
    public CTControls getControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTControls target = null;
            target = (CTControls)this.get_store().find_element_user(CTDialogsheetImpl.CONTROLS$28, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.CONTROLS$28) != 0;
        }
    }
    
    @Override
    public void setControls(final CTControls controls) {
        this.generatedSetterHelperImpl((XmlObject)controls, CTDialogsheetImpl.CONTROLS$28, 0, (short)1);
    }
    
    @Override
    public CTControls addNewControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTControls target = null;
            target = (CTControls)this.get_store().add_element_user(CTDialogsheetImpl.CONTROLS$28);
            return target;
        }
    }
    
    @Override
    public void unsetControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.CONTROLS$28, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTDialogsheetImpl.EXTLST$30, 0);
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
            return this.get_store().count_elements(CTDialogsheetImpl.EXTLST$30) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTDialogsheetImpl.EXTLST$30, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTDialogsheetImpl.EXTLST$30);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDialogsheetImpl.EXTLST$30, 0);
        }
    }
    
    static {
        SHEETPR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetPr");
        SHEETVIEWS$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetViews");
        SHEETFORMATPR$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetFormatPr");
        SHEETPROTECTION$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetProtection");
        CUSTOMSHEETVIEWS$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "customSheetViews");
        PRINTOPTIONS$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "printOptions");
        PAGEMARGINS$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pageMargins");
        PAGESETUP$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pageSetup");
        HEADERFOOTER$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "headerFooter");
        DRAWING$18 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "drawing");
        LEGACYDRAWING$20 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "legacyDrawing");
        LEGACYDRAWINGHF$22 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "legacyDrawingHF");
        DRAWINGHF$24 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "drawingHF");
        OLEOBJECTS$26 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "oleObjects");
        CONTROLS$28 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "controls");
        EXTLST$30 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
