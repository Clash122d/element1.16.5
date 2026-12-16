// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.math.CTSSup;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTSSubSup;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTSSub;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTSPre;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTRad;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTPhant;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTNary;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTM;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTLimUpp;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTLimLow;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTGroupChr;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTFunc;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTF;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTEqArr;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTD;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTBorderBox;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTBox;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTBar;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTAcc;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMath;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMathPara;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMarkup;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChange;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMoveBookmark;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMarkupRange;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBookmark;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPerm;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPermStart;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTProofErr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBdoContentRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDirContentRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSmartTagRun;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCustomXmlRun;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRunTrackChange;

public class CTRunTrackChangeImpl extends CTTrackChangeImpl implements CTRunTrackChange
{
    private static final long serialVersionUID = 1L;
    private static final QName CUSTOMXML$0;
    private static final QName SMARTTAG$2;
    private static final QName SDT$4;
    private static final QName DIR$6;
    private static final QName BDO$8;
    private static final QName R$10;
    private static final QName PROOFERR$12;
    private static final QName PERMSTART$14;
    private static final QName PERMEND$16;
    private static final QName BOOKMARKSTART$18;
    private static final QName BOOKMARKEND$20;
    private static final QName MOVEFROMRANGESTART$22;
    private static final QName MOVEFROMRANGEEND$24;
    private static final QName MOVETORANGESTART$26;
    private static final QName MOVETORANGEEND$28;
    private static final QName COMMENTRANGESTART$30;
    private static final QName COMMENTRANGEEND$32;
    private static final QName CUSTOMXMLINSRANGESTART$34;
    private static final QName CUSTOMXMLINSRANGEEND$36;
    private static final QName CUSTOMXMLDELRANGESTART$38;
    private static final QName CUSTOMXMLDELRANGEEND$40;
    private static final QName CUSTOMXMLMOVEFROMRANGESTART$42;
    private static final QName CUSTOMXMLMOVEFROMRANGEEND$44;
    private static final QName CUSTOMXMLMOVETORANGESTART$46;
    private static final QName CUSTOMXMLMOVETORANGEEND$48;
    private static final QName INS$50;
    private static final QName DEL$52;
    private static final QName MOVEFROM$54;
    private static final QName MOVETO$56;
    private static final QName OMATHPARA$58;
    private static final QName OMATH$60;
    private static final QName ACC$62;
    private static final QName BAR$64;
    private static final QName BOX$66;
    private static final QName BORDERBOX$68;
    private static final QName D$70;
    private static final QName EQARR$72;
    private static final QName F$74;
    private static final QName FUNC$76;
    private static final QName GROUPCHR$78;
    private static final QName LIMLOW$80;
    private static final QName LIMUPP$82;
    private static final QName M$84;
    private static final QName NARY$86;
    private static final QName PHANT$88;
    private static final QName RAD$90;
    private static final QName SPRE$92;
    private static final QName SSUB$94;
    private static final QName SSUBSUP$96;
    private static final QName SSUP$98;
    private static final QName R2$100;
    
