// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHeaders;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVerticalJc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextDirection;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcMar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcBorders;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCnf;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPrBase;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTcPrBaseImpl extends XmlComplexContentImpl implements CTTcPrBase
{
    private static final long serialVersionUID = 1L;
    private static final QName CNFSTYLE$0;
    private static final QName TCW$2;
    private static final QName GRIDSPAN$4;
    private static final QName HMERGE$6;
    private static final QName VMERGE$8;
    private static final QName TCBORDERS$10;
    private static final QName SHD$12;
    private static final QName NOWRAP$14;
    private static final QName TCMAR$16;
    private static final QName TEXTDIRECTION$18;
    private static final QName TCFITTEXT$20;
    private static final QName VALIGN$22;
    private static final QName HIDEMARK$24;
    private static final QName HEADERS$26;
    
    public CTTcPrBaseImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCnf getCnfStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCnf target = null;
            target = (CTCnf)this.get_store().find_element_user(CTTcPrBaseImpl.CNFSTYLE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCnfStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.CNFSTYLE$0) != 0;
        }
    }
    
    @Override
    public void setCnfStyle(final CTCnf cnfStyle) {
        this.generatedSetterHelperImpl((XmlObject)cnfStyle, CTTcPrBaseImpl.CNFSTYLE$0, 0, (short)1);
    }
    
    @Override
    public CTCnf addNewCnfStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCnf target = null;
            target = (CTCnf)this.get_store().add_element_user(CTTcPrBaseImpl.CNFSTYLE$0);
            return target;
        }
    }
    
    @Override
    public void unsetCnfStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.CNFSTYLE$0, 0);
        }
    }
    
    @Override
    public CTTblWidth getTcW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTcPrBaseImpl.TCW$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.TCW$2) != 0;
        }
    }
    
    @Override
    public void setTcW(final CTTblWidth tcW) {
        this.generatedSetterHelperImpl(tcW, CTTcPrBaseImpl.TCW$2, 0, (short)1);
    }
    
    @Override
    public CTTblWidth addNewTcW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTcPrBaseImpl.TCW$2);
            return target;
        }
    }
    
    @Override
    public void unsetTcW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.TCW$2, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getGridSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTTcPrBaseImpl.GRIDSPAN$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGridSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.GRIDSPAN$4) != 0;
        }
    }
    
    @Override
    public void setGridSpan(final CTDecimalNumber gridSpan) {
        this.generatedSetterHelperImpl(gridSpan, CTTcPrBaseImpl.GRIDSPAN$4, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewGridSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTTcPrBaseImpl.GRIDSPAN$4);
            return target;
        }
    }
    
    @Override
    public void unsetGridSpan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.GRIDSPAN$4, 0);
        }
    }
    
    @Override
    public CTHMerge getHMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHMerge target = null;
            target = (CTHMerge)this.get_store().find_element_user(CTTcPrBaseImpl.HMERGE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.HMERGE$6) != 0;
        }
    }
    
    @Override
    public void setHMerge(final CTHMerge hMerge) {
        this.generatedSetterHelperImpl(hMerge, CTTcPrBaseImpl.HMERGE$6, 0, (short)1);
    }
    
    @Override
    public CTHMerge addNewHMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHMerge target = null;
            target = (CTHMerge)this.get_store().add_element_user(CTTcPrBaseImpl.HMERGE$6);
            return target;
        }
    }
    
    @Override
    public void unsetHMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.HMERGE$6, 0);
        }
    }
    
    @Override
    public CTVMerge getVMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVMerge target = null;
            target = (CTVMerge)this.get_store().find_element_user(CTTcPrBaseImpl.VMERGE$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.VMERGE$8) != 0;
        }
    }
    
    @Override
    public void setVMerge(final CTVMerge vMerge) {
        this.generatedSetterHelperImpl(vMerge, CTTcPrBaseImpl.VMERGE$8, 0, (short)1);
    }
    
    @Override
    public CTVMerge addNewVMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVMerge target = null;
            target = (CTVMerge)this.get_store().add_element_user(CTTcPrBaseImpl.VMERGE$8);
            return target;
        }
    }
    
    @Override
    public void unsetVMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.VMERGE$8, 0);
        }
    }
    
    @Override
    public CTTcBorders getTcBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTcBorders target = null;
            target = (CTTcBorders)this.get_store().find_element_user(CTTcPrBaseImpl.TCBORDERS$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.TCBORDERS$10) != 0;
        }
    }
    
    @Override
    public void setTcBorders(final CTTcBorders tcBorders) {
        this.generatedSetterHelperImpl(tcBorders, CTTcPrBaseImpl.TCBORDERS$10, 0, (short)1);
    }
    
    @Override
    public CTTcBorders addNewTcBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTcBorders target = null;
            target = (CTTcBorders)this.get_store().add_element_user(CTTcPrBaseImpl.TCBORDERS$10);
            return target;
        }
    }
    
    @Override
    public void unsetTcBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.TCBORDERS$10, 0);
        }
    }
    
    @Override
    public CTShd getShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().find_element_user(CTTcPrBaseImpl.SHD$12, 0);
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
            return this.get_store().count_elements(CTTcPrBaseImpl.SHD$12) != 0;
        }
    }
    
    @Override
    public void setShd(final CTShd shd) {
        this.generatedSetterHelperImpl(shd, CTTcPrBaseImpl.SHD$12, 0, (short)1);
    }
    
    @Override
    public CTShd addNewShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().add_element_user(CTTcPrBaseImpl.SHD$12);
            return target;
        }
    }
    
    @Override
    public void unsetShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.SHD$12, 0);
        }
    }
    
    @Override
    public CTOnOff getNoWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTTcPrBaseImpl.NOWRAP$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.NOWRAP$14) != 0;
        }
    }
    
    @Override
    public void setNoWrap(final CTOnOff noWrap) {
        this.generatedSetterHelperImpl(noWrap, CTTcPrBaseImpl.NOWRAP$14, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewNoWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTTcPrBaseImpl.NOWRAP$14);
            return target;
        }
    }
    
    @Override
    public void unsetNoWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.NOWRAP$14, 0);
        }
    }
    
    @Override
    public CTTcMar getTcMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTcMar target = null;
            target = (CTTcMar)this.get_store().find_element_user(CTTcPrBaseImpl.TCMAR$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.TCMAR$16) != 0;
        }
    }
    
    @Override
    public void setTcMar(final CTTcMar tcMar) {
        this.generatedSetterHelperImpl((XmlObject)tcMar, CTTcPrBaseImpl.TCMAR$16, 0, (short)1);
    }
    
    @Override
    public CTTcMar addNewTcMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTcMar target = null;
            target = (CTTcMar)this.get_store().add_element_user(CTTcPrBaseImpl.TCMAR$16);
            return target;
        }
    }
    
    @Override
    public void unsetTcMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.TCMAR$16, 0);
        }
    }
    
    @Override
    public CTTextDirection getTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextDirection target = null;
            target = (CTTextDirection)this.get_store().find_element_user(CTTcPrBaseImpl.TEXTDIRECTION$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.TEXTDIRECTION$18) != 0;
        }
    }
    
    @Override
    public void setTextDirection(final CTTextDirection textDirection) {
        this.generatedSetterHelperImpl((XmlObject)textDirection, CTTcPrBaseImpl.TEXTDIRECTION$18, 0, (short)1);
    }
    
    @Override
    public CTTextDirection addNewTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextDirection target = null;
            target = (CTTextDirection)this.get_store().add_element_user(CTTcPrBaseImpl.TEXTDIRECTION$18);
            return target;
        }
    }
    
    @Override
    public void unsetTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.TEXTDIRECTION$18, 0);
        }
    }
    
    @Override
    public CTOnOff getTcFitText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTTcPrBaseImpl.TCFITTEXT$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcFitText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.TCFITTEXT$20) != 0;
        }
    }
    
    @Override
    public void setTcFitText(final CTOnOff tcFitText) {
        this.generatedSetterHelperImpl(tcFitText, CTTcPrBaseImpl.TCFITTEXT$20, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewTcFitText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTTcPrBaseImpl.TCFITTEXT$20);
            return target;
        }
    }
    
    @Override
    public void unsetTcFitText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.TCFITTEXT$20, 0);
        }
    }
    
    @Override
    public CTVerticalJc getVAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalJc target = null;
            target = (CTVerticalJc)this.get_store().find_element_user(CTTcPrBaseImpl.VALIGN$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.VALIGN$22) != 0;
        }
    }
    
    @Override
    public void setVAlign(final CTVerticalJc vAlign) {
        this.generatedSetterHelperImpl(vAlign, CTTcPrBaseImpl.VALIGN$22, 0, (short)1);
    }
    
    @Override
    public CTVerticalJc addNewVAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalJc target = null;
            target = (CTVerticalJc)this.get_store().add_element_user(CTTcPrBaseImpl.VALIGN$22);
            return target;
        }
    }
    
    @Override
    public void unsetVAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.VALIGN$22, 0);
        }
    }
    
    @Override
    public CTOnOff getHideMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTTcPrBaseImpl.HIDEMARK$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHideMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.HIDEMARK$24) != 0;
        }
    }
    
    @Override
    public void setHideMark(final CTOnOff hideMark) {
        this.generatedSetterHelperImpl(hideMark, CTTcPrBaseImpl.HIDEMARK$24, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewHideMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTTcPrBaseImpl.HIDEMARK$24);
            return target;
        }
    }
    
    @Override
    public void unsetHideMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.HIDEMARK$24, 0);
        }
    }
    
    @Override
    public CTHeaders getHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaders target = null;
            target = (CTHeaders)this.get_store().find_element_user(CTTcPrBaseImpl.HEADERS$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrBaseImpl.HEADERS$26) != 0;
        }
    }
    
    @Override
    public void setHeaders(final CTHeaders headers) {
        this.generatedSetterHelperImpl((XmlObject)headers, CTTcPrBaseImpl.HEADERS$26, 0, (short)1);
    }
    
    @Override
    public CTHeaders addNewHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaders target = null;
            target = (CTHeaders)this.get_store().add_element_user(CTTcPrBaseImpl.HEADERS$26);
            return target;
        }
    }
    
    @Override
    public void unsetHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrBaseImpl.HEADERS$26, 0);
        }
    }
    
    static {
        CNFSTYLE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cnfStyle");
        TCW$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcW");
        GRIDSPAN$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "gridSpan");
        HMERGE$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hMerge");
        VMERGE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vMerge");
        TCBORDERS$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcBorders");
        SHD$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shd");
        NOWRAP$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noWrap");
        TCMAR$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcMar");
        TEXTDIRECTION$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "textDirection");
        TCFITTEXT$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcFitText");
        VALIGN$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vAlign");
        HIDEMARK$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hideMark");
        HEADERS$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "headers");
    }
}
