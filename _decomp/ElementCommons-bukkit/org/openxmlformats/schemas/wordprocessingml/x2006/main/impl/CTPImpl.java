// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STLongHexNumber;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRel;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHyperlink;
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
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCustomXmlRun;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTP;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPImpl extends XmlComplexContentImpl implements CTP
{
    private static final long serialVersionUID = 1L;
    private static final QName PPR$0;
    private static final QName CUSTOMXML$2;
    private static final QName SMARTTAG$4;
    private static final QName SDT$6;
    private static final QName DIR$8;
    private static final QName BDO$10;
    private static final QName R$12;
    private static final QName PROOFERR$14;
    private static final QName PERMSTART$16;
    private static final QName PERMEND$18;
    private static final QName BOOKMARKSTART$20;
    private static final QName BOOKMARKEND$22;
    private static final QName MOVEFROMRANGESTART$24;
    private static final QName MOVEFROMRANGEEND$26;
    private static final QName MOVETORANGESTART$28;
    private static final QName MOVETORANGEEND$30;
    private static final QName COMMENTRANGESTART$32;
    private static final QName COMMENTRANGEEND$34;
    private static final QName CUSTOMXMLINSRANGESTART$36;
    private static final QName CUSTOMXMLINSRANGEEND$38;
    private static final QName CUSTOMXMLDELRANGESTART$40;
    private static final QName CUSTOMXMLDELRANGEEND$42;
    private static final QName CUSTOMXMLMOVEFROMRANGESTART$44;
    private static final QName CUSTOMXMLMOVEFROMRANGEEND$46;
    private static final QName CUSTOMXMLMOVETORANGESTART$48;
    private static final QName CUSTOMXMLMOVETORANGEEND$50;
    private static final QName INS$52;
    private static final QName DEL$54;
    private static final QName MOVEFROM$56;
    private static final QName MOVETO$58;
    private static final QName OMATHPARA$60;
    private static final QName OMATH$62;
    private static final QName FLDSIMPLE$64;
    private static final QName HYPERLINK$66;
    private static final QName SUBDOC$68;
    private static final QName RSIDRPR$70;
    private static final QName RSIDR$72;
    private static final QName RSIDDEL$74;
    private static final QName RSIDP$76;
    private static final QName RSIDRDEFAULT$78;
    
    public CTPImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPPr getPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPr target = null;
            target = (CTPPr)this.get_store().find_element_user(CTPImpl.PPR$0, 0);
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
            return this.get_store().count_elements(CTPImpl.PPR$0) != 0;
        }
    }
    
    @Override
    public void setPPr(final CTPPr pPr) {
        this.generatedSetterHelperImpl(pPr, CTPImpl.PPR$0, 0, (short)1);
    }
    
    @Override
    public CTPPr addNewPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPr target = null;
            target = (CTPPr)this.get_store().add_element_user(CTPImpl.PPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.PPR$0, 0);
        }
    }
    
    @Override
    public List<CTCustomXmlRun> getCustomXmlList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlList extends AbstractList<CTCustomXmlRun>
            {
                @Override
                public CTCustomXmlRun get(final int i) {
                    return CTPImpl.this.getCustomXmlArray(i);
                }
                
                @Override
                public CTCustomXmlRun set(final int i, final CTCustomXmlRun o) {
                    final CTCustomXmlRun old = CTPImpl.this.getCustomXmlArray(i);
                    CTPImpl.this.setCustomXmlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCustomXmlRun o) {
                    CTPImpl.this.insertNewCustomXml(i).set(o);
                }
                
                @Override
                public CTCustomXmlRun remove(final int i) {
                    final CTCustomXmlRun old = CTPImpl.this.getCustomXmlArray(i);
                    CTPImpl.this.removeCustomXml(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCustomXmlArray();
                }
            }
            return new CustomXmlList();
        }
    }
    
    @Override
    public CTCustomXmlRun[] getCustomXmlArray() {
        return this.getXmlObjectArray(CTPImpl.CUSTOMXML$2, new CTCustomXmlRun[0]);
    }
    
    @Override
    public CTCustomXmlRun getCustomXmlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().find_element_user(CTPImpl.CUSTOMXML$2, i);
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
            return this.get_store().count_elements(CTPImpl.CUSTOMXML$2);
        }
    }
    
    @Override
    public void setCustomXmlArray(final CTCustomXmlRun[] customXmlArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlArray, CTPImpl.CUSTOMXML$2);
    }
    
    @Override
    public void setCustomXmlArray(final int i, final CTCustomXmlRun customXml) {
        this.generatedSetterHelperImpl(customXml, CTPImpl.CUSTOMXML$2, i, (short)2);
    }
    
    @Override
    public CTCustomXmlRun insertNewCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().insert_element_user(CTPImpl.CUSTOMXML$2, i);
            return target;
        }
    }
    
    @Override
    public CTCustomXmlRun addNewCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().add_element_user(CTPImpl.CUSTOMXML$2);
            return target;
        }
    }
    
    @Override
    public void removeCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.CUSTOMXML$2, i);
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
                    return CTPImpl.this.getSmartTagArray(i);
                }
                
                @Override
                public CTSmartTagRun set(final int i, final CTSmartTagRun o) {
                    final CTSmartTagRun old = CTPImpl.this.getSmartTagArray(i);
                    CTPImpl.this.setSmartTagArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSmartTagRun o) {
                    CTPImpl.this.insertNewSmartTag(i).set(o);
                }
                
                @Override
                public CTSmartTagRun remove(final int i) {
                    final CTSmartTagRun old = CTPImpl.this.getSmartTagArray(i);
                    CTPImpl.this.removeSmartTag(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfSmartTagArray();
                }
            }
            return new SmartTagList();
        }
    }
    
    @Override
    public CTSmartTagRun[] getSmartTagArray() {
        return this.getXmlObjectArray(CTPImpl.SMARTTAG$4, new CTSmartTagRun[0]);
    }
    
    @Override
    public CTSmartTagRun getSmartTagArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().find_element_user(CTPImpl.SMARTTAG$4, i);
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
            return this.get_store().count_elements(CTPImpl.SMARTTAG$4);
        }
    }
    
    @Override
    public void setSmartTagArray(final CTSmartTagRun[] smartTagArray) {
        this.check_orphaned();
        this.arraySetterHelper(smartTagArray, CTPImpl.SMARTTAG$4);
    }
    
    @Override
    public void setSmartTagArray(final int i, final CTSmartTagRun smartTag) {
        this.generatedSetterHelperImpl(smartTag, CTPImpl.SMARTTAG$4, i, (short)2);
    }
    
    @Override
    public CTSmartTagRun insertNewSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().insert_element_user(CTPImpl.SMARTTAG$4, i);
            return target;
        }
    }
    
    @Override
    public CTSmartTagRun addNewSmartTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().add_element_user(CTPImpl.SMARTTAG$4);
            return target;
        }
    }
    
    @Override
    public void removeSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.SMARTTAG$4, i);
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
                    return CTPImpl.this.getSdtArray(i);
                }
                
                @Override
                public CTSdtRun set(final int i, final CTSdtRun o) {
                    final CTSdtRun old = CTPImpl.this.getSdtArray(i);
                    CTPImpl.this.setSdtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSdtRun o) {
                    CTPImpl.this.insertNewSdt(i).set(o);
                }
                
                @Override
                public CTSdtRun remove(final int i) {
                    final CTSdtRun old = CTPImpl.this.getSdtArray(i);
                    CTPImpl.this.removeSdt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfSdtArray();
                }
            }
            return new SdtList();
        }
    }
    
    @Override
    public CTSdtRun[] getSdtArray() {
        return this.getXmlObjectArray(CTPImpl.SDT$6, new CTSdtRun[0]);
    }
    
    @Override
    public CTSdtRun getSdtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().find_element_user(CTPImpl.SDT$6, i);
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
            return this.get_store().count_elements(CTPImpl.SDT$6);
        }
    }
    
    @Override
    public void setSdtArray(final CTSdtRun[] sdtArray) {
        this.check_orphaned();
        this.arraySetterHelper(sdtArray, CTPImpl.SDT$6);
    }
    
    @Override
    public void setSdtArray(final int i, final CTSdtRun sdt) {
        this.generatedSetterHelperImpl(sdt, CTPImpl.SDT$6, i, (short)2);
    }
    
    @Override
    public CTSdtRun insertNewSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().insert_element_user(CTPImpl.SDT$6, i);
            return target;
        }
    }
    
    @Override
    public CTSdtRun addNewSdt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().add_element_user(CTPImpl.SDT$6);
            return target;
        }
    }
    
    @Override
    public void removeSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.SDT$6, i);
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
                    return CTPImpl.this.getDirArray(i);
                }
                
                @Override
                public CTDirContentRun set(final int i, final CTDirContentRun o) {
                    final CTDirContentRun old = CTPImpl.this.getDirArray(i);
                    CTPImpl.this.setDirArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDirContentRun o) {
                    CTPImpl.this.insertNewDir(i).set(o);
                }
                
                @Override
                public CTDirContentRun remove(final int i) {
                    final CTDirContentRun old = CTPImpl.this.getDirArray(i);
                    CTPImpl.this.removeDir(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfDirArray();
                }
            }
            return new DirList();
        }
    }
    
    @Override
    public CTDirContentRun[] getDirArray() {
        return this.getXmlObjectArray(CTPImpl.DIR$8, new CTDirContentRun[0]);
    }
    
    @Override
    public CTDirContentRun getDirArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().find_element_user(CTPImpl.DIR$8, i);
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
            return this.get_store().count_elements(CTPImpl.DIR$8);
        }
    }
    
    @Override
    public void setDirArray(final CTDirContentRun[] dirArray) {
        this.check_orphaned();
        this.arraySetterHelper(dirArray, CTPImpl.DIR$8);
    }
    
    @Override
    public void setDirArray(final int i, final CTDirContentRun dir) {
        this.generatedSetterHelperImpl(dir, CTPImpl.DIR$8, i, (short)2);
    }
    
    @Override
    public CTDirContentRun insertNewDir(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().insert_element_user(CTPImpl.DIR$8, i);
            return target;
        }
    }
    
    @Override
    public CTDirContentRun addNewDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().add_element_user(CTPImpl.DIR$8);
            return target;
        }
    }
    
    @Override
    public void removeDir(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.DIR$8, i);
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
                    return CTPImpl.this.getBdoArray(i);
                }
                
                @Override
                public CTBdoContentRun set(final int i, final CTBdoContentRun o) {
                    final CTBdoContentRun old = CTPImpl.this.getBdoArray(i);
                    CTPImpl.this.setBdoArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBdoContentRun o) {
                    CTPImpl.this.insertNewBdo(i).set(o);
                }
                
                @Override
                public CTBdoContentRun remove(final int i) {
                    final CTBdoContentRun old = CTPImpl.this.getBdoArray(i);
                    CTPImpl.this.removeBdo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfBdoArray();
                }
            }
            return new BdoList();
        }
    }
    
    @Override
    public CTBdoContentRun[] getBdoArray() {
        return this.getXmlObjectArray(CTPImpl.BDO$10, new CTBdoContentRun[0]);
    }
    
    @Override
    public CTBdoContentRun getBdoArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().find_element_user(CTPImpl.BDO$10, i);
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
            return this.get_store().count_elements(CTPImpl.BDO$10);
        }
    }
    
    @Override
    public void setBdoArray(final CTBdoContentRun[] bdoArray) {
        this.check_orphaned();
        this.arraySetterHelper(bdoArray, CTPImpl.BDO$10);
    }
    
    @Override
    public void setBdoArray(final int i, final CTBdoContentRun bdo) {
        this.generatedSetterHelperImpl(bdo, CTPImpl.BDO$10, i, (short)2);
    }
    
    @Override
    public CTBdoContentRun insertNewBdo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().insert_element_user(CTPImpl.BDO$10, i);
            return target;
        }
    }
    
    @Override
    public CTBdoContentRun addNewBdo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().add_element_user(CTPImpl.BDO$10);
            return target;
        }
    }
    
    @Override
    public void removeBdo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.BDO$10, i);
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
                    return CTPImpl.this.getRArray(i);
                }
                
                @Override
                public CTR set(final int i, final CTR o) {
                    final CTR old = CTPImpl.this.getRArray(i);
                    CTPImpl.this.setRArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTR o) {
                    CTPImpl.this.insertNewR(i).set(o);
                }
                
                @Override
                public CTR remove(final int i) {
                    final CTR old = CTPImpl.this.getRArray(i);
                    CTPImpl.this.removeR(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfRArray();
                }
            }
            return new RList();
        }
    }
    
    @Override
    public CTR[] getRArray() {
        return this.getXmlObjectArray(CTPImpl.R$12, new CTR[0]);
    }
    
    @Override
    public CTR getRArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().find_element_user(CTPImpl.R$12, i);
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
            return this.get_store().count_elements(CTPImpl.R$12);
        }
    }
    
    @Override
    public void setRArray(final CTR[] rArray) {
        this.check_orphaned();
        this.arraySetterHelper(rArray, CTPImpl.R$12);
    }
    
    @Override
    public void setRArray(final int i, final CTR r) {
        this.generatedSetterHelperImpl(r, CTPImpl.R$12, i, (short)2);
    }
    
    @Override
    public CTR insertNewR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().insert_element_user(CTPImpl.R$12, i);
            return target;
        }
    }
    
    @Override
    public CTR addNewR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().add_element_user(CTPImpl.R$12);
            return target;
        }
    }
    
    @Override
    public void removeR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.R$12, i);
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
                    return CTPImpl.this.getProofErrArray(i);
                }
                
                @Override
                public CTProofErr set(final int i, final CTProofErr o) {
                    final CTProofErr old = CTPImpl.this.getProofErrArray(i);
                    CTPImpl.this.setProofErrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTProofErr o) {
                    CTPImpl.this.insertNewProofErr(i).set(o);
                }
                
                @Override
                public CTProofErr remove(final int i) {
                    final CTProofErr old = CTPImpl.this.getProofErrArray(i);
                    CTPImpl.this.removeProofErr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfProofErrArray();
                }
            }
            return new ProofErrList();
        }
    }
    
    @Override
    public CTProofErr[] getProofErrArray() {
        return this.getXmlObjectArray(CTPImpl.PROOFERR$14, new CTProofErr[0]);
    }
    
    @Override
    public CTProofErr getProofErrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().find_element_user(CTPImpl.PROOFERR$14, i);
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
            return this.get_store().count_elements(CTPImpl.PROOFERR$14);
        }
    }
    
    @Override
    public void setProofErrArray(final CTProofErr[] proofErrArray) {
        this.check_orphaned();
        this.arraySetterHelper(proofErrArray, CTPImpl.PROOFERR$14);
    }
    
    @Override
    public void setProofErrArray(final int i, final CTProofErr proofErr) {
        this.generatedSetterHelperImpl(proofErr, CTPImpl.PROOFERR$14, i, (short)2);
    }
    
    @Override
    public CTProofErr insertNewProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().insert_element_user(CTPImpl.PROOFERR$14, i);
            return target;
        }
    }
    
    @Override
    public CTProofErr addNewProofErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().add_element_user(CTPImpl.PROOFERR$14);
            return target;
        }
    }
    
    @Override
    public void removeProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.PROOFERR$14, i);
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
                    return CTPImpl.this.getPermStartArray(i);
                }
                
                @Override
                public CTPermStart set(final int i, final CTPermStart o) {
                    final CTPermStart old = CTPImpl.this.getPermStartArray(i);
                    CTPImpl.this.setPermStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPermStart o) {
                    CTPImpl.this.insertNewPermStart(i).set(o);
                }
                
                @Override
                public CTPermStart remove(final int i) {
                    final CTPermStart old = CTPImpl.this.getPermStartArray(i);
                    CTPImpl.this.removePermStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfPermStartArray();
                }
            }
            return new PermStartList();
        }
    }
    
    @Override
    public CTPermStart[] getPermStartArray() {
        return this.getXmlObjectArray(CTPImpl.PERMSTART$16, new CTPermStart[0]);
    }
    
    @Override
    public CTPermStart getPermStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().find_element_user(CTPImpl.PERMSTART$16, i);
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
            return this.get_store().count_elements(CTPImpl.PERMSTART$16);
        }
    }
    
    @Override
    public void setPermStartArray(final CTPermStart[] permStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(permStartArray, CTPImpl.PERMSTART$16);
    }
    
    @Override
    public void setPermStartArray(final int i, final CTPermStart permStart) {
        this.generatedSetterHelperImpl(permStart, CTPImpl.PERMSTART$16, i, (short)2);
    }
    
    @Override
    public CTPermStart insertNewPermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().insert_element_user(CTPImpl.PERMSTART$16, i);
            return target;
        }
    }
    
    @Override
    public CTPermStart addNewPermStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().add_element_user(CTPImpl.PERMSTART$16);
            return target;
        }
    }
    
    @Override
    public void removePermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.PERMSTART$16, i);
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
                    return CTPImpl.this.getPermEndArray(i);
                }
                
                @Override
                public CTPerm set(final int i, final CTPerm o) {
                    final CTPerm old = CTPImpl.this.getPermEndArray(i);
                    CTPImpl.this.setPermEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPerm o) {
                    CTPImpl.this.insertNewPermEnd(i).set(o);
                }
                
                @Override
                public CTPerm remove(final int i) {
                    final CTPerm old = CTPImpl.this.getPermEndArray(i);
                    CTPImpl.this.removePermEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfPermEndArray();
                }
            }
            return new PermEndList();
        }
    }
    
    @Override
    public CTPerm[] getPermEndArray() {
        return this.getXmlObjectArray(CTPImpl.PERMEND$18, new CTPerm[0]);
    }
    
    @Override
    public CTPerm getPermEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().find_element_user(CTPImpl.PERMEND$18, i);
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
            return this.get_store().count_elements(CTPImpl.PERMEND$18);
        }
    }
    
    @Override
    public void setPermEndArray(final CTPerm[] permEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(permEndArray, CTPImpl.PERMEND$18);
    }
    
    @Override
    public void setPermEndArray(final int i, final CTPerm permEnd) {
        this.generatedSetterHelperImpl(permEnd, CTPImpl.PERMEND$18, i, (short)2);
    }
    
    @Override
    public CTPerm insertNewPermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().insert_element_user(CTPImpl.PERMEND$18, i);
            return target;
        }
    }
    
    @Override
    public CTPerm addNewPermEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().add_element_user(CTPImpl.PERMEND$18);
            return target;
        }
    }
    
    @Override
    public void removePermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.PERMEND$18, i);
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
                    return CTPImpl.this.getBookmarkStartArray(i);
                }
                
                @Override
                public CTBookmark set(final int i, final CTBookmark o) {
                    final CTBookmark old = CTPImpl.this.getBookmarkStartArray(i);
                    CTPImpl.this.setBookmarkStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBookmark o) {
                    CTPImpl.this.insertNewBookmarkStart(i).set(o);
                }
                
                @Override
                public CTBookmark remove(final int i) {
                    final CTBookmark old = CTPImpl.this.getBookmarkStartArray(i);
                    CTPImpl.this.removeBookmarkStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfBookmarkStartArray();
                }
            }
            return new BookmarkStartList();
        }
    }
    
    @Override
    public CTBookmark[] getBookmarkStartArray() {
        return this.getXmlObjectArray(CTPImpl.BOOKMARKSTART$20, new CTBookmark[0]);
    }
    
    @Override
    public CTBookmark getBookmarkStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().find_element_user(CTPImpl.BOOKMARKSTART$20, i);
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
            return this.get_store().count_elements(CTPImpl.BOOKMARKSTART$20);
        }
    }
    
    @Override
    public void setBookmarkStartArray(final CTBookmark[] bookmarkStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkStartArray, CTPImpl.BOOKMARKSTART$20);
    }
    
    @Override
    public void setBookmarkStartArray(final int i, final CTBookmark bookmarkStart) {
        this.generatedSetterHelperImpl(bookmarkStart, CTPImpl.BOOKMARKSTART$20, i, (short)2);
    }
    
    @Override
    public CTBookmark insertNewBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().insert_element_user(CTPImpl.BOOKMARKSTART$20, i);
            return target;
        }
    }
    
    @Override
    public CTBookmark addNewBookmarkStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().add_element_user(CTPImpl.BOOKMARKSTART$20);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.BOOKMARKSTART$20, i);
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
                    return CTPImpl.this.getBookmarkEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTPImpl.this.getBookmarkEndArray(i);
                    CTPImpl.this.setBookmarkEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTPImpl.this.insertNewBookmarkEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTPImpl.this.getBookmarkEndArray(i);
                    CTPImpl.this.removeBookmarkEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfBookmarkEndArray();
                }
            }
            return new BookmarkEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getBookmarkEndArray() {
        return this.getXmlObjectArray(CTPImpl.BOOKMARKEND$22, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getBookmarkEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTPImpl.BOOKMARKEND$22, i);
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
            return this.get_store().count_elements(CTPImpl.BOOKMARKEND$22);
        }
    }
    
    @Override
    public void setBookmarkEndArray(final CTMarkupRange[] bookmarkEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkEndArray, CTPImpl.BOOKMARKEND$22);
    }
    
    @Override
    public void setBookmarkEndArray(final int i, final CTMarkupRange bookmarkEnd) {
        this.generatedSetterHelperImpl(bookmarkEnd, CTPImpl.BOOKMARKEND$22, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTPImpl.BOOKMARKEND$22, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewBookmarkEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTPImpl.BOOKMARKEND$22);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.BOOKMARKEND$22, i);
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
                    return CTPImpl.this.getMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTPImpl.this.getMoveFromRangeStartArray(i);
                    CTPImpl.this.setMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTPImpl.this.insertNewMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTPImpl.this.getMoveFromRangeStartArray(i);
                    CTPImpl.this.removeMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfMoveFromRangeStartArray();
                }
            }
            return new MoveFromRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTPImpl.MOVEFROMRANGESTART$24, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTPImpl.MOVEFROMRANGESTART$24, i);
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
            return this.get_store().count_elements(CTPImpl.MOVEFROMRANGESTART$24);
        }
    }
    
    @Override
    public void setMoveFromRangeStartArray(final CTMoveBookmark[] moveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeStartArray, CTPImpl.MOVEFROMRANGESTART$24);
    }
    
    @Override
    public void setMoveFromRangeStartArray(final int i, final CTMoveBookmark moveFromRangeStart) {
        this.generatedSetterHelperImpl(moveFromRangeStart, CTPImpl.MOVEFROMRANGESTART$24, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTPImpl.MOVEFROMRANGESTART$24, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTPImpl.MOVEFROMRANGESTART$24);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.MOVEFROMRANGESTART$24, i);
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
                    return CTPImpl.this.getMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTPImpl.this.getMoveFromRangeEndArray(i);
                    CTPImpl.this.setMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTPImpl.this.insertNewMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTPImpl.this.getMoveFromRangeEndArray(i);
                    CTPImpl.this.removeMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfMoveFromRangeEndArray();
                }
            }
            return new MoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTPImpl.MOVEFROMRANGEEND$26, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTPImpl.MOVEFROMRANGEEND$26, i);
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
            return this.get_store().count_elements(CTPImpl.MOVEFROMRANGEEND$26);
        }
    }
    
    @Override
    public void setMoveFromRangeEndArray(final CTMarkupRange[] moveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeEndArray, CTPImpl.MOVEFROMRANGEEND$26);
    }
    
    @Override
    public void setMoveFromRangeEndArray(final int i, final CTMarkupRange moveFromRangeEnd) {
        this.generatedSetterHelperImpl(moveFromRangeEnd, CTPImpl.MOVEFROMRANGEEND$26, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTPImpl.MOVEFROMRANGEEND$26, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTPImpl.MOVEFROMRANGEEND$26);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.MOVEFROMRANGEEND$26, i);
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
                    return CTPImpl.this.getMoveToRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTPImpl.this.getMoveToRangeStartArray(i);
                    CTPImpl.this.setMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTPImpl.this.insertNewMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTPImpl.this.getMoveToRangeStartArray(i);
                    CTPImpl.this.removeMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfMoveToRangeStartArray();
                }
            }
            return new MoveToRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTPImpl.MOVETORANGESTART$28, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTPImpl.MOVETORANGESTART$28, i);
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
            return this.get_store().count_elements(CTPImpl.MOVETORANGESTART$28);
        }
    }
    
    @Override
    public void setMoveToRangeStartArray(final CTMoveBookmark[] moveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeStartArray, CTPImpl.MOVETORANGESTART$28);
    }
    
    @Override
    public void setMoveToRangeStartArray(final int i, final CTMoveBookmark moveToRangeStart) {
        this.generatedSetterHelperImpl(moveToRangeStart, CTPImpl.MOVETORANGESTART$28, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTPImpl.MOVETORANGESTART$28, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTPImpl.MOVETORANGESTART$28);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.MOVETORANGESTART$28, i);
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
                    return CTPImpl.this.getMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTPImpl.this.getMoveToRangeEndArray(i);
                    CTPImpl.this.setMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTPImpl.this.insertNewMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTPImpl.this.getMoveToRangeEndArray(i);
                    CTPImpl.this.removeMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfMoveToRangeEndArray();
                }
            }
            return new MoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTPImpl.MOVETORANGEEND$30, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTPImpl.MOVETORANGEEND$30, i);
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
            return this.get_store().count_elements(CTPImpl.MOVETORANGEEND$30);
        }
    }
    
    @Override
    public void setMoveToRangeEndArray(final CTMarkupRange[] moveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeEndArray, CTPImpl.MOVETORANGEEND$30);
    }
    
    @Override
    public void setMoveToRangeEndArray(final int i, final CTMarkupRange moveToRangeEnd) {
        this.generatedSetterHelperImpl(moveToRangeEnd, CTPImpl.MOVETORANGEEND$30, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTPImpl.MOVETORANGEEND$30, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTPImpl.MOVETORANGEEND$30);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.MOVETORANGEEND$30, i);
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
                    return CTPImpl.this.getCommentRangeStartArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTPImpl.this.getCommentRangeStartArray(i);
                    CTPImpl.this.setCommentRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTPImpl.this.insertNewCommentRangeStart(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTPImpl.this.getCommentRangeStartArray(i);
                    CTPImpl.this.removeCommentRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCommentRangeStartArray();
                }
            }
            return new CommentRangeStartList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeStartArray() {
        return this.getXmlObjectArray(CTPImpl.COMMENTRANGESTART$32, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTPImpl.COMMENTRANGESTART$32, i);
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
            return this.get_store().count_elements(CTPImpl.COMMENTRANGESTART$32);
        }
    }
    
    @Override
    public void setCommentRangeStartArray(final CTMarkupRange[] commentRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeStartArray, CTPImpl.COMMENTRANGESTART$32);
    }
    
    @Override
    public void setCommentRangeStartArray(final int i, final CTMarkupRange commentRangeStart) {
        this.generatedSetterHelperImpl(commentRangeStart, CTPImpl.COMMENTRANGESTART$32, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTPImpl.COMMENTRANGESTART$32, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTPImpl.COMMENTRANGESTART$32);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.COMMENTRANGESTART$32, i);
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
                    return CTPImpl.this.getCommentRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTPImpl.this.getCommentRangeEndArray(i);
                    CTPImpl.this.setCommentRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTPImpl.this.insertNewCommentRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTPImpl.this.getCommentRangeEndArray(i);
                    CTPImpl.this.removeCommentRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCommentRangeEndArray();
                }
            }
            return new CommentRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeEndArray() {
        return this.getXmlObjectArray(CTPImpl.COMMENTRANGEEND$34, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTPImpl.COMMENTRANGEEND$34, i);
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
            return this.get_store().count_elements(CTPImpl.COMMENTRANGEEND$34);
        }
    }
    
    @Override
    public void setCommentRangeEndArray(final CTMarkupRange[] commentRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeEndArray, CTPImpl.COMMENTRANGEEND$34);
    }
    
    @Override
    public void setCommentRangeEndArray(final int i, final CTMarkupRange commentRangeEnd) {
        this.generatedSetterHelperImpl(commentRangeEnd, CTPImpl.COMMENTRANGEEND$34, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTPImpl.COMMENTRANGEEND$34, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTPImpl.COMMENTRANGEEND$34);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.COMMENTRANGEEND$34, i);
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
                    return CTPImpl.this.getCustomXmlInsRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTPImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTPImpl.this.setCustomXmlInsRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTPImpl.this.insertNewCustomXmlInsRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTPImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTPImpl.this.removeCustomXmlInsRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCustomXmlInsRangeStartArray();
                }
            }
            return new CustomXmlInsRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlInsRangeStartArray() {
        return this.getXmlObjectArray(CTPImpl.CUSTOMXMLINSRANGESTART$36, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlInsRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTPImpl.CUSTOMXMLINSRANGESTART$36, i);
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
            return this.get_store().count_elements(CTPImpl.CUSTOMXMLINSRANGESTART$36);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final CTTrackChange[] customXmlInsRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeStartArray, CTPImpl.CUSTOMXMLINSRANGESTART$36);
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final int i, final CTTrackChange customXmlInsRangeStart) {
        this.generatedSetterHelperImpl(customXmlInsRangeStart, CTPImpl.CUSTOMXMLINSRANGESTART$36, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTPImpl.CUSTOMXMLINSRANGESTART$36, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlInsRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTPImpl.CUSTOMXMLINSRANGESTART$36);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.CUSTOMXMLINSRANGESTART$36, i);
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
                    return CTPImpl.this.getCustomXmlInsRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTPImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTPImpl.this.setCustomXmlInsRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTPImpl.this.insertNewCustomXmlInsRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTPImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTPImpl.this.removeCustomXmlInsRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCustomXmlInsRangeEndArray();
                }
            }
            return new CustomXmlInsRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlInsRangeEndArray() {
        return this.getXmlObjectArray(CTPImpl.CUSTOMXMLINSRANGEEND$38, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlInsRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTPImpl.CUSTOMXMLINSRANGEEND$38, i);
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
            return this.get_store().count_elements(CTPImpl.CUSTOMXMLINSRANGEEND$38);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final CTMarkup[] customXmlInsRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeEndArray, CTPImpl.CUSTOMXMLINSRANGEEND$38);
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final int i, final CTMarkup customXmlInsRangeEnd) {
        this.generatedSetterHelperImpl(customXmlInsRangeEnd, CTPImpl.CUSTOMXMLINSRANGEEND$38, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTPImpl.CUSTOMXMLINSRANGEEND$38, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlInsRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTPImpl.CUSTOMXMLINSRANGEEND$38);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.CUSTOMXMLINSRANGEEND$38, i);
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
                    return CTPImpl.this.getCustomXmlDelRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTPImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTPImpl.this.setCustomXmlDelRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTPImpl.this.insertNewCustomXmlDelRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTPImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTPImpl.this.removeCustomXmlDelRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCustomXmlDelRangeStartArray();
                }
            }
            return new CustomXmlDelRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlDelRangeStartArray() {
        return this.getXmlObjectArray(CTPImpl.CUSTOMXMLDELRANGESTART$40, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlDelRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTPImpl.CUSTOMXMLDELRANGESTART$40, i);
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
            return this.get_store().count_elements(CTPImpl.CUSTOMXMLDELRANGESTART$40);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final CTTrackChange[] customXmlDelRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeStartArray, CTPImpl.CUSTOMXMLDELRANGESTART$40);
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final int i, final CTTrackChange customXmlDelRangeStart) {
        this.generatedSetterHelperImpl(customXmlDelRangeStart, CTPImpl.CUSTOMXMLDELRANGESTART$40, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTPImpl.CUSTOMXMLDELRANGESTART$40, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlDelRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTPImpl.CUSTOMXMLDELRANGESTART$40);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.CUSTOMXMLDELRANGESTART$40, i);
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
                    return CTPImpl.this.getCustomXmlDelRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTPImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTPImpl.this.setCustomXmlDelRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTPImpl.this.insertNewCustomXmlDelRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTPImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTPImpl.this.removeCustomXmlDelRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCustomXmlDelRangeEndArray();
                }
            }
            return new CustomXmlDelRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlDelRangeEndArray() {
        return this.getXmlObjectArray(CTPImpl.CUSTOMXMLDELRANGEEND$42, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlDelRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTPImpl.CUSTOMXMLDELRANGEEND$42, i);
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
            return this.get_store().count_elements(CTPImpl.CUSTOMXMLDELRANGEEND$42);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final CTMarkup[] customXmlDelRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeEndArray, CTPImpl.CUSTOMXMLDELRANGEEND$42);
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final int i, final CTMarkup customXmlDelRangeEnd) {
        this.generatedSetterHelperImpl(customXmlDelRangeEnd, CTPImpl.CUSTOMXMLDELRANGEEND$42, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTPImpl.CUSTOMXMLDELRANGEEND$42, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlDelRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTPImpl.CUSTOMXMLDELRANGEEND$42);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.CUSTOMXMLDELRANGEEND$42, i);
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
                    return CTPImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTPImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTPImpl.this.setCustomXmlMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTPImpl.this.insertNewCustomXmlMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTPImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTPImpl.this.removeCustomXmlMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCustomXmlMoveFromRangeStartArray();
                }
            }
            return new CustomXmlMoveFromRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTPImpl.CUSTOMXMLMOVEFROMRANGESTART$44, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTPImpl.CUSTOMXMLMOVEFROMRANGESTART$44, i);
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
            return this.get_store().count_elements(CTPImpl.CUSTOMXMLMOVEFROMRANGESTART$44);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final CTTrackChange[] customXmlMoveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeStartArray, CTPImpl.CUSTOMXMLMOVEFROMRANGESTART$44);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final int i, final CTTrackChange customXmlMoveFromRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeStart, CTPImpl.CUSTOMXMLMOVEFROMRANGESTART$44, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTPImpl.CUSTOMXMLMOVEFROMRANGESTART$44, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTPImpl.CUSTOMXMLMOVEFROMRANGESTART$44);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.CUSTOMXMLMOVEFROMRANGESTART$44, i);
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
                    return CTPImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTPImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTPImpl.this.setCustomXmlMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTPImpl.this.insertNewCustomXmlMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTPImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTPImpl.this.removeCustomXmlMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCustomXmlMoveFromRangeEndArray();
                }
            }
            return new CustomXmlMoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTPImpl.CUSTOMXMLMOVEFROMRANGEEND$46, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTPImpl.CUSTOMXMLMOVEFROMRANGEEND$46, i);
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
            return this.get_store().count_elements(CTPImpl.CUSTOMXMLMOVEFROMRANGEEND$46);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final CTMarkup[] customXmlMoveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeEndArray, CTPImpl.CUSTOMXMLMOVEFROMRANGEEND$46);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final int i, final CTMarkup customXmlMoveFromRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeEnd, CTPImpl.CUSTOMXMLMOVEFROMRANGEEND$46, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTPImpl.CUSTOMXMLMOVEFROMRANGEEND$46, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTPImpl.CUSTOMXMLMOVEFROMRANGEEND$46);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.CUSTOMXMLMOVEFROMRANGEEND$46, i);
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
                    return CTPImpl.this.getCustomXmlMoveToRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTPImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTPImpl.this.setCustomXmlMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTPImpl.this.insertNewCustomXmlMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTPImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTPImpl.this.removeCustomXmlMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCustomXmlMoveToRangeStartArray();
                }
            }
            return new CustomXmlMoveToRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTPImpl.CUSTOMXMLMOVETORANGESTART$48, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTPImpl.CUSTOMXMLMOVETORANGESTART$48, i);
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
            return this.get_store().count_elements(CTPImpl.CUSTOMXMLMOVETORANGESTART$48);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final CTTrackChange[] customXmlMoveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeStartArray, CTPImpl.CUSTOMXMLMOVETORANGESTART$48);
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final int i, final CTTrackChange customXmlMoveToRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeStart, CTPImpl.CUSTOMXMLMOVETORANGESTART$48, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTPImpl.CUSTOMXMLMOVETORANGESTART$48, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTPImpl.CUSTOMXMLMOVETORANGESTART$48);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.CUSTOMXMLMOVETORANGESTART$48, i);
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
                    return CTPImpl.this.getCustomXmlMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTPImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTPImpl.this.setCustomXmlMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTPImpl.this.insertNewCustomXmlMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTPImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTPImpl.this.removeCustomXmlMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfCustomXmlMoveToRangeEndArray();
                }
            }
            return new CustomXmlMoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTPImpl.CUSTOMXMLMOVETORANGEEND$50, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTPImpl.CUSTOMXMLMOVETORANGEEND$50, i);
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
            return this.get_store().count_elements(CTPImpl.CUSTOMXMLMOVETORANGEEND$50);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final CTMarkup[] customXmlMoveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeEndArray, CTPImpl.CUSTOMXMLMOVETORANGEEND$50);
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final int i, final CTMarkup customXmlMoveToRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeEnd, CTPImpl.CUSTOMXMLMOVETORANGEEND$50, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTPImpl.CUSTOMXMLMOVETORANGEEND$50, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTPImpl.CUSTOMXMLMOVETORANGEEND$50);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.CUSTOMXMLMOVETORANGEEND$50, i);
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
                    return CTPImpl.this.getInsArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTPImpl.this.getInsArray(i);
                    CTPImpl.this.setInsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTPImpl.this.insertNewIns(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTPImpl.this.getInsArray(i);
                    CTPImpl.this.removeIns(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfInsArray();
                }
            }
            return new InsList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getInsArray() {
        return this.getXmlObjectArray(CTPImpl.INS$52, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getInsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTPImpl.INS$52, i);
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
            return this.get_store().count_elements(CTPImpl.INS$52);
        }
    }
    
    @Override
    public void setInsArray(final CTRunTrackChange[] insArray) {
        this.check_orphaned();
        this.arraySetterHelper(insArray, CTPImpl.INS$52);
    }
    
    @Override
    public void setInsArray(final int i, final CTRunTrackChange ins) {
        this.generatedSetterHelperImpl(ins, CTPImpl.INS$52, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTPImpl.INS$52, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTPImpl.INS$52);
            return target;
        }
    }
    
    @Override
    public void removeIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.INS$52, i);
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
                    return CTPImpl.this.getDelArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTPImpl.this.getDelArray(i);
                    CTPImpl.this.setDelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTPImpl.this.insertNewDel(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTPImpl.this.getDelArray(i);
                    CTPImpl.this.removeDel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfDelArray();
                }
            }
            return new DelList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getDelArray() {
        return this.getXmlObjectArray(CTPImpl.DEL$54, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getDelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTPImpl.DEL$54, i);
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
            return this.get_store().count_elements(CTPImpl.DEL$54);
        }
    }
    
    @Override
    public void setDelArray(final CTRunTrackChange[] delArray) {
        this.check_orphaned();
        this.arraySetterHelper(delArray, CTPImpl.DEL$54);
    }
    
    @Override
    public void setDelArray(final int i, final CTRunTrackChange del) {
        this.generatedSetterHelperImpl(del, CTPImpl.DEL$54, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTPImpl.DEL$54, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTPImpl.DEL$54);
            return target;
        }
    }
    
    @Override
    public void removeDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.DEL$54, i);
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
                    return CTPImpl.this.getMoveFromArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTPImpl.this.getMoveFromArray(i);
                    CTPImpl.this.setMoveFromArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTPImpl.this.insertNewMoveFrom(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTPImpl.this.getMoveFromArray(i);
                    CTPImpl.this.removeMoveFrom(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfMoveFromArray();
                }
            }
            return new MoveFromList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveFromArray() {
        return this.getXmlObjectArray(CTPImpl.MOVEFROM$56, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveFromArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTPImpl.MOVEFROM$56, i);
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
            return this.get_store().count_elements(CTPImpl.MOVEFROM$56);
        }
    }
    
    @Override
    public void setMoveFromArray(final CTRunTrackChange[] moveFromArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromArray, CTPImpl.MOVEFROM$56);
    }
    
    @Override
    public void setMoveFromArray(final int i, final CTRunTrackChange moveFrom) {
        this.generatedSetterHelperImpl(moveFrom, CTPImpl.MOVEFROM$56, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTPImpl.MOVEFROM$56, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTPImpl.MOVEFROM$56);
            return target;
        }
    }
    
    @Override
    public void removeMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.MOVEFROM$56, i);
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
                    return CTPImpl.this.getMoveToArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTPImpl.this.getMoveToArray(i);
                    CTPImpl.this.setMoveToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTPImpl.this.insertNewMoveTo(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTPImpl.this.getMoveToArray(i);
                    CTPImpl.this.removeMoveTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfMoveToArray();
                }
            }
            return new MoveToList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveToArray() {
        return this.getXmlObjectArray(CTPImpl.MOVETO$58, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTPImpl.MOVETO$58, i);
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
            return this.get_store().count_elements(CTPImpl.MOVETO$58);
        }
    }
    
    @Override
    public void setMoveToArray(final CTRunTrackChange[] moveToArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToArray, CTPImpl.MOVETO$58);
    }
    
    @Override
    public void setMoveToArray(final int i, final CTRunTrackChange moveTo) {
        this.generatedSetterHelperImpl(moveTo, CTPImpl.MOVETO$58, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTPImpl.MOVETO$58, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTPImpl.MOVETO$58);
            return target;
        }
    }
    
    @Override
    public void removeMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.MOVETO$58, i);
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
                    return CTPImpl.this.getOMathParaArray(i);
                }
                
                @Override
                public CTOMathPara set(final int i, final CTOMathPara o) {
                    final CTOMathPara old = CTPImpl.this.getOMathParaArray(i);
                    CTPImpl.this.setOMathParaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMathPara o) {
                    CTPImpl.this.insertNewOMathPara(i).set(o);
                }
                
                @Override
                public CTOMathPara remove(final int i) {
                    final CTOMathPara old = CTPImpl.this.getOMathParaArray(i);
                    CTPImpl.this.removeOMathPara(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfOMathParaArray();
                }
            }
            return new OMathParaList();
        }
    }
    
    @Override
    public CTOMathPara[] getOMathParaArray() {
        return this.getXmlObjectArray(CTPImpl.OMATHPARA$60, new CTOMathPara[0]);
    }
    
    @Override
    public CTOMathPara getOMathParaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().find_element_user(CTPImpl.OMATHPARA$60, i);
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
            return this.get_store().count_elements(CTPImpl.OMATHPARA$60);
        }
    }
    
    @Override
    public void setOMathParaArray(final CTOMathPara[] oMathParaArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathParaArray, CTPImpl.OMATHPARA$60);
    }
    
    @Override
    public void setOMathParaArray(final int i, final CTOMathPara oMathPara) {
        this.generatedSetterHelperImpl(oMathPara, CTPImpl.OMATHPARA$60, i, (short)2);
    }
    
    @Override
    public CTOMathPara insertNewOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().insert_element_user(CTPImpl.OMATHPARA$60, i);
            return target;
        }
    }
    
    @Override
    public CTOMathPara addNewOMathPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().add_element_user(CTPImpl.OMATHPARA$60);
            return target;
        }
    }
    
    @Override
    public void removeOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.OMATHPARA$60, i);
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
                    return CTPImpl.this.getOMathArray(i);
                }
                
                @Override
                public CTOMath set(final int i, final CTOMath o) {
                    final CTOMath old = CTPImpl.this.getOMathArray(i);
                    CTPImpl.this.setOMathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMath o) {
                    CTPImpl.this.insertNewOMath(i).set(o);
                }
                
                @Override
                public CTOMath remove(final int i) {
                    final CTOMath old = CTPImpl.this.getOMathArray(i);
                    CTPImpl.this.removeOMath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfOMathArray();
                }
            }
            return new OMathList();
        }
    }
    
    @Override
    public CTOMath[] getOMathArray() {
        return this.getXmlObjectArray(CTPImpl.OMATH$62, new CTOMath[0]);
    }
    
    @Override
    public CTOMath getOMathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().find_element_user(CTPImpl.OMATH$62, i);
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
            return this.get_store().count_elements(CTPImpl.OMATH$62);
        }
    }
    
    @Override
    public void setOMathArray(final CTOMath[] oMathArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathArray, CTPImpl.OMATH$62);
    }
    
    @Override
    public void setOMathArray(final int i, final CTOMath oMath) {
        this.generatedSetterHelperImpl(oMath, CTPImpl.OMATH$62, i, (short)2);
    }
    
    @Override
    public CTOMath insertNewOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().insert_element_user(CTPImpl.OMATH$62, i);
            return target;
        }
    }
    
    @Override
    public CTOMath addNewOMath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().add_element_user(CTPImpl.OMATH$62);
            return target;
        }
    }
    
    @Override
    public void removeOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.OMATH$62, i);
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
                    return CTPImpl.this.getFldSimpleArray(i);
                }
                
                @Override
                public CTSimpleField set(final int i, final CTSimpleField o) {
                    final CTSimpleField old = CTPImpl.this.getFldSimpleArray(i);
                    CTPImpl.this.setFldSimpleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSimpleField o) {
                    CTPImpl.this.insertNewFldSimple(i).set(o);
                }
                
                @Override
                public CTSimpleField remove(final int i) {
                    final CTSimpleField old = CTPImpl.this.getFldSimpleArray(i);
                    CTPImpl.this.removeFldSimple(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfFldSimpleArray();
                }
            }
            return new FldSimpleList();
        }
    }
    
    @Override
    public CTSimpleField[] getFldSimpleArray() {
        return this.getXmlObjectArray(CTPImpl.FLDSIMPLE$64, new CTSimpleField[0]);
    }
    
    @Override
    public CTSimpleField getFldSimpleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().find_element_user(CTPImpl.FLDSIMPLE$64, i);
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
            return this.get_store().count_elements(CTPImpl.FLDSIMPLE$64);
        }
    }
    
    @Override
    public void setFldSimpleArray(final CTSimpleField[] fldSimpleArray) {
        this.check_orphaned();
        this.arraySetterHelper(fldSimpleArray, CTPImpl.FLDSIMPLE$64);
    }
    
    @Override
    public void setFldSimpleArray(final int i, final CTSimpleField fldSimple) {
        this.generatedSetterHelperImpl(fldSimple, CTPImpl.FLDSIMPLE$64, i, (short)2);
    }
    
    @Override
    public CTSimpleField insertNewFldSimple(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().insert_element_user(CTPImpl.FLDSIMPLE$64, i);
            return target;
        }
    }
    
    @Override
    public CTSimpleField addNewFldSimple() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().add_element_user(CTPImpl.FLDSIMPLE$64);
            return target;
        }
    }
    
    @Override
    public void removeFldSimple(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.FLDSIMPLE$64, i);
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
                    return CTPImpl.this.getHyperlinkArray(i);
                }
                
                @Override
                public CTHyperlink set(final int i, final CTHyperlink o) {
                    final CTHyperlink old = CTPImpl.this.getHyperlinkArray(i);
                    CTPImpl.this.setHyperlinkArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHyperlink o) {
                    CTPImpl.this.insertNewHyperlink(i).set(o);
                }
                
                @Override
                public CTHyperlink remove(final int i) {
                    final CTHyperlink old = CTPImpl.this.getHyperlinkArray(i);
                    CTPImpl.this.removeHyperlink(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfHyperlinkArray();
                }
            }
            return new HyperlinkList();
        }
    }
    
    @Override
    public CTHyperlink[] getHyperlinkArray() {
        return this.getXmlObjectArray(CTPImpl.HYPERLINK$66, new CTHyperlink[0]);
    }
    
    @Override
    public CTHyperlink getHyperlinkArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().find_element_user(CTPImpl.HYPERLINK$66, i);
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
            return this.get_store().count_elements(CTPImpl.HYPERLINK$66);
        }
    }
    
    @Override
    public void setHyperlinkArray(final CTHyperlink[] hyperlinkArray) {
        this.check_orphaned();
        this.arraySetterHelper(hyperlinkArray, CTPImpl.HYPERLINK$66);
    }
    
    @Override
    public void setHyperlinkArray(final int i, final CTHyperlink hyperlink) {
        this.generatedSetterHelperImpl(hyperlink, CTPImpl.HYPERLINK$66, i, (short)2);
    }
    
    @Override
    public CTHyperlink insertNewHyperlink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().insert_element_user(CTPImpl.HYPERLINK$66, i);
            return target;
        }
    }
    
    @Override
    public CTHyperlink addNewHyperlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().add_element_user(CTPImpl.HYPERLINK$66);
            return target;
        }
    }
    
    @Override
    public void removeHyperlink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.HYPERLINK$66, i);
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
                    return CTPImpl.this.getSubDocArray(i);
                }
                
                @Override
                public CTRel set(final int i, final CTRel o) {
                    final CTRel old = CTPImpl.this.getSubDocArray(i);
                    CTPImpl.this.setSubDocArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRel o) {
                    CTPImpl.this.insertNewSubDoc(i).set(o);
                }
                
                @Override
                public CTRel remove(final int i) {
                    final CTRel old = CTPImpl.this.getSubDocArray(i);
                    CTPImpl.this.removeSubDoc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPImpl.this.sizeOfSubDocArray();
                }
            }
            return new SubDocList();
        }
    }
    
    @Override
    public CTRel[] getSubDocArray() {
        return this.getXmlObjectArray(CTPImpl.SUBDOC$68, new CTRel[0]);
    }
    
    @Override
    public CTRel getSubDocArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTPImpl.SUBDOC$68, i);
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
            return this.get_store().count_elements(CTPImpl.SUBDOC$68);
        }
    }
    
    @Override
    public void setSubDocArray(final CTRel[] subDocArray) {
        this.check_orphaned();
        this.arraySetterHelper(subDocArray, CTPImpl.SUBDOC$68);
    }
    
    @Override
    public void setSubDocArray(final int i, final CTRel subDoc) {
        this.generatedSetterHelperImpl(subDoc, CTPImpl.SUBDOC$68, i, (short)2);
    }
    
    @Override
    public CTRel insertNewSubDoc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().insert_element_user(CTPImpl.SUBDOC$68, i);
            return target;
        }
    }
    
    @Override
    public CTRel addNewSubDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTPImpl.SUBDOC$68);
            return target;
        }
    }
    
    @Override
    public void removeSubDoc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPImpl.SUBDOC$68, i);
        }
    }
    
    @Override
    public byte[] getRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDRPR$70);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDRPR$70);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPImpl.RSIDRPR$70) != null;
        }
    }
    
    @Override
    public void setRsidRPr(final byte[] rsidRPr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDRPR$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPImpl.RSIDRPR$70);
            }
            target.setByteArrayValue(rsidRPr);
        }
    }
    
    @Override
    public void xsetRsidRPr(final STLongHexNumber rsidRPr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDRPR$70);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTPImpl.RSIDRPR$70);
            }
            target.set(rsidRPr);
        }
    }
    
    @Override
    public void unsetRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPImpl.RSIDRPR$70);
        }
    }
    
    @Override
    public byte[] getRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDR$72);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDR$72);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPImpl.RSIDR$72) != null;
        }
    }
    
    @Override
    public void setRsidR(final byte[] rsidR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDR$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPImpl.RSIDR$72);
            }
            target.setByteArrayValue(rsidR);
        }
    }
    
    @Override
    public void xsetRsidR(final STLongHexNumber rsidR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDR$72);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTPImpl.RSIDR$72);
            }
            target.set(rsidR);
        }
    }
    
    @Override
    public void unsetRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPImpl.RSIDR$72);
        }
    }
    
    @Override
    public byte[] getRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDDEL$74);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDDEL$74);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPImpl.RSIDDEL$74) != null;
        }
    }
    
    @Override
    public void setRsidDel(final byte[] rsidDel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDDEL$74);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPImpl.RSIDDEL$74);
            }
            target.setByteArrayValue(rsidDel);
        }
    }
    
    @Override
    public void xsetRsidDel(final STLongHexNumber rsidDel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDDEL$74);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTPImpl.RSIDDEL$74);
            }
            target.set(rsidDel);
        }
    }
    
    @Override
    public void unsetRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPImpl.RSIDDEL$74);
        }
    }
    
    @Override
    public byte[] getRsidP() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDP$76);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetRsidP() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDP$76);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidP() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPImpl.RSIDP$76) != null;
        }
    }
    
    @Override
    public void setRsidP(final byte[] rsidP) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDP$76);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPImpl.RSIDP$76);
            }
            target.setByteArrayValue(rsidP);
        }
    }
    
    @Override
    public void xsetRsidP(final STLongHexNumber rsidP) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDP$76);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTPImpl.RSIDP$76);
            }
            target.set(rsidP);
        }
    }
    
    @Override
    public void unsetRsidP() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPImpl.RSIDP$76);
        }
    }
    
    @Override
    public byte[] getRsidRDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDRDEFAULT$78);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetRsidRDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDRDEFAULT$78);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidRDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPImpl.RSIDRDEFAULT$78) != null;
        }
    }
    
    @Override
    public void setRsidRDefault(final byte[] rsidRDefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPImpl.RSIDRDEFAULT$78);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPImpl.RSIDRDEFAULT$78);
            }
            target.setByteArrayValue(rsidRDefault);
        }
    }
    
    @Override
    public void xsetRsidRDefault(final STLongHexNumber rsidRDefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTPImpl.RSIDRDEFAULT$78);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTPImpl.RSIDRDEFAULT$78);
            }
            target.set(rsidRDefault);
        }
    }
    
    @Override
    public void unsetRsidRDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPImpl.RSIDRDEFAULT$78);
        }
    }
    
    static {
        PPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pPr");
        CUSTOMXML$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXml");
        SMARTTAG$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "smartTag");
        SDT$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdt");
        DIR$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dir");
        BDO$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bdo");
        R$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "r");
        PROOFERR$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "proofErr");
        PERMSTART$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "permStart");
        PERMEND$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "permEnd");
        BOOKMARKSTART$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookmarkStart");
        BOOKMARKEND$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookmarkEnd");
        MOVEFROMRANGESTART$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFromRangeStart");
        MOVEFROMRANGEEND$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFromRangeEnd");
        MOVETORANGESTART$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveToRangeStart");
        MOVETORANGEEND$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveToRangeEnd");
        COMMENTRANGESTART$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "commentRangeStart");
        COMMENTRANGEEND$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "commentRangeEnd");
        CUSTOMXMLINSRANGESTART$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlInsRangeStart");
        CUSTOMXMLINSRANGEEND$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlInsRangeEnd");
        CUSTOMXMLDELRANGESTART$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlDelRangeStart");
        CUSTOMXMLDELRANGEEND$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlDelRangeEnd");
        CUSTOMXMLMOVEFROMRANGESTART$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveFromRangeStart");
        CUSTOMXMLMOVEFROMRANGEEND$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveFromRangeEnd");
        CUSTOMXMLMOVETORANGESTART$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveToRangeStart");
        CUSTOMXMLMOVETORANGEEND$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveToRangeEnd");
        INS$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ins");
        DEL$54 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "del");
        MOVEFROM$56 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFrom");
        MOVETO$58 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveTo");
        OMATHPARA$60 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMathPara");
        OMATH$62 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMath");
        FLDSIMPLE$64 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fldSimple");
        HYPERLINK$66 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hyperlink");
        SUBDOC$68 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "subDoc");
        RSIDRPR$70 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidRPr");
        RSIDR$72 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidR");
        RSIDDEL$74 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidDel");
        RSIDP$76 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidP");
        RSIDRDEFAULT$78 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidRDefault");
    }
}
