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
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPrExBase;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTblPrExBaseImpl extends XmlComplexContentImpl implements CTTblPrExBase
{
    private static final long serialVersionUID = 1L;
    private static final QName TBLW$0;
    private static final QName JC$2;
    private static final QName TBLCELLSPACING$4;
    private static final QName TBLIND$6;
    private static final QName TBLBORDERS$8;
    private static final QName SHD$10;
    private static final QName TBLLAYOUT$12;
    private static final QName TBLCELLMAR$14;
    private static final QName TBLLOOK$16;
    
    public CTTblPrExBaseImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTblWidth getTblW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblPrExBaseImpl.TBLW$0, 0);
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
            return this.get_store().count_elements(CTTblPrExBaseImpl.TBLW$0) != 0;
        }
    }
    
    @Override
    public void setTblW(final CTTblWidth tblW) {
        this.generatedSetterHelperImpl(tblW, CTTblPrExBaseImpl.TBLW$0, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewTblW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblPrExBaseImpl.TBLW$0);
            return target;
        }
    }
    
    @Override
    public void unsetTblW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrExBaseImpl.TBLW$0, 0);
        }
    }
    
    @Override
    public CTJcTable getJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJcTable target = null;
            target = (CTJcTable)this.get_store().find_element_user(CTTblPrExBaseImpl.JC$2, 0);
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
            return this.get_store().count_elements(CTTblPrExBaseImpl.JC$2) != 0;
        }
    }
    
    @Override
    public void setJc(final CTJcTable jc) {
        this.generatedSetterHelperImpl(jc, CTTblPrExBaseImpl.JC$2, 0, (short)1);
    }
    
    @Override
    public CTJcTable addNewJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJcTable target = null;
            target = (CTJcTable)this.get_store().add_element_user(CTTblPrExBaseImpl.JC$2);
            return target;
        }
    }
    
    @Override
    public void unsetJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrExBaseImpl.JC$2, 0);
        }
    }
    
    @Override
    public CTTblWidth getTblCellSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblPrExBaseImpl.TBLCELLSPACING$4, 0);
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
            return this.get_store().count_elements(CTTblPrExBaseImpl.TBLCELLSPACING$4) != 0;
        }
    }
    
    @Override
    public void setTblCellSpacing(final CTTblWidth tblCellSpacing) {
        this.generatedSetterHelperImpl(tblCellSpacing, CTTblPrExBaseImpl.TBLCELLSPACING$4, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewTblCellSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblPrExBaseImpl.TBLCELLSPACING$4);
            return target;
        }
    }
    
    @Override
    public void unsetTblCellSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrExBaseImpl.TBLCELLSPACING$4, 0);
        }
    }
    
    @Override
    public CTTblWidth getTblInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTblPrExBaseImpl.TBLIND$6, 0);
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
            return this.get_store().count_elements(CTTblPrExBaseImpl.TBLIND$6) != 0;
        }
    }
    
    @Override
    public void setTblInd(final CTTblWidth tblInd) {
        this.generatedSetterHelperImpl(tblInd, CTTblPrExBaseImpl.TBLIND$6, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewTblInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTblPrExBaseImpl.TBLIND$6);
            return target;
        }
    }
    
    @Override
    public void unsetTblInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrExBaseImpl.TBLIND$6, 0);
        }
    }
    
    @Override
    public CTTblBorders getTblBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblBorders target = null;
            target = (CTTblBorders)this.get_store().find_element_user(CTTblPrExBaseImpl.TBLBORDERS$8, 0);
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
            return this.get_store().count_elements(CTTblPrExBaseImpl.TBLBORDERS$8) != 0;
        }
    }
    
    @Override
    public void setTblBorders(final CTTblBorders tblBorders) {
        this.generatedSetterHelperImpl(tblBorders, CTTblPrExBaseImpl.TBLBORDERS$8, 0, (short)1);
    }
    
    @Override
    public CTTblBorders addNewTblBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblBorders target = null;
            target = (CTTblBorders)this.get_store().add_element_user(CTTblPrExBaseImpl.TBLBORDERS$8);
            return target;
        }
    }
    
    @Override
    public void unsetTblBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrExBaseImpl.TBLBORDERS$8, 0);
        }
    }
    
    @Override
    public CTShd getShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().find_element_user(CTTblPrExBaseImpl.SHD$10, 0);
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
            return this.get_store().count_elements(CTTblPrExBaseImpl.SHD$10) != 0;
        }
    }
    
    @Override
    public void setShd(final CTShd shd) {
        this.generatedSetterHelperImpl(shd, CTTblPrExBaseImpl.SHD$10, 0, (short)1);
    }
    
    @Override
    public CTShd addNewShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().add_element_user(CTTblPrExBaseImpl.SHD$10);
            return target;
        }
    }
    
    @Override
    public void unsetShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrExBaseImpl.SHD$10, 0);
        }
    }
    
    @Override
    public CTTblLayoutType getTblLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblLayoutType target = null;
            target = (CTTblLayoutType)this.get_store().find_element_user(CTTblPrExBaseImpl.TBLLAYOUT$12, 0);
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
            return this.get_store().count_elements(CTTblPrExBaseImpl.TBLLAYOUT$12) != 0;
        }
    }
    
    @Override
    public void setTblLayout(final CTTblLayoutType tblLayout) {
        this.generatedSetterHelperImpl(tblLayout, CTTblPrExBaseImpl.TBLLAYOUT$12, 0, (short)1);
    }
    
    @Override
    public CTTblLayoutType addNewTblLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblLayoutType target = null;
            target = (CTTblLayoutType)this.get_store().add_element_user(CTTblPrExBaseImpl.TBLLAYOUT$12);
            return target;
        }
    }
    
    @Override
    public void unsetTblLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrExBaseImpl.TBLLAYOUT$12, 0);
        }
    }
    
    @Override
    public CTTblCellMar getTblCellMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblCellMar target = null;
            target = (CTTblCellMar)this.get_store().find_element_user(CTTblPrExBaseImpl.TBLCELLMAR$14, 0);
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
            return this.get_store().count_elements(CTTblPrExBaseImpl.TBLCELLMAR$14) != 0;
        }
    }
    
    @Override
    public void setTblCellMar(final CTTblCellMar tblCellMar) {
        this.generatedSetterHelperImpl(tblCellMar, CTTblPrExBaseImpl.TBLCELLMAR$14, 0, (short)1);
    }
    
    @Override
    public CTTblCellMar addNewTblCellMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblCellMar target = null;
            target = (CTTblCellMar)this.get_store().add_element_user(CTTblPrExBaseImpl.TBLCELLMAR$14);
            return target;
        }
    }
    
    @Override
    public void unsetTblCellMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrExBaseImpl.TBLCELLMAR$14, 0);
        }
    }
    
    @Override
    public CTTblLook getTblLook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblLook target = null;
            target = (CTTblLook)this.get_store().find_element_user(CTTblPrExBaseImpl.TBLLOOK$16, 0);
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
            return this.get_store().count_elements(CTTblPrExBaseImpl.TBLLOOK$16) != 0;
        }
    }
    
    @Override
    public void setTblLook(final CTTblLook tblLook) {
        this.generatedSetterHelperImpl((XmlObject)tblLook, CTTblPrExBaseImpl.TBLLOOK$16, 0, (short)1);
    }
    
    @Override
    public CTTblLook addNewTblLook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblLook target = null;
            target = (CTTblLook)this.get_store().add_element_user(CTTblPrExBaseImpl.TBLLOOK$16);
            return target;
        }
    }
    
    @Override
    public void unsetTblLook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblPrExBaseImpl.TBLLOOK$16, 0);
        }
    }
    
    static {
        TBLW$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblW");
        JC$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "jc");
        TBLCELLSPACING$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblCellSpacing");
        TBLIND$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblInd");
        TBLBORDERS$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblBorders");
        SHD$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shd");
        TBLLAYOUT$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblLayout");
        TBLCELLMAR$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblCellMar");
        TBLLOOK$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblLook");
    }
}
