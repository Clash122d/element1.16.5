// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.math.impl;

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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSmartTagRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHyperlink;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSimpleField;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCustomXmlRun;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTR;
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
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTAcc;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMath;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTOMathImpl extends XmlComplexContentImpl implements CTOMath
{
    private static final long serialVersionUID = 1L;
    private static final QName ACC$0;
    private static final QName BAR$2;
    private static final QName BOX$4;
    private static final QName BORDERBOX$6;
    private static final QName D$8;
    private static final QName EQARR$10;
    private static final QName F$12;
    private static final QName FUNC$14;
    private static final QName GROUPCHR$16;
    private static final QName LIMLOW$18;
    private static final QName LIMUPP$20;
    private static final QName M$22;
    private static final QName NARY$24;
    private static final QName PHANT$26;
    private static final QName RAD$28;
    private static final QName SPRE$30;
    private static final QName SSUB$32;
    private static final QName SSUBSUP$34;
    private static final QName SSUP$36;
    private static final QName R$38;
    private static final QName CUSTOMXML$40;
    private static final QName FLDSIMPLE$42;
    private static final QName HYPERLINK$44;
    private static final QName SMARTTAG$46;
    private static final QName SDT$48;
    private static final QName PROOFERR$50;
    private static final QName PERMSTART$52;
    private static final QName PERMEND$54;
    private static final QName BOOKMARKSTART$56;
    private static final QName BOOKMARKEND$58;
    private static final QName MOVEFROMRANGESTART$60;
    private static final QName MOVEFROMRANGEEND$62;
    private static final QName MOVETORANGESTART$64;
    private static final QName MOVETORANGEEND$66;
    private static final QName COMMENTRANGESTART$68;
    private static final QName COMMENTRANGEEND$70;
    private static final QName CUSTOMXMLINSRANGESTART$72;
    private static final QName CUSTOMXMLINSRANGEEND$74;
    private static final QName CUSTOMXMLDELRANGESTART$76;
    private static final QName CUSTOMXMLDELRANGEEND$78;
    private static final QName CUSTOMXMLMOVEFROMRANGESTART$80;
    private static final QName CUSTOMXMLMOVEFROMRANGEEND$82;
    private static final QName CUSTOMXMLMOVETORANGESTART$84;
    private static final QName CUSTOMXMLMOVETORANGEEND$86;
    private static final QName INS$88;
    private static final QName DEL$90;
    private static final QName MOVEFROM$92;
    private static final QName MOVETO$94;
    private static final QName OMATHPARA$96;
    private static final QName OMATH$98;
    
    public CTOMathImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTAcc> getAccList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AccList extends AbstractList<CTAcc>
            {
                @Override
                public CTAcc get(final int i) {
                    return CTOMathImpl.this.getAccArray(i);
                }
                
                @Override
                public CTAcc set(final int i, final CTAcc o) {
                    final CTAcc old = CTOMathImpl.this.getAccArray(i);
                    CTOMathImpl.this.setAccArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAcc o) {
                    CTOMathImpl.this.insertNewAcc(i).set((XmlObject)o);
                }
                
                @Override
                public CTAcc remove(final int i) {
                    final CTAcc old = CTOMathImpl.this.getAccArray(i);
                    CTOMathImpl.this.removeAcc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfAccArray();
                }
            }
            return new AccList();
        }
    }
    
    @Override
    public CTAcc[] getAccArray() {
        return this.getXmlObjectArray(CTOMathImpl.ACC$0, new CTAcc[0]);
    }
    
    @Override
    public CTAcc getAccArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAcc target = null;
            target = (CTAcc)this.get_store().find_element_user(CTOMathImpl.ACC$0, i);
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
            return this.get_store().count_elements(CTOMathImpl.ACC$0);
        }
    }
    
    @Override
    public void setAccArray(final CTAcc[] accArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])accArray, CTOMathImpl.ACC$0);
    }
    
    @Override
    public void setAccArray(final int i, final CTAcc acc) {
        this.generatedSetterHelperImpl((XmlObject)acc, CTOMathImpl.ACC$0, i, (short)2);
    }
    
    @Override
    public CTAcc insertNewAcc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAcc target = null;
            target = (CTAcc)this.get_store().insert_element_user(CTOMathImpl.ACC$0, i);
            return target;
        }
    }
    
    @Override
    public CTAcc addNewAcc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAcc target = null;
            target = (CTAcc)this.get_store().add_element_user(CTOMathImpl.ACC$0);
            return target;
        }
    }
    
    @Override
    public void removeAcc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.ACC$0, i);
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
                    return CTOMathImpl.this.getBarArray(i);
                }
                
                @Override
                public CTBar set(final int i, final CTBar o) {
                    final CTBar old = CTOMathImpl.this.getBarArray(i);
                    CTOMathImpl.this.setBarArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBar o) {
                    CTOMathImpl.this.insertNewBar(i).set((XmlObject)o);
                }
                
                @Override
                public CTBar remove(final int i) {
                    final CTBar old = CTOMathImpl.this.getBarArray(i);
                    CTOMathImpl.this.removeBar(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfBarArray();
                }
            }
            return new BarList();
        }
    }
    
    @Override
    public CTBar[] getBarArray() {
        return this.getXmlObjectArray(CTOMathImpl.BAR$2, new CTBar[0]);
    }
    
    @Override
    public CTBar getBarArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBar target = null;
            target = (CTBar)this.get_store().find_element_user(CTOMathImpl.BAR$2, i);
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
            return this.get_store().count_elements(CTOMathImpl.BAR$2);
        }
    }
    
    @Override
    public void setBarArray(final CTBar[] barArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])barArray, CTOMathImpl.BAR$2);
    }
    
    @Override
    public void setBarArray(final int i, final CTBar bar) {
        this.generatedSetterHelperImpl((XmlObject)bar, CTOMathImpl.BAR$2, i, (short)2);
    }
    
    @Override
    public CTBar insertNewBar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBar target = null;
            target = (CTBar)this.get_store().insert_element_user(CTOMathImpl.BAR$2, i);
            return target;
        }
    }
    
    @Override
    public CTBar addNewBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBar target = null;
            target = (CTBar)this.get_store().add_element_user(CTOMathImpl.BAR$2);
            return target;
        }
    }
    
    @Override
    public void removeBar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.BAR$2, i);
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
                    return CTOMathImpl.this.getBoxArray(i);
                }
                
                @Override
                public CTBox set(final int i, final CTBox o) {
                    final CTBox old = CTOMathImpl.this.getBoxArray(i);
                    CTOMathImpl.this.setBoxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBox o) {
                    CTOMathImpl.this.insertNewBox(i).set((XmlObject)o);
                }
                
                @Override
                public CTBox remove(final int i) {
                    final CTBox old = CTOMathImpl.this.getBoxArray(i);
                    CTOMathImpl.this.removeBox(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfBoxArray();
                }
            }
            return new BoxList();
        }
    }
    
    @Override
    public CTBox[] getBoxArray() {
        return this.getXmlObjectArray(CTOMathImpl.BOX$4, new CTBox[0]);
    }
    
    @Override
    public CTBox getBoxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBox target = null;
            target = (CTBox)this.get_store().find_element_user(CTOMathImpl.BOX$4, i);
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
            return this.get_store().count_elements(CTOMathImpl.BOX$4);
        }
    }
    
    @Override
    public void setBoxArray(final CTBox[] boxArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])boxArray, CTOMathImpl.BOX$4);
    }
    
    @Override
    public void setBoxArray(final int i, final CTBox box) {
        this.generatedSetterHelperImpl((XmlObject)box, CTOMathImpl.BOX$4, i, (short)2);
    }
    
    @Override
    public CTBox insertNewBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBox target = null;
            target = (CTBox)this.get_store().insert_element_user(CTOMathImpl.BOX$4, i);
            return target;
        }
    }
    
    @Override
    public CTBox addNewBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBox target = null;
            target = (CTBox)this.get_store().add_element_user(CTOMathImpl.BOX$4);
            return target;
        }
    }
    
    @Override
    public void removeBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.BOX$4, i);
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
                    return CTOMathImpl.this.getBorderBoxArray(i);
                }
                
                @Override
                public CTBorderBox set(final int i, final CTBorderBox o) {
                    final CTBorderBox old = CTOMathImpl.this.getBorderBoxArray(i);
                    CTOMathImpl.this.setBorderBoxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorderBox o) {
                    CTOMathImpl.this.insertNewBorderBox(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorderBox remove(final int i) {
                    final CTBorderBox old = CTOMathImpl.this.getBorderBoxArray(i);
                    CTOMathImpl.this.removeBorderBox(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfBorderBoxArray();
                }
            }
            return new BorderBoxList();
        }
    }
    
    @Override
    public CTBorderBox[] getBorderBoxArray() {
        return this.getXmlObjectArray(CTOMathImpl.BORDERBOX$6, new CTBorderBox[0]);
    }
    
    @Override
    public CTBorderBox getBorderBoxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderBox target = null;
            target = (CTBorderBox)this.get_store().find_element_user(CTOMathImpl.BORDERBOX$6, i);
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
            return this.get_store().count_elements(CTOMathImpl.BORDERBOX$6);
        }
    }
    
    @Override
    public void setBorderBoxArray(final CTBorderBox[] borderBoxArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderBoxArray, CTOMathImpl.BORDERBOX$6);
    }
    
    @Override
    public void setBorderBoxArray(final int i, final CTBorderBox borderBox) {
        this.generatedSetterHelperImpl((XmlObject)borderBox, CTOMathImpl.BORDERBOX$6, i, (short)2);
    }
    
    @Override
    public CTBorderBox insertNewBorderBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderBox target = null;
            target = (CTBorderBox)this.get_store().insert_element_user(CTOMathImpl.BORDERBOX$6, i);
            return target;
        }
    }
    
    @Override
    public CTBorderBox addNewBorderBox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderBox target = null;
            target = (CTBorderBox)this.get_store().add_element_user(CTOMathImpl.BORDERBOX$6);
            return target;
        }
    }
    
    @Override
    public void removeBorderBox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.BORDERBOX$6, i);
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
                    return CTOMathImpl.this.getDArray(i);
                }
                
                @Override
                public CTD set(final int i, final CTD o) {
                    final CTD old = CTOMathImpl.this.getDArray(i);
                    CTOMathImpl.this.setDArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTD o) {
                    CTOMathImpl.this.insertNewD(i).set((XmlObject)o);
                }
                
                @Override
                public CTD remove(final int i) {
                    final CTD old = CTOMathImpl.this.getDArray(i);
                    CTOMathImpl.this.removeD(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfDArray();
                }
            }
            return new DList();
        }
    }
    
    @Override
    public CTD[] getDArray() {
        return this.getXmlObjectArray(CTOMathImpl.D$8, new CTD[0]);
    }
    
    @Override
    public CTD getDArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTD target = null;
            target = (CTD)this.get_store().find_element_user(CTOMathImpl.D$8, i);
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
            return this.get_store().count_elements(CTOMathImpl.D$8);
        }
    }
    
    @Override
    public void setDArray(final CTD[] dArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])dArray, CTOMathImpl.D$8);
    }
    
    @Override
    public void setDArray(final int i, final CTD d) {
        this.generatedSetterHelperImpl((XmlObject)d, CTOMathImpl.D$8, i, (short)2);
    }
    
    @Override
    public CTD insertNewD(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTD target = null;
            target = (CTD)this.get_store().insert_element_user(CTOMathImpl.D$8, i);
            return target;
        }
    }
    
    @Override
    public CTD addNewD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTD target = null;
            target = (CTD)this.get_store().add_element_user(CTOMathImpl.D$8);
            return target;
        }
    }
    
    @Override
    public void removeD(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.D$8, i);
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
                    return CTOMathImpl.this.getEqArrArray(i);
                }
                
                @Override
                public CTEqArr set(final int i, final CTEqArr o) {
                    final CTEqArr old = CTOMathImpl.this.getEqArrArray(i);
                    CTOMathImpl.this.setEqArrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEqArr o) {
                    CTOMathImpl.this.insertNewEqArr(i).set((XmlObject)o);
                }
                
                @Override
                public CTEqArr remove(final int i) {
                    final CTEqArr old = CTOMathImpl.this.getEqArrArray(i);
                    CTOMathImpl.this.removeEqArr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfEqArrArray();
                }
            }
            return new EqArrList();
        }
    }
    
    @Override
    public CTEqArr[] getEqArrArray() {
        return this.getXmlObjectArray(CTOMathImpl.EQARR$10, new CTEqArr[0]);
    }
    
    @Override
    public CTEqArr getEqArrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEqArr target = null;
            target = (CTEqArr)this.get_store().find_element_user(CTOMathImpl.EQARR$10, i);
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
            return this.get_store().count_elements(CTOMathImpl.EQARR$10);
        }
    }
    
    @Override
    public void setEqArrArray(final CTEqArr[] eqArrArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])eqArrArray, CTOMathImpl.EQARR$10);
    }
    
    @Override
    public void setEqArrArray(final int i, final CTEqArr eqArr) {
        this.generatedSetterHelperImpl((XmlObject)eqArr, CTOMathImpl.EQARR$10, i, (short)2);
    }
    
    @Override
    public CTEqArr insertNewEqArr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEqArr target = null;
            target = (CTEqArr)this.get_store().insert_element_user(CTOMathImpl.EQARR$10, i);
            return target;
        }
    }
    
    @Override
    public CTEqArr addNewEqArr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEqArr target = null;
            target = (CTEqArr)this.get_store().add_element_user(CTOMathImpl.EQARR$10);
            return target;
        }
    }
    
    @Override
    public void removeEqArr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.EQARR$10, i);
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
                    return CTOMathImpl.this.getFArray(i);
                }
                
                @Override
                public CTF set(final int i, final CTF o) {
                    final CTF old = CTOMathImpl.this.getFArray(i);
                    CTOMathImpl.this.setFArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTF o) {
                    CTOMathImpl.this.insertNewF(i).set((XmlObject)o);
                }
                
                @Override
                public CTF remove(final int i) {
                    final CTF old = CTOMathImpl.this.getFArray(i);
                    CTOMathImpl.this.removeF(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfFArray();
                }
            }
            return new FList();
        }
    }
    
    @Override
    public CTF[] getFArray() {
        return this.getXmlObjectArray(CTOMathImpl.F$12, new CTF[0]);
    }
    
    @Override
    public CTF getFArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTF target = null;
            target = (CTF)this.get_store().find_element_user(CTOMathImpl.F$12, i);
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
            return this.get_store().count_elements(CTOMathImpl.F$12);
        }
    }
    
    @Override
    public void setFArray(final CTF[] fArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])fArray, CTOMathImpl.F$12);
    }
    
    @Override
    public void setFArray(final int i, final CTF f) {
        this.generatedSetterHelperImpl((XmlObject)f, CTOMathImpl.F$12, i, (short)2);
    }
    
    @Override
    public CTF insertNewF(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTF target = null;
            target = (CTF)this.get_store().insert_element_user(CTOMathImpl.F$12, i);
            return target;
        }
    }
    
    @Override
    public CTF addNewF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTF target = null;
            target = (CTF)this.get_store().add_element_user(CTOMathImpl.F$12);
            return target;
        }
    }
    
    @Override
    public void removeF(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.F$12, i);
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
                    return CTOMathImpl.this.getFuncArray(i);
                }
                
                @Override
                public CTFunc set(final int i, final CTFunc o) {
                    final CTFunc old = CTOMathImpl.this.getFuncArray(i);
                    CTOMathImpl.this.setFuncArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFunc o) {
                    CTOMathImpl.this.insertNewFunc(i).set((XmlObject)o);
                }
                
                @Override
                public CTFunc remove(final int i) {
                    final CTFunc old = CTOMathImpl.this.getFuncArray(i);
                    CTOMathImpl.this.removeFunc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfFuncArray();
                }
            }
            return new FuncList();
        }
    }
    
    @Override
    public CTFunc[] getFuncArray() {
        return this.getXmlObjectArray(CTOMathImpl.FUNC$14, new CTFunc[0]);
    }
    
    @Override
    public CTFunc getFuncArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFunc target = null;
            target = (CTFunc)this.get_store().find_element_user(CTOMathImpl.FUNC$14, i);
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
            return this.get_store().count_elements(CTOMathImpl.FUNC$14);
        }
    }
    
    @Override
    public void setFuncArray(final CTFunc[] funcArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])funcArray, CTOMathImpl.FUNC$14);
    }
    
    @Override
    public void setFuncArray(final int i, final CTFunc func) {
        this.generatedSetterHelperImpl((XmlObject)func, CTOMathImpl.FUNC$14, i, (short)2);
    }
    
    @Override
    public CTFunc insertNewFunc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFunc target = null;
            target = (CTFunc)this.get_store().insert_element_user(CTOMathImpl.FUNC$14, i);
            return target;
        }
    }
    
    @Override
    public CTFunc addNewFunc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFunc target = null;
            target = (CTFunc)this.get_store().add_element_user(CTOMathImpl.FUNC$14);
            return target;
        }
    }
    
    @Override
    public void removeFunc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.FUNC$14, i);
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
                    return CTOMathImpl.this.getGroupChrArray(i);
                }
                
                @Override
                public CTGroupChr set(final int i, final CTGroupChr o) {
                    final CTGroupChr old = CTOMathImpl.this.getGroupChrArray(i);
                    CTOMathImpl.this.setGroupChrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGroupChr o) {
                    CTOMathImpl.this.insertNewGroupChr(i).set((XmlObject)o);
                }
                
                @Override
                public CTGroupChr remove(final int i) {
                    final CTGroupChr old = CTOMathImpl.this.getGroupChrArray(i);
                    CTOMathImpl.this.removeGroupChr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfGroupChrArray();
                }
            }
            return new GroupChrList();
        }
    }
    
    @Override
    public CTGroupChr[] getGroupChrArray() {
        return this.getXmlObjectArray(CTOMathImpl.GROUPCHR$16, new CTGroupChr[0]);
    }
    
    @Override
    public CTGroupChr getGroupChrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupChr target = null;
            target = (CTGroupChr)this.get_store().find_element_user(CTOMathImpl.GROUPCHR$16, i);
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
            return this.get_store().count_elements(CTOMathImpl.GROUPCHR$16);
        }
    }
    
    @Override
    public void setGroupChrArray(final CTGroupChr[] groupChrArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])groupChrArray, CTOMathImpl.GROUPCHR$16);
    }
    
    @Override
    public void setGroupChrArray(final int i, final CTGroupChr groupChr) {
        this.generatedSetterHelperImpl((XmlObject)groupChr, CTOMathImpl.GROUPCHR$16, i, (short)2);
    }
    
    @Override
    public CTGroupChr insertNewGroupChr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupChr target = null;
            target = (CTGroupChr)this.get_store().insert_element_user(CTOMathImpl.GROUPCHR$16, i);
            return target;
        }
    }
    
    @Override
    public CTGroupChr addNewGroupChr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupChr target = null;
            target = (CTGroupChr)this.get_store().add_element_user(CTOMathImpl.GROUPCHR$16);
            return target;
        }
    }
    
    @Override
    public void removeGroupChr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.GROUPCHR$16, i);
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
                    return CTOMathImpl.this.getLimLowArray(i);
                }
                
                @Override
                public CTLimLow set(final int i, final CTLimLow o) {
                    final CTLimLow old = CTOMathImpl.this.getLimLowArray(i);
                    CTOMathImpl.this.setLimLowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLimLow o) {
                    CTOMathImpl.this.insertNewLimLow(i).set((XmlObject)o);
                }
                
                @Override
                public CTLimLow remove(final int i) {
                    final CTLimLow old = CTOMathImpl.this.getLimLowArray(i);
                    CTOMathImpl.this.removeLimLow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfLimLowArray();
                }
            }
            return new LimLowList();
        }
    }
    
    @Override
    public CTLimLow[] getLimLowArray() {
        return this.getXmlObjectArray(CTOMathImpl.LIMLOW$18, new CTLimLow[0]);
    }
    
    @Override
    public CTLimLow getLimLowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimLow target = null;
            target = (CTLimLow)this.get_store().find_element_user(CTOMathImpl.LIMLOW$18, i);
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
            return this.get_store().count_elements(CTOMathImpl.LIMLOW$18);
        }
    }
    
    @Override
    public void setLimLowArray(final CTLimLow[] limLowArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])limLowArray, CTOMathImpl.LIMLOW$18);
    }
    
    @Override
    public void setLimLowArray(final int i, final CTLimLow limLow) {
        this.generatedSetterHelperImpl((XmlObject)limLow, CTOMathImpl.LIMLOW$18, i, (short)2);
    }
    
    @Override
    public CTLimLow insertNewLimLow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimLow target = null;
            target = (CTLimLow)this.get_store().insert_element_user(CTOMathImpl.LIMLOW$18, i);
            return target;
        }
    }
    
    @Override
    public CTLimLow addNewLimLow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimLow target = null;
            target = (CTLimLow)this.get_store().add_element_user(CTOMathImpl.LIMLOW$18);
            return target;
        }
    }
    
    @Override
    public void removeLimLow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.LIMLOW$18, i);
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
                    return CTOMathImpl.this.getLimUppArray(i);
                }
                
                @Override
                public CTLimUpp set(final int i, final CTLimUpp o) {
                    final CTLimUpp old = CTOMathImpl.this.getLimUppArray(i);
                    CTOMathImpl.this.setLimUppArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLimUpp o) {
                    CTOMathImpl.this.insertNewLimUpp(i).set((XmlObject)o);
                }
                
                @Override
                public CTLimUpp remove(final int i) {
                    final CTLimUpp old = CTOMathImpl.this.getLimUppArray(i);
                    CTOMathImpl.this.removeLimUpp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfLimUppArray();
                }
            }
            return new LimUppList();
        }
    }
    
    @Override
    public CTLimUpp[] getLimUppArray() {
        return this.getXmlObjectArray(CTOMathImpl.LIMUPP$20, new CTLimUpp[0]);
    }
    
    @Override
    public CTLimUpp getLimUppArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimUpp target = null;
            target = (CTLimUpp)this.get_store().find_element_user(CTOMathImpl.LIMUPP$20, i);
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
            return this.get_store().count_elements(CTOMathImpl.LIMUPP$20);
        }
    }
    
    @Override
    public void setLimUppArray(final CTLimUpp[] limUppArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])limUppArray, CTOMathImpl.LIMUPP$20);
    }
    
    @Override
    public void setLimUppArray(final int i, final CTLimUpp limUpp) {
        this.generatedSetterHelperImpl((XmlObject)limUpp, CTOMathImpl.LIMUPP$20, i, (short)2);
    }
    
    @Override
    public CTLimUpp insertNewLimUpp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimUpp target = null;
            target = (CTLimUpp)this.get_store().insert_element_user(CTOMathImpl.LIMUPP$20, i);
            return target;
        }
    }
    
    @Override
    public CTLimUpp addNewLimUpp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLimUpp target = null;
            target = (CTLimUpp)this.get_store().add_element_user(CTOMathImpl.LIMUPP$20);
            return target;
        }
    }
    
    @Override
    public void removeLimUpp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.LIMUPP$20, i);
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
                    return CTOMathImpl.this.getMArray(i);
                }
                
                @Override
                public CTM set(final int i, final CTM o) {
                    final CTM old = CTOMathImpl.this.getMArray(i);
                    CTOMathImpl.this.setMArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTM o) {
                    CTOMathImpl.this.insertNewM(i).set((XmlObject)o);
                }
                
                @Override
                public CTM remove(final int i) {
                    final CTM old = CTOMathImpl.this.getMArray(i);
                    CTOMathImpl.this.removeM(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfMArray();
                }
            }
            return new MList();
        }
    }
    
    @Override
    public CTM[] getMArray() {
        return this.getXmlObjectArray(CTOMathImpl.M$22, new CTM[0]);
    }
    
    @Override
    public CTM getMArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTM target = null;
            target = (CTM)this.get_store().find_element_user(CTOMathImpl.M$22, i);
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
            return this.get_store().count_elements(CTOMathImpl.M$22);
        }
    }
    
    @Override
    public void setMArray(final CTM[] mArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])mArray, CTOMathImpl.M$22);
    }
    
    @Override
    public void setMArray(final int i, final CTM m) {
        this.generatedSetterHelperImpl((XmlObject)m, CTOMathImpl.M$22, i, (short)2);
    }
    
    @Override
    public CTM insertNewM(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTM target = null;
            target = (CTM)this.get_store().insert_element_user(CTOMathImpl.M$22, i);
            return target;
        }
    }
    
    @Override
    public CTM addNewM() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTM target = null;
            target = (CTM)this.get_store().add_element_user(CTOMathImpl.M$22);
            return target;
        }
    }
    
    @Override
    public void removeM(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.M$22, i);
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
                    return CTOMathImpl.this.getNaryArray(i);
                }
                
                @Override
                public CTNary set(final int i, final CTNary o) {
                    final CTNary old = CTOMathImpl.this.getNaryArray(i);
                    CTOMathImpl.this.setNaryArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTNary o) {
                    CTOMathImpl.this.insertNewNary(i).set((XmlObject)o);
                }
                
                @Override
                public CTNary remove(final int i) {
                    final CTNary old = CTOMathImpl.this.getNaryArray(i);
                    CTOMathImpl.this.removeNary(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfNaryArray();
                }
            }
            return new NaryList();
        }
    }
    
    @Override
    public CTNary[] getNaryArray() {
        return this.getXmlObjectArray(CTOMathImpl.NARY$24, new CTNary[0]);
    }
    
    @Override
    public CTNary getNaryArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNary target = null;
            target = (CTNary)this.get_store().find_element_user(CTOMathImpl.NARY$24, i);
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
            return this.get_store().count_elements(CTOMathImpl.NARY$24);
        }
    }
    
    @Override
    public void setNaryArray(final CTNary[] naryArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])naryArray, CTOMathImpl.NARY$24);
    }
    
    @Override
    public void setNaryArray(final int i, final CTNary nary) {
        this.generatedSetterHelperImpl((XmlObject)nary, CTOMathImpl.NARY$24, i, (short)2);
    }
    
    @Override
    public CTNary insertNewNary(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNary target = null;
            target = (CTNary)this.get_store().insert_element_user(CTOMathImpl.NARY$24, i);
            return target;
        }
    }
    
    @Override
    public CTNary addNewNary() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNary target = null;
            target = (CTNary)this.get_store().add_element_user(CTOMathImpl.NARY$24);
            return target;
        }
    }
    
    @Override
    public void removeNary(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.NARY$24, i);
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
                    return CTOMathImpl.this.getPhantArray(i);
                }
                
                @Override
                public CTPhant set(final int i, final CTPhant o) {
                    final CTPhant old = CTOMathImpl.this.getPhantArray(i);
                    CTOMathImpl.this.setPhantArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPhant o) {
                    CTOMathImpl.this.insertNewPhant(i).set((XmlObject)o);
                }
                
                @Override
                public CTPhant remove(final int i) {
                    final CTPhant old = CTOMathImpl.this.getPhantArray(i);
                    CTOMathImpl.this.removePhant(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfPhantArray();
                }
            }
            return new PhantList();
        }
    }
    
    @Override
    public CTPhant[] getPhantArray() {
        return this.getXmlObjectArray(CTOMathImpl.PHANT$26, new CTPhant[0]);
    }
    
    @Override
    public CTPhant getPhantArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhant target = null;
            target = (CTPhant)this.get_store().find_element_user(CTOMathImpl.PHANT$26, i);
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
            return this.get_store().count_elements(CTOMathImpl.PHANT$26);
        }
    }
    
    @Override
    public void setPhantArray(final CTPhant[] phantArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])phantArray, CTOMathImpl.PHANT$26);
    }
    
    @Override
    public void setPhantArray(final int i, final CTPhant phant) {
        this.generatedSetterHelperImpl((XmlObject)phant, CTOMathImpl.PHANT$26, i, (short)2);
    }
    
    @Override
    public CTPhant insertNewPhant(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhant target = null;
            target = (CTPhant)this.get_store().insert_element_user(CTOMathImpl.PHANT$26, i);
            return target;
        }
    }
    
    @Override
    public CTPhant addNewPhant() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhant target = null;
            target = (CTPhant)this.get_store().add_element_user(CTOMathImpl.PHANT$26);
            return target;
        }
    }
    
    @Override
    public void removePhant(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.PHANT$26, i);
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
                    return CTOMathImpl.this.getRadArray(i);
                }
                
                @Override
                public CTRad set(final int i, final CTRad o) {
                    final CTRad old = CTOMathImpl.this.getRadArray(i);
                    CTOMathImpl.this.setRadArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRad o) {
                    CTOMathImpl.this.insertNewRad(i).set((XmlObject)o);
                }
                
                @Override
                public CTRad remove(final int i) {
                    final CTRad old = CTOMathImpl.this.getRadArray(i);
                    CTOMathImpl.this.removeRad(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfRadArray();
                }
            }
            return new RadList();
        }
    }
    
    @Override
    public CTRad[] getRadArray() {
        return this.getXmlObjectArray(CTOMathImpl.RAD$28, new CTRad[0]);
    }
    
    @Override
    public CTRad getRadArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRad target = null;
            target = (CTRad)this.get_store().find_element_user(CTOMathImpl.RAD$28, i);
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
            return this.get_store().count_elements(CTOMathImpl.RAD$28);
        }
    }
    
    @Override
    public void setRadArray(final CTRad[] radArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])radArray, CTOMathImpl.RAD$28);
    }
    
    @Override
    public void setRadArray(final int i, final CTRad rad) {
        this.generatedSetterHelperImpl((XmlObject)rad, CTOMathImpl.RAD$28, i, (short)2);
    }
    
    @Override
    public CTRad insertNewRad(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRad target = null;
            target = (CTRad)this.get_store().insert_element_user(CTOMathImpl.RAD$28, i);
            return target;
        }
    }
    
    @Override
    public CTRad addNewRad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRad target = null;
            target = (CTRad)this.get_store().add_element_user(CTOMathImpl.RAD$28);
            return target;
        }
    }
    
    @Override
    public void removeRad(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.RAD$28, i);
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
                    return CTOMathImpl.this.getSPreArray(i);
                }
                
                @Override
                public CTSPre set(final int i, final CTSPre o) {
                    final CTSPre old = CTOMathImpl.this.getSPreArray(i);
                    CTOMathImpl.this.setSPreArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSPre o) {
                    CTOMathImpl.this.insertNewSPre(i).set((XmlObject)o);
                }
                
                @Override
                public CTSPre remove(final int i) {
                    final CTSPre old = CTOMathImpl.this.getSPreArray(i);
                    CTOMathImpl.this.removeSPre(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfSPreArray();
                }
            }
            return new SPreList();
        }
    }
    
    @Override
    public CTSPre[] getSPreArray() {
        return this.getXmlObjectArray(CTOMathImpl.SPRE$30, new CTSPre[0]);
    }
    
    @Override
    public CTSPre getSPreArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSPre target = null;
            target = (CTSPre)this.get_store().find_element_user(CTOMathImpl.SPRE$30, i);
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
            return this.get_store().count_elements(CTOMathImpl.SPRE$30);
        }
    }
    
    @Override
    public void setSPreArray(final CTSPre[] sPreArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])sPreArray, CTOMathImpl.SPRE$30);
    }
    
    @Override
    public void setSPreArray(final int i, final CTSPre sPre) {
        this.generatedSetterHelperImpl((XmlObject)sPre, CTOMathImpl.SPRE$30, i, (short)2);
    }
    
    @Override
    public CTSPre insertNewSPre(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSPre target = null;
            target = (CTSPre)this.get_store().insert_element_user(CTOMathImpl.SPRE$30, i);
            return target;
        }
    }
    
    @Override
    public CTSPre addNewSPre() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSPre target = null;
            target = (CTSPre)this.get_store().add_element_user(CTOMathImpl.SPRE$30);
            return target;
        }
    }
    
    @Override
    public void removeSPre(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.SPRE$30, i);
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
                    return CTOMathImpl.this.getSSubArray(i);
                }
                
                @Override
                public CTSSub set(final int i, final CTSSub o) {
                    final CTSSub old = CTOMathImpl.this.getSSubArray(i);
                    CTOMathImpl.this.setSSubArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSSub o) {
                    CTOMathImpl.this.insertNewSSub(i).set((XmlObject)o);
                }
                
                @Override
                public CTSSub remove(final int i) {
                    final CTSSub old = CTOMathImpl.this.getSSubArray(i);
                    CTOMathImpl.this.removeSSub(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfSSubArray();
                }
            }
            return new SSubList();
        }
    }
    
    @Override
    public CTSSub[] getSSubArray() {
        return this.getXmlObjectArray(CTOMathImpl.SSUB$32, new CTSSub[0]);
    }
    
    @Override
    public CTSSub getSSubArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSub target = null;
            target = (CTSSub)this.get_store().find_element_user(CTOMathImpl.SSUB$32, i);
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
            return this.get_store().count_elements(CTOMathImpl.SSUB$32);
        }
    }
    
    @Override
    public void setSSubArray(final CTSSub[] sSubArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])sSubArray, CTOMathImpl.SSUB$32);
    }
    
    @Override
    public void setSSubArray(final int i, final CTSSub sSub) {
        this.generatedSetterHelperImpl((XmlObject)sSub, CTOMathImpl.SSUB$32, i, (short)2);
    }
    
    @Override
    public CTSSub insertNewSSub(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSub target = null;
            target = (CTSSub)this.get_store().insert_element_user(CTOMathImpl.SSUB$32, i);
            return target;
        }
    }
    
    @Override
    public CTSSub addNewSSub() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSub target = null;
            target = (CTSSub)this.get_store().add_element_user(CTOMathImpl.SSUB$32);
            return target;
        }
    }
    
    @Override
    public void removeSSub(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.SSUB$32, i);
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
                    return CTOMathImpl.this.getSSubSupArray(i);
                }
                
                @Override
                public CTSSubSup set(final int i, final CTSSubSup o) {
                    final CTSSubSup old = CTOMathImpl.this.getSSubSupArray(i);
                    CTOMathImpl.this.setSSubSupArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSSubSup o) {
                    CTOMathImpl.this.insertNewSSubSup(i).set((XmlObject)o);
                }
                
                @Override
                public CTSSubSup remove(final int i) {
                    final CTSSubSup old = CTOMathImpl.this.getSSubSupArray(i);
                    CTOMathImpl.this.removeSSubSup(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfSSubSupArray();
                }
            }
            return new SSubSupList();
        }
    }
    
    @Override
    public CTSSubSup[] getSSubSupArray() {
        return this.getXmlObjectArray(CTOMathImpl.SSUBSUP$34, new CTSSubSup[0]);
    }
    
    @Override
    public CTSSubSup getSSubSupArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSubSup target = null;
            target = (CTSSubSup)this.get_store().find_element_user(CTOMathImpl.SSUBSUP$34, i);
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
            return this.get_store().count_elements(CTOMathImpl.SSUBSUP$34);
        }
    }
    
    @Override
    public void setSSubSupArray(final CTSSubSup[] sSubSupArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])sSubSupArray, CTOMathImpl.SSUBSUP$34);
    }
    
    @Override
    public void setSSubSupArray(final int i, final CTSSubSup sSubSup) {
        this.generatedSetterHelperImpl((XmlObject)sSubSup, CTOMathImpl.SSUBSUP$34, i, (short)2);
    }
    
    @Override
    public CTSSubSup insertNewSSubSup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSubSup target = null;
            target = (CTSSubSup)this.get_store().insert_element_user(CTOMathImpl.SSUBSUP$34, i);
            return target;
        }
    }
    
    @Override
    public CTSSubSup addNewSSubSup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSubSup target = null;
            target = (CTSSubSup)this.get_store().add_element_user(CTOMathImpl.SSUBSUP$34);
            return target;
        }
    }
    
    @Override
    public void removeSSubSup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.SSUBSUP$34, i);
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
                    return CTOMathImpl.this.getSSupArray(i);
                }
                
                @Override
                public CTSSup set(final int i, final CTSSup o) {
                    final CTSSup old = CTOMathImpl.this.getSSupArray(i);
                    CTOMathImpl.this.setSSupArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSSup o) {
                    CTOMathImpl.this.insertNewSSup(i).set((XmlObject)o);
                }
                
                @Override
                public CTSSup remove(final int i) {
                    final CTSSup old = CTOMathImpl.this.getSSupArray(i);
                    CTOMathImpl.this.removeSSup(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfSSupArray();
                }
            }
            return new SSupList();
        }
    }
    
    @Override
    public CTSSup[] getSSupArray() {
        return this.getXmlObjectArray(CTOMathImpl.SSUP$36, new CTSSup[0]);
    }
    
    @Override
    public CTSSup getSSupArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSup target = null;
            target = (CTSSup)this.get_store().find_element_user(CTOMathImpl.SSUP$36, i);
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
            return this.get_store().count_elements(CTOMathImpl.SSUP$36);
        }
    }
    
    @Override
    public void setSSupArray(final CTSSup[] sSupArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])sSupArray, CTOMathImpl.SSUP$36);
    }
    
    @Override
    public void setSSupArray(final int i, final CTSSup sSup) {
        this.generatedSetterHelperImpl((XmlObject)sSup, CTOMathImpl.SSUP$36, i, (short)2);
    }
    
    @Override
    public CTSSup insertNewSSup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSup target = null;
            target = (CTSSup)this.get_store().insert_element_user(CTOMathImpl.SSUP$36, i);
            return target;
        }
    }
    
    @Override
    public CTSSup addNewSSup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSSup target = null;
            target = (CTSSup)this.get_store().add_element_user(CTOMathImpl.SSUP$36);
            return target;
        }
    }
    
    @Override
    public void removeSSup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.SSUP$36, i);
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
                    return CTOMathImpl.this.getRArray(i);
                }
                
                @Override
                public CTR set(final int i, final CTR o) {
                    final CTR old = CTOMathImpl.this.getRArray(i);
                    CTOMathImpl.this.setRArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTR o) {
                    CTOMathImpl.this.insertNewR(i).set((XmlObject)o);
                }
                
                @Override
                public CTR remove(final int i) {
                    final CTR old = CTOMathImpl.this.getRArray(i);
                    CTOMathImpl.this.removeR(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfRArray();
                }
            }
            return new RList();
        }
    }
    
    @Override
    public CTR[] getRArray() {
        return this.getXmlObjectArray(CTOMathImpl.R$38, new CTR[0]);
    }
    
    @Override
    public CTR getRArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().find_element_user(CTOMathImpl.R$38, i);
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
            return this.get_store().count_elements(CTOMathImpl.R$38);
        }
    }
    
    @Override
    public void setRArray(final CTR[] rArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])rArray, CTOMathImpl.R$38);
    }
    
    @Override
    public void setRArray(final int i, final CTR r) {
        this.generatedSetterHelperImpl((XmlObject)r, CTOMathImpl.R$38, i, (short)2);
    }
    
    @Override
    public CTR insertNewR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().insert_element_user(CTOMathImpl.R$38, i);
            return target;
        }
    }
    
    @Override
    public CTR addNewR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTR target = null;
            target = (CTR)this.get_store().add_element_user(CTOMathImpl.R$38);
            return target;
        }
    }
    
    @Override
    public void removeR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.R$38, i);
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
                    return CTOMathImpl.this.getCustomXmlArray(i);
                }
                
                @Override
                public CTCustomXmlRun set(final int i, final CTCustomXmlRun o) {
                    final CTCustomXmlRun old = CTOMathImpl.this.getCustomXmlArray(i);
                    CTOMathImpl.this.setCustomXmlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCustomXmlRun o) {
                    CTOMathImpl.this.insertNewCustomXml(i).set(o);
                }
                
                @Override
                public CTCustomXmlRun remove(final int i) {
                    final CTCustomXmlRun old = CTOMathImpl.this.getCustomXmlArray(i);
                    CTOMathImpl.this.removeCustomXml(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCustomXmlArray();
                }
            }
            return new CustomXmlList();
        }
    }
    
    @Override
    public CTCustomXmlRun[] getCustomXmlArray() {
        return this.getXmlObjectArray(CTOMathImpl.CUSTOMXML$40, new CTCustomXmlRun[0]);
    }
    
    @Override
    public CTCustomXmlRun getCustomXmlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().find_element_user(CTOMathImpl.CUSTOMXML$40, i);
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
            return this.get_store().count_elements(CTOMathImpl.CUSTOMXML$40);
        }
    }
    
    @Override
    public void setCustomXmlArray(final CTCustomXmlRun[] customXmlArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlArray, CTOMathImpl.CUSTOMXML$40);
    }
    
    @Override
    public void setCustomXmlArray(final int i, final CTCustomXmlRun customXml) {
        this.generatedSetterHelperImpl(customXml, CTOMathImpl.CUSTOMXML$40, i, (short)2);
    }
    
    @Override
    public CTCustomXmlRun insertNewCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().insert_element_user(CTOMathImpl.CUSTOMXML$40, i);
            return target;
        }
    }
    
    @Override
    public CTCustomXmlRun addNewCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomXmlRun target = null;
            target = (CTCustomXmlRun)this.get_store().add_element_user(CTOMathImpl.CUSTOMXML$40);
            return target;
        }
    }
    
    @Override
    public void removeCustomXml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.CUSTOMXML$40, i);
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
                    return CTOMathImpl.this.getFldSimpleArray(i);
                }
                
                @Override
                public CTSimpleField set(final int i, final CTSimpleField o) {
                    final CTSimpleField old = CTOMathImpl.this.getFldSimpleArray(i);
                    CTOMathImpl.this.setFldSimpleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSimpleField o) {
                    CTOMathImpl.this.insertNewFldSimple(i).set(o);
                }
                
                @Override
                public CTSimpleField remove(final int i) {
                    final CTSimpleField old = CTOMathImpl.this.getFldSimpleArray(i);
                    CTOMathImpl.this.removeFldSimple(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfFldSimpleArray();
                }
            }
            return new FldSimpleList();
        }
    }
    
    @Override
    public CTSimpleField[] getFldSimpleArray() {
        return this.getXmlObjectArray(CTOMathImpl.FLDSIMPLE$42, new CTSimpleField[0]);
    }
    
    @Override
    public CTSimpleField getFldSimpleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().find_element_user(CTOMathImpl.FLDSIMPLE$42, i);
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
            return this.get_store().count_elements(CTOMathImpl.FLDSIMPLE$42);
        }
    }
    
    @Override
    public void setFldSimpleArray(final CTSimpleField[] fldSimpleArray) {
        this.check_orphaned();
        this.arraySetterHelper(fldSimpleArray, CTOMathImpl.FLDSIMPLE$42);
    }
    
    @Override
    public void setFldSimpleArray(final int i, final CTSimpleField fldSimple) {
        this.generatedSetterHelperImpl(fldSimple, CTOMathImpl.FLDSIMPLE$42, i, (short)2);
    }
    
    @Override
    public CTSimpleField insertNewFldSimple(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().insert_element_user(CTOMathImpl.FLDSIMPLE$42, i);
            return target;
        }
    }
    
    @Override
    public CTSimpleField addNewFldSimple() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSimpleField target = null;
            target = (CTSimpleField)this.get_store().add_element_user(CTOMathImpl.FLDSIMPLE$42);
            return target;
        }
    }
    
    @Override
    public void removeFldSimple(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.FLDSIMPLE$42, i);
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
                    return CTOMathImpl.this.getHyperlinkArray(i);
                }
                
                @Override
                public CTHyperlink set(final int i, final CTHyperlink o) {
                    final CTHyperlink old = CTOMathImpl.this.getHyperlinkArray(i);
                    CTOMathImpl.this.setHyperlinkArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHyperlink o) {
                    CTOMathImpl.this.insertNewHyperlink(i).set(o);
                }
                
                @Override
                public CTHyperlink remove(final int i) {
                    final CTHyperlink old = CTOMathImpl.this.getHyperlinkArray(i);
                    CTOMathImpl.this.removeHyperlink(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfHyperlinkArray();
                }
            }
            return new HyperlinkList();
        }
    }
    
    @Override
    public CTHyperlink[] getHyperlinkArray() {
        return this.getXmlObjectArray(CTOMathImpl.HYPERLINK$44, new CTHyperlink[0]);
    }
    
    @Override
    public CTHyperlink getHyperlinkArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().find_element_user(CTOMathImpl.HYPERLINK$44, i);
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
            return this.get_store().count_elements(CTOMathImpl.HYPERLINK$44);
        }
    }
    
    @Override
    public void setHyperlinkArray(final CTHyperlink[] hyperlinkArray) {
        this.check_orphaned();
        this.arraySetterHelper(hyperlinkArray, CTOMathImpl.HYPERLINK$44);
    }
    
    @Override
    public void setHyperlinkArray(final int i, final CTHyperlink hyperlink) {
        this.generatedSetterHelperImpl(hyperlink, CTOMathImpl.HYPERLINK$44, i, (short)2);
    }
    
    @Override
    public CTHyperlink insertNewHyperlink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().insert_element_user(CTOMathImpl.HYPERLINK$44, i);
            return target;
        }
    }
    
    @Override
    public CTHyperlink addNewHyperlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().add_element_user(CTOMathImpl.HYPERLINK$44);
            return target;
        }
    }
    
    @Override
    public void removeHyperlink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.HYPERLINK$44, i);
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
                    return CTOMathImpl.this.getSmartTagArray(i);
                }
                
                @Override
                public CTSmartTagRun set(final int i, final CTSmartTagRun o) {
                    final CTSmartTagRun old = CTOMathImpl.this.getSmartTagArray(i);
                    CTOMathImpl.this.setSmartTagArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSmartTagRun o) {
                    CTOMathImpl.this.insertNewSmartTag(i).set(o);
                }
                
                @Override
                public CTSmartTagRun remove(final int i) {
                    final CTSmartTagRun old = CTOMathImpl.this.getSmartTagArray(i);
                    CTOMathImpl.this.removeSmartTag(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfSmartTagArray();
                }
            }
            return new SmartTagList();
        }
    }
    
    @Override
    public CTSmartTagRun[] getSmartTagArray() {
        return this.getXmlObjectArray(CTOMathImpl.SMARTTAG$46, new CTSmartTagRun[0]);
    }
    
    @Override
    public CTSmartTagRun getSmartTagArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().find_element_user(CTOMathImpl.SMARTTAG$46, i);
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
            return this.get_store().count_elements(CTOMathImpl.SMARTTAG$46);
        }
    }
    
    @Override
    public void setSmartTagArray(final CTSmartTagRun[] smartTagArray) {
        this.check_orphaned();
        this.arraySetterHelper(smartTagArray, CTOMathImpl.SMARTTAG$46);
    }
    
    @Override
    public void setSmartTagArray(final int i, final CTSmartTagRun smartTag) {
        this.generatedSetterHelperImpl(smartTag, CTOMathImpl.SMARTTAG$46, i, (short)2);
    }
    
    @Override
    public CTSmartTagRun insertNewSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().insert_element_user(CTOMathImpl.SMARTTAG$46, i);
            return target;
        }
    }
    
    @Override
    public CTSmartTagRun addNewSmartTag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagRun target = null;
            target = (CTSmartTagRun)this.get_store().add_element_user(CTOMathImpl.SMARTTAG$46);
            return target;
        }
    }
    
    @Override
    public void removeSmartTag(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.SMARTTAG$46, i);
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
                    return CTOMathImpl.this.getSdtArray(i);
                }
                
                @Override
                public CTSdtRun set(final int i, final CTSdtRun o) {
                    final CTSdtRun old = CTOMathImpl.this.getSdtArray(i);
                    CTOMathImpl.this.setSdtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSdtRun o) {
                    CTOMathImpl.this.insertNewSdt(i).set(o);
                }
                
                @Override
                public CTSdtRun remove(final int i) {
                    final CTSdtRun old = CTOMathImpl.this.getSdtArray(i);
                    CTOMathImpl.this.removeSdt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfSdtArray();
                }
            }
            return new SdtList();
        }
    }
    
    @Override
    public CTSdtRun[] getSdtArray() {
        return this.getXmlObjectArray(CTOMathImpl.SDT$48, new CTSdtRun[0]);
    }
    
    @Override
    public CTSdtRun getSdtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().find_element_user(CTOMathImpl.SDT$48, i);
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
            return this.get_store().count_elements(CTOMathImpl.SDT$48);
        }
    }
    
    @Override
    public void setSdtArray(final CTSdtRun[] sdtArray) {
        this.check_orphaned();
        this.arraySetterHelper(sdtArray, CTOMathImpl.SDT$48);
    }
    
    @Override
    public void setSdtArray(final int i, final CTSdtRun sdt) {
        this.generatedSetterHelperImpl(sdt, CTOMathImpl.SDT$48, i, (short)2);
    }
    
    @Override
    public CTSdtRun insertNewSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().insert_element_user(CTOMathImpl.SDT$48, i);
            return target;
        }
    }
    
    @Override
    public CTSdtRun addNewSdt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSdtRun target = null;
            target = (CTSdtRun)this.get_store().add_element_user(CTOMathImpl.SDT$48);
            return target;
        }
    }
    
    @Override
    public void removeSdt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.SDT$48, i);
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
                    return CTOMathImpl.this.getProofErrArray(i);
                }
                
                @Override
                public CTProofErr set(final int i, final CTProofErr o) {
                    final CTProofErr old = CTOMathImpl.this.getProofErrArray(i);
                    CTOMathImpl.this.setProofErrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTProofErr o) {
                    CTOMathImpl.this.insertNewProofErr(i).set(o);
                }
                
                @Override
                public CTProofErr remove(final int i) {
                    final CTProofErr old = CTOMathImpl.this.getProofErrArray(i);
                    CTOMathImpl.this.removeProofErr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfProofErrArray();
                }
            }
            return new ProofErrList();
        }
    }
    
    @Override
    public CTProofErr[] getProofErrArray() {
        return this.getXmlObjectArray(CTOMathImpl.PROOFERR$50, new CTProofErr[0]);
    }
    
    @Override
    public CTProofErr getProofErrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().find_element_user(CTOMathImpl.PROOFERR$50, i);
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
            return this.get_store().count_elements(CTOMathImpl.PROOFERR$50);
        }
    }
    
    @Override
    public void setProofErrArray(final CTProofErr[] proofErrArray) {
        this.check_orphaned();
        this.arraySetterHelper(proofErrArray, CTOMathImpl.PROOFERR$50);
    }
    
    @Override
    public void setProofErrArray(final int i, final CTProofErr proofErr) {
        this.generatedSetterHelperImpl(proofErr, CTOMathImpl.PROOFERR$50, i, (short)2);
    }
    
    @Override
    public CTProofErr insertNewProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().insert_element_user(CTOMathImpl.PROOFERR$50, i);
            return target;
        }
    }
    
    @Override
    public CTProofErr addNewProofErr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProofErr target = null;
            target = (CTProofErr)this.get_store().add_element_user(CTOMathImpl.PROOFERR$50);
            return target;
        }
    }
    
    @Override
    public void removeProofErr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.PROOFERR$50, i);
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
                    return CTOMathImpl.this.getPermStartArray(i);
                }
                
                @Override
                public CTPermStart set(final int i, final CTPermStart o) {
                    final CTPermStart old = CTOMathImpl.this.getPermStartArray(i);
                    CTOMathImpl.this.setPermStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPermStart o) {
                    CTOMathImpl.this.insertNewPermStart(i).set(o);
                }
                
                @Override
                public CTPermStart remove(final int i) {
                    final CTPermStart old = CTOMathImpl.this.getPermStartArray(i);
                    CTOMathImpl.this.removePermStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfPermStartArray();
                }
            }
            return new PermStartList();
        }
    }
    
    @Override
    public CTPermStart[] getPermStartArray() {
        return this.getXmlObjectArray(CTOMathImpl.PERMSTART$52, new CTPermStart[0]);
    }
    
    @Override
    public CTPermStart getPermStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().find_element_user(CTOMathImpl.PERMSTART$52, i);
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
            return this.get_store().count_elements(CTOMathImpl.PERMSTART$52);
        }
    }
    
    @Override
    public void setPermStartArray(final CTPermStart[] permStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(permStartArray, CTOMathImpl.PERMSTART$52);
    }
    
    @Override
    public void setPermStartArray(final int i, final CTPermStart permStart) {
        this.generatedSetterHelperImpl(permStart, CTOMathImpl.PERMSTART$52, i, (short)2);
    }
    
    @Override
    public CTPermStart insertNewPermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().insert_element_user(CTOMathImpl.PERMSTART$52, i);
            return target;
        }
    }
    
    @Override
    public CTPermStart addNewPermStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPermStart target = null;
            target = (CTPermStart)this.get_store().add_element_user(CTOMathImpl.PERMSTART$52);
            return target;
        }
    }
    
    @Override
    public void removePermStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.PERMSTART$52, i);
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
                    return CTOMathImpl.this.getPermEndArray(i);
                }
                
                @Override
                public CTPerm set(final int i, final CTPerm o) {
                    final CTPerm old = CTOMathImpl.this.getPermEndArray(i);
                    CTOMathImpl.this.setPermEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPerm o) {
                    CTOMathImpl.this.insertNewPermEnd(i).set(o);
                }
                
                @Override
                public CTPerm remove(final int i) {
                    final CTPerm old = CTOMathImpl.this.getPermEndArray(i);
                    CTOMathImpl.this.removePermEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfPermEndArray();
                }
            }
            return new PermEndList();
        }
    }
    
    @Override
    public CTPerm[] getPermEndArray() {
        return this.getXmlObjectArray(CTOMathImpl.PERMEND$54, new CTPerm[0]);
    }
    
    @Override
    public CTPerm getPermEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().find_element_user(CTOMathImpl.PERMEND$54, i);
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
            return this.get_store().count_elements(CTOMathImpl.PERMEND$54);
        }
    }
    
    @Override
    public void setPermEndArray(final CTPerm[] permEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(permEndArray, CTOMathImpl.PERMEND$54);
    }
    
    @Override
    public void setPermEndArray(final int i, final CTPerm permEnd) {
        this.generatedSetterHelperImpl(permEnd, CTOMathImpl.PERMEND$54, i, (short)2);
    }
    
    @Override
    public CTPerm insertNewPermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().insert_element_user(CTOMathImpl.PERMEND$54, i);
            return target;
        }
    }
    
    @Override
    public CTPerm addNewPermEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPerm target = null;
            target = (CTPerm)this.get_store().add_element_user(CTOMathImpl.PERMEND$54);
            return target;
        }
    }
    
    @Override
    public void removePermEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.PERMEND$54, i);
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
                    return CTOMathImpl.this.getBookmarkStartArray(i);
                }
                
                @Override
                public CTBookmark set(final int i, final CTBookmark o) {
                    final CTBookmark old = CTOMathImpl.this.getBookmarkStartArray(i);
                    CTOMathImpl.this.setBookmarkStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBookmark o) {
                    CTOMathImpl.this.insertNewBookmarkStart(i).set(o);
                }
                
                @Override
                public CTBookmark remove(final int i) {
                    final CTBookmark old = CTOMathImpl.this.getBookmarkStartArray(i);
                    CTOMathImpl.this.removeBookmarkStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfBookmarkStartArray();
                }
            }
            return new BookmarkStartList();
        }
    }
    
    @Override
    public CTBookmark[] getBookmarkStartArray() {
        return this.getXmlObjectArray(CTOMathImpl.BOOKMARKSTART$56, new CTBookmark[0]);
    }
    
    @Override
    public CTBookmark getBookmarkStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().find_element_user(CTOMathImpl.BOOKMARKSTART$56, i);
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
            return this.get_store().count_elements(CTOMathImpl.BOOKMARKSTART$56);
        }
    }
    
    @Override
    public void setBookmarkStartArray(final CTBookmark[] bookmarkStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkStartArray, CTOMathImpl.BOOKMARKSTART$56);
    }
    
    @Override
    public void setBookmarkStartArray(final int i, final CTBookmark bookmarkStart) {
        this.generatedSetterHelperImpl(bookmarkStart, CTOMathImpl.BOOKMARKSTART$56, i, (short)2);
    }
    
    @Override
    public CTBookmark insertNewBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().insert_element_user(CTOMathImpl.BOOKMARKSTART$56, i);
            return target;
        }
    }
    
    @Override
    public CTBookmark addNewBookmarkStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookmark target = null;
            target = (CTBookmark)this.get_store().add_element_user(CTOMathImpl.BOOKMARKSTART$56);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.BOOKMARKSTART$56, i);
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
                    return CTOMathImpl.this.getBookmarkEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTOMathImpl.this.getBookmarkEndArray(i);
                    CTOMathImpl.this.setBookmarkEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTOMathImpl.this.insertNewBookmarkEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTOMathImpl.this.getBookmarkEndArray(i);
                    CTOMathImpl.this.removeBookmarkEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfBookmarkEndArray();
                }
            }
            return new BookmarkEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getBookmarkEndArray() {
        return this.getXmlObjectArray(CTOMathImpl.BOOKMARKEND$58, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getBookmarkEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTOMathImpl.BOOKMARKEND$58, i);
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
            return this.get_store().count_elements(CTOMathImpl.BOOKMARKEND$58);
        }
    }
    
    @Override
    public void setBookmarkEndArray(final CTMarkupRange[] bookmarkEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(bookmarkEndArray, CTOMathImpl.BOOKMARKEND$58);
    }
    
    @Override
    public void setBookmarkEndArray(final int i, final CTMarkupRange bookmarkEnd) {
        this.generatedSetterHelperImpl(bookmarkEnd, CTOMathImpl.BOOKMARKEND$58, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTOMathImpl.BOOKMARKEND$58, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewBookmarkEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTOMathImpl.BOOKMARKEND$58);
            return target;
        }
    }
    
    @Override
    public void removeBookmarkEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.BOOKMARKEND$58, i);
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
                    return CTOMathImpl.this.getMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTOMathImpl.this.getMoveFromRangeStartArray(i);
                    CTOMathImpl.this.setMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTOMathImpl.this.insertNewMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTOMathImpl.this.getMoveFromRangeStartArray(i);
                    CTOMathImpl.this.removeMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfMoveFromRangeStartArray();
                }
            }
            return new MoveFromRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTOMathImpl.MOVEFROMRANGESTART$60, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTOMathImpl.MOVEFROMRANGESTART$60, i);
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
            return this.get_store().count_elements(CTOMathImpl.MOVEFROMRANGESTART$60);
        }
    }
    
    @Override
    public void setMoveFromRangeStartArray(final CTMoveBookmark[] moveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeStartArray, CTOMathImpl.MOVEFROMRANGESTART$60);
    }
    
    @Override
    public void setMoveFromRangeStartArray(final int i, final CTMoveBookmark moveFromRangeStart) {
        this.generatedSetterHelperImpl(moveFromRangeStart, CTOMathImpl.MOVEFROMRANGESTART$60, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTOMathImpl.MOVEFROMRANGESTART$60, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTOMathImpl.MOVEFROMRANGESTART$60);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.MOVEFROMRANGESTART$60, i);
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
                    return CTOMathImpl.this.getMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTOMathImpl.this.getMoveFromRangeEndArray(i);
                    CTOMathImpl.this.setMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTOMathImpl.this.insertNewMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTOMathImpl.this.getMoveFromRangeEndArray(i);
                    CTOMathImpl.this.removeMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfMoveFromRangeEndArray();
                }
            }
            return new MoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTOMathImpl.MOVEFROMRANGEEND$62, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTOMathImpl.MOVEFROMRANGEEND$62, i);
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
            return this.get_store().count_elements(CTOMathImpl.MOVEFROMRANGEEND$62);
        }
    }
    
    @Override
    public void setMoveFromRangeEndArray(final CTMarkupRange[] moveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromRangeEndArray, CTOMathImpl.MOVEFROMRANGEEND$62);
    }
    
    @Override
    public void setMoveFromRangeEndArray(final int i, final CTMarkupRange moveFromRangeEnd) {
        this.generatedSetterHelperImpl(moveFromRangeEnd, CTOMathImpl.MOVEFROMRANGEEND$62, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTOMathImpl.MOVEFROMRANGEEND$62, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTOMathImpl.MOVEFROMRANGEEND$62);
            return target;
        }
    }
    
    @Override
    public void removeMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.MOVEFROMRANGEEND$62, i);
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
                    return CTOMathImpl.this.getMoveToRangeStartArray(i);
                }
                
                @Override
                public CTMoveBookmark set(final int i, final CTMoveBookmark o) {
                    final CTMoveBookmark old = CTOMathImpl.this.getMoveToRangeStartArray(i);
                    CTOMathImpl.this.setMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMoveBookmark o) {
                    CTOMathImpl.this.insertNewMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTMoveBookmark remove(final int i) {
                    final CTMoveBookmark old = CTOMathImpl.this.getMoveToRangeStartArray(i);
                    CTOMathImpl.this.removeMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfMoveToRangeStartArray();
                }
            }
            return new MoveToRangeStartList();
        }
    }
    
    @Override
    public CTMoveBookmark[] getMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTOMathImpl.MOVETORANGESTART$64, new CTMoveBookmark[0]);
    }
    
    @Override
    public CTMoveBookmark getMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().find_element_user(CTOMathImpl.MOVETORANGESTART$64, i);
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
            return this.get_store().count_elements(CTOMathImpl.MOVETORANGESTART$64);
        }
    }
    
    @Override
    public void setMoveToRangeStartArray(final CTMoveBookmark[] moveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeStartArray, CTOMathImpl.MOVETORANGESTART$64);
    }
    
    @Override
    public void setMoveToRangeStartArray(final int i, final CTMoveBookmark moveToRangeStart) {
        this.generatedSetterHelperImpl(moveToRangeStart, CTOMathImpl.MOVETORANGESTART$64, i, (short)2);
    }
    
    @Override
    public CTMoveBookmark insertNewMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().insert_element_user(CTOMathImpl.MOVETORANGESTART$64, i);
            return target;
        }
    }
    
    @Override
    public CTMoveBookmark addNewMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMoveBookmark target = null;
            target = (CTMoveBookmark)this.get_store().add_element_user(CTOMathImpl.MOVETORANGESTART$64);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.MOVETORANGESTART$64, i);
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
                    return CTOMathImpl.this.getMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTOMathImpl.this.getMoveToRangeEndArray(i);
                    CTOMathImpl.this.setMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTOMathImpl.this.insertNewMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTOMathImpl.this.getMoveToRangeEndArray(i);
                    CTOMathImpl.this.removeMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfMoveToRangeEndArray();
                }
            }
            return new MoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTOMathImpl.MOVETORANGEEND$66, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTOMathImpl.MOVETORANGEEND$66, i);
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
            return this.get_store().count_elements(CTOMathImpl.MOVETORANGEEND$66);
        }
    }
    
    @Override
    public void setMoveToRangeEndArray(final CTMarkupRange[] moveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToRangeEndArray, CTOMathImpl.MOVETORANGEEND$66);
    }
    
    @Override
    public void setMoveToRangeEndArray(final int i, final CTMarkupRange moveToRangeEnd) {
        this.generatedSetterHelperImpl(moveToRangeEnd, CTOMathImpl.MOVETORANGEEND$66, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTOMathImpl.MOVETORANGEEND$66, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTOMathImpl.MOVETORANGEEND$66);
            return target;
        }
    }
    
    @Override
    public void removeMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.MOVETORANGEEND$66, i);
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
                    return CTOMathImpl.this.getCommentRangeStartArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTOMathImpl.this.getCommentRangeStartArray(i);
                    CTOMathImpl.this.setCommentRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTOMathImpl.this.insertNewCommentRangeStart(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTOMathImpl.this.getCommentRangeStartArray(i);
                    CTOMathImpl.this.removeCommentRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCommentRangeStartArray();
                }
            }
            return new CommentRangeStartList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeStartArray() {
        return this.getXmlObjectArray(CTOMathImpl.COMMENTRANGESTART$68, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTOMathImpl.COMMENTRANGESTART$68, i);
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
            return this.get_store().count_elements(CTOMathImpl.COMMENTRANGESTART$68);
        }
    }
    
    @Override
    public void setCommentRangeStartArray(final CTMarkupRange[] commentRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeStartArray, CTOMathImpl.COMMENTRANGESTART$68);
    }
    
    @Override
    public void setCommentRangeStartArray(final int i, final CTMarkupRange commentRangeStart) {
        this.generatedSetterHelperImpl(commentRangeStart, CTOMathImpl.COMMENTRANGESTART$68, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTOMathImpl.COMMENTRANGESTART$68, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTOMathImpl.COMMENTRANGESTART$68);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.COMMENTRANGESTART$68, i);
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
                    return CTOMathImpl.this.getCommentRangeEndArray(i);
                }
                
                @Override
                public CTMarkupRange set(final int i, final CTMarkupRange o) {
                    final CTMarkupRange old = CTOMathImpl.this.getCommentRangeEndArray(i);
                    CTOMathImpl.this.setCommentRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkupRange o) {
                    CTOMathImpl.this.insertNewCommentRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkupRange remove(final int i) {
                    final CTMarkupRange old = CTOMathImpl.this.getCommentRangeEndArray(i);
                    CTOMathImpl.this.removeCommentRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCommentRangeEndArray();
                }
            }
            return new CommentRangeEndList();
        }
    }
    
    @Override
    public CTMarkupRange[] getCommentRangeEndArray() {
        return this.getXmlObjectArray(CTOMathImpl.COMMENTRANGEEND$70, new CTMarkupRange[0]);
    }
    
    @Override
    public CTMarkupRange getCommentRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().find_element_user(CTOMathImpl.COMMENTRANGEEND$70, i);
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
            return this.get_store().count_elements(CTOMathImpl.COMMENTRANGEEND$70);
        }
    }
    
    @Override
    public void setCommentRangeEndArray(final CTMarkupRange[] commentRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentRangeEndArray, CTOMathImpl.COMMENTRANGEEND$70);
    }
    
    @Override
    public void setCommentRangeEndArray(final int i, final CTMarkupRange commentRangeEnd) {
        this.generatedSetterHelperImpl(commentRangeEnd, CTOMathImpl.COMMENTRANGEEND$70, i, (short)2);
    }
    
    @Override
    public CTMarkupRange insertNewCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().insert_element_user(CTOMathImpl.COMMENTRANGEEND$70, i);
            return target;
        }
    }
    
    @Override
    public CTMarkupRange addNewCommentRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkupRange target = null;
            target = (CTMarkupRange)this.get_store().add_element_user(CTOMathImpl.COMMENTRANGEEND$70);
            return target;
        }
    }
    
    @Override
    public void removeCommentRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.COMMENTRANGEEND$70, i);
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
                    return CTOMathImpl.this.getCustomXmlInsRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTOMathImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTOMathImpl.this.setCustomXmlInsRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTOMathImpl.this.insertNewCustomXmlInsRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTOMathImpl.this.getCustomXmlInsRangeStartArray(i);
                    CTOMathImpl.this.removeCustomXmlInsRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCustomXmlInsRangeStartArray();
                }
            }
            return new CustomXmlInsRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlInsRangeStartArray() {
        return this.getXmlObjectArray(CTOMathImpl.CUSTOMXMLINSRANGESTART$72, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlInsRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTOMathImpl.CUSTOMXMLINSRANGESTART$72, i);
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
            return this.get_store().count_elements(CTOMathImpl.CUSTOMXMLINSRANGESTART$72);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final CTTrackChange[] customXmlInsRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeStartArray, CTOMathImpl.CUSTOMXMLINSRANGESTART$72);
    }
    
    @Override
    public void setCustomXmlInsRangeStartArray(final int i, final CTTrackChange customXmlInsRangeStart) {
        this.generatedSetterHelperImpl(customXmlInsRangeStart, CTOMathImpl.CUSTOMXMLINSRANGESTART$72, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTOMathImpl.CUSTOMXMLINSRANGESTART$72, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlInsRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTOMathImpl.CUSTOMXMLINSRANGESTART$72);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.CUSTOMXMLINSRANGESTART$72, i);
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
                    return CTOMathImpl.this.getCustomXmlInsRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTOMathImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTOMathImpl.this.setCustomXmlInsRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTOMathImpl.this.insertNewCustomXmlInsRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTOMathImpl.this.getCustomXmlInsRangeEndArray(i);
                    CTOMathImpl.this.removeCustomXmlInsRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCustomXmlInsRangeEndArray();
                }
            }
            return new CustomXmlInsRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlInsRangeEndArray() {
        return this.getXmlObjectArray(CTOMathImpl.CUSTOMXMLINSRANGEEND$74, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlInsRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTOMathImpl.CUSTOMXMLINSRANGEEND$74, i);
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
            return this.get_store().count_elements(CTOMathImpl.CUSTOMXMLINSRANGEEND$74);
        }
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final CTMarkup[] customXmlInsRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlInsRangeEndArray, CTOMathImpl.CUSTOMXMLINSRANGEEND$74);
    }
    
    @Override
    public void setCustomXmlInsRangeEndArray(final int i, final CTMarkup customXmlInsRangeEnd) {
        this.generatedSetterHelperImpl(customXmlInsRangeEnd, CTOMathImpl.CUSTOMXMLINSRANGEEND$74, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTOMathImpl.CUSTOMXMLINSRANGEEND$74, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlInsRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTOMathImpl.CUSTOMXMLINSRANGEEND$74);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlInsRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.CUSTOMXMLINSRANGEEND$74, i);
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
                    return CTOMathImpl.this.getCustomXmlDelRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTOMathImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTOMathImpl.this.setCustomXmlDelRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTOMathImpl.this.insertNewCustomXmlDelRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTOMathImpl.this.getCustomXmlDelRangeStartArray(i);
                    CTOMathImpl.this.removeCustomXmlDelRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCustomXmlDelRangeStartArray();
                }
            }
            return new CustomXmlDelRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlDelRangeStartArray() {
        return this.getXmlObjectArray(CTOMathImpl.CUSTOMXMLDELRANGESTART$76, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlDelRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTOMathImpl.CUSTOMXMLDELRANGESTART$76, i);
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
            return this.get_store().count_elements(CTOMathImpl.CUSTOMXMLDELRANGESTART$76);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final CTTrackChange[] customXmlDelRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeStartArray, CTOMathImpl.CUSTOMXMLDELRANGESTART$76);
    }
    
    @Override
    public void setCustomXmlDelRangeStartArray(final int i, final CTTrackChange customXmlDelRangeStart) {
        this.generatedSetterHelperImpl(customXmlDelRangeStart, CTOMathImpl.CUSTOMXMLDELRANGESTART$76, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTOMathImpl.CUSTOMXMLDELRANGESTART$76, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlDelRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTOMathImpl.CUSTOMXMLDELRANGESTART$76);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.CUSTOMXMLDELRANGESTART$76, i);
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
                    return CTOMathImpl.this.getCustomXmlDelRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTOMathImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTOMathImpl.this.setCustomXmlDelRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTOMathImpl.this.insertNewCustomXmlDelRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTOMathImpl.this.getCustomXmlDelRangeEndArray(i);
                    CTOMathImpl.this.removeCustomXmlDelRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCustomXmlDelRangeEndArray();
                }
            }
            return new CustomXmlDelRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlDelRangeEndArray() {
        return this.getXmlObjectArray(CTOMathImpl.CUSTOMXMLDELRANGEEND$78, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlDelRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTOMathImpl.CUSTOMXMLDELRANGEEND$78, i);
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
            return this.get_store().count_elements(CTOMathImpl.CUSTOMXMLDELRANGEEND$78);
        }
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final CTMarkup[] customXmlDelRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlDelRangeEndArray, CTOMathImpl.CUSTOMXMLDELRANGEEND$78);
    }
    
    @Override
    public void setCustomXmlDelRangeEndArray(final int i, final CTMarkup customXmlDelRangeEnd) {
        this.generatedSetterHelperImpl(customXmlDelRangeEnd, CTOMathImpl.CUSTOMXMLDELRANGEEND$78, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTOMathImpl.CUSTOMXMLDELRANGEEND$78, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlDelRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTOMathImpl.CUSTOMXMLDELRANGEEND$78);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlDelRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.CUSTOMXMLDELRANGEEND$78, i);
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
                    return CTOMathImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTOMathImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTOMathImpl.this.setCustomXmlMoveFromRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTOMathImpl.this.insertNewCustomXmlMoveFromRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTOMathImpl.this.getCustomXmlMoveFromRangeStartArray(i);
                    CTOMathImpl.this.removeCustomXmlMoveFromRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCustomXmlMoveFromRangeStartArray();
                }
            }
            return new CustomXmlMoveFromRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveFromRangeStartArray() {
        return this.getXmlObjectArray(CTOMathImpl.CUSTOMXMLMOVEFROMRANGESTART$80, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveFromRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTOMathImpl.CUSTOMXMLMOVEFROMRANGESTART$80, i);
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
            return this.get_store().count_elements(CTOMathImpl.CUSTOMXMLMOVEFROMRANGESTART$80);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final CTTrackChange[] customXmlMoveFromRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeStartArray, CTOMathImpl.CUSTOMXMLMOVEFROMRANGESTART$80);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeStartArray(final int i, final CTTrackChange customXmlMoveFromRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeStart, CTOMathImpl.CUSTOMXMLMOVEFROMRANGESTART$80, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTOMathImpl.CUSTOMXMLMOVEFROMRANGESTART$80, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveFromRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTOMathImpl.CUSTOMXMLMOVEFROMRANGESTART$80);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.CUSTOMXMLMOVEFROMRANGESTART$80, i);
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
                    return CTOMathImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTOMathImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTOMathImpl.this.setCustomXmlMoveFromRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTOMathImpl.this.insertNewCustomXmlMoveFromRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTOMathImpl.this.getCustomXmlMoveFromRangeEndArray(i);
                    CTOMathImpl.this.removeCustomXmlMoveFromRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCustomXmlMoveFromRangeEndArray();
                }
            }
            return new CustomXmlMoveFromRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveFromRangeEndArray() {
        return this.getXmlObjectArray(CTOMathImpl.CUSTOMXMLMOVEFROMRANGEEND$82, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveFromRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTOMathImpl.CUSTOMXMLMOVEFROMRANGEEND$82, i);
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
            return this.get_store().count_elements(CTOMathImpl.CUSTOMXMLMOVEFROMRANGEEND$82);
        }
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final CTMarkup[] customXmlMoveFromRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveFromRangeEndArray, CTOMathImpl.CUSTOMXMLMOVEFROMRANGEEND$82);
    }
    
    @Override
    public void setCustomXmlMoveFromRangeEndArray(final int i, final CTMarkup customXmlMoveFromRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveFromRangeEnd, CTOMathImpl.CUSTOMXMLMOVEFROMRANGEEND$82, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTOMathImpl.CUSTOMXMLMOVEFROMRANGEEND$82, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveFromRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTOMathImpl.CUSTOMXMLMOVEFROMRANGEEND$82);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveFromRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.CUSTOMXMLMOVEFROMRANGEEND$82, i);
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
                    return CTOMathImpl.this.getCustomXmlMoveToRangeStartArray(i);
                }
                
                @Override
                public CTTrackChange set(final int i, final CTTrackChange o) {
                    final CTTrackChange old = CTOMathImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTOMathImpl.this.setCustomXmlMoveToRangeStartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrackChange o) {
                    CTOMathImpl.this.insertNewCustomXmlMoveToRangeStart(i).set(o);
                }
                
                @Override
                public CTTrackChange remove(final int i) {
                    final CTTrackChange old = CTOMathImpl.this.getCustomXmlMoveToRangeStartArray(i);
                    CTOMathImpl.this.removeCustomXmlMoveToRangeStart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCustomXmlMoveToRangeStartArray();
                }
            }
            return new CustomXmlMoveToRangeStartList();
        }
    }
    
    @Override
    public CTTrackChange[] getCustomXmlMoveToRangeStartArray() {
        return this.getXmlObjectArray(CTOMathImpl.CUSTOMXMLMOVETORANGESTART$84, new CTTrackChange[0]);
    }
    
    @Override
    public CTTrackChange getCustomXmlMoveToRangeStartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTOMathImpl.CUSTOMXMLMOVETORANGESTART$84, i);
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
            return this.get_store().count_elements(CTOMathImpl.CUSTOMXMLMOVETORANGESTART$84);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final CTTrackChange[] customXmlMoveToRangeStartArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeStartArray, CTOMathImpl.CUSTOMXMLMOVETORANGESTART$84);
    }
    
    @Override
    public void setCustomXmlMoveToRangeStartArray(final int i, final CTTrackChange customXmlMoveToRangeStart) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeStart, CTOMathImpl.CUSTOMXMLMOVETORANGESTART$84, i, (short)2);
    }
    
    @Override
    public CTTrackChange insertNewCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().insert_element_user(CTOMathImpl.CUSTOMXMLMOVETORANGESTART$84, i);
            return target;
        }
    }
    
    @Override
    public CTTrackChange addNewCustomXmlMoveToRangeStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTOMathImpl.CUSTOMXMLMOVETORANGESTART$84);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeStart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.CUSTOMXMLMOVETORANGESTART$84, i);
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
                    return CTOMathImpl.this.getCustomXmlMoveToRangeEndArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTOMathImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTOMathImpl.this.setCustomXmlMoveToRangeEndArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTOMathImpl.this.insertNewCustomXmlMoveToRangeEnd(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTOMathImpl.this.getCustomXmlMoveToRangeEndArray(i);
                    CTOMathImpl.this.removeCustomXmlMoveToRangeEnd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfCustomXmlMoveToRangeEndArray();
                }
            }
            return new CustomXmlMoveToRangeEndList();
        }
    }
    
    @Override
    public CTMarkup[] getCustomXmlMoveToRangeEndArray() {
        return this.getXmlObjectArray(CTOMathImpl.CUSTOMXMLMOVETORANGEEND$86, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCustomXmlMoveToRangeEndArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTOMathImpl.CUSTOMXMLMOVETORANGEEND$86, i);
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
            return this.get_store().count_elements(CTOMathImpl.CUSTOMXMLMOVETORANGEEND$86);
        }
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final CTMarkup[] customXmlMoveToRangeEndArray) {
        this.check_orphaned();
        this.arraySetterHelper(customXmlMoveToRangeEndArray, CTOMathImpl.CUSTOMXMLMOVETORANGEEND$86);
    }
    
    @Override
    public void setCustomXmlMoveToRangeEndArray(final int i, final CTMarkup customXmlMoveToRangeEnd) {
        this.generatedSetterHelperImpl(customXmlMoveToRangeEnd, CTOMathImpl.CUSTOMXMLMOVETORANGEEND$86, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTOMathImpl.CUSTOMXMLMOVETORANGEEND$86, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCustomXmlMoveToRangeEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTOMathImpl.CUSTOMXMLMOVETORANGEEND$86);
            return target;
        }
    }
    
    @Override
    public void removeCustomXmlMoveToRangeEnd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.CUSTOMXMLMOVETORANGEEND$86, i);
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
                    return CTOMathImpl.this.getInsArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTOMathImpl.this.getInsArray(i);
                    CTOMathImpl.this.setInsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTOMathImpl.this.insertNewIns(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTOMathImpl.this.getInsArray(i);
                    CTOMathImpl.this.removeIns(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfInsArray();
                }
            }
            return new InsList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getInsArray() {
        return this.getXmlObjectArray(CTOMathImpl.INS$88, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getInsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTOMathImpl.INS$88, i);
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
            return this.get_store().count_elements(CTOMathImpl.INS$88);
        }
    }
    
    @Override
    public void setInsArray(final CTRunTrackChange[] insArray) {
        this.check_orphaned();
        this.arraySetterHelper(insArray, CTOMathImpl.INS$88);
    }
    
    @Override
    public void setInsArray(final int i, final CTRunTrackChange ins) {
        this.generatedSetterHelperImpl(ins, CTOMathImpl.INS$88, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTOMathImpl.INS$88, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTOMathImpl.INS$88);
            return target;
        }
    }
    
    @Override
    public void removeIns(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.INS$88, i);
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
                    return CTOMathImpl.this.getDelArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTOMathImpl.this.getDelArray(i);
                    CTOMathImpl.this.setDelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTOMathImpl.this.insertNewDel(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTOMathImpl.this.getDelArray(i);
                    CTOMathImpl.this.removeDel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfDelArray();
                }
            }
            return new DelList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getDelArray() {
        return this.getXmlObjectArray(CTOMathImpl.DEL$90, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getDelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTOMathImpl.DEL$90, i);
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
            return this.get_store().count_elements(CTOMathImpl.DEL$90);
        }
    }
    
    @Override
    public void setDelArray(final CTRunTrackChange[] delArray) {
        this.check_orphaned();
        this.arraySetterHelper(delArray, CTOMathImpl.DEL$90);
    }
    
    @Override
    public void setDelArray(final int i, final CTRunTrackChange del) {
        this.generatedSetterHelperImpl(del, CTOMathImpl.DEL$90, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTOMathImpl.DEL$90, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTOMathImpl.DEL$90);
            return target;
        }
    }
    
    @Override
    public void removeDel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.DEL$90, i);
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
                    return CTOMathImpl.this.getMoveFromArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTOMathImpl.this.getMoveFromArray(i);
                    CTOMathImpl.this.setMoveFromArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTOMathImpl.this.insertNewMoveFrom(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTOMathImpl.this.getMoveFromArray(i);
                    CTOMathImpl.this.removeMoveFrom(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfMoveFromArray();
                }
            }
            return new MoveFromList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveFromArray() {
        return this.getXmlObjectArray(CTOMathImpl.MOVEFROM$92, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveFromArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTOMathImpl.MOVEFROM$92, i);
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
            return this.get_store().count_elements(CTOMathImpl.MOVEFROM$92);
        }
    }
    
    @Override
    public void setMoveFromArray(final CTRunTrackChange[] moveFromArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveFromArray, CTOMathImpl.MOVEFROM$92);
    }
    
    @Override
    public void setMoveFromArray(final int i, final CTRunTrackChange moveFrom) {
        this.generatedSetterHelperImpl(moveFrom, CTOMathImpl.MOVEFROM$92, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTOMathImpl.MOVEFROM$92, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTOMathImpl.MOVEFROM$92);
            return target;
        }
    }
    
    @Override
    public void removeMoveFrom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.MOVEFROM$92, i);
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
                    return CTOMathImpl.this.getMoveToArray(i);
                }
                
                @Override
                public CTRunTrackChange set(final int i, final CTRunTrackChange o) {
                    final CTRunTrackChange old = CTOMathImpl.this.getMoveToArray(i);
                    CTOMathImpl.this.setMoveToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRunTrackChange o) {
                    CTOMathImpl.this.insertNewMoveTo(i).set(o);
                }
                
                @Override
                public CTRunTrackChange remove(final int i) {
                    final CTRunTrackChange old = CTOMathImpl.this.getMoveToArray(i);
                    CTOMathImpl.this.removeMoveTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfMoveToArray();
                }
            }
            return new MoveToList();
        }
    }
    
    @Override
    public CTRunTrackChange[] getMoveToArray() {
        return this.getXmlObjectArray(CTOMathImpl.MOVETO$94, new CTRunTrackChange[0]);
    }
    
    @Override
    public CTRunTrackChange getMoveToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().find_element_user(CTOMathImpl.MOVETO$94, i);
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
            return this.get_store().count_elements(CTOMathImpl.MOVETO$94);
        }
    }
    
    @Override
    public void setMoveToArray(final CTRunTrackChange[] moveToArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToArray, CTOMathImpl.MOVETO$94);
    }
    
    @Override
    public void setMoveToArray(final int i, final CTRunTrackChange moveTo) {
        this.generatedSetterHelperImpl(moveTo, CTOMathImpl.MOVETO$94, i, (short)2);
    }
    
    @Override
    public CTRunTrackChange insertNewMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().insert_element_user(CTOMathImpl.MOVETO$94, i);
            return target;
        }
    }
    
    @Override
    public CTRunTrackChange addNewMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRunTrackChange target = null;
            target = (CTRunTrackChange)this.get_store().add_element_user(CTOMathImpl.MOVETO$94);
            return target;
        }
    }
    
    @Override
    public void removeMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.MOVETO$94, i);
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
                    return CTOMathImpl.this.getOMathParaArray(i);
                }
                
                @Override
                public CTOMathPara set(final int i, final CTOMathPara o) {
                    final CTOMathPara old = CTOMathImpl.this.getOMathParaArray(i);
                    CTOMathImpl.this.setOMathParaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMathPara o) {
                    CTOMathImpl.this.insertNewOMathPara(i).set(o);
                }
                
                @Override
                public CTOMathPara remove(final int i) {
                    final CTOMathPara old = CTOMathImpl.this.getOMathParaArray(i);
                    CTOMathImpl.this.removeOMathPara(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfOMathParaArray();
                }
            }
            return new OMathParaList();
        }
    }
    
    @Override
    public CTOMathPara[] getOMathParaArray() {
        return this.getXmlObjectArray(CTOMathImpl.OMATHPARA$96, new CTOMathPara[0]);
    }
    
    @Override
    public CTOMathPara getOMathParaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().find_element_user(CTOMathImpl.OMATHPARA$96, i);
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
            return this.get_store().count_elements(CTOMathImpl.OMATHPARA$96);
        }
    }
    
    @Override
    public void setOMathParaArray(final CTOMathPara[] oMathParaArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathParaArray, CTOMathImpl.OMATHPARA$96);
    }
    
    @Override
    public void setOMathParaArray(final int i, final CTOMathPara oMathPara) {
        this.generatedSetterHelperImpl(oMathPara, CTOMathImpl.OMATHPARA$96, i, (short)2);
    }
    
    @Override
    public CTOMathPara insertNewOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().insert_element_user(CTOMathImpl.OMATHPARA$96, i);
            return target;
        }
    }
    
    @Override
    public CTOMathPara addNewOMathPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathPara target = null;
            target = (CTOMathPara)this.get_store().add_element_user(CTOMathImpl.OMATHPARA$96);
            return target;
        }
    }
    
    @Override
    public void removeOMathPara(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.OMATHPARA$96, i);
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
                    return CTOMathImpl.this.getOMathArray(i);
                }
                
                @Override
                public CTOMath set(final int i, final CTOMath o) {
                    final CTOMath old = CTOMathImpl.this.getOMathArray(i);
                    CTOMathImpl.this.setOMathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMath o) {
                    CTOMathImpl.this.insertNewOMath(i).set(o);
                }
                
                @Override
                public CTOMath remove(final int i) {
                    final CTOMath old = CTOMathImpl.this.getOMathArray(i);
                    CTOMathImpl.this.removeOMath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathImpl.this.sizeOfOMathArray();
                }
            }
            return new OMathList();
        }
    }
    
    @Override
    public CTOMath[] getOMathArray() {
        return this.getXmlObjectArray(CTOMathImpl.OMATH$98, new CTOMath[0]);
    }
    
    @Override
    public CTOMath getOMathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().find_element_user(CTOMathImpl.OMATH$98, i);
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
            return this.get_store().count_elements(CTOMathImpl.OMATH$98);
        }
    }
    
    @Override
    public void setOMathArray(final CTOMath[] oMathArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathArray, CTOMathImpl.OMATH$98);
    }
    
    @Override
    public void setOMathArray(final int i, final CTOMath oMath) {
        this.generatedSetterHelperImpl(oMath, CTOMathImpl.OMATH$98, i, (short)2);
    }
    
    @Override
    public CTOMath insertNewOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().insert_element_user(CTOMathImpl.OMATH$98, i);
            return target;
        }
    }
    
    @Override
    public CTOMath addNewOMath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().add_element_user(CTOMathImpl.OMATH$98);
            return target;
        }
    }
    
    @Override
    public void removeOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathImpl.OMATH$98, i);
        }
    }
    
    static {
        ACC$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "acc");
        BAR$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "bar");
        BOX$4 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "box");
        BORDERBOX$6 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "borderBox");
        D$8 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "d");
        EQARR$10 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "eqArr");
        F$12 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "f");
        FUNC$14 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "func");
        GROUPCHR$16 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "groupChr");
        LIMLOW$18 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "limLow");
        LIMUPP$20 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "limUpp");
        M$22 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "m");
        NARY$24 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "nary");
        PHANT$26 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "phant");
        RAD$28 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "rad");
        SPRE$30 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "sPre");
        SSUB$32 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "sSub");
        SSUBSUP$34 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "sSubSup");
        SSUP$36 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "sSup");
        R$38 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "r");
        CUSTOMXML$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXml");
        FLDSIMPLE$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fldSimple");
        HYPERLINK$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hyperlink");
        SMARTTAG$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "smartTag");
        SDT$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdt");
        PROOFERR$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "proofErr");
        PERMSTART$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "permStart");
        PERMEND$54 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "permEnd");
        BOOKMARKSTART$56 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookmarkStart");
        BOOKMARKEND$58 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bookmarkEnd");
        MOVEFROMRANGESTART$60 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFromRangeStart");
        MOVEFROMRANGEEND$62 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFromRangeEnd");
        MOVETORANGESTART$64 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveToRangeStart");
        MOVETORANGEEND$66 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveToRangeEnd");
        COMMENTRANGESTART$68 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "commentRangeStart");
        COMMENTRANGEEND$70 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "commentRangeEnd");
        CUSTOMXMLINSRANGESTART$72 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlInsRangeStart");
        CUSTOMXMLINSRANGEEND$74 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlInsRangeEnd");
        CUSTOMXMLDELRANGESTART$76 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlDelRangeStart");
        CUSTOMXMLDELRANGEEND$78 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlDelRangeEnd");
        CUSTOMXMLMOVEFROMRANGESTART$80 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveFromRangeStart");
        CUSTOMXMLMOVEFROMRANGEEND$82 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveFromRangeEnd");
        CUSTOMXMLMOVETORANGESTART$84 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveToRangeStart");
        CUSTOMXMLMOVETORANGEEND$86 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customXmlMoveToRangeEnd");
        INS$88 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ins");
        DEL$90 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "del");
        MOVEFROM$92 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFrom");
        MOVETO$94 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveTo");
        OMATHPARA$96 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMathPara");
        OMATH$98 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMath");
    }
}
