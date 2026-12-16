// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STTextFontAlignType;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate32;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAlignType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextIndent;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextIndentLevelType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextMargin;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextTabStopList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBlipBullet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharBullet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextAutonumberBullet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextNoBullet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextFont;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletTypefaceFollowText;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletSizePoint;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletSizePercent;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletSizeFollowText;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletColorFollowText;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextSpacing;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextParagraphPropertiesImpl extends XmlComplexContentImpl implements CTTextParagraphProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName LNSPC$0;
    private static final QName SPCBEF$2;
    private static final QName SPCAFT$4;
    private static final QName BUCLRTX$6;
    private static final QName BUCLR$8;
    private static final QName BUSZTX$10;
    private static final QName BUSZPCT$12;
    private static final QName BUSZPTS$14;
    private static final QName BUFONTTX$16;
    private static final QName BUFONT$18;
    private static final QName BUNONE$20;
    private static final QName BUAUTONUM$22;
    private static final QName BUCHAR$24;
    private static final QName BUBLIP$26;
    private static final QName TABLST$28;
    private static final QName DEFRPR$30;
    private static final QName EXTLST$32;
    private static final QName MARL$34;
    private static final QName MARR$36;
    private static final QName LVL$38;
    private static final QName INDENT$40;
    private static final QName ALGN$42;
    private static final QName DEFTABSZ$44;
    private static final QName RTL$46;
    private static final QName EALNBRK$48;
    private static final QName FONTALGN$50;
    private static final QName LATINLNBRK$52;
    private static final QName HANGINGPUNCT$54;
    
    public CTTextParagraphPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextSpacing getLnSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacing target = null;
            target = (CTTextSpacing)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.LNSPC$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLnSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.LNSPC$0) != 0;
        }
    }
    
    @Override
    public void setLnSpc(final CTTextSpacing lnSpc) {
        this.generatedSetterHelperImpl(lnSpc, CTTextParagraphPropertiesImpl.LNSPC$0, 0, (short)1);
    }
    
    @Override
    public CTTextSpacing addNewLnSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacing target = null;
            target = (CTTextSpacing)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.LNSPC$0);
            return target;
        }
    }
    
    @Override
    public void unsetLnSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.LNSPC$0, 0);
        }
    }
    
    @Override
    public CTTextSpacing getSpcBef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacing target = null;
            target = (CTTextSpacing)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.SPCBEF$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpcBef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.SPCBEF$2) != 0;
        }
    }
    
    @Override
    public void setSpcBef(final CTTextSpacing spcBef) {
        this.generatedSetterHelperImpl(spcBef, CTTextParagraphPropertiesImpl.SPCBEF$2, 0, (short)1);
    }
    
    @Override
    public CTTextSpacing addNewSpcBef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacing target = null;
            target = (CTTextSpacing)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.SPCBEF$2);
            return target;
        }
    }
    
    @Override
    public void unsetSpcBef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.SPCBEF$2, 0);
        }
    }
    
    @Override
    public CTTextSpacing getSpcAft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacing target = null;
            target = (CTTextSpacing)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.SPCAFT$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpcAft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.SPCAFT$4) != 0;
        }
    }
    
    @Override
    public void setSpcAft(final CTTextSpacing spcAft) {
        this.generatedSetterHelperImpl(spcAft, CTTextParagraphPropertiesImpl.SPCAFT$4, 0, (short)1);
    }
    
    @Override
    public CTTextSpacing addNewSpcAft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextSpacing target = null;
            target = (CTTextSpacing)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.SPCAFT$4);
            return target;
        }
    }
    
    @Override
    public void unsetSpcAft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.SPCAFT$4, 0);
        }
    }
    
    @Override
    public CTTextBulletColorFollowText getBuClrTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletColorFollowText target = null;
            target = (CTTextBulletColorFollowText)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUCLRTX$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuClrTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUCLRTX$6) != 0;
        }
    }
    
    @Override
    public void setBuClrTx(final CTTextBulletColorFollowText buClrTx) {
        this.generatedSetterHelperImpl(buClrTx, CTTextParagraphPropertiesImpl.BUCLRTX$6, 0, (short)1);
    }
    
    @Override
    public CTTextBulletColorFollowText addNewBuClrTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletColorFollowText target = null;
            target = (CTTextBulletColorFollowText)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUCLRTX$6);
            return target;
        }
    }
    
    @Override
    public void unsetBuClrTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUCLRTX$6, 0);
        }
    }
    
    @Override
    public CTColor getBuClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUCLR$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUCLR$8) != 0;
        }
    }
    
    @Override
    public void setBuClr(final CTColor buClr) {
        this.generatedSetterHelperImpl(buClr, CTTextParagraphPropertiesImpl.BUCLR$8, 0, (short)1);
    }
    
    @Override
    public CTColor addNewBuClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUCLR$8);
            return target;
        }
    }
    
    @Override
    public void unsetBuClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUCLR$8, 0);
        }
    }
    
    @Override
    public CTTextBulletSizeFollowText getBuSzTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletSizeFollowText target = null;
            target = (CTTextBulletSizeFollowText)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUSZTX$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuSzTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUSZTX$10) != 0;
        }
    }
    
    @Override
    public void setBuSzTx(final CTTextBulletSizeFollowText buSzTx) {
        this.generatedSetterHelperImpl(buSzTx, CTTextParagraphPropertiesImpl.BUSZTX$10, 0, (short)1);
    }
    
    @Override
    public CTTextBulletSizeFollowText addNewBuSzTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletSizeFollowText target = null;
            target = (CTTextBulletSizeFollowText)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUSZTX$10);
            return target;
        }
    }
    
    @Override
    public void unsetBuSzTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUSZTX$10, 0);
        }
    }
    
    @Override
    public CTTextBulletSizePercent getBuSzPct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletSizePercent target = null;
            target = (CTTextBulletSizePercent)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUSZPCT$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuSzPct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUSZPCT$12) != 0;
        }
    }
    
    @Override
    public void setBuSzPct(final CTTextBulletSizePercent buSzPct) {
        this.generatedSetterHelperImpl(buSzPct, CTTextParagraphPropertiesImpl.BUSZPCT$12, 0, (short)1);
    }
    
    @Override
    public CTTextBulletSizePercent addNewBuSzPct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletSizePercent target = null;
            target = (CTTextBulletSizePercent)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUSZPCT$12);
            return target;
        }
    }
    
    @Override
    public void unsetBuSzPct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUSZPCT$12, 0);
        }
    }
    
    @Override
    public CTTextBulletSizePoint getBuSzPts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletSizePoint target = null;
            target = (CTTextBulletSizePoint)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUSZPTS$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuSzPts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUSZPTS$14) != 0;
        }
    }
    
    @Override
    public void setBuSzPts(final CTTextBulletSizePoint buSzPts) {
        this.generatedSetterHelperImpl(buSzPts, CTTextParagraphPropertiesImpl.BUSZPTS$14, 0, (short)1);
    }
    
    @Override
    public CTTextBulletSizePoint addNewBuSzPts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletSizePoint target = null;
            target = (CTTextBulletSizePoint)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUSZPTS$14);
            return target;
        }
    }
    
    @Override
    public void unsetBuSzPts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUSZPTS$14, 0);
        }
    }
    
    @Override
    public CTTextBulletTypefaceFollowText getBuFontTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletTypefaceFollowText target = null;
            target = (CTTextBulletTypefaceFollowText)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUFONTTX$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuFontTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUFONTTX$16) != 0;
        }
    }
    
    @Override
    public void setBuFontTx(final CTTextBulletTypefaceFollowText buFontTx) {
        this.generatedSetterHelperImpl(buFontTx, CTTextParagraphPropertiesImpl.BUFONTTX$16, 0, (short)1);
    }
    
    @Override
    public CTTextBulletTypefaceFollowText addNewBuFontTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBulletTypefaceFollowText target = null;
            target = (CTTextBulletTypefaceFollowText)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUFONTTX$16);
            return target;
        }
    }
    
    @Override
    public void unsetBuFontTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUFONTTX$16, 0);
        }
    }
    
    @Override
    public CTTextFont getBuFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUFONT$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUFONT$18) != 0;
        }
    }
    
    @Override
    public void setBuFont(final CTTextFont buFont) {
        this.generatedSetterHelperImpl(buFont, CTTextParagraphPropertiesImpl.BUFONT$18, 0, (short)1);
    }
    
    @Override
    public CTTextFont addNewBuFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUFONT$18);
            return target;
        }
    }
    
    @Override
    public void unsetBuFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUFONT$18, 0);
        }
    }
    
    @Override
    public CTTextNoBullet getBuNone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextNoBullet target = null;
            target = (CTTextNoBullet)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUNONE$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuNone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUNONE$20) != 0;
        }
    }
    
    @Override
    public void setBuNone(final CTTextNoBullet buNone) {
        this.generatedSetterHelperImpl(buNone, CTTextParagraphPropertiesImpl.BUNONE$20, 0, (short)1);
    }
    
    @Override
    public CTTextNoBullet addNewBuNone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextNoBullet target = null;
            target = (CTTextNoBullet)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUNONE$20);
            return target;
        }
    }
    
    @Override
    public void unsetBuNone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUNONE$20, 0);
        }
    }
    
    @Override
    public CTTextAutonumberBullet getBuAutoNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextAutonumberBullet target = null;
            target = (CTTextAutonumberBullet)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUAUTONUM$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuAutoNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUAUTONUM$22) != 0;
        }
    }
    
    @Override
    public void setBuAutoNum(final CTTextAutonumberBullet buAutoNum) {
        this.generatedSetterHelperImpl(buAutoNum, CTTextParagraphPropertiesImpl.BUAUTONUM$22, 0, (short)1);
    }
    
    @Override
    public CTTextAutonumberBullet addNewBuAutoNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextAutonumberBullet target = null;
            target = (CTTextAutonumberBullet)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUAUTONUM$22);
            return target;
        }
    }
    
    @Override
    public void unsetBuAutoNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUAUTONUM$22, 0);
        }
    }
    
    @Override
    public CTTextCharBullet getBuChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharBullet target = null;
            target = (CTTextCharBullet)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUCHAR$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUCHAR$24) != 0;
        }
    }
    
    @Override
    public void setBuChar(final CTTextCharBullet buChar) {
        this.generatedSetterHelperImpl(buChar, CTTextParagraphPropertiesImpl.BUCHAR$24, 0, (short)1);
    }
    
    @Override
    public CTTextCharBullet addNewBuChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharBullet target = null;
            target = (CTTextCharBullet)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUCHAR$24);
            return target;
        }
    }
    
    @Override
    public void unsetBuChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUCHAR$24, 0);
        }
    }
    
    @Override
    public CTTextBlipBullet getBuBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBlipBullet target = null;
            target = (CTTextBlipBullet)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.BUBLIP$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBuBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.BUBLIP$26) != 0;
        }
    }
    
    @Override
    public void setBuBlip(final CTTextBlipBullet buBlip) {
        this.generatedSetterHelperImpl(buBlip, CTTextParagraphPropertiesImpl.BUBLIP$26, 0, (short)1);
    }
    
    @Override
    public CTTextBlipBullet addNewBuBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBlipBullet target = null;
            target = (CTTextBlipBullet)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.BUBLIP$26);
            return target;
        }
    }
    
    @Override
    public void unsetBuBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.BUBLIP$26, 0);
        }
    }
    
    @Override
    public CTTextTabStopList getTabLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextTabStopList target = null;
            target = (CTTextTabStopList)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.TABLST$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTabLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.TABLST$28) != 0;
        }
    }
    
    @Override
    public void setTabLst(final CTTextTabStopList tabLst) {
        this.generatedSetterHelperImpl(tabLst, CTTextParagraphPropertiesImpl.TABLST$28, 0, (short)1);
    }
    
    @Override
    public CTTextTabStopList addNewTabLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextTabStopList target = null;
            target = (CTTextTabStopList)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.TABLST$28);
            return target;
        }
    }
    
    @Override
    public void unsetTabLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.TABLST$28, 0);
        }
    }
    
    @Override
    public CTTextCharacterProperties getDefRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.DEFRPR$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.DEFRPR$30) != 0;
        }
    }
    
    @Override
    public void setDefRPr(final CTTextCharacterProperties defRPr) {
        this.generatedSetterHelperImpl(defRPr, CTTextParagraphPropertiesImpl.DEFRPR$30, 0, (short)1);
    }
    
    @Override
    public CTTextCharacterProperties addNewDefRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.DEFRPR$30);
            return target;
        }
    }
    
    @Override
    public void unsetDefRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.DEFRPR$30, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTextParagraphPropertiesImpl.EXTLST$32, 0);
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
            return this.get_store().count_elements(CTTextParagraphPropertiesImpl.EXTLST$32) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTextParagraphPropertiesImpl.EXTLST$32, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTextParagraphPropertiesImpl.EXTLST$32);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextParagraphPropertiesImpl.EXTLST$32, 0);
        }
    }
    
    @Override
    public int getMarL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARL$34);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STTextMargin xgetMarL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextMargin target = null;
            target = (STTextMargin)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARL$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetMarL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARL$34) != null;
        }
    }
    
    @Override
    public void setMarL(final int marL) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARL$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.MARL$34);
            }
            target.setIntValue(marL);
        }
    }
    
    @Override
    public void xsetMarL(final STTextMargin marL) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextMargin target = null;
            target = (STTextMargin)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARL$34);
            if (target == null) {
                target = (STTextMargin)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.MARL$34);
            }
            target.set(marL);
        }
    }
    
    @Override
    public void unsetMarL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.MARL$34);
        }
    }
    
    @Override
    public int getMarR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARR$36);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STTextMargin xgetMarR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextMargin target = null;
            target = (STTextMargin)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARR$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetMarR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARR$36) != null;
        }
    }
    
    @Override
    public void setMarR(final int marR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARR$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.MARR$36);
            }
            target.setIntValue(marR);
        }
    }
    
    @Override
    public void xsetMarR(final STTextMargin marR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextMargin target = null;
            target = (STTextMargin)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.MARR$36);
            if (target == null) {
                target = (STTextMargin)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.MARR$36);
            }
            target.set(marR);
        }
    }
    
    @Override
    public void unsetMarR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.MARR$36);
        }
    }
    
    @Override
    public int getLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LVL$38);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STTextIndentLevelType xgetLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextIndentLevelType target = null;
            target = (STTextIndentLevelType)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LVL$38);
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LVL$38) != null;
        }
    }
    
    @Override
    public void setLvl(final int lvl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LVL$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.LVL$38);
            }
            target.setIntValue(lvl);
        }
    }
    
    @Override
    public void xsetLvl(final STTextIndentLevelType lvl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextIndentLevelType target = null;
            target = (STTextIndentLevelType)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LVL$38);
            if (target == null) {
                target = (STTextIndentLevelType)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.LVL$38);
            }
            target.set(lvl);
        }
    }
    
    @Override
    public void unsetLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.LVL$38);
        }
    }
    
    @Override
    public int getIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.INDENT$40);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STTextIndent xgetIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextIndent target = null;
            target = (STTextIndent)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.INDENT$40);
            return target;
        }
    }
    
    @Override
    public boolean isSetIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.INDENT$40) != null;
        }
    }
    
    @Override
    public void setIndent(final int indent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.INDENT$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.INDENT$40);
            }
            target.setIntValue(indent);
        }
    }
    
    @Override
    public void xsetIndent(final STTextIndent indent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextIndent target = null;
            target = (STTextIndent)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.INDENT$40);
            if (target == null) {
                target = (STTextIndent)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.INDENT$40);
            }
            target.set(indent);
        }
    }
    
    @Override
    public void unsetIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.INDENT$40);
        }
    }
    
    @Override
    public STTextAlignType.Enum getAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.ALGN$42);
            if (target == null) {
                return null;
            }
            return (STTextAlignType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextAlignType xgetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextAlignType target = null;
            target = (STTextAlignType)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.ALGN$42);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.ALGN$42) != null;
        }
    }
    
    @Override
    public void setAlgn(final STTextAlignType.Enum algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.ALGN$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.ALGN$42);
            }
            target.setEnumValue(algn);
        }
    }
    
    @Override
    public void xsetAlgn(final STTextAlignType algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextAlignType target = null;
            target = (STTextAlignType)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.ALGN$42);
            if (target == null) {
                target = (STTextAlignType)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.ALGN$42);
            }
            target.set(algn);
        }
    }
    
    @Override
    public void unsetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.ALGN$42);
        }
    }
    
    @Override
    public Object getDefTabSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.DEFTABSZ$44);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetDefTabSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.DEFTABSZ$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefTabSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.DEFTABSZ$44) != null;
        }
    }
    
    @Override
    public void setDefTabSz(final Object defTabSz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.DEFTABSZ$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.DEFTABSZ$44);
            }
            target.setObjectValue(defTabSz);
        }
    }
    
    @Override
    public void xsetDefTabSz(final STCoordinate32 defTabSz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.DEFTABSZ$44);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.DEFTABSZ$44);
            }
            target.set(defTabSz);
        }
    }
    
    @Override
    public void unsetDefTabSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.DEFTABSZ$44);
        }
    }
    
    @Override
    public boolean getRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.RTL$46);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.RTL$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.RTL$46) != null;
        }
    }
    
    @Override
    public void setRtl(final boolean rtl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.RTL$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.RTL$46);
            }
            target.setBooleanValue(rtl);
        }
    }
    
    @Override
    public void xsetRtl(final XmlBoolean rtl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.RTL$46);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.RTL$46);
            }
            target.set(rtl);
        }
    }
    
    @Override
    public void unsetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.RTL$46);
        }
    }
    
    @Override
    public boolean getEaLnBrk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.EALNBRK$48);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEaLnBrk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.EALNBRK$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetEaLnBrk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.EALNBRK$48) != null;
        }
    }
    
    @Override
    public void setEaLnBrk(final boolean eaLnBrk) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.EALNBRK$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.EALNBRK$48);
            }
            target.setBooleanValue(eaLnBrk);
        }
    }
    
    @Override
    public void xsetEaLnBrk(final XmlBoolean eaLnBrk) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.EALNBRK$48);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.EALNBRK$48);
            }
            target.set(eaLnBrk);
        }
    }
    
    @Override
    public void unsetEaLnBrk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.EALNBRK$48);
        }
    }
    
    @Override
    public STTextFontAlignType.Enum getFontAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.FONTALGN$50);
            if (target == null) {
                return null;
            }
            return (STTextFontAlignType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextFontAlignType xgetFontAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextFontAlignType target = null;
            target = (STTextFontAlignType)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.FONTALGN$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetFontAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.FONTALGN$50) != null;
        }
    }
    
    @Override
    public void setFontAlgn(final STTextFontAlignType.Enum fontAlgn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.FONTALGN$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.FONTALGN$50);
            }
            target.setEnumValue(fontAlgn);
        }
    }
    
    @Override
    public void xsetFontAlgn(final STTextFontAlignType fontAlgn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextFontAlignType target = null;
            target = (STTextFontAlignType)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.FONTALGN$50);
            if (target == null) {
                target = (STTextFontAlignType)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.FONTALGN$50);
            }
            target.set(fontAlgn);
        }
    }
    
    @Override
    public void unsetFontAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.FONTALGN$50);
        }
    }
    
    @Override
    public boolean getLatinLnBrk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LATINLNBRK$52);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLatinLnBrk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LATINLNBRK$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetLatinLnBrk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LATINLNBRK$52) != null;
        }
    }
    
    @Override
    public void setLatinLnBrk(final boolean latinLnBrk) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LATINLNBRK$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.LATINLNBRK$52);
            }
            target.setBooleanValue(latinLnBrk);
        }
    }
    
    @Override
    public void xsetLatinLnBrk(final XmlBoolean latinLnBrk) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.LATINLNBRK$52);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.LATINLNBRK$52);
            }
            target.set(latinLnBrk);
        }
    }
    
    @Override
    public void unsetLatinLnBrk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.LATINLNBRK$52);
        }
    }
    
    @Override
    public boolean getHangingPunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.HANGINGPUNCT$54);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHangingPunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.HANGINGPUNCT$54);
            return target;
        }
    }
    
    @Override
    public boolean isSetHangingPunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.HANGINGPUNCT$54) != null;
        }
    }
    
    @Override
    public void setHangingPunct(final boolean hangingPunct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.HANGINGPUNCT$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.HANGINGPUNCT$54);
            }
            target.setBooleanValue(hangingPunct);
        }
    }
    
    @Override
    public void xsetHangingPunct(final XmlBoolean hangingPunct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextParagraphPropertiesImpl.HANGINGPUNCT$54);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextParagraphPropertiesImpl.HANGINGPUNCT$54);
            }
            target.set(hangingPunct);
        }
    }
    
    @Override
    public void unsetHangingPunct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextParagraphPropertiesImpl.HANGINGPUNCT$54);
        }
    }
    
    static {
        LNSPC$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnSpc");
        SPCBEF$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "spcBef");
        SPCAFT$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "spcAft");
        BUCLRTX$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buClrTx");
        BUCLR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buClr");
        BUSZTX$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buSzTx");
        BUSZPCT$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buSzPct");
        BUSZPTS$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buSzPts");
        BUFONTTX$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buFontTx");
        BUFONT$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buFont");
        BUNONE$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buNone");
        BUAUTONUM$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buAutoNum");
        BUCHAR$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buChar");
        BUBLIP$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buBlip");
        TABLST$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tabLst");
        DEFRPR$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "defRPr");
        EXTLST$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        MARL$34 = new QName("", "marL");
        MARR$36 = new QName("", "marR");
        LVL$38 = new QName("", "lvl");
        INDENT$40 = new QName("", "indent");
        ALGN$42 = new QName("", "algn");
        DEFTABSZ$44 = new QName("", "defTabSz");
        RTL$46 = new QName("", "rtl");
        EALNBRK$48 = new QName("", "eaLnBrk");
        FONTALGN$50 = new QName("", "fontAlgn");
        LATINLNBRK$52 = new QName("", "latinLnBrk");
        HANGINGPUNCT$54 = new QName("", "hangingPunct");
    }
}
