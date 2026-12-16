// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAltChunk;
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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTbl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTP;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtBlock;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCustomXmlBlock;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTxbxContent;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTxbxContentImpl extends XmlComplexContentImpl implements CTTxbxContent
{
    private static final long serialVersionUID = 1L;
    private static final QName CUSTOMXML$0;
    private static final QName SDT$2;
    private static final QName P$4;
    private static final QName TBL$6;
    private static final QName PROOFERR$8;
    private static final QName PERMSTART$10;
    private static final QName PERMEND$12;
    private static final QName BOOKMARKSTART$14;
    private static final QName BOOKMARKEND$16;
    private static final QName MOVEFROMRANGESTART$18;
    private static final QName MOVEFROMRANGEEND$20;
    private static final QName MOVETORANGESTART$22;
    private static final QName MOVETORANGEEND$24;
    private static final QName COMMENTRANGESTART$26;
    private static final QName COMMENTRANGEEND$28;
    private static final QName CUSTOMXMLINSRANGESTART$30;
    private static final QName CUSTOMXMLINSRANGEEND$32;
    private static final QName CUSTOMXMLDELRANGESTART$34;
    private static final QName CUSTOMXMLDELRANGEEND$36;
    private static final QName CUSTOMXMLMOVEFROMRANGESTART$38;
    private static final QName CUSTOMXMLMOVEFROMRANGEEND$40;
    private static final QName CUSTOMXMLMOVETORANGESTART$42;
    private static final QName CUSTOMXMLMOVETORANGEEND$44;
    private static final QName INS$46;
    private static final QName DEL$48;
    private static final QName MOVEFROM$50;
    private static final QName MOVETO$52;
    private static final QName OMATHPARA$54;
    private static final QName OMATH$56;
    private static final QName ALTCHUNK$58;
    
    public CTTxbxContentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCustomXmlBlock> getCustomXmlList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustomXmlList extends AbstractList<CTCustomXmlBlock>
            {
                @Override
                public CTCustomXmlBlock get(final int i) {
                    return CTTxbxContentImpl.this.getCustomXmlArray(i);
                }
                
                @Override
                public CTCustomXmlBlock set(final int i, final CTCustomXmlBlock o) {
                    final CTCustomXmlBlock old = CTTxbxContentImpl.this.getCustomXmlArray(i);
                    CTTxbxContentImpl.this.setCustomXmlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCustomXmlBlock o) {
                    CTTxbxContentImpl.this.insertNewCustomXml(i).set((XmlObject)o);
                }
                
                @Override
                public CTCustomXmlBlock remove(final int i) {
                    final CTCustomXmlBlock old = CTTxbxContentImpl.this.getCustomXmlArray(i);
                    CTTxbxContentImpl.this.removeCustomXml(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCustomXmlArray();
                }
            }
            return new CustomXmlList();
        }
    }
    
    @Override
    public CTCustomXmlBlock[] getCustomXmlArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.CUSTOMXML$0, new CTCustomXmlBlock[0]);
    }
    
    @Override
    public CTCustomXmlBlock getCustomXmlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlBlock target = null;
            target = (CTCustomXmlBlock)this.get_store().find_element_user(CTTxbxContentImpl.CUSTOMXML$0, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.CUSTOMXML$0);
        }
    }
    
    @Override
    public void setCustomXmlArray(final CTCustomXmlBlock[] customXmlArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])customXmlArray, CTTxbxContentImpl.CUSTOMXML$0);
    }
    
    @Override
    public void setCustomXmlArray(final int i, final CTCustomXmlBlock customXml) {
        this.generatedSetterHelperImpl((XmlObject)customXml, CTTxbxContentImpl.CUSTOMXML$0, i, (short)2);
    }
    
    @Override
    public CTCustomXmlBlock insertNewCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlBlock target = null;
            target = (CTCustomXmlBlock)this.get_store().insert_element_user(CTTxbxContentImpl.CUSTOMXML$0, i);
            return target;
        }
    }
    
    @Override
    public CTCustomXmlBlock addNewCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlBlock target = null;
            target = (CTCustomXmlBlock)this.get_store().add_element_user(CTTxbxContentImpl.CUSTOMXML$0);
            return target;
        }
    }
    
    @Override
    public void removeCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.CUSTOMXML$0, i);
        }
    }
    
    @Override
    public List<CTSdtBlock> getSdtList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SdtList extends AbstractList<CTSdtBlock>
            {
                @Override
                public CTSdtBlock get(final int i) {
                    return CTTxbxContentImpl.this.getSdtArray(i);
                }
                
                @Override
                public CTSdtBlock set(final int i, final CTSdtBlock o) {
                    final CTSdtBlock old = CTTxbxContentImpl.this.getSdtArray(i);
                    CTTxbxContentImpl.this.setSdtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSdtBlock o) {
                    CTTxbxContentImpl.this.insertNewSdt(i).set(o);
                }
                
                @Override
                public CTSdtBlock remove(final int i) {
                    final CTSdtBlock old = CTTxbxContentImpl.this.getSdtArray(i);
                    CTTxbxContentImpl.this.removeSdt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfSdtArray();
                }
            }
            return new SdtList();
        }
    }
    
    @Override
    public CTSdtBlock[] getSdtArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.SDT$2, new CTSdtBlock[0]);
    }
    
    @Override
    public CTSdtBlock getSdtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtBlock target = null;
            target = (CTSdtBlock)this.get_store().find_element_user(CTTxbxContentImpl.SDT$2, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.SDT$2);
        }
    }
    
    @Override
    public void setSdtArray(final CTSdtBlock[] sdtArray) {
        this.check_orphaned();
        this.arraySetterHelper(sdtArray, CTTxbxContentImpl.SDT$2);
    }
    
    @Override
    public void setSdtArray(final int i, final CTSdtBlock sdt) {
        this.generatedSetterHelperImpl(sdt, CTTxbxContentImpl.SDT$2, i, (short)2);
    }
    
    @Override
    public CTSdtBlock insertNewSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtBlock target = null;
            target = (CTSdtBlock)this.get_store().insert_element_user(CTTxbxContentImpl.SDT$2, i);
            return target;
        }
    }
    
    @Override
    public CTSdtBlock addNewSdt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtBlock target = null;
            target = (CTSdtBlock)this.get_store().add_element_user(CTTxbxContentImpl.SDT$2);
            return target;
        }
    }
    
    @Override
    public void removeSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.SDT$2, i);
        }
    }
    
    @Override
    public List<CTP> getPList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PList extends AbstractList<CTP>
            {
                @Override
                public CTP get(final int i) {
                    return CTTxbxContentImpl.this.getPArray(i);
                }
                
                @Override
                public CTP set(final int i, final CTP o) {
                    final CTP old = CTTxbxContentImpl.this.getPArray(i);
                    CTTxbxContentImpl.this.setPArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTP o) {
                    CTTxbxContentImpl.this.insertNewP(i).set(o);
                }
                
                @Override
                public CTP remove(final int i) {
                    final CTP old = CTTxbxContentImpl.this.getPArray(i);
                    CTTxbxContentImpl.this.removeP(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfPArray();
                }
            }
            return new PList();
        }
    }
    
    @Override
    public CTP[] getPArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.P$4, new CTP[0]);
    }
    
    @Override
    public CTP getPArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTP target = null;
            target = (CTP)this.get_store().find_element_user(CTTxbxContentImpl.P$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTxbxContentImpl.P$4);
        }
    }
    
    @Override
    public void setPArray(final CTP[] pArray) {
        this.check_orphaned();
        this.arraySetterHelper(pArray, CTTxbxContentImpl.P$4);
    }
    
    @Override
    public void setPArray(final int i, final CTP p) {
        this.generatedSetterHelperImpl(p, CTTxbxContentImpl.P$4, i, (short)2);
    }
    
    @Override
    public CTP insertNewP(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTP target = null;
            target = (CTP)this.get_store().insert_element_user(CTTxbxContentImpl.P$4, i);
            return target;
        }
    }
    
    @Override
    public CTP addNewP() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTP target = null;
            target = (CTP)this.get_store().add_element_user(CTTxbxContentImpl.P$4);
            return target;
        }
    }
    
    @Override
    public void removeP(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.P$4, i);
        }
    }
    
    @Override
    public List<CTTbl> getTblList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TblList extends AbstractList<CTTbl>
            {
                @Override
                public CTTbl get(final int i) {
                    return CTTxbxContentImpl.this.getTblArray(i);
                }
                
                @Override
                public CTTbl set(final int i, final CTTbl o) {
                    final CTTbl old = CTTxbxContentImpl.this.getTblArray(i);
                    CTTxbxContentImpl.this.setTblArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTbl o) {
                    CTTxbxContentImpl.this.insertNewTbl(i).set(o);
                }
                
                @Override
                public CTTbl remove(final int i) {
                    final CTTbl old = CTTxbxContentImpl.this.getTblArray(i);
                    CTTxbxContentImpl.this.removeTbl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfTblArray();
                }
            }
            return new TblList();
        }
    }
    
    @Override
    public CTTbl[] getTblArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.TBL$6, new CTTbl[0]);
    }
    
    @Override
    public CTTbl getTblArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTbl target = null;
            target = (CTTbl)this.get_store().find_element_user(CTTxbxContentImpl.TBL$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTblArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTxbxContentImpl.TBL$6);
        }
    }
    
    @Override
    public void setTblArray(final CTTbl[] tblArray) {
        this.check_orphaned();
        this.arraySetterHelper(tblArray, CTTxbxContentImpl.TBL$6);
    }
    
    @Override
    public void setTblArray(final int i, final CTTbl tbl) {
        this.generatedSetterHelperImpl(tbl, CTTxbxContentImpl.TBL$6, i, (short)2);
    }
    
    @Override
    public CTTbl insertNewTbl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTbl target = null;
            target = (CTTbl)this.get_store().insert_element_user(CTTxbxContentImpl.TBL$6, i);
            return target;
        }
    }
    
    @Override
    public CTTbl addNewTbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTbl target = null;
            target = (CTTbl)this.get_store().add_element_user(CTTxbxContentImpl.TBL$6);
            return target;
        }
    }
    
    @Override
    public void removeTbl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.TBL$6, i);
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
                    return CTTxbxContentImpl.this.getProofErrArray(i);
                }
                
                @Override
                public CTProofErr set(final int i, final CTProofErr o) {
                    final CTProofErr old = CTTxbxContentImpl.this.getProofErrArray(i);
                    CTTxbxContentImpl.this.setProofErrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTProofErr o) {
                    CTTxbxContentImpl.this.insertNewProofErr(i).set(o);
                }
                
                @Override
                public CTProofErr remove(final int i) {
                    final CTProofErr old = CTTxbxContentImpl.this.getProofErrArray(i);
                    CTTxbxContentImpl.this.removeProofErr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfProofErrArray();
                }
            }
            return new ProofErrList();
        }
    }
    
    @Override
    public CTProofErr[] getProofErrArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.PROOFERR$8, new CTProofErr[0]);
    }
    
    @Override
    public CTProofErr getProofErrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().find_element_user(CTTxbxContentImpl.PROOFERR$8, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.PROOFERR$8);
        }
    }
    
    @Override
    public void setProofErrArray(final CTProofErr[] proofErrArray) {
        this.check_orphaned();
        this.arraySetterHelper(proofErrArray, CTTxbxContentImpl.PROOFERR$8);
    }
    
    @Override
    public void setProofErrArray(final int i, final CTProofErr proofErr) {
        this.generatedSetterHelperImpl(proofErr, CTTxbxContentImpl.PROOFERR$8, i, (short)2);
    }
    
    @Override
    public CTProofErr insertNewProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().insert_element_user(CTTxbxContentImpl.PROOFERR$8, i);
            return target;
        }
    }
    
    @Override
    public CTProofErr addNewProofErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().add_element_user(CTTxbxContentImpl.PROOFERR$8);
            return target;
        }
    }
    
    @Override
    public void removeProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.PROOFERR$8, i);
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
                    return CTTxbxContentImpl.this.getPermStartArray(i);
                }
                
                @Override
                public CTPermStart set(final int i, final CTPermStart o) {
                    final CTPermStart old = CTTxbxContentImpl.this.getPermStartArray(i);
                    CTTxbxContentImpl.this.setPermStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPermStart o) {
                    CTTxbxContentImpl.this.insertNewPermStart(i).set(o);
                }
                
                @Override
                public CTPermStart remove(final int i) {
                    final CTPermStart old = CTTxbxContentImpl.this.getPermStartArray(i);
                    CTTxbxContentImpl.this.removePermStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfPermStartArray();
                }
            }
            return new PermStartList();
        }
    }
    
    @Override
    public CTPermStart[] getPermStartArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.PERMSTART$10, new CTPermStart[0]);
    }
    
    @Override
    public CTPermStart getPermStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().find_element_user(CTTxbxContentImpl.PERMSTART$10, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.PERMSTART$10);
        }
    }
    
    @Override
    public void setPermStartArray(final CTPermStart[] permStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(permStartArray, CTTxbxContentImpl.PERMSTART$10);
    }
    
    @Override
    public void setPermStartArray(final int i, final CTPermStart permStart) {
        this.generatedSetterHelperImpl(permStart, CTTxbxContentImpl.PERMSTART$10, i, (short)2);
    }
    
    @Override
    public CTPermStart insertNewPermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().insert_element_user(CTTxbxContentImpl.PERMSTART$10, i);
            return target;
        }
    }
    
    @Override
    public CTPermStart addNewPermStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().add_element_user(CTTxbxContentImpl.PERMSTART$10);
            return target;
        }
    }
    
    @Override
    public void removePermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.PERMSTART$10, i);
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
                    return CTTxbxContentImpl.this.getPermEndArray(i);
                }
                
                @Override
                public CTPerm set(final int i, final CTPerm o) {
                    final CTPerm old = CTTxbxContentImpl.this.getPermEndArray(i);
                    CTTxbxContentImpl.this.setPermEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPerm o) {
                    CTTxbxContentImpl.this.insertNewPermEnd(i).set(o);
                }
                
                @Override
                public CTPerm remove(final int i) {
                    final CTPerm old = CTTxbxContentImpl.this.getPermEndArray(i);
                    CTTxbxContentImpl.this.removePermEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfPermEndArray();
                }
            }
            return new PermEndList();
        }
    }
    
    @Override
    public CTPerm[] getPermEndArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.PERMEND$12, new CTPerm[0]);
    }
    
    @Override
    public CTPerm getPermEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().find_element_user(CTTxbxContentImpl.PERMEND$12, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.PERMEND$12);
        }
    }
    
    @Override
    public void setPermEndArray(final CTPerm[] permEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(permEndArray, CTTxbxContentImpl.PERMEND$12);
    }
    
    @Override
    public void setPermEndArray(final int i, final CTPerm permEnd) {
        this.generatedSetterHelperImpl(permEnd, CTTxbxContentImpl.PERMEND$12, i, (short)2);
    }
    
    @Override
    public CTPerm insertNewPermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().insert_element_user(CTTxbxContentImpl.PERMEND$12, i);
            return target;
        }
    }
    
    @Override
    public CTPerm addNewPermEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().add_element_user(CTTxbxContentImpl.PERMEND$12);
            return target;
        }
    }
    
    @Override
    public void removePermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.PERMEND$12, i);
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
                    return CTTxbxContentImpl.this.getBookmarkStartArray(i);
                }
                
                @Override
                public CTBookmark set(final int i, final CTBookmark o) {
                    final CTBookmark old = CTTxbxContentImpl.this.getBookmarkStartArray(i);
                    CTTxbxContentImpl.this.setBookmarkStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBookmark o) {
                    CTTxbxContentImpl.this.insertNewBookmarkStart(i).set(o);
                }
                
                @Override
                public CTBookmark remove(final int i) {
                    final CTBookmark old = CTTxbxContentImpl.this.getBookmarkStartArray(i);
                    CTTxbxContentImpl.this.removeBookmarkStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfBookmarkStartArray();
                }
            }
            return new BookmarkStartList();
        }
    }
    
    @Override
    public CTBookmark[] getBookmarkStartArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.BOOKMARKSTART$14, new CTBookmark[0]);
    }
    
    @Override
    public CTBookmark getBookmarkStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().find_element_user(CTTxbxContentImpl.BOOKMARKSTART$14, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.BOOKMARKSTART$14);
        }
    }
    
    @Override
    public void setBookmarkStartArray(final CTBookmark[] bookmarkStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkStartArray, CTTxbxContentImpl.BOOKMARKSTART$14);
    }
    
    @Override
    public void setBookmarkStartArray(final int i, final CTBookmark bookmarkStart) {
        this.generatedSetterHelperImpl(bookmarkStart, CTTxbxContentImpl.BOOKMARKSTART$14, i, (short)2);
    }
    
    @Override
    public CTBookmark insertNewBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().insert_element_user(CTTxbxContentImpl.BOOKMARKSTART$14, i);
            return target;
        }
    }
    
    @Override
    public CTBookmark addNewBookmarkStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().add_element_user(CTTxbxContentImpl.BOOKMARKSTART$14);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.BOOKMARKSTART$14, i);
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
                    return CTTxbxContentImpl.this.getBookmarkEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getBookmarkEndArray(i);
                    CTTxbxContentImpl.this.setBookmarkEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTTxbxContentImpl.this.insertNewBookmarkEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getBookmarkEndArray(i);
                    CTTxbxContentImpl.this.removeBookmarkEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfBookmarkEndArray();
                }
            }
            return new BookmarkEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getBookmarkEndArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.BOOKMARKEND$16, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getBookmarkEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTTxbxContentImpl.BOOKMARKEND$16, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.BOOKMARKEND$16);
        }
    }
    
    @Override
    public void setBookmarkEndArray(final CTMarkupRange[] bookmarkEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkEndArray, CTTxbxContentImpl.BOOKMARKEND$16);
    }
    
    @Override
    public void setBookmarkEndArray(final int i, final CTMarkupRange bookmarkEnd) {
        this.generatedSetterHelperImpl(bookmarkEnd, CTTxbxContentImpl.BOOKMARKEND$16, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTTxbxContentImpl.BOOKMARKEND$16, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewBookmarkEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTTxbxContentImpl.BOOKMARKEND$16);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.BOOKMARKEND$16, i);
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
                    return CTTxbxContentImpl.this.getMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTTxbxContentImpl.this.getMoveFromRangeStartArray(i);
                    CTTxbxContentImpl.this.setMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTTxbxContentImpl.this.insertNewMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTTxbxContentImpl.this.getMoveFromRangeStartArray(i);
                    CTTxbxContentImpl.this.removeMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfMoveFromRangeStartArray();
                }
            }
            return new MoveFromRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.MOVEFROMRANGESTART$18, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTTxbxContentImpl.MOVEFROMRANGESTART$18, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.MOVEFROMRANGESTART$18);
        }
    }
    
    @Override
    public void setMoveFromRangeStartArray(final CTMoveBookmark[] moveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeStartArray, CTTxbxContentImpl.MOVEFROMRANGESTART$18);
    }
    
    @Override
    public void setMoveFromRangeStartArray(final int i, final CTMoveBookmark moveFromRangeStart) {
        this.generatedSetterHelperImpl(moveFromRangeStart, CTTxbxContentImpl.MOVEFROMRANGESTART$18, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTTxbxContentImpl.MOVEFROMRANGESTART$18, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTTxbxContentImpl.MOVEFROMRANGESTART$18);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.MOVEFROMRANGESTART$18, i);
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
                    return CTTxbxContentImpl.this.getMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getMoveFromRangeEndArray(i);
                    CTTxbxContentImpl.this.setMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTTxbxContentImpl.this.insertNewMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getMoveFromRangeEndArray(i);
                    CTTxbxContentImpl.this.removeMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfMoveFromRangeEndArray();
                }
            }
            return new MoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.MOVEFROMRANGEEND$20, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTTxbxContentImpl.MOVEFROMRANGEEND$20, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.MOVEFROMRANGEEND$20);
        }
    }
    
    @Override
    public void setMoveFromRangeEndArray(final CTMarkupRange[] moveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeEndArray, CTTxbxContentImpl.MOVEFROMRANGEEND$20);
    }
    
    @Override
    public void setMoveFromRangeEndArray(final int i, final CTMarkupRange moveFromRangeEnd) {
        this.generatedSetterHelperImpl(moveFromRangeEnd, CTTxbxContentImpl.MOVEFROMRANGEEND$20, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTTxbxContentImpl.MOVEFROMRANGEEND$20, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTTxbxContentImpl.MOVEFROMRANGEEND$20);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.MOVEFROMRANGEEND$20, i);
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
                    return CTTxbxContentImpl.this.getMoveToRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTTxbxContentImpl.this.getMoveToRangeStartArray(i);
                    CTTxbxContentImpl.this.setMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTTxbxContentImpl.this.insertNewMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTTxbxContentImpl.this.getMoveToRangeStartArray(i);
                    CTTxbxContentImpl.this.removeMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfMoveToRangeStartArray();
                }
            }
            return new MoveToRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.MOVETORANGESTART$22, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTTxbxContentImpl.MOVETORANGESTART$22, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.MOVETORANGESTART$22);
        }
    }
    
    @Override
    public void setMoveToRangeStartArray(final CTMoveBookmark[] moveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeStartArray, CTTxbxContentImpl.MOVETORANGESTART$22);
    }
    
    @Override
    public void setMoveToRangeStartArray(final int i, final CTMoveBookmark moveToRangeStart) {
        this.generatedSetterHelperImpl(moveToRangeStart, CTTxbxContentImpl.MOVETORANGESTART$22, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTTxbxContentImpl.MOVETORANGESTART$22, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTTxbxContentImpl.MOVETORANGESTART$22);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.MOVETORANGESTART$22, i);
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
                    return CTTxbxContentImpl.this.getMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getMoveToRangeEndArray(i);
                    CTTxbxContentImpl.this.setMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTTxbxContentImpl.this.insertNewMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getMoveToRangeEndArray(i);
                    CTTxbxContentImpl.this.removeMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfMoveToRangeEndArray();
                }
            }
            return new MoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.MOVETORANGEEND$24, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTTxbxContentImpl.MOVETORANGEEND$24, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.MOVETORANGEEND$24);
        }
    }
    
    @Override
    public void setMoveToRangeEndArray(final CTMarkupRange[] moveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeEndArray, CTTxbxContentImpl.MOVETORANGEEND$24);
    }
    
    @Override
    public void setMoveToRangeEndArray(final int i, final CTMarkupRange moveToRangeEnd) {
        this.generatedSetterHelperImpl(moveToRangeEnd, CTTxbxContentImpl.MOVETORANGEEND$24, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTTxbxContentImpl.MOVETORANGEEND$24, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTTxbxContentImpl.MOVETORANGEEND$24);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.MOVETORANGEEND$24, i);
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
                    return CTTxbxContentImpl.this.getCommentRangeStartArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getCommentRangeStartArray(i);
                    CTTxbxContentImpl.this.setCommentRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTTxbxContentImpl.this.insertNewCommentRangeStart(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getCommentRangeStartArray(i);
                    CTTxbxContentImpl.this.removeCommentRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCommentRangeStartArray();
                }
            }
            return new CommentRangeStartList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeStartArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.COMMENTRANGESTART$26, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTTxbxContentImpl.COMMENTRANGESTART$26, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.COMMENTRANGESTART$26);
        }
    }
    
    @Override
    public void setCommentRangeStartArray(final CTMarkupRange[] commentRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeStartArray, CTTxbxContentImpl.COMMENTRANGESTART$26);
    }
    
    @Override
    public void setCommentRangeStartArray(final int i, final CTMarkupRange commentRangeStart) {
        this.generatedSetterHelperImpl(commentRangeStart, CTTxbxContentImpl.COMMENTRANGESTART$26, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTTxbxContentImpl.COMMENTRANGESTART$26, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTTxbxContentImpl.COMMENTRANGESTART$26);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.COMMENTRANGESTART$26, i);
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
                    return CTTxbxContentImpl.this.getCommentRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getCommentRangeEndArray(i);
                    CTTxbxContentImpl.this.setCommentRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTTxbxContentImpl.this.insertNewCommentRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTTxbxContentImpl.this.getCommentRangeEndArray(i);
                    CTTxbxContentImpl.this.removeCommentRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCommentRangeEndArray();
                }
            }
            return new CommentRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeEndArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.COMMENTRANGEEND$28, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTTxbxContentImpl.COMMENTRANGEEND$28, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.COMMENTRANGEEND$28);
        }
    }
    
    @Override
    public void setCommentRangeEndArray(final CTMarkupRange[] commentRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeEndArray, CTTxbxContentImpl.COMMENTRANGEEND$28);
    }
    
    @Override
    public void setCommentRangeEndArray(final int i, final CTMarkupRange commentRangeEnd) {
        this.generatedSetterHelperImpl(commentRangeEnd, CTTxbxContentImpl.COMMENTRANGEEND$28, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTTxbxContentImpl.COMMENTRANGEEND$28, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTTxbxContentImpl.COMMENTRANGEEND$28);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.COMMENTRANGEEND$28, i);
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
                    return CTTxbxContentImpl.this.getCustomXmlInsRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTTxbxContentImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTTxbxContentImpl.this.setCustomXmlInsRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTTxbxContentImpl.this.insertNewCustomXmlInsRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTTxbxContentImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTTxbxContentImpl.this.removeCustomXmlInsRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCustomXmlInsRangeStartArray();
                }
            }
            return new CustomXmlInsRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlInsRangeStartArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.CUSTOMXMLINSRANGESTART$30, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlInsRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTTxbxContentImpl.CUSTOMXMLINSRANGESTART$30, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.CUSTOMXMLINSRANGESTART$30);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final CTTrackChange[] customXmlInsRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeStartArray, CTTxbxContentImpl.CUSTOMXMLINSRANGESTART$30);
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final int i, final CTTrackChange customXmlInsRangeStart) {
        this.generatedSetterHelperImpl(customXmlInsRangeStart, CTTxbxContentImpl.CUSTOMXMLINSRANGESTART$30, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTTxbxContentImpl.CUSTOMXMLINSRANGESTART$30, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlInsRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTTxbxContentImpl.CUSTOMXMLINSRANGESTART$30);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.CUSTOMXMLINSRANGESTART$30, i);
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
                    return CTTxbxContentImpl.this.getCustomXmlInsRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTTxbxContentImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTTxbxContentImpl.this.setCustomXmlInsRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTTxbxContentImpl.this.insertNewCustomXmlInsRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTTxbxContentImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTTxbxContentImpl.this.removeCustomXmlInsRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCustomXmlInsRangeEndArray();
                }
            }
            return new CustomXmlInsRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlInsRangeEndArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.CUSTOMXMLINSRANGEEND$32, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlInsRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTTxbxContentImpl.CUSTOMXMLINSRANGEEND$32, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.CUSTOMXMLINSRANGEEND$32);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final CTMarkup[] customXmlInsRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeEndArray, CTTxbxContentImpl.CUSTOMXMLINSRANGEEND$32);
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final int i, final CTMarkup customXmlInsRangeEnd) {
        this.generatedSetterHelperImpl(customXmlInsRangeEnd, CTTxbxContentImpl.CUSTOMXMLINSRANGEEND$32, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTTxbxContentImpl.CUSTOMXMLINSRANGEEND$32, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlInsRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTTxbxContentImpl.CUSTOMXMLINSRANGEEND$32);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.CUSTOMXMLINSRANGEEND$32, i);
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
                    return CTTxbxContentImpl.this.getCustomXmlDelRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTTxbxContentImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTTxbxContentImpl.this.setCustomXmlDelRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTTxbxContentImpl.this.insertNewCustomXmlDelRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTTxbxContentImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTTxbxContentImpl.this.removeCustomXmlDelRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCustomXmlDelRangeStartArray();
                }
            }
            return new CustomXmlDelRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlDelRangeStartArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.CUSTOMXMLDELRANGESTART$34, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlDelRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTTxbxContentImpl.CUSTOMXMLDELRANGESTART$34, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.CUSTOMXMLDELRANGESTART$34);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final CTTrackChange[] customXmlDelRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeStartArray, CTTxbxContentImpl.CUSTOMXMLDELRANGESTART$34);
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final int i, final CTTrackChange customXmlDelRangeStart) {
        this.generatedSetterHelperImpl(customXmlDelRangeStart, CTTxbxContentImpl.CUSTOMXMLDELRANGESTART$34, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTTxbxContentImpl.CUSTOMXMLDELRANGESTART$34, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlDelRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTTxbxContentImpl.CUSTOMXMLDELRANGESTART$34);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.CUSTOMXMLDELRANGESTART$34, i);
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
                    return CTTxbxContentImpl.this.getCustomXmlDelRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTTxbxContentImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTTxbxContentImpl.this.setCustomXmlDelRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTTxbxContentImpl.this.insertNewCustomXmlDelRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTTxbxContentImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTTxbxContentImpl.this.removeCustomXmlDelRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCustomXmlDelRangeEndArray();
                }
            }
            return new CustomXmlDelRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlDelRangeEndArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.CUSTOMXMLDELRANGEEND$36, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlDelRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTTxbxContentImpl.CUSTOMXMLDELRANGEEND$36, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.CUSTOMXMLDELRANGEEND$36);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final CTMarkup[] customXmlDelRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeEndArray, CTTxbxContentImpl.CUSTOMXMLDELRANGEEND$36);
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final int i, final CTMarkup customXmlDelRangeEnd) {
        this.generatedSetterHelperImpl(customXmlDelRangeEnd, CTTxbxContentImpl.CUSTOMXMLDELRANGEEND$36, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTTxbxContentImpl.CUSTOMXMLDELRANGEEND$36, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlDelRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTTxbxContentImpl.CUSTOMXMLDELRANGEEND$36);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.CUSTOMXMLDELRANGEEND$36, i);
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
                    return CTTxbxContentImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTTxbxContentImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTTxbxContentImpl.this.setCustomXmlMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTTxbxContentImpl.this.insertNewCustomXmlMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTTxbxContentImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTTxbxContentImpl.this.removeCustomXmlMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCustomXmlMoveFromRangeStartArray();
                }
            }
            return new CustomXmlMoveFromRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGESTART$38, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGESTART$38, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGESTART$38);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final CTTrackChange[] customXmlMoveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeStartArray, CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGESTART$38);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final int i, final CTTrackChange customXmlMoveFromRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeStart, CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGESTART$38, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGESTART$38, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGESTART$38);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGESTART$38, i);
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
                    return CTTxbxContentImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTTxbxContentImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTTxbxContentImpl.this.setCustomXmlMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTTxbxContentImpl.this.insertNewCustomXmlMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTTxbxContentImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTTxbxContentImpl.this.removeCustomXmlMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCustomXmlMoveFromRangeEndArray();
                }
            }
            return new CustomXmlMoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGEEND$40, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGEEND$40, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGEEND$40);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final CTMarkup[] customXmlMoveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeEndArray, CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGEEND$40);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final int i, final CTMarkup customXmlMoveFromRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeEnd, CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGEEND$40, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGEEND$40, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGEEND$40);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.CUSTOMXMLMOVEFROMRANGEEND$40, i);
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
                    return CTTxbxContentImpl.this.getCustomXmlMoveToRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTTxbxContentImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTTxbxContentImpl.this.setCustomXmlMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTTxbxContentImpl.this.insertNewCustomXmlMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTTxbxContentImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTTxbxContentImpl.this.removeCustomXmlMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCustomXmlMoveToRangeStartArray();
                }
            }
            return new CustomXmlMoveToRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.CUSTOMXMLMOVETORANGESTART$42, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTTxbxContentImpl.CUSTOMXMLMOVETORANGESTART$42, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.CUSTOMXMLMOVETORANGESTART$42);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final CTTrackChange[] customXmlMoveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeStartArray, CTTxbxContentImpl.CUSTOMXMLMOVETORANGESTART$42);
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final int i, final CTTrackChange customXmlMoveToRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeStart, CTTxbxContentImpl.CUSTOMXMLMOVETORANGESTART$42, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTTxbxContentImpl.CUSTOMXMLMOVETORANGESTART$42, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTTxbxContentImpl.CUSTOMXMLMOVETORANGESTART$42);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.CUSTOMXMLMOVETORANGESTART$42, i);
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
                    return CTTxbxContentImpl.this.getCustomXmlMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTTxbxContentImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTTxbxContentImpl.this.setCustomXmlMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTTxbxContentImpl.this.insertNewCustomXmlMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTTxbxContentImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTTxbxContentImpl.this.removeCustomXmlMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfCustomXmlMoveToRangeEndArray();
                }
            }
            return new CustomXmlMoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.CUSTOMXMLMOVETORANGEEND$44, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTTxbxContentImpl.CUSTOMXMLMOVETORANGEEND$44, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.CUSTOMXMLMOVETORANGEEND$44);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final CTMarkup[] customXmlMoveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeEndArray, CTTxbxContentImpl.CUSTOMXMLMOVETORANGEEND$44);
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final int i, final CTMarkup customXmlMoveToRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeEnd, CTTxbxContentImpl.CUSTOMXMLMOVETORANGEEND$44, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTTxbxContentImpl.CUSTOMXMLMOVETORANGEEND$44, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTTxbxContentImpl.CUSTOMXMLMOVETORANGEEND$44);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.CUSTOMXMLMOVETORANGEEND$44, i);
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
                    return CTTxbxContentImpl.this.getInsArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTTxbxContentImpl.this.getInsArray(i);
                    CTTxbxContentImpl.this.setInsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTTxbxContentImpl.this.insertNewIns(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTTxbxContentImpl.this.getInsArray(i);
                    CTTxbxContentImpl.this.removeIns(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfInsArray();
                }
            }
            return new InsList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getInsArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.INS$46, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getInsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTTxbxContentImpl.INS$46, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.INS$46);
        }
    }
    
    @Override
    public void setInsArray(final CTRunTrackChange[] insArray) {
        this.check_orphaned();
        this.arraySetterHelper(insArray, CTTxbxContentImpl.INS$46);
    }
    
    @Override
    public void setInsArray(final int i, final CTRunTrackChange ins) {
        this.generatedSetterHelperImpl(ins, CTTxbxContentImpl.INS$46, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTTxbxContentImpl.INS$46, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTTxbxContentImpl.INS$46);
            return target;
        }
    }
    
    @Override
    public void removeIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.INS$46, i);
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
                    return CTTxbxContentImpl.this.getDelArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTTxbxContentImpl.this.getDelArray(i);
                    CTTxbxContentImpl.this.setDelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTTxbxContentImpl.this.insertNewDel(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTTxbxContentImpl.this.getDelArray(i);
                    CTTxbxContentImpl.this.removeDel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfDelArray();
                }
            }
            return new DelList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getDelArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.DEL$48, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getDelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTTxbxContentImpl.DEL$48, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.DEL$48);
        }
    }
    
    @Override
    public void setDelArray(final CTRunTrackChange[] delArray) {
        this.check_orphaned();
        this.arraySetterHelper(delArray, CTTxbxContentImpl.DEL$48);
    }
    
    @Override
    public void setDelArray(final int i, final CTRunTrackChange del) {
        this.generatedSetterHelperImpl(del, CTTxbxContentImpl.DEL$48, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTTxbxContentImpl.DEL$48, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTTxbxContentImpl.DEL$48);
            return target;
        }
    }
    
    @Override
    public void removeDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.DEL$48, i);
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
                    return CTTxbxContentImpl.this.getMoveFromArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTTxbxContentImpl.this.getMoveFromArray(i);
                    CTTxbxContentImpl.this.setMoveFromArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTTxbxContentImpl.this.insertNewMoveFrom(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTTxbxContentImpl.this.getMoveFromArray(i);
                    CTTxbxContentImpl.this.removeMoveFrom(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfMoveFromArray();
                }
            }
            return new MoveFromList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveFromArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.MOVEFROM$50, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveFromArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTTxbxContentImpl.MOVEFROM$50, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.MOVEFROM$50);
        }
    }
    
    @Override
    public void setMoveFromArray(final CTRunTrackChange[] moveFromArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromArray, CTTxbxContentImpl.MOVEFROM$50);
    }
    
    @Override
    public void setMoveFromArray(final int i, final CTRunTrackChange moveFrom) {
        this.generatedSetterHelperImpl(moveFrom, CTTxbxContentImpl.MOVEFROM$50, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTTxbxContentImpl.MOVEFROM$50, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTTxbxContentImpl.MOVEFROM$50);
            return target;
        }
    }
    
    @Override
    public void removeMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.MOVEFROM$50, i);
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
                    return CTTxbxContentImpl.this.getMoveToArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTTxbxContentImpl.this.getMoveToArray(i);
                    CTTxbxContentImpl.this.setMoveToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTTxbxContentImpl.this.insertNewMoveTo(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTTxbxContentImpl.this.getMoveToArray(i);
                    CTTxbxContentImpl.this.removeMoveTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfMoveToArray();
                }
            }
            return new MoveToList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveToArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.MOVETO$52, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTTxbxContentImpl.MOVETO$52, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.MOVETO$52);
        }
    }
    
    @Override
    public void setMoveToArray(final CTRunTrackChange[] moveToArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToArray, CTTxbxContentImpl.MOVETO$52);
    }
    
    @Override
    public void setMoveToArray(final int i, final CTRunTrackChange moveTo) {
        this.generatedSetterHelperImpl(moveTo, CTTxbxContentImpl.MOVETO$52, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTTxbxContentImpl.MOVETO$52, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTTxbxContentImpl.MOVETO$52);
            return target;
        }
    }
    
    @Override
    public void removeMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.MOVETO$52, i);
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
                    return CTTxbxContentImpl.this.getOMathParaArray(i);
                }
                
                @Override
                public CTOMathPara set(final int i, final CTOMathPara o) {
                    final CTOMathPara old = CTTxbxContentImpl.this.getOMathParaArray(i);
                    CTTxbxContentImpl.this.setOMathParaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMathPara o) {
                    CTTxbxContentImpl.this.insertNewOMathPara(i).set(o);
                }
                
                @Override
                public CTOMathPara remove(final int i) {
                    final CTOMathPara old = CTTxbxContentImpl.this.getOMathParaArray(i);
                    CTTxbxContentImpl.this.removeOMathPara(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfOMathParaArray();
                }
            }
            return new OMathParaList();
        }
    }
    
    @Override
    public CTOMathPara[] getOMathParaArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.OMATHPARA$54, new CTOMathPara[0]);
    }
    
    @Override
    public CTOMathPara getOMathParaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().find_element_user(CTTxbxContentImpl.OMATHPARA$54, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.OMATHPARA$54);
        }
    }
    
    @Override
    public void setOMathParaArray(final CTOMathPara[] oMathParaArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathParaArray, CTTxbxContentImpl.OMATHPARA$54);
    }
    
    @Override
    public void setOMathParaArray(final int i, final CTOMathPara oMathPara) {
        this.generatedSetterHelperImpl(oMathPara, CTTxbxContentImpl.OMATHPARA$54, i, (short)2);
    }
    
    @Override
    public CTOMathPara insertNewOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().insert_element_user(CTTxbxContentImpl.OMATHPARA$54, i);
            return target;
        }
    }
    
    @Override
    public CTOMathPara addNewOMathPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().add_element_user(CTTxbxContentImpl.OMATHPARA$54);
            return target;
        }
    }
    
    @Override
    public void removeOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.OMATHPARA$54, i);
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
                    return CTTxbxContentImpl.this.getOMathArray(i);
                }
                
                @Override
                public CTOMath set(final int i, final CTOMath o) {
                    final CTOMath old = CTTxbxContentImpl.this.getOMathArray(i);
                    CTTxbxContentImpl.this.setOMathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMath o) {
                    CTTxbxContentImpl.this.insertNewOMath(i).set(o);
                }
                
                @Override
                public CTOMath remove(final int i) {
                    final CTOMath old = CTTxbxContentImpl.this.getOMathArray(i);
                    CTTxbxContentImpl.this.removeOMath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfOMathArray();
                }
            }
            return new OMathList();
        }
    }
    
    @Override
    public CTOMath[] getOMathArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.OMATH$56, new CTOMath[0]);
    }
    
    @Override
    public CTOMath getOMathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().find_element_user(CTTxbxContentImpl.OMATH$56, i);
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
            return this.get_store().count_elements(CTTxbxContentImpl.OMATH$56);
        }
    }
    
    @Override
    public void setOMathArray(final CTOMath[] oMathArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathArray, CTTxbxContentImpl.OMATH$56);
    }
    
    @Override
    public void setOMathArray(final int i, final CTOMath oMath) {
        this.generatedSetterHelperImpl(oMath, CTTxbxContentImpl.OMATH$56, i, (short)2);
    }
    
    @Override
    public CTOMath insertNewOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().insert_element_user(CTTxbxContentImpl.OMATH$56, i);
            return target;
        }
    }
    
    @Override
    public CTOMath addNewOMath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().add_element_user(CTTxbxContentImpl.OMATH$56);
            return target;
        }
    }
    
    @Override
    public void removeOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.OMATH$56, i);
        }
    }
    
    @Override
    public List<CTAltChunk> getAltChunkList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AltChunkList extends AbstractList<CTAltChunk>
            {
                @Override
                public CTAltChunk get(final int i) {
                    return CTTxbxContentImpl.this.getAltChunkArray(i);
                }
                
                @Override
                public CTAltChunk set(final int i, final CTAltChunk o) {
                    final CTAltChunk old = CTTxbxContentImpl.this.getAltChunkArray(i);
                    CTTxbxContentImpl.this.setAltChunkArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAltChunk o) {
                    CTTxbxContentImpl.this.insertNewAltChunk(i).set(o);
                }
                
                @Override
                public CTAltChunk remove(final int i) {
                    final CTAltChunk old = CTTxbxContentImpl.this.getAltChunkArray(i);
                    CTTxbxContentImpl.this.removeAltChunk(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTxbxContentImpl.this.sizeOfAltChunkArray();
                }
            }
            return new AltChunkList();
        }
    }
    
    @Override
    public CTAltChunk[] getAltChunkArray() {
        return this.getXmlObjectArray(CTTxbxContentImpl.ALTCHUNK$58, new CTAltChunk[0]);
    }
    
    @Override
    public CTAltChunk getAltChunkArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAltChunk target = null;
            target = (CTAltChunk)this.get_store().find_element_user(CTTxbxContentImpl.ALTCHUNK$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAltChunkArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTxbxContentImpl.ALTCHUNK$58);
        }
    }
    
    @Override
    public void setAltChunkArray(final CTAltChunk[] altChunkArray) {
        this.check_orphaned();
        this.arraySetterHelper(altChunkArray, CTTxbxContentImpl.ALTCHUNK$58);
    }
    
    @Override
    public void setAltChunkArray(final int i, final CTAltChunk altChunk) {
        this.generatedSetterHelperImpl(altChunk, CTTxbxContentImpl.ALTCHUNK$58, i, (short)2);
    }
    
    @Override
    public CTAltChunk insertNewAltChunk(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAltChunk target = null;
            target = (CTAltChunk)this.get_store().insert_element_user(CTTxbxContentImpl.ALTCHUNK$58, i);
            return target;
        }
    }
    
    @Override
    public CTAltChunk addNewAltChunk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAltChunk target = null;
            target = (CTAltChunk)this.get_store().add_element_user(CTTxbxContentImpl.ALTCHUNK$58);
            return target;
        }
    }
    
    @Override
    public void removeAltChunk(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxbxContentImpl.ALTCHUNK$58, i);
        }
    }
    
    static {
        CUSTOMXML$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXml");
        SDT$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdt");
        P$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "p");
        TBL$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tbl");
        PROOFERR$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "proofErr");
        PERMSTART$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "permStart");
        PERMEND$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "permEnd");
        BOOKMARKSTART$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookmarkStart");
        BOOKMARKEND$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookmarkEnd");
        MOVEFROMRANGESTART$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFromRangeStart");
        MOVEFROMRANGEEND$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFromRangeEnd");
        MOVETORANGESTART$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveToRangeStart");
        MOVETORANGEEND$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveToRangeEnd");
        COMMENTRANGESTART$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "commentRangeStart");
        COMMENTRANGEEND$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "commentRangeEnd");
        CUSTOMXMLINSRANGESTART$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlInsRangeStart");
        CUSTOMXMLINSRANGEEND$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlInsRangeEnd");
        CUSTOMXMLDELRANGESTART$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlDelRangeStart");
        CUSTOMXMLDELRANGEEND$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlDelRangeEnd");
        CUSTOMXMLMOVEFROMRANGESTART$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveFromRangeStart");
        CUSTOMXMLMOVEFROMRANGEEND$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveFromRangeEnd");
        CUSTOMXMLMOVETORANGESTART$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveToRangeStart");
        CUSTOMXMLMOVETORANGEEND$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveToRangeEnd");
        INS$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ins");
        DEL$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "del");
        MOVEFROM$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFrom");
        MOVETO$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveTo");
        OMATHPARA$54 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMathPara");
        OMATH$56 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMath");
        ALTCHUNK$58 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "altChunk");
    }
}
