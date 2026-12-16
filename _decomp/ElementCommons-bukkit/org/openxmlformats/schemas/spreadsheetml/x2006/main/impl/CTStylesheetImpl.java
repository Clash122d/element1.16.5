// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColors;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyles;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxfs;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellStyles;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellXfs;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellStyleXfs;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorders;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFills;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFonts;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTNumFmts;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTStylesheet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTStylesheetImpl extends XmlComplexContentImpl implements CTStylesheet
{
    private static final long serialVersionUID = 1L;
    private static final QName NUMFMTS$0;
    private static final QName FONTS$2;
    private static final QName FILLS$4;
    private static final QName BORDERS$6;
    private static final QName CELLSTYLEXFS$8;
    private static final QName CELLXFS$10;
    private static final QName CELLSTYLES$12;
    private static final QName DXFS$14;
    private static final QName TABLESTYLES$16;
    private static final QName COLORS$18;
    private static final QName EXTLST$20;
    
    public CTStylesheetImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNumFmts getNumFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmts target = null;
            target = (CTNumFmts)this.get_store().find_element_user(CTStylesheetImpl.NUMFMTS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.NUMFMTS$0) != 0;
        }
    }
    
    @Override
    public void setNumFmts(final CTNumFmts numFmts) {
        this.generatedSetterHelperImpl(numFmts, CTStylesheetImpl.NUMFMTS$0, 0, (short)1);
    }
    
    @Override
    public CTNumFmts addNewNumFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmts target = null;
            target = (CTNumFmts)this.get_store().add_element_user(CTStylesheetImpl.NUMFMTS$0);
            return target;
        }
    }
    
    @Override
    public void unsetNumFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.NUMFMTS$0, 0);
        }
    }
    
    @Override
    public CTFonts getFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFonts target = null;
            target = (CTFonts)this.get_store().find_element_user(CTStylesheetImpl.FONTS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.FONTS$2) != 0;
        }
    }
    
    @Override
    public void setFonts(final CTFonts fonts) {
        this.generatedSetterHelperImpl(fonts, CTStylesheetImpl.FONTS$2, 0, (short)1);
    }
    
    @Override
    public CTFonts addNewFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFonts target = null;
            target = (CTFonts)this.get_store().add_element_user(CTStylesheetImpl.FONTS$2);
            return target;
        }
    }
    
    @Override
    public void unsetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.FONTS$2, 0);
        }
    }
    
    @Override
    public CTFills getFills() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFills target = null;
            target = (CTFills)this.get_store().find_element_user(CTStylesheetImpl.FILLS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFills() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.FILLS$4) != 0;
        }
    }
    
    @Override
    public void setFills(final CTFills fills) {
        this.generatedSetterHelperImpl(fills, CTStylesheetImpl.FILLS$4, 0, (short)1);
    }
    
    @Override
    public CTFills addNewFills() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFills target = null;
            target = (CTFills)this.get_store().add_element_user(CTStylesheetImpl.FILLS$4);
            return target;
        }
    }
    
    @Override
    public void unsetFills() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.FILLS$4, 0);
        }
    }
    
    @Override
    public CTBorders getBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorders target = null;
            target = (CTBorders)this.get_store().find_element_user(CTStylesheetImpl.BORDERS$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.BORDERS$6) != 0;
        }
    }
    
    @Override
    public void setBorders(final CTBorders borders) {
        this.generatedSetterHelperImpl(borders, CTStylesheetImpl.BORDERS$6, 0, (short)1);
    }
    
    @Override
    public CTBorders addNewBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorders target = null;
            target = (CTBorders)this.get_store().add_element_user(CTStylesheetImpl.BORDERS$6);
            return target;
        }
    }
    
    @Override
    public void unsetBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.BORDERS$6, 0);
        }
    }
    
    @Override
    public CTCellStyleXfs getCellStyleXfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellStyleXfs target = null;
            target = (CTCellStyleXfs)this.get_store().find_element_user(CTStylesheetImpl.CELLSTYLEXFS$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCellStyleXfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.CELLSTYLEXFS$8) != 0;
        }
    }
    
    @Override
    public void setCellStyleXfs(final CTCellStyleXfs cellStyleXfs) {
        this.generatedSetterHelperImpl(cellStyleXfs, CTStylesheetImpl.CELLSTYLEXFS$8, 0, (short)1);
    }
    
    @Override
    public CTCellStyleXfs addNewCellStyleXfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellStyleXfs target = null;
            target = (CTCellStyleXfs)this.get_store().add_element_user(CTStylesheetImpl.CELLSTYLEXFS$8);
            return target;
        }
    }
    
    @Override
    public void unsetCellStyleXfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.CELLSTYLEXFS$8, 0);
        }
    }
    
    @Override
    public CTCellXfs getCellXfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellXfs target = null;
            target = (CTCellXfs)this.get_store().find_element_user(CTStylesheetImpl.CELLXFS$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCellXfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.CELLXFS$10) != 0;
        }
    }
    
    @Override
    public void setCellXfs(final CTCellXfs cellXfs) {
        this.generatedSetterHelperImpl(cellXfs, CTStylesheetImpl.CELLXFS$10, 0, (short)1);
    }
    
    @Override
    public CTCellXfs addNewCellXfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellXfs target = null;
            target = (CTCellXfs)this.get_store().add_element_user(CTStylesheetImpl.CELLXFS$10);
            return target;
        }
    }
    
    @Override
    public void unsetCellXfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.CELLXFS$10, 0);
        }
    }
    
    @Override
    public CTCellStyles getCellStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellStyles target = null;
            target = (CTCellStyles)this.get_store().find_element_user(CTStylesheetImpl.CELLSTYLES$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCellStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.CELLSTYLES$12) != 0;
        }
    }
    
    @Override
    public void setCellStyles(final CTCellStyles cellStyles) {
        this.generatedSetterHelperImpl((XmlObject)cellStyles, CTStylesheetImpl.CELLSTYLES$12, 0, (short)1);
    }
    
    @Override
    public CTCellStyles addNewCellStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellStyles target = null;
            target = (CTCellStyles)this.get_store().add_element_user(CTStylesheetImpl.CELLSTYLES$12);
            return target;
        }
    }
    
    @Override
    public void unsetCellStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.CELLSTYLES$12, 0);
        }
    }
    
    @Override
    public CTDxfs getDxfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDxfs target = null;
            target = (CTDxfs)this.get_store().find_element_user(CTStylesheetImpl.DXFS$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDxfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.DXFS$14) != 0;
        }
    }
    
    @Override
    public void setDxfs(final CTDxfs dxfs) {
        this.generatedSetterHelperImpl(dxfs, CTStylesheetImpl.DXFS$14, 0, (short)1);
    }
    
    @Override
    public CTDxfs addNewDxfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDxfs target = null;
            target = (CTDxfs)this.get_store().add_element_user(CTStylesheetImpl.DXFS$14);
            return target;
        }
    }
    
    @Override
    public void unsetDxfs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.DXFS$14, 0);
        }
    }
    
    @Override
    public CTTableStyles getTableStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyles target = null;
            target = (CTTableStyles)this.get_store().find_element_user(CTStylesheetImpl.TABLESTYLES$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTableStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.TABLESTYLES$16) != 0;
        }
    }
    
    @Override
    public void setTableStyles(final CTTableStyles tableStyles) {
        this.generatedSetterHelperImpl(tableStyles, CTStylesheetImpl.TABLESTYLES$16, 0, (short)1);
    }
    
    @Override
    public CTTableStyles addNewTableStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyles target = null;
            target = (CTTableStyles)this.get_store().add_element_user(CTStylesheetImpl.TABLESTYLES$16);
            return target;
        }
    }
    
    @Override
    public void unsetTableStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.TABLESTYLES$16, 0);
        }
    }
    
    @Override
    public CTColors getColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColors target = null;
            target = (CTColors)this.get_store().find_element_user(CTStylesheetImpl.COLORS$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStylesheetImpl.COLORS$18) != 0;
        }
    }
    
    @Override
    public void setColors(final CTColors colors) {
        this.generatedSetterHelperImpl(colors, CTStylesheetImpl.COLORS$18, 0, (short)1);
    }
    
    @Override
    public CTColors addNewColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColors target = null;
            target = (CTColors)this.get_store().add_element_user(CTStylesheetImpl.COLORS$18);
            return target;
        }
    }
    
    @Override
    public void unsetColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.COLORS$18, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTStylesheetImpl.EXTLST$20, 0);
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
            return this.get_store().count_elements(CTStylesheetImpl.EXTLST$20) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTStylesheetImpl.EXTLST$20, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTStylesheetImpl.EXTLST$20);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStylesheetImpl.EXTLST$20, 0);
        }
    }
    
    static {
        NUMFMTS$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "numFmts");
        FONTS$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "fonts");
        FILLS$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "fills");
        BORDERS$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "borders");
        CELLSTYLEXFS$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cellStyleXfs");
        CELLXFS$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cellXfs");
        CELLSTYLES$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cellStyles");
        DXFS$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dxfs");
        TABLESTYLES$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tableStyles");
        COLORS$18 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "colors");
        EXTLST$20 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
