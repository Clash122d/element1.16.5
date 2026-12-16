// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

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
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCustomXmlRun;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtContentRun;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSdtContentRunImpl extends XmlComplexContentImpl implements CTSdtContentRun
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
    
    public CTSdtContentRunImpl(final SchemaType sType) {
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
                    return CTSdtContentRunImpl.this.getCustomXmlArray(i);
                }
                
                @Override
                public CTCustomXmlRun set(final int i, final CTCustomXmlRun o) {
                    final CTCustomXmlRun old = CTSdtContentRunImpl.this.getCustomXmlArray(i);
                    CTSdtContentRunImpl.this.setCustomXmlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCustomXmlRun o) {
                    CTSdtContentRunImpl.this.insertNewCustomXml(i).set(o);
                }
                
                @Override
                public CTCustomXmlRun remove(final int i) {
                    final CTCustomXmlRun old = CTSdtContentRunImpl.this.getCustomXmlArray(i);
                    CTSdtContentRunImpl.this.removeCustomXml(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCustomXmlArray();
                }
            }
            return new CustomXmlList();
        }
    }
    
    @Override
    public CTCustomXmlRun[] getCustomXmlArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.CUSTOMXML$0, new CTCustomXmlRun[0]);
    }
    
    @Override
    public CTCustomXmlRun getCustomXmlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().find_element_user(CTSdtContentRunImpl.CUSTOMXML$0, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.CUSTOMXML$0);
        }
    }
    
    @Override
    public void setCustomXmlArray(final CTCustomXmlRun[] customXmlArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlArray, CTSdtContentRunImpl.CUSTOMXML$0);
    }
    
    @Override
    public void setCustomXmlArray(final int i, final CTCustomXmlRun customXml) {
        this.generatedSetterHelperImpl(customXml, CTSdtContentRunImpl.CUSTOMXML$0, i, (short)2);
    }
    
    @Override
    public CTCustomXmlRun insertNewCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().insert_element_user(CTSdtContentRunImpl.CUSTOMXML$0, i);
            return target;
        }
    }
    
    @Override
    public CTCustomXmlRun addNewCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().add_element_user(CTSdtContentRunImpl.CUSTOMXML$0);
            return target;
        }
    }
    
    @Override
    public void removeCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.CUSTOMXML$0, i);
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
                    return CTSdtContentRunImpl.this.getSmartTagArray(i);
                }
                
                @Override
                public CTSmartTagRun set(final int i, final CTSmartTagRun o) {
                    final CTSmartTagRun old = CTSdtContentRunImpl.this.getSmartTagArray(i);
                    CTSdtContentRunImpl.this.setSmartTagArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSmartTagRun o) {
                    CTSdtContentRunImpl.this.insertNewSmartTag(i).set(o);
                }
                
                @Override
                public CTSmartTagRun remove(final int i) {
                    final CTSmartTagRun old = CTSdtContentRunImpl.this.getSmartTagArray(i);
                    CTSdtContentRunImpl.this.removeSmartTag(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfSmartTagArray();
                }
            }
            return new SmartTagList();
        }
    }
    
    @Override
    public CTSmartTagRun[] getSmartTagArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.SMARTTAG$2, new CTSmartTagRun[0]);
    }
    
    @Override
    public CTSmartTagRun getSmartTagArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().find_element_user(CTSdtContentRunImpl.SMARTTAG$2, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.SMARTTAG$2);
        }
    }
    
    @Override
    public void setSmartTagArray(final CTSmartTagRun[] smartTagArray) {
        this.check_orphaned();
        this.arraySetterHelper(smartTagArray, CTSdtContentRunImpl.SMARTTAG$2);
    }
    
    @Override
    public void setSmartTagArray(final int i, final CTSmartTagRun smartTag) {
        this.generatedSetterHelperImpl(smartTag, CTSdtContentRunImpl.SMARTTAG$2, i, (short)2);
    }
    
    @Override
    public CTSmartTagRun insertNewSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().insert_element_user(CTSdtContentRunImpl.SMARTTAG$2, i);
            return target;
        }
    }
    
    @Override
    public CTSmartTagRun addNewSmartTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().add_element_user(CTSdtContentRunImpl.SMARTTAG$2);
            return target;
        }
    }
    
    @Override
    public void removeSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.SMARTTAG$2, i);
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
                    return CTSdtContentRunImpl.this.getSdtArray(i);
                }
                
                @Override
                public CTSdtRun set(final int i, final CTSdtRun o) {
                    final CTSdtRun old = CTSdtContentRunImpl.this.getSdtArray(i);
                    CTSdtContentRunImpl.this.setSdtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSdtRun o) {
                    CTSdtContentRunImpl.this.insertNewSdt(i).set(o);
                }
                
                @Override
                public CTSdtRun remove(final int i) {
                    final CTSdtRun old = CTSdtContentRunImpl.this.getSdtArray(i);
                    CTSdtContentRunImpl.this.removeSdt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfSdtArray();
                }
            }
            return new SdtList();
        }
    }
    
    @Override
    public CTSdtRun[] getSdtArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.SDT$4, new CTSdtRun[0]);
    }
    
    @Override
    public CTSdtRun getSdtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().find_element_user(CTSdtContentRunImpl.SDT$4, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.SDT$4);
        }
    }
    
    @Override
    public void setSdtArray(final CTSdtRun[] sdtArray) {
        this.check_orphaned();
        this.arraySetterHelper(sdtArray, CTSdtContentRunImpl.SDT$4);
    }
    
    @Override
    public void setSdtArray(final int i, final CTSdtRun sdt) {
        this.generatedSetterHelperImpl(sdt, CTSdtContentRunImpl.SDT$4, i, (short)2);
    }
    
    @Override
    public CTSdtRun insertNewSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().insert_element_user(CTSdtContentRunImpl.SDT$4, i);
            return target;
        }
    }
    
    @Override
    public CTSdtRun addNewSdt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().add_element_user(CTSdtContentRunImpl.SDT$4);
            return target;
        }
    }
    
    @Override
    public void removeSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.SDT$4, i);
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
                    return CTSdtContentRunImpl.this.getDirArray(i);
                }
                
                @Override
                public CTDirContentRun set(final int i, final CTDirContentRun o) {
                    final CTDirContentRun old = CTSdtContentRunImpl.this.getDirArray(i);
                    CTSdtContentRunImpl.this.setDirArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDirContentRun o) {
                    CTSdtContentRunImpl.this.insertNewDir(i).set(o);
                }
                
                @Override
                public CTDirContentRun remove(final int i) {
                    final CTDirContentRun old = CTSdtContentRunImpl.this.getDirArray(i);
                    CTSdtContentRunImpl.this.removeDir(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfDirArray();
                }
            }
            return new DirList();
        }
    }
    
    @Override
    public CTDirContentRun[] getDirArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.DIR$6, new CTDirContentRun[0]);
    }
    
    @Override
    public CTDirContentRun getDirArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().find_element_user(CTSdtContentRunImpl.DIR$6, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.DIR$6);
        }
    }
    
    @Override
    public void setDirArray(final CTDirContentRun[] dirArray) {
        this.check_orphaned();
        this.arraySetterHelper(dirArray, CTSdtContentRunImpl.DIR$6);
    }
    
    @Override
    public void setDirArray(final int i, final CTDirContentRun dir) {
        this.generatedSetterHelperImpl(dir, CTSdtContentRunImpl.DIR$6, i, (short)2);
    }
    
    @Override
    public CTDirContentRun insertNewDir(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().insert_element_user(CTSdtContentRunImpl.DIR$6, i);
            return target;
        }
    }
    
    @Override
    public CTDirContentRun addNewDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDirContentRun target = null;
            target = (CTDirContentRun)this.get_store().add_element_user(CTSdtContentRunImpl.DIR$6);
            return target;
        }
    }
    
    @Override
    public void removeDir(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.DIR$6, i);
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
                    return CTSdtContentRunImpl.this.getBdoArray(i);
                }
                
                @Override
                public CTBdoContentRun set(final int i, final CTBdoContentRun o) {
                    final CTBdoContentRun old = CTSdtContentRunImpl.this.getBdoArray(i);
                    CTSdtContentRunImpl.this.setBdoArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBdoContentRun o) {
                    CTSdtContentRunImpl.this.insertNewBdo(i).set(o);
                }
                
                @Override
                public CTBdoContentRun remove(final int i) {
                    final CTBdoContentRun old = CTSdtContentRunImpl.this.getBdoArray(i);
                    CTSdtContentRunImpl.this.removeBdo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfBdoArray();
                }
            }
            return new BdoList();
        }
    }
    
    @Override
    public CTBdoContentRun[] getBdoArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.BDO$8, new CTBdoContentRun[0]);
    }
    
    @Override
    public CTBdoContentRun getBdoArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().find_element_user(CTSdtContentRunImpl.BDO$8, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.BDO$8);
        }
    }
    
    @Override
    public void setBdoArray(final CTBdoContentRun[] bdoArray) {
        this.check_orphaned();
        this.arraySetterHelper(bdoArray, CTSdtContentRunImpl.BDO$8);
    }
    
    @Override
    public void setBdoArray(final int i, final CTBdoContentRun bdo) {
        this.generatedSetterHelperImpl(bdo, CTSdtContentRunImpl.BDO$8, i, (short)2);
    }
    
    @Override
    public CTBdoContentRun insertNewBdo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().insert_element_user(CTSdtContentRunImpl.BDO$8, i);
            return target;
        }
    }
    
    @Override
    public CTBdoContentRun addNewBdo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBdoContentRun target = null;
            target = (CTBdoContentRun)this.get_store().add_element_user(CTSdtContentRunImpl.BDO$8);
            return target;
        }
    }
    
    @Override
    public void removeBdo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.BDO$8, i);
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
                    return CTSdtContentRunImpl.this.getRArray(i);
                }
                
                @Override
                public CTR set(final int i, final CTR o) {
                    final CTR old = CTSdtContentRunImpl.this.getRArray(i);
                    CTSdtContentRunImpl.this.setRArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTR o) {
                    CTSdtContentRunImpl.this.insertNewR(i).set(o);
                }
                
                @Override
                public CTR remove(final int i) {
                    final CTR old = CTSdtContentRunImpl.this.getRArray(i);
                    CTSdtContentRunImpl.this.removeR(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfRArray();
                }
            }
            return new RList();
        }
    }
    
    @Override
    public CTR[] getRArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.R$10, new CTR[0]);
    }
    
    @Override
    public CTR getRArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().find_element_user(CTSdtContentRunImpl.R$10, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.R$10);
        }
    }
    
    @Override
    public void setRArray(final CTR[] rArray) {
        this.check_orphaned();
        this.arraySetterHelper(rArray, CTSdtContentRunImpl.R$10);
    }
    
    @Override
    public void setRArray(final int i, final CTR r) {
        this.generatedSetterHelperImpl(r, CTSdtContentRunImpl.R$10, i, (short)2);
    }
    
    @Override
    public CTR insertNewR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().insert_element_user(CTSdtContentRunImpl.R$10, i);
            return target;
        }
    }
    
    @Override
    public CTR addNewR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().add_element_user(CTSdtContentRunImpl.R$10);
            return target;
        }
    }
    
    @Override
    public void removeR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.R$10, i);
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
                    return CTSdtContentRunImpl.this.getProofErrArray(i);
                }
                
                @Override
                public CTProofErr set(final int i, final CTProofErr o) {
                    final CTProofErr old = CTSdtContentRunImpl.this.getProofErrArray(i);
                    CTSdtContentRunImpl.this.setProofErrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTProofErr o) {
                    CTSdtContentRunImpl.this.insertNewProofErr(i).set(o);
                }
                
                @Override
                public CTProofErr remove(final int i) {
                    final CTProofErr old = CTSdtContentRunImpl.this.getProofErrArray(i);
                    CTSdtContentRunImpl.this.removeProofErr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfProofErrArray();
                }
            }
            return new ProofErrList();
        }
    }
    
    @Override
    public CTProofErr[] getProofErrArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.PROOFERR$12, new CTProofErr[0]);
    }
    
    @Override
    public CTProofErr getProofErrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().find_element_user(CTSdtContentRunImpl.PROOFERR$12, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.PROOFERR$12);
        }
    }
    
    @Override
    public void setProofErrArray(final CTProofErr[] proofErrArray) {
        this.check_orphaned();
        this.arraySetterHelper(proofErrArray, CTSdtContentRunImpl.PROOFERR$12);
    }
    
    @Override
    public void setProofErrArray(final int i, final CTProofErr proofErr) {
        this.generatedSetterHelperImpl(proofErr, CTSdtContentRunImpl.PROOFERR$12, i, (short)2);
    }
    
    @Override
    public CTProofErr insertNewProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().insert_element_user(CTSdtContentRunImpl.PROOFERR$12, i);
            return target;
        }
    }
    
    @Override
    public CTProofErr addNewProofErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().add_element_user(CTSdtContentRunImpl.PROOFERR$12);
            return target;
        }
    }
    
    @Override
    public void removeProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.PROOFERR$12, i);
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
                    return CTSdtContentRunImpl.this.getPermStartArray(i);
                }
                
                @Override
                public CTPermStart set(final int i, final CTPermStart o) {
                    final CTPermStart old = CTSdtContentRunImpl.this.getPermStartArray(i);
                    CTSdtContentRunImpl.this.setPermStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPermStart o) {
                    CTSdtContentRunImpl.this.insertNewPermStart(i).set(o);
                }
                
                @Override
                public CTPermStart remove(final int i) {
                    final CTPermStart old = CTSdtContentRunImpl.this.getPermStartArray(i);
                    CTSdtContentRunImpl.this.removePermStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfPermStartArray();
                }
            }
            return new PermStartList();
        }
    }
    
    @Override
    public CTPermStart[] getPermStartArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.PERMSTART$14, new CTPermStart[0]);
    }
    
    @Override
    public CTPermStart getPermStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().find_element_user(CTSdtContentRunImpl.PERMSTART$14, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.PERMSTART$14);
        }
    }
    
    @Override
    public void setPermStartArray(final CTPermStart[] permStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(permStartArray, CTSdtContentRunImpl.PERMSTART$14);
    }
    
    @Override
    public void setPermStartArray(final int i, final CTPermStart permStart) {
        this.generatedSetterHelperImpl(permStart, CTSdtContentRunImpl.PERMSTART$14, i, (short)2);
    }
    
    @Override
    public CTPermStart insertNewPermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().insert_element_user(CTSdtContentRunImpl.PERMSTART$14, i);
            return target;
        }
    }
    
    @Override
    public CTPermStart addNewPermStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().add_element_user(CTSdtContentRunImpl.PERMSTART$14);
            return target;
        }
    }
    
    @Override
    public void removePermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.PERMSTART$14, i);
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
                    return CTSdtContentRunImpl.this.getPermEndArray(i);
                }
                
                @Override
                public CTPerm set(final int i, final CTPerm o) {
                    final CTPerm old = CTSdtContentRunImpl.this.getPermEndArray(i);
                    CTSdtContentRunImpl.this.setPermEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPerm o) {
                    CTSdtContentRunImpl.this.insertNewPermEnd(i).set(o);
                }
                
                @Override
                public CTPerm remove(final int i) {
                    final CTPerm old = CTSdtContentRunImpl.this.getPermEndArray(i);
                    CTSdtContentRunImpl.this.removePermEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfPermEndArray();
                }
            }
            return new PermEndList();
        }
    }
    
    @Override
    public CTPerm[] getPermEndArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.PERMEND$16, new CTPerm[0]);
    }
    
    @Override
    public CTPerm getPermEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().find_element_user(CTSdtContentRunImpl.PERMEND$16, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.PERMEND$16);
        }
    }
    
    @Override
    public void setPermEndArray(final CTPerm[] permEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(permEndArray, CTSdtContentRunImpl.PERMEND$16);
    }
    
    @Override
    public void setPermEndArray(final int i, final CTPerm permEnd) {
        this.generatedSetterHelperImpl(permEnd, CTSdtContentRunImpl.PERMEND$16, i, (short)2);
    }
    
    @Override
    public CTPerm insertNewPermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().insert_element_user(CTSdtContentRunImpl.PERMEND$16, i);
            return target;
        }
    }
    
    @Override
    public CTPerm addNewPermEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().add_element_user(CTSdtContentRunImpl.PERMEND$16);
            return target;
        }
    }
    
    @Override
    public void removePermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.PERMEND$16, i);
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
                    return CTSdtContentRunImpl.this.getBookmarkStartArray(i);
                }
                
                @Override
                public CTBookmark set(final int i, final CTBookmark o) {
                    final CTBookmark old = CTSdtContentRunImpl.this.getBookmarkStartArray(i);
                    CTSdtContentRunImpl.this.setBookmarkStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBookmark o) {
                    CTSdtContentRunImpl.this.insertNewBookmarkStart(i).set(o);
                }
                
                @Override
                public CTBookmark remove(final int i) {
                    final CTBookmark old = CTSdtContentRunImpl.this.getBookmarkStartArray(i);
                    CTSdtContentRunImpl.this.removeBookmarkStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfBookmarkStartArray();
                }
            }
            return new BookmarkStartList();
        }
    }
    
    @Override
    public CTBookmark[] getBookmarkStartArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.BOOKMARKSTART$18, new CTBookmark[0]);
    }
    
    @Override
    public CTBookmark getBookmarkStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().find_element_user(CTSdtContentRunImpl.BOOKMARKSTART$18, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.BOOKMARKSTART$18);
        }
    }
    
    @Override
    public void setBookmarkStartArray(final CTBookmark[] bookmarkStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkStartArray, CTSdtContentRunImpl.BOOKMARKSTART$18);
    }
    
    @Override
    public void setBookmarkStartArray(final int i, final CTBookmark bookmarkStart) {
        this.generatedSetterHelperImpl(bookmarkStart, CTSdtContentRunImpl.BOOKMARKSTART$18, i, (short)2);
    }
    
    @Override
    public CTBookmark insertNewBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().insert_element_user(CTSdtContentRunImpl.BOOKMARKSTART$18, i);
            return target;
        }
    }
    
    @Override
    public CTBookmark addNewBookmarkStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().add_element_user(CTSdtContentRunImpl.BOOKMARKSTART$18);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.BOOKMARKSTART$18, i);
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
                    return CTSdtContentRunImpl.this.getBookmarkEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getBookmarkEndArray(i);
                    CTSdtContentRunImpl.this.setBookmarkEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTSdtContentRunImpl.this.insertNewBookmarkEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getBookmarkEndArray(i);
                    CTSdtContentRunImpl.this.removeBookmarkEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfBookmarkEndArray();
                }
            }
            return new BookmarkEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getBookmarkEndArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.BOOKMARKEND$20, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getBookmarkEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTSdtContentRunImpl.BOOKMARKEND$20, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.BOOKMARKEND$20);
        }
    }
    
    @Override
    public void setBookmarkEndArray(final CTMarkupRange[] bookmarkEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkEndArray, CTSdtContentRunImpl.BOOKMARKEND$20);
    }
    
    @Override
    public void setBookmarkEndArray(final int i, final CTMarkupRange bookmarkEnd) {
        this.generatedSetterHelperImpl(bookmarkEnd, CTSdtContentRunImpl.BOOKMARKEND$20, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTSdtContentRunImpl.BOOKMARKEND$20, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewBookmarkEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTSdtContentRunImpl.BOOKMARKEND$20);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.BOOKMARKEND$20, i);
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
                    return CTSdtContentRunImpl.this.getMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTSdtContentRunImpl.this.getMoveFromRangeStartArray(i);
                    CTSdtContentRunImpl.this.setMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTSdtContentRunImpl.this.insertNewMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTSdtContentRunImpl.this.getMoveFromRangeStartArray(i);
                    CTSdtContentRunImpl.this.removeMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfMoveFromRangeStartArray();
                }
            }
            return new MoveFromRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.MOVEFROMRANGESTART$22, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTSdtContentRunImpl.MOVEFROMRANGESTART$22, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.MOVEFROMRANGESTART$22);
        }
    }
    
    @Override
    public void setMoveFromRangeStartArray(final CTMoveBookmark[] moveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeStartArray, CTSdtContentRunImpl.MOVEFROMRANGESTART$22);
    }
    
    @Override
    public void setMoveFromRangeStartArray(final int i, final CTMoveBookmark moveFromRangeStart) {
        this.generatedSetterHelperImpl(moveFromRangeStart, CTSdtContentRunImpl.MOVEFROMRANGESTART$22, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTSdtContentRunImpl.MOVEFROMRANGESTART$22, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTSdtContentRunImpl.MOVEFROMRANGESTART$22);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.MOVEFROMRANGESTART$22, i);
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
                    return CTSdtContentRunImpl.this.getMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getMoveFromRangeEndArray(i);
                    CTSdtContentRunImpl.this.setMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTSdtContentRunImpl.this.insertNewMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getMoveFromRangeEndArray(i);
                    CTSdtContentRunImpl.this.removeMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfMoveFromRangeEndArray();
                }
            }
            return new MoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.MOVEFROMRANGEEND$24, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTSdtContentRunImpl.MOVEFROMRANGEEND$24, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.MOVEFROMRANGEEND$24);
        }
    }
    
    @Override
    public void setMoveFromRangeEndArray(final CTMarkupRange[] moveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeEndArray, CTSdtContentRunImpl.MOVEFROMRANGEEND$24);
    }
    
    @Override
    public void setMoveFromRangeEndArray(final int i, final CTMarkupRange moveFromRangeEnd) {
        this.generatedSetterHelperImpl(moveFromRangeEnd, CTSdtContentRunImpl.MOVEFROMRANGEEND$24, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTSdtContentRunImpl.MOVEFROMRANGEEND$24, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTSdtContentRunImpl.MOVEFROMRANGEEND$24);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.MOVEFROMRANGEEND$24, i);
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
                    return CTSdtContentRunImpl.this.getMoveToRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTSdtContentRunImpl.this.getMoveToRangeStartArray(i);
                    CTSdtContentRunImpl.this.setMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTSdtContentRunImpl.this.insertNewMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTSdtContentRunImpl.this.getMoveToRangeStartArray(i);
                    CTSdtContentRunImpl.this.removeMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfMoveToRangeStartArray();
                }
            }
            return new MoveToRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.MOVETORANGESTART$26, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTSdtContentRunImpl.MOVETORANGESTART$26, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.MOVETORANGESTART$26);
        }
    }
    
    @Override
    public void setMoveToRangeStartArray(final CTMoveBookmark[] moveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeStartArray, CTSdtContentRunImpl.MOVETORANGESTART$26);
    }
    
    @Override
    public void setMoveToRangeStartArray(final int i, final CTMoveBookmark moveToRangeStart) {
        this.generatedSetterHelperImpl(moveToRangeStart, CTSdtContentRunImpl.MOVETORANGESTART$26, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTSdtContentRunImpl.MOVETORANGESTART$26, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTSdtContentRunImpl.MOVETORANGESTART$26);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.MOVETORANGESTART$26, i);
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
                    return CTSdtContentRunImpl.this.getMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getMoveToRangeEndArray(i);
                    CTSdtContentRunImpl.this.setMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTSdtContentRunImpl.this.insertNewMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getMoveToRangeEndArray(i);
                    CTSdtContentRunImpl.this.removeMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfMoveToRangeEndArray();
                }
            }
            return new MoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.MOVETORANGEEND$28, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTSdtContentRunImpl.MOVETORANGEEND$28, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.MOVETORANGEEND$28);
        }
    }
    
    @Override
    public void setMoveToRangeEndArray(final CTMarkupRange[] moveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeEndArray, CTSdtContentRunImpl.MOVETORANGEEND$28);
    }
    
    @Override
    public void setMoveToRangeEndArray(final int i, final CTMarkupRange moveToRangeEnd) {
        this.generatedSetterHelperImpl(moveToRangeEnd, CTSdtContentRunImpl.MOVETORANGEEND$28, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTSdtContentRunImpl.MOVETORANGEEND$28, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTSdtContentRunImpl.MOVETORANGEEND$28);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.MOVETORANGEEND$28, i);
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
                    return CTSdtContentRunImpl.this.getCommentRangeStartArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getCommentRangeStartArray(i);
                    CTSdtContentRunImpl.this.setCommentRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTSdtContentRunImpl.this.insertNewCommentRangeStart(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getCommentRangeStartArray(i);
                    CTSdtContentRunImpl.this.removeCommentRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCommentRangeStartArray();
                }
            }
            return new CommentRangeStartList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeStartArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.COMMENTRANGESTART$30, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTSdtContentRunImpl.COMMENTRANGESTART$30, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.COMMENTRANGESTART$30);
        }
    }
    
    @Override
    public void setCommentRangeStartArray(final CTMarkupRange[] commentRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeStartArray, CTSdtContentRunImpl.COMMENTRANGESTART$30);
    }
    
    @Override
    public void setCommentRangeStartArray(final int i, final CTMarkupRange commentRangeStart) {
        this.generatedSetterHelperImpl(commentRangeStart, CTSdtContentRunImpl.COMMENTRANGESTART$30, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTSdtContentRunImpl.COMMENTRANGESTART$30, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTSdtContentRunImpl.COMMENTRANGESTART$30);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.COMMENTRANGESTART$30, i);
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
                    return CTSdtContentRunImpl.this.getCommentRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getCommentRangeEndArray(i);
                    CTSdtContentRunImpl.this.setCommentRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTSdtContentRunImpl.this.insertNewCommentRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTSdtContentRunImpl.this.getCommentRangeEndArray(i);
                    CTSdtContentRunImpl.this.removeCommentRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCommentRangeEndArray();
                }
            }
            return new CommentRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeEndArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.COMMENTRANGEEND$32, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTSdtContentRunImpl.COMMENTRANGEEND$32, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.COMMENTRANGEEND$32);
        }
    }
    
    @Override
    public void setCommentRangeEndArray(final CTMarkupRange[] commentRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeEndArray, CTSdtContentRunImpl.COMMENTRANGEEND$32);
    }
    
    @Override
    public void setCommentRangeEndArray(final int i, final CTMarkupRange commentRangeEnd) {
        this.generatedSetterHelperImpl(commentRangeEnd, CTSdtContentRunImpl.COMMENTRANGEEND$32, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTSdtContentRunImpl.COMMENTRANGEEND$32, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTSdtContentRunImpl.COMMENTRANGEEND$32);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.COMMENTRANGEEND$32, i);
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
                    return CTSdtContentRunImpl.this.getCustomXmlInsRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTSdtContentRunImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTSdtContentRunImpl.this.setCustomXmlInsRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTSdtContentRunImpl.this.insertNewCustomXmlInsRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTSdtContentRunImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTSdtContentRunImpl.this.removeCustomXmlInsRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCustomXmlInsRangeStartArray();
                }
            }
            return new CustomXmlInsRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlInsRangeStartArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.CUSTOMXMLINSRANGESTART$34, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlInsRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTSdtContentRunImpl.CUSTOMXMLINSRANGESTART$34, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.CUSTOMXMLINSRANGESTART$34);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final CTTrackChange[] customXmlInsRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeStartArray, CTSdtContentRunImpl.CUSTOMXMLINSRANGESTART$34);
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final int i, final CTTrackChange customXmlInsRangeStart) {
        this.generatedSetterHelperImpl(customXmlInsRangeStart, CTSdtContentRunImpl.CUSTOMXMLINSRANGESTART$34, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTSdtContentRunImpl.CUSTOMXMLINSRANGESTART$34, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlInsRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTSdtContentRunImpl.CUSTOMXMLINSRANGESTART$34);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.CUSTOMXMLINSRANGESTART$34, i);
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
                    return CTSdtContentRunImpl.this.getCustomXmlInsRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTSdtContentRunImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTSdtContentRunImpl.this.setCustomXmlInsRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTSdtContentRunImpl.this.insertNewCustomXmlInsRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTSdtContentRunImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTSdtContentRunImpl.this.removeCustomXmlInsRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCustomXmlInsRangeEndArray();
                }
            }
            return new CustomXmlInsRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlInsRangeEndArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.CUSTOMXMLINSRANGEEND$36, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlInsRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTSdtContentRunImpl.CUSTOMXMLINSRANGEEND$36, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.CUSTOMXMLINSRANGEEND$36);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final CTMarkup[] customXmlInsRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeEndArray, CTSdtContentRunImpl.CUSTOMXMLINSRANGEEND$36);
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final int i, final CTMarkup customXmlInsRangeEnd) {
        this.generatedSetterHelperImpl(customXmlInsRangeEnd, CTSdtContentRunImpl.CUSTOMXMLINSRANGEEND$36, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTSdtContentRunImpl.CUSTOMXMLINSRANGEEND$36, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlInsRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTSdtContentRunImpl.CUSTOMXMLINSRANGEEND$36);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.CUSTOMXMLINSRANGEEND$36, i);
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
                    return CTSdtContentRunImpl.this.getCustomXmlDelRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTSdtContentRunImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTSdtContentRunImpl.this.setCustomXmlDelRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTSdtContentRunImpl.this.insertNewCustomXmlDelRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTSdtContentRunImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTSdtContentRunImpl.this.removeCustomXmlDelRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCustomXmlDelRangeStartArray();
                }
            }
            return new CustomXmlDelRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlDelRangeStartArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.CUSTOMXMLDELRANGESTART$38, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlDelRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTSdtContentRunImpl.CUSTOMXMLDELRANGESTART$38, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.CUSTOMXMLDELRANGESTART$38);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final CTTrackChange[] customXmlDelRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeStartArray, CTSdtContentRunImpl.CUSTOMXMLDELRANGESTART$38);
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final int i, final CTTrackChange customXmlDelRangeStart) {
        this.generatedSetterHelperImpl(customXmlDelRangeStart, CTSdtContentRunImpl.CUSTOMXMLDELRANGESTART$38, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTSdtContentRunImpl.CUSTOMXMLDELRANGESTART$38, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlDelRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTSdtContentRunImpl.CUSTOMXMLDELRANGESTART$38);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.CUSTOMXMLDELRANGESTART$38, i);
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
                    return CTSdtContentRunImpl.this.getCustomXmlDelRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTSdtContentRunImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTSdtContentRunImpl.this.setCustomXmlDelRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTSdtContentRunImpl.this.insertNewCustomXmlDelRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTSdtContentRunImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTSdtContentRunImpl.this.removeCustomXmlDelRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCustomXmlDelRangeEndArray();
                }
            }
            return new CustomXmlDelRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlDelRangeEndArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.CUSTOMXMLDELRANGEEND$40, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlDelRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTSdtContentRunImpl.CUSTOMXMLDELRANGEEND$40, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.CUSTOMXMLDELRANGEEND$40);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final CTMarkup[] customXmlDelRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeEndArray, CTSdtContentRunImpl.CUSTOMXMLDELRANGEEND$40);
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final int i, final CTMarkup customXmlDelRangeEnd) {
        this.generatedSetterHelperImpl(customXmlDelRangeEnd, CTSdtContentRunImpl.CUSTOMXMLDELRANGEEND$40, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTSdtContentRunImpl.CUSTOMXMLDELRANGEEND$40, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlDelRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTSdtContentRunImpl.CUSTOMXMLDELRANGEEND$40);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.CUSTOMXMLDELRANGEEND$40, i);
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
                    return CTSdtContentRunImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTSdtContentRunImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTSdtContentRunImpl.this.setCustomXmlMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTSdtContentRunImpl.this.insertNewCustomXmlMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTSdtContentRunImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTSdtContentRunImpl.this.removeCustomXmlMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCustomXmlMoveFromRangeStartArray();
                }
            }
            return new CustomXmlMoveFromRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGESTART$42, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGESTART$42);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final CTTrackChange[] customXmlMoveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeStartArray, CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGESTART$42);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final int i, final CTTrackChange customXmlMoveFromRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeStart, CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGESTART$42);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGESTART$42, i);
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
                    return CTSdtContentRunImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTSdtContentRunImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTSdtContentRunImpl.this.setCustomXmlMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTSdtContentRunImpl.this.insertNewCustomXmlMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTSdtContentRunImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTSdtContentRunImpl.this.removeCustomXmlMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCustomXmlMoveFromRangeEndArray();
                }
            }
            return new CustomXmlMoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGEEND$44, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGEEND$44);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final CTMarkup[] customXmlMoveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeEndArray, CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGEEND$44);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final int i, final CTMarkup customXmlMoveFromRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeEnd, CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGEEND$44);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.CUSTOMXMLMOVEFROMRANGEEND$44, i);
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
                    return CTSdtContentRunImpl.this.getCustomXmlMoveToRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTSdtContentRunImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTSdtContentRunImpl.this.setCustomXmlMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTSdtContentRunImpl.this.insertNewCustomXmlMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTSdtContentRunImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTSdtContentRunImpl.this.removeCustomXmlMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCustomXmlMoveToRangeStartArray();
                }
            }
            return new CustomXmlMoveToRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGESTART$46, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGESTART$46, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGESTART$46);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final CTTrackChange[] customXmlMoveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeStartArray, CTSdtContentRunImpl.CUSTOMXMLMOVETORANGESTART$46);
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final int i, final CTTrackChange customXmlMoveToRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeStart, CTSdtContentRunImpl.CUSTOMXMLMOVETORANGESTART$46, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGESTART$46, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGESTART$46);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGESTART$46, i);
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
                    return CTSdtContentRunImpl.this.getCustomXmlMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTSdtContentRunImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTSdtContentRunImpl.this.setCustomXmlMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTSdtContentRunImpl.this.insertNewCustomXmlMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTSdtContentRunImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTSdtContentRunImpl.this.removeCustomXmlMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfCustomXmlMoveToRangeEndArray();
                }
            }
            return new CustomXmlMoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGEEND$48, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGEEND$48, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGEEND$48);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final CTMarkup[] customXmlMoveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeEndArray, CTSdtContentRunImpl.CUSTOMXMLMOVETORANGEEND$48);
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final int i, final CTMarkup customXmlMoveToRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeEnd, CTSdtContentRunImpl.CUSTOMXMLMOVETORANGEEND$48, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGEEND$48, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGEEND$48);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.CUSTOMXMLMOVETORANGEEND$48, i);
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
                    return CTSdtContentRunImpl.this.getInsArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTSdtContentRunImpl.this.getInsArray(i);
                    CTSdtContentRunImpl.this.setInsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTSdtContentRunImpl.this.insertNewIns(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTSdtContentRunImpl.this.getInsArray(i);
                    CTSdtContentRunImpl.this.removeIns(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfInsArray();
                }
            }
            return new InsList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getInsArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.INS$50, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getInsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTSdtContentRunImpl.INS$50, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.INS$50);
        }
    }
    
    @Override
    public void setInsArray(final CTRunTrackChange[] insArray) {
        this.check_orphaned();
        this.arraySetterHelper(insArray, CTSdtContentRunImpl.INS$50);
    }
    
    @Override
    public void setInsArray(final int i, final CTRunTrackChange ins) {
        this.generatedSetterHelperImpl(ins, CTSdtContentRunImpl.INS$50, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTSdtContentRunImpl.INS$50, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTSdtContentRunImpl.INS$50);
            return target;
        }
    }
    
    @Override
    public void removeIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.INS$50, i);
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
                    return CTSdtContentRunImpl.this.getDelArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTSdtContentRunImpl.this.getDelArray(i);
                    CTSdtContentRunImpl.this.setDelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTSdtContentRunImpl.this.insertNewDel(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTSdtContentRunImpl.this.getDelArray(i);
                    CTSdtContentRunImpl.this.removeDel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfDelArray();
                }
            }
            return new DelList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getDelArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.DEL$52, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getDelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTSdtContentRunImpl.DEL$52, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.DEL$52);
        }
    }
    
    @Override
    public void setDelArray(final CTRunTrackChange[] delArray) {
        this.check_orphaned();
        this.arraySetterHelper(delArray, CTSdtContentRunImpl.DEL$52);
    }
    
    @Override
    public void setDelArray(final int i, final CTRunTrackChange del) {
        this.generatedSetterHelperImpl(del, CTSdtContentRunImpl.DEL$52, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTSdtContentRunImpl.DEL$52, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTSdtContentRunImpl.DEL$52);
            return target;
        }
    }
    
    @Override
    public void removeDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.DEL$52, i);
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
                    return CTSdtContentRunImpl.this.getMoveFromArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTSdtContentRunImpl.this.getMoveFromArray(i);
                    CTSdtContentRunImpl.this.setMoveFromArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTSdtContentRunImpl.this.insertNewMoveFrom(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTSdtContentRunImpl.this.getMoveFromArray(i);
                    CTSdtContentRunImpl.this.removeMoveFrom(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfMoveFromArray();
                }
            }
            return new MoveFromList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveFromArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.MOVEFROM$54, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveFromArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTSdtContentRunImpl.MOVEFROM$54, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.MOVEFROM$54);
        }
    }
    
    @Override
    public void setMoveFromArray(final CTRunTrackChange[] moveFromArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromArray, CTSdtContentRunImpl.MOVEFROM$54);
    }
    
    @Override
    public void setMoveFromArray(final int i, final CTRunTrackChange moveFrom) {
        this.generatedSetterHelperImpl(moveFrom, CTSdtContentRunImpl.MOVEFROM$54, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTSdtContentRunImpl.MOVEFROM$54, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTSdtContentRunImpl.MOVEFROM$54);
            return target;
        }
    }
    
    @Override
    public void removeMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.MOVEFROM$54, i);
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
                    return CTSdtContentRunImpl.this.getMoveToArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTSdtContentRunImpl.this.getMoveToArray(i);
                    CTSdtContentRunImpl.this.setMoveToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTSdtContentRunImpl.this.insertNewMoveTo(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTSdtContentRunImpl.this.getMoveToArray(i);
                    CTSdtContentRunImpl.this.removeMoveTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfMoveToArray();
                }
            }
            return new MoveToList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveToArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.MOVETO$56, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTSdtContentRunImpl.MOVETO$56, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.MOVETO$56);
        }
    }
    
    @Override
    public void setMoveToArray(final CTRunTrackChange[] moveToArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToArray, CTSdtContentRunImpl.MOVETO$56);
    }
    
    @Override
    public void setMoveToArray(final int i, final CTRunTrackChange moveTo) {
        this.generatedSetterHelperImpl(moveTo, CTSdtContentRunImpl.MOVETO$56, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTSdtContentRunImpl.MOVETO$56, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTSdtContentRunImpl.MOVETO$56);
            return target;
        }
    }
    
    @Override
    public void removeMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.MOVETO$56, i);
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
                    return CTSdtContentRunImpl.this.getOMathParaArray(i);
                }
                
                @Override
                public CTOMathPara set(final int i, final CTOMathPara o) {
                    final CTOMathPara old = CTSdtContentRunImpl.this.getOMathParaArray(i);
                    CTSdtContentRunImpl.this.setOMathParaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMathPara o) {
                    CTSdtContentRunImpl.this.insertNewOMathPara(i).set(o);
                }
                
                @Override
                public CTOMathPara remove(final int i) {
                    final CTOMathPara old = CTSdtContentRunImpl.this.getOMathParaArray(i);
                    CTSdtContentRunImpl.this.removeOMathPara(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfOMathParaArray();
                }
            }
            return new OMathParaList();
        }
    }
    
    @Override
    public CTOMathPara[] getOMathParaArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.OMATHPARA$58, new CTOMathPara[0]);
    }
    
    @Override
    public CTOMathPara getOMathParaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().find_element_user(CTSdtContentRunImpl.OMATHPARA$58, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.OMATHPARA$58);
        }
    }
    
    @Override
    public void setOMathParaArray(final CTOMathPara[] oMathParaArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathParaArray, CTSdtContentRunImpl.OMATHPARA$58);
    }
    
    @Override
    public void setOMathParaArray(final int i, final CTOMathPara oMathPara) {
        this.generatedSetterHelperImpl(oMathPara, CTSdtContentRunImpl.OMATHPARA$58, i, (short)2);
    }
    
    @Override
    public CTOMathPara insertNewOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().insert_element_user(CTSdtContentRunImpl.OMATHPARA$58, i);
            return target;
        }
    }
    
    @Override
    public CTOMathPara addNewOMathPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().add_element_user(CTSdtContentRunImpl.OMATHPARA$58);
            return target;
        }
    }
    
    @Override
    public void removeOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.OMATHPARA$58, i);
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
                    return CTSdtContentRunImpl.this.getOMathArray(i);
                }
                
                @Override
                public CTOMath set(final int i, final CTOMath o) {
                    final CTOMath old = CTSdtContentRunImpl.this.getOMathArray(i);
                    CTSdtContentRunImpl.this.setOMathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMath o) {
                    CTSdtContentRunImpl.this.insertNewOMath(i).set(o);
                }
                
                @Override
                public CTOMath remove(final int i) {
                    final CTOMath old = CTSdtContentRunImpl.this.getOMathArray(i);
                    CTSdtContentRunImpl.this.removeOMath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfOMathArray();
                }
            }
            return new OMathList();
        }
    }
    
    @Override
    public CTOMath[] getOMathArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.OMATH$60, new CTOMath[0]);
    }
    
    @Override
    public CTOMath getOMathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().find_element_user(CTSdtContentRunImpl.OMATH$60, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.OMATH$60);
        }
    }
    
    @Override
    public void setOMathArray(final CTOMath[] oMathArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathArray, CTSdtContentRunImpl.OMATH$60);
    }
    
    @Override
    public void setOMathArray(final int i, final CTOMath oMath) {
        this.generatedSetterHelperImpl(oMath, CTSdtContentRunImpl.OMATH$60, i, (short)2);
    }
    
    @Override
    public CTOMath insertNewOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().insert_element_user(CTSdtContentRunImpl.OMATH$60, i);
            return target;
        }
    }
    
    @Override
    public CTOMath addNewOMath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().add_element_user(CTSdtContentRunImpl.OMATH$60);
            return target;
        }
    }
    
    @Override
    public void removeOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.OMATH$60, i);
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
                    return CTSdtContentRunImpl.this.getFldSimpleArray(i);
                }
                
                @Override
                public CTSimpleField set(final int i, final CTSimpleField o) {
                    final CTSimpleField old = CTSdtContentRunImpl.this.getFldSimpleArray(i);
                    CTSdtContentRunImpl.this.setFldSimpleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSimpleField o) {
                    CTSdtContentRunImpl.this.insertNewFldSimple(i).set(o);
                }
                
                @Override
                public CTSimpleField remove(final int i) {
                    final CTSimpleField old = CTSdtContentRunImpl.this.getFldSimpleArray(i);
                    CTSdtContentRunImpl.this.removeFldSimple(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfFldSimpleArray();
                }
            }
            return new FldSimpleList();
        }
    }
    
    @Override
    public CTSimpleField[] getFldSimpleArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.FLDSIMPLE$62, new CTSimpleField[0]);
    }
    
    @Override
    public CTSimpleField getFldSimpleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().find_element_user(CTSdtContentRunImpl.FLDSIMPLE$62, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.FLDSIMPLE$62);
        }
    }
    
    @Override
    public void setFldSimpleArray(final CTSimpleField[] fldSimpleArray) {
        this.check_orphaned();
        this.arraySetterHelper(fldSimpleArray, CTSdtContentRunImpl.FLDSIMPLE$62);
    }
    
    @Override
    public void setFldSimpleArray(final int i, final CTSimpleField fldSimple) {
        this.generatedSetterHelperImpl(fldSimple, CTSdtContentRunImpl.FLDSIMPLE$62, i, (short)2);
    }
    
    @Override
    public CTSimpleField insertNewFldSimple(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().insert_element_user(CTSdtContentRunImpl.FLDSIMPLE$62, i);
            return target;
        }
    }
    
    @Override
    public CTSimpleField addNewFldSimple() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().add_element_user(CTSdtContentRunImpl.FLDSIMPLE$62);
            return target;
        }
    }
    
    @Override
    public void removeFldSimple(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.FLDSIMPLE$62, i);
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
                    return CTSdtContentRunImpl.this.getHyperlinkArray(i);
                }
                
                @Override
                public CTHyperlink set(final int i, final CTHyperlink o) {
                    final CTHyperlink old = CTSdtContentRunImpl.this.getHyperlinkArray(i);
                    CTSdtContentRunImpl.this.setHyperlinkArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHyperlink o) {
                    CTSdtContentRunImpl.this.insertNewHyperlink(i).set(o);
                }
                
                @Override
                public CTHyperlink remove(final int i) {
                    final CTHyperlink old = CTSdtContentRunImpl.this.getHyperlinkArray(i);
                    CTSdtContentRunImpl.this.removeHyperlink(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfHyperlinkArray();
                }
            }
            return new HyperlinkList();
        }
    }
    
    @Override
    public CTHyperlink[] getHyperlinkArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.HYPERLINK$64, new CTHyperlink[0]);
    }
    
    @Override
    public CTHyperlink getHyperlinkArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().find_element_user(CTSdtContentRunImpl.HYPERLINK$64, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.HYPERLINK$64);
        }
    }
    
    @Override
    public void setHyperlinkArray(final CTHyperlink[] hyperlinkArray) {
        this.check_orphaned();
        this.arraySetterHelper(hyperlinkArray, CTSdtContentRunImpl.HYPERLINK$64);
    }
    
    @Override
    public void setHyperlinkArray(final int i, final CTHyperlink hyperlink) {
        this.generatedSetterHelperImpl(hyperlink, CTSdtContentRunImpl.HYPERLINK$64, i, (short)2);
    }
    
    @Override
    public CTHyperlink insertNewHyperlink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().insert_element_user(CTSdtContentRunImpl.HYPERLINK$64, i);
            return target;
        }
    }
    
    @Override
    public CTHyperlink addNewHyperlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().add_element_user(CTSdtContentRunImpl.HYPERLINK$64);
            return target;
        }
    }
    
    @Override
    public void removeHyperlink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.HYPERLINK$64, i);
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
                    return CTSdtContentRunImpl.this.getSubDocArray(i);
                }
                
                @Override
                public CTRel set(final int i, final CTRel o) {
                    final CTRel old = CTSdtContentRunImpl.this.getSubDocArray(i);
                    CTSdtContentRunImpl.this.setSubDocArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRel o) {
                    CTSdtContentRunImpl.this.insertNewSubDoc(i).set(o);
                }
                
                @Override
                public CTRel remove(final int i) {
                    final CTRel old = CTSdtContentRunImpl.this.getSubDocArray(i);
                    CTSdtContentRunImpl.this.removeSubDoc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtContentRunImpl.this.sizeOfSubDocArray();
                }
            }
            return new SubDocList();
        }
    }
    
    @Override
    public CTRel[] getSubDocArray() {
        return this.getXmlObjectArray(CTSdtContentRunImpl.SUBDOC$66, new CTRel[0]);
    }
    
    @Override
    public CTRel getSubDocArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTSdtContentRunImpl.SUBDOC$66, i);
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
            return this.get_store().count_elements(CTSdtContentRunImpl.SUBDOC$66);
        }
    }
    
    @Override
    public void setSubDocArray(final CTRel[] subDocArray) {
        this.check_orphaned();
        this.arraySetterHelper(subDocArray, CTSdtContentRunImpl.SUBDOC$66);
    }
    
    @Override
    public void setSubDocArray(final int i, final CTRel subDoc) {
        this.generatedSetterHelperImpl(subDoc, CTSdtContentRunImpl.SUBDOC$66, i, (short)2);
    }
    
    @Override
    public CTRel insertNewSubDoc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().insert_element_user(CTSdtContentRunImpl.SUBDOC$66, i);
            return target;
        }
    }
    
    @Override
    public CTRel addNewSubDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTSdtContentRunImpl.SUBDOC$66);
            return target;
        }
    }
    
    @Override
    public void removeSubDoc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtContentRunImpl.SUBDOC$66, i);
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
    }
}
