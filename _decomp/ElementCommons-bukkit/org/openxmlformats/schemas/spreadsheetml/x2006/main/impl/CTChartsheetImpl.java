// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWebPublishItems;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetBackgroundPicture;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDrawingHF;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTLegacyDrawing;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDrawing;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHeaderFooter;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCsPageSetup;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageMargins;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCustomChartsheetViews;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTChartsheetProtection;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTChartsheetViews;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTChartsheetPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTChartsheet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTChartsheetImpl extends XmlComplexContentImpl implements CTChartsheet
{
    private static final long serialVersionUID = 1L;
    private static final QName SHEETPR$0;
    private static final QName SHEETVIEWS$2;
    private static final QName SHEETPROTECTION$4;
    private static final QName CUSTOMSHEETVIEWS$6;
    private static final QName PAGEMARGINS$8;
    private static final QName PAGESETUP$10;
    private static final QName HEADERFOOTER$12;
    private static final QName DRAWING$14;
    private static final QName LEGACYDRAWING$16;
    private static final QName LEGACYDRAWINGHF$18;
    private static final QName DRAWINGHF$20;
    private static final QName PICTURE$22;
    private static final QName WEBPUBLISHITEMS$24;
    private static final QName EXTLST$26;
    
    public CTChartsheetImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTChartsheetPr getSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartsheetPr target = null;
            target = (CTChartsheetPr)this.get_store().find_element_user(CTChartsheetImpl.SHEETPR$0, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.SHEETPR$0) != 0;
        }
    }
    
    @Override
    public void setSheetPr(final CTChartsheetPr sheetPr) {
        this.generatedSetterHelperImpl((XmlObject)sheetPr, CTChartsheetImpl.SHEETPR$0, 0, (short)1);
    }
    
    @Override
    public CTChartsheetPr addNewSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartsheetPr target = null;
            target = (CTChartsheetPr)this.get_store().add_element_user(CTChartsheetImpl.SHEETPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetSheetPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.SHEETPR$0, 0);
        }
    }
    
    @Override
    public CTChartsheetViews getSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartsheetViews target = null;
            target = (CTChartsheetViews)this.get_store().find_element_user(CTChartsheetImpl.SHEETVIEWS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSheetViews(final CTChartsheetViews sheetViews) {
        this.generatedSetterHelperImpl((XmlObject)sheetViews, CTChartsheetImpl.SHEETVIEWS$2, 0, (short)1);
    }
    
    @Override
    public CTChartsheetViews addNewSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartsheetViews target = null;
            target = (CTChartsheetViews)this.get_store().add_element_user(CTChartsheetImpl.SHEETVIEWS$2);
            return target;
        }
    }
    
    @Override
    public CTChartsheetProtection getSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartsheetProtection target = null;
            target = (CTChartsheetProtection)this.get_store().find_element_user(CTChartsheetImpl.SHEETPROTECTION$4, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.SHEETPROTECTION$4) != 0;
        }
    }
    
    @Override
    public void setSheetProtection(final CTChartsheetProtection sheetProtection) {
        this.generatedSetterHelperImpl((XmlObject)sheetProtection, CTChartsheetImpl.SHEETPROTECTION$4, 0, (short)1);
    }
    
    @Override
    public CTChartsheetProtection addNewSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartsheetProtection target = null;
            target = (CTChartsheetProtection)this.get_store().add_element_user(CTChartsheetImpl.SHEETPROTECTION$4);
            return target;
        }
    }
    
    @Override
    public void unsetSheetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.SHEETPROTECTION$4, 0);
        }
    }
    
    @Override
    public CTCustomChartsheetViews getCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomChartsheetViews target = null;
            target = (CTCustomChartsheetViews)this.get_store().find_element_user(CTChartsheetImpl.CUSTOMSHEETVIEWS$6, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.CUSTOMSHEETVIEWS$6) != 0;
        }
    }
    
    @Override
    public void setCustomSheetViews(final CTCustomChartsheetViews customSheetViews) {
        this.generatedSetterHelperImpl((XmlObject)customSheetViews, CTChartsheetImpl.CUSTOMSHEETVIEWS$6, 0, (short)1);
    }
    
    @Override
    public CTCustomChartsheetViews addNewCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomChartsheetViews target = null;
            target = (CTCustomChartsheetViews)this.get_store().add_element_user(CTChartsheetImpl.CUSTOMSHEETVIEWS$6);
            return target;
        }
    }
    
    @Override
    public void unsetCustomSheetViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.CUSTOMSHEETVIEWS$6, 0);
        }
    }
    
    @Override
    public CTPageMargins getPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMargins target = null;
            target = (CTPageMargins)this.get_store().find_element_user(CTChartsheetImpl.PAGEMARGINS$8, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.PAGEMARGINS$8) != 0;
        }
    }
    
    @Override
    public void setPageMargins(final CTPageMargins pageMargins) {
        this.generatedSetterHelperImpl(pageMargins, CTChartsheetImpl.PAGEMARGINS$8, 0, (short)1);
    }
    
    @Override
    public CTPageMargins addNewPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMargins target = null;
            target = (CTPageMargins)this.get_store().add_element_user(CTChartsheetImpl.PAGEMARGINS$8);
            return target;
        }
    }
    
    @Override
    public void unsetPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.PAGEMARGINS$8, 0);
        }
    }
    
    @Override
    public CTCsPageSetup getPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCsPageSetup target = null;
            target = (CTCsPageSetup)this.get_store().find_element_user(CTChartsheetImpl.PAGESETUP$10, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.PAGESETUP$10) != 0;
        }
    }
    
    @Override
    public void setPageSetup(final CTCsPageSetup pageSetup) {
        this.generatedSetterHelperImpl((XmlObject)pageSetup, CTChartsheetImpl.PAGESETUP$10, 0, (short)1);
    }
    
    @Override
    public CTCsPageSetup addNewPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCsPageSetup target = null;
            target = (CTCsPageSetup)this.get_store().add_element_user(CTChartsheetImpl.PAGESETUP$10);
            return target;
        }
    }
    
    @Override
    public void unsetPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.PAGESETUP$10, 0);
        }
    }
    
    @Override
    public CTHeaderFooter getHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().find_element_user(CTChartsheetImpl.HEADERFOOTER$12, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.HEADERFOOTER$12) != 0;
        }
    }
    
    @Override
    public void setHeaderFooter(final CTHeaderFooter headerFooter) {
        this.generatedSetterHelperImpl(headerFooter, CTChartsheetImpl.HEADERFOOTER$12, 0, (short)1);
    }
    
    @Override
    public CTHeaderFooter addNewHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().add_element_user(CTChartsheetImpl.HEADERFOOTER$12);
            return target;
        }
    }
    
    @Override
    public void unsetHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.HEADERFOOTER$12, 0);
        }
    }
    
    @Override
    public CTDrawing getDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().find_element_user(CTChartsheetImpl.DRAWING$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setDrawing(final CTDrawing drawing) {
        this.generatedSetterHelperImpl(drawing, CTChartsheetImpl.DRAWING$14, 0, (short)1);
    }
    
    @Override
    public CTDrawing addNewDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().add_element_user(CTChartsheetImpl.DRAWING$14);
            return target;
        }
    }
    
    @Override
    public CTLegacyDrawing getLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().find_element_user(CTChartsheetImpl.LEGACYDRAWING$16, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.LEGACYDRAWING$16) != 0;
        }
    }
    
    @Override
    public void setLegacyDrawing(final CTLegacyDrawing legacyDrawing) {
        this.generatedSetterHelperImpl(legacyDrawing, CTChartsheetImpl.LEGACYDRAWING$16, 0, (short)1);
    }
    
    @Override
    public CTLegacyDrawing addNewLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().add_element_user(CTChartsheetImpl.LEGACYDRAWING$16);
            return target;
        }
    }
    
    @Override
    public void unsetLegacyDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.LEGACYDRAWING$16, 0);
        }
    }
    
    @Override
    public CTLegacyDrawing getLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().find_element_user(CTChartsheetImpl.LEGACYDRAWINGHF$18, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.LEGACYDRAWINGHF$18) != 0;
        }
    }
    
    @Override
    public void setLegacyDrawingHF(final CTLegacyDrawing legacyDrawingHF) {
        this.generatedSetterHelperImpl(legacyDrawingHF, CTChartsheetImpl.LEGACYDRAWINGHF$18, 0, (short)1);
    }
    
    @Override
    public CTLegacyDrawing addNewLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegacyDrawing target = null;
            target = (CTLegacyDrawing)this.get_store().add_element_user(CTChartsheetImpl.LEGACYDRAWINGHF$18);
            return target;
        }
    }
    
    @Override
    public void unsetLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.LEGACYDRAWINGHF$18, 0);
        }
    }
    
    @Override
    public CTDrawingHF getDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawingHF target = null;
            target = (CTDrawingHF)this.get_store().find_element_user(CTChartsheetImpl.DRAWINGHF$20, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.DRAWINGHF$20) != 0;
        }
    }
    
    @Override
    public void setDrawingHF(final CTDrawingHF drawingHF) {
        this.generatedSetterHelperImpl((XmlObject)drawingHF, CTChartsheetImpl.DRAWINGHF$20, 0, (short)1);
    }
    
    @Override
    public CTDrawingHF addNewDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawingHF target = null;
            target = (CTDrawingHF)this.get_store().add_element_user(CTChartsheetImpl.DRAWINGHF$20);
            return target;
        }
    }
    
    @Override
    public void unsetDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.DRAWINGHF$20, 0);
        }
    }
    
    @Override
    public CTSheetBackgroundPicture getPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetBackgroundPicture target = null;
            target = (CTSheetBackgroundPicture)this.get_store().find_element_user(CTChartsheetImpl.PICTURE$22, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.PICTURE$22) != 0;
        }
    }
    
    @Override
    public void setPicture(final CTSheetBackgroundPicture picture) {
        this.generatedSetterHelperImpl((XmlObject)picture, CTChartsheetImpl.PICTURE$22, 0, (short)1);
    }
    
    @Override
    public CTSheetBackgroundPicture addNewPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetBackgroundPicture target = null;
            target = (CTSheetBackgroundPicture)this.get_store().add_element_user(CTChartsheetImpl.PICTURE$22);
            return target;
        }
    }
    
    @Override
    public void unsetPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.PICTURE$22, 0);
        }
    }
    
    @Override
    public CTWebPublishItems getWebPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWebPublishItems target = null;
            target = (CTWebPublishItems)this.get_store().find_element_user(CTChartsheetImpl.WEBPUBLISHITEMS$24, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.WEBPUBLISHITEMS$24) != 0;
        }
    }
    
    @Override
    public void setWebPublishItems(final CTWebPublishItems webPublishItems) {
        this.generatedSetterHelperImpl((XmlObject)webPublishItems, CTChartsheetImpl.WEBPUBLISHITEMS$24, 0, (short)1);
    }
    
    @Override
    public CTWebPublishItems addNewWebPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWebPublishItems target = null;
            target = (CTWebPublishItems)this.get_store().add_element_user(CTChartsheetImpl.WEBPUBLISHITEMS$24);
            return target;
        }
    }
    
    @Override
    public void unsetWebPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.WEBPUBLISHITEMS$24, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTChartsheetImpl.EXTLST$26, 0);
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
            return this.get_store().count_elements(CTChartsheetImpl.EXTLST$26) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTChartsheetImpl.EXTLST$26, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTChartsheetImpl.EXTLST$26);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartsheetImpl.EXTLST$26, 0);
        }
    }
    
    static {
        SHEETPR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetPr");
        SHEETVIEWS$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetViews");
        SHEETPROTECTION$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetProtection");
        CUSTOMSHEETVIEWS$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "customSheetViews");
        PAGEMARGINS$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pageMargins");
        PAGESETUP$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pageSetup");
        HEADERFOOTER$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "headerFooter");
        DRAWING$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "drawing");
        LEGACYDRAWING$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "legacyDrawing");
        LEGACYDRAWINGHF$18 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "legacyDrawingHF");
        DRAWINGHF$20 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "drawingHF");
        PICTURE$22 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "picture");
        WEBPUBLISHITEMS$24 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "webPublishItems");
        EXTLST$26 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
