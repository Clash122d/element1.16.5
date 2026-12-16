// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRel;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSimpleField;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMath;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMathPara;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRunTrackChange;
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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHyperlink;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTHyperlinkImpl extends XmlComplexContentImpl implements CTHyperlink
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
    private static final QName FLDSIMPLE$62;
    private static final QName HYPERLINK$64;
    private static final QName SUBDOC$66;
    private static final QName TGTFRAME$68;
    private static final QName TOOLTIP$70;
    private static final QName DOCLOCATION$72;
    private static final QName HISTORY$74;
    private static final QName ANCHOR$76;
    private static final QName ID$78;
    
    public CTHyperlinkImpl(final SchemaType sType) {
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
                    return CTHyperlinkImpl.this.getCustomXmlArray(i);
                }
                
                @Override
                public CTCustomXmlRun set(final int i, final CTCustomXmlRun o) {
                    final CTCustomXmlRun old = CTHyperlinkImpl.this.getCustomXmlArray(i);
                    CTHyperlinkImpl.this.setCustomXmlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCustomXmlRun o) {
                    CTHyperlinkImpl.this.insertNewCustomXml(i).set(o);
                }
                
                @Override
                public CTCustomXmlRun remove(final int i) {
                    final CTCustomXmlRun old = CTHyperlinkImpl.this.getCustomXmlArray(i);
                    CTHyperlinkImpl.this.removeCustomXml(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCustomXmlArray();
                }
            }
            return new CustomXmlList();
        }
    }
    
    @Override
    public CTCustomXmlRun[] getCustomXmlArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.CUSTOMXML$0, new CTCustomXmlRun[0]);
    }
    
    @Override
    public CTCustomXmlRun getCustomXmlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().find_element_user(CTHyperlinkImpl.CUSTOMXML$0, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.CUSTOMXML$0);
        }
    }
    
    @Override
    public void setCustomXmlArray(final CTCustomXmlRun[] customXmlArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlArray, CTHyperlinkImpl.CUSTOMXML$0);
    }
    
    @Override
    public void setCustomXmlArray(final int i, final CTCustomXmlRun customXml) {
        this.generatedSetterHelperImpl(customXml, CTHyperlinkImpl.CUSTOMXML$0, i, (short)2);
    }
    
    @Override
    public CTCustomXmlRun insertNewCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().insert_element_user(CTHyperlinkImpl.CUSTOMXML$0, i);
            return target;
        }
    }
    
    @Override
    public CTCustomXmlRun addNewCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().add_element_user(CTHyperlinkImpl.CUSTOMXML$0);
            return target;
        }
    }
    
    @Override
    public void removeCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.CUSTOMXML$0, i);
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
                    return CTHyperlinkImpl.this.getSmartTagArray(i);
                }
                
                @Override
                public CTSmartTagRun set(final int i, final CTSmartTagRun o) {
                    final CTSmartTagRun old = CTHyperlinkImpl.this.getSmartTagArray(i);
                    CTHyperlinkImpl.this.setSmartTagArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSmartTagRun o) {
                    CTHyperlinkImpl.this.insertNewSmartTag(i).set(o);
                }
                
                @Override
                public CTSmartTagRun remove(final int i) {
                    final CTSmartTagRun old = CTHyperlinkImpl.this.getSmartTagArray(i);
                    CTHyperlinkImpl.this.removeSmartTag(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfSmartTagArray();
                }
            }
            return new SmartTagList();
        }
    }
    
    @Override
    public CTSmartTagRun[] getSmartTagArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.SMARTTAG$2, new CTSmartTagRun[0]);
    }
    
    @Override
    public CTSmartTagRun getSmartTagArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().find_element_user(CTHyperlinkImpl.SMARTTAG$2, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.SMARTTAG$2);
        }
    }
    
    @Override
    public void setSmartTagArray(final CTSmartTagRun[] smartTagArray) {
        this.check_orphaned();
        this.arraySetterHelper(smartTagArray, CTHyperlinkImpl.SMARTTAG$2);
    }
    
    @Override
    public void setSmartTagArray(final int i, final CTSmartTagRun smartTag) {
        this.generatedSetterHelperImpl(smartTag, CTHyperlinkImpl.SMARTTAG$2, i, (short)2);
    }
    
    @Override
    public CTSmartTagRun insertNewSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().insert_element_user(CTHyperlinkImpl.SMARTTAG$2, i);
            return target;
        }
    }
    
    @Override
    public CTSmartTagRun addNewSmartTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().add_element_user(CTHyperlinkImpl.SMARTTAG$2);
            return target;
        }
    }
    
    @Override
    public void removeSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.SMARTTAG$2, i);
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
                    return CTHyperlinkImpl.this.getSdtArray(i);
                }
                
                @Override
                public CTSdtRun set(final int i, final CTSdtRun o) {
                    final CTSdtRun old = CTHyperlinkImpl.this.getSdtArray(i);
                    CTHyperlinkImpl.this.setSdtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSdtRun o) {
                    CTHyperlinkImpl.this.insertNewSdt(i).set(o);
                }
                
                @Override
                public CTSdtRun remove(final int i) {
                    final CTSdtRun old = CTHyperlinkImpl.this.getSdtArray(i);
                    CTHyperlinkImpl.this.removeSdt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfSdtArray();
                }
            }
            return new SdtList();
        }
    }
    
    @Override
    public CTSdtRun[] getSdtArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.SDT$4, new CTSdtRun[0]);
    }
    
    @Override
    public CTSdtRun getSdtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().find_element_user(CTHyperlinkImpl.SDT$4, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.SDT$4);
        }
    }
    
    @Override
    public void setSdtArray(final CTSdtRun[] sdtArray) {
        this.check_orphaned();
        this.arraySetterHelper(sdtArray, CTHyperlinkImpl.SDT$4);
    }
    
    @Override
    public void setSdtArray(final int i, final CTSdtRun sdt) {
        this.generatedSetterHelperImpl(sdt, CTHyperlinkImpl.SDT$4, i, (short)2);
    }
    
    @Override
    public CTSdtRun insertNewSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().insert_element_user(CTHyperlinkImpl.SDT$4, i);
            return target;
        }
    }
    
    @Override
    public CTSdtRun addNewSdt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().add_element_user(CTHyperlinkImpl.SDT$4);
            return target;
        }
    }
    
    @Override
    public void removeSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.SDT$4, i);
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
                    return CTHyperlinkImpl.this.getDirArray(i);
                }
                
                @Override
                public CTDirContentRun set(final int i, final CTDirContentRun o) {
                    final CTDirContentRun old = CTHyperlinkImpl.this.getDirArray(i);
                    CTHyperlinkImpl.this.setDirArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDirContentRun o) {
                    CTHyperlinkImpl.this.insertNewDir(i).set(o);
                }
                
                @Override
                public CTDirContentRun remove(final int i) {
                    final CTDirContentRun old = CTHyperlinkImpl.this.getDirArray(i);
                    CTHyperlinkImpl.this.removeDir(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfDirArray();
                }
            }
            return new DirList();
        }
    }
    
    @Override
    public CTDirContentRun[] getDirArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.DIR$6, new CTDirContentRun[0]);
    }
    
    @Override
    public CTDirContentRun getDirArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().find_element_user(CTHyperlinkImpl.DIR$6, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.DIR$6);
        }
    }
    
    @Override
    public void setDirArray(final CTDirContentRun[] dirArray) {
        this.check_orphaned();
        this.arraySetterHelper(dirArray, CTHyperlinkImpl.DIR$6);
    }
    
    @Override
    public void setDirArray(final int i, final CTDirContentRun dir) {
        this.generatedSetterHelperImpl(dir, CTHyperlinkImpl.DIR$6, i, (short)2);
    }
    
    @Override
    public CTDirContentRun insertNewDir(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().insert_element_user(CTHyperlinkImpl.DIR$6, i);
            return target;
        }
    }
    
    @Override
    public CTDirContentRun addNewDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().add_element_user(CTHyperlinkImpl.DIR$6);
            return target;
        }
    }
    
    @Override
    public void removeDir(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.DIR$6, i);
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
                    return CTHyperlinkImpl.this.getBdoArray(i);
                }
                
                @Override
                public CTBdoContentRun set(final int i, final CTBdoContentRun o) {
                    final CTBdoContentRun old = CTHyperlinkImpl.this.getBdoArray(i);
                    CTHyperlinkImpl.this.setBdoArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBdoContentRun o) {
                    CTHyperlinkImpl.this.insertNewBdo(i).set(o);
                }
                
                @Override
                public CTBdoContentRun remove(final int i) {
                    final CTBdoContentRun old = CTHyperlinkImpl.this.getBdoArray(i);
                    CTHyperlinkImpl.this.removeBdo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfBdoArray();
                }
            }
            return new BdoList();
        }
    }
    
    @Override
    public CTBdoContentRun[] getBdoArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.BDO$8, new CTBdoContentRun[0]);
    }
    
    @Override
    public CTBdoContentRun getBdoArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().find_element_user(CTHyperlinkImpl.BDO$8, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.BDO$8);
        }
    }
    
    @Override
    public void setBdoArray(final CTBdoContentRun[] bdoArray) {
        this.check_orphaned();
        this.arraySetterHelper(bdoArray, CTHyperlinkImpl.BDO$8);
    }
    
    @Override
    public void setBdoArray(final int i, final CTBdoContentRun bdo) {
        this.generatedSetterHelperImpl(bdo, CTHyperlinkImpl.BDO$8, i, (short)2);
    }
    
    @Override
    public CTBdoContentRun insertNewBdo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().insert_element_user(CTHyperlinkImpl.BDO$8, i);
            return target;
        }
    }
    
    @Override
    public CTBdoContentRun addNewBdo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().add_element_user(CTHyperlinkImpl.BDO$8);
            return target;
        }
    }
    
    @Override
    public void removeBdo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.BDO$8, i);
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
                    return CTHyperlinkImpl.this.getRArray(i);
                }
                
                @Override
                public CTR set(final int i, final CTR o) {
                    final CTR old = CTHyperlinkImpl.this.getRArray(i);
                    CTHyperlinkImpl.this.setRArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTR o) {
                    CTHyperlinkImpl.this.insertNewR(i).set(o);
                }
                
                @Override
                public CTR remove(final int i) {
                    final CTR old = CTHyperlinkImpl.this.getRArray(i);
                    CTHyperlinkImpl.this.removeR(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfRArray();
                }
            }
            return new RList();
        }
    }
    
    @Override
    public CTR[] getRArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.R$10, new CTR[0]);
    }
    
    @Override
    public CTR getRArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().find_element_user(CTHyperlinkImpl.R$10, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.R$10);
        }
    }
    
    @Override
    public void setRArray(final CTR[] rArray) {
        this.check_orphaned();
        this.arraySetterHelper(rArray, CTHyperlinkImpl.R$10);
    }
    
    @Override
    public void setRArray(final int i, final CTR r) {
        this.generatedSetterHelperImpl(r, CTHyperlinkImpl.R$10, i, (short)2);
    }
    
    @Override
    public CTR insertNewR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().insert_element_user(CTHyperlinkImpl.R$10, i);
            return target;
        }
    }
    
    @Override
    public CTR addNewR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().add_element_user(CTHyperlinkImpl.R$10);
            return target;
        }
    }
    
    @Override
    public void removeR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.R$10, i);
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
                    return CTHyperlinkImpl.this.getProofErrArray(i);
                }
                
                @Override
                public CTProofErr set(final int i, final CTProofErr o) {
                    final CTProofErr old = CTHyperlinkImpl.this.getProofErrArray(i);
                    CTHyperlinkImpl.this.setProofErrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTProofErr o) {
                    CTHyperlinkImpl.this.insertNewProofErr(i).set(o);
                }
                
                @Override
                public CTProofErr remove(final int i) {
                    final CTProofErr old = CTHyperlinkImpl.this.getProofErrArray(i);
                    CTHyperlinkImpl.this.removeProofErr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfProofErrArray();
                }
            }
            return new ProofErrList();
        }
    }
    
    @Override
    public CTProofErr[] getProofErrArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.PROOFERR$12, new CTProofErr[0]);
    }
    
    @Override
    public CTProofErr getProofErrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().find_element_user(CTHyperlinkImpl.PROOFERR$12, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.PROOFERR$12);
        }
    }
    
    @Override
    public void setProofErrArray(final CTProofErr[] proofErrArray) {
        this.check_orphaned();
        this.arraySetterHelper(proofErrArray, CTHyperlinkImpl.PROOFERR$12);
    }
    
    @Override
    public void setProofErrArray(final int i, final CTProofErr proofErr) {
        this.generatedSetterHelperImpl(proofErr, CTHyperlinkImpl.PROOFERR$12, i, (short)2);
    }
    
    @Override
    public CTProofErr insertNewProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().insert_element_user(CTHyperlinkImpl.PROOFERR$12, i);
            return target;
        }
    }
    
    @Override
    public CTProofErr addNewProofErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().add_element_user(CTHyperlinkImpl.PROOFERR$12);
            return target;
        }
    }
    
    @Override
    public void removeProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.PROOFERR$12, i);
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
                    return CTHyperlinkImpl.this.getPermStartArray(i);
                }
                
                @Override
                public CTPermStart set(final int i, final CTPermStart o) {
                    final CTPermStart old = CTHyperlinkImpl.this.getPermStartArray(i);
                    CTHyperlinkImpl.this.setPermStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPermStart o) {
                    CTHyperlinkImpl.this.insertNewPermStart(i).set(o);
                }
                
                @Override
                public CTPermStart remove(final int i) {
                    final CTPermStart old = CTHyperlinkImpl.this.getPermStartArray(i);
                    CTHyperlinkImpl.this.removePermStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfPermStartArray();
                }
            }
            return new PermStartList();
        }
    }
    
    @Override
    public CTPermStart[] getPermStartArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.PERMSTART$14, new CTPermStart[0]);
    }
    
    @Override
    public CTPermStart getPermStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().find_element_user(CTHyperlinkImpl.PERMSTART$14, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.PERMSTART$14);
        }
    }
    
    @Override
    public void setPermStartArray(final CTPermStart[] permStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(permStartArray, CTHyperlinkImpl.PERMSTART$14);
    }
    
    @Override
    public void setPermStartArray(final int i, final CTPermStart permStart) {
        this.generatedSetterHelperImpl(permStart, CTHyperlinkImpl.PERMSTART$14, i, (short)2);
    }
    
    @Override
    public CTPermStart insertNewPermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().insert_element_user(CTHyperlinkImpl.PERMSTART$14, i);
            return target;
        }
    }
    
    @Override
    public CTPermStart addNewPermStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().add_element_user(CTHyperlinkImpl.PERMSTART$14);
            return target;
        }
    }
    
    @Override
    public void removePermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.PERMSTART$14, i);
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
                    return CTHyperlinkImpl.this.getPermEndArray(i);
                }
                
                @Override
                public CTPerm set(final int i, final CTPerm o) {
                    final CTPerm old = CTHyperlinkImpl.this.getPermEndArray(i);
                    CTHyperlinkImpl.this.setPermEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPerm o) {
                    CTHyperlinkImpl.this.insertNewPermEnd(i).set(o);
                }
                
                @Override
                public CTPerm remove(final int i) {
                    final CTPerm old = CTHyperlinkImpl.this.getPermEndArray(i);
                    CTHyperlinkImpl.this.removePermEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfPermEndArray();
                }
            }
            return new PermEndList();
        }
    }
    
    @Override
    public CTPerm[] getPermEndArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.PERMEND$16, new CTPerm[0]);
    }
    
    @Override
    public CTPerm getPermEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().find_element_user(CTHyperlinkImpl.PERMEND$16, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.PERMEND$16);
        }
    }
    
    @Override
    public void setPermEndArray(final CTPerm[] permEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(permEndArray, CTHyperlinkImpl.PERMEND$16);
    }
    
    @Override
    public void setPermEndArray(final int i, final CTPerm permEnd) {
        this.generatedSetterHelperImpl(permEnd, CTHyperlinkImpl.PERMEND$16, i, (short)2);
    }
    
    @Override
    public CTPerm insertNewPermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().insert_element_user(CTHyperlinkImpl.PERMEND$16, i);
            return target;
        }
    }
    
    @Override
    public CTPerm addNewPermEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().add_element_user(CTHyperlinkImpl.PERMEND$16);
            return target;
        }
    }
    
    @Override
    public void removePermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.PERMEND$16, i);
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
                    return CTHyperlinkImpl.this.getBookmarkStartArray(i);
                }
                
                @Override
                public CTBookmark set(final int i, final CTBookmark o) {
                    final CTBookmark old = CTHyperlinkImpl.this.getBookmarkStartArray(i);
                    CTHyperlinkImpl.this.setBookmarkStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBookmark o) {
                    CTHyperlinkImpl.this.insertNewBookmarkStart(i).set(o);
                }
                
                @Override
                public CTBookmark remove(final int i) {
                    final CTBookmark old = CTHyperlinkImpl.this.getBookmarkStartArray(i);
                    CTHyperlinkImpl.this.removeBookmarkStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfBookmarkStartArray();
                }
            }
            return new BookmarkStartList();
        }
    }
    
    @Override
    public CTBookmark[] getBookmarkStartArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.BOOKMARKSTART$18, new CTBookmark[0]);
    }
    
    @Override
    public CTBookmark getBookmarkStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().find_element_user(CTHyperlinkImpl.BOOKMARKSTART$18, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.BOOKMARKSTART$18);
        }
    }
    
    @Override
    public void setBookmarkStartArray(final CTBookmark[] bookmarkStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkStartArray, CTHyperlinkImpl.BOOKMARKSTART$18);
    }
    
    @Override
    public void setBookmarkStartArray(final int i, final CTBookmark bookmarkStart) {
        this.generatedSetterHelperImpl(bookmarkStart, CTHyperlinkImpl.BOOKMARKSTART$18, i, (short)2);
    }
    
    @Override
    public CTBookmark insertNewBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().insert_element_user(CTHyperlinkImpl.BOOKMARKSTART$18, i);
            return target;
        }
    }
    
    @Override
    public CTBookmark addNewBookmarkStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().add_element_user(CTHyperlinkImpl.BOOKMARKSTART$18);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.BOOKMARKSTART$18, i);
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
                    return CTHyperlinkImpl.this.getBookmarkEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getBookmarkEndArray(i);
                    CTHyperlinkImpl.this.setBookmarkEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTHyperlinkImpl.this.insertNewBookmarkEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getBookmarkEndArray(i);
                    CTHyperlinkImpl.this.removeBookmarkEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfBookmarkEndArray();
                }
            }
            return new BookmarkEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getBookmarkEndArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.BOOKMARKEND$20, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getBookmarkEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTHyperlinkImpl.BOOKMARKEND$20, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.BOOKMARKEND$20);
        }
    }
    
    @Override
    public void setBookmarkEndArray(final CTMarkupRange[] bookmarkEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkEndArray, CTHyperlinkImpl.BOOKMARKEND$20);
    }
    
    @Override
    public void setBookmarkEndArray(final int i, final CTMarkupRange bookmarkEnd) {
        this.generatedSetterHelperImpl(bookmarkEnd, CTHyperlinkImpl.BOOKMARKEND$20, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTHyperlinkImpl.BOOKMARKEND$20, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewBookmarkEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTHyperlinkImpl.BOOKMARKEND$20);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.BOOKMARKEND$20, i);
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
                    return CTHyperlinkImpl.this.getMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTHyperlinkImpl.this.getMoveFromRangeStartArray(i);
                    CTHyperlinkImpl.this.setMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTHyperlinkImpl.this.insertNewMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTHyperlinkImpl.this.getMoveFromRangeStartArray(i);
                    CTHyperlinkImpl.this.removeMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfMoveFromRangeStartArray();
                }
            }
            return new MoveFromRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.MOVEFROMRANGESTART$22, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTHyperlinkImpl.MOVEFROMRANGESTART$22, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.MOVEFROMRANGESTART$22);
        }
    }
    
    @Override
    public void setMoveFromRangeStartArray(final CTMoveBookmark[] moveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeStartArray, CTHyperlinkImpl.MOVEFROMRANGESTART$22);
    }
    
    @Override
    public void setMoveFromRangeStartArray(final int i, final CTMoveBookmark moveFromRangeStart) {
        this.generatedSetterHelperImpl(moveFromRangeStart, CTHyperlinkImpl.MOVEFROMRANGESTART$22, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTHyperlinkImpl.MOVEFROMRANGESTART$22, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTHyperlinkImpl.MOVEFROMRANGESTART$22);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.MOVEFROMRANGESTART$22, i);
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
                    return CTHyperlinkImpl.this.getMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getMoveFromRangeEndArray(i);
                    CTHyperlinkImpl.this.setMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTHyperlinkImpl.this.insertNewMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getMoveFromRangeEndArray(i);
                    CTHyperlinkImpl.this.removeMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfMoveFromRangeEndArray();
                }
            }
            return new MoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.MOVEFROMRANGEEND$24, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTHyperlinkImpl.MOVEFROMRANGEEND$24, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.MOVEFROMRANGEEND$24);
        }
    }
    
    @Override
    public void setMoveFromRangeEndArray(final CTMarkupRange[] moveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeEndArray, CTHyperlinkImpl.MOVEFROMRANGEEND$24);
    }
    
    @Override
    public void setMoveFromRangeEndArray(final int i, final CTMarkupRange moveFromRangeEnd) {
        this.generatedSetterHelperImpl(moveFromRangeEnd, CTHyperlinkImpl.MOVEFROMRANGEEND$24, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTHyperlinkImpl.MOVEFROMRANGEEND$24, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTHyperlinkImpl.MOVEFROMRANGEEND$24);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.MOVEFROMRANGEEND$24, i);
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
                    return CTHyperlinkImpl.this.getMoveToRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTHyperlinkImpl.this.getMoveToRangeStartArray(i);
                    CTHyperlinkImpl.this.setMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTHyperlinkImpl.this.insertNewMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTHyperlinkImpl.this.getMoveToRangeStartArray(i);
                    CTHyperlinkImpl.this.removeMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfMoveToRangeStartArray();
                }
            }
            return new MoveToRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.MOVETORANGESTART$26, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTHyperlinkImpl.MOVETORANGESTART$26, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.MOVETORANGESTART$26);
        }
    }
    
    @Override
    public void setMoveToRangeStartArray(final CTMoveBookmark[] moveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeStartArray, CTHyperlinkImpl.MOVETORANGESTART$26);
    }
    
    @Override
    public void setMoveToRangeStartArray(final int i, final CTMoveBookmark moveToRangeStart) {
        this.generatedSetterHelperImpl(moveToRangeStart, CTHyperlinkImpl.MOVETORANGESTART$26, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTHyperlinkImpl.MOVETORANGESTART$26, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTHyperlinkImpl.MOVETORANGESTART$26);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.MOVETORANGESTART$26, i);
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
                    return CTHyperlinkImpl.this.getMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getMoveToRangeEndArray(i);
                    CTHyperlinkImpl.this.setMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTHyperlinkImpl.this.insertNewMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getMoveToRangeEndArray(i);
                    CTHyperlinkImpl.this.removeMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfMoveToRangeEndArray();
                }
            }
            return new MoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.MOVETORANGEEND$28, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTHyperlinkImpl.MOVETORANGEEND$28, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.MOVETORANGEEND$28);
        }
    }
    
    @Override
    public void setMoveToRangeEndArray(final CTMarkupRange[] moveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeEndArray, CTHyperlinkImpl.MOVETORANGEEND$28);
    }
    
    @Override
    public void setMoveToRangeEndArray(final int i, final CTMarkupRange moveToRangeEnd) {
        this.generatedSetterHelperImpl(moveToRangeEnd, CTHyperlinkImpl.MOVETORANGEEND$28, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTHyperlinkImpl.MOVETORANGEEND$28, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTHyperlinkImpl.MOVETORANGEEND$28);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.MOVETORANGEEND$28, i);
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
                    return CTHyperlinkImpl.this.getCommentRangeStartArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getCommentRangeStartArray(i);
                    CTHyperlinkImpl.this.setCommentRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTHyperlinkImpl.this.insertNewCommentRangeStart(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getCommentRangeStartArray(i);
                    CTHyperlinkImpl.this.removeCommentRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCommentRangeStartArray();
                }
            }
            return new CommentRangeStartList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeStartArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.COMMENTRANGESTART$30, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTHyperlinkImpl.COMMENTRANGESTART$30, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.COMMENTRANGESTART$30);
        }
    }
    
    @Override
    public void setCommentRangeStartArray(final CTMarkupRange[] commentRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeStartArray, CTHyperlinkImpl.COMMENTRANGESTART$30);
    }
    
    @Override
    public void setCommentRangeStartArray(final int i, final CTMarkupRange commentRangeStart) {
        this.generatedSetterHelperImpl(commentRangeStart, CTHyperlinkImpl.COMMENTRANGESTART$30, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTHyperlinkImpl.COMMENTRANGESTART$30, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTHyperlinkImpl.COMMENTRANGESTART$30);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.COMMENTRANGESTART$30, i);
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
                    return CTHyperlinkImpl.this.getCommentRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getCommentRangeEndArray(i);
                    CTHyperlinkImpl.this.setCommentRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTHyperlinkImpl.this.insertNewCommentRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTHyperlinkImpl.this.getCommentRangeEndArray(i);
                    CTHyperlinkImpl.this.removeCommentRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCommentRangeEndArray();
                }
            }
            return new CommentRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeEndArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.COMMENTRANGEEND$32, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTHyperlinkImpl.COMMENTRANGEEND$32, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.COMMENTRANGEEND$32);
        }
    }
    
    @Override
    public void setCommentRangeEndArray(final CTMarkupRange[] commentRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeEndArray, CTHyperlinkImpl.COMMENTRANGEEND$32);
    }
    
    @Override
    public void setCommentRangeEndArray(final int i, final CTMarkupRange commentRangeEnd) {
        this.generatedSetterHelperImpl(commentRangeEnd, CTHyperlinkImpl.COMMENTRANGEEND$32, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTHyperlinkImpl.COMMENTRANGEEND$32, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTHyperlinkImpl.COMMENTRANGEEND$32);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.COMMENTRANGEEND$32, i);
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
                    return CTHyperlinkImpl.this.getCustomXmlInsRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTHyperlinkImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTHyperlinkImpl.this.setCustomXmlInsRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTHyperlinkImpl.this.insertNewCustomXmlInsRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTHyperlinkImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTHyperlinkImpl.this.removeCustomXmlInsRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCustomXmlInsRangeStartArray();
                }
            }
            return new CustomXmlInsRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlInsRangeStartArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.CUSTOMXMLINSRANGESTART$34, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlInsRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTHyperlinkImpl.CUSTOMXMLINSRANGESTART$34, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.CUSTOMXMLINSRANGESTART$34);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final CTTrackChange[] customXmlInsRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeStartArray, CTHyperlinkImpl.CUSTOMXMLINSRANGESTART$34);
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final int i, final CTTrackChange customXmlInsRangeStart) {
        this.generatedSetterHelperImpl(customXmlInsRangeStart, CTHyperlinkImpl.CUSTOMXMLINSRANGESTART$34, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTHyperlinkImpl.CUSTOMXMLINSRANGESTART$34, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlInsRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTHyperlinkImpl.CUSTOMXMLINSRANGESTART$34);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.CUSTOMXMLINSRANGESTART$34, i);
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
                    return CTHyperlinkImpl.this.getCustomXmlInsRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTHyperlinkImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTHyperlinkImpl.this.setCustomXmlInsRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTHyperlinkImpl.this.insertNewCustomXmlInsRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTHyperlinkImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTHyperlinkImpl.this.removeCustomXmlInsRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCustomXmlInsRangeEndArray();
                }
            }
            return new CustomXmlInsRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlInsRangeEndArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.CUSTOMXMLINSRANGEEND$36, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlInsRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTHyperlinkImpl.CUSTOMXMLINSRANGEEND$36, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.CUSTOMXMLINSRANGEEND$36);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final CTMarkup[] customXmlInsRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeEndArray, CTHyperlinkImpl.CUSTOMXMLINSRANGEEND$36);
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final int i, final CTMarkup customXmlInsRangeEnd) {
        this.generatedSetterHelperImpl(customXmlInsRangeEnd, CTHyperlinkImpl.CUSTOMXMLINSRANGEEND$36, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTHyperlinkImpl.CUSTOMXMLINSRANGEEND$36, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlInsRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTHyperlinkImpl.CUSTOMXMLINSRANGEEND$36);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.CUSTOMXMLINSRANGEEND$36, i);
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
                    return CTHyperlinkImpl.this.getCustomXmlDelRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTHyperlinkImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTHyperlinkImpl.this.setCustomXmlDelRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTHyperlinkImpl.this.insertNewCustomXmlDelRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTHyperlinkImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTHyperlinkImpl.this.removeCustomXmlDelRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCustomXmlDelRangeStartArray();
                }
            }
            return new CustomXmlDelRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlDelRangeStartArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.CUSTOMXMLDELRANGESTART$38, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlDelRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTHyperlinkImpl.CUSTOMXMLDELRANGESTART$38, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.CUSTOMXMLDELRANGESTART$38);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final CTTrackChange[] customXmlDelRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeStartArray, CTHyperlinkImpl.CUSTOMXMLDELRANGESTART$38);
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final int i, final CTTrackChange customXmlDelRangeStart) {
        this.generatedSetterHelperImpl(customXmlDelRangeStart, CTHyperlinkImpl.CUSTOMXMLDELRANGESTART$38, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTHyperlinkImpl.CUSTOMXMLDELRANGESTART$38, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlDelRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTHyperlinkImpl.CUSTOMXMLDELRANGESTART$38);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.CUSTOMXMLDELRANGESTART$38, i);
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
                    return CTHyperlinkImpl.this.getCustomXmlDelRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTHyperlinkImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTHyperlinkImpl.this.setCustomXmlDelRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTHyperlinkImpl.this.insertNewCustomXmlDelRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTHyperlinkImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTHyperlinkImpl.this.removeCustomXmlDelRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCustomXmlDelRangeEndArray();
                }
            }
            return new CustomXmlDelRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlDelRangeEndArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.CUSTOMXMLDELRANGEEND$40, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlDelRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTHyperlinkImpl.CUSTOMXMLDELRANGEEND$40, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.CUSTOMXMLDELRANGEEND$40);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final CTMarkup[] customXmlDelRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeEndArray, CTHyperlinkImpl.CUSTOMXMLDELRANGEEND$40);
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final int i, final CTMarkup customXmlDelRangeEnd) {
        this.generatedSetterHelperImpl(customXmlDelRangeEnd, CTHyperlinkImpl.CUSTOMXMLDELRANGEEND$40, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTHyperlinkImpl.CUSTOMXMLDELRANGEEND$40, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlDelRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTHyperlinkImpl.CUSTOMXMLDELRANGEEND$40);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.CUSTOMXMLDELRANGEEND$40, i);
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
                    return CTHyperlinkImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTHyperlinkImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTHyperlinkImpl.this.setCustomXmlMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTHyperlinkImpl.this.insertNewCustomXmlMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTHyperlinkImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTHyperlinkImpl.this.removeCustomXmlMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCustomXmlMoveFromRangeStartArray();
                }
            }
            return new CustomXmlMoveFromRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGESTART$42, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGESTART$42);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final CTTrackChange[] customXmlMoveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeStartArray, CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGESTART$42);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final int i, final CTTrackChange customXmlMoveFromRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeStart, CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGESTART$42);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i);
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
                    return CTHyperlinkImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTHyperlinkImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTHyperlinkImpl.this.setCustomXmlMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTHyperlinkImpl.this.insertNewCustomXmlMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTHyperlinkImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTHyperlinkImpl.this.removeCustomXmlMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCustomXmlMoveFromRangeEndArray();
                }
            }
            return new CustomXmlMoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGEEND$44, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGEEND$44);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final CTMarkup[] customXmlMoveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeEndArray, CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGEEND$44);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final int i, final CTMarkup customXmlMoveFromRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeEnd, CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGEEND$44);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i);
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
                    return CTHyperlinkImpl.this.getCustomXmlMoveToRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTHyperlinkImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTHyperlinkImpl.this.setCustomXmlMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTHyperlinkImpl.this.insertNewCustomXmlMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTHyperlinkImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTHyperlinkImpl.this.removeCustomXmlMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCustomXmlMoveToRangeStartArray();
                }
            }
            return new CustomXmlMoveToRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.CUSTOMXMLMOVETORANGESTART$46, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTHyperlinkImpl.CUSTOMXMLMOVETORANGESTART$46, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.CUSTOMXMLMOVETORANGESTART$46);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final CTTrackChange[] customXmlMoveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeStartArray, CTHyperlinkImpl.CUSTOMXMLMOVETORANGESTART$46);
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final int i, final CTTrackChange customXmlMoveToRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeStart, CTHyperlinkImpl.CUSTOMXMLMOVETORANGESTART$46, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTHyperlinkImpl.CUSTOMXMLMOVETORANGESTART$46, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTHyperlinkImpl.CUSTOMXMLMOVETORANGESTART$46);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.CUSTOMXMLMOVETORANGESTART$46, i);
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
                    return CTHyperlinkImpl.this.getCustomXmlMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTHyperlinkImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTHyperlinkImpl.this.setCustomXmlMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTHyperlinkImpl.this.insertNewCustomXmlMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTHyperlinkImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTHyperlinkImpl.this.removeCustomXmlMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfCustomXmlMoveToRangeEndArray();
                }
            }
            return new CustomXmlMoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.CUSTOMXMLMOVETORANGEEND$48, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTHyperlinkImpl.CUSTOMXMLMOVETORANGEEND$48, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.CUSTOMXMLMOVETORANGEEND$48);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final CTMarkup[] customXmlMoveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeEndArray, CTHyperlinkImpl.CUSTOMXMLMOVETORANGEEND$48);
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final int i, final CTMarkup customXmlMoveToRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeEnd, CTHyperlinkImpl.CUSTOMXMLMOVETORANGEEND$48, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTHyperlinkImpl.CUSTOMXMLMOVETORANGEEND$48, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTHyperlinkImpl.CUSTOMXMLMOVETORANGEEND$48);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.CUSTOMXMLMOVETORANGEEND$48, i);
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
                    return CTHyperlinkImpl.this.getInsArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTHyperlinkImpl.this.getInsArray(i);
                    CTHyperlinkImpl.this.setInsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTHyperlinkImpl.this.insertNewIns(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTHyperlinkImpl.this.getInsArray(i);
                    CTHyperlinkImpl.this.removeIns(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfInsArray();
                }
            }
            return new InsList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getInsArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.INS$50, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getInsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTHyperlinkImpl.INS$50, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.INS$50);
        }
    }
    
    @Override
    public void setInsArray(final CTRunTrackChange[] insArray) {
        this.check_orphaned();
        this.arraySetterHelper(insArray, CTHyperlinkImpl.INS$50);
    }
    
    @Override
    public void setInsArray(final int i, final CTRunTrackChange ins) {
        this.generatedSetterHelperImpl(ins, CTHyperlinkImpl.INS$50, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTHyperlinkImpl.INS$50, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTHyperlinkImpl.INS$50);
            return target;
        }
    }
    
    @Override
    public void removeIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.INS$50, i);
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
                    return CTHyperlinkImpl.this.getDelArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTHyperlinkImpl.this.getDelArray(i);
                    CTHyperlinkImpl.this.setDelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTHyperlinkImpl.this.insertNewDel(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTHyperlinkImpl.this.getDelArray(i);
                    CTHyperlinkImpl.this.removeDel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfDelArray();
                }
            }
            return new DelList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getDelArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.DEL$52, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getDelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTHyperlinkImpl.DEL$52, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.DEL$52);
        }
    }
    
    @Override
    public void setDelArray(final CTRunTrackChange[] delArray) {
        this.check_orphaned();
        this.arraySetterHelper(delArray, CTHyperlinkImpl.DEL$52);
    }
    
    @Override
    public void setDelArray(final int i, final CTRunTrackChange del) {
        this.generatedSetterHelperImpl(del, CTHyperlinkImpl.DEL$52, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTHyperlinkImpl.DEL$52, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTHyperlinkImpl.DEL$52);
            return target;
        }
    }
    
    @Override
    public void removeDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.DEL$52, i);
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
                    return CTHyperlinkImpl.this.getMoveFromArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTHyperlinkImpl.this.getMoveFromArray(i);
                    CTHyperlinkImpl.this.setMoveFromArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTHyperlinkImpl.this.insertNewMoveFrom(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTHyperlinkImpl.this.getMoveFromArray(i);
                    CTHyperlinkImpl.this.removeMoveFrom(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfMoveFromArray();
                }
            }
            return new MoveFromList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveFromArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.MOVEFROM$54, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveFromArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTHyperlinkImpl.MOVEFROM$54, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.MOVEFROM$54);
        }
    }
    
    @Override
    public void setMoveFromArray(final CTRunTrackChange[] moveFromArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromArray, CTHyperlinkImpl.MOVEFROM$54);
    }
    
    @Override
    public void setMoveFromArray(final int i, final CTRunTrackChange moveFrom) {
        this.generatedSetterHelperImpl(moveFrom, CTHyperlinkImpl.MOVEFROM$54, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTHyperlinkImpl.MOVEFROM$54, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTHyperlinkImpl.MOVEFROM$54);
            return target;
        }
    }
    
    @Override
    public void removeMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.MOVEFROM$54, i);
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
                    return CTHyperlinkImpl.this.getMoveToArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTHyperlinkImpl.this.getMoveToArray(i);
                    CTHyperlinkImpl.this.setMoveToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTHyperlinkImpl.this.insertNewMoveTo(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTHyperlinkImpl.this.getMoveToArray(i);
                    CTHyperlinkImpl.this.removeMoveTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfMoveToArray();
                }
            }
            return new MoveToList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveToArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.MOVETO$56, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTHyperlinkImpl.MOVETO$56, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.MOVETO$56);
        }
    }
    
    @Override
    public void setMoveToArray(final CTRunTrackChange[] moveToArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToArray, CTHyperlinkImpl.MOVETO$56);
    }
    
    @Override
    public void setMoveToArray(final int i, final CTRunTrackChange moveTo) {
        this.generatedSetterHelperImpl(moveTo, CTHyperlinkImpl.MOVETO$56, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTHyperlinkImpl.MOVETO$56, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTHyperlinkImpl.MOVETO$56);
            return target;
        }
    }
    
    @Override
    public void removeMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.MOVETO$56, i);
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
                    return CTHyperlinkImpl.this.getOMathParaArray(i);
                }
                
                @Override
                public CTOMathPara set(final int i, final CTOMathPara o) {
                    final CTOMathPara old = CTHyperlinkImpl.this.getOMathParaArray(i);
                    CTHyperlinkImpl.this.setOMathParaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMathPara o) {
                    CTHyperlinkImpl.this.insertNewOMathPara(i).set(o);
                }
                
                @Override
                public CTOMathPara remove(final int i) {
                    final CTOMathPara old = CTHyperlinkImpl.this.getOMathParaArray(i);
                    CTHyperlinkImpl.this.removeOMathPara(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfOMathParaArray();
                }
            }
            return new OMathParaList();
        }
    }
    
    @Override
    public CTOMathPara[] getOMathParaArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.OMATHPARA$58, new CTOMathPara[0]);
    }
    
    @Override
    public CTOMathPara getOMathParaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().find_element_user(CTHyperlinkImpl.OMATHPARA$58, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.OMATHPARA$58);
        }
    }
    
    @Override
    public void setOMathParaArray(final CTOMathPara[] oMathParaArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathParaArray, CTHyperlinkImpl.OMATHPARA$58);
    }
    
    @Override
    public void setOMathParaArray(final int i, final CTOMathPara oMathPara) {
        this.generatedSetterHelperImpl(oMathPara, CTHyperlinkImpl.OMATHPARA$58, i, (short)2);
    }
    
    @Override
    public CTOMathPara insertNewOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().insert_element_user(CTHyperlinkImpl.OMATHPARA$58, i);
            return target;
        }
    }
    
    @Override
    public CTOMathPara addNewOMathPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().add_element_user(CTHyperlinkImpl.OMATHPARA$58);
            return target;
        }
    }
    
    @Override
    public void removeOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.OMATHPARA$58, i);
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
                    return CTHyperlinkImpl.this.getOMathArray(i);
                }
                
                @Override
                public CTOMath set(final int i, final CTOMath o) {
                    final CTOMath old = CTHyperlinkImpl.this.getOMathArray(i);
                    CTHyperlinkImpl.this.setOMathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMath o) {
                    CTHyperlinkImpl.this.insertNewOMath(i).set(o);
                }
                
                @Override
                public CTOMath remove(final int i) {
                    final CTOMath old = CTHyperlinkImpl.this.getOMathArray(i);
                    CTHyperlinkImpl.this.removeOMath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfOMathArray();
                }
            }
            return new OMathList();
        }
    }
    
    @Override
    public CTOMath[] getOMathArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.OMATH$60, new CTOMath[0]);
    }
    
    @Override
    public CTOMath getOMathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().find_element_user(CTHyperlinkImpl.OMATH$60, i);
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
            return this.get_store().count_elements(CTHyperlinkImpl.OMATH$60);
        }
    }
    
    @Override
    public void setOMathArray(final CTOMath[] oMathArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathArray, CTHyperlinkImpl.OMATH$60);
    }
    
    @Override
    public void setOMathArray(final int i, final CTOMath oMath) {
        this.generatedSetterHelperImpl(oMath, CTHyperlinkImpl.OMATH$60, i, (short)2);
    }
    
    @Override
    public CTOMath insertNewOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().insert_element_user(CTHyperlinkImpl.OMATH$60, i);
            return target;
        }
    }
    
    @Override
    public CTOMath addNewOMath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().add_element_user(CTHyperlinkImpl.OMATH$60);
            return target;
        }
    }
    
    @Override
    public void removeOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.OMATH$60, i);
        }
    }
    
    @Override
    public List<CTSimpleField> getFldSimpleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FldSimpleList extends AbstractList<CTSimpleField>
            {
                @Override
                public CTSimpleField get(final int i) {
                    return CTHyperlinkImpl.this.getFldSimpleArray(i);
                }
                
                @Override
                public CTSimpleField set(final int i, final CTSimpleField o) {
                    final CTSimpleField old = CTHyperlinkImpl.this.getFldSimpleArray(i);
                    CTHyperlinkImpl.this.setFldSimpleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSimpleField o) {
                    CTHyperlinkImpl.this.insertNewFldSimple(i).set(o);
                }
                
                @Override
                public CTSimpleField remove(final int i) {
                    final CTSimpleField old = CTHyperlinkImpl.this.getFldSimpleArray(i);
                    CTHyperlinkImpl.this.removeFldSimple(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfFldSimpleArray();
                }
            }
            return new FldSimpleList();
        }
    }
    
    @Override
    public CTSimpleField[] getFldSimpleArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.FLDSIMPLE$62, new CTSimpleField[0]);
    }
    
    @Override
    public CTSimpleField getFldSimpleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().find_element_user(CTHyperlinkImpl.FLDSIMPLE$62, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFldSimpleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHyperlinkImpl.FLDSIMPLE$62);
        }
    }
    
    @Override
    public void setFldSimpleArray(final CTSimpleField[] fldSimpleArray) {
        this.check_orphaned();
        this.arraySetterHelper(fldSimpleArray, CTHyperlinkImpl.FLDSIMPLE$62);
    }
    
    @Override
    public void setFldSimpleArray(final int i, final CTSimpleField fldSimple) {
        this.generatedSetterHelperImpl(fldSimple, CTHyperlinkImpl.FLDSIMPLE$62, i, (short)2);
    }
    
    @Override
    public CTSimpleField insertNewFldSimple(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().insert_element_user(CTHyperlinkImpl.FLDSIMPLE$62, i);
            return target;
        }
    }
    
    @Override
    public CTSimpleField addNewFldSimple() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().add_element_user(CTHyperlinkImpl.FLDSIMPLE$62);
            return target;
        }
    }
    
    @Override
    public void removeFldSimple(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.FLDSIMPLE$62, i);
        }
    }
    
    @Override
    public List<CTHyperlink> getHyperlinkList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HyperlinkList extends AbstractList<CTHyperlink>
            {
                @Override
                public CTHyperlink get(final int i) {
                    return CTHyperlinkImpl.this.getHyperlinkArray(i);
                }
                
                @Override
                public CTHyperlink set(final int i, final CTHyperlink o) {
                    final CTHyperlink old = CTHyperlinkImpl.this.getHyperlinkArray(i);
                    CTHyperlinkImpl.this.setHyperlinkArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHyperlink o) {
                    CTHyperlinkImpl.this.insertNewHyperlink(i).set(o);
                }
                
                @Override
                public CTHyperlink remove(final int i) {
                    final CTHyperlink old = CTHyperlinkImpl.this.getHyperlinkArray(i);
                    CTHyperlinkImpl.this.removeHyperlink(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfHyperlinkArray();
                }
            }
            return new HyperlinkList();
        }
    }
    
    @Override
    public CTHyperlink[] getHyperlinkArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.HYPERLINK$64, new CTHyperlink[0]);
    }
    
    @Override
    public CTHyperlink getHyperlinkArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().find_element_user(CTHyperlinkImpl.HYPERLINK$64, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHyperlinkArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHyperlinkImpl.HYPERLINK$64);
        }
    }
    
    @Override
    public void setHyperlinkArray(final CTHyperlink[] hyperlinkArray) {
        this.check_orphaned();
        this.arraySetterHelper(hyperlinkArray, CTHyperlinkImpl.HYPERLINK$64);
    }
    
    @Override
    public void setHyperlinkArray(final int i, final CTHyperlink hyperlink) {
        this.generatedSetterHelperImpl(hyperlink, CTHyperlinkImpl.HYPERLINK$64, i, (short)2);
    }
    
    @Override
    public CTHyperlink insertNewHyperlink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().insert_element_user(CTHyperlinkImpl.HYPERLINK$64, i);
            return target;
        }
    }
    
    @Override
    public CTHyperlink addNewHyperlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().add_element_user(CTHyperlinkImpl.HYPERLINK$64);
            return target;
        }
    }
    
    @Override
    public void removeHyperlink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.HYPERLINK$64, i);
        }
    }
    
    @Override
    public List<CTRel> getSubDocList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SubDocList extends AbstractList<CTRel>
            {
                @Override
                public CTRel get(final int i) {
                    return CTHyperlinkImpl.this.getSubDocArray(i);
                }
                
                @Override
                public CTRel set(final int i, final CTRel o) {
                    final CTRel old = CTHyperlinkImpl.this.getSubDocArray(i);
                    CTHyperlinkImpl.this.setSubDocArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRel o) {
                    CTHyperlinkImpl.this.insertNewSubDoc(i).set(o);
                }
                
                @Override
                public CTRel remove(final int i) {
                    final CTRel old = CTHyperlinkImpl.this.getSubDocArray(i);
                    CTHyperlinkImpl.this.removeSubDoc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHyperlinkImpl.this.sizeOfSubDocArray();
                }
            }
            return new SubDocList();
        }
    }
    
    @Override
    public CTRel[] getSubDocArray() {
        return this.getXmlObjectArray(CTHyperlinkImpl.SUBDOC$66, new CTRel[0]);
    }
    
    @Override
    public CTRel getSubDocArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTHyperlinkImpl.SUBDOC$66, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSubDocArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHyperlinkImpl.SUBDOC$66);
        }
    }
    
    @Override
    public void setSubDocArray(final CTRel[] subDocArray) {
        this.check_orphaned();
        this.arraySetterHelper(subDocArray, CTHyperlinkImpl.SUBDOC$66);
    }
    
    @Override
    public void setSubDocArray(final int i, final CTRel subDoc) {
        this.generatedSetterHelperImpl(subDoc, CTHyperlinkImpl.SUBDOC$66, i, (short)2);
    }
    
    @Override
    public CTRel insertNewSubDoc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().insert_element_user(CTHyperlinkImpl.SUBDOC$66, i);
            return target;
        }
    }
    
    @Override
    public CTRel addNewSubDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTHyperlinkImpl.SUBDOC$66);
            return target;
        }
    }
    
    @Override
    public void removeSubDoc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.SUBDOC$66, i);
        }
    }
    
    @Override
    public String getTgtFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$68);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetTgtFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$68);
            return target;
        }
    }
    
    @Override
    public boolean isSetTgtFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$68) != null;
        }
    }
    
    @Override
    public void setTgtFrame(final String tgtFrame) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$68);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.TGTFRAME$68);
            }
            target.setStringValue(tgtFrame);
        }
    }
    
    @Override
    public void xsetTgtFrame(final STString tgtFrame) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$68);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTHyperlinkImpl.TGTFRAME$68);
            }
            target.set(tgtFrame);
        }
    }
    
    @Override
    public void unsetTgtFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.TGTFRAME$68);
        }
    }
    
    @Override
    public String getTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$70);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$70);
            return target;
        }
    }
    
    @Override
    public boolean isSetTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$70) != null;
        }
    }
    
    @Override
    public void setTooltip(final String tooltip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.TOOLTIP$70);
            }
            target.setStringValue(tooltip);
        }
    }
    
    @Override
    public void xsetTooltip(final STString tooltip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$70);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTHyperlinkImpl.TOOLTIP$70);
            }
            target.set(tooltip);
        }
    }
    
    @Override
    public void unsetTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.TOOLTIP$70);
        }
    }
    
    @Override
    public String getDocLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.DOCLOCATION$72);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetDocLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTHyperlinkImpl.DOCLOCATION$72);
            return target;
        }
    }
    
    @Override
    public boolean isSetDocLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.DOCLOCATION$72) != null;
        }
    }
    
    @Override
    public void setDocLocation(final String docLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.DOCLOCATION$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.DOCLOCATION$72);
            }
            target.setStringValue(docLocation);
        }
    }
    
    @Override
    public void xsetDocLocation(final STString docLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTHyperlinkImpl.DOCLOCATION$72);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTHyperlinkImpl.DOCLOCATION$72);
            }
            target.set(docLocation);
        }
    }
    
    @Override
    public void unsetDocLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.DOCLOCATION$72);
        }
    }
    
    @Override
    public Object getHistory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$74);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetHistory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$74);
            return target;
        }
    }
    
    @Override
    public boolean isSetHistory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$74) != null;
        }
    }
    
    @Override
    public void setHistory(final Object history) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$74);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.HISTORY$74);
            }
            target.setObjectValue(history);
        }
    }
    
    @Override
    public void xsetHistory(final STOnOff history) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$74);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTHyperlinkImpl.HISTORY$74);
            }
            target.set(history);
        }
    }
    
    @Override
    public void unsetHistory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.HISTORY$74);
        }
    }
    
    @Override
    public String getAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ANCHOR$76);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTHyperlinkImpl.ANCHOR$76);
            return target;
        }
    }
    
    @Override
    public boolean isSetAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.ANCHOR$76) != null;
        }
    }
    
    @Override
    public void setAnchor(final String anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ANCHOR$76);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.ANCHOR$76);
            }
            target.setStringValue(anchor);
        }
    }
    
    @Override
    public void xsetAnchor(final STString anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTHyperlinkImpl.ANCHOR$76);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTHyperlinkImpl.ANCHOR$76);
            }
            target.set(anchor);
        }
    }
    
    @Override
    public void unsetAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.ANCHOR$76);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$78);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$78);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.ID$78) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$78);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.ID$78);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$78);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTHyperlinkImpl.ID$78);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.ID$78);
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
        FLDSIMPLE$62 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fldSimple");
        HYPERLINK$64 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hyperlink");
        SUBDOC$66 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "subDoc");
        TGTFRAME$68 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tgtFrame");
        TOOLTIP$70 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tooltip");
        DOCLOCATION$72 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docLocation");
        HISTORY$74 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "history");
        ANCHOR$76 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "anchor");
        ID$78 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