    public CTRunTrackChangeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCustomXmlRun> getCustomXmlList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlList extends AbstractList<CTCustomXmlRun>
            {
                @Override
                public CTCustomXmlRun get(final int i) {
                    return CTRunTrackChangeImpl.this.getCustomXmlArray(i);
                }
                
                @Override
                public CTCustomXmlRun set(final int i, final CTCustomXmlRun o) {
                    final CTCustomXmlRun old = CTRunTrackChangeImpl.this.getCustomXmlArray(i);
                    CTRunTrackChangeImpl.this.setCustomXmlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCustomXmlRun o) {
                    CTRunTrackChangeImpl.this.insertNewCustomXml(i).set(o);
                }
                
                @Override
                public CTCustomXmlRun remove(final int i) {
                    final CTCustomXmlRun old = CTRunTrackChangeImpl.this.getCustomXmlArray(i);
                    CTRunTrackChangeImpl.this.removeCustomXml(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCustomXmlArray();
                }
            }
            return new CustomXmlList();
        }
    }
    
    @Override
    public CTCustomXmlRun[] getCustomXmlArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.CUSTOMXML$0, new CTCustomXmlRun[0]);
    }
    
    @Override
    public CTCustomXmlRun getCustomXmlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().find_element_user(CTRunTrackChangeImpl.CUSTOMXML$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustomXmlArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.CUSTOMXML$0);
        }
    }
    
    @Override
    public void setCustomXmlArray(final CTCustomXmlRun[] customXmlArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlArray, CTRunTrackChangeImpl.CUSTOMXML$0);
    }
    
    @Override
    public void setCustomXmlArray(final int i, final CTCustomXmlRun customXml) {
        this.generatedSetterHelperImpl(customXml, CTRunTrackChangeImpl.CUSTOMXML$0, i, (short)2);
    }
    
    @Override
    public CTCustomXmlRun insertNewCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().insert_element_user(CTRunTrackChangeImpl.CUSTOMXML$0, i);
            return target;
        }
    }
    
    @Override
    public CTCustomXmlRun addNewCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().add_element_user(CTRunTrackChangeImpl.CUSTOMXML$0);
            return target;
        }
    }
    
    @Override
    public void removeCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.CUSTOMXML$0, i);
        }
    }
    
    @Override
    public List<CTSmartTagRun> getSmartTagList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SmartTagList extends AbstractList<CTSmartTagRun>
            {
                @Override
                public CTSmartTagRun get(final int i) {
                    return CTRunTrackChangeImpl.this.getSmartTagArray(i);
                }
                
                @Override
                public CTSmartTagRun set(final int i, final CTSmartTagRun o) {
                    final CTSmartTagRun old = CTRunTrackChangeImpl.this.getSmartTagArray(i);
                    CTRunTrackChangeImpl.this.setSmartTagArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSmartTagRun o) {
                    CTRunTrackChangeImpl.this.insertNewSmartTag(i).set(o);
                }
                
                @Override
                public CTSmartTagRun remove(final int i) {
                    final CTSmartTagRun old = CTRunTrackChangeImpl.this.getSmartTagArray(i);
                    CTRunTrackChangeImpl.this.removeSmartTag(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfSmartTagArray();
                }
            }
            return new SmartTagList();
        }
    }
    
    @Override
    public CTSmartTagRun[] getSmartTagArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.SMARTTAG$2, new CTSmartTagRun[0]);
    }
    
    @Override
    public CTSmartTagRun getSmartTagArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().find_element_user(CTRunTrackChangeImpl.SMARTTAG$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSmartTagArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.SMARTTAG$2);
        }
    }
    
    @Override
    public void setSmartTagArray(final CTSmartTagRun[] smartTagArray) {
        this.check_orphaned();
        this.arraySetterHelper(smartTagArray, CTRunTrackChangeImpl.SMARTTAG$2);
    }
    
    @Override
    public void setSmartTagArray(final int i, final CTSmartTagRun smartTag) {
        this.generatedSetterHelperImpl(smartTag, CTRunTrackChangeImpl.SMARTTAG$2, i, (short)2);
    }
    
    @Override
    public CTSmartTagRun insertNewSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().insert_element_user(CTRunTrackChangeImpl.SMARTTAG$2, i);
            return target;
        }
    }
    
    @Override
    public CTSmartTagRun addNewSmartTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().add_element_user(CTRunTrackChangeImpl.SMARTTAG$2);
            return target;
        }
    }
    
    @Override
    public void removeSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.SMARTTAG$2, i);
        }
    }
    
    @Override
    public List<CTSdtRun> getSdtList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SdtList extends AbstractList<CTSdtRun>
            {
                @Override
                public CTSdtRun get(final int i) {
                    return CTRunTrackChangeImpl.this.getSdtArray(i);
                }
                
                @Override
                public CTSdtRun set(final int i, final CTSdtRun o) {
                    final CTSdtRun old = CTRunTrackChangeImpl.this.getSdtArray(i);
                    CTRunTrackChangeImpl.this.setSdtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSdtRun o) {
                    CTRunTrackChangeImpl.this.insertNewSdt(i).set(o);
                }
                
                @Override
                public CTSdtRun remove(final int i) {
                    final CTSdtRun old = CTRunTrackChangeImpl.this.getSdtArray(i);
                    CTRunTrackChangeImpl.this.removeSdt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfSdtArray();
                }
            }
            return new SdtList();
        }
    }
    
    @Override
    public CTSdtRun[] getSdtArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.SDT$4, new CTSdtRun[0]);
    }
    
    @Override
    public CTSdtRun getSdtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().find_element_user(CTRunTrackChangeImpl.SDT$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSdtArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.SDT$4);
        }
    }
    
    @Override
    public void setSdtArray(final CTSdtRun[] sdtArray) {
        this.check_orphaned();
        this.arraySetterHelper(sdtArray, CTRunTrackChangeImpl.SDT$4);
    }
    
    @Override
    public void setSdtArray(final int i, final CTSdtRun sdt) {
        this.generatedSetterHelperImpl(sdt, CTRunTrackChangeImpl.SDT$4, i, (short)2);
    }
    
    @Override
    public CTSdtRun insertNewSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().insert_element_user(CTRunTrackChangeImpl.SDT$4, i);
            return target;
        }
    }
    
    @Override
    public CTSdtRun addNewSdt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().add_element_user(CTRunTrackChangeImpl.SDT$4);
            return target;
        }
    }
    
    @Override
    public void removeSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.SDT$4, i);
        }
    }
    
    @Override
    public List<CTDirContentRun> getDirList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DirList extends AbstractList<CTDirContentRun>
            {
                @Override
                public CTDirContentRun get(final int i) {
                    return CTRunTrackChangeImpl.this.getDirArray(i);
                }
                
                @Override
                public CTDirContentRun set(final int i, final CTDirContentRun o) {
                    final CTDirContentRun old = CTRunTrackChangeImpl.this.getDirArray(i);
                    CTRunTrackChangeImpl.this.setDirArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDirContentRun o) {
                    CTRunTrackChangeImpl.this.insertNewDir(i).set(o);
                }
                
                @Override
                public CTDirContentRun remove(final int i) {
                    final CTDirContentRun old = CTRunTrackChangeImpl.this.getDirArray(i);
                    CTRunTrackChangeImpl.this.removeDir(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfDirArray();
                }
            }
            return new DirList();
        }
    }
    
    @Override
    public CTDirContentRun[] getDirArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.DIR$6, new CTDirContentRun[0]);
    }
    
    @Override
    public CTDirContentRun getDirArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().find_element_user(CTRunTrackChangeImpl.DIR$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDirArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.DIR$6);
        }
    }
    
    @Override
    public void setDirArray(final CTDirContentRun[] dirArray) {
        this.check_orphaned();
        this.arraySetterHelper(dirArray, CTRunTrackChangeImpl.DIR$6);
    }
    
    @Override
    public void setDirArray(final int i, final CTDirContentRun dir) {
        this.generatedSetterHelperImpl(dir, CTRunTrackChangeImpl.DIR$6, i, (short)2);
    }
    
    @Override
    public CTDirContentRun insertNewDir(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().insert_element_user(CTRunTrackChangeImpl.DIR$6, i);
            return target;
        }
    }
    
    @Override
    public CTDirContentRun addNewDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().add_element_user(CTRunTrackChangeImpl.DIR$6);
            return target;
        }
    }
    
    @Override
    public void removeDir(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.DIR$6, i);
        }
    }
    
    @Override
    public List<CTBdoContentRun> getBdoList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BdoList extends AbstractList<CTBdoContentRun>
            {
                @Override
                public CTBdoContentRun get(final int i) {
                    return CTRunTrackChangeImpl.this.getBdoArray(i);
                }
                
                @Override
                public CTBdoContentRun set(final int i, final CTBdoContentRun o) {
                    final CTBdoContentRun old = CTRunTrackChangeImpl.this.getBdoArray(i);
                    CTRunTrackChangeImpl.this.setBdoArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBdoContentRun o) {
                    CTRunTrackChangeImpl.this.insertNewBdo(i).set(o);
                }
                
                @Override
                public CTBdoContentRun remove(final int i) {
                    final CTBdoContentRun old = CTRunTrackChangeImpl.this.getBdoArray(i);
                    CTRunTrackChangeImpl.this.removeBdo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfBdoArray();
                }
            }
            return new BdoList();
        }
    }
    
    @Override
    public CTBdoContentRun[] getBdoArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.BDO$8, new CTBdoContentRun[0]);
    }
    
    @Override
    public CTBdoContentRun getBdoArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().find_element_user(CTRunTrackChangeImpl.BDO$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBdoArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.BDO$8);
        }
    }
    
    @Override
    public void setBdoArray(final CTBdoContentRun[] bdoArray) {
        this.check_orphaned();
        this.arraySetterHelper(bdoArray, CTRunTrackChangeImpl.BDO$8);
    }
    
    @Override
    public void setBdoArray(final int i, final CTBdoContentRun bdo) {
        this.generatedSetterHelperImpl(bdo, CTRunTrackChangeImpl.BDO$8, i, (short)2);
    }
    
    @Override
    public CTBdoContentRun insertNewBdo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().insert_element_user(CTRunTrackChangeImpl.BDO$8, i);
            return target;
        }
    }
    
    @Override
    public CTBdoContentRun addNewBdo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().add_element_user(CTRunTrackChangeImpl.BDO$8);
            return target;
        }
    }
    
    @Override
    public void removeBdo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.BDO$8, i);
        }
    }
    
    @Override
    public List<CTR> getRList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RList extends AbstractList<CTR>
            {
                @Override
                public CTR get(final int i) {
                    return CTRunTrackChangeImpl.this.getRArray(i);
                }
                
                @Override
                public CTR set(final int i, final CTR o) {
                    final CTR old = CTRunTrackChangeImpl.this.getRArray(i);
                    CTRunTrackChangeImpl.this.setRArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTR o) {
                    CTRunTrackChangeImpl.this.insertNewR(i).set(o);
                }
                
                @Override
                public CTR remove(final int i) {
                    final CTR old = CTRunTrackChangeImpl.this.getRArray(i);
                    CTRunTrackChangeImpl.this.removeR(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfRArray();
                }
            }
            return new RList();
        }
    }
    
    @Override
    public CTR[] getRArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.R$10, new CTR[0]);
    }
    
    @Override
    public CTR getRArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().find_element_user(CTRunTrackChangeImpl.R$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.R$10);
        }
    }
    
    @Override
    public void setRArray(final CTR[] rArray) {
        this.check_orphaned();
        this.arraySetterHelper(rArray, CTRunTrackChangeImpl.R$10);
    }
    
    @Override
    public void setRArray(final int i, final CTR r) {
        this.generatedSetterHelperImpl(r, CTRunTrackChangeImpl.R$10, i, (short)2);
    }
    
    @Override
    public CTR insertNewR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().insert_element_user(CTRunTrackChangeImpl.R$10, i);
            return target;
        }
    }
    
    @Override
    public CTR addNewR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().add_element_user(CTRunTrackChangeImpl.R$10);
            return target;
        }
    }
    
    @Override
    public void removeR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.R$10, i);
        }
    }
    
    @Override
    public List<CTProofErr> getProofErrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ProofErrList extends AbstractList<CTProofErr>
            {
                @Override
                public CTProofErr get(final int i) {
                    return CTRunTrackChangeImpl.this.getProofErrArray(i);
                }
                
                @Override
                public CTProofErr set(final int i, final CTProofErr o) {
                    final CTProofErr old = CTRunTrackChangeImpl.this.getProofErrArray(i);
                    CTRunTrackChangeImpl.this.setProofErrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTProofErr o) {
                    CTRunTrackChangeImpl.this.insertNewProofErr(i).set(o);
                }
                
                @Override
                public CTProofErr remove(final int i) {
                    final CTProofErr old = CTRunTrackChangeImpl.this.getProofErrArray(i);
                    CTRunTrackChangeImpl.this.removeProofErr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfProofErrArray();
                }
            }
            return new ProofErrList();
        }
    }
    
    @Override
    public CTProofErr[] getProofErrArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.PROOFERR$12, new CTProofErr[0]);
    }
    
    @Override
    public CTProofErr getProofErrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().find_element_user(CTRunTrackChangeImpl.PROOFERR$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfProofErrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.PROOFERR$12);
        }
    }
    
    @Override
    public void setProofErrArray(final CTProofErr[] proofErrArray) {
        this.check_orphaned();
        this.arraySetterHelper(proofErrArray, CTRunTrackChangeImpl.PROOFERR$12);
    }
    
    @Override
    public void setProofErrArray(final int i, final CTProofErr proofErr) {
        this.generatedSetterHelperImpl(proofErr, CTRunTrackChangeImpl.PROOFERR$12, i, (short)2);
    }
    
    @Override
    public CTProofErr insertNewProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().insert_element_user(CTRunTrackChangeImpl.PROOFERR$12, i);
            return target;
        }
    }
    
    @Override
    public CTProofErr addNewProofErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().add_element_user(CTRunTrackChangeImpl.PROOFERR$12);
            return target;
        }
    }
    
    @Override
    public void removeProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.PROOFERR$12, i);
        }
    }
    
    @Override
    public List<CTPermStart> getPermStartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PermStartList extends AbstractList<CTPermStart>
            {
                @Override
                public CTPermStart get(final int i) {
                    return CTRunTrackChangeImpl.this.getPermStartArray(i);
                }
                
                @Override
                public CTPermStart set(final int i, final CTPermStart o) {
                    final CTPermStart old = CTRunTrackChangeImpl.this.getPermStartArray(i);
                    CTRunTrackChangeImpl.this.setPermStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPermStart o) {
                    CTRunTrackChangeImpl.this.insertNewPermStart(i).set(o);
                }
                
                @Override
                public CTPermStart remove(final int i) {
                    final CTPermStart old = CTRunTrackChangeImpl.this.getPermStartArray(i);
                    CTRunTrackChangeImpl.this.removePermStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfPermStartArray();
                }
            }
            return new PermStartList();
        }
    }
    
    @Override
    public CTPermStart[] getPermStartArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.PERMSTART$14, new CTPermStart[0]);
    }
    
    @Override
    public CTPermStart getPermStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().find_element_user(CTRunTrackChangeImpl.PERMSTART$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPermStartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.PERMSTART$14);
        }
    }
    
    @Override
    public void setPermStartArray(final CTPermStart[] permStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(permStartArray, CTRunTrackChangeImpl.PERMSTART$14);
    }
    
    @Override
    public void setPermStartArray(final int i, final CTPermStart permStart) {
        this.generatedSetterHelperImpl(permStart, CTRunTrackChangeImpl.PERMSTART$14, i, (short)2);
    }
    
    @Override
    public CTPermStart insertNewPermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().insert_element_user(CTRunTrackChangeImpl.PERMSTART$14, i);
            return target;
        }
    }
    
    @Override
    public CTPermStart addNewPermStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().add_element_user(CTRunTrackChangeImpl.PERMSTART$14);
            return target;
        }
    }
    
    @Override
    public void removePermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.PERMSTART$14, i);
        }
    }
    
    @Override
    public List<CTPerm> getPermEndList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PermEndList extends AbstractList<CTPerm>
            {
                @Override
                public CTPerm get(final int i) {
                    return CTRunTrackChangeImpl.this.getPermEndArray(i);
                }
                
                @Override
                public CTPerm set(final int i, final CTPerm o) {
                    final CTPerm old = CTRunTrackChangeImpl.this.getPermEndArray(i);
                    CTRunTrackChangeImpl.this.setPermEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPerm o) {
                    CTRunTrackChangeImpl.this.insertNewPermEnd(i).set(o);
                }
                
                @Override
                public CTPerm remove(final int i) {
                    final CTPerm old = CTRunTrackChangeImpl.this.getPermEndArray(i);
                    CTRunTrackChangeImpl.this.removePermEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfPermEndArray();
                }
            }
            return new PermEndList();
        }
    }
    
    @Override
    public CTPerm[] getPermEndArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.PERMEND$16, new CTPerm[0]);
    }
    
    @Override
    public CTPerm getPermEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().find_element_user(CTRunTrackChangeImpl.PERMEND$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPermEndArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.PERMEND$16);
        }
    }
    
    @Override
    public void setPermEndArray(final CTPerm[] permEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(permEndArray, CTRunTrackChangeImpl.PERMEND$16);
    }
    
    @Override
    public void setPermEndArray(final int i, final CTPerm permEnd) {
        this.generatedSetterHelperImpl(permEnd, CTRunTrackChangeImpl.PERMEND$16, i, (short)2);
    }
    
    @Override
    public CTPerm insertNewPermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().insert_element_user(CTRunTrackChangeImpl.PERMEND$16, i);
            return target;
        }
    }
    
    @Override
    public CTPerm addNewPermEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().add_element_user(CTRunTrackChangeImpl.PERMEND$16);
            return target;
        }
    }
    
    @Override
    public void removePermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.PERMEND$16, i);
        }
    }
    
    @Override
    public List<CTBookmark> getBookmarkStartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BookmarkStartList extends AbstractList<CTBookmark>
            {
                @Override
                public CTBookmark get(final int i) {
                    return CTRunTrackChangeImpl.this.getBookmarkStartArray(i);
                }
                
                @Override
                public CTBookmark set(final int i, final CTBookmark o) {
                    final CTBookmark old = CTRunTrackChangeImpl.this.getBookmarkStartArray(i);
                    CTRunTrackChangeImpl.this.setBookmarkStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBookmark o) {
                    CTRunTrackChangeImpl.this.insertNewBookmarkStart(i).set(o);
                }
                
                @Override
                public CTBookmark remove(final int i) {
                    final CTBookmark old = CTRunTrackChangeImpl.this.getBookmarkStartArray(i);
                    CTRunTrackChangeImpl.this.removeBookmarkStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfBookmarkStartArray();
                }
            }
            return new BookmarkStartList();
        }
    }
    
    @Override
    public CTBookmark[] getBookmarkStartArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.BOOKMARKSTART$18, new CTBookmark[0]);
    }
    
    @Override
    public CTBookmark getBookmarkStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().find_element_user(CTRunTrackChangeImpl.BOOKMARKSTART$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBookmarkStartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.BOOKMARKSTART$18);
        }
    }
    
    @Override
    public void setBookmarkStartArray(final CTBookmark[] bookmarkStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkStartArray, CTRunTrackChangeImpl.BOOKMARKSTART$18);
    }
    
    @Override
    public void setBookmarkStartArray(final int i, final CTBookmark bookmarkStart) {
        this.generatedSetterHelperImpl(bookmarkStart, CTRunTrackChangeImpl.BOOKMARKSTART$18, i, (short)2);
    }
    
    @Override
    public CTBookmark insertNewBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().insert_element_user(CTRunTrackChangeImpl.BOOKMARKSTART$18, i);
            return target;
        }
    }
    
    @Override
    public CTBookmark addNewBookmarkStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().add_element_user(CTRunTrackChangeImpl.BOOKMARKSTART$18);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.BOOKMARKSTART$18, i);
        }
    }
    
    @Override
    public List<CTMarkupRange> getBookmarkEndList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BookmarkEndList extends AbstractList<CTMarkupRange>
            {
                @Override
                public CTMarkupRange get(final int i) {
                    return CTRunTrackChangeImpl.this.getBookmarkEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getBookmarkEndArray(i);
                    CTRunTrackChangeImpl.this.setBookmarkEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTRunTrackChangeImpl.this.insertNewBookmarkEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getBookmarkEndArray(i);
                    CTRunTrackChangeImpl.this.removeBookmarkEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfBookmarkEndArray();
                }
            }
            return new BookmarkEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getBookmarkEndArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.BOOKMARKEND$20, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getBookmarkEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTRunTrackChangeImpl.BOOKMARKEND$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBookmarkEndArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.BOOKMARKEND$20);
        }
    }
    
    @Override
    public void setBookmarkEndArray(final CTMarkupRange[] bookmarkEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkEndArray, CTRunTrackChangeImpl.BOOKMARKEND$20);
    }
    
    @Override
    public void setBookmarkEndArray(final int i, final CTMarkupRange bookmarkEnd) {
        this.generatedSetterHelperImpl(bookmarkEnd, CTRunTrackChangeImpl.BOOKMARKEND$20, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTRunTrackChangeImpl.BOOKMARKEND$20, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewBookmarkEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTRunTrackChangeImpl.BOOKMARKEND$20);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.BOOKMARKEND$20, i);
        }
    }
    
    @Override
    public List<CTMoveBookmark> getMoveFromRangeStartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MoveFromRangeStartList extends AbstractList<CTMoveBookmark>
            {
                @Override
                public CTMoveBookmark get(final int i) {
                    return CTRunTrackChangeImpl.this.getMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTRunTrackChangeImpl.this.getMoveFromRangeStartArray(i);
                    CTRunTrackChangeImpl.this.setMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTRunTrackChangeImpl.this.insertNewMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTRunTrackChangeImpl.this.getMoveFromRangeStartArray(i);
                    CTRunTrackChangeImpl.this.removeMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfMoveFromRangeStartArray();
                }
            }
            return new MoveFromRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.MOVEFROMRANGESTART$22, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTRunTrackChangeImpl.MOVEFROMRANGESTART$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMoveFromRangeStartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.MOVEFROMRANGESTART$22);
        }
    }
    
    @Override
    public void setMoveFromRangeStartArray(final CTMoveBookmark[] moveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeStartArray, CTRunTrackChangeImpl.MOVEFROMRANGESTART$22);
    }
    
    @Override
    public void setMoveFromRangeStartArray(final int i, final CTMoveBookmark moveFromRangeStart) {
        this.generatedSetterHelperImpl(moveFromRangeStart, CTRunTrackChangeImpl.MOVEFROMRANGESTART$22, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTRunTrackChangeImpl.MOVEFROMRANGESTART$22, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTRunTrackChangeImpl.MOVEFROMRANGESTART$22);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.MOVEFROMRANGESTART$22, i);
        }
    }
    
    @Override
    public List<CTMarkupRange> getMoveFromRangeEndList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MoveFromRangeEndList extends AbstractList<CTMarkupRange>
            {
                @Override
                public CTMarkupRange get(final int i) {
                    return CTRunTrackChangeImpl.this.getMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getMoveFromRangeEndArray(i);
                    CTRunTrackChangeImpl.this.setMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTRunTrackChangeImpl.this.insertNewMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getMoveFromRangeEndArray(i);
                    CTRunTrackChangeImpl.this.removeMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfMoveFromRangeEndArray();
                }
            }
            return new MoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.MOVEFROMRANGEEND$24, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTRunTrackChangeImpl.MOVEFROMRANGEEND$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMoveFromRangeEndArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.MOVEFROMRANGEEND$24);
        }
    }
    
    @Override
    public void setMoveFromRangeEndArray(final CTMarkupRange[] moveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeEndArray, CTRunTrackChangeImpl.MOVEFROMRANGEEND$24);
    }
    
    @Override
    public void setMoveFromRangeEndArray(final int i, final CTMarkupRange moveFromRangeEnd) {
        this.generatedSetterHelperImpl(moveFromRangeEnd, CTRunTrackChangeImpl.MOVEFROMRANGEEND$24, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTRunTrackChangeImpl.MOVEFROMRANGEEND$24, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTRunTrackChangeImpl.MOVEFROMRANGEEND$24);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.MOVEFROMRANGEEND$24, i);
        }
    }
    
    @Override
    public List<CTMoveBookmark> getMoveToRangeStartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MoveToRangeStartList extends AbstractList<CTMoveBookmark>
            {
                @Override
                public CTMoveBookmark get(final int i) {
                    return CTRunTrackChangeImpl.this.getMoveToRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTRunTrackChangeImpl.this.getMoveToRangeStartArray(i);
                    CTRunTrackChangeImpl.this.setMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTRunTrackChangeImpl.this.insertNewMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTRunTrackChangeImpl.this.getMoveToRangeStartArray(i);
                    CTRunTrackChangeImpl.this.removeMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfMoveToRangeStartArray();
                }
            }
            return new MoveToRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.MOVETORANGESTART$26, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTRunTrackChangeImpl.MOVETORANGESTART$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMoveToRangeStartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.MOVETORANGESTART$26);
        }
    }
    
    @Override
    public void setMoveToRangeStartArray(final CTMoveBookmark[] moveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeStartArray, CTRunTrackChangeImpl.MOVETORANGESTART$26);
    }
    
    @Override
    public void setMoveToRangeStartArray(final int i, final CTMoveBookmark moveToRangeStart) {
        this.generatedSetterHelperImpl(moveToRangeStart, CTRunTrackChangeImpl.MOVETORANGESTART$26, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTRunTrackChangeImpl.MOVETORANGESTART$26, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTRunTrackChangeImpl.MOVETORANGESTART$26);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.MOVETORANGESTART$26, i);
        }
    }
    
    @Override
    public List<CTMarkupRange> getMoveToRangeEndList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MoveToRangeEndList extends AbstractList<CTMarkupRange>
            {
                @Override
                public CTMarkupRange get(final int i) {
                    return CTRunTrackChangeImpl.this.getMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getMoveToRangeEndArray(i);
                    CTRunTrackChangeImpl.this.setMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTRunTrackChangeImpl.this.insertNewMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getMoveToRangeEndArray(i);
                    CTRunTrackChangeImpl.this.removeMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfMoveToRangeEndArray();
                }
            }
            return new MoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.MOVETORANGEEND$28, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTRunTrackChangeImpl.MOVETORANGEEND$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMoveToRangeEndArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.MOVETORANGEEND$28);
        }
    }
    
    @Override
    public void setMoveToRangeEndArray(final CTMarkupRange[] moveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeEndArray, CTRunTrackChangeImpl.MOVETORANGEEND$28);
    }
    
    @Override
    public void setMoveToRangeEndArray(final int i, final CTMarkupRange moveToRangeEnd) {
        this.generatedSetterHelperImpl(moveToRangeEnd, CTRunTrackChangeImpl.MOVETORANGEEND$28, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTRunTrackChangeImpl.MOVETORANGEEND$28, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTRunTrackChangeImpl.MOVETORANGEEND$28);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.MOVETORANGEEND$28, i);
        }
    }
    
    @Override
    public List<CTMarkupRange> getCommentRangeStartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CommentRangeStartList extends AbstractList<CTMarkupRange>
            {
                @Override
                public CTMarkupRange get(final int i) {
                    return CTRunTrackChangeImpl.this.getCommentRangeStartArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getCommentRangeStartArray(i);
                    CTRunTrackChangeImpl.this.setCommentRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTRunTrackChangeImpl.this.insertNewCommentRangeStart(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getCommentRangeStartArray(i);
                    CTRunTrackChangeImpl.this.removeCommentRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCommentRangeStartArray();
                }
            }
            return new CommentRangeStartList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeStartArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.COMMENTRANGESTART$30, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTRunTrackChangeImpl.COMMENTRANGESTART$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCommentRangeStartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.COMMENTRANGESTART$30);
        }
    }
    
    @Override
    public void setCommentRangeStartArray(final CTMarkupRange[] commentRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeStartArray, CTRunTrackChangeImpl.COMMENTRANGESTART$30);
    }
    
    @Override
    public void setCommentRangeStartArray(final int i, final CTMarkupRange commentRangeStart) {
        this.generatedSetterHelperImpl(commentRangeStart, CTRunTrackChangeImpl.COMMENTRANGESTART$30, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTRunTrackChangeImpl.COMMENTRANGESTART$30, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTRunTrackChangeImpl.COMMENTRANGESTART$30);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.COMMENTRANGESTART$30, i);
        }
    }
    
    @Override
    public List<CTMarkupRange> getCommentRangeEndList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CommentRangeEndList extends AbstractList<CTMarkupRange>
            {
                @Override
                public CTMarkupRange get(final int i) {
                    return CTRunTrackChangeImpl.this.getCommentRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getCommentRangeEndArray(i);
                    CTRunTrackChangeImpl.this.setCommentRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTRunTrackChangeImpl.this.insertNewCommentRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTRunTrackChangeImpl.this.getCommentRangeEndArray(i);
                    CTRunTrackChangeImpl.this.removeCommentRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCommentRangeEndArray();
                }
            }
            return new CommentRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeEndArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.COMMENTRANGEEND$32, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTRunTrackChangeImpl.COMMENTRANGEEND$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCommentRangeEndArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.COMMENTRANGEEND$32);
        }
    }
    
    @Override
    public void setCommentRangeEndArray(final CTMarkupRange[] commentRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeEndArray, CTRunTrackChangeImpl.COMMENTRANGEEND$32);
    }
    
    @Override
    public void setCommentRangeEndArray(final int i, final CTMarkupRange commentRangeEnd) {
        this.generatedSetterHelperImpl(commentRangeEnd, CTRunTrackChangeImpl.COMMENTRANGEEND$32, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTRunTrackChangeImpl.COMMENTRANGEEND$32, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTRunTrackChangeImpl.COMMENTRANGEEND$32);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.COMMENTRANGEEND$32, i);
        }
    }
    
    @Override
    public List<CTTrackChange> getCustomXmlInsRangeStartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlInsRangeStartList extends AbstractList<CTTrackChange>
            {
                @Override
                public CTTrackChange get(final int i) {
                    return CTRunTrackChangeImpl.this.getCustomXmlInsRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTRunTrackChangeImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTRunTrackChangeImpl.this.setCustomXmlInsRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTRunTrackChangeImpl.this.insertNewCustomXmlInsRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTRunTrackChangeImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTRunTrackChangeImpl.this.removeCustomXmlInsRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCustomXmlInsRangeStartArray();
                }
            }
            return new CustomXmlInsRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlInsRangeStartArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.CUSTOMXMLINSRANGESTART$34, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlInsRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTRunTrackChangeImpl.CUSTOMXMLINSRANGESTART$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustomXmlInsRangeStartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.CUSTOMXMLINSRANGESTART$34);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final CTTrackChange[] customXmlInsRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeStartArray, CTRunTrackChangeImpl.CUSTOMXMLINSRANGESTART$34);
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final int i, final CTTrackChange customXmlInsRangeStart) {
        this.generatedSetterHelperImpl(customXmlInsRangeStart, CTRunTrackChangeImpl.CUSTOMXMLINSRANGESTART$34, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTRunTrackChangeImpl.CUSTOMXMLINSRANGESTART$34, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlInsRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTRunTrackChangeImpl.CUSTOMXMLINSRANGESTART$34);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.CUSTOMXMLINSRANGESTART$34, i);
        }
    }
    
    @Override
    public List<CTMarkup> getCustomXmlInsRangeEndList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlInsRangeEndList extends AbstractList<CTMarkup>
            {
                @Override
                public CTMarkup get(final int i) {
                    return CTRunTrackChangeImpl.this.getCustomXmlInsRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTRunTrackChangeImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTRunTrackChangeImpl.this.setCustomXmlInsRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTRunTrackChangeImpl.this.insertNewCustomXmlInsRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTRunTrackChangeImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTRunTrackChangeImpl.this.removeCustomXmlInsRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCustomXmlInsRangeEndArray();
                }
            }
            return new CustomXmlInsRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlInsRangeEndArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.CUSTOMXMLINSRANGEEND$36, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlInsRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTRunTrackChangeImpl.CUSTOMXMLINSRANGEEND$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustomXmlInsRangeEndArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.CUSTOMXMLINSRANGEEND$36);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final CTMarkup[] customXmlInsRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeEndArray, CTRunTrackChangeImpl.CUSTOMXMLINSRANGEEND$36);
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final int i, final CTMarkup customXmlInsRangeEnd) {
        this.generatedSetterHelperImpl(customXmlInsRangeEnd, CTRunTrackChangeImpl.CUSTOMXMLINSRANGEEND$36, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTRunTrackChangeImpl.CUSTOMXMLINSRANGEEND$36, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlInsRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTRunTrackChangeImpl.CUSTOMXMLINSRANGEEND$36);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.CUSTOMXMLINSRANGEEND$36, i);
        }
    }
    
    @Override
    public List<CTTrackChange> getCustomXmlDelRangeStartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlDelRangeStartList extends AbstractList<CTTrackChange>
            {
                @Override
                public CTTrackChange get(final int i) {
                    return CTRunTrackChangeImpl.this.getCustomXmlDelRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTRunTrackChangeImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTRunTrackChangeImpl.this.setCustomXmlDelRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTRunTrackChangeImpl.this.insertNewCustomXmlDelRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTRunTrackChangeImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTRunTrackChangeImpl.this.removeCustomXmlDelRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCustomXmlDelRangeStartArray();
                }
            }
            return new CustomXmlDelRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlDelRangeStartArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.CUSTOMXMLDELRANGESTART$38, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlDelRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTRunTrackChangeImpl.CUSTOMXMLDELRANGESTART$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustomXmlDelRangeStartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.CUSTOMXMLDELRANGESTART$38);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final CTTrackChange[] customXmlDelRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeStartArray, CTRunTrackChangeImpl.CUSTOMXMLDELRANGESTART$38);
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final int i, final CTTrackChange customXmlDelRangeStart) {
        this.generatedSetterHelperImpl(customXmlDelRangeStart, CTRunTrackChangeImpl.CUSTOMXMLDELRANGESTART$38, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTRunTrackChangeImpl.CUSTOMXMLDELRANGESTART$38, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlDelRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTRunTrackChangeImpl.CUSTOMXMLDELRANGESTART$38);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.CUSTOMXMLDELRANGESTART$38, i);
        }
    }
    
    @Override
    public List<CTMarkup> getCustomXmlDelRangeEndList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlDelRangeEndList extends AbstractList<CTMarkup>
            {
                @Override
                public CTMarkup get(final int i) {
                    return CTRunTrackChangeImpl.this.getCustomXmlDelRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTRunTrackChangeImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTRunTrackChangeImpl.this.setCustomXmlDelRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTRunTrackChangeImpl.this.insertNewCustomXmlDelRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTRunTrackChangeImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTRunTrackChangeImpl.this.removeCustomXmlDelRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCustomXmlDelRangeEndArray();
                }
            }
            return new CustomXmlDelRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlDelRangeEndArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.CUSTOMXMLDELRANGEEND$40, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlDelRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTRunTrackChangeImpl.CUSTOMXMLDELRANGEEND$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustomXmlDelRangeEndArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.CUSTOMXMLDELRANGEEND$40);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final CTMarkup[] customXmlDelRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeEndArray, CTRunTrackChangeImpl.CUSTOMXMLDELRANGEEND$40);
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final int i, final CTMarkup customXmlDelRangeEnd) {
        this.generatedSetterHelperImpl(customXmlDelRangeEnd, CTRunTrackChangeImpl.CUSTOMXMLDELRANGEEND$40, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTRunTrackChangeImpl.CUSTOMXMLDELRANGEEND$40, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlDelRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTRunTrackChangeImpl.CUSTOMXMLDELRANGEEND$40);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.CUSTOMXMLDELRANGEEND$40, i);
        }
    }
    
    @Override
    public List<CTTrackChange> getCustomXmlMoveFromRangeStartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlMoveFromRangeStartList extends AbstractList<CTTrackChange>
            {
                @Override
                public CTTrackChange get(final int i) {
                    return CTRunTrackChangeImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTRunTrackChangeImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTRunTrackChangeImpl.this.setCustomXmlMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTRunTrackChangeImpl.this.insertNewCustomXmlMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTRunTrackChangeImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTRunTrackChangeImpl.this.removeCustomXmlMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCustomXmlMoveFromRangeStartArray();
                }
            }
            return new CustomXmlMoveFromRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGESTART$42, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustomXmlMoveFromRangeStartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGESTART$42);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final CTTrackChange[] customXmlMoveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeStartArray, CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGESTART$42);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final int i, final CTTrackChange customXmlMoveFromRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeStart, CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGESTART$42);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i);
        }
    }
    
    @Override
    public List<CTMarkup> getCustomXmlMoveFromRangeEndList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlMoveFromRangeEndList extends AbstractList<CTMarkup>
            {
                @Override
                public CTMarkup get(final int i) {
                    return CTRunTrackChangeImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTRunTrackChangeImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTRunTrackChangeImpl.this.setCustomXmlMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTRunTrackChangeImpl.this.insertNewCustomXmlMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTRunTrackChangeImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTRunTrackChangeImpl.this.removeCustomXmlMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCustomXmlMoveFromRangeEndArray();
                }
            }
            return new CustomXmlMoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGEEND$44, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustomXmlMoveFromRangeEndArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGEEND$44);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final CTMarkup[] customXmlMoveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeEndArray, CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGEEND$44);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final int i, final CTMarkup customXmlMoveFromRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeEnd, CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGEEND$44);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i);
        }
    }
    
    @Override
    public List<CTTrackChange> getCustomXmlMoveToRangeStartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlMoveToRangeStartList extends AbstractList<CTTrackChange>
            {
                @Override
                public CTTrackChange get(final int i) {
                    return CTRunTrackChangeImpl.this.getCustomXmlMoveToRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTRunTrackChangeImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTRunTrackChangeImpl.this.setCustomXmlMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTRunTrackChangeImpl.this.insertNewCustomXmlMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTRunTrackChangeImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTRunTrackChangeImpl.this.removeCustomXmlMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCustomXmlMoveToRangeStartArray();
                }
            }
            return new CustomXmlMoveToRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGESTART$46, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGESTART$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustomXmlMoveToRangeStartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGESTART$46);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final CTTrackChange[] customXmlMoveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeStartArray, CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGESTART$46);
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final int i, final CTTrackChange customXmlMoveToRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeStart, CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGESTART$46, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGESTART$46, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGESTART$46);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGESTART$46, i);
        }
    }
    
    @Override
    public List<CTMarkup> getCustomXmlMoveToRangeEndList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlMoveToRangeEndList extends AbstractList<CTMarkup>
            {
                @Override
                public CTMarkup get(final int i) {
                    return CTRunTrackChangeImpl.this.getCustomXmlMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTRunTrackChangeImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTRunTrackChangeImpl.this.setCustomXmlMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTRunTrackChangeImpl.this.insertNewCustomXmlMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTRunTrackChangeImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTRunTrackChangeImpl.this.removeCustomXmlMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfCustomXmlMoveToRangeEndArray();
                }
            }
            return new CustomXmlMoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGEEND$48, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGEEND$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustomXmlMoveToRangeEndArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGEEND$48);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final CTMarkup[] customXmlMoveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeEndArray, CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGEEND$48);
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final int i, final CTMarkup customXmlMoveToRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeEnd, CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGEEND$48, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGEEND$48, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGEEND$48);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.CUSTOMXMLMOVETORANGEEND$48, i);
        }
    }
    
    @Override
    public List<CTRunTrackChange> getInsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class InsList extends AbstractList<CTRunTrackChange>
            {
                @Override
                public CTRunTrackChange get(final int i) {
                    return CTRunTrackChangeImpl.this.getInsArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTRunTrackChangeImpl.this.getInsArray(i);
                    CTRunTrackChangeImpl.this.setInsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTRunTrackChangeImpl.this.insertNewIns(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTRunTrackChangeImpl.this.getInsArray(i);
                    CTRunTrackChangeImpl.this.removeIns(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfInsArray();
                }
            }
            return new InsList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getInsArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.INS$50, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getInsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTRunTrackChangeImpl.INS$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfInsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.INS$50);
        }
    }
    
    @Override
    public void setInsArray(final CTRunTrackChange[] insArray) {
        this.check_orphaned();
        this.arraySetterHelper(insArray, CTRunTrackChangeImpl.INS$50);
    }
    
    @Override
    public void setInsArray(final int i, final CTRunTrackChange ins) {
        this.generatedSetterHelperImpl(ins, CTRunTrackChangeImpl.INS$50, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTRunTrackChangeImpl.INS$50, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTRunTrackChangeImpl.INS$50);
            return target;
        }
    }
    
    @Override
    public void removeIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.INS$50, i);
        }
    }
    
    @Override
    public List<CTRunTrackChange> getDelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DelList extends AbstractList<CTRunTrackChange>
            {
                @Override
                public CTRunTrackChange get(final int i) {
                    return CTRunTrackChangeImpl.this.getDelArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTRunTrackChangeImpl.this.getDelArray(i);
                    CTRunTrackChangeImpl.this.setDelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTRunTrackChangeImpl.this.insertNewDel(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTRunTrackChangeImpl.this.getDelArray(i);
                    CTRunTrackChangeImpl.this.removeDel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfDelArray();
                }
            }
            return new DelList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getDelArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.DEL$52, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getDelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTRunTrackChangeImpl.DEL$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDelArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.DEL$52);
        }
    }
    
    @Override
    public void setDelArray(final CTRunTrackChange[] delArray) {
        this.check_orphaned();
        this.arraySetterHelper(delArray, CTRunTrackChangeImpl.DEL$52);
    }
    
    @Override
    public void setDelArray(final int i, final CTRunTrackChange del) {
        this.generatedSetterHelperImpl(del, CTRunTrackChangeImpl.DEL$52, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTRunTrackChangeImpl.DEL$52, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTRunTrackChangeImpl.DEL$52);
            return target;
        }
    }
    
    @Override
    public void removeDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.DEL$52, i);
        }
    }
    
    @Override
    public List<CTRunTrackChange> getMoveFromList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MoveFromList extends AbstractList<CTRunTrackChange>
            {
                @Override
                public CTRunTrackChange get(final int i) {
                    return CTRunTrackChangeImpl.this.getMoveFromArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTRunTrackChangeImpl.this.getMoveFromArray(i);
                    CTRunTrackChangeImpl.this.setMoveFromArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTRunTrackChangeImpl.this.insertNewMoveFrom(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTRunTrackChangeImpl.this.getMoveFromArray(i);
                    CTRunTrackChangeImpl.this.removeMoveFrom(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfMoveFromArray();
                }
            }
            return new MoveFromList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveFromArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.MOVEFROM$54, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveFromArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTRunTrackChangeImpl.MOVEFROM$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMoveFromArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.MOVEFROM$54);
        }
    }
    
    @Override
    public void setMoveFromArray(final CTRunTrackChange[] moveFromArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromArray, CTRunTrackChangeImpl.MOVEFROM$54);
    }
    
    @Override
    public void setMoveFromArray(final int i, final CTRunTrackChange moveFrom) {
        this.generatedSetterHelperImpl(moveFrom, CTRunTrackChangeImpl.MOVEFROM$54, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTRunTrackChangeImpl.MOVEFROM$54, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTRunTrackChangeImpl.MOVEFROM$54);
            return target;
        }
    }
    
    @Override
    public void removeMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.MOVEFROM$54, i);
        }
    }
    
    @Override
    public List<CTRunTrackChange> getMoveToList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MoveToList extends AbstractList<CTRunTrackChange>
            {
                @Override
                public CTRunTrackChange get(final int i) {
                    return CTRunTrackChangeImpl.this.getMoveToArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTRunTrackChangeImpl.this.getMoveToArray(i);
                    CTRunTrackChangeImpl.this.setMoveToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTRunTrackChangeImpl.this.insertNewMoveTo(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTRunTrackChangeImpl.this.getMoveToArray(i);
                    CTRunTrackChangeImpl.this.removeMoveTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfMoveToArray();
                }
            }
            return new MoveToList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveToArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.MOVETO$56, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTRunTrackChangeImpl.MOVETO$56, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMoveToArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.MOVETO$56);
        }
    }
    
    @Override
    public void setMoveToArray(final CTRunTrackChange[] moveToArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToArray, CTRunTrackChangeImpl.MOVETO$56);
    }
    
    @Override
    public void setMoveToArray(final int i, final CTRunTrackChange moveTo) {
        this.generatedSetterHelperImpl(moveTo, CTRunTrackChangeImpl.MOVETO$56, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTRunTrackChangeImpl.MOVETO$56, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTRunTrackChangeImpl.MOVETO$56);
            return target;
        }
    }
    
    @Override
    public void removeMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.MOVETO$56, i);
        }
    }
    
    @Override
    public List<CTOMathPara> getOMathParaList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OMathParaList extends AbstractList<CTOMathPara>
            {
                @Override
                public CTOMathPara get(final int i) {
                    return CTRunTrackChangeImpl.this.getOMathParaArray(i);
                }
                
                @Override
                public CTOMathPara set(final int i, final CTOMathPara o) {
                    final CTOMathPara old = CTRunTrackChangeImpl.this.getOMathParaArray(i);
                    CTRunTrackChangeImpl.this.setOMathParaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMathPara o) {
                    CTRunTrackChangeImpl.this.insertNewOMathPara(i).set(o);
                }
                
                @Override
                public CTOMathPara remove(final int i) {
                    final CTOMathPara old = CTRunTrackChangeImpl.this.getOMathParaArray(i);
                    CTRunTrackChangeImpl.this.removeOMathPara(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfOMathParaArray();
                }
            }
            return new OMathParaList();
        }
    }
    
    @Override
    public CTOMathPara[] getOMathParaArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.OMATHPARA$58, new CTOMathPara[0]);
    }
    
    @Override
    public CTOMathPara getOMathParaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().find_element_user(CTRunTrackChangeImpl.OMATHPARA$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOMathParaArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.OMATHPARA$58);
        }
    }
    
    @Override
    public void setOMathParaArray(final CTOMathPara[] oMathParaArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathParaArray, CTRunTrackChangeImpl.OMATHPARA$58);
    }
    
    @Override
    public void setOMathParaArray(final int i, final CTOMathPara oMathPara) {
        this.generatedSetterHelperImpl(oMathPara, CTRunTrackChangeImpl.OMATHPARA$58, i, (short)2);
    }
    
    @Override
    public CTOMathPara insertNewOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().insert_element_user(CTRunTrackChangeImpl.OMATHPARA$58, i);
            return target;
        }
    }
    
    @Override
    public CTOMathPara addNewOMathPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().add_element_user(CTRunTrackChangeImpl.OMATHPARA$58);
            return target;
        }
    }
    
    @Override
    public void removeOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.OMATHPARA$58, i);
        }
    }
    
    @Override
    public List<CTOMath> getOMathList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OMathList extends AbstractList<CTOMath>
            {
                @Override
                public CTOMath get(final int i) {
                    return CTRunTrackChangeImpl.this.getOMathArray(i);
                }
                
                @Override
                public CTOMath set(final int i, final CTOMath o) {
                    final CTOMath old = CTRunTrackChangeImpl.this.getOMathArray(i);
                    CTRunTrackChangeImpl.this.setOMathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMath o) {
                    CTRunTrackChangeImpl.this.insertNewOMath(i).set(o);
                }
                
                @Override
                public CTOMath remove(final int i) {
                    final CTOMath old = CTRunTrackChangeImpl.this.getOMathArray(i);
                    CTRunTrackChangeImpl.this.removeOMath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfOMathArray();
                }
            }
            return new OMathList();
        }
    }
    
    @Override
    public CTOMath[] getOMathArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.OMATH$60, new CTOMath[0]);
    }
    
    @Override
    public CTOMath getOMathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().find_element_user(CTRunTrackChangeImpl.OMATH$60, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOMathArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.OMATH$60);
        }
    }
    
    @Override
    public void setOMathArray(final CTOMath[] oMathArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathArray, CTRunTrackChangeImpl.OMATH$60);
    }
    
    @Override
    public void setOMathArray(final int i, final CTOMath oMath) {
        this.generatedSetterHelperImpl(oMath, CTRunTrackChangeImpl.OMATH$60, i, (short)2);
    }
    
    @Override
    public CTOMath insertNewOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().insert_element_user(CTRunTrackChangeImpl.OMATH$60, i);
            return target;
        }
    }
    
    @Override
    public CTOMath addNewOMath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().add_element_user(CTRunTrackChangeImpl.OMATH$60);
            return target;
        }
    }
    
    @Override
    public void removeOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.OMATH$60, i);
        }
    }
    
    @Override
    public List<CTAcc> getAccList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AccList extends AbstractList<CTAcc>
            {
                @Override
                public CTAcc get(final int i) {
                    return CTRunTrackChangeImpl.this.getAccArray(i);
                }
                
                @Override
                public CTAcc set(final int i, final CTAcc o) {
                    final CTAcc old = CTRunTrackChangeImpl.this.getAccArray(i);
                    CTRunTrackChangeImpl.this.setAccArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAcc o) {
                    CTRunTrackChangeImpl.this.insertNewAcc(i).set((XmlObject)o);
                }
                
                @Override
                public CTAcc remove(final int i) {
                    final CTAcc old = CTRunTrackChangeImpl.this.getAccArray(i);
                    CTRunTrackChangeImpl.this.removeAcc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfAccArray();
                }
            }
            return new AccList();
        }
    }
    
    @Override
    public CTAcc[] getAccArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.ACC$62, new CTAcc[0]);
    }
    
    @Override
    public CTAcc getAccArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAcc target = null;
            target = (CTAcc)this.get_store().find_element_user(CTRunTrackChangeImpl.ACC$62, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAccArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.ACC$62);
        }
    }
    
    @Override
    public void setAccArray(final CTAcc[] accArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])accArray, CTRunTrackChangeImpl.ACC$62);
    }
    
    @Override
    public void setAccArray(final int i, final CTAcc acc) {
        this.generatedSetterHelperImpl((XmlObject)acc, CTRunTrackChangeImpl.ACC$62, i, (short)2);
    }
    
    @Override
    public CTAcc insertNewAcc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAcc target = null;
            target = (CTAcc)this.get_store().insert_element_user(CTRunTrackChangeImpl.ACC$62, i);
            return target;
        }
    }
    
    @Override
    public CTAcc addNewAcc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAcc target = null;
            target = (CTAcc)this.get_store().add_element_user(CTRunTrackChangeImpl.ACC$62);
            return target;
        }
    }
    
    @Override
    public void removeAcc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.ACC$62, i);
        }
    }
    
    @Override
    public List<CTBar> getBarList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BarList extends AbstractList<CTBar>
            {
                @Override
                public CTBar get(final int i) {
                    return CTRunTrackChangeImpl.this.getBarArray(i);
                }
                
                @Override
                public CTBar set(final int i, final CTBar o) {
                    final CTBar old = CTRunTrackChangeImpl.this.getBarArray(i);
                    CTRunTrackChangeImpl.this.setBarArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBar o) {
                    CTRunTrackChangeImpl.this.insertNewBar(i).set((XmlObject)o);
                }
                
                @Override
                public CTBar remove(final int i) {
                    final CTBar old = CTRunTrackChangeImpl.this.getBarArray(i);
                    CTRunTrackChangeImpl.this.removeBar(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfBarArray();
                }
            }
            return new BarList();
        }
    }
    
    @Override
    public CTBar[] getBarArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.BAR$64, new CTBar[0]);
    }
    
    @Override
    public CTBar getBarArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBar target = null;
            target = (CTBar)this.get_store().find_element_user(CTRunTrackChangeImpl.BAR$64, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBarArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.BAR$64);
        }
    }
    
    @Override
    public void setBarArray(final CTBar[] barArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])barArray, CTRunTrackChangeImpl.BAR$64);
    }
    
    @Override
    public void setBarArray(final int i, final CTBar bar) {
        this.generatedSetterHelperImpl((XmlObject)bar, CTRunTrackChangeImpl.BAR$64, i, (short)2);
    }
    
    @Override
    public CTBar insertNewBar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBar target = null;
            target = (CTBar)this.get_store().insert_element_user(CTRunTrackChangeImpl.BAR$64, i);
            return target;
        }
    }
    
    @Override
    public CTBar addNewBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBar target = null;
            target = (CTBar)this.get_store().add_element_user(CTRunTrackChangeImpl.BAR$64);
            return target;
        }
    }
    
    @Override
    public void removeBar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.BAR$64, i);
        }
    }
    
    @Override
    public List<CTBox> getBoxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BoxList extends AbstractList<CTBox>
            {
                @Override
                public CTBox get(final int i) {
                    return CTRunTrackChangeImpl.this.getBoxArray(i);
                }
                
                @Override
                public CTBox set(final int i, final CTBox o) {
                    final CTBox old = CTRunTrackChangeImpl.this.getBoxArray(i);
                    CTRunTrackChangeImpl.this.setBoxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBox o) {
                    CTRunTrackChangeImpl.this.insertNewBox(i).set((XmlObject)o);
                }
                
                @Override
                public CTBox remove(final int i) {
                    final CTBox old = CTRunTrackChangeImpl.this.getBoxArray(i);
                    CTRunTrackChangeImpl.this.removeBox(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfBoxArray();
                }
            }
            return new BoxList();
        }
    }
    
    @Override
    public CTBox[] getBoxArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.BOX$66, new CTBox[0]);
    }
    
    @Override
    public CTBox getBoxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBox target = null;
            target = (CTBox)this.get_store().find_element_user(CTRunTrackChangeImpl.BOX$66, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBoxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.BOX$66);
        }
    }
    
    @Override
    public void setBoxArray(final CTBox[] boxArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])boxArray, CTRunTrackChangeImpl.BOX$66);
    }
    
    @Override
    public void setBoxArray(final int i, final CTBox box) {
        this.generatedSetterHelperImpl((XmlObject)box, CTRunTrackChangeImpl.BOX$66, i, (short)2);
    }
    
    @Override
    public CTBox insertNewBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBox target = null;
            target = (CTBox)this.get_store().insert_element_user(CTRunTrackChangeImpl.BOX$66, i);
            return target;
        }
    }
    
    @Override
    public CTBox addNewBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBox target = null;
            target = (CTBox)this.get_store().add_element_user(CTRunTrackChangeImpl.BOX$66);
            return target;
        }
    }
    
    @Override
    public void removeBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.BOX$66, i);
        }
    }
    
    @Override
    public List<CTBorderBox> getBorderBoxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BorderBoxList extends AbstractList<CTBorderBox>
            {
                @Override
                public CTBorderBox get(final int i) {
                    return CTRunTrackChangeImpl.this.getBorderBoxArray(i);
                }
                
                @Override
                public CTBorderBox set(final int i, final CTBorderBox o) {
                    final CTBorderBox old = CTRunTrackChangeImpl.this.getBorderBoxArray(i);
                    CTRunTrackChangeImpl.this.setBorderBoxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorderBox o) {
                    CTRunTrackChangeImpl.this.insertNewBorderBox(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorderBox remove(final int i) {
                    final CTBorderBox old = CTRunTrackChangeImpl.this.getBorderBoxArray(i);
                    CTRunTrackChangeImpl.this.removeBorderBox(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfBorderBoxArray();
                }
            }
            return new BorderBoxList();
        }
    }
    
    @Override
    public CTBorderBox[] getBorderBoxArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.BORDERBOX$68, new CTBorderBox[0]);
    }
    
    @Override
    public CTBorderBox getBorderBoxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderBox target = null;
            target = (CTBorderBox)this.get_store().find_element_user(CTRunTrackChangeImpl.BORDERBOX$68, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBorderBoxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.BORDERBOX$68);
        }
    }
    
    @Override
    public void setBorderBoxArray(final CTBorderBox[] borderBoxArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderBoxArray, CTRunTrackChangeImpl.BORDERBOX$68);
    }
    
    @Override
    public void setBorderBoxArray(final int i, final CTBorderBox borderBox) {
        this.generatedSetterHelperImpl((XmlObject)borderBox, CTRunTrackChangeImpl.BORDERBOX$68, i, (short)2);
    }
    
    @Override
    public CTBorderBox insertNewBorderBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderBox target = null;
            target = (CTBorderBox)this.get_store().insert_element_user(CTRunTrackChangeImpl.BORDERBOX$68, i);
            return target;
        }
    }
    
    @Override
    public CTBorderBox addNewBorderBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderBox target = null;
            target = (CTBorderBox)this.get_store().add_element_user(CTRunTrackChangeImpl.BORDERBOX$68);
            return target;
        }
    }
    
    @Override
    public void removeBorderBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.BORDERBOX$68, i);
        }
    }
    
    @Override
    public List<CTD> getDList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DList extends AbstractList<CTD>
            {
                @Override
                public CTD get(final int i) {
                    return CTRunTrackChangeImpl.this.getDArray(i);
                }
                
                @Override
                public CTD set(final int i, final CTD o) {
                    final CTD old = CTRunTrackChangeImpl.this.getDArray(i);
                    CTRunTrackChangeImpl.this.setDArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTD o) {
                    CTRunTrackChangeImpl.this.insertNewD(i).set((XmlObject)o);
                }
                
                @Override
                public CTD remove(final int i) {
                    final CTD old = CTRunTrackChangeImpl.this.getDArray(i);
                    CTRunTrackChangeImpl.this.removeD(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfDArray();
                }
            }
            return new DList();
        }
    }
    
    @Override
    public CTD[] getDArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.D$70, new CTD[0]);
    }
    
    @Override
    public CTD getDArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTD target = null;
            target = (CTD)this.get_store().find_element_user(CTRunTrackChangeImpl.D$70, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.D$70);
        }
    }
    
    @Override
    public void setDArray(final CTD[] dArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])dArray, CTRunTrackChangeImpl.D$70);
    }
    
    @Override
    public void setDArray(final int i, final CTD d) {
        this.generatedSetterHelperImpl((XmlObject)d, CTRunTrackChangeImpl.D$70, i, (short)2);
    }
    
    @Override
    public CTD insertNewD(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTD target = null;
            target = (CTD)this.get_store().insert_element_user(CTRunTrackChangeImpl.D$70, i);
            return target;
        }
    }
    
    @Override
    public CTD addNewD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTD target = null;
            target = (CTD)this.get_store().add_element_user(CTRunTrackChangeImpl.D$70);
            return target;
        }
    }
    
    @Override
    public void removeD(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.D$70, i);
        }
    }
    
    @Override
    public List<CTEqArr> getEqArrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EqArrList extends AbstractList<CTEqArr>
            {
                @Override
                public CTEqArr get(final int i) {
                    return CTRunTrackChangeImpl.this.getEqArrArray(i);
                }
                
                @Override
                public CTEqArr set(final int i, final CTEqArr o) {
                    final CTEqArr old = CTRunTrackChangeImpl.this.getEqArrArray(i);
                    CTRunTrackChangeImpl.this.setEqArrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEqArr o) {
                    CTRunTrackChangeImpl.this.insertNewEqArr(i).set((XmlObject)o);
                }
                
                @Override
                public CTEqArr remove(final int i) {
                    final CTEqArr old = CTRunTrackChangeImpl.this.getEqArrArray(i);
                    CTRunTrackChangeImpl.this.removeEqArr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfEqArrArray();
                }
            }
            return new EqArrList();
        }
    }
    
    @Override
    public CTEqArr[] getEqArrArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.EQARR$72, new CTEqArr[0]);
    }
    
    @Override
    public CTEqArr getEqArrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEqArr target = null;
            target = (CTEqArr)this.get_store().find_element_user(CTRunTrackChangeImpl.EQARR$72, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEqArrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.EQARR$72);
        }
    }
    
    @Override
    public void setEqArrArray(final CTEqArr[] eqArrArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])eqArrArray, CTRunTrackChangeImpl.EQARR$72);
    }
    
    @Override
    public void setEqArrArray(final int i, final CTEqArr eqArr) {
        this.generatedSetterHelperImpl((XmlObject)eqArr, CTRunTrackChangeImpl.EQARR$72, i, (short)2);
    }
    
    @Override
    public CTEqArr insertNewEqArr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEqArr target = null;
            target = (CTEqArr)this.get_store().insert_element_user(CTRunTrackChangeImpl.EQARR$72, i);
            return target;
        }
    }
    
    @Override
    public CTEqArr addNewEqArr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEqArr target = null;
            target = (CTEqArr)this.get_store().add_element_user(CTRunTrackChangeImpl.EQARR$72);
            return target;
        }
    }
    
    @Override
    public void removeEqArr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.EQARR$72, i);
        }
    }
    
    @Override
    public List<CTF> getFList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FList extends AbstractList<CTF>
            {
                @Override
                public CTF get(final int i) {
                    return CTRunTrackChangeImpl.this.getFArray(i);
                }
                
                @Override
                public CTF set(final int i, final CTF o) {
                    final CTF old = CTRunTrackChangeImpl.this.getFArray(i);
                    CTRunTrackChangeImpl.this.setFArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTF o) {
                    CTRunTrackChangeImpl.this.insertNewF(i).set((XmlObject)o);
                }
                
                @Override
                public CTF remove(final int i) {
                    final CTF old = CTRunTrackChangeImpl.this.getFArray(i);
                    CTRunTrackChangeImpl.this.removeF(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfFArray();
                }
            }
            return new FList();
        }
    }
    
    @Override
    public CTF[] getFArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.F$74, new CTF[0]);
    }
    
    @Override
    public CTF getFArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTF target = null;
            target = (CTF)this.get_store().find_element_user(CTRunTrackChangeImpl.F$74, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.F$74);
        }
    }
    
    @Override
    public void setFArray(final CTF[] fArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])fArray, CTRunTrackChangeImpl.F$74);
    }
    
    @Override
    public void setFArray(final int i, final CTF f) {
        this.generatedSetterHelperImpl((XmlObject)f, CTRunTrackChangeImpl.F$74, i, (short)2);
    }
    
    @Override
    public CTF insertNewF(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTF target = null;
            target = (CTF)this.get_store().insert_element_user(CTRunTrackChangeImpl.F$74, i);
            return target;
        }
    }
    
    @Override
    public CTF addNewF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTF target = null;
            target = (CTF)this.get_store().add_element_user(CTRunTrackChangeImpl.F$74);
            return target;
        }
    }
    
    @Override
    public void removeF(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.F$74, i);
        }
    }
    
    @Override
    public List<CTFunc> getFuncList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FuncList extends AbstractList<CTFunc>
            {
                @Override
                public CTFunc get(final int i) {
                    return CTRunTrackChangeImpl.this.getFuncArray(i);
                }
                
                @Override
                public CTFunc set(final int i, final CTFunc o) {
                    final CTFunc old = CTRunTrackChangeImpl.this.getFuncArray(i);
                    CTRunTrackChangeImpl.this.setFuncArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFunc o) {
                    CTRunTrackChangeImpl.this.insertNewFunc(i).set((XmlObject)o);
                }
                
                @Override
                public CTFunc remove(final int i) {
                    final CTFunc old = CTRunTrackChangeImpl.this.getFuncArray(i);
                    CTRunTrackChangeImpl.this.removeFunc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfFuncArray();
                }
            }
            return new FuncList();
        }
    }
    
    @Override
    public CTFunc[] getFuncArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.FUNC$76, new CTFunc[0]);
    }
    
    @Override
    public CTFunc getFuncArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFunc target = null;
            target = (CTFunc)this.get_store().find_element_user(CTRunTrackChangeImpl.FUNC$76, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFuncArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.FUNC$76);
        }
    }
    
    @Override
    public void setFuncArray(final CTFunc[] funcArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])funcArray, CTRunTrackChangeImpl.FUNC$76);
    }
    
    @Override
    public void setFuncArray(final int i, final CTFunc func) {
        this.generatedSetterHelperImpl((XmlObject)func, CTRunTrackChangeImpl.FUNC$76, i, (short)2);
    }
    
    @Override
    public CTFunc insertNewFunc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFunc target = null;
            target = (CTFunc)this.get_store().insert_element_user(CTRunTrackChangeImpl.FUNC$76, i);
            return target;
        }
    }
    
    @Override
    public CTFunc addNewFunc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFunc target = null;
            target = (CTFunc)this.get_store().add_element_user(CTRunTrackChangeImpl.FUNC$76);
            return target;
        }
    }
    
    @Override
    public void removeFunc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.FUNC$76, i);
        }
    }
    
    @Override
    public List<CTGroupChr> getGroupChrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GroupChrList extends AbstractList<CTGroupChr>
            {
                @Override
                public CTGroupChr get(final int i) {
                    return CTRunTrackChangeImpl.this.getGroupChrArray(i);
                }
                
                @Override
                public CTGroupChr set(final int i, final CTGroupChr o) {
                    final CTGroupChr old = CTRunTrackChangeImpl.this.getGroupChrArray(i);
                    CTRunTrackChangeImpl.this.setGroupChrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGroupChr o) {
                    CTRunTrackChangeImpl.this.insertNewGroupChr(i).set((XmlObject)o);
                }
                
                @Override
                public CTGroupChr remove(final int i) {
                    final CTGroupChr old = CTRunTrackChangeImpl.this.getGroupChrArray(i);
                    CTRunTrackChangeImpl.this.removeGroupChr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfGroupChrArray();
                }
            }
            return new GroupChrList();
        }
    }
    
    @Override
    public CTGroupChr[] getGroupChrArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.GROUPCHR$78, new CTGroupChr[0]);
    }
    
    @Override
    public CTGroupChr getGroupChrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupChr target = null;
            target = (CTGroupChr)this.get_store().find_element_user(CTRunTrackChangeImpl.GROUPCHR$78, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGroupChrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.GROUPCHR$78);
        }
    }
    
    @Override
    public void setGroupChrArray(final CTGroupChr[] groupChrArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])groupChrArray, CTRunTrackChangeImpl.GROUPCHR$78);
    }
    
    @Override
    public void setGroupChrArray(final int i, final CTGroupChr groupChr) {
        this.generatedSetterHelperImpl((XmlObject)groupChr, CTRunTrackChangeImpl.GROUPCHR$78, i, (short)2);
    }
    
    @Override
    public CTGroupChr insertNewGroupChr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupChr target = null;
            target = (CTGroupChr)this.get_store().insert_element_user(CTRunTrackChangeImpl.GROUPCHR$78, i);
            return target;
        }
    }
    
    @Override
    public CTGroupChr addNewGroupChr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupChr target = null;
            target = (CTGroupChr)this.get_store().add_element_user(CTRunTrackChangeImpl.GROUPCHR$78);
            return target;
        }
    }
    
    @Override
    public void removeGroupChr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.GROUPCHR$78, i);
        }
    }
    
    @Override
    public List<CTLimLow> getLimLowList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LimLowList extends AbstractList<CTLimLow>
            {
                @Override
                public CTLimLow get(final int i) {
                    return CTRunTrackChangeImpl.this.getLimLowArray(i);
                }
                
                @Override
                public CTLimLow set(final int i, final CTLimLow o) {
                    final CTLimLow old = CTRunTrackChangeImpl.this.getLimLowArray(i);
                    CTRunTrackChangeImpl.this.setLimLowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLimLow o) {
                    CTRunTrackChangeImpl.this.insertNewLimLow(i).set((XmlObject)o);
                }
                
                @Override
                public CTLimLow remove(final int i) {
                    final CTLimLow old = CTRunTrackChangeImpl.this.getLimLowArray(i);
                    CTRunTrackChangeImpl.this.removeLimLow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfLimLowArray();
                }
            }
            return new LimLowList();
        }
    }
    
    @Override
    public CTLimLow[] getLimLowArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.LIMLOW$80, new CTLimLow[0]);
    }
    
    @Override
    public CTLimLow getLimLowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimLow target = null;
            target = (CTLimLow)this.get_store().find_element_user(CTRunTrackChangeImpl.LIMLOW$80, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLimLowArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.LIMLOW$80);
        }
    }
    
    @Override
    public void setLimLowArray(final CTLimLow[] limLowArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])limLowArray, CTRunTrackChangeImpl.LIMLOW$80);
    }
    
    @Override
    public void setLimLowArray(final int i, final CTLimLow limLow) {
        this.generatedSetterHelperImpl((XmlObject)limLow, CTRunTrackChangeImpl.LIMLOW$80, i, (short)2);
    }
    
    @Override
    public CTLimLow insertNewLimLow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimLow target = null;
            target = (CTLimLow)this.get_store().insert_element_user(CTRunTrackChangeImpl.LIMLOW$80, i);
            return target;
        }
    }
    
    @Override
    public CTLimLow addNewLimLow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimLow target = null;
            target = (CTLimLow)this.get_store().add_element_user(CTRunTrackChangeImpl.LIMLOW$80);
            return target;
        }
    }
    
    @Override
    public void removeLimLow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.LIMLOW$80, i);
        }
    }
    
    @Override
    public List<CTLimUpp> getLimUppList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LimUppList extends AbstractList<CTLimUpp>
            {
                @Override
                public CTLimUpp get(final int i) {
                    return CTRunTrackChangeImpl.this.getLimUppArray(i);
                }
                
                @Override
                public CTLimUpp set(final int i, final CTLimUpp o) {
                    final CTLimUpp old = CTRunTrackChangeImpl.this.getLimUppArray(i);
                    CTRunTrackChangeImpl.this.setLimUppArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLimUpp o) {
                    CTRunTrackChangeImpl.this.insertNewLimUpp(i).set((XmlObject)o);
                }
                
                @Override
                public CTLimUpp remove(final int i) {
                    final CTLimUpp old = CTRunTrackChangeImpl.this.getLimUppArray(i);
                    CTRunTrackChangeImpl.this.removeLimUpp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfLimUppArray();
                }
            }
            return new LimUppList();
        }
    }
    
    @Override
    public CTLimUpp[] getLimUppArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.LIMUPP$82, new CTLimUpp[0]);
    }
    
    @Override
    public CTLimUpp getLimUppArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimUpp target = null;
            target = (CTLimUpp)this.get_store().find_element_user(CTRunTrackChangeImpl.LIMUPP$82, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLimUppArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.LIMUPP$82);
        }
    }
    
    @Override
    public void setLimUppArray(final CTLimUpp[] limUppArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])limUppArray, CTRunTrackChangeImpl.LIMUPP$82);
    }
    
    @Override
    public void setLimUppArray(final int i, final CTLimUpp limUpp) {
        this.generatedSetterHelperImpl((XmlObject)limUpp, CTRunTrackChangeImpl.LIMUPP$82, i, (short)2);
    }
    
    @Override
    public CTLimUpp insertNewLimUpp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimUpp target = null;
            target = (CTLimUpp)this.get_store().insert_element_user(CTRunTrackChangeImpl.LIMUPP$82, i);
            return target;
        }
    }
    
    @Override
    public CTLimUpp addNewLimUpp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimUpp target = null;
            target = (CTLimUpp)this.get_store().add_element_user(CTRunTrackChangeImpl.LIMUPP$82);
            return target;
        }
    }
    
    @Override
    public void removeLimUpp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.LIMUPP$82, i);
        }
    }
    
    @Override
    public List<CTM> getMList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MList extends AbstractList<CTM>
            {
                @Override
                public CTM get(final int i) {
                    return CTRunTrackChangeImpl.this.getMArray(i);
                }
                
                @Override
                public CTM set(final int i, final CTM o) {
                    final CTM old = CTRunTrackChangeImpl.this.getMArray(i);
                    CTRunTrackChangeImpl.this.setMArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTM o) {
                    CTRunTrackChangeImpl.this.insertNewM(i).set((XmlObject)o);
                }
                
                @Override
                public CTM remove(final int i) {
                    final CTM old = CTRunTrackChangeImpl.this.getMArray(i);
                    CTRunTrackChangeImpl.this.removeM(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfMArray();
                }
            }
            return new MList();
        }
    }
    
    @Override
    public CTM[] getMArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.M$84, new CTM[0]);
    }
    
    @Override
    public CTM getMArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTM target = null;
            target = (CTM)this.get_store().find_element_user(CTRunTrackChangeImpl.M$84, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.M$84);
        }
    }
    
    @Override
    public void setMArray(final CTM[] mArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])mArray, CTRunTrackChangeImpl.M$84);
    }
    
    @Override
    public void setMArray(final int i, final CTM m) {
        this.generatedSetterHelperImpl((XmlObject)m, CTRunTrackChangeImpl.M$84, i, (short)2);
    }
    
    @Override
    public CTM insertNewM(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTM target = null;
            target = (CTM)this.get_store().insert_element_user(CTRunTrackChangeImpl.M$84, i);
            return target;
        }
    }
    
    @Override
    public CTM addNewM() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTM target = null;
            target = (CTM)this.get_store().add_element_user(CTRunTrackChangeImpl.M$84);
            return target;
        }
    }
    
    @Override
    public void removeM(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.M$84, i);
        }
    }
    
    @Override
    public List<CTNary> getNaryList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NaryList extends AbstractList<CTNary>
            {
                @Override
                public CTNary get(final int i) {
                    return CTRunTrackChangeImpl.this.getNaryArray(i);
                }
                
                @Override
                public CTNary set(final int i, final CTNary o) {
                    final CTNary old = CTRunTrackChangeImpl.this.getNaryArray(i);
                    CTRunTrackChangeImpl.this.setNaryArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTNary o) {
                    CTRunTrackChangeImpl.this.insertNewNary(i).set((XmlObject)o);
                }
                
                @Override
                public CTNary remove(final int i) {
                    final CTNary old = CTRunTrackChangeImpl.this.getNaryArray(i);
                    CTRunTrackChangeImpl.this.removeNary(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfNaryArray();
                }
            }
            return new NaryList();
        }
    }
    
    @Override
    public CTNary[] getNaryArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.NARY$86, new CTNary[0]);
    }
    
    @Override
    public CTNary getNaryArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNary target = null;
            target = (CTNary)this.get_store().find_element_user(CTRunTrackChangeImpl.NARY$86, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNaryArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.NARY$86);
        }
    }
    
    @Override
    public void setNaryArray(final CTNary[] naryArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])naryArray, CTRunTrackChangeImpl.NARY$86);
    }
    
    @Override
    public void setNaryArray(final int i, final CTNary nary) {
        this.generatedSetterHelperImpl((XmlObject)nary, CTRunTrackChangeImpl.NARY$86, i, (short)2);
    }
    
    @Override
    public CTNary insertNewNary(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNary target = null;
            target = (CTNary)this.get_store().insert_element_user(CTRunTrackChangeImpl.NARY$86, i);
            return target;
        }
    }
    
    @Override
    public CTNary addNewNary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNary target = null;
            target = (CTNary)this.get_store().add_element_user(CTRunTrackChangeImpl.NARY$86);
            return target;
        }
    }
    
    @Override
    public void removeNary(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.NARY$86, i);
        }
    }
    
    @Override
    public List<CTPhant> getPhantList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PhantList extends AbstractList<CTPhant>
            {
                @Override
                public CTPhant get(final int i) {
                    return CTRunTrackChangeImpl.this.getPhantArray(i);
                }
                
                @Override
                public CTPhant set(final int i, final CTPhant o) {
                    final CTPhant old = CTRunTrackChangeImpl.this.getPhantArray(i);
                    CTRunTrackChangeImpl.this.setPhantArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPhant o) {
                    CTRunTrackChangeImpl.this.insertNewPhant(i).set((XmlObject)o);
                }
                
                @Override
                public CTPhant remove(final int i) {
                    final CTPhant old = CTRunTrackChangeImpl.this.getPhantArray(i);
                    CTRunTrackChangeImpl.this.removePhant(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfPhantArray();
                }
            }
            return new PhantList();
        }
    }
    
    @Override
    public CTPhant[] getPhantArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.PHANT$88, new CTPhant[0]);
    }
    
    @Override
    public CTPhant getPhantArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhant target = null;
            target = (CTPhant)this.get_store().find_element_user(CTRunTrackChangeImpl.PHANT$88, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPhantArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.PHANT$88);
        }
    }
    
    @Override
    public void setPhantArray(final CTPhant[] phantArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])phantArray, CTRunTrackChangeImpl.PHANT$88);
    }
    
    @Override
    public void setPhantArray(final int i, final CTPhant phant) {
        this.generatedSetterHelperImpl((XmlObject)phant, CTRunTrackChangeImpl.PHANT$88, i, (short)2);
    }
    
    @Override
    public CTPhant insertNewPhant(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhant target = null;
            target = (CTPhant)this.get_store().insert_element_user(CTRunTrackChangeImpl.PHANT$88, i);
            return target;
        }
    }
    
    @Override
    public CTPhant addNewPhant() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhant target = null;
            target = (CTPhant)this.get_store().add_element_user(CTRunTrackChangeImpl.PHANT$88);
            return target;
        }
    }
    
    @Override
    public void removePhant(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.PHANT$88, i);
        }
    }
    
    @Override
    public List<CTRad> getRadList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RadList extends AbstractList<CTRad>
            {
                @Override
                public CTRad get(final int i) {
                    return CTRunTrackChangeImpl.this.getRadArray(i);
                }
                
                @Override
                public CTRad set(final int i, final CTRad o) {
                    final CTRad old = CTRunTrackChangeImpl.this.getRadArray(i);
                    CTRunTrackChangeImpl.this.setRadArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRad o) {
                    CTRunTrackChangeImpl.this.insertNewRad(i).set((XmlObject)o);
                }
                
                @Override
                public CTRad remove(final int i) {
                    final CTRad old = CTRunTrackChangeImpl.this.getRadArray(i);
                    CTRunTrackChangeImpl.this.removeRad(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfRadArray();
                }
            }
            return new RadList();
        }
    }
    
    @Override
    public CTRad[] getRadArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.RAD$90, new CTRad[0]);
    }
    
    @Override
    public CTRad getRadArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRad target = null;
            target = (CTRad)this.get_store().find_element_user(CTRunTrackChangeImpl.RAD$90, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRadArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.RAD$90);
        }
    }
    
    @Override
    public void setRadArray(final CTRad[] radArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])radArray, CTRunTrackChangeImpl.RAD$90);
    }
    
    @Override
    public void setRadArray(final int i, final CTRad rad) {
        this.generatedSetterHelperImpl((XmlObject)rad, CTRunTrackChangeImpl.RAD$90, i, (short)2);
    }
    
    @Override
    public CTRad insertNewRad(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRad target = null;
            target = (CTRad)this.get_store().insert_element_user(CTRunTrackChangeImpl.RAD$90, i);
            return target;
        }
    }
    
    @Override
    public CTRad addNewRad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRad target = null;
            target = (CTRad)this.get_store().add_element_user(CTRunTrackChangeImpl.RAD$90);
            return target;
        }
    }
    
    @Override
    public void removeRad(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.RAD$90, i);
        }
    }
    
    @Override
    public List<CTSPre> getSPreList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SPreList extends AbstractList<CTSPre>
            {
                @Override
                public CTSPre get(final int i) {
                    return CTRunTrackChangeImpl.this.getSPreArray(i);
                }
                
                @Override
                public CTSPre set(final int i, final CTSPre o) {
                    final CTSPre old = CTRunTrackChangeImpl.this.getSPreArray(i);
                    CTRunTrackChangeImpl.this.setSPreArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSPre o) {
                    CTRunTrackChangeImpl.this.insertNewSPre(i).set((XmlObject)o);
                }
                
                @Override
                public CTSPre remove(final int i) {
                    final CTSPre old = CTRunTrackChangeImpl.this.getSPreArray(i);
                    CTRunTrackChangeImpl.this.removeSPre(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfSPreArray();
                }
            }
            return new SPreList();
        }
    }
    
    @Override
    public CTSPre[] getSPreArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.SPRE$92, new CTSPre[0]);
    }
    
    @Override
    public CTSPre getSPreArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSPre target = null;
            target = (CTSPre)this.get_store().find_element_user(CTRunTrackChangeImpl.SPRE$92, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSPreArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.SPRE$92);
        }
    }
    
    @Override
    public void setSPreArray(final CTSPre[] sPreArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])sPreArray, CTRunTrackChangeImpl.SPRE$92);
    }
    
    @Override
    public void setSPreArray(final int i, final CTSPre sPre) {
        this.generatedSetterHelperImpl((XmlObject)sPre, CTRunTrackChangeImpl.SPRE$92, i, (short)2);
    }
    
    @Override
    public CTSPre insertNewSPre(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSPre target = null;
            target = (CTSPre)this.get_store().insert_element_user(CTRunTrackChangeImpl.SPRE$92, i);
            return target;
        }
    }
    
    @Override
    public CTSPre addNewSPre() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSPre target = null;
            target = (CTSPre)this.get_store().add_element_user(CTRunTrackChangeImpl.SPRE$92);
            return target;
        }
    }
    
    @Override
    public void removeSPre(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.SPRE$92, i);
        }
    }
    
    @Override
    public List<CTSSub> getSSubList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SSubList extends AbstractList<CTSSub>
            {
                @Override
                public CTSSub get(final int i) {
                    return CTRunTrackChangeImpl.this.getSSubArray(i);
                }
                
                @Override
                public CTSSub set(final int i, final CTSSub o) {
                    final CTSSub old = CTRunTrackChangeImpl.this.getSSubArray(i);
                    CTRunTrackChangeImpl.this.setSSubArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSSub o) {
                    CTRunTrackChangeImpl.this.insertNewSSub(i).set((XmlObject)o);
                }
                
                @Override
                public CTSSub remove(final int i) {
                    final CTSSub old = CTRunTrackChangeImpl.this.getSSubArray(i);
                    CTRunTrackChangeImpl.this.removeSSub(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfSSubArray();
                }
            }
            return new SSubList();
        }
    }
    
    @Override
    public CTSSub[] getSSubArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.SSUB$94, new CTSSub[0]);
    }
    
    @Override
    public CTSSub getSSubArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSub target = null;
            target = (CTSSub)this.get_store().find_element_user(CTRunTrackChangeImpl.SSUB$94, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSSubArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.SSUB$94);
        }
    }
    
    @Override
    public void setSSubArray(final CTSSub[] sSubArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])sSubArray, CTRunTrackChangeImpl.SSUB$94);
    }
    
    @Override
    public void setSSubArray(final int i, final CTSSub sSub) {
        this.generatedSetterHelperImpl((XmlObject)sSub, CTRunTrackChangeImpl.SSUB$94, i, (short)2);
    }
    
    @Override
    public CTSSub insertNewSSub(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSub target = null;
            target = (CTSSub)this.get_store().insert_element_user(CTRunTrackChangeImpl.SSUB$94, i);
            return target;
        }
    }
    
    @Override
    public CTSSub addNewSSub() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSub target = null;
            target = (CTSSub)this.get_store().add_element_user(CTRunTrackChangeImpl.SSUB$94);
            return target;
        }
    }
    
    @Override
    public void removeSSub(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.SSUB$94, i);
        }
    }
    
    @Override
    public List<CTSSubSup> getSSubSupList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SSubSupList extends AbstractList<CTSSubSup>
            {
                @Override
                public CTSSubSup get(final int i) {
                    return CTRunTrackChangeImpl.this.getSSubSupArray(i);
                }
                
                @Override
                public CTSSubSup set(final int i, final CTSSubSup o) {
                    final CTSSubSup old = CTRunTrackChangeImpl.this.getSSubSupArray(i);
                    CTRunTrackChangeImpl.this.setSSubSupArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSSubSup o) {
                    CTRunTrackChangeImpl.this.insertNewSSubSup(i).set((XmlObject)o);
                }
                
                @Override
                public CTSSubSup remove(final int i) {
                    final CTSSubSup old = CTRunTrackChangeImpl.this.getSSubSupArray(i);
                    CTRunTrackChangeImpl.this.removeSSubSup(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfSSubSupArray();
                }
            }
            return new SSubSupList();
        }
    }
    
    @Override
    public CTSSubSup[] getSSubSupArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.SSUBSUP$96, new CTSSubSup[0]);
    }
    
    @Override
    public CTSSubSup getSSubSupArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSubSup target = null;
            target = (CTSSubSup)this.get_store().find_element_user(CTRunTrackChangeImpl.SSUBSUP$96, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSSubSupArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.SSUBSUP$96);
        }
    }
    
    @Override
    public void setSSubSupArray(final CTSSubSup[] sSubSupArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])sSubSupArray, CTRunTrackChangeImpl.SSUBSUP$96);
    }
    
    @Override
    public void setSSubSupArray(final int i, final CTSSubSup sSubSup) {
        this.generatedSetterHelperImpl((XmlObject)sSubSup, CTRunTrackChangeImpl.SSUBSUP$96, i, (short)2);
    }
    
    @Override
    public CTSSubSup insertNewSSubSup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSubSup target = null;
            target = (CTSSubSup)this.get_store().insert_element_user(CTRunTrackChangeImpl.SSUBSUP$96, i);
            return target;
        }
    }
    
    @Override
    public CTSSubSup addNewSSubSup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSubSup target = null;
            target = (CTSSubSup)this.get_store().add_element_user(CTRunTrackChangeImpl.SSUBSUP$96);
            return target;
        }
    }
    
    @Override
    public void removeSSubSup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.SSUBSUP$96, i);
        }
    }
    
    @Override
    public List<CTSSup> getSSupList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SSupList extends AbstractList<CTSSup>
            {
                @Override
                public CTSSup get(final int i) {
                    return CTRunTrackChangeImpl.this.getSSupArray(i);
                }
                
                @Override
                public CTSSup set(final int i, final CTSSup o) {
                    final CTSSup old = CTRunTrackChangeImpl.this.getSSupArray(i);
                    CTRunTrackChangeImpl.this.setSSupArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSSup o) {
                    CTRunTrackChangeImpl.this.insertNewSSup(i).set((XmlObject)o);
                }
                
                @Override
                public CTSSup remove(final int i) {
                    final CTSSup old = CTRunTrackChangeImpl.this.getSSupArray(i);
                    CTRunTrackChangeImpl.this.removeSSup(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfSSupArray();
                }
            }
            return new SSupList();
        }
    }
    
    @Override
    public CTSSup[] getSSupArray() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.SSUP$98, new CTSSup[0]);
    }
    
    @Override
    public CTSSup getSSupArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSup target = null;
            target = (CTSSup)this.get_store().find_element_user(CTRunTrackChangeImpl.SSUP$98, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSSupArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.SSUP$98);
        }
    }
    
    @Override
    public void setSSupArray(final CTSSup[] sSupArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])sSupArray, CTRunTrackChangeImpl.SSUP$98);
    }
    
    @Override
    public void setSSupArray(final int i, final CTSSup sSup) {
        this.generatedSetterHelperImpl((XmlObject)sSup, CTRunTrackChangeImpl.SSUP$98, i, (short)2);
    }
    
    @Override
    public CTSSup insertNewSSup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSup target = null;
            target = (CTSSup)this.get_store().insert_element_user(CTRunTrackChangeImpl.SSUP$98, i);
            return target;
        }
    }
    
    @Override
    public CTSSup addNewSSup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSup target = null;
            target = (CTSSup)this.get_store().add_element_user(CTRunTrackChangeImpl.SSUP$98);
            return target;
        }
    }
    
    @Override
    public void removeSSup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.SSUP$98, i);
        }
    }
    
    @Override
    public List<org.openxmlformats.schemas.officeDocument.x2006.math.CTR> getR2List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class R2List extends AbstractList<org.openxmlformats.schemas.officeDocument.x2006.math.CTR>
            {
                @Override
                public org.openxmlformats.schemas.officeDocument.x2006.math.CTR get(final int i) {
                    return CTRunTrackChangeImpl.this.getR2Array(i);
                }
                
                @Override
                public org.openxmlformats.schemas.officeDocument.x2006.math.CTR set(final int i, final org.openxmlformats.schemas.officeDocument.x2006.math.CTR o) {
                    final org.openxmlformats.schemas.officeDocument.x2006.math.CTR old = CTRunTrackChangeImpl.this.getR2Array(i);
                    CTRunTrackChangeImpl.this.setR2Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final org.openxmlformats.schemas.officeDocument.x2006.math.CTR o) {
                    CTRunTrackChangeImpl.this.insertNewR2(i).set((XmlObject)o);
                }
                
                @Override
                public org.openxmlformats.schemas.officeDocument.x2006.math.CTR remove(final int i) {
                    final org.openxmlformats.schemas.officeDocument.x2006.math.CTR old = CTRunTrackChangeImpl.this.getR2Array(i);
                    CTRunTrackChangeImpl.this.removeR2(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRunTrackChangeImpl.this.sizeOfR2Array();
                }
            }
            return new R2List();
        }
    }
    
    @Override
    public org.openxmlformats.schemas.officeDocument.x2006.math.CTR[] getR2Array() {
        return this.getXmlObjectArray(CTRunTrackChangeImpl.R2$100, new org.openxmlformats.schemas.officeDocument.x2006.math.CTR[0]);
    }
    
    @Override
    public org.openxmlformats.schemas.officeDocument.x2006.math.CTR getR2Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            org.openxmlformats.schemas.officeDocument.x2006.math.CTR target = null;
            target = (org.openxmlformats.schemas.officeDocument.x2006.math.CTR)this.get_store().find_element_user(CTRunTrackChangeImpl.R2$100, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfR2Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRunTrackChangeImpl.R2$100);
        }
    }
    
    @Override
    public void setR2Array(final org.openxmlformats.schemas.officeDocument.x2006.math.CTR[] r2Array) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])r2Array, CTRunTrackChangeImpl.R2$100);
    }
    
    @Override
    public void setR2Array(final int i, final org.openxmlformats.schemas.officeDocument.x2006.math.CTR r2) {
        this.generatedSetterHelperImpl((XmlObject)r2, CTRunTrackChangeImpl.R2$100, i, (short)2);
    }
    
    @Override
    public org.openxmlformats.schemas.officeDocument.x2006.math.CTR insertNewR2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            org.openxmlformats.schemas.officeDocument.x2006.math.CTR target = null;
            target = (org.openxmlformats.schemas.officeDocument.x2006.math.CTR)this.get_store().insert_element_user(CTRunTrackChangeImpl.R2$100, i);
            return target;
        }
    }
    
    @Override
    public org.openxmlformats.schemas.officeDocument.x2006.math.CTR addNewR2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            org.openxmlformats.schemas.officeDocument.x2006.math.CTR target = null;
            target = (org.openxmlformats.schemas.officeDocument.x2006.math.CTR)this.get_store().add_element_user(CTRunTrackChangeImpl.R2$100);
            return target;
        }
    }
    
    @Override
    public void removeR2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRunTrackChangeImpl.R2$100, i);
        }
    }
    
    static {
        CUSTOMXML$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXml");
        SMARTTAG$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "smartTag");
        SDT$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdt");
        DIR$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dir");
        BDO$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bdo");
        R$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "r");
        PROOFERR$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "proofErr");
        PERMSTART$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "permStart");
        PERMEND$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "permEnd");
        BOOKMARKSTART$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookmarkStart");
        BOOKMARKEND$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookmarkEnd");
        MOVEFROMRANGESTART$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFromRangeStart");
        MOVEFROMRANGEEND$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFromRangeEnd");
        MOVETORANGESTART$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveToRangeStart");
        MOVETORANGEEND$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveToRangeEnd");
        COMMENTRANGESTART$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "commentRangeStart");
        COMMENTRANGEEND$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "commentRangeEnd");
        CUSTOMXMLINSRANGESTART$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlInsRangeStart");
        CUSTOMXMLINSRANGEEND$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlInsRangeEnd");
        CUSTOMXMLDELRANGESTART$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlDelRangeStart");
        CUSTOMXMLDELRANGEEND$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlDelRangeEnd");
        CUSTOMXMLMOVEFROMRANGESTART$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveFromRangeStart");
        CUSTOMXMLMOVEFROMRANGEEND$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveFromRangeEnd");
        CUSTOMXMLMOVETORANGESTART$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveToRangeStart");
        CUSTOMXMLMOVETORANGEEND$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveToRangeEnd");
        INS$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ins");
        DEL$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "del");
        MOVEFROM$54 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFrom");
        MOVETO$56 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveTo");
        OMATHPARA$58 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMathPara");
        OMATH$60 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMath");
        ACC$62 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "acc");
        BAR$64 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "bar");
        BOX$66 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "box");
        BORDERBOX$68 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "borderBox");
        D$70 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "d");
        EQARR$72 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "eqArr");
        F$74 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "f");
        FUNC$76 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "func");
        GROUPCHR$78 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "groupChr");
        LIMLOW$80 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "limLow");
        LIMUPP$82 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "limUpp");
        M$84 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "m");
        NARY$86 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "nary");
        PHANT$88 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "phant");
        RAD$90 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "rad");
        SPRE$92 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "sPre");
        SSUB$94 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "sSub");
        SSUBSUP$96 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "sSubSup");
        SSUP$98 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "sSup");
        R2$100 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "r");
    }
}
