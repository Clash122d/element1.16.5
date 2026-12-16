// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblLook;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblCellMar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblLayoutType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblBorders;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTJcTable;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblOverlap;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPPr;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPrBase;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTblPrBaseImpl extends XmlComplexContentImpl implements CTTblPrBase
{
    private static final long serialVersionUID = 1L;
    private static final QName TBLSTYLE$0;
    private static final QName TBLPPR$2;
    private static final QName TBLOVERLAP$4;
    private static final QName BIDIVISUAL$6;
    private static final QName TBLSTYLEROWBANDSIZE$8;
    private static final QName TBLSTYLECOLBANDSIZE$10;
    private static final QName TBLW$12;
    private static final QName JC$14;
    private static final QName TBLCELLSPACING$16;
    private static final QName TBLIND$18;
    private static final QName TBLBORDERS$20;
    private static final QName SHD$22;
    private static final QName TBLLAYOUT$24;
    private static final QName TBLCELLMAR$26;
    private static final QName TBLLOOK$28;
    private static final QName TBLCAPTION$30;
    private static final QName TBLDESCRIPTION$32;
    
    public CTTblPrBaseImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTString getTblStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTTblPrBaseImpl.TBLSTYLE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLSTYLE$0) != 0;
        }
    }
    
    @Override
    public void setTblStyle(final CTString tblStyle) {
        this.generatedSetterHelperImpl(tblStyle, CTTblPrBaseImpl.TBLSTYLE$0, 0, (short)1);
    }
    
    @Override
    public CTString addNewTblStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTTblPrBaseImpl.TBLSTYLE$0);
            return target;
        }
    }
    
    @Override
    public void unsetTblStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLSTYLE$0, 0);
        }
    }
    
    @Override
    public CTTblPPr getTblpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblPPr target = null;
            target = (CTTblPPr)this.get_store().find_element_user(CTTblPrBaseImpl.TBLPPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLPPR$2) != 0;
        }
    }
    
    @Override
    public void setTblpPr(final CTTblPPr tblpPr) {
        this.generatedSetterHelperImpl((XmlObject)tblpPr, CTTblPrBaseImpl.TBLPPR$2, 0, (short)1);
    }
    
    @Override
    public CTTblPPr addNewTblpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblPPr target = null;
            target = (CTTblPPr)this.get_store().add_element_user(CTTblPrBaseImpl.TBLPPR$2);
            return target;
        }
    }
    
    @Override
    public void unsetTblpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLPPR$2, 0);
        }
    }
    
    @Override
    public CTTblOverlap getTblOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblOverlap target = null;
            target = (CTTblOverlap)this.get_store().find_element_user(CTTblPrBaseImpl.TBLOVERLAP$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLOVERLAP$4) != 0;
        }
    }
    
    @Override
    public void setTblOverlap(final CTTblOverlap tblOverlap) {
        this.generatedSetterHelperImpl((XmlObject)tblOverlap, CTTblPrBaseImpl.TBLOVERLAP$4, 0, (short)1);
    }
    
    @Override
    public CTTblOverlap addNewTblOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblOverlap target = null;
            target = (CTTblOverlap)this.get_store().add_element_user(CTTblPrBaseImpl.TBLOVERLAP$4);
            return target;
        }
    }
    
    @Override
    public void unsetTblOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLOVERLAP$4, 0);
        }
    }
    
    @Override
    public CTOnOff getBidiVisual() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTTblPrBaseImpl.BIDIVISUAL$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBidiVisual() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.BIDIVISUAL$6) != 0;
        }
    }
    
    @Override
    public void setBidiVisual(final CTOnOff bidiVisual) {
        this.generatedSetterHelperImpl(bidiVisual, CTTblPrBaseImpl.BIDIVISUAL$6, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewBidiVisual() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTTblPrBaseImpl.BIDIVISUAL$6);
            return target;
        }
    }
    
    @Override
    public void unsetBidiVisual() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.BIDIVISUAL$6, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getTblStyleRowBandSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTTblPrBaseImpl.TBLSTYLEROWBANDSIZE$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblStyleRowBandSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLSTYLEROWBANDSIZE$8) != 0;
        }
    }
    
    @Override
    public void setTblStyleRowBandSize(final CTDecimalNumber tblStyleRowBandSize) {
        this.generatedSetterHelperImpl(tblStyleRowBandSize, CTTblPrBaseImpl.TBLSTYLEROWBANDSIZE$8, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewTblStyleRowBandSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTTblPrBaseImpl.TBLSTYLEROWBANDSIZE$8);
            return target;
        }
    }
    
    @Override
    public void unsetTblStyleRowBandSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLSTYLEROWBANDSIZE$8, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getTblStyleColBandSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTTblPrBaseImpl.TBLSTYLECOLBANDSIZE$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblStyleColBandSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLSTYLECOLBANDSIZE$10) != 0;
        }
    }
    
    @Override
    public void setTblStyleColBandSize(final CTDecimalNumber tblStyleColBandSize) {
        this.generatedSetterHelperImpl(tblStyleColBandSize, CTTblPrBaseImpl.TBLSTYLECOLBANDSIZE$10, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewTblStyleColBandSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTTblPrBaseImpl.TBLSTYLECOLBANDSIZE$10);
            return target;
        }
    }
    
    @Override
    public void unsetTblStyleColBandSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLSTYLECOLBANDSIZE$10, 0);
        }
    }
    
    @Override
    public CTTblWidth getTblW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblPrBaseImpl.TBLW$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLW$12) != 0;
        }
    }
    
    @Override
    public void setTblW(final CTTblWidth tblW) {
        this.generatedSetterHelperImpl(tblW, CTTblPrBaseImpl.TBLW$12, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewTblW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblPrBaseImpl.TBLW$12);
            return target;
        }
    }
    
    @Override
    public void unsetTblW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLW$12, 0);
        }
    }
    
    @Override
    public CTJcTable getJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJcTable target = null;
            target = (CTJcTable)this.get_store().find_element_user(CTTblPrBaseImpl.JC$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.JC$14) != 0;
        }
    }
    
    @Override
    public void setJc(final CTJcTable jc) {
        this.generatedSetterHelperImpl(jc, CTTblPrBaseImpl.JC$14, 0, (short)1);
    }
    
    @Override
    public CTJcTable addNewJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJcTable target = null;
            target = (CTJcTable)this.get_store().add_element_user(CTTblPrBaseImpl.JC$14);
            return target;
        }
    }
    
    @Override
    public void unsetJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.JC$14, 0);
        }
    }
    
    @Override
    public CTTblWidth getTblCellSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblPrBaseImpl.TBLCELLSPACING$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblCellSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLCELLSPACING$16) != 0;
        }
    }
    
    @Override
    public void setTblCellSpacing(final CTTblWidth tblCellSpacing) {
        this.generatedSetterHelperImpl(tblCellSpacing, CTTblPrBaseImpl.TBLCELLSPACING$16, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewTblCellSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblPrBaseImpl.TBLCELLSPACING$16);
            return target;
        }
    }
    
    @Override
    public void unsetTblCellSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLCELLSPACING$16, 0);
        }
    }
    
    @Override
    public CTTblWidth getTblInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblPrBaseImpl.TBLIND$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLIND$18) != 0;
        }
    }
    
    @Override
    public void setTblInd(final CTTblWidth tblInd) {
        this.generatedSetterHelperImpl(tblInd, CTTblPrBaseImpl.TBLIND$18, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewTblInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblPrBaseImpl.TBLIND$18);
            return target;
        }
    }
    
    @Override
    public void unsetTblInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLIND$18, 0);
        }
    }
    
    @Override
    public CTTblBorders getTblBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblBorders target = null;
            target = (CTTblBorders)this.get_store().find_element_user(CTTblPrBaseImpl.TBLBORDERS$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLBORDERS$20) != 0;
        }
    }
    
    @Override
    public void setTblBorders(final CTTblBorders tblBorders) {
        this.generatedSetterHelperImpl(tblBorders, CTTblPrBaseImpl.TBLBORDERS$20, 0, (short)1);
    }
    
    @Override
    public CTTblBorders addNewTblBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblBorders target = null;
            target = (CTTblBorders)this.get_store().add_element_user(CTTblPrBaseImpl.TBLBORDERS$20);
            return target;
        }
    }
    
    @Override
    public void unsetTblBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLBORDERS$20, 0);
        }
    }
    
    @Override
    public CTShd getShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().find_element_user(CTTblPrBaseImpl.SHD$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.SHD$22) != 0;
        }
    }
    
    @Override
    public void setShd(final CTShd shd) {
        this.generatedSetterHelperImpl(shd, CTTblPrBaseImpl.SHD$22, 0, (short)1);
    }
    
    @Override
    public CTShd addNewShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().add_element_user(CTTblPrBaseImpl.SHD$22);
            return target;
        }
    }
    
    @Override
    public void unsetShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.SHD$22, 0);
        }
    }
    
    @Override
    public CTTblLayoutType getTblLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblLayoutType target = null;
            target = (CTTblLayoutType)this.get_store().find_element_user(CTTblPrBaseImpl.TBLLAYOUT$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLLAYOUT$24) != 0;
        }
    }
    
    @Override
    public void setTblLayout(final CTTblLayoutType tblLayout) {
        this.generatedSetterHelperImpl(tblLayout, CTTblPrBaseImpl.TBLLAYOUT$24, 0, (short)1);
    }
    
    @Override
    public CTTblLayoutType addNewTblLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblLayoutType target = null;
            target = (CTTblLayoutType)this.get_store().add_element_user(CTTblPrBaseImpl.TBLLAYOUT$24);
            return target;
        }
    }
    
    @Override
    public void unsetTblLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLLAYOUT$24, 0);
        }
    }
    
    @Override
    public CTTblCellMar getTblCellMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblCellMar target = null;
            target = (CTTblCellMar)this.get_store().find_element_user(CTTblPrBaseImpl.TBLCELLMAR$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblCellMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLCELLMAR$26) != 0;
        }
    }
    
    @Override
    public void setTblCellMar(final CTTblCellMar tblCellMar) {
        this.generatedSetterHelperImpl(tblCellMar, CTTblPrBaseImpl.TBLCELLMAR$26, 0, (short)1);
    }
    
    @Override
    public CTTblCellMar addNewTblCellMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblCellMar target = null;
            target = (CTTblCellMar)this.get_store().add_element_user(CTTblPrBaseImpl.TBLCELLMAR$26);
            return target;
        }
    }
    
    @Override
    public void unsetTblCellMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLCELLMAR$26, 0);
        }
    }
    
    @Override
    public CTTblLook getTblLook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblLook target = null;
            target = (CTTblLook)this.get_store().find_element_user(CTTblPrBaseImpl.TBLLOOK$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblLook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLLOOK$28) != 0;
        }
    }
    
    @Override
    public void setTblLook(final CTTblLook tblLook) {
        this.generatedSetterHelperImpl((XmlObject)tblLook, CTTblPrBaseImpl.TBLLOOK$28, 0, (short)1);
    }
    
    @Override
    public CTTblLook addNewTblLook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblLook target = null;
            target = (CTTblLook)this.get_store().add_element_user(CTTblPrBaseImpl.TBLLOOK$28);
            return target;
        }
    }
    
    @Override
    public void unsetTblLook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLLOOK$28, 0);
        }
    }
    
    @Override
    public CTString getTblCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTTblPrBaseImpl.TBLCAPTION$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLCAPTION$30) != 0;
        }
    }
    
    @Override
    public void setTblCaption(final CTString tblCaption) {
        this.generatedSetterHelperImpl(tblCaption, CTTblPrBaseImpl.TBLCAPTION$30, 0, (short)1);
    }
    
    @Override
    public CTString addNewTblCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTTblPrBaseImpl.TBLCAPTION$30);
            return target;
        }
    }
    
    @Override
    public void unsetTblCaption() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLCAPTION$30, 0);
        }
    }
    
    @Override
    public CTString getTblDescription() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTTblPrBaseImpl.TBLDESCRIPTION$32, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblDescription() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTblPrBaseImpl.TBLDESCRIPTION$32) != 0;
        }
    }
    
    @Override
    public void setTblDescription(final CTString tblDescription) {
        this.generatedSetterHelperImpl(tblDescription, CTTblPrBaseImpl.TBLDESCRIPTION$32, 0, (short)1);
    }
    
    @Override
    public CTString addNewTblDescription() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTTblPrBaseImpl.TBLDESCRIPTION$32);
            return target;
        }
    }
    
    @Override
    public void unsetTblDescription() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrBaseImpl.TBLDESCRIPTION$32, 0);
        }
    }
    
    static {
        TBLSTYLE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblStyle");
        TBLPPR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblpPr");
        TBLOVERLAP$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblOverlap");
        BIDIVISUAL$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bidiVisual");
        TBLSTYLEROWBANDSIZE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblStyleRowBandSize");
        TBLSTYLECOLBANDSIZE$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblStyleColBandSize");
        TBLW$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblW");
        JC$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "jc");
        TBLCELLSPACING$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblCellSpacing");
        TBLIND$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblInd");
        TBLBORDERS$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblBorders");
        SHD$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shd");
        TBLLAYOUT$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblLayout");
        TBLCELLMAR$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblCellMar");
        TBLLOOK$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblLook");
        TBLCAPTION$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblCaption");
        TBLDESCRIPTION$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblDescription");
    }
}
