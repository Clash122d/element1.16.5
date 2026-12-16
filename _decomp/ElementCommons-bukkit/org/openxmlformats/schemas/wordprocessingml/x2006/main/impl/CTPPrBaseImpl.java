// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCnf;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextboxTightWrap;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextAlignment;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextDirection;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTJc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTInd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSpacing;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTabs;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPBdr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFramePr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPrBase;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPPrBaseImpl extends XmlComplexContentImpl implements CTPPrBase
{
    private static final long serialVersionUID = 1L;
    private static final QName PSTYLE$0;
    private static final QName KEEPNEXT$2;
    private static final QName KEEPLINES$4;
    private static final QName PAGEBREAKBEFORE$6;
    private static final QName FRAMEPR$8;
    private static final QName WIDOWCONTROL$10;
    private static final QName NUMPR$12;
    private static final QName SUPPRESSLINENUMBERS$14;
    private static final QName PBDR$16;
    private static final QName SHD$18;
    private static final QName TABS$20;
    private static final QName SUPPRESSAUTOHYPHENS$22;
    private static final QName KINSOKU$24;
    private static final QName WORDWRAP$26;
    private static final QName OVERFLOWPUNCT$28;
    private static final QName TOPLINEPUNCT$30;
    private static final QName AUTOSPACEDE$32;
    private static final QName AUTOSPACEDN$34;
    private static final QName BIDI$36;
    private static final QName ADJUSTRIGHTIND$38;
    private static final QName SNAPTOGRID$40;
    private static final QName SPACING$42;
    private static final QName IND$44;
    private static final QName CONTEXTUALSPACING$46;
    private static final QName MIRRORINDENTS$48;
    private static final QName SUPPRESSOVERLAP$50;
    private static final QName JC$52;
    private static final QName TEXTDIRECTION$54;
    private static final QName TEXTALIGNMENT$56;
    private static final QName TEXTBOXTIGHTWRAP$58;
    private static final QName OUTLINELVL$60;
    private static final QName DIVID$62;
    private static final QName CNFSTYLE$64;
    
    public CTPPrBaseImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTString getPStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTPPrBaseImpl.PSTYLE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.PSTYLE$0) != 0;
        }
    }
    
    @Override
    public void setPStyle(final CTString pStyle) {
        this.generatedSetterHelperImpl(pStyle, CTPPrBaseImpl.PSTYLE$0, 0, (short)1);
    }
    
    @Override
    public CTString addNewPStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTPPrBaseImpl.PSTYLE$0);
            return target;
        }
    }
    
    @Override
    public void unsetPStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.PSTYLE$0, 0);
        }
    }
    
    @Override
    public CTOnOff getKeepNext() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.KEEPNEXT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetKeepNext() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.KEEPNEXT$2) != 0;
        }
    }
    
    @Override
    public void setKeepNext(final CTOnOff keepNext) {
        this.generatedSetterHelperImpl(keepNext, CTPPrBaseImpl.KEEPNEXT$2, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewKeepNext() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.KEEPNEXT$2);
            return target;
        }
    }
    
    @Override
    public void unsetKeepNext() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.KEEPNEXT$2, 0);
        }
    }
    
    @Override
    public CTOnOff getKeepLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.KEEPLINES$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetKeepLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.KEEPLINES$4) != 0;
        }
    }
    
    @Override
    public void setKeepLines(final CTOnOff keepLines) {
        this.generatedSetterHelperImpl(keepLines, CTPPrBaseImpl.KEEPLINES$4, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewKeepLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.KEEPLINES$4);
            return target;
        }
    }
    
    @Override
    public void unsetKeepLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.KEEPLINES$4, 0);
        }
    }
    
    @Override
    public CTOnOff getPageBreakBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.PAGEBREAKBEFORE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageBreakBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.PAGEBREAKBEFORE$6) != 0;
        }
    }
    
    @Override
    public void setPageBreakBefore(final CTOnOff pageBreakBefore) {
        this.generatedSetterHelperImpl(pageBreakBefore, CTPPrBaseImpl.PAGEBREAKBEFORE$6, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewPageBreakBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.PAGEBREAKBEFORE$6);
            return target;
        }
    }
    
    @Override
    public void unsetPageBreakBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.PAGEBREAKBEFORE$6, 0);
        }
    }
    
    @Override
    public CTFramePr getFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFramePr target = null;
            target = (CTFramePr)this.get_store().find_element_user(CTPPrBaseImpl.FRAMEPR$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.FRAMEPR$8) != 0;
        }
    }
    
    @Override
    public void setFramePr(final CTFramePr framePr) {
        this.generatedSetterHelperImpl((XmlObject)framePr, CTPPrBaseImpl.FRAMEPR$8, 0, (short)1);
    }
    
    @Override
    public CTFramePr addNewFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFramePr target = null;
            target = (CTFramePr)this.get_store().add_element_user(CTPPrBaseImpl.FRAMEPR$8);
            return target;
        }
    }
    
    @Override
    public void unsetFramePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.FRAMEPR$8, 0);
        }
    }
    
    @Override
    public CTOnOff getWidowControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.WIDOWCONTROL$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWidowControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.WIDOWCONTROL$10) != 0;
        }
    }
    
    @Override
    public void setWidowControl(final CTOnOff widowControl) {
        this.generatedSetterHelperImpl(widowControl, CTPPrBaseImpl.WIDOWCONTROL$10, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewWidowControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.WIDOWCONTROL$10);
            return target;
        }
    }
    
    @Override
    public void unsetWidowControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.WIDOWCONTROL$10, 0);
        }
    }
    
    @Override
    public CTNumPr getNumPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumPr target = null;
            target = (CTNumPr)this.get_store().find_element_user(CTPPrBaseImpl.NUMPR$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.NUMPR$12) != 0;
        }
    }
    
    @Override
    public void setNumPr(final CTNumPr numPr) {
        this.generatedSetterHelperImpl(numPr, CTPPrBaseImpl.NUMPR$12, 0, (short)1);
    }
    
    @Override
    public CTNumPr addNewNumPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumPr target = null;
            target = (CTNumPr)this.get_store().add_element_user(CTPPrBaseImpl.NUMPR$12);
            return target;
        }
    }
    
    @Override
    public void unsetNumPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.NUMPR$12, 0);
        }
    }
    
    @Override
    public CTOnOff getSuppressLineNumbers() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.SUPPRESSLINENUMBERS$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSuppressLineNumbers() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.SUPPRESSLINENUMBERS$14) != 0;
        }
    }
    
    @Override
    public void setSuppressLineNumbers(final CTOnOff suppressLineNumbers) {
        this.generatedSetterHelperImpl(suppressLineNumbers, CTPPrBaseImpl.SUPPRESSLINENUMBERS$14, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSuppressLineNumbers() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.SUPPRESSLINENUMBERS$14);
            return target;
        }
    }
    
    @Override
    public void unsetSuppressLineNumbers() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.SUPPRESSLINENUMBERS$14, 0);
        }
    }
    
    @Override
    public CTPBdr getPBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPBdr target = null;
            target = (CTPBdr)this.get_store().find_element_user(CTPPrBaseImpl.PBDR$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.PBDR$16) != 0;
        }
    }
    
    @Override
    public void setPBdr(final CTPBdr pBdr) {
        this.generatedSetterHelperImpl(pBdr, CTPPrBaseImpl.PBDR$16, 0, (short)1);
    }
    
    @Override
    public CTPBdr addNewPBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPBdr target = null;
            target = (CTPBdr)this.get_store().add_element_user(CTPPrBaseImpl.PBDR$16);
            return target;
        }
    }
    
    @Override
    public void unsetPBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.PBDR$16, 0);
        }
    }
    
    @Override
    public CTShd getShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().find_element_user(CTPPrBaseImpl.SHD$18, 0);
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
            return this.get_store().count_elements(CTPPrBaseImpl.SHD$18) != 0;
        }
    }
    
    @Override
    public void setShd(final CTShd shd) {
        this.generatedSetterHelperImpl(shd, CTPPrBaseImpl.SHD$18, 0, (short)1);
    }
    
    @Override
    public CTShd addNewShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().add_element_user(CTPPrBaseImpl.SHD$18);
            return target;
        }
    }
    
    @Override
    public void unsetShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.SHD$18, 0);
        }
    }
    
    @Override
    public CTTabs getTabs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTabs target = null;
            target = (CTTabs)this.get_store().find_element_user(CTPPrBaseImpl.TABS$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTabs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.TABS$20) != 0;
        }
    }
    
    @Override
    public void setTabs(final CTTabs tabs) {
        this.generatedSetterHelperImpl(tabs, CTPPrBaseImpl.TABS$20, 0, (short)1);
    }
    
    @Override
    public CTTabs addNewTabs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTabs target = null;
            target = (CTTabs)this.get_store().add_element_user(CTPPrBaseImpl.TABS$20);
            return target;
        }
    }
    
    @Override
    public void unsetTabs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.TABS$20, 0);
        }
    }
    
    @Override
    public CTOnOff getSuppressAutoHyphens() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.SUPPRESSAUTOHYPHENS$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSuppressAutoHyphens() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.SUPPRESSAUTOHYPHENS$22) != 0;
        }
    }
    
    @Override
    public void setSuppressAutoHyphens(final CTOnOff suppressAutoHyphens) {
        this.generatedSetterHelperImpl(suppressAutoHyphens, CTPPrBaseImpl.SUPPRESSAUTOHYPHENS$22, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSuppressAutoHyphens() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.SUPPRESSAUTOHYPHENS$22);
            return target;
        }
    }
    
    @Override
    public void unsetSuppressAutoHyphens() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.SUPPRESSAUTOHYPHENS$22, 0);
        }
    }
    
    @Override
    public CTOnOff getKinsoku() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.KINSOKU$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetKinsoku() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.KINSOKU$24) != 0;
        }
    }
    
    @Override
    public void setKinsoku(final CTOnOff kinsoku) {
        this.generatedSetterHelperImpl(kinsoku, CTPPrBaseImpl.KINSOKU$24, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewKinsoku() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.KINSOKU$24);
            return target;
        }
    }
    
    @Override
    public void unsetKinsoku() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.KINSOKU$24, 0);
        }
    }
    
    @Override
    public CTOnOff getWordWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.WORDWRAP$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWordWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.WORDWRAP$26) != 0;
        }
    }
    
    @Override
    public void setWordWrap(final CTOnOff wordWrap) {
        this.generatedSetterHelperImpl(wordWrap, CTPPrBaseImpl.WORDWRAP$26, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewWordWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.WORDWRAP$26);
            return target;
        }
    }
    
    @Override
    public void unsetWordWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.WORDWRAP$26, 0);
        }
    }
    
    @Override
    public CTOnOff getOverflowPunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.OVERFLOWPUNCT$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOverflowPunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.OVERFLOWPUNCT$28) != 0;
        }
    }
    
    @Override
    public void setOverflowPunct(final CTOnOff overflowPunct) {
        this.generatedSetterHelperImpl(overflowPunct, CTPPrBaseImpl.OVERFLOWPUNCT$28, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewOverflowPunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.OVERFLOWPUNCT$28);
            return target;
        }
    }
    
    @Override
    public void unsetOverflowPunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.OVERFLOWPUNCT$28, 0);
        }
    }
    
    @Override
    public CTOnOff getTopLinePunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.TOPLINEPUNCT$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTopLinePunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.TOPLINEPUNCT$30) != 0;
        }
    }
    
    @Override
    public void setTopLinePunct(final CTOnOff topLinePunct) {
        this.generatedSetterHelperImpl(topLinePunct, CTPPrBaseImpl.TOPLINEPUNCT$30, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewTopLinePunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.TOPLINEPUNCT$30);
            return target;
        }
    }
    
    @Override
    public void unsetTopLinePunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.TOPLINEPUNCT$30, 0);
        }
    }
    
    @Override
    public CTOnOff getAutoSpaceDE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.AUTOSPACEDE$32, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoSpaceDE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.AUTOSPACEDE$32) != 0;
        }
    }
    
    @Override
    public void setAutoSpaceDE(final CTOnOff autoSpaceDE) {
        this.generatedSetterHelperImpl(autoSpaceDE, CTPPrBaseImpl.AUTOSPACEDE$32, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewAutoSpaceDE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.AUTOSPACEDE$32);
            return target;
        }
    }
    
    @Override
    public void unsetAutoSpaceDE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.AUTOSPACEDE$32, 0);
        }
    }
    
    @Override
    public CTOnOff getAutoSpaceDN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.AUTOSPACEDN$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoSpaceDN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.AUTOSPACEDN$34) != 0;
        }
    }
    
    @Override
    public void setAutoSpaceDN(final CTOnOff autoSpaceDN) {
        this.generatedSetterHelperImpl(autoSpaceDN, CTPPrBaseImpl.AUTOSPACEDN$34, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewAutoSpaceDN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.AUTOSPACEDN$34);
            return target;
        }
    }
    
    @Override
    public void unsetAutoSpaceDN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.AUTOSPACEDN$34, 0);
        }
    }
    
    @Override
    public CTOnOff getBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.BIDI$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.BIDI$36) != 0;
        }
    }
    
    @Override
    public void setBidi(final CTOnOff bidi) {
        this.generatedSetterHelperImpl(bidi, CTPPrBaseImpl.BIDI$36, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.BIDI$36);
            return target;
        }
    }
    
    @Override
    public void unsetBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.BIDI$36, 0);
        }
    }
    
    @Override
    public CTOnOff getAdjustRightInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.ADJUSTRIGHTIND$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAdjustRightInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.ADJUSTRIGHTIND$38) != 0;
        }
    }
    
    @Override
    public void setAdjustRightInd(final CTOnOff adjustRightInd) {
        this.generatedSetterHelperImpl(adjustRightInd, CTPPrBaseImpl.ADJUSTRIGHTIND$38, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewAdjustRightInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.ADJUSTRIGHTIND$38);
            return target;
        }
    }
    
    @Override
    public void unsetAdjustRightInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.ADJUSTRIGHTIND$38, 0);
        }
    }
    
    @Override
    public CTOnOff getSnapToGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.SNAPTOGRID$40, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSnapToGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.SNAPTOGRID$40) != 0;
        }
    }
    
    @Override
    public void setSnapToGrid(final CTOnOff snapToGrid) {
        this.generatedSetterHelperImpl(snapToGrid, CTPPrBaseImpl.SNAPTOGRID$40, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSnapToGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.SNAPTOGRID$40);
            return target;
        }
    }
    
    @Override
    public void unsetSnapToGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.SNAPTOGRID$40, 0);
        }
    }
    
    @Override
    public CTSpacing getSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSpacing target = null;
            target = (CTSpacing)this.get_store().find_element_user(CTPPrBaseImpl.SPACING$42, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.SPACING$42) != 0;
        }
    }
    
    @Override
    public void setSpacing(final CTSpacing spacing) {
        this.generatedSetterHelperImpl(spacing, CTPPrBaseImpl.SPACING$42, 0, (short)1);
    }
    
    @Override
    public CTSpacing addNewSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSpacing target = null;
            target = (CTSpacing)this.get_store().add_element_user(CTPPrBaseImpl.SPACING$42);
            return target;
        }
    }
    
    @Override
    public void unsetSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.SPACING$42, 0);
        }
    }
    
    @Override
    public CTInd getInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInd target = null;
            target = (CTInd)this.get_store().find_element_user(CTPPrBaseImpl.IND$44, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.IND$44) != 0;
        }
    }
    
    @Override
    public void setInd(final CTInd ind) {
        this.generatedSetterHelperImpl(ind, CTPPrBaseImpl.IND$44, 0, (short)1);
    }
    
    @Override
    public CTInd addNewInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInd target = null;
            target = (CTInd)this.get_store().add_element_user(CTPPrBaseImpl.IND$44);
            return target;
        }
    }
    
    @Override
    public void unsetInd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.IND$44, 0);
        }
    }
    
    @Override
    public CTOnOff getContextualSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.CONTEXTUALSPACING$46, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContextualSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.CONTEXTUALSPACING$46) != 0;
        }
    }
    
    @Override
    public void setContextualSpacing(final CTOnOff contextualSpacing) {
        this.generatedSetterHelperImpl(contextualSpacing, CTPPrBaseImpl.CONTEXTUALSPACING$46, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewContextualSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.CONTEXTUALSPACING$46);
            return target;
        }
    }
    
    @Override
    public void unsetContextualSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.CONTEXTUALSPACING$46, 0);
        }
    }
    
    @Override
    public CTOnOff getMirrorIndents() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.MIRRORINDENTS$48, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMirrorIndents() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.MIRRORINDENTS$48) != 0;
        }
    }
    
    @Override
    public void setMirrorIndents(final CTOnOff mirrorIndents) {
        this.generatedSetterHelperImpl(mirrorIndents, CTPPrBaseImpl.MIRRORINDENTS$48, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewMirrorIndents() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.MIRRORINDENTS$48);
            return target;
        }
    }
    
    @Override
    public void unsetMirrorIndents() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.MIRRORINDENTS$48, 0);
        }
    }
    
    @Override
    public CTOnOff getSuppressOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTPPrBaseImpl.SUPPRESSOVERLAP$50, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSuppressOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.SUPPRESSOVERLAP$50) != 0;
        }
    }
    
    @Override
    public void setSuppressOverlap(final CTOnOff suppressOverlap) {
        this.generatedSetterHelperImpl(suppressOverlap, CTPPrBaseImpl.SUPPRESSOVERLAP$50, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSuppressOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTPPrBaseImpl.SUPPRESSOVERLAP$50);
            return target;
        }
    }
    
    @Override
    public void unsetSuppressOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.SUPPRESSOVERLAP$50, 0);
        }
    }
    
    @Override
    public CTJc getJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJc target = null;
            target = (CTJc)this.get_store().find_element_user(CTPPrBaseImpl.JC$52, 0);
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
            return this.get_store().count_elements(CTPPrBaseImpl.JC$52) != 0;
        }
    }
    
    @Override
    public void setJc(final CTJc jc) {
        this.generatedSetterHelperImpl(jc, CTPPrBaseImpl.JC$52, 0, (short)1);
    }
    
    @Override
    public CTJc addNewJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJc target = null;
            target = (CTJc)this.get_store().add_element_user(CTPPrBaseImpl.JC$52);
            return target;
        }
    }
    
    @Override
    public void unsetJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.JC$52, 0);
        }
    }
    
    @Override
    public CTTextDirection getTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextDirection target = null;
            target = (CTTextDirection)this.get_store().find_element_user(CTPPrBaseImpl.TEXTDIRECTION$54, 0);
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
            return this.get_store().count_elements(CTPPrBaseImpl.TEXTDIRECTION$54) != 0;
        }
    }
    
    @Override
    public void setTextDirection(final CTTextDirection textDirection) {
        this.generatedSetterHelperImpl((XmlObject)textDirection, CTPPrBaseImpl.TEXTDIRECTION$54, 0, (short)1);
    }
    
    @Override
    public CTTextDirection addNewTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextDirection target = null;
            target = (CTTextDirection)this.get_store().add_element_user(CTPPrBaseImpl.TEXTDIRECTION$54);
            return target;
        }
    }
    
    @Override
    public void unsetTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.TEXTDIRECTION$54, 0);
        }
    }
    
    @Override
    public CTTextAlignment getTextAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextAlignment target = null;
            target = (CTTextAlignment)this.get_store().find_element_user(CTPPrBaseImpl.TEXTALIGNMENT$56, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTextAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.TEXTALIGNMENT$56) != 0;
        }
    }
    
    @Override
    public void setTextAlignment(final CTTextAlignment textAlignment) {
        this.generatedSetterHelperImpl(textAlignment, CTPPrBaseImpl.TEXTALIGNMENT$56, 0, (short)1);
    }
    
    @Override
    public CTTextAlignment addNewTextAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextAlignment target = null;
            target = (CTTextAlignment)this.get_store().add_element_user(CTPPrBaseImpl.TEXTALIGNMENT$56);
            return target;
        }
    }
    
    @Override
    public void unsetTextAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.TEXTALIGNMENT$56, 0);
        }
    }
    
    @Override
    public CTTextboxTightWrap getTextboxTightWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextboxTightWrap target = null;
            target = (CTTextboxTightWrap)this.get_store().find_element_user(CTPPrBaseImpl.TEXTBOXTIGHTWRAP$58, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTextboxTightWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.TEXTBOXTIGHTWRAP$58) != 0;
        }
    }
    
    @Override
    public void setTextboxTightWrap(final CTTextboxTightWrap textboxTightWrap) {
        this.generatedSetterHelperImpl((XmlObject)textboxTightWrap, CTPPrBaseImpl.TEXTBOXTIGHTWRAP$58, 0, (short)1);
    }
    
    @Override
    public CTTextboxTightWrap addNewTextboxTightWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextboxTightWrap target = null;
            target = (CTTextboxTightWrap)this.get_store().add_element_user(CTPPrBaseImpl.TEXTBOXTIGHTWRAP$58);
            return target;
        }
    }
    
    @Override
    public void unsetTextboxTightWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.TEXTBOXTIGHTWRAP$58, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getOutlineLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTPPrBaseImpl.OUTLINELVL$60, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutlineLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.OUTLINELVL$60) != 0;
        }
    }
    
    @Override
    public void setOutlineLvl(final CTDecimalNumber outlineLvl) {
        this.generatedSetterHelperImpl(outlineLvl, CTPPrBaseImpl.OUTLINELVL$60, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewOutlineLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTPPrBaseImpl.OUTLINELVL$60);
            return target;
        }
    }
    
    @Override
    public void unsetOutlineLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.OUTLINELVL$60, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getDivId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTPPrBaseImpl.DIVID$62, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDivId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrBaseImpl.DIVID$62) != 0;
        }
    }
    
    @Override
    public void setDivId(final CTDecimalNumber divId) {
        this.generatedSetterHelperImpl(divId, CTPPrBaseImpl.DIVID$62, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewDivId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTPPrBaseImpl.DIVID$62);
            return target;
        }
    }
    
    @Override
    public void unsetDivId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.DIVID$62, 0);
        }
    }
    
    @Override
    public CTCnf getCnfStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCnf target = null;
            target = (CTCnf)this.get_store().find_element_user(CTPPrBaseImpl.CNFSTYLE$64, 0);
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
            return this.get_store().count_elements(CTPPrBaseImpl.CNFSTYLE$64) != 0;
        }
    }
    
    @Override
    public void setCnfStyle(final CTCnf cnfStyle) {
        this.generatedSetterHelperImpl((XmlObject)cnfStyle, CTPPrBaseImpl.CNFSTYLE$64, 0, (short)1);
    }
    
    @Override
    public CTCnf addNewCnfStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCnf target = null;
            target = (CTCnf)this.get_store().add_element_user(CTPPrBaseImpl.CNFSTYLE$64);
            return target;
        }
    }
    
    @Override
    public void unsetCnfStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrBaseImpl.CNFSTYLE$64, 0);
        }
    }
    
    static {
        PSTYLE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pStyle");
        KEEPNEXT$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "keepNext");
        KEEPLINES$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "keepLines");
        PAGEBREAKBEFORE$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pageBreakBefore");
        FRAMEPR$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "framePr");
        WIDOWCONTROL$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "widowControl");
        NUMPR$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numPr");
        SUPPRESSLINENUMBERS$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "suppressLineNumbers");
        PBDR$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pBdr");
        SHD$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shd");
        TABS$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tabs");
        SUPPRESSAUTOHYPHENS$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "suppressAutoHyphens");
        KINSOKU$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "kinsoku");
        WORDWRAP$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "wordWrap");
        OVERFLOWPUNCT$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "overflowPunct");
        TOPLINEPUNCT$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "topLinePunct");
        AUTOSPACEDE$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "autoSpaceDE");
        AUTOSPACEDN$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "autoSpaceDN");
        BIDI$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bidi");
        ADJUSTRIGHTIND$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "adjustRightInd");
        SNAPTOGRID$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "snapToGrid");
        SPACING$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "spacing");
        IND$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ind");
        CONTEXTUALSPACING$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "contextualSpacing");
        MIRRORINDENTS$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "mirrorIndents");
        SUPPRESSOVERLAP$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "suppressOverlap");
        JC$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "jc");
        TEXTDIRECTION$54 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "textDirection");
        TEXTALIGNMENT$56 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "textAlignment");
        TEXTBOXTIGHTWRAP$58 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "textboxTightWrap");
        OUTLINELVL$60 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "outlineLvl");
        DIVID$62 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "divId");
        CNFSTYLE$64 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cnfStyle");
    }
}
