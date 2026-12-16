// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextPoint;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextCapsType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextNonNegativePoint;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextStrikeType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextUnderlineType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextFontSize;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STLang;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHyperlink;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextFont;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextUnderlineFillGroupWrapper;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextUnderlineFillFollowText;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextUnderlineLineFollowText;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectContainer;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPatternFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNoFillProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextCharacterPropertiesImpl extends XmlComplexContentImpl implements CTTextCharacterProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName LN$0;
    private static final QName NOFILL$2;
    private static final QName SOLIDFILL$4;
    private static final QName GRADFILL$6;
    private static final QName BLIPFILL$8;
    private static final QName PATTFILL$10;
    private static final QName GRPFILL$12;
    private static final QName EFFECTLST$14;
    private static final QName EFFECTDAG$16;
    private static final QName HIGHLIGHT$18;
    private static final QName ULNTX$20;
    private static final QName ULN$22;
    private static final QName UFILLTX$24;
    private static final QName UFILL$26;
    private static final QName LATIN$28;
    private static final QName EA$30;
    private static final QName CS$32;
    private static final QName SYM$34;
    private static final QName HLINKCLICK$36;
    private static final QName HLINKMOUSEOVER$38;
    private static final QName RTL$40;
    private static final QName EXTLST$42;
    private static final QName KUMIMOJI$44;
    private static final QName LANG$46;
    private static final QName ALTLANG$48;
    private static final QName SZ$50;
    private static final QName B$52;
    private static final QName I$54;
    private static final QName U$56;
    private static final QName STRIKE$58;
    private static final QName KERN$60;
    private static final QName CAP$62;
    private static final QName SPC$64;
    private static final QName NORMALIZEH$66;
    private static final QName BASELINE$68;
    private static final QName NOPROOF$70;
    private static final QName DIRTY$72;
    private static final QName ERR$74;
    private static final QName SMTCLEAN$76;
    private static final QName SMTID$78;
    private static final QName BMK$80;
    
    public CTTextCharacterPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTLineProperties getLn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.LN$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.LN$0) != 0;
        }
    }
    
    @Override
    public void setLn(final CTLineProperties ln) {
        this.generatedSetterHelperImpl(ln, CTTextCharacterPropertiesImpl.LN$0, 0, (short)1);
    }
    
    @Override
    public CTLineProperties addNewLn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.LN$0);
            return target;
        }
    }
    
    @Override
    public void unsetLn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.LN$0, 0);
        }
    }
    
    @Override
    public CTNoFillProperties getNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.NOFILL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.NOFILL$2) != 0;
        }
    }
    
    @Override
    public void setNoFill(final CTNoFillProperties noFill) {
        this.generatedSetterHelperImpl(noFill, CTTextCharacterPropertiesImpl.NOFILL$2, 0, (short)1);
    }
    
    @Override
    public CTNoFillProperties addNewNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.NOFILL$2);
            return target;
        }
    }
    
    @Override
    public void unsetNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.NOFILL$2, 0);
        }
    }
    
    @Override
    public CTSolidColorFillProperties getSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.SOLIDFILL$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.SOLIDFILL$4) != 0;
        }
    }
    
    @Override
    public void setSolidFill(final CTSolidColorFillProperties solidFill) {
        this.generatedSetterHelperImpl(solidFill, CTTextCharacterPropertiesImpl.SOLIDFILL$4, 0, (short)1);
    }
    
    @Override
    public CTSolidColorFillProperties addNewSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.SOLIDFILL$4);
            return target;
        }
    }
    
    @Override
    public void unsetSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.SOLIDFILL$4, 0);
        }
    }
    
    @Override
    public CTGradientFillProperties getGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.GRADFILL$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.GRADFILL$6) != 0;
        }
    }
    
    @Override
    public void setGradFill(final CTGradientFillProperties gradFill) {
        this.generatedSetterHelperImpl(gradFill, CTTextCharacterPropertiesImpl.GRADFILL$6, 0, (short)1);
    }
    
    @Override
    public CTGradientFillProperties addNewGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.GRADFILL$6);
            return target;
        }
    }
    
    @Override
    public void unsetGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.GRADFILL$6, 0);
        }
    }
    
    @Override
    public CTBlipFillProperties getBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.BLIPFILL$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.BLIPFILL$8) != 0;
        }
    }
    
    @Override
    public void setBlipFill(final CTBlipFillProperties blipFill) {
        this.generatedSetterHelperImpl(blipFill, CTTextCharacterPropertiesImpl.BLIPFILL$8, 0, (short)1);
    }
    
    @Override
    public CTBlipFillProperties addNewBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.BLIPFILL$8);
            return target;
        }
    }
    
    @Override
    public void unsetBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.BLIPFILL$8, 0);
        }
    }
    
    @Override
    public CTPatternFillProperties getPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.PATTFILL$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.PATTFILL$10) != 0;
        }
    }
    
    @Override
    public void setPattFill(final CTPatternFillProperties pattFill) {
        this.generatedSetterHelperImpl(pattFill, CTTextCharacterPropertiesImpl.PATTFILL$10, 0, (short)1);
    }
    
    @Override
    public CTPatternFillProperties addNewPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.PATTFILL$10);
            return target;
        }
    }
    
    @Override
    public void unsetPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.PATTFILL$10, 0);
        }
    }
    
    @Override
    public CTGroupFillProperties getGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.GRPFILL$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.GRPFILL$12) != 0;
        }
    }
    
    @Override
    public void setGrpFill(final CTGroupFillProperties grpFill) {
        this.generatedSetterHelperImpl(grpFill, CTTextCharacterPropertiesImpl.GRPFILL$12, 0, (short)1);
    }
    
    @Override
    public CTGroupFillProperties addNewGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.GRPFILL$12);
            return target;
        }
    }
    
    @Override
    public void unsetGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.GRPFILL$12, 0);
        }
    }
    
    @Override
    public CTEffectList getEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.EFFECTLST$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.EFFECTLST$14) != 0;
        }
    }
    
    @Override
    public void setEffectLst(final CTEffectList effectLst) {
        this.generatedSetterHelperImpl(effectLst, CTTextCharacterPropertiesImpl.EFFECTLST$14, 0, (short)1);
    }
    
    @Override
    public CTEffectList addNewEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.EFFECTLST$14);
            return target;
        }
    }
    
    @Override
    public void unsetEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.EFFECTLST$14, 0);
        }
    }
    
    @Override
    public CTEffectContainer getEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.EFFECTDAG$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.EFFECTDAG$16) != 0;
        }
    }
    
    @Override
    public void setEffectDag(final CTEffectContainer effectDag) {
        this.generatedSetterHelperImpl(effectDag, CTTextCharacterPropertiesImpl.EFFECTDAG$16, 0, (short)1);
    }
    
    @Override
    public CTEffectContainer addNewEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.EFFECTDAG$16);
            return target;
        }
    }
    
    @Override
    public void unsetEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.EFFECTDAG$16, 0);
        }
    }
    
    @Override
    public CTColor getHighlight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.HIGHLIGHT$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHighlight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.HIGHLIGHT$18) != 0;
        }
    }
    
    @Override
    public void setHighlight(final CTColor highlight) {
        this.generatedSetterHelperImpl(highlight, CTTextCharacterPropertiesImpl.HIGHLIGHT$18, 0, (short)1);
    }
    
    @Override
    public CTColor addNewHighlight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.HIGHLIGHT$18);
            return target;
        }
    }
    
    @Override
    public void unsetHighlight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.HIGHLIGHT$18, 0);
        }
    }
    
    @Override
    public CTTextUnderlineLineFollowText getULnTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextUnderlineLineFollowText target = null;
            target = (CTTextUnderlineLineFollowText)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.ULNTX$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetULnTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.ULNTX$20) != 0;
        }
    }
    
    @Override
    public void setULnTx(final CTTextUnderlineLineFollowText uLnTx) {
        this.generatedSetterHelperImpl((XmlObject)uLnTx, CTTextCharacterPropertiesImpl.ULNTX$20, 0, (short)1);
    }
    
    @Override
    public CTTextUnderlineLineFollowText addNewULnTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextUnderlineLineFollowText target = null;
            target = (CTTextUnderlineLineFollowText)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.ULNTX$20);
            return target;
        }
    }
    
    @Override
    public void unsetULnTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.ULNTX$20, 0);
        }
    }
    
    @Override
    public CTLineProperties getULn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.ULN$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetULn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.ULN$22) != 0;
        }
    }
    
    @Override
    public void setULn(final CTLineProperties uLn) {
        this.generatedSetterHelperImpl(uLn, CTTextCharacterPropertiesImpl.ULN$22, 0, (short)1);
    }
    
    @Override
    public CTLineProperties addNewULn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.ULN$22);
            return target;
        }
    }
    
    @Override
    public void unsetULn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.ULN$22, 0);
        }
    }
    
    @Override
    public CTTextUnderlineFillFollowText getUFillTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextUnderlineFillFollowText target = null;
            target = (CTTextUnderlineFillFollowText)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.UFILLTX$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUFillTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.UFILLTX$24) != 0;
        }
    }
    
    @Override
    public void setUFillTx(final CTTextUnderlineFillFollowText uFillTx) {
        this.generatedSetterHelperImpl((XmlObject)uFillTx, CTTextCharacterPropertiesImpl.UFILLTX$24, 0, (short)1);
    }
    
    @Override
    public CTTextUnderlineFillFollowText addNewUFillTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextUnderlineFillFollowText target = null;
            target = (CTTextUnderlineFillFollowText)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.UFILLTX$24);
            return target;
        }
    }
    
    @Override
    public void unsetUFillTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.UFILLTX$24, 0);
        }
    }
    
    @Override
    public CTTextUnderlineFillGroupWrapper getUFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextUnderlineFillGroupWrapper target = null;
            target = (CTTextUnderlineFillGroupWrapper)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.UFILL$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.UFILL$26) != 0;
        }
    }
    
    @Override
    public void setUFill(final CTTextUnderlineFillGroupWrapper uFill) {
        this.generatedSetterHelperImpl((XmlObject)uFill, CTTextCharacterPropertiesImpl.UFILL$26, 0, (short)1);
    }
    
    @Override
    public CTTextUnderlineFillGroupWrapper addNewUFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextUnderlineFillGroupWrapper target = null;
            target = (CTTextUnderlineFillGroupWrapper)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.UFILL$26);
            return target;
        }
    }
    
    @Override
    public void unsetUFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.UFILL$26, 0);
        }
    }
    
    @Override
    public CTTextFont getLatin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.LATIN$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLatin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.LATIN$28) != 0;
        }
    }
    
    @Override
    public void setLatin(final CTTextFont latin) {
        this.generatedSetterHelperImpl(latin, CTTextCharacterPropertiesImpl.LATIN$28, 0, (short)1);
    }
    
    @Override
    public CTTextFont addNewLatin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.LATIN$28);
            return target;
        }
    }
    
    @Override
    public void unsetLatin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.LATIN$28, 0);
        }
    }
    
    @Override
    public CTTextFont getEa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.EA$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.EA$30) != 0;
        }
    }
    
    @Override
    public void setEa(final CTTextFont ea) {
        this.generatedSetterHelperImpl(ea, CTTextCharacterPropertiesImpl.EA$30, 0, (short)1);
    }
    
    @Override
    public CTTextFont addNewEa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.EA$30);
            return target;
        }
    }
    
    @Override
    public void unsetEa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.EA$30, 0);
        }
    }
    
    @Override
    public CTTextFont getCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.CS$32, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.CS$32) != 0;
        }
    }
    
    @Override
    public void setCs(final CTTextFont cs) {
        this.generatedSetterHelperImpl(cs, CTTextCharacterPropertiesImpl.CS$32, 0, (short)1);
    }
    
    @Override
    public CTTextFont addNewCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.CS$32);
            return target;
        }
    }
    
    @Override
    public void unsetCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.CS$32, 0);
        }
    }
    
    @Override
    public CTTextFont getSym() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.SYM$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSym() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.SYM$34) != 0;
        }
    }
    
    @Override
    public void setSym(final CTTextFont sym) {
        this.generatedSetterHelperImpl(sym, CTTextCharacterPropertiesImpl.SYM$34, 0, (short)1);
    }
    
    @Override
    public CTTextFont addNewSym() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.SYM$34);
            return target;
        }
    }
    
    @Override
    public void unsetSym() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.SYM$34, 0);
        }
    }
    
    @Override
    public CTHyperlink getHlinkClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.HLINKCLICK$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHlinkClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.HLINKCLICK$36) != 0;
        }
    }
    
    @Override
    public void setHlinkClick(final CTHyperlink hlinkClick) {
        this.generatedSetterHelperImpl(hlinkClick, CTTextCharacterPropertiesImpl.HLINKCLICK$36, 0, (short)1);
    }
    
    @Override
    public CTHyperlink addNewHlinkClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.HLINKCLICK$36);
            return target;
        }
    }
    
    @Override
    public void unsetHlinkClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.HLINKCLICK$36, 0);
        }
    }
    
    @Override
    public CTHyperlink getHlinkMouseOver() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.HLINKMOUSEOVER$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHlinkMouseOver() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.HLINKMOUSEOVER$38) != 0;
        }
    }
    
    @Override
    public void setHlinkMouseOver(final CTHyperlink hlinkMouseOver) {
        this.generatedSetterHelperImpl(hlinkMouseOver, CTTextCharacterPropertiesImpl.HLINKMOUSEOVER$38, 0, (short)1);
    }
    
    @Override
    public CTHyperlink addNewHlinkMouseOver() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.HLINKMOUSEOVER$38);
            return target;
        }
    }
    
    @Override
    public void unsetHlinkMouseOver() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.HLINKMOUSEOVER$38, 0);
        }
    }
    
    @Override
    public CTBoolean getRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.RTL$40, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.RTL$40) != 0;
        }
    }
    
    @Override
    public void setRtl(final CTBoolean rtl) {
        this.generatedSetterHelperImpl((XmlObject)rtl, CTTextCharacterPropertiesImpl.RTL$40, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.RTL$40);
            return target;
        }
    }
    
    @Override
    public void unsetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.RTL$40, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTextCharacterPropertiesImpl.EXTLST$42, 0);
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
            return this.get_store().count_elements(CTTextCharacterPropertiesImpl.EXTLST$42) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTextCharacterPropertiesImpl.EXTLST$42, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTextCharacterPropertiesImpl.EXTLST$42);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextCharacterPropertiesImpl.EXTLST$42, 0);
        }
    }
    
    @Override
    public boolean getKumimoji() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KUMIMOJI$44);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetKumimoji() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KUMIMOJI$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetKumimoji() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KUMIMOJI$44) != null;
        }
    }
    
    @Override
    public void setKumimoji(final boolean kumimoji) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KUMIMOJI$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.KUMIMOJI$44);
            }
            target.setBooleanValue(kumimoji);
        }
    }
    
    @Override
    public void xsetKumimoji(final XmlBoolean kumimoji) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KUMIMOJI$44);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.KUMIMOJI$44);
            }
            target.set(kumimoji);
        }
    }
    
    @Override
    public void unsetKumimoji() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.KUMIMOJI$44);
        }
    }
    
    @Override
    public String getLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.LANG$46);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STLang xgetLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.LANG$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.LANG$46) != null;
        }
    }
    
    @Override
    public void setLang(final String lang) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.LANG$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.LANG$46);
            }
            target.setStringValue(lang);
        }
    }
    
    @Override
    public void xsetLang(final STLang lang) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.LANG$46);
            if (target == null) {
                target = (STLang)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.LANG$46);
            }
            target.set(lang);
        }
    }
    
    @Override
    public void unsetLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.LANG$46);
        }
    }
    
    @Override
    public String getAltLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ALTLANG$48);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STLang xgetAltLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ALTLANG$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetAltLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ALTLANG$48) != null;
        }
    }
    
    @Override
    public void setAltLang(final String altLang) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ALTLANG$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.ALTLANG$48);
            }
            target.setStringValue(altLang);
        }
    }
    
    @Override
    public void xsetAltLang(final STLang altLang) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ALTLANG$48);
            if (target == null) {
                target = (STLang)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.ALTLANG$48);
            }
            target.set(altLang);
        }
    }
    
    @Override
    public void unsetAltLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.ALTLANG$48);
        }
    }
    
    @Override
    public int getSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SZ$50);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STTextFontSize xgetSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextFontSize target = null;
            target = (STTextFontSize)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SZ$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SZ$50) != null;
        }
    }
    
    @Override
    public void setSz(final int sz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SZ$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.SZ$50);
            }
            target.setIntValue(sz);
        }
    }
    
    @Override
    public void xsetSz(final STTextFontSize sz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextFontSize target = null;
            target = (STTextFontSize)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SZ$50);
            if (target == null) {
                target = (STTextFontSize)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.SZ$50);
            }
            target.set(sz);
        }
    }
    
    @Override
    public void unsetSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.SZ$50);
        }
    }
    
    @Override
    public boolean getB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.B$52);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.B$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.B$52) != null;
        }
    }
    
    @Override
    public void setB(final boolean b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.B$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.B$52);
            }
            target.setBooleanValue(b);
        }
    }
    
    @Override
    public void xsetB(final XmlBoolean b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.B$52);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.B$52);
            }
            target.set(b);
        }
    }
    
    @Override
    public void unsetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.B$52);
        }
    }
    
    @Override
    public boolean getI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.I$54);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.I$54);
            return target;
        }
    }
    
    @Override
    public boolean isSetI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.I$54) != null;
        }
    }
    
    @Override
    public void setI(final boolean iValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.I$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.I$54);
            }
            target.setBooleanValue(iValue);
        }
    }
    
    @Override
    public void xsetI(final XmlBoolean iValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.I$54);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.I$54);
            }
            target.set(iValue);
        }
    }
    
    @Override
    public void unsetI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.I$54);
        }
    }
    
    @Override
    public STTextUnderlineType.Enum getU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.U$56);
            if (target == null) {
                return null;
            }
            return (STTextUnderlineType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextUnderlineType xgetU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextUnderlineType target = null;
            target = (STTextUnderlineType)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.U$56);
            return target;
        }
    }
    
    @Override
    public boolean isSetU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.U$56) != null;
        }
    }
    
    @Override
    public void setU(final STTextUnderlineType.Enum u) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.U$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.U$56);
            }
            target.setEnumValue(u);
        }
    }
    
    @Override
    public void xsetU(final STTextUnderlineType u) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextUnderlineType target = null;
            target = (STTextUnderlineType)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.U$56);
            if (target == null) {
                target = (STTextUnderlineType)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.U$56);
            }
            target.set(u);
        }
    }
    
    @Override
    public void unsetU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.U$56);
        }
    }
    
    @Override
    public STTextStrikeType.Enum getStrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.STRIKE$58);
            if (target == null) {
                return null;
            }
            return (STTextStrikeType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextStrikeType xgetStrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextStrikeType target = null;
            target = (STTextStrikeType)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.STRIKE$58);
            return target;
        }
    }
    
    @Override
    public boolean isSetStrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.STRIKE$58) != null;
        }
    }
    
    @Override
    public void setStrike(final STTextStrikeType.Enum strike) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.STRIKE$58);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.STRIKE$58);
            }
            target.setEnumValue(strike);
        }
    }
    
    @Override
    public void xsetStrike(final STTextStrikeType strike) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextStrikeType target = null;
            target = (STTextStrikeType)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.STRIKE$58);
            if (target == null) {
                target = (STTextStrikeType)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.STRIKE$58);
            }
            target.set(strike);
        }
    }
    
    @Override
    public void unsetStrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.STRIKE$58);
        }
    }
    
    @Override
    public int getKern() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KERN$60);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STTextNonNegativePoint xgetKern() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextNonNegativePoint target = null;
            target = (STTextNonNegativePoint)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KERN$60);
            return target;
        }
    }
    
    @Override
    public boolean isSetKern() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KERN$60) != null;
        }
    }
    
    @Override
    public void setKern(final int kern) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KERN$60);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.KERN$60);
            }
            target.setIntValue(kern);
        }
    }
    
    @Override
    public void xsetKern(final STTextNonNegativePoint kern) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextNonNegativePoint target = null;
            target = (STTextNonNegativePoint)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.KERN$60);
            if (target == null) {
                target = (STTextNonNegativePoint)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.KERN$60);
            }
            target.set((XmlObject)kern);
        }
    }
    
    @Override
    public void unsetKern() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.KERN$60);
        }
    }
    
    @Override
    public STTextCapsType.Enum getCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.CAP$62);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.CAP$62);
            }
            if (target == null) {
                return null;
            }
            return (STTextCapsType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextCapsType xgetCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextCapsType target = null;
            target = (STTextCapsType)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.CAP$62);
            if (target == null) {
                target = (STTextCapsType)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.CAP$62);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.CAP$62) != null;
        }
    }
    
    @Override
    public void setCap(final STTextCapsType.Enum cap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.CAP$62);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.CAP$62);
            }
            target.setEnumValue(cap);
        }
    }
    
    @Override
    public void xsetCap(final STTextCapsType cap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextCapsType target = null;
            target = (STTextCapsType)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.CAP$62);
            if (target == null) {
                target = (STTextCapsType)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.CAP$62);
            }
            target.set(cap);
        }
    }
    
    @Override
    public void unsetCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.CAP$62);
        }
    }
    
    @Override
    public Object getSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SPC$64);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTextPoint xgetSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextPoint target = null;
            target = (STTextPoint)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SPC$64);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SPC$64) != null;
        }
    }
    
    @Override
    public void setSpc(final Object spc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SPC$64);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.SPC$64);
            }
            target.setObjectValue(spc);
        }
    }
    
    @Override
    public void xsetSpc(final STTextPoint spc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextPoint target = null;
            target = (STTextPoint)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SPC$64);
            if (target == null) {
                target = (STTextPoint)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.SPC$64);
            }
            target.set(spc);
        }
    }
    
    @Override
    public void unsetSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.SPC$64);
        }
    }
    
    @Override
    public boolean getNormalizeH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NORMALIZEH$66);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNormalizeH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NORMALIZEH$66);
            return target;
        }
    }
    
    @Override
    public boolean isSetNormalizeH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NORMALIZEH$66) != null;
        }
    }
    
    @Override
    public void setNormalizeH(final boolean normalizeH) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NORMALIZEH$66);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.NORMALIZEH$66);
            }
            target.setBooleanValue(normalizeH);
        }
    }
    
    @Override
    public void xsetNormalizeH(final XmlBoolean normalizeH) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NORMALIZEH$66);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.NORMALIZEH$66);
            }
            target.set(normalizeH);
        }
    }
    
    @Override
    public void unsetNormalizeH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.NORMALIZEH$66);
        }
    }
    
    @Override
    public Object getBaseline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BASELINE$68);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetBaseline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BASELINE$68);
            return target;
        }
    }
    
    @Override
    public boolean isSetBaseline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BASELINE$68) != null;
        }
    }
    
    @Override
    public void setBaseline(final Object baseline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BASELINE$68);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.BASELINE$68);
            }
            target.setObjectValue(baseline);
        }
    }
    
    @Override
    public void xsetBaseline(final STPercentage baseline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BASELINE$68);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.BASELINE$68);
            }
            target.set(baseline);
        }
    }
    
    @Override
    public void unsetBaseline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.BASELINE$68);
        }
    }
    
    @Override
    public boolean getNoProof() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NOPROOF$70);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetNoProof() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NOPROOF$70);
            return target;
        }
    }
    
    @Override
    public boolean isSetNoProof() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NOPROOF$70) != null;
        }
    }
    
    @Override
    public void setNoProof(final boolean noProof) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NOPROOF$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.NOPROOF$70);
            }
            target.setBooleanValue(noProof);
        }
    }
    
    @Override
    public void xsetNoProof(final XmlBoolean noProof) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.NOPROOF$70);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.NOPROOF$70);
            }
            target.set(noProof);
        }
    }
    
    @Override
    public void unsetNoProof() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.NOPROOF$70);
        }
    }
    
    @Override
    public boolean getDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.DIRTY$72);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.DIRTY$72);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.DIRTY$72);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.DIRTY$72);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.DIRTY$72) != null;
        }
    }
    
    @Override
    public void setDirty(final boolean dirty) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.DIRTY$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.DIRTY$72);
            }
            target.setBooleanValue(dirty);
        }
    }
    
    @Override
    public void xsetDirty(final XmlBoolean dirty) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.DIRTY$72);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.DIRTY$72);
            }
            target.set(dirty);
        }
    }
    
    @Override
    public void unsetDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.DIRTY$72);
        }
    }
    
    @Override
    public boolean getErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ERR$74);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.ERR$74);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ERR$74);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.ERR$74);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ERR$74) != null;
        }
    }
    
    @Override
    public void setErr(final boolean err) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ERR$74);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.ERR$74);
            }
            target.setBooleanValue(err);
        }
    }
    
    @Override
    public void xsetErr(final XmlBoolean err) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.ERR$74);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.ERR$74);
            }
            target.set(err);
        }
    }
    
    @Override
    public void unsetErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.ERR$74);
        }
    }
    
    @Override
    public boolean getSmtClean() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTCLEAN$76);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.SMTCLEAN$76);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSmtClean() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTCLEAN$76);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.SMTCLEAN$76);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSmtClean() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTCLEAN$76) != null;
        }
    }
    
    @Override
    public void setSmtClean(final boolean smtClean) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTCLEAN$76);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.SMTCLEAN$76);
            }
            target.setBooleanValue(smtClean);
        }
    }
    
    @Override
    public void xsetSmtClean(final XmlBoolean smtClean) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTCLEAN$76);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.SMTCLEAN$76);
            }
            target.set(smtClean);
        }
    }
    
    @Override
    public void unsetSmtClean() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.SMTCLEAN$76);
        }
    }
    
    @Override
    public long getSmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTID$78);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.SMTID$78);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetSmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTID$78);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTTextCharacterPropertiesImpl.SMTID$78);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTID$78) != null;
        }
    }
    
    @Override
    public void setSmtId(final long smtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTID$78);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.SMTID$78);
            }
            target.setLongValue(smtId);
        }
    }
    
    @Override
    public void xsetSmtId(final XmlUnsignedInt smtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.SMTID$78);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.SMTID$78);
            }
            target.set(smtId);
        }
    }
    
    @Override
    public void unsetSmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.SMTID$78);
        }
    }
    
    @Override
    public String getBmk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BMK$80);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetBmk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BMK$80);
            return target;
        }
    }
    
    @Override
    public boolean isSetBmk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BMK$80) != null;
        }
    }
    
    @Override
    public void setBmk(final String bmk) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BMK$80);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.BMK$80);
            }
            target.setStringValue(bmk);
        }
    }
    
    @Override
    public void xsetBmk(final XmlString bmk) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextCharacterPropertiesImpl.BMK$80);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTextCharacterPropertiesImpl.BMK$80);
            }
            target.set(bmk);
        }
    }
    
    @Override
    public void unsetBmk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextCharacterPropertiesImpl.BMK$80);
        }
    }
    
    static {
        LN$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ln");
        NOFILL$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "noFill");
        SOLIDFILL$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "solidFill");
        GRADFILL$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gradFill");
        BLIPFILL$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blipFill");
        PATTFILL$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pattFill");
        GRPFILL$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "grpFill");
        EFFECTLST$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectLst");
        EFFECTDAG$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectDag");
        HIGHLIGHT$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "highlight");
        ULNTX$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "uLnTx");
        ULN$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "uLn");
        UFILLTX$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "uFillTx");
        UFILL$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "uFill");
        LATIN$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "latin");
        EA$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ea");
        CS$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cs");
        SYM$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sym");
        HLINKCLICK$36 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hlinkClick");
        HLINKMOUSEOVER$38 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hlinkMouseOver");
        RTL$40 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "rtl");
        EXTLST$42 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        KUMIMOJI$44 = new QName("", "kumimoji");
        LANG$46 = new QName("", "lang");
        ALTLANG$48 = new QName("", "altLang");
        SZ$50 = new QName("", "sz");
        B$52 = new QName("", "b");
        I$54 = new QName("", "i");
        U$56 = new QName("", "u");
        STRIKE$58 = new QName("", "strike");
        KERN$60 = new QName("", "kern");
        CAP$62 = new QName("", "cap");
        SPC$64 = new QName("", "spc");
        NORMALIZEH$66 = new QName("", "normalizeH");
        BASELINE$68 = new QName("", "baseline");
        NOPROOF$70 = new QName("", "noProof");
        DIRTY$72 = new QName("", "dirty");
        ERR$74 = new QName("", "err");
        SMTCLEAN$76 = new QName("", "smtClean");
        SMTID$78 = new QName("", "smtId");
        BMK$80 = new QName("", "bmk");
    }
}
