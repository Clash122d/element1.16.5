// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STStyleType;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblStylePr;
import java.util.List;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPrBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPrGeneral;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLongHexNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTStyle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTStyleImpl extends XmlComplexContentImpl implements CTStyle
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
    private static final QName ALIASES$2;
    private static final QName BASEDON$4;
    private static final QName NEXT$6;
    private static final QName LINK$8;
    private static final QName AUTOREDEFINE$10;
    private static final QName HIDDEN$12;
    private static final QName UIPRIORITY$14;
    private static final QName SEMIHIDDEN$16;
    private static final QName UNHIDEWHENUSED$18;
    private static final QName QFORMAT$20;
    private static final QName LOCKED$22;
    private static final QName PERSONAL$24;
    private static final QName PERSONALCOMPOSE$26;
    private static final QName PERSONALREPLY$28;
    private static final QName RSID$30;
    private static final QName PPR$32;
    private static final QName RPR$34;
    private static final QName TBLPR$36;
    private static final QName TRPR$38;
    private static final QName TCPR$40;
    private static final QName TBLSTYLEPR$42;
    private static final QName TYPE$44;
    private static final QName STYLEID$46;
    private static final QName DEFAULT$48;
    private static final QName CUSTOMSTYLE$50;
    
    public CTStyleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTString getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTStyleImpl.NAME$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.NAME$0) != 0;
        }
    }
    
    @Override
    public void setName(final CTString name) {
        this.generatedSetterHelperImpl(name, CTStyleImpl.NAME$0, 0, (short)1);
    }
    
    @Override
    public CTString addNewName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTStyleImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.NAME$0, 0);
        }
    }
    
    @Override
    public CTString getAliases() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTStyleImpl.ALIASES$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAliases() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.ALIASES$2) != 0;
        }
    }
    
    @Override
    public void setAliases(final CTString aliases) {
        this.generatedSetterHelperImpl(aliases, CTStyleImpl.ALIASES$2, 0, (short)1);
    }
    
    @Override
    public CTString addNewAliases() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTStyleImpl.ALIASES$2);
            return target;
        }
    }
    
    @Override
    public void unsetAliases() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.ALIASES$2, 0);
        }
    }
    
    @Override
    public CTString getBasedOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTStyleImpl.BASEDON$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBasedOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.BASEDON$4) != 0;
        }
    }
    
    @Override
    public void setBasedOn(final CTString basedOn) {
        this.generatedSetterHelperImpl(basedOn, CTStyleImpl.BASEDON$4, 0, (short)1);
    }
    
    @Override
    public CTString addNewBasedOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTStyleImpl.BASEDON$4);
            return target;
        }
    }
    
    @Override
    public void unsetBasedOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.BASEDON$4, 0);
        }
    }
    
    @Override
    public CTString getNext() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTStyleImpl.NEXT$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNext() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.NEXT$6) != 0;
        }
    }
    
    @Override
    public void setNext(final CTString next) {
        this.generatedSetterHelperImpl(next, CTStyleImpl.NEXT$6, 0, (short)1);
    }
    
    @Override
    public CTString addNewNext() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTStyleImpl.NEXT$6);
            return target;
        }
    }
    
    @Override
    public void unsetNext() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.NEXT$6, 0);
        }
    }
    
    @Override
    public CTString getLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTStyleImpl.LINK$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.LINK$8) != 0;
        }
    }
    
    @Override
    public void setLink(final CTString link) {
        this.generatedSetterHelperImpl(link, CTStyleImpl.LINK$8, 0, (short)1);
    }
    
    @Override
    public CTString addNewLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTStyleImpl.LINK$8);
            return target;
        }
    }
    
    @Override
    public void unsetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.LINK$8, 0);
        }
    }
    
    @Override
    public CTOnOff getAutoRedefine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTStyleImpl.AUTOREDEFINE$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoRedefine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.AUTOREDEFINE$10) != 0;
        }
    }
    
    @Override
    public void setAutoRedefine(final CTOnOff autoRedefine) {
        this.generatedSetterHelperImpl(autoRedefine, CTStyleImpl.AUTOREDEFINE$10, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewAutoRedefine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTStyleImpl.AUTOREDEFINE$10);
            return target;
        }
    }
    
    @Override
    public void unsetAutoRedefine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.AUTOREDEFINE$10, 0);
        }
    }
    
    @Override
    public CTOnOff getHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTStyleImpl.HIDDEN$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.HIDDEN$12) != 0;
        }
    }
    
    @Override
    public void setHidden(final CTOnOff hidden) {
        this.generatedSetterHelperImpl(hidden, CTStyleImpl.HIDDEN$12, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTStyleImpl.HIDDEN$12);
            return target;
        }
    }
    
    @Override
    public void unsetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.HIDDEN$12, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getUiPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTStyleImpl.UIPRIORITY$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUiPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.UIPRIORITY$14) != 0;
        }
    }
    
    @Override
    public void setUiPriority(final CTDecimalNumber uiPriority) {
        this.generatedSetterHelperImpl(uiPriority, CTStyleImpl.UIPRIORITY$14, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewUiPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTStyleImpl.UIPRIORITY$14);
            return target;
        }
    }
    
    @Override
    public void unsetUiPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.UIPRIORITY$14, 0);
        }
    }
    
    @Override
    public CTOnOff getSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTStyleImpl.SEMIHIDDEN$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.SEMIHIDDEN$16) != 0;
        }
    }
    
    @Override
    public void setSemiHidden(final CTOnOff semiHidden) {
        this.generatedSetterHelperImpl(semiHidden, CTStyleImpl.SEMIHIDDEN$16, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTStyleImpl.SEMIHIDDEN$16);
            return target;
        }
    }
    
    @Override
    public void unsetSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.SEMIHIDDEN$16, 0);
        }
    }
    
    @Override
    public CTOnOff getUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTStyleImpl.UNHIDEWHENUSED$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.UNHIDEWHENUSED$18) != 0;
        }
    }
    
    @Override
    public void setUnhideWhenUsed(final CTOnOff unhideWhenUsed) {
        this.generatedSetterHelperImpl(unhideWhenUsed, CTStyleImpl.UNHIDEWHENUSED$18, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTStyleImpl.UNHIDEWHENUSED$18);
            return target;
        }
    }
    
    @Override
    public void unsetUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.UNHIDEWHENUSED$18, 0);
        }
    }
    
    @Override
    public CTOnOff getQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTStyleImpl.QFORMAT$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.QFORMAT$20) != 0;
        }
    }
    
    @Override
    public void setQFormat(final CTOnOff qFormat) {
        this.generatedSetterHelperImpl(qFormat, CTStyleImpl.QFORMAT$20, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTStyleImpl.QFORMAT$20);
            return target;
        }
    }
    
    @Override
    public void unsetQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.QFORMAT$20, 0);
        }
    }
    
    @Override
    public CTOnOff getLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTStyleImpl.LOCKED$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.LOCKED$22) != 0;
        }
    }
    
    @Override
    public void setLocked(final CTOnOff locked) {
        this.generatedSetterHelperImpl(locked, CTStyleImpl.LOCKED$22, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTStyleImpl.LOCKED$22);
            return target;
        }
    }
    
    @Override
    public void unsetLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.LOCKED$22, 0);
        }
    }
    
    @Override
    public CTOnOff getPersonal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTStyleImpl.PERSONAL$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPersonal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.PERSONAL$24) != 0;
        }
    }
    
    @Override
    public void setPersonal(final CTOnOff personal) {
        this.generatedSetterHelperImpl(personal, CTStyleImpl.PERSONAL$24, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewPersonal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTStyleImpl.PERSONAL$24);
            return target;
        }
    }
    
    @Override
    public void unsetPersonal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.PERSONAL$24, 0);
        }
    }
    
    @Override
    public CTOnOff getPersonalCompose() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTStyleImpl.PERSONALCOMPOSE$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPersonalCompose() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.PERSONALCOMPOSE$26) != 0;
        }
    }
    
    @Override
    public void setPersonalCompose(final CTOnOff personalCompose) {
        this.generatedSetterHelperImpl(personalCompose, CTStyleImpl.PERSONALCOMPOSE$26, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewPersonalCompose() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTStyleImpl.PERSONALCOMPOSE$26);
            return target;
        }
    }
    
    @Override
    public void unsetPersonalCompose() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.PERSONALCOMPOSE$26, 0);
        }
    }
    
    @Override
    public CTOnOff getPersonalReply() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTStyleImpl.PERSONALREPLY$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPersonalReply() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.PERSONALREPLY$28) != 0;
        }
    }
    
    @Override
    public void setPersonalReply(final CTOnOff personalReply) {
        this.generatedSetterHelperImpl(personalReply, CTStyleImpl.PERSONALREPLY$28, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewPersonalReply() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTStyleImpl.PERSONALREPLY$28);
            return target;
        }
    }
    
    @Override
    public void unsetPersonalReply() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.PERSONALREPLY$28, 0);
        }
    }
    
    @Override
    public CTLongHexNumber getRsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLongHexNumber target = null;
            target = (CTLongHexNumber)this.get_store().find_element_user(CTStyleImpl.RSID$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.RSID$30) != 0;
        }
    }
    
    @Override
    public void setRsid(final CTLongHexNumber rsid) {
        this.generatedSetterHelperImpl((XmlObject)rsid, CTStyleImpl.RSID$30, 0, (short)1);
    }
    
    @Override
    public CTLongHexNumber addNewRsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLongHexNumber target = null;
            target = (CTLongHexNumber)this.get_store().add_element_user(CTStyleImpl.RSID$30);
            return target;
        }
    }
    
    @Override
    public void unsetRsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.RSID$30, 0);
        }
    }
    
    @Override
    public CTPPrGeneral getPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrGeneral target = null;
            target = (CTPPrGeneral)this.get_store().find_element_user(CTStyleImpl.PPR$32, 0);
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
            return this.get_store().count_elements(CTStyleImpl.PPR$32) != 0;
        }
    }
    
    @Override
    public void setPPr(final CTPPrGeneral pPr) {
        this.generatedSetterHelperImpl(pPr, CTStyleImpl.PPR$32, 0, (short)1);
    }
    
    @Override
    public CTPPrGeneral addNewPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrGeneral target = null;
            target = (CTPPrGeneral)this.get_store().add_element_user(CTStyleImpl.PPR$32);
            return target;
        }
    }
    
    @Override
    public void unsetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.PPR$32, 0);
        }
    }
    
    @Override
    public CTRPr getRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().find_element_user(CTStyleImpl.RPR$34, 0);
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
            return this.get_store().count_elements(CTStyleImpl.RPR$34) != 0;
        }
    }
    
    @Override
    public void setRPr(final CTRPr rPr) {
        this.generatedSetterHelperImpl(rPr, CTStyleImpl.RPR$34, 0, (short)1);
    }
    
    @Override
    public CTRPr addNewRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().add_element_user(CTStyleImpl.RPR$34);
            return target;
        }
    }
    
    @Override
    public void unsetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.RPR$34, 0);
        }
    }
    
    @Override
    public CTTblPrBase getTblPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblPrBase target = null;
            target = (CTTblPrBase)this.get_store().find_element_user(CTStyleImpl.TBLPR$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.TBLPR$36) != 0;
        }
    }
    
    @Override
    public void setTblPr(final CTTblPrBase tblPr) {
        this.generatedSetterHelperImpl(tblPr, CTStyleImpl.TBLPR$36, 0, (short)1);
    }
    
    @Override
    public CTTblPrBase addNewTblPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblPrBase target = null;
            target = (CTTblPrBase)this.get_store().add_element_user(CTStyleImpl.TBLPR$36);
            return target;
        }
    }
    
    @Override
    public void unsetTblPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.TBLPR$36, 0);
        }
    }
    
    @Override
    public CTTrPr getTrPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrPr target = null;
            target = (CTTrPr)this.get_store().find_element_user(CTStyleImpl.TRPR$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTrPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.TRPR$38) != 0;
        }
    }
    
    @Override
    public void setTrPr(final CTTrPr trPr) {
        this.generatedSetterHelperImpl(trPr, CTStyleImpl.TRPR$38, 0, (short)1);
    }
    
    @Override
    public CTTrPr addNewTrPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrPr target = null;
            target = (CTTrPr)this.get_store().add_element_user(CTStyleImpl.TRPR$38);
            return target;
        }
    }
    
    @Override
    public void unsetTrPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.TRPR$38, 0);
        }
    }
    
    @Override
    public CTTcPr getTcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTcPr target = null;
            target = (CTTcPr)this.get_store().find_element_user(CTStyleImpl.TCPR$40, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.TCPR$40) != 0;
        }
    }
    
    @Override
    public void setTcPr(final CTTcPr tcPr) {
        this.generatedSetterHelperImpl(tcPr, CTStyleImpl.TCPR$40, 0, (short)1);
    }
    
    @Override
    public CTTcPr addNewTcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTcPr target = null;
            target = (CTTcPr)this.get_store().add_element_user(CTStyleImpl.TCPR$40);
            return target;
        }
    }
    
    @Override
    public void unsetTcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.TCPR$40, 0);
        }
    }
    
    @Override
    public List<CTTblStylePr> getTblStylePrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TblStylePrList extends AbstractList<CTTblStylePr>
            {
                @Override
                public CTTblStylePr get(final int i) {
                    return CTStyleImpl.this.getTblStylePrArray(i);
                }
                
                @Override
                public CTTblStylePr set(final int i, final CTTblStylePr o) {
                    final CTTblStylePr old = CTStyleImpl.this.getTblStylePrArray(i);
                    CTStyleImpl.this.setTblStylePrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTblStylePr o) {
                    CTStyleImpl.this.insertNewTblStylePr(i).set((XmlObject)o);
                }
                
                @Override
                public CTTblStylePr remove(final int i) {
                    final CTTblStylePr old = CTStyleImpl.this.getTblStylePrArray(i);
                    CTStyleImpl.this.removeTblStylePr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTStyleImpl.this.sizeOfTblStylePrArray();
                }
            }
            return new TblStylePrList();
        }
    }
    
    @Override
    public CTTblStylePr[] getTblStylePrArray() {
        return this.getXmlObjectArray(CTStyleImpl.TBLSTYLEPR$42, new CTTblStylePr[0]);
    }
    
    @Override
    public CTTblStylePr getTblStylePrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblStylePr target = null;
            target = (CTTblStylePr)this.get_store().find_element_user(CTStyleImpl.TBLSTYLEPR$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTblStylePrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStyleImpl.TBLSTYLEPR$42);
        }
    }
    
    @Override
    public void setTblStylePrArray(final CTTblStylePr[] tblStylePrArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])tblStylePrArray, CTStyleImpl.TBLSTYLEPR$42);
    }
    
    @Override
    public void setTblStylePrArray(final int i, final CTTblStylePr tblStylePr) {
        this.generatedSetterHelperImpl((XmlObject)tblStylePr, CTStyleImpl.TBLSTYLEPR$42, i, (short)2);
    }
    
    @Override
    public CTTblStylePr insertNewTblStylePr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblStylePr target = null;
            target = (CTTblStylePr)this.get_store().insert_element_user(CTStyleImpl.TBLSTYLEPR$42, i);
            return target;
        }
    }
    
    @Override
    public CTTblStylePr addNewTblStylePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblStylePr target = null;
            target = (CTTblStylePr)this.get_store().add_element_user(CTStyleImpl.TBLSTYLEPR$42);
            return target;
        }
    }
    
    @Override
    public void removeTblStylePr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStyleImpl.TBLSTYLEPR$42, i);
        }
    }
    
    @Override
    public STStyleType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleImpl.TYPE$44);
            if (target == null) {
                return null;
            }
            return (STStyleType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStyleType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStyleType target = null;
            target = (STStyleType)this.get_store().find_attribute_user(CTStyleImpl.TYPE$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStyleImpl.TYPE$44) != null;
        }
    }
    
    @Override
    public void setType(final STStyleType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleImpl.TYPE$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStyleImpl.TYPE$44);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STStyleType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStyleType target = null;
            target = (STStyleType)this.get_store().find_attribute_user(CTStyleImpl.TYPE$44);
            if (target == null) {
                target = (STStyleType)this.get_store().add_attribute_user(CTStyleImpl.TYPE$44);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStyleImpl.TYPE$44);
        }
    }
    
    @Override
    public String getStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleImpl.STYLEID$46);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTStyleImpl.STYLEID$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStyleImpl.STYLEID$46) != null;
        }
    }
    
    @Override
    public void setStyleId(final String styleId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleImpl.STYLEID$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStyleImpl.STYLEID$46);
            }
            target.setStringValue(styleId);
        }
    }
    
    @Override
    public void xsetStyleId(final STString styleId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTStyleImpl.STYLEID$46);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTStyleImpl.STYLEID$46);
            }
            target.set(styleId);
        }
    }
    
    @Override
    public void unsetStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStyleImpl.STYLEID$46);
        }
    }
    
    @Override
    public Object getDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleImpl.DEFAULT$48);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTStyleImpl.DEFAULT$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStyleImpl.DEFAULT$48) != null;
        }
    }
    
    @Override
    public void setDefault(final Object xdefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleImpl.DEFAULT$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStyleImpl.DEFAULT$48);
            }
            target.setObjectValue(xdefault);
        }
    }
    
    @Override
    public void xsetDefault(final STOnOff xdefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTStyleImpl.DEFAULT$48);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTStyleImpl.DEFAULT$48);
            }
            target.set(xdefault);
        }
    }
    
    @Override
    public void unsetDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStyleImpl.DEFAULT$48);
        }
    }
    
    @Override
    public Object getCustomStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleImpl.CUSTOMSTYLE$50);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetCustomStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTStyleImpl.CUSTOMSTYLE$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStyleImpl.CUSTOMSTYLE$50) != null;
        }
    }
    
    @Override
    public void setCustomStyle(final Object customStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStyleImpl.CUSTOMSTYLE$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStyleImpl.CUSTOMSTYLE$50);
            }
            target.setObjectValue(customStyle);
        }
    }
    
    @Override
    public void xsetCustomStyle(final STOnOff customStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTStyleImpl.CUSTOMSTYLE$50);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTStyleImpl.CUSTOMSTYLE$50);
            }
            target.set(customStyle);
        }
    }
    
    @Override
    public void unsetCustomStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStyleImpl.CUSTOMSTYLE$50);
        }
    }
    
    static {
        NAME$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "name");
        ALIASES$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "aliases");
        BASEDON$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "basedOn");
        NEXT$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "next");
        LINK$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "link");
        AUTOREDEFINE$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "autoRedefine");
        HIDDEN$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hidden");
        UIPRIORITY$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "uiPriority");
        SEMIHIDDEN$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "semiHidden");
        UNHIDEWHENUSED$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "unhideWhenUsed");
        QFORMAT$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "qFormat");
        LOCKED$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "locked");
        PERSONAL$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "personal");
        PERSONALCOMPOSE$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "personalCompose");
        PERSONALREPLY$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "personalReply");
        RSID$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsid");
        PPR$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pPr");
        RPR$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPr");
        TBLPR$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblPr");
        TRPR$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "trPr");
        TCPR$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcPr");
        TBLSTYLEPR$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblStylePr");
        TYPE$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "type");
        STYLEID$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "styleId");
        DEFAULT$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "default");
        CUSTOMSTYLE$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customStyle");
    }
}
