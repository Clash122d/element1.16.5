// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STLongHexNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import org.apache.xmlbeans.SimpleValue;
import java.math.BigInteger;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPrGeneral;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTJc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLvlLegacy;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLevelText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLevelSuffix;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumFmt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLvl;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLvlImpl extends XmlComplexContentImpl implements CTLvl
{
    private static final long serialVersionUID = 1L;
    private static final QName START$0;
    private static final QName NUMFMT$2;
    private static final QName LVLRESTART$4;
    private static final QName PSTYLE$6;
    private static final QName ISLGL$8;
    private static final QName SUFF$10;
    private static final QName LVLTEXT$12;
    private static final QName LVLPICBULLETID$14;
    private static final QName LEGACY$16;
    private static final QName LVLJC$18;
    private static final QName PPR$20;
    private static final QName RPR$22;
    private static final QName ILVL$24;
    private static final QName TPLC$26;
    private static final QName TENTATIVE$28;
    
    public CTLvlImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTDecimalNumber getStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTLvlImpl.START$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.START$0) != 0;
        }
    }
    
    @Override
    public void setStart(final CTDecimalNumber start) {
        this.generatedSetterHelperImpl(start, CTLvlImpl.START$0, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTLvlImpl.START$0);
            return target;
        }
    }
    
    @Override
    public void unsetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.START$0, 0);
        }
    }
    
    @Override
    public CTNumFmt getNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().find_element_user(CTLvlImpl.NUMFMT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.NUMFMT$2) != 0;
        }
    }
    
    @Override
    public void setNumFmt(final CTNumFmt numFmt) {
        this.generatedSetterHelperImpl(numFmt, CTLvlImpl.NUMFMT$2, 0, (short)1);
    }
    
    @Override
    public CTNumFmt addNewNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().add_element_user(CTLvlImpl.NUMFMT$2);
            return target;
        }
    }
    
    @Override
    public void unsetNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.NUMFMT$2, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getLvlRestart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTLvlImpl.LVLRESTART$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvlRestart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.LVLRESTART$4) != 0;
        }
    }
    
    @Override
    public void setLvlRestart(final CTDecimalNumber lvlRestart) {
        this.generatedSetterHelperImpl(lvlRestart, CTLvlImpl.LVLRESTART$4, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewLvlRestart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTLvlImpl.LVLRESTART$4);
            return target;
        }
    }
    
    @Override
    public void unsetLvlRestart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.LVLRESTART$4, 0);
        }
    }
    
    @Override
    public CTString getPStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTLvlImpl.PSTYLE$6, 0);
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
            return this.get_store().count_elements(CTLvlImpl.PSTYLE$6) != 0;
        }
    }
    
    @Override
    public void setPStyle(final CTString pStyle) {
        this.generatedSetterHelperImpl(pStyle, CTLvlImpl.PSTYLE$6, 0, (short)1);
    }
    
    @Override
    public CTString addNewPStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTLvlImpl.PSTYLE$6);
            return target;
        }
    }
    
    @Override
    public void unsetPStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.PSTYLE$6, 0);
        }
    }
    
    @Override
    public CTOnOff getIsLgl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTLvlImpl.ISLGL$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIsLgl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.ISLGL$8) != 0;
        }
    }
    
    @Override
    public void setIsLgl(final CTOnOff isLgl) {
        this.generatedSetterHelperImpl(isLgl, CTLvlImpl.ISLGL$8, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewIsLgl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTLvlImpl.ISLGL$8);
            return target;
        }
    }
    
    @Override
    public void unsetIsLgl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.ISLGL$8, 0);
        }
    }
    
    @Override
    public CTLevelSuffix getSuff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLevelSuffix target = null;
            target = (CTLevelSuffix)this.get_store().find_element_user(CTLvlImpl.SUFF$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSuff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.SUFF$10) != 0;
        }
    }
    
    @Override
    public void setSuff(final CTLevelSuffix suff) {
        this.generatedSetterHelperImpl((XmlObject)suff, CTLvlImpl.SUFF$10, 0, (short)1);
    }
    
    @Override
    public CTLevelSuffix addNewSuff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLevelSuffix target = null;
            target = (CTLevelSuffix)this.get_store().add_element_user(CTLvlImpl.SUFF$10);
            return target;
        }
    }
    
    @Override
    public void unsetSuff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.SUFF$10, 0);
        }
    }
    
    @Override
    public CTLevelText getLvlText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLevelText target = null;
            target = (CTLevelText)this.get_store().find_element_user(CTLvlImpl.LVLTEXT$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvlText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.LVLTEXT$12) != 0;
        }
    }
    
    @Override
    public void setLvlText(final CTLevelText lvlText) {
        this.generatedSetterHelperImpl(lvlText, CTLvlImpl.LVLTEXT$12, 0, (short)1);
    }
    
    @Override
    public CTLevelText addNewLvlText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLevelText target = null;
            target = (CTLevelText)this.get_store().add_element_user(CTLvlImpl.LVLTEXT$12);
            return target;
        }
    }
    
    @Override
    public void unsetLvlText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.LVLTEXT$12, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getLvlPicBulletId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTLvlImpl.LVLPICBULLETID$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvlPicBulletId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.LVLPICBULLETID$14) != 0;
        }
    }
    
    @Override
    public void setLvlPicBulletId(final CTDecimalNumber lvlPicBulletId) {
        this.generatedSetterHelperImpl(lvlPicBulletId, CTLvlImpl.LVLPICBULLETID$14, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewLvlPicBulletId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTLvlImpl.LVLPICBULLETID$14);
            return target;
        }
    }
    
    @Override
    public void unsetLvlPicBulletId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.LVLPICBULLETID$14, 0);
        }
    }
    
    @Override
    public CTLvlLegacy getLegacy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLvlLegacy target = null;
            target = (CTLvlLegacy)this.get_store().find_element_user(CTLvlImpl.LEGACY$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLegacy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.LEGACY$16) != 0;
        }
    }
    
    @Override
    public void setLegacy(final CTLvlLegacy legacy) {
        this.generatedSetterHelperImpl((XmlObject)legacy, CTLvlImpl.LEGACY$16, 0, (short)1);
    }
    
    @Override
    public CTLvlLegacy addNewLegacy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLvlLegacy target = null;
            target = (CTLvlLegacy)this.get_store().add_element_user(CTLvlImpl.LEGACY$16);
            return target;
        }
    }
    
    @Override
    public void unsetLegacy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.LEGACY$16, 0);
        }
    }
    
    @Override
    public CTJc getLvlJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJc target = null;
            target = (CTJc)this.get_store().find_element_user(CTLvlImpl.LVLJC$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvlJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.LVLJC$18) != 0;
        }
    }
    
    @Override
    public void setLvlJc(final CTJc lvlJc) {
        this.generatedSetterHelperImpl(lvlJc, CTLvlImpl.LVLJC$18, 0, (short)1);
    }
    
    @Override
    public CTJc addNewLvlJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJc target = null;
            target = (CTJc)this.get_store().add_element_user(CTLvlImpl.LVLJC$18);
            return target;
        }
    }
    
    @Override
    public void unsetLvlJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.LVLJC$18, 0);
        }
    }
    
    @Override
    public CTPPrGeneral getPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrGeneral target = null;
            target = (CTPPrGeneral)this.get_store().find_element_user(CTLvlImpl.PPR$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.PPR$20) != 0;
        }
    }
    
    @Override
    public void setPPr(final CTPPrGeneral pPr) {
        this.generatedSetterHelperImpl(pPr, CTLvlImpl.PPR$20, 0, (short)1);
    }
    
    @Override
    public CTPPrGeneral addNewPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrGeneral target = null;
            target = (CTPPrGeneral)this.get_store().add_element_user(CTLvlImpl.PPR$20);
            return target;
        }
    }
    
    @Override
    public void unsetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.PPR$20, 0);
        }
    }
    
    @Override
    public CTRPr getRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().find_element_user(CTLvlImpl.RPR$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLvlImpl.RPR$22) != 0;
        }
    }
    
    @Override
    public void setRPr(final CTRPr rPr) {
        this.generatedSetterHelperImpl(rPr, CTLvlImpl.RPR$22, 0, (short)1);
    }
    
    @Override
    public CTRPr addNewRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().add_element_user(CTLvlImpl.RPR$22);
            return target;
        }
    }
    
    @Override
    public void unsetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLvlImpl.RPR$22, 0);
        }
    }
    
    @Override
    public BigInteger getIlvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLvlImpl.ILVL$24);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetIlvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTLvlImpl.ILVL$24);
            return target;
        }
    }
    
    @Override
    public void setIlvl(final BigInteger ilvl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLvlImpl.ILVL$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLvlImpl.ILVL$24);
            }
            target.setBigIntegerValue(ilvl);
        }
    }
    
    @Override
    public void xsetIlvl(final STDecimalNumber ilvl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTLvlImpl.ILVL$24);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTLvlImpl.ILVL$24);
            }
            target.set(ilvl);
        }
    }
    
    @Override
    public byte[] getTplc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLvlImpl.TPLC$26);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetTplc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTLvlImpl.TPLC$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetTplc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLvlImpl.TPLC$26) != null;
        }
    }
    
    @Override
    public void setTplc(final byte[] tplc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLvlImpl.TPLC$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLvlImpl.TPLC$26);
            }
            target.setByteArrayValue(tplc);
        }
    }
    
    @Override
    public void xsetTplc(final STLongHexNumber tplc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTLvlImpl.TPLC$26);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTLvlImpl.TPLC$26);
            }
            target.set(tplc);
        }
    }
    
    @Override
    public void unsetTplc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLvlImpl.TPLC$26);
        }
    }
    
    @Override
    public Object getTentative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLvlImpl.TENTATIVE$28);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetTentative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLvlImpl.TENTATIVE$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetTentative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLvlImpl.TENTATIVE$28) != null;
        }
    }
    
    @Override
    public void setTentative(final Object tentative) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLvlImpl.TENTATIVE$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLvlImpl.TENTATIVE$28);
            }
            target.setObjectValue(tentative);
        }
    }
    
    @Override
    public void xsetTentative(final STOnOff tentative) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLvlImpl.TENTATIVE$28);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLvlImpl.TENTATIVE$28);
            }
            target.set(tentative);
        }
    }
    
    @Override
    public void unsetTentative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLvlImpl.TENTATIVE$28);
        }
    }
    
    static {
        START$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "start");
        NUMFMT$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numFmt");
        LVLRESTART$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lvlRestart");
        PSTYLE$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pStyle");
        ISLGL$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "isLgl");
        SUFF$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "suff");
        LVLTEXT$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lvlText");
        LVLPICBULLETID$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lvlPicBulletId");
        LEGACY$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "legacy");
        LVLJC$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lvlJc");
        PPR$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pPr");
        RPR$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPr");
        ILVL$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ilvl");
        TPLC$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tplc");
        TENTATIVE$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tentative");
    }
}
