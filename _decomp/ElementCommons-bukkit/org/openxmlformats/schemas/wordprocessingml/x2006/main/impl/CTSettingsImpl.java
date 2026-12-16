// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.schemaLibrary.x2006.main.CTSchemaLibrary;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSmartTagType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTReadingModeInkLockDown;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCaptions;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEmpty;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTColorSchemeMapping;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLanguage;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTMathPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocRsids;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocVars;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCompat;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEdnDocProps;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFtnDocProps;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShapeDefaults;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSaveThroughXslt;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTKinsoku;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCharacterSpacing;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumberOrPrecent;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTwipsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocProtect;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChangesView;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMailMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTStyleSort;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTStylePaneFilter;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRel;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTProof;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTWritingStyle;
import java.util.List;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTZoom;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTView;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTWriteProtection;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSettings;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSettingsImpl extends XmlComplexContentImpl implements CTSettings
{
    private static final long serialVersionUID = 1L;
    private static final QName WRITEPROTECTION$0;
    private static final QName VIEW$2;
    private static final QName ZOOM$4;
    private static final QName REMOVEPERSONALINFORMATION$6;
    private static final QName REMOVEDATEANDTIME$8;
    private static final QName DONOTDISPLAYPAGEBOUNDARIES$10;
    private static final QName DISPLAYBACKGROUNDSHAPE$12;
    private static final QName PRINTPOSTSCRIPTOVERTEXT$14;
    private static final QName PRINTFRACTIONALCHARACTERWIDTH$16;
    private static final QName PRINTFORMSDATA$18;
    private static final QName EMBEDTRUETYPEFONTS$20;
    private static final QName EMBEDSYSTEMFONTS$22;
    private static final QName SAVESUBSETFONTS$24;
    private static final QName SAVEFORMSDATA$26;
    private static final QName MIRRORMARGINS$28;
    private static final QName ALIGNBORDERSANDEDGES$30;
    private static final QName BORDERSDONOTSURROUNDHEADER$32;
    private static final QName BORDERSDONOTSURROUNDFOOTER$34;
    private static final QName GUTTERATTOP$36;
    private static final QName HIDESPELLINGERRORS$38;
    private static final QName HIDEGRAMMATICALERRORS$40;
    private static final QName ACTIVEWRITINGSTYLE$42;
    private static final QName PROOFSTATE$44;
    private static final QName FORMSDESIGN$46;
    private static final QName ATTACHEDTEMPLATE$48;
    private static final QName LINKSTYLES$50;
    private static final QName STYLEPANEFORMATFILTER$52;
    private static final QName STYLEPANESORTMETHOD$54;
    private static final QName DOCUMENTTYPE$56;
    private static final QName MAILMERGE$58;
    private static final QName REVISIONVIEW$60;
    private static final QName TRACKREVISIONS$62;
    private static final QName DONOTTRACKMOVES$64;
    private static final QName DONOTTRACKFORMATTING$66;
    private static final QName DOCUMENTPROTECTION$68;
    private static final QName AUTOFORMATOVERRIDE$70;
    private static final QName STYLELOCKTHEME$72;
    private static final QName STYLELOCKQFSET$74;
    private static final QName DEFAULTTABSTOP$76;
    private static final QName AUTOHYPHENATION$78;
    private static final QName CONSECUTIVEHYPHENLIMIT$80;
    private static final QName HYPHENATIONZONE$82;
    private static final QName DONOTHYPHENATECAPS$84;
    private static final QName SHOWENVELOPE$86;
    private static final QName SUMMARYLENGTH$88;
    private static final QName CLICKANDTYPESTYLE$90;
    private static final QName DEFAULTTABLESTYLE$92;
    private static final QName EVENANDODDHEADERS$94;
    private static final QName BOOKFOLDREVPRINTING$96;
    private static final QName BOOKFOLDPRINTING$98;
    private static final QName BOOKFOLDPRINTINGSHEETS$100;
    private static final QName DRAWINGGRIDHORIZONTALSPACING$102;
    private static final QName DRAWINGGRIDVERTICALSPACING$104;
    private static final QName DISPLAYHORIZONTALDRAWINGGRIDEVERY$106;
    private static final QName DISPLAYVERTICALDRAWINGGRIDEVERY$108;
    private static final QName DONOTUSEMARGINSFORDRAWINGGRIDORIGIN$110;
    private static final QName DRAWINGGRIDHORIZONTALORIGIN$112;
    private static final QName DRAWINGGRIDVERTICALORIGIN$114;
    private static final QName DONOTSHADEFORMDATA$116;
    private static final QName NOPUNCTUATIONKERNING$118;
    private static final QName CHARACTERSPACINGCONTROL$120;
    private static final QName PRINTTWOONONE$122;
    private static final QName STRICTFIRSTANDLASTCHARS$124;
    private static final QName NOLINEBREAKSAFTER$126;
    private static final QName NOLINEBREAKSBEFORE$128;
    private static final QName SAVEPREVIEWPICTURE$130;
    private static final QName DONOTVALIDATEAGAINSTSCHEMA$132;
    private static final QName SAVEINVALIDXML$134;
    private static final QName IGNOREMIXEDCONTENT$136;
    private static final QName ALWAYSSHOWPLACEHOLDERTEXT$138;
    private static final QName DONOTDEMARCATEINVALIDXML$140;
    private static final QName SAVEXMLDATAONLY$142;
    private static final QName USEXSLTWHENSAVING$144;
    private static final QName SAVETHROUGHXSLT$146;
    private static final QName SHOWXMLTAGS$148;
    private static final QName ALWAYSMERGEEMPTYNAMESPACE$150;
    private static final QName UPDATEFIELDS$152;
    private static final QName HDRSHAPEDEFAULTS$154;
    private static final QName FOOTNOTEPR$156;
    private static final QName ENDNOTEPR$158;
    private static final QName COMPAT$160;
    private static final QName DOCVARS$162;
    private static final QName RSIDS$164;
    private static final QName MATHPR$166;
    private static final QName ATTACHEDSCHEMA$168;
    private static final QName THEMEFONTLANG$170;
    private static final QName CLRSCHEMEMAPPING$172;
    private static final QName DONOTINCLUDESUBDOCSINSTATS$174;
    private static final QName DONOTAUTOCOMPRESSPICTURES$176;
    private static final QName FORCEUPGRADE$178;
    private static final QName CAPTIONS$180;
    private static final QName READMODEINKLOCKDOWN$182;
    private static final QName SMARTTAGTYPE$184;
    private static final QName SCHEMALIBRARY$186;
    private static final QName SHAPEDEFAULTS$188;
    private static final QName DONOTEMBEDSMARTTAGS$190;
    private static final QName DECIMALSYMBOL$192;
    private static final QName LISTSEPARATOR$194;
    
    public CTSettingsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTWriteProtection getWriteProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWriteProtection target = null;
            target = (CTWriteProtection)this.get_store().find_element_user(CTSettingsImpl.WRITEPROTECTION$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWriteProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.WRITEPROTECTION$0) != 0;
        }
    }
    
    @Override
    public void setWriteProtection(final CTWriteProtection writeProtection) {
        this.generatedSetterHelperImpl((XmlObject)writeProtection, CTSettingsImpl.WRITEPROTECTION$0, 0, (short)1);
    }
    
    @Override
    public CTWriteProtection addNewWriteProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWriteProtection target = null;
            target = (CTWriteProtection)this.get_store().add_element_user(CTSettingsImpl.WRITEPROTECTION$0);
            return target;
        }
    }
    
    @Override
    public void unsetWriteProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.WRITEPROTECTION$0, 0);
        }
    }
    
    @Override
    public CTView getView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTView target = null;
            target = (CTView)this.get_store().find_element_user(CTSettingsImpl.VIEW$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.VIEW$2) != 0;
        }
    }
    
    @Override
    public void setView(final CTView view) {
        this.generatedSetterHelperImpl((XmlObject)view, CTSettingsImpl.VIEW$2, 0, (short)1);
    }
    
    @Override
    public CTView addNewView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTView target = null;
            target = (CTView)this.get_store().add_element_user(CTSettingsImpl.VIEW$2);
            return target;
        }
    }
    
    @Override
    public void unsetView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.VIEW$2, 0);
        }
    }
    
    @Override
    public CTZoom getZoom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTZoom target = null;
            target = (CTZoom)this.get_store().find_element_user(CTSettingsImpl.ZOOM$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetZoom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.ZOOM$4) != 0;
        }
    }
    
    @Override
    public void setZoom(final CTZoom zoom) {
        this.generatedSetterHelperImpl(zoom, CTSettingsImpl.ZOOM$4, 0, (short)1);
    }
    
    @Override
    public CTZoom addNewZoom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTZoom target = null;
            target = (CTZoom)this.get_store().add_element_user(CTSettingsImpl.ZOOM$4);
            return target;
        }
    }
    
    @Override
    public void unsetZoom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.ZOOM$4, 0);
        }
    }
    
    @Override
    public CTOnOff getRemovePersonalInformation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.REMOVEPERSONALINFORMATION$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRemovePersonalInformation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.REMOVEPERSONALINFORMATION$6) != 0;
        }
    }
    
    @Override
    public void setRemovePersonalInformation(final CTOnOff removePersonalInformation) {
        this.generatedSetterHelperImpl(removePersonalInformation, CTSettingsImpl.REMOVEPERSONALINFORMATION$6, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewRemovePersonalInformation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.REMOVEPERSONALINFORMATION$6);
            return target;
        }
    }
    
    @Override
    public void unsetRemovePersonalInformation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.REMOVEPERSONALINFORMATION$6, 0);
        }
    }
    
    @Override
    public CTOnOff getRemoveDateAndTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.REMOVEDATEANDTIME$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRemoveDateAndTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.REMOVEDATEANDTIME$8) != 0;
        }
    }
    
    @Override
    public void setRemoveDateAndTime(final CTOnOff removeDateAndTime) {
        this.generatedSetterHelperImpl(removeDateAndTime, CTSettingsImpl.REMOVEDATEANDTIME$8, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewRemoveDateAndTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.REMOVEDATEANDTIME$8);
            return target;
        }
    }
    
    @Override
    public void unsetRemoveDateAndTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.REMOVEDATEANDTIME$8, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotDisplayPageBoundaries() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTDISPLAYPAGEBOUNDARIES$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotDisplayPageBoundaries() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTDISPLAYPAGEBOUNDARIES$10) != 0;
        }
    }
    
    @Override
    public void setDoNotDisplayPageBoundaries(final CTOnOff doNotDisplayPageBoundaries) {
        this.generatedSetterHelperImpl(doNotDisplayPageBoundaries, CTSettingsImpl.DONOTDISPLAYPAGEBOUNDARIES$10, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotDisplayPageBoundaries() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTDISPLAYPAGEBOUNDARIES$10);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotDisplayPageBoundaries() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTDISPLAYPAGEBOUNDARIES$10, 0);
        }
    }
    
    @Override
    public CTOnOff getDisplayBackgroundShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DISPLAYBACKGROUNDSHAPE$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDisplayBackgroundShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DISPLAYBACKGROUNDSHAPE$12) != 0;
        }
    }
    
    @Override
    public void setDisplayBackgroundShape(final CTOnOff displayBackgroundShape) {
        this.generatedSetterHelperImpl(displayBackgroundShape, CTSettingsImpl.DISPLAYBACKGROUNDSHAPE$12, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDisplayBackgroundShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DISPLAYBACKGROUNDSHAPE$12);
            return target;
        }
    }
    
    @Override
    public void unsetDisplayBackgroundShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DISPLAYBACKGROUNDSHAPE$12, 0);
        }
    }
    
    @Override
    public CTOnOff getPrintPostScriptOverText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.PRINTPOSTSCRIPTOVERTEXT$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrintPostScriptOverText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.PRINTPOSTSCRIPTOVERTEXT$14) != 0;
        }
    }
    
    @Override
    public void setPrintPostScriptOverText(final CTOnOff printPostScriptOverText) {
        this.generatedSetterHelperImpl(printPostScriptOverText, CTSettingsImpl.PRINTPOSTSCRIPTOVERTEXT$14, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewPrintPostScriptOverText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.PRINTPOSTSCRIPTOVERTEXT$14);
            return target;
        }
    }
    
    @Override
    public void unsetPrintPostScriptOverText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.PRINTPOSTSCRIPTOVERTEXT$14, 0);
        }
    }
    
    @Override
    public CTOnOff getPrintFractionalCharacterWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.PRINTFRACTIONALCHARACTERWIDTH$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrintFractionalCharacterWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.PRINTFRACTIONALCHARACTERWIDTH$16) != 0;
        }
    }
    
    @Override
    public void setPrintFractionalCharacterWidth(final CTOnOff printFractionalCharacterWidth) {
        this.generatedSetterHelperImpl(printFractionalCharacterWidth, CTSettingsImpl.PRINTFRACTIONALCHARACTERWIDTH$16, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewPrintFractionalCharacterWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.PRINTFRACTIONALCHARACTERWIDTH$16);
            return target;
        }
    }
    
    @Override
    public void unsetPrintFractionalCharacterWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.PRINTFRACTIONALCHARACTERWIDTH$16, 0);
        }
    }
    
    @Override
    public CTOnOff getPrintFormsData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.PRINTFORMSDATA$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrintFormsData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.PRINTFORMSDATA$18) != 0;
        }
    }
    
    @Override
    public void setPrintFormsData(final CTOnOff printFormsData) {
        this.generatedSetterHelperImpl(printFormsData, CTSettingsImpl.PRINTFORMSDATA$18, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewPrintFormsData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.PRINTFORMSDATA$18);
            return target;
        }
    }
    
    @Override
    public void unsetPrintFormsData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.PRINTFORMSDATA$18, 0);
        }
    }
    
    @Override
    public CTOnOff getEmbedTrueTypeFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.EMBEDTRUETYPEFONTS$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEmbedTrueTypeFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.EMBEDTRUETYPEFONTS$20) != 0;
        }
    }
    
    @Override
    public void setEmbedTrueTypeFonts(final CTOnOff embedTrueTypeFonts) {
        this.generatedSetterHelperImpl(embedTrueTypeFonts, CTSettingsImpl.EMBEDTRUETYPEFONTS$20, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewEmbedTrueTypeFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.EMBEDTRUETYPEFONTS$20);
            return target;
        }
    }
    
    @Override
    public void unsetEmbedTrueTypeFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.EMBEDTRUETYPEFONTS$20, 0);
        }
    }
    
    @Override
    public CTOnOff getEmbedSystemFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.EMBEDSYSTEMFONTS$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEmbedSystemFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.EMBEDSYSTEMFONTS$22) != 0;
        }
    }
    
    @Override
    public void setEmbedSystemFonts(final CTOnOff embedSystemFonts) {
        this.generatedSetterHelperImpl(embedSystemFonts, CTSettingsImpl.EMBEDSYSTEMFONTS$22, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewEmbedSystemFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.EMBEDSYSTEMFONTS$22);
            return target;
        }
    }
    
    @Override
    public void unsetEmbedSystemFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.EMBEDSYSTEMFONTS$22, 0);
        }
    }
    
    @Override
    public CTOnOff getSaveSubsetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.SAVESUBSETFONTS$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSaveSubsetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SAVESUBSETFONTS$24) != 0;
        }
    }
    
    @Override
    public void setSaveSubsetFonts(final CTOnOff saveSubsetFonts) {
        this.generatedSetterHelperImpl(saveSubsetFonts, CTSettingsImpl.SAVESUBSETFONTS$24, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSaveSubsetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.SAVESUBSETFONTS$24);
            return target;
        }
    }
    
    @Override
    public void unsetSaveSubsetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SAVESUBSETFONTS$24, 0);
        }
    }
    
    @Override
    public CTOnOff getSaveFormsData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.SAVEFORMSDATA$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSaveFormsData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SAVEFORMSDATA$26) != 0;
        }
    }
    
    @Override
    public void setSaveFormsData(final CTOnOff saveFormsData) {
        this.generatedSetterHelperImpl(saveFormsData, CTSettingsImpl.SAVEFORMSDATA$26, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSaveFormsData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.SAVEFORMSDATA$26);
            return target;
        }
    }
    
    @Override
    public void unsetSaveFormsData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SAVEFORMSDATA$26, 0);
        }
    }
    
    @Override
    public CTOnOff getMirrorMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.MIRRORMARGINS$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMirrorMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.MIRRORMARGINS$28) != 0;
        }
    }
    
    @Override
    public void setMirrorMargins(final CTOnOff mirrorMargins) {
        this.generatedSetterHelperImpl(mirrorMargins, CTSettingsImpl.MIRRORMARGINS$28, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewMirrorMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.MIRRORMARGINS$28);
            return target;
        }
    }
    
    @Override
    public void unsetMirrorMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.MIRRORMARGINS$28, 0);
        }
    }
    
    @Override
    public CTOnOff getAlignBordersAndEdges() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.ALIGNBORDERSANDEDGES$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAlignBordersAndEdges() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.ALIGNBORDERSANDEDGES$30) != 0;
        }
    }
    
    @Override
    public void setAlignBordersAndEdges(final CTOnOff alignBordersAndEdges) {
        this.generatedSetterHelperImpl(alignBordersAndEdges, CTSettingsImpl.ALIGNBORDERSANDEDGES$30, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewAlignBordersAndEdges() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.ALIGNBORDERSANDEDGES$30);
            return target;
        }
    }
    
    @Override
    public void unsetAlignBordersAndEdges() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.ALIGNBORDERSANDEDGES$30, 0);
        }
    }
    
    @Override
    public CTOnOff getBordersDoNotSurroundHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.BORDERSDONOTSURROUNDHEADER$32, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBordersDoNotSurroundHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.BORDERSDONOTSURROUNDHEADER$32) != 0;
        }
    }
    
    @Override
    public void setBordersDoNotSurroundHeader(final CTOnOff bordersDoNotSurroundHeader) {
        this.generatedSetterHelperImpl(bordersDoNotSurroundHeader, CTSettingsImpl.BORDERSDONOTSURROUNDHEADER$32, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewBordersDoNotSurroundHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.BORDERSDONOTSURROUNDHEADER$32);
            return target;
        }
    }
    
    @Override
    public void unsetBordersDoNotSurroundHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.BORDERSDONOTSURROUNDHEADER$32, 0);
        }
    }
    
    @Override
    public CTOnOff getBordersDoNotSurroundFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.BORDERSDONOTSURROUNDFOOTER$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBordersDoNotSurroundFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.BORDERSDONOTSURROUNDFOOTER$34) != 0;
        }
    }
    
    @Override
    public void setBordersDoNotSurroundFooter(final CTOnOff bordersDoNotSurroundFooter) {
        this.generatedSetterHelperImpl(bordersDoNotSurroundFooter, CTSettingsImpl.BORDERSDONOTSURROUNDFOOTER$34, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewBordersDoNotSurroundFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.BORDERSDONOTSURROUNDFOOTER$34);
            return target;
        }
    }
    
    @Override
    public void unsetBordersDoNotSurroundFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.BORDERSDONOTSURROUNDFOOTER$34, 0);
        }
    }
    
    @Override
    public CTOnOff getGutterAtTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.GUTTERATTOP$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGutterAtTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.GUTTERATTOP$36) != 0;
        }
    }
    
    @Override
    public void setGutterAtTop(final CTOnOff gutterAtTop) {
        this.generatedSetterHelperImpl(gutterAtTop, CTSettingsImpl.GUTTERATTOP$36, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewGutterAtTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.GUTTERATTOP$36);
            return target;
        }
    }
    
    @Override
    public void unsetGutterAtTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.GUTTERATTOP$36, 0);
        }
    }
    
    @Override
    public CTOnOff getHideSpellingErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.HIDESPELLINGERRORS$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHideSpellingErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.HIDESPELLINGERRORS$38) != 0;
        }
    }
    
    @Override
    public void setHideSpellingErrors(final CTOnOff hideSpellingErrors) {
        this.generatedSetterHelperImpl(hideSpellingErrors, CTSettingsImpl.HIDESPELLINGERRORS$38, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewHideSpellingErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.HIDESPELLINGERRORS$38);
            return target;
        }
    }
    
    @Override
    public void unsetHideSpellingErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.HIDESPELLINGERRORS$38, 0);
        }
    }
    
    @Override
    public CTOnOff getHideGrammaticalErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.HIDEGRAMMATICALERRORS$40, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHideGrammaticalErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.HIDEGRAMMATICALERRORS$40) != 0;
        }
    }
    
    @Override
    public void setHideGrammaticalErrors(final CTOnOff hideGrammaticalErrors) {
        this.generatedSetterHelperImpl(hideGrammaticalErrors, CTSettingsImpl.HIDEGRAMMATICALERRORS$40, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewHideGrammaticalErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.HIDEGRAMMATICALERRORS$40);
            return target;
        }
    }
    
    @Override
    public void unsetHideGrammaticalErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.HIDEGRAMMATICALERRORS$40, 0);
        }
    }
    
    @Override
    public List<CTWritingStyle> getActiveWritingStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ActiveWritingStyleList extends AbstractList<CTWritingStyle>
            {
                @Override
                public CTWritingStyle get(final int i) {
                    return CTSettingsImpl.this.getActiveWritingStyleArray(i);
                }
                
                @Override
                public CTWritingStyle set(final int i, final CTWritingStyle o) {
                    final CTWritingStyle old = CTSettingsImpl.this.getActiveWritingStyleArray(i);
                    CTSettingsImpl.this.setActiveWritingStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTWritingStyle o) {
                    CTSettingsImpl.this.insertNewActiveWritingStyle(i).set((XmlObject)o);
                }
                
                @Override
                public CTWritingStyle remove(final int i) {
                    final CTWritingStyle old = CTSettingsImpl.this.getActiveWritingStyleArray(i);
                    CTSettingsImpl.this.removeActiveWritingStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSettingsImpl.this.sizeOfActiveWritingStyleArray();
                }
            }
            return new ActiveWritingStyleList();
        }
    }
    
    @Override
    public CTWritingStyle[] getActiveWritingStyleArray() {
        return this.getXmlObjectArray(CTSettingsImpl.ACTIVEWRITINGSTYLE$42, new CTWritingStyle[0]);
    }
    
    @Override
    public CTWritingStyle getActiveWritingStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWritingStyle target = null;
            target = (CTWritingStyle)this.get_store().find_element_user(CTSettingsImpl.ACTIVEWRITINGSTYLE$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfActiveWritingStyleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.ACTIVEWRITINGSTYLE$42);
        }
    }
    
    @Override
    public void setActiveWritingStyleArray(final CTWritingStyle[] activeWritingStyleArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])activeWritingStyleArray, CTSettingsImpl.ACTIVEWRITINGSTYLE$42);
    }
    
    @Override
    public void setActiveWritingStyleArray(final int i, final CTWritingStyle activeWritingStyle) {
        this.generatedSetterHelperImpl((XmlObject)activeWritingStyle, CTSettingsImpl.ACTIVEWRITINGSTYLE$42, i, (short)2);
    }
    
    @Override
    public CTWritingStyle insertNewActiveWritingStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWritingStyle target = null;
            target = (CTWritingStyle)this.get_store().insert_element_user(CTSettingsImpl.ACTIVEWRITINGSTYLE$42, i);
            return target;
        }
    }
    
    @Override
    public CTWritingStyle addNewActiveWritingStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWritingStyle target = null;
            target = (CTWritingStyle)this.get_store().add_element_user(CTSettingsImpl.ACTIVEWRITINGSTYLE$42);
            return target;
        }
    }
    
    @Override
    public void removeActiveWritingStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.ACTIVEWRITINGSTYLE$42, i);
        }
    }
    
    @Override
    public CTProof getProofState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProof target = null;
            target = (CTProof)this.get_store().find_element_user(CTSettingsImpl.PROOFSTATE$44, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProofState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.PROOFSTATE$44) != 0;
        }
    }
    
    @Override
    public void setProofState(final CTProof proofState) {
        this.generatedSetterHelperImpl((XmlObject)proofState, CTSettingsImpl.PROOFSTATE$44, 0, (short)1);
    }
    
    @Override
    public CTProof addNewProofState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProof target = null;
            target = (CTProof)this.get_store().add_element_user(CTSettingsImpl.PROOFSTATE$44);
            return target;
        }
    }
    
    @Override
    public void unsetProofState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.PROOFSTATE$44, 0);
        }
    }
    
    @Override
    public CTOnOff getFormsDesign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.FORMSDESIGN$46, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFormsDesign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.FORMSDESIGN$46) != 0;
        }
    }
    
    @Override
    public void setFormsDesign(final CTOnOff formsDesign) {
        this.generatedSetterHelperImpl(formsDesign, CTSettingsImpl.FORMSDESIGN$46, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewFormsDesign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.FORMSDESIGN$46);
            return target;
        }
    }
    
    @Override
    public void unsetFormsDesign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.FORMSDESIGN$46, 0);
        }
    }
    
    @Override
    public CTRel getAttachedTemplate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTSettingsImpl.ATTACHEDTEMPLATE$48, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAttachedTemplate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.ATTACHEDTEMPLATE$48) != 0;
        }
    }
    
    @Override
    public void setAttachedTemplate(final CTRel attachedTemplate) {
        this.generatedSetterHelperImpl(attachedTemplate, CTSettingsImpl.ATTACHEDTEMPLATE$48, 0, (short)1);
    }
    
    @Override
    public CTRel addNewAttachedTemplate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTSettingsImpl.ATTACHEDTEMPLATE$48);
            return target;
        }
    }
    
    @Override
    public void unsetAttachedTemplate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.ATTACHEDTEMPLATE$48, 0);
        }
    }
    
    @Override
    public CTOnOff getLinkStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.LINKSTYLES$50, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLinkStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.LINKSTYLES$50) != 0;
        }
    }
    
    @Override
    public void setLinkStyles(final CTOnOff linkStyles) {
        this.generatedSetterHelperImpl(linkStyles, CTSettingsImpl.LINKSTYLES$50, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewLinkStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.LINKSTYLES$50);
            return target;
        }
    }
    
    @Override
    public void unsetLinkStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.LINKSTYLES$50, 0);
        }
    }
    
    @Override
    public CTStylePaneFilter getStylePaneFormatFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStylePaneFilter target = null;
            target = (CTStylePaneFilter)this.get_store().find_element_user(CTSettingsImpl.STYLEPANEFORMATFILTER$52, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStylePaneFormatFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.STYLEPANEFORMATFILTER$52) != 0;
        }
    }
    
    @Override
    public void setStylePaneFormatFilter(final CTStylePaneFilter stylePaneFormatFilter) {
        this.generatedSetterHelperImpl((XmlObject)stylePaneFormatFilter, CTSettingsImpl.STYLEPANEFORMATFILTER$52, 0, (short)1);
    }
    
    @Override
    public CTStylePaneFilter addNewStylePaneFormatFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStylePaneFilter target = null;
            target = (CTStylePaneFilter)this.get_store().add_element_user(CTSettingsImpl.STYLEPANEFORMATFILTER$52);
            return target;
        }
    }
    
    @Override
    public void unsetStylePaneFormatFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.STYLEPANEFORMATFILTER$52, 0);
        }
    }
    
    @Override
    public CTStyleSort getStylePaneSortMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleSort target = null;
            target = (CTStyleSort)this.get_store().find_element_user(CTSettingsImpl.STYLEPANESORTMETHOD$54, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStylePaneSortMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.STYLEPANESORTMETHOD$54) != 0;
        }
    }
    
    @Override
    public void setStylePaneSortMethod(final CTStyleSort stylePaneSortMethod) {
        this.generatedSetterHelperImpl((XmlObject)stylePaneSortMethod, CTSettingsImpl.STYLEPANESORTMETHOD$54, 0, (short)1);
    }
    
    @Override
    public CTStyleSort addNewStylePaneSortMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleSort target = null;
            target = (CTStyleSort)this.get_store().add_element_user(CTSettingsImpl.STYLEPANESORTMETHOD$54);
            return target;
        }
    }
    
    @Override
    public void unsetStylePaneSortMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.STYLEPANESORTMETHOD$54, 0);
        }
    }
    
    @Override
    public CTDocType getDocumentType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocType target = null;
            target = (CTDocType)this.get_store().find_element_user(CTSettingsImpl.DOCUMENTTYPE$56, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocumentType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DOCUMENTTYPE$56) != 0;
        }
    }
    
    @Override
    public void setDocumentType(final CTDocType documentType) {
        this.generatedSetterHelperImpl((XmlObject)documentType, CTSettingsImpl.DOCUMENTTYPE$56, 0, (short)1);
    }
    
    @Override
    public CTDocType addNewDocumentType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocType target = null;
            target = (CTDocType)this.get_store().add_element_user(CTSettingsImpl.DOCUMENTTYPE$56);
            return target;
        }
    }
    
    @Override
    public void unsetDocumentType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DOCUMENTTYPE$56, 0);
        }
    }
    
    @Override
    public CTMailMerge getMailMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMailMerge target = null;
            target = (CTMailMerge)this.get_store().find_element_user(CTSettingsImpl.MAILMERGE$58, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMailMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.MAILMERGE$58) != 0;
        }
    }
    
    @Override
    public void setMailMerge(final CTMailMerge mailMerge) {
        this.generatedSetterHelperImpl((XmlObject)mailMerge, CTSettingsImpl.MAILMERGE$58, 0, (short)1);
    }
    
    @Override
    public CTMailMerge addNewMailMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMailMerge target = null;
            target = (CTMailMerge)this.get_store().add_element_user(CTSettingsImpl.MAILMERGE$58);
            return target;
        }
    }
    
    @Override
    public void unsetMailMerge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.MAILMERGE$58, 0);
        }
    }
    
    @Override
    public CTTrackChangesView getRevisionView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChangesView target = null;
            target = (CTTrackChangesView)this.get_store().find_element_user(CTSettingsImpl.REVISIONVIEW$60, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRevisionView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.REVISIONVIEW$60) != 0;
        }
    }
    
    @Override
    public void setRevisionView(final CTTrackChangesView revisionView) {
        this.generatedSetterHelperImpl((XmlObject)revisionView, CTSettingsImpl.REVISIONVIEW$60, 0, (short)1);
    }
    
    @Override
    public CTTrackChangesView addNewRevisionView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChangesView target = null;
            target = (CTTrackChangesView)this.get_store().add_element_user(CTSettingsImpl.REVISIONVIEW$60);
            return target;
        }
    }
    
    @Override
    public void unsetRevisionView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.REVISIONVIEW$60, 0);
        }
    }
    
    @Override
    public CTOnOff getTrackRevisions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.TRACKREVISIONS$62, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTrackRevisions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.TRACKREVISIONS$62) != 0;
        }
    }
    
    @Override
    public void setTrackRevisions(final CTOnOff trackRevisions) {
        this.generatedSetterHelperImpl(trackRevisions, CTSettingsImpl.TRACKREVISIONS$62, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewTrackRevisions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.TRACKREVISIONS$62);
            return target;
        }
    }
    
    @Override
    public void unsetTrackRevisions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.TRACKREVISIONS$62, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotTrackMoves() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTTRACKMOVES$64, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotTrackMoves() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTTRACKMOVES$64) != 0;
        }
    }
    
    @Override
    public void setDoNotTrackMoves(final CTOnOff doNotTrackMoves) {
        this.generatedSetterHelperImpl(doNotTrackMoves, CTSettingsImpl.DONOTTRACKMOVES$64, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotTrackMoves() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTTRACKMOVES$64);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotTrackMoves() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTTRACKMOVES$64, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotTrackFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTTRACKFORMATTING$66, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotTrackFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTTRACKFORMATTING$66) != 0;
        }
    }
    
    @Override
    public void setDoNotTrackFormatting(final CTOnOff doNotTrackFormatting) {
        this.generatedSetterHelperImpl(doNotTrackFormatting, CTSettingsImpl.DONOTTRACKFORMATTING$66, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotTrackFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTTRACKFORMATTING$66);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotTrackFormatting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTTRACKFORMATTING$66, 0);
        }
    }
    
    @Override
    public CTDocProtect getDocumentProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocProtect target = null;
            target = (CTDocProtect)this.get_store().find_element_user(CTSettingsImpl.DOCUMENTPROTECTION$68, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocumentProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DOCUMENTPROTECTION$68) != 0;
        }
    }
    
    @Override
    public void setDocumentProtection(final CTDocProtect documentProtection) {
        this.generatedSetterHelperImpl(documentProtection, CTSettingsImpl.DOCUMENTPROTECTION$68, 0, (short)1);
    }
    
    @Override
    public CTDocProtect addNewDocumentProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocProtect target = null;
            target = (CTDocProtect)this.get_store().add_element_user(CTSettingsImpl.DOCUMENTPROTECTION$68);
            return target;
        }
    }
    
    @Override
    public void unsetDocumentProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DOCUMENTPROTECTION$68, 0);
        }
    }
    
    @Override
    public CTOnOff getAutoFormatOverride() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.AUTOFORMATOVERRIDE$70, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoFormatOverride() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.AUTOFORMATOVERRIDE$70) != 0;
        }
    }
    
    @Override
    public void setAutoFormatOverride(final CTOnOff autoFormatOverride) {
        this.generatedSetterHelperImpl(autoFormatOverride, CTSettingsImpl.AUTOFORMATOVERRIDE$70, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewAutoFormatOverride() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.AUTOFORMATOVERRIDE$70);
            return target;
        }
    }
    
    @Override
    public void unsetAutoFormatOverride() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.AUTOFORMATOVERRIDE$70, 0);
        }
    }
    
    @Override
    public CTOnOff getStyleLockTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.STYLELOCKTHEME$72, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyleLockTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.STYLELOCKTHEME$72) != 0;
        }
    }
    
    @Override
    public void setStyleLockTheme(final CTOnOff styleLockTheme) {
        this.generatedSetterHelperImpl(styleLockTheme, CTSettingsImpl.STYLELOCKTHEME$72, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewStyleLockTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.STYLELOCKTHEME$72);
            return target;
        }
    }
    
    @Override
    public void unsetStyleLockTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.STYLELOCKTHEME$72, 0);
        }
    }
    
    @Override
    public CTOnOff getStyleLockQFSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.STYLELOCKQFSET$74, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyleLockQFSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.STYLELOCKQFSET$74) != 0;
        }
    }
    
    @Override
    public void setStyleLockQFSet(final CTOnOff styleLockQFSet) {
        this.generatedSetterHelperImpl(styleLockQFSet, CTSettingsImpl.STYLELOCKQFSET$74, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewStyleLockQFSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.STYLELOCKQFSET$74);
            return target;
        }
    }
    
    @Override
    public void unsetStyleLockQFSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.STYLELOCKQFSET$74, 0);
        }
    }
    
    @Override
    public CTTwipsMeasure getDefaultTabStop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().find_element_user(CTSettingsImpl.DEFAULTTABSTOP$76, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultTabStop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DEFAULTTABSTOP$76) != 0;
        }
    }
    
    @Override
    public void setDefaultTabStop(final CTTwipsMeasure defaultTabStop) {
        this.generatedSetterHelperImpl((XmlObject)defaultTabStop, CTSettingsImpl.DEFAULTTABSTOP$76, 0, (short)1);
    }
    
    @Override
    public CTTwipsMeasure addNewDefaultTabStop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().add_element_user(CTSettingsImpl.DEFAULTTABSTOP$76);
            return target;
        }
    }
    
    @Override
    public void unsetDefaultTabStop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DEFAULTTABSTOP$76, 0);
        }
    }
    
    @Override
    public CTOnOff getAutoHyphenation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.AUTOHYPHENATION$78, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoHyphenation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.AUTOHYPHENATION$78) != 0;
        }
    }
    
    @Override
    public void setAutoHyphenation(final CTOnOff autoHyphenation) {
        this.generatedSetterHelperImpl(autoHyphenation, CTSettingsImpl.AUTOHYPHENATION$78, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewAutoHyphenation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.AUTOHYPHENATION$78);
            return target;
        }
    }
    
    @Override
    public void unsetAutoHyphenation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.AUTOHYPHENATION$78, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getConsecutiveHyphenLimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTSettingsImpl.CONSECUTIVEHYPHENLIMIT$80, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetConsecutiveHyphenLimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.CONSECUTIVEHYPHENLIMIT$80) != 0;
        }
    }
    
    @Override
    public void setConsecutiveHyphenLimit(final CTDecimalNumber consecutiveHyphenLimit) {
        this.generatedSetterHelperImpl(consecutiveHyphenLimit, CTSettingsImpl.CONSECUTIVEHYPHENLIMIT$80, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewConsecutiveHyphenLimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTSettingsImpl.CONSECUTIVEHYPHENLIMIT$80);
            return target;
        }
    }
    
    @Override
    public void unsetConsecutiveHyphenLimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.CONSECUTIVEHYPHENLIMIT$80, 0);
        }
    }
    
    @Override
    public CTTwipsMeasure getHyphenationZone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().find_element_user(CTSettingsImpl.HYPHENATIONZONE$82, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHyphenationZone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.HYPHENATIONZONE$82) != 0;
        }
    }
    
    @Override
    public void setHyphenationZone(final CTTwipsMeasure hyphenationZone) {
        this.generatedSetterHelperImpl((XmlObject)hyphenationZone, CTSettingsImpl.HYPHENATIONZONE$82, 0, (short)1);
    }
    
    @Override
    public CTTwipsMeasure addNewHyphenationZone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().add_element_user(CTSettingsImpl.HYPHENATIONZONE$82);
            return target;
        }
    }
    
    @Override
    public void unsetHyphenationZone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.HYPHENATIONZONE$82, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotHyphenateCaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTHYPHENATECAPS$84, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotHyphenateCaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTHYPHENATECAPS$84) != 0;
        }
    }
    
    @Override
    public void setDoNotHyphenateCaps(final CTOnOff doNotHyphenateCaps) {
        this.generatedSetterHelperImpl(doNotHyphenateCaps, CTSettingsImpl.DONOTHYPHENATECAPS$84, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotHyphenateCaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTHYPHENATECAPS$84);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotHyphenateCaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTHYPHENATECAPS$84, 0);
        }
    }
    
    @Override
    public CTOnOff getShowEnvelope() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.SHOWENVELOPE$86, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowEnvelope() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SHOWENVELOPE$86) != 0;
        }
    }
    
    @Override
    public void setShowEnvelope(final CTOnOff showEnvelope) {
        this.generatedSetterHelperImpl(showEnvelope, CTSettingsImpl.SHOWENVELOPE$86, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewShowEnvelope() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.SHOWENVELOPE$86);
            return target;
        }
    }
    
    @Override
    public void unsetShowEnvelope() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SHOWENVELOPE$86, 0);
        }
    }
    
    @Override
    public CTDecimalNumberOrPrecent getSummaryLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumberOrPrecent target = null;
            target = (CTDecimalNumberOrPrecent)this.get_store().find_element_user(CTSettingsImpl.SUMMARYLENGTH$88, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSummaryLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SUMMARYLENGTH$88) != 0;
        }
    }
    
    @Override
    public void setSummaryLength(final CTDecimalNumberOrPrecent summaryLength) {
        this.generatedSetterHelperImpl((XmlObject)summaryLength, CTSettingsImpl.SUMMARYLENGTH$88, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumberOrPrecent addNewSummaryLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumberOrPrecent target = null;
            target = (CTDecimalNumberOrPrecent)this.get_store().add_element_user(CTSettingsImpl.SUMMARYLENGTH$88);
            return target;
        }
    }
    
    @Override
    public void unsetSummaryLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SUMMARYLENGTH$88, 0);
        }
    }
    
    @Override
    public CTString getClickAndTypeStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSettingsImpl.CLICKANDTYPESTYLE$90, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetClickAndTypeStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.CLICKANDTYPESTYLE$90) != 0;
        }
    }
    
    @Override
    public void setClickAndTypeStyle(final CTString clickAndTypeStyle) {
        this.generatedSetterHelperImpl(clickAndTypeStyle, CTSettingsImpl.CLICKANDTYPESTYLE$90, 0, (short)1);
    }
    
    @Override
    public CTString addNewClickAndTypeStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSettingsImpl.CLICKANDTYPESTYLE$90);
            return target;
        }
    }
    
    @Override
    public void unsetClickAndTypeStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.CLICKANDTYPESTYLE$90, 0);
        }
    }
    
    @Override
    public CTString getDefaultTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSettingsImpl.DEFAULTTABLESTYLE$92, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DEFAULTTABLESTYLE$92) != 0;
        }
    }
    
    @Override
    public void setDefaultTableStyle(final CTString defaultTableStyle) {
        this.generatedSetterHelperImpl(defaultTableStyle, CTSettingsImpl.DEFAULTTABLESTYLE$92, 0, (short)1);
    }
    
    @Override
    public CTString addNewDefaultTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSettingsImpl.DEFAULTTABLESTYLE$92);
            return target;
        }
    }
    
    @Override
    public void unsetDefaultTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DEFAULTTABLESTYLE$92, 0);
        }
    }
    
    @Override
    public CTOnOff getEvenAndOddHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.EVENANDODDHEADERS$94, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEvenAndOddHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.EVENANDODDHEADERS$94) != 0;
        }
    }
    
    @Override
    public void setEvenAndOddHeaders(final CTOnOff evenAndOddHeaders) {
        this.generatedSetterHelperImpl(evenAndOddHeaders, CTSettingsImpl.EVENANDODDHEADERS$94, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewEvenAndOddHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.EVENANDODDHEADERS$94);
            return target;
        }
    }
    
    @Override
    public void unsetEvenAndOddHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.EVENANDODDHEADERS$94, 0);
        }
    }
    
    @Override
    public CTOnOff getBookFoldRevPrinting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.BOOKFOLDREVPRINTING$96, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBookFoldRevPrinting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.BOOKFOLDREVPRINTING$96) != 0;
        }
    }
    
    @Override
    public void setBookFoldRevPrinting(final CTOnOff bookFoldRevPrinting) {
        this.generatedSetterHelperImpl(bookFoldRevPrinting, CTSettingsImpl.BOOKFOLDREVPRINTING$96, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewBookFoldRevPrinting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.BOOKFOLDREVPRINTING$96);
            return target;
        }
    }
    
    @Override
    public void unsetBookFoldRevPrinting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.BOOKFOLDREVPRINTING$96, 0);
        }
    }
    
    @Override
    public CTOnOff getBookFoldPrinting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.BOOKFOLDPRINTING$98, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBookFoldPrinting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.BOOKFOLDPRINTING$98) != 0;
        }
    }
    
    @Override
    public void setBookFoldPrinting(final CTOnOff bookFoldPrinting) {
        this.generatedSetterHelperImpl(bookFoldPrinting, CTSettingsImpl.BOOKFOLDPRINTING$98, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewBookFoldPrinting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.BOOKFOLDPRINTING$98);
            return target;
        }
    }
    
    @Override
    public void unsetBookFoldPrinting() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.BOOKFOLDPRINTING$98, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getBookFoldPrintingSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTSettingsImpl.BOOKFOLDPRINTINGSHEETS$100, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBookFoldPrintingSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.BOOKFOLDPRINTINGSHEETS$100) != 0;
        }
    }
    
    @Override
    public void setBookFoldPrintingSheets(final CTDecimalNumber bookFoldPrintingSheets) {
        this.generatedSetterHelperImpl(bookFoldPrintingSheets, CTSettingsImpl.BOOKFOLDPRINTINGSHEETS$100, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewBookFoldPrintingSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTSettingsImpl.BOOKFOLDPRINTINGSHEETS$100);
            return target;
        }
    }
    
    @Override
    public void unsetBookFoldPrintingSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.BOOKFOLDPRINTINGSHEETS$100, 0);
        }
    }
    
    @Override
    public CTTwipsMeasure getDrawingGridHorizontalSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().find_element_user(CTSettingsImpl.DRAWINGGRIDHORIZONTALSPACING$102, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDrawingGridHorizontalSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DRAWINGGRIDHORIZONTALSPACING$102) != 0;
        }
    }
    
    @Override
    public void setDrawingGridHorizontalSpacing(final CTTwipsMeasure drawingGridHorizontalSpacing) {
        this.generatedSetterHelperImpl((XmlObject)drawingGridHorizontalSpacing, CTSettingsImpl.DRAWINGGRIDHORIZONTALSPACING$102, 0, (short)1);
    }
    
    @Override
    public CTTwipsMeasure addNewDrawingGridHorizontalSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().add_element_user(CTSettingsImpl.DRAWINGGRIDHORIZONTALSPACING$102);
            return target;
        }
    }
    
    @Override
    public void unsetDrawingGridHorizontalSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DRAWINGGRIDHORIZONTALSPACING$102, 0);
        }
    }
    
    @Override
    public CTTwipsMeasure getDrawingGridVerticalSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().find_element_user(CTSettingsImpl.DRAWINGGRIDVERTICALSPACING$104, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDrawingGridVerticalSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DRAWINGGRIDVERTICALSPACING$104) != 0;
        }
    }
    
    @Override
    public void setDrawingGridVerticalSpacing(final CTTwipsMeasure drawingGridVerticalSpacing) {
        this.generatedSetterHelperImpl((XmlObject)drawingGridVerticalSpacing, CTSettingsImpl.DRAWINGGRIDVERTICALSPACING$104, 0, (short)1);
    }
    
    @Override
    public CTTwipsMeasure addNewDrawingGridVerticalSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().add_element_user(CTSettingsImpl.DRAWINGGRIDVERTICALSPACING$104);
            return target;
        }
    }
    
    @Override
    public void unsetDrawingGridVerticalSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DRAWINGGRIDVERTICALSPACING$104, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getDisplayHorizontalDrawingGridEvery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTSettingsImpl.DISPLAYHORIZONTALDRAWINGGRIDEVERY$106, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDisplayHorizontalDrawingGridEvery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DISPLAYHORIZONTALDRAWINGGRIDEVERY$106) != 0;
        }
    }
    
    @Override
    public void setDisplayHorizontalDrawingGridEvery(final CTDecimalNumber displayHorizontalDrawingGridEvery) {
        this.generatedSetterHelperImpl(displayHorizontalDrawingGridEvery, CTSettingsImpl.DISPLAYHORIZONTALDRAWINGGRIDEVERY$106, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewDisplayHorizontalDrawingGridEvery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTSettingsImpl.DISPLAYHORIZONTALDRAWINGGRIDEVERY$106);
            return target;
        }
    }
    
    @Override
    public void unsetDisplayHorizontalDrawingGridEvery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DISPLAYHORIZONTALDRAWINGGRIDEVERY$106, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getDisplayVerticalDrawingGridEvery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTSettingsImpl.DISPLAYVERTICALDRAWINGGRIDEVERY$108, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDisplayVerticalDrawingGridEvery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DISPLAYVERTICALDRAWINGGRIDEVERY$108) != 0;
        }
    }
    
    @Override
    public void setDisplayVerticalDrawingGridEvery(final CTDecimalNumber displayVerticalDrawingGridEvery) {
        this.generatedSetterHelperImpl(displayVerticalDrawingGridEvery, CTSettingsImpl.DISPLAYVERTICALDRAWINGGRIDEVERY$108, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewDisplayVerticalDrawingGridEvery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTSettingsImpl.DISPLAYVERTICALDRAWINGGRIDEVERY$108);
            return target;
        }
    }
    
    @Override
    public void unsetDisplayVerticalDrawingGridEvery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DISPLAYVERTICALDRAWINGGRIDEVERY$108, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotUseMarginsForDrawingGridOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTUSEMARGINSFORDRAWINGGRIDORIGIN$110, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotUseMarginsForDrawingGridOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTUSEMARGINSFORDRAWINGGRIDORIGIN$110) != 0;
        }
    }
    
    @Override
    public void setDoNotUseMarginsForDrawingGridOrigin(final CTOnOff doNotUseMarginsForDrawingGridOrigin) {
        this.generatedSetterHelperImpl(doNotUseMarginsForDrawingGridOrigin, CTSettingsImpl.DONOTUSEMARGINSFORDRAWINGGRIDORIGIN$110, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotUseMarginsForDrawingGridOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTUSEMARGINSFORDRAWINGGRIDORIGIN$110);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotUseMarginsForDrawingGridOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTUSEMARGINSFORDRAWINGGRIDORIGIN$110, 0);
        }
    }
    
    @Override
    public CTTwipsMeasure getDrawingGridHorizontalOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().find_element_user(CTSettingsImpl.DRAWINGGRIDHORIZONTALORIGIN$112, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDrawingGridHorizontalOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DRAWINGGRIDHORIZONTALORIGIN$112) != 0;
        }
    }
    
    @Override
    public void setDrawingGridHorizontalOrigin(final CTTwipsMeasure drawingGridHorizontalOrigin) {
        this.generatedSetterHelperImpl((XmlObject)drawingGridHorizontalOrigin, CTSettingsImpl.DRAWINGGRIDHORIZONTALORIGIN$112, 0, (short)1);
    }
    
    @Override
    public CTTwipsMeasure addNewDrawingGridHorizontalOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().add_element_user(CTSettingsImpl.DRAWINGGRIDHORIZONTALORIGIN$112);
            return target;
        }
    }
    
    @Override
    public void unsetDrawingGridHorizontalOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DRAWINGGRIDHORIZONTALORIGIN$112, 0);
        }
    }
    
    @Override
    public CTTwipsMeasure getDrawingGridVerticalOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().find_element_user(CTSettingsImpl.DRAWINGGRIDVERTICALORIGIN$114, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDrawingGridVerticalOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DRAWINGGRIDVERTICALORIGIN$114) != 0;
        }
    }
    
    @Override
    public void setDrawingGridVerticalOrigin(final CTTwipsMeasure drawingGridVerticalOrigin) {
        this.generatedSetterHelperImpl((XmlObject)drawingGridVerticalOrigin, CTSettingsImpl.DRAWINGGRIDVERTICALORIGIN$114, 0, (short)1);
    }
    
    @Override
    public CTTwipsMeasure addNewDrawingGridVerticalOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwipsMeasure target = null;
            target = (CTTwipsMeasure)this.get_store().add_element_user(CTSettingsImpl.DRAWINGGRIDVERTICALORIGIN$114);
            return target;
        }
    }
    
    @Override
    public void unsetDrawingGridVerticalOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DRAWINGGRIDVERTICALORIGIN$114, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotShadeFormData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTSHADEFORMDATA$116, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotShadeFormData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTSHADEFORMDATA$116) != 0;
        }
    }
    
    @Override
    public void setDoNotShadeFormData(final CTOnOff doNotShadeFormData) {
        this.generatedSetterHelperImpl(doNotShadeFormData, CTSettingsImpl.DONOTSHADEFORMDATA$116, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotShadeFormData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTSHADEFORMDATA$116);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotShadeFormData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTSHADEFORMDATA$116, 0);
        }
    }
    
    @Override
    public CTOnOff getNoPunctuationKerning() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.NOPUNCTUATIONKERNING$118, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoPunctuationKerning() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.NOPUNCTUATIONKERNING$118) != 0;
        }
    }
    
    @Override
    public void setNoPunctuationKerning(final CTOnOff noPunctuationKerning) {
        this.generatedSetterHelperImpl(noPunctuationKerning, CTSettingsImpl.NOPUNCTUATIONKERNING$118, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewNoPunctuationKerning() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.NOPUNCTUATIONKERNING$118);
            return target;
        }
    }
    
    @Override
    public void unsetNoPunctuationKerning() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.NOPUNCTUATIONKERNING$118, 0);
        }
    }
    
    @Override
    public CTCharacterSpacing getCharacterSpacingControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCharacterSpacing target = null;
            target = (CTCharacterSpacing)this.get_store().find_element_user(CTSettingsImpl.CHARACTERSPACINGCONTROL$120, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCharacterSpacingControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.CHARACTERSPACINGCONTROL$120) != 0;
        }
    }
    
    @Override
    public void setCharacterSpacingControl(final CTCharacterSpacing characterSpacingControl) {
        this.generatedSetterHelperImpl((XmlObject)characterSpacingControl, CTSettingsImpl.CHARACTERSPACINGCONTROL$120, 0, (short)1);
    }
    
    @Override
    public CTCharacterSpacing addNewCharacterSpacingControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCharacterSpacing target = null;
            target = (CTCharacterSpacing)this.get_store().add_element_user(CTSettingsImpl.CHARACTERSPACINGCONTROL$120);
            return target;
        }
    }
    
    @Override
    public void unsetCharacterSpacingControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.CHARACTERSPACINGCONTROL$120, 0);
        }
    }
    
    @Override
    public CTOnOff getPrintTwoOnOne() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.PRINTTWOONONE$122, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrintTwoOnOne() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.PRINTTWOONONE$122) != 0;
        }
    }
    
    @Override
    public void setPrintTwoOnOne(final CTOnOff printTwoOnOne) {
        this.generatedSetterHelperImpl(printTwoOnOne, CTSettingsImpl.PRINTTWOONONE$122, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewPrintTwoOnOne() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.PRINTTWOONONE$122);
            return target;
        }
    }
    
    @Override
    public void unsetPrintTwoOnOne() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.PRINTTWOONONE$122, 0);
        }
    }
    
    @Override
    public CTOnOff getStrictFirstAndLastChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.STRICTFIRSTANDLASTCHARS$124, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStrictFirstAndLastChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.STRICTFIRSTANDLASTCHARS$124) != 0;
        }
    }
    
    @Override
    public void setStrictFirstAndLastChars(final CTOnOff strictFirstAndLastChars) {
        this.generatedSetterHelperImpl(strictFirstAndLastChars, CTSettingsImpl.STRICTFIRSTANDLASTCHARS$124, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewStrictFirstAndLastChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.STRICTFIRSTANDLASTCHARS$124);
            return target;
        }
    }
    
    @Override
    public void unsetStrictFirstAndLastChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.STRICTFIRSTANDLASTCHARS$124, 0);
        }
    }
    
    @Override
    public CTKinsoku getNoLineBreaksAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTKinsoku target = null;
            target = (CTKinsoku)this.get_store().find_element_user(CTSettingsImpl.NOLINEBREAKSAFTER$126, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoLineBreaksAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.NOLINEBREAKSAFTER$126) != 0;
        }
    }
    
    @Override
    public void setNoLineBreaksAfter(final CTKinsoku noLineBreaksAfter) {
        this.generatedSetterHelperImpl((XmlObject)noLineBreaksAfter, CTSettingsImpl.NOLINEBREAKSAFTER$126, 0, (short)1);
    }
    
    @Override
    public CTKinsoku addNewNoLineBreaksAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTKinsoku target = null;
            target = (CTKinsoku)this.get_store().add_element_user(CTSettingsImpl.NOLINEBREAKSAFTER$126);
            return target;
        }
    }
    
    @Override
    public void unsetNoLineBreaksAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.NOLINEBREAKSAFTER$126, 0);
        }
    }
    
    @Override
    public CTKinsoku getNoLineBreaksBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTKinsoku target = null;
            target = (CTKinsoku)this.get_store().find_element_user(CTSettingsImpl.NOLINEBREAKSBEFORE$128, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoLineBreaksBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.NOLINEBREAKSBEFORE$128) != 0;
        }
    }
    
    @Override
    public void setNoLineBreaksBefore(final CTKinsoku noLineBreaksBefore) {
        this.generatedSetterHelperImpl((XmlObject)noLineBreaksBefore, CTSettingsImpl.NOLINEBREAKSBEFORE$128, 0, (short)1);
    }
    
    @Override
    public CTKinsoku addNewNoLineBreaksBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTKinsoku target = null;
            target = (CTKinsoku)this.get_store().add_element_user(CTSettingsImpl.NOLINEBREAKSBEFORE$128);
            return target;
        }
    }
    
    @Override
    public void unsetNoLineBreaksBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.NOLINEBREAKSBEFORE$128, 0);
        }
    }
    
    @Override
    public CTOnOff getSavePreviewPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.SAVEPREVIEWPICTURE$130, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSavePreviewPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SAVEPREVIEWPICTURE$130) != 0;
        }
    }
    
    @Override
    public void setSavePreviewPicture(final CTOnOff savePreviewPicture) {
        this.generatedSetterHelperImpl(savePreviewPicture, CTSettingsImpl.SAVEPREVIEWPICTURE$130, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSavePreviewPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.SAVEPREVIEWPICTURE$130);
            return target;
        }
    }
    
    @Override
    public void unsetSavePreviewPicture() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SAVEPREVIEWPICTURE$130, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotValidateAgainstSchema() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTVALIDATEAGAINSTSCHEMA$132, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotValidateAgainstSchema() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTVALIDATEAGAINSTSCHEMA$132) != 0;
        }
    }
    
    @Override
    public void setDoNotValidateAgainstSchema(final CTOnOff doNotValidateAgainstSchema) {
        this.generatedSetterHelperImpl(doNotValidateAgainstSchema, CTSettingsImpl.DONOTVALIDATEAGAINSTSCHEMA$132, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotValidateAgainstSchema() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTVALIDATEAGAINSTSCHEMA$132);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotValidateAgainstSchema() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTVALIDATEAGAINSTSCHEMA$132, 0);
        }
    }
    
    @Override
    public CTOnOff getSaveInvalidXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.SAVEINVALIDXML$134, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSaveInvalidXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SAVEINVALIDXML$134) != 0;
        }
    }
    
    @Override
    public void setSaveInvalidXml(final CTOnOff saveInvalidXml) {
        this.generatedSetterHelperImpl(saveInvalidXml, CTSettingsImpl.SAVEINVALIDXML$134, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSaveInvalidXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.SAVEINVALIDXML$134);
            return target;
        }
    }
    
    @Override
    public void unsetSaveInvalidXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SAVEINVALIDXML$134, 0);
        }
    }
    
    @Override
    public CTOnOff getIgnoreMixedContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.IGNOREMIXEDCONTENT$136, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIgnoreMixedContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.IGNOREMIXEDCONTENT$136) != 0;
        }
    }
    
    @Override
    public void setIgnoreMixedContent(final CTOnOff ignoreMixedContent) {
        this.generatedSetterHelperImpl(ignoreMixedContent, CTSettingsImpl.IGNOREMIXEDCONTENT$136, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewIgnoreMixedContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.IGNOREMIXEDCONTENT$136);
            return target;
        }
    }
    
    @Override
    public void unsetIgnoreMixedContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.IGNOREMIXEDCONTENT$136, 0);
        }
    }
    
    @Override
    public CTOnOff getAlwaysShowPlaceholderText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.ALWAYSSHOWPLACEHOLDERTEXT$138, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAlwaysShowPlaceholderText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.ALWAYSSHOWPLACEHOLDERTEXT$138) != 0;
        }
    }
    
    @Override
    public void setAlwaysShowPlaceholderText(final CTOnOff alwaysShowPlaceholderText) {
        this.generatedSetterHelperImpl(alwaysShowPlaceholderText, CTSettingsImpl.ALWAYSSHOWPLACEHOLDERTEXT$138, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewAlwaysShowPlaceholderText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.ALWAYSSHOWPLACEHOLDERTEXT$138);
            return target;
        }
    }
    
    @Override
    public void unsetAlwaysShowPlaceholderText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.ALWAYSSHOWPLACEHOLDERTEXT$138, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotDemarcateInvalidXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTDEMARCATEINVALIDXML$140, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotDemarcateInvalidXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTDEMARCATEINVALIDXML$140) != 0;
        }
    }
    
    @Override
    public void setDoNotDemarcateInvalidXml(final CTOnOff doNotDemarcateInvalidXml) {
        this.generatedSetterHelperImpl(doNotDemarcateInvalidXml, CTSettingsImpl.DONOTDEMARCATEINVALIDXML$140, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotDemarcateInvalidXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTDEMARCATEINVALIDXML$140);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotDemarcateInvalidXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTDEMARCATEINVALIDXML$140, 0);
        }
    }
    
    @Override
    public CTOnOff getSaveXmlDataOnly() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.SAVEXMLDATAONLY$142, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSaveXmlDataOnly() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SAVEXMLDATAONLY$142) != 0;
        }
    }
    
    @Override
    public void setSaveXmlDataOnly(final CTOnOff saveXmlDataOnly) {
        this.generatedSetterHelperImpl(saveXmlDataOnly, CTSettingsImpl.SAVEXMLDATAONLY$142, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSaveXmlDataOnly() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.SAVEXMLDATAONLY$142);
            return target;
        }
    }
    
    @Override
    public void unsetSaveXmlDataOnly() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SAVEXMLDATAONLY$142, 0);
        }
    }
    
    @Override
    public CTOnOff getUseXSLTWhenSaving() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.USEXSLTWHENSAVING$144, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUseXSLTWhenSaving() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.USEXSLTWHENSAVING$144) != 0;
        }
    }
    
    @Override
    public void setUseXSLTWhenSaving(final CTOnOff useXSLTWhenSaving) {
        this.generatedSetterHelperImpl(useXSLTWhenSaving, CTSettingsImpl.USEXSLTWHENSAVING$144, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewUseXSLTWhenSaving() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.USEXSLTWHENSAVING$144);
            return target;
        }
    }
    
    @Override
    public void unsetUseXSLTWhenSaving() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.USEXSLTWHENSAVING$144, 0);
        }
    }
    
    @Override
    public CTSaveThroughXslt getSaveThroughXslt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSaveThroughXslt target = null;
            target = (CTSaveThroughXslt)this.get_store().find_element_user(CTSettingsImpl.SAVETHROUGHXSLT$146, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSaveThroughXslt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SAVETHROUGHXSLT$146) != 0;
        }
    }
    
    @Override
    public void setSaveThroughXslt(final CTSaveThroughXslt saveThroughXslt) {
        this.generatedSetterHelperImpl((XmlObject)saveThroughXslt, CTSettingsImpl.SAVETHROUGHXSLT$146, 0, (short)1);
    }
    
    @Override
    public CTSaveThroughXslt addNewSaveThroughXslt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSaveThroughXslt target = null;
            target = (CTSaveThroughXslt)this.get_store().add_element_user(CTSettingsImpl.SAVETHROUGHXSLT$146);
            return target;
        }
    }
    
    @Override
    public void unsetSaveThroughXslt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SAVETHROUGHXSLT$146, 0);
        }
    }
    
    @Override
    public CTOnOff getShowXMLTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.SHOWXMLTAGS$148, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowXMLTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SHOWXMLTAGS$148) != 0;
        }
    }
    
    @Override
    public void setShowXMLTags(final CTOnOff showXMLTags) {
        this.generatedSetterHelperImpl(showXMLTags, CTSettingsImpl.SHOWXMLTAGS$148, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewShowXMLTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.SHOWXMLTAGS$148);
            return target;
        }
    }
    
    @Override
    public void unsetShowXMLTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SHOWXMLTAGS$148, 0);
        }
    }
    
    @Override
    public CTOnOff getAlwaysMergeEmptyNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.ALWAYSMERGEEMPTYNAMESPACE$150, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAlwaysMergeEmptyNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.ALWAYSMERGEEMPTYNAMESPACE$150) != 0;
        }
    }
    
    @Override
    public void setAlwaysMergeEmptyNamespace(final CTOnOff alwaysMergeEmptyNamespace) {
        this.generatedSetterHelperImpl(alwaysMergeEmptyNamespace, CTSettingsImpl.ALWAYSMERGEEMPTYNAMESPACE$150, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewAlwaysMergeEmptyNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.ALWAYSMERGEEMPTYNAMESPACE$150);
            return target;
        }
    }
    
    @Override
    public void unsetAlwaysMergeEmptyNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.ALWAYSMERGEEMPTYNAMESPACE$150, 0);
        }
    }
    
    @Override
    public CTOnOff getUpdateFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.UPDATEFIELDS$152, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUpdateFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.UPDATEFIELDS$152) != 0;
        }
    }
    
    @Override
    public void setUpdateFields(final CTOnOff updateFields) {
        this.generatedSetterHelperImpl(updateFields, CTSettingsImpl.UPDATEFIELDS$152, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewUpdateFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.UPDATEFIELDS$152);
            return target;
        }
    }
    
    @Override
    public void unsetUpdateFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.UPDATEFIELDS$152, 0);
        }
    }
    
    @Override
    public CTShapeDefaults getHdrShapeDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeDefaults target = null;
            target = (CTShapeDefaults)this.get_store().find_element_user(CTSettingsImpl.HDRSHAPEDEFAULTS$154, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHdrShapeDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.HDRSHAPEDEFAULTS$154) != 0;
        }
    }
    
    @Override
    public void setHdrShapeDefaults(final CTShapeDefaults hdrShapeDefaults) {
        this.generatedSetterHelperImpl((XmlObject)hdrShapeDefaults, CTSettingsImpl.HDRSHAPEDEFAULTS$154, 0, (short)1);
    }
    
    @Override
    public CTShapeDefaults addNewHdrShapeDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeDefaults target = null;
            target = (CTShapeDefaults)this.get_store().add_element_user(CTSettingsImpl.HDRSHAPEDEFAULTS$154);
            return target;
        }
    }
    
    @Override
    public void unsetHdrShapeDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.HDRSHAPEDEFAULTS$154, 0);
        }
    }
    
    @Override
    public CTFtnDocProps getFootnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnDocProps target = null;
            target = (CTFtnDocProps)this.get_store().find_element_user(CTSettingsImpl.FOOTNOTEPR$156, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFootnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.FOOTNOTEPR$156) != 0;
        }
    }
    
    @Override
    public void setFootnotePr(final CTFtnDocProps footnotePr) {
        this.generatedSetterHelperImpl((XmlObject)footnotePr, CTSettingsImpl.FOOTNOTEPR$156, 0, (short)1);
    }
    
    @Override
    public CTFtnDocProps addNewFootnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnDocProps target = null;
            target = (CTFtnDocProps)this.get_store().add_element_user(CTSettingsImpl.FOOTNOTEPR$156);
            return target;
        }
    }
    
    @Override
    public void unsetFootnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.FOOTNOTEPR$156, 0);
        }
    }
    
    @Override
    public CTEdnDocProps getEndnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEdnDocProps target = null;
            target = (CTEdnDocProps)this.get_store().find_element_user(CTSettingsImpl.ENDNOTEPR$158, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEndnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.ENDNOTEPR$158) != 0;
        }
    }
    
    @Override
    public void setEndnotePr(final CTEdnDocProps endnotePr) {
        this.generatedSetterHelperImpl((XmlObject)endnotePr, CTSettingsImpl.ENDNOTEPR$158, 0, (short)1);
    }
    
    @Override
    public CTEdnDocProps addNewEndnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEdnDocProps target = null;
            target = (CTEdnDocProps)this.get_store().add_element_user(CTSettingsImpl.ENDNOTEPR$158);
            return target;
        }
    }
    
    @Override
    public void unsetEndnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.ENDNOTEPR$158, 0);
        }
    }
    
    @Override
    public CTCompat getCompat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCompat target = null;
            target = (CTCompat)this.get_store().find_element_user(CTSettingsImpl.COMPAT$160, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCompat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.COMPAT$160) != 0;
        }
    }
    
    @Override
    public void setCompat(final CTCompat compat) {
        this.generatedSetterHelperImpl((XmlObject)compat, CTSettingsImpl.COMPAT$160, 0, (short)1);
    }
    
    @Override
    public CTCompat addNewCompat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCompat target = null;
            target = (CTCompat)this.get_store().add_element_user(CTSettingsImpl.COMPAT$160);
            return target;
        }
    }
    
    @Override
    public void unsetCompat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.COMPAT$160, 0);
        }
    }
    
    @Override
    public CTDocVars getDocVars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocVars target = null;
            target = (CTDocVars)this.get_store().find_element_user(CTSettingsImpl.DOCVARS$162, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocVars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DOCVARS$162) != 0;
        }
    }
    
    @Override
    public void setDocVars(final CTDocVars docVars) {
        this.generatedSetterHelperImpl((XmlObject)docVars, CTSettingsImpl.DOCVARS$162, 0, (short)1);
    }
    
    @Override
    public CTDocVars addNewDocVars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocVars target = null;
            target = (CTDocVars)this.get_store().add_element_user(CTSettingsImpl.DOCVARS$162);
            return target;
        }
    }
    
    @Override
    public void unsetDocVars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DOCVARS$162, 0);
        }
    }
    
    @Override
    public CTDocRsids getRsids() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocRsids target = null;
            target = (CTDocRsids)this.get_store().find_element_user(CTSettingsImpl.RSIDS$164, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRsids() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.RSIDS$164) != 0;
        }
    }
    
    @Override
    public void setRsids(final CTDocRsids rsids) {
        this.generatedSetterHelperImpl((XmlObject)rsids, CTSettingsImpl.RSIDS$164, 0, (short)1);
    }
    
    @Override
    public CTDocRsids addNewRsids() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocRsids target = null;
            target = (CTDocRsids)this.get_store().add_element_user(CTSettingsImpl.RSIDS$164);
            return target;
        }
    }
    
    @Override
    public void unsetRsids() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.RSIDS$164, 0);
        }
    }
    
    @Override
    public CTMathPr getMathPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMathPr target = null;
            target = (CTMathPr)this.get_store().find_element_user(CTSettingsImpl.MATHPR$166, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMathPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.MATHPR$166) != 0;
        }
    }
    
    @Override
    public void setMathPr(final CTMathPr mathPr) {
        this.generatedSetterHelperImpl((XmlObject)mathPr, CTSettingsImpl.MATHPR$166, 0, (short)1);
    }
    
    @Override
    public CTMathPr addNewMathPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMathPr target = null;
            target = (CTMathPr)this.get_store().add_element_user(CTSettingsImpl.MATHPR$166);
            return target;
        }
    }
    
    @Override
    public void unsetMathPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.MATHPR$166, 0);
        }
    }
    
    @Override
    public List<CTString> getAttachedSchemaList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AttachedSchemaList extends AbstractList<CTString>
            {
                @Override
                public CTString get(final int i) {
                    return CTSettingsImpl.this.getAttachedSchemaArray(i);
                }
                
                @Override
                public CTString set(final int i, final CTString o) {
                    final CTString old = CTSettingsImpl.this.getAttachedSchemaArray(i);
                    CTSettingsImpl.this.setAttachedSchemaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTString o) {
                    CTSettingsImpl.this.insertNewAttachedSchema(i).set(o);
                }
                
                @Override
                public CTString remove(final int i) {
                    final CTString old = CTSettingsImpl.this.getAttachedSchemaArray(i);
                    CTSettingsImpl.this.removeAttachedSchema(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSettingsImpl.this.sizeOfAttachedSchemaArray();
                }
            }
            return new AttachedSchemaList();
        }
    }
    
    @Override
    public CTString[] getAttachedSchemaArray() {
        return this.getXmlObjectArray(CTSettingsImpl.ATTACHEDSCHEMA$168, new CTString[0]);
    }
    
    @Override
    public CTString getAttachedSchemaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSettingsImpl.ATTACHEDSCHEMA$168, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAttachedSchemaArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.ATTACHEDSCHEMA$168);
        }
    }
    
    @Override
    public void setAttachedSchemaArray(final CTString[] attachedSchemaArray) {
        this.check_orphaned();
        this.arraySetterHelper(attachedSchemaArray, CTSettingsImpl.ATTACHEDSCHEMA$168);
    }
    
    @Override
    public void setAttachedSchemaArray(final int i, final CTString attachedSchema) {
        this.generatedSetterHelperImpl(attachedSchema, CTSettingsImpl.ATTACHEDSCHEMA$168, i, (short)2);
    }
    
    @Override
    public CTString insertNewAttachedSchema(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().insert_element_user(CTSettingsImpl.ATTACHEDSCHEMA$168, i);
            return target;
        }
    }
    
    @Override
    public CTString addNewAttachedSchema() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSettingsImpl.ATTACHEDSCHEMA$168);
            return target;
        }
    }
    
    @Override
    public void removeAttachedSchema(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.ATTACHEDSCHEMA$168, i);
        }
    }
    
    @Override
    public CTLanguage getThemeFontLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLanguage target = null;
            target = (CTLanguage)this.get_store().find_element_user(CTSettingsImpl.THEMEFONTLANG$170, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeFontLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.THEMEFONTLANG$170) != 0;
        }
    }
    
    @Override
    public void setThemeFontLang(final CTLanguage themeFontLang) {
        this.generatedSetterHelperImpl(themeFontLang, CTSettingsImpl.THEMEFONTLANG$170, 0, (short)1);
    }
    
    @Override
    public CTLanguage addNewThemeFontLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLanguage target = null;
            target = (CTLanguage)this.get_store().add_element_user(CTSettingsImpl.THEMEFONTLANG$170);
            return target;
        }
    }
    
    @Override
    public void unsetThemeFontLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.THEMEFONTLANG$170, 0);
        }
    }
    
    @Override
    public CTColorSchemeMapping getClrSchemeMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorSchemeMapping target = null;
            target = (CTColorSchemeMapping)this.get_store().find_element_user(CTSettingsImpl.CLRSCHEMEMAPPING$172, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetClrSchemeMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.CLRSCHEMEMAPPING$172) != 0;
        }
    }
    
    @Override
    public void setClrSchemeMapping(final CTColorSchemeMapping clrSchemeMapping) {
        this.generatedSetterHelperImpl((XmlObject)clrSchemeMapping, CTSettingsImpl.CLRSCHEMEMAPPING$172, 0, (short)1);
    }
    
    @Override
    public CTColorSchemeMapping addNewClrSchemeMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorSchemeMapping target = null;
            target = (CTColorSchemeMapping)this.get_store().add_element_user(CTSettingsImpl.CLRSCHEMEMAPPING$172);
            return target;
        }
    }
    
    @Override
    public void unsetClrSchemeMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.CLRSCHEMEMAPPING$172, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotIncludeSubdocsInStats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTINCLUDESUBDOCSINSTATS$174, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotIncludeSubdocsInStats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTINCLUDESUBDOCSINSTATS$174) != 0;
        }
    }
    
    @Override
    public void setDoNotIncludeSubdocsInStats(final CTOnOff doNotIncludeSubdocsInStats) {
        this.generatedSetterHelperImpl(doNotIncludeSubdocsInStats, CTSettingsImpl.DONOTINCLUDESUBDOCSINSTATS$174, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotIncludeSubdocsInStats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTINCLUDESUBDOCSINSTATS$174);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotIncludeSubdocsInStats() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTINCLUDESUBDOCSINSTATS$174, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTAUTOCOMPRESSPICTURES$176, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTAUTOCOMPRESSPICTURES$176) != 0;
        }
    }
    
    @Override
    public void setDoNotAutoCompressPictures(final CTOnOff doNotAutoCompressPictures) {
        this.generatedSetterHelperImpl(doNotAutoCompressPictures, CTSettingsImpl.DONOTAUTOCOMPRESSPICTURES$176, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTAUTOCOMPRESSPICTURES$176);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTAUTOCOMPRESSPICTURES$176, 0);
        }
    }
    
    @Override
    public CTEmpty getForceUpgrade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTSettingsImpl.FORCEUPGRADE$178, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetForceUpgrade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.FORCEUPGRADE$178) != 0;
        }
    }
    
    @Override
    public void setForceUpgrade(final CTEmpty forceUpgrade) {
        this.generatedSetterHelperImpl(forceUpgrade, CTSettingsImpl.FORCEUPGRADE$178, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewForceUpgrade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTSettingsImpl.FORCEUPGRADE$178);
            return target;
        }
    }
    
    @Override
    public void unsetForceUpgrade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.FORCEUPGRADE$178, 0);
        }
    }
    
    @Override
    public CTCaptions getCaptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCaptions target = null;
            target = (CTCaptions)this.get_store().find_element_user(CTSettingsImpl.CAPTIONS$180, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCaptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.CAPTIONS$180) != 0;
        }
    }
    
    @Override
    public void setCaptions(final CTCaptions captions) {
        this.generatedSetterHelperImpl((XmlObject)captions, CTSettingsImpl.CAPTIONS$180, 0, (short)1);
    }
    
    @Override
    public CTCaptions addNewCaptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCaptions target = null;
            target = (CTCaptions)this.get_store().add_element_user(CTSettingsImpl.CAPTIONS$180);
            return target;
        }
    }
    
    @Override
    public void unsetCaptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.CAPTIONS$180, 0);
        }
    }
    
    @Override
    public CTReadingModeInkLockDown getReadModeInkLockDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTReadingModeInkLockDown target = null;
            target = (CTReadingModeInkLockDown)this.get_store().find_element_user(CTSettingsImpl.READMODEINKLOCKDOWN$182, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetReadModeInkLockDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.READMODEINKLOCKDOWN$182) != 0;
        }
    }
    
    @Override
    public void setReadModeInkLockDown(final CTReadingModeInkLockDown readModeInkLockDown) {
        this.generatedSetterHelperImpl((XmlObject)readModeInkLockDown, CTSettingsImpl.READMODEINKLOCKDOWN$182, 0, (short)1);
    }
    
    @Override
    public CTReadingModeInkLockDown addNewReadModeInkLockDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTReadingModeInkLockDown target = null;
            target = (CTReadingModeInkLockDown)this.get_store().add_element_user(CTSettingsImpl.READMODEINKLOCKDOWN$182);
            return target;
        }
    }
    
    @Override
    public void unsetReadModeInkLockDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.READMODEINKLOCKDOWN$182, 0);
        }
    }
    
    @Override
    public List<CTSmartTagType> getSmartTagTypeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SmartTagTypeList extends AbstractList<CTSmartTagType>
            {
                @Override
                public CTSmartTagType get(final int i) {
                    return CTSettingsImpl.this.getSmartTagTypeArray(i);
                }
                
                @Override
                public CTSmartTagType set(final int i, final CTSmartTagType o) {
                    final CTSmartTagType old = CTSettingsImpl.this.getSmartTagTypeArray(i);
                    CTSettingsImpl.this.setSmartTagTypeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSmartTagType o) {
                    CTSettingsImpl.this.insertNewSmartTagType(i).set((XmlObject)o);
                }
                
                @Override
                public CTSmartTagType remove(final int i) {
                    final CTSmartTagType old = CTSettingsImpl.this.getSmartTagTypeArray(i);
                    CTSettingsImpl.this.removeSmartTagType(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSettingsImpl.this.sizeOfSmartTagTypeArray();
                }
            }
            return new SmartTagTypeList();
        }
    }
    
    @Override
    public CTSmartTagType[] getSmartTagTypeArray() {
        return this.getXmlObjectArray(CTSettingsImpl.SMARTTAGTYPE$184, new CTSmartTagType[0]);
    }
    
    @Override
    public CTSmartTagType getSmartTagTypeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagType target = null;
            target = (CTSmartTagType)this.get_store().find_element_user(CTSettingsImpl.SMARTTAGTYPE$184, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSmartTagTypeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SMARTTAGTYPE$184);
        }
    }
    
    @Override
    public void setSmartTagTypeArray(final CTSmartTagType[] smartTagTypeArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])smartTagTypeArray, CTSettingsImpl.SMARTTAGTYPE$184);
    }
    
    @Override
    public void setSmartTagTypeArray(final int i, final CTSmartTagType smartTagType) {
        this.generatedSetterHelperImpl((XmlObject)smartTagType, CTSettingsImpl.SMARTTAGTYPE$184, i, (short)2);
    }
    
    @Override
    public CTSmartTagType insertNewSmartTagType(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagType target = null;
            target = (CTSmartTagType)this.get_store().insert_element_user(CTSettingsImpl.SMARTTAGTYPE$184, i);
            return target;
        }
    }
    
    @Override
    public CTSmartTagType addNewSmartTagType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagType target = null;
            target = (CTSmartTagType)this.get_store().add_element_user(CTSettingsImpl.SMARTTAGTYPE$184);
            return target;
        }
    }
    
    @Override
    public void removeSmartTagType(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SMARTTAGTYPE$184, i);
        }
    }
    
    @Override
    public CTSchemaLibrary getSchemaLibrary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemaLibrary target = null;
            target = (CTSchemaLibrary)this.get_store().find_element_user(CTSettingsImpl.SCHEMALIBRARY$186, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSchemaLibrary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SCHEMALIBRARY$186) != 0;
        }
    }
    
    @Override
    public void setSchemaLibrary(final CTSchemaLibrary schemaLibrary) {
        this.generatedSetterHelperImpl((XmlObject)schemaLibrary, CTSettingsImpl.SCHEMALIBRARY$186, 0, (short)1);
    }
    
    @Override
    public CTSchemaLibrary addNewSchemaLibrary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemaLibrary target = null;
            target = (CTSchemaLibrary)this.get_store().add_element_user(CTSettingsImpl.SCHEMALIBRARY$186);
            return target;
        }
    }
    
    @Override
    public void unsetSchemaLibrary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SCHEMALIBRARY$186, 0);
        }
    }
    
    @Override
    public CTShapeDefaults getShapeDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeDefaults target = null;
            target = (CTShapeDefaults)this.get_store().find_element_user(CTSettingsImpl.SHAPEDEFAULTS$188, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShapeDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.SHAPEDEFAULTS$188) != 0;
        }
    }
    
    @Override
    public void setShapeDefaults(final CTShapeDefaults shapeDefaults) {
        this.generatedSetterHelperImpl((XmlObject)shapeDefaults, CTSettingsImpl.SHAPEDEFAULTS$188, 0, (short)1);
    }
    
    @Override
    public CTShapeDefaults addNewShapeDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeDefaults target = null;
            target = (CTShapeDefaults)this.get_store().add_element_user(CTSettingsImpl.SHAPEDEFAULTS$188);
            return target;
        }
    }
    
    @Override
    public void unsetShapeDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.SHAPEDEFAULTS$188, 0);
        }
    }
    
    @Override
    public CTOnOff getDoNotEmbedSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSettingsImpl.DONOTEMBEDSMARTTAGS$190, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDoNotEmbedSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DONOTEMBEDSMARTTAGS$190) != 0;
        }
    }
    
    @Override
    public void setDoNotEmbedSmartTags(final CTOnOff doNotEmbedSmartTags) {
        this.generatedSetterHelperImpl(doNotEmbedSmartTags, CTSettingsImpl.DONOTEMBEDSMARTTAGS$190, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDoNotEmbedSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSettingsImpl.DONOTEMBEDSMARTTAGS$190);
            return target;
        }
    }
    
    @Override
    public void unsetDoNotEmbedSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DONOTEMBEDSMARTTAGS$190, 0);
        }
    }
    
    @Override
    public CTString getDecimalSymbol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSettingsImpl.DECIMALSYMBOL$192, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDecimalSymbol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.DECIMALSYMBOL$192) != 0;
        }
    }
    
    @Override
    public void setDecimalSymbol(final CTString decimalSymbol) {
        this.generatedSetterHelperImpl(decimalSymbol, CTSettingsImpl.DECIMALSYMBOL$192, 0, (short)1);
    }
    
    @Override
    public CTString addNewDecimalSymbol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSettingsImpl.DECIMALSYMBOL$192);
            return target;
        }
    }
    
    @Override
    public void unsetDecimalSymbol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.DECIMALSYMBOL$192, 0);
        }
    }
    
    @Override
    public CTString getListSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSettingsImpl.LISTSEPARATOR$194, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetListSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSettingsImpl.LISTSEPARATOR$194) != 0;
        }
    }
    
    @Override
    public void setListSeparator(final CTString listSeparator) {
        this.generatedSetterHelperImpl(listSeparator, CTSettingsImpl.LISTSEPARATOR$194, 0, (short)1);
    }
    
    @Override
    public CTString addNewListSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSettingsImpl.LISTSEPARATOR$194);
            return target;
        }
    }
    
    @Override
    public void unsetListSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSettingsImpl.LISTSEPARATOR$194, 0);
        }
    }
    
    static {
        WRITEPROTECTION$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "writeProtection");
        VIEW$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "view");
        ZOOM$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "zoom");
        REMOVEPERSONALINFORMATION$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "removePersonalInformation");
        REMOVEDATEANDTIME$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "removeDateAndTime");
        DONOTDISPLAYPAGEBOUNDARIES$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotDisplayPageBoundaries");
        DISPLAYBACKGROUNDSHAPE$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "displayBackgroundShape");
        PRINTPOSTSCRIPTOVERTEXT$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "printPostScriptOverText");
        PRINTFRACTIONALCHARACTERWIDTH$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "printFractionalCharacterWidth");
        PRINTFORMSDATA$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "printFormsData");
        EMBEDTRUETYPEFONTS$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "embedTrueTypeFonts");
        EMBEDSYSTEMFONTS$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "embedSystemFonts");
        SAVESUBSETFONTS$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "saveSubsetFonts");
        SAVEFORMSDATA$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "saveFormsData");
        MIRRORMARGINS$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "mirrorMargins");
        ALIGNBORDERSANDEDGES$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "alignBordersAndEdges");
        BORDERSDONOTSURROUNDHEADER$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bordersDoNotSurroundHeader");
        BORDERSDONOTSURROUNDFOOTER$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bordersDoNotSurroundFooter");
        GUTTERATTOP$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "gutterAtTop");
        HIDESPELLINGERRORS$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hideSpellingErrors");
        HIDEGRAMMATICALERRORS$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hideGrammaticalErrors");
        ACTIVEWRITINGSTYLE$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "activeWritingStyle");
        PROOFSTATE$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "proofState");
        FORMSDESIGN$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "formsDesign");
        ATTACHEDTEMPLATE$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "attachedTemplate");
        LINKSTYLES$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "linkStyles");
        STYLEPANEFORMATFILTER$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "stylePaneFormatFilter");
        STYLEPANESORTMETHOD$54 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "stylePaneSortMethod");
        DOCUMENTTYPE$56 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "documentType");
        MAILMERGE$58 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "mailMerge");
        REVISIONVIEW$60 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "revisionView");
        TRACKREVISIONS$62 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "trackRevisions");
        DONOTTRACKMOVES$64 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotTrackMoves");
        DONOTTRACKFORMATTING$66 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotTrackFormatting");
        DOCUMENTPROTECTION$68 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "documentProtection");
        AUTOFORMATOVERRIDE$70 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "autoFormatOverride");
        STYLELOCKTHEME$72 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "styleLockTheme");
        STYLELOCKQFSET$74 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "styleLockQFSet");
        DEFAULTTABSTOP$76 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "defaultTabStop");
        AUTOHYPHENATION$78 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "autoHyphenation");
        CONSECUTIVEHYPHENLIMIT$80 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "consecutiveHyphenLimit");
        HYPHENATIONZONE$82 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hyphenationZone");
        DONOTHYPHENATECAPS$84 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotHyphenateCaps");
        SHOWENVELOPE$86 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "showEnvelope");
        SUMMARYLENGTH$88 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "summaryLength");
        CLICKANDTYPESTYLE$90 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "clickAndTypeStyle");
        DEFAULTTABLESTYLE$92 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "defaultTableStyle");
        EVENANDODDHEADERS$94 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "evenAndOddHeaders");
        BOOKFOLDREVPRINTING$96 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookFoldRevPrinting");
        BOOKFOLDPRINTING$98 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookFoldPrinting");
        BOOKFOLDPRINTINGSHEETS$100 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookFoldPrintingSheets");
        DRAWINGGRIDHORIZONTALSPACING$102 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "drawingGridHorizontalSpacing");
        DRAWINGGRIDVERTICALSPACING$104 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "drawingGridVerticalSpacing");
        DISPLAYHORIZONTALDRAWINGGRIDEVERY$106 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "displayHorizontalDrawingGridEvery");
        DISPLAYVERTICALDRAWINGGRIDEVERY$108 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "displayVerticalDrawingGridEvery");
        DONOTUSEMARGINSFORDRAWINGGRIDORIGIN$110 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotUseMarginsForDrawingGridOrigin");
        DRAWINGGRIDHORIZONTALORIGIN$112 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "drawingGridHorizontalOrigin");
        DRAWINGGRIDVERTICALORIGIN$114 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "drawingGridVerticalOrigin");
        DONOTSHADEFORMDATA$116 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotShadeFormData");
        NOPUNCTUATIONKERNING$118 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noPunctuationKerning");
        CHARACTERSPACINGCONTROL$120 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "characterSpacingControl");
        PRINTTWOONONE$122 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "printTwoOnOne");
        STRICTFIRSTANDLASTCHARS$124 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "strictFirstAndLastChars");
        NOLINEBREAKSAFTER$126 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noLineBreaksAfter");
        NOLINEBREAKSBEFORE$128 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noLineBreaksBefore");
        SAVEPREVIEWPICTURE$130 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "savePreviewPicture");
        DONOTVALIDATEAGAINSTSCHEMA$132 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotValidateAgainstSchema");
        SAVEINVALIDXML$134 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "saveInvalidXml");
        IGNOREMIXEDCONTENT$136 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ignoreMixedContent");
        ALWAYSSHOWPLACEHOLDERTEXT$138 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "alwaysShowPlaceholderText");
        DONOTDEMARCATEINVALIDXML$140 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotDemarcateInvalidXml");
        SAVEXMLDATAONLY$142 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "saveXmlDataOnly");
        USEXSLTWHENSAVING$144 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "useXSLTWhenSaving");
        SAVETHROUGHXSLT$146 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "saveThroughXslt");
        SHOWXMLTAGS$148 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "showXMLTags");
        ALWAYSMERGEEMPTYNAMESPACE$150 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "alwaysMergeEmptyNamespace");
        UPDATEFIELDS$152 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "updateFields");
        HDRSHAPEDEFAULTS$154 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hdrShapeDefaults");
        FOOTNOTEPR$156 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "footnotePr");
        ENDNOTEPR$158 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "endnotePr");
        COMPAT$160 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "compat");
        DOCVARS$162 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docVars");
        RSIDS$164 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsids");
        MATHPR$166 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "mathPr");
        ATTACHEDSCHEMA$168 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "attachedSchema");
        THEMEFONTLANG$170 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeFontLang");
        CLRSCHEMEMAPPING$172 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "clrSchemeMapping");
        DONOTINCLUDESUBDOCSINSTATS$174 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotIncludeSubdocsInStats");
        DONOTAUTOCOMPRESSPICTURES$176 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotAutoCompressPictures");
        FORCEUPGRADE$178 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "forceUpgrade");
        CAPTIONS$180 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "captions");
        READMODEINKLOCKDOWN$182 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "readModeInkLockDown");
        SMARTTAGTYPE$184 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "smartTagType");
        SCHEMALIBRARY$186 = new QName("http://schemas.openxmlformats.org/schemaLibrary/2006/main", "schemaLibrary");
        SHAPEDEFAULTS$188 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shapeDefaults");
        DONOTEMBEDSMARTTAGS$190 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "doNotEmbedSmartTags");
        DECIMALSYMBOL$192 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "decimalSymbol");
        LISTSEPARATOR$194 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "listSeparator");
    }
}
