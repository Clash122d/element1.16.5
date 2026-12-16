// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTJcTable;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHeight;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCnf;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrPrBase;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTrPrBaseImpl extends XmlComplexContentImpl implements CTTrPrBase
{
    private static final long serialVersionUID = 1L;
    private static final QName CNFSTYLE$0;
    private static final QName DIVID$2;
    private static final QName GRIDBEFORE$4;
    private static final QName GRIDAFTER$6;
    private static final QName WBEFORE$8;
    private static final QName WAFTER$10;
    private static final QName CANTSPLIT$12;
    private static final QName TRHEIGHT$14;
    private static final QName TBLHEADER$16;
    private static final QName TBLCELLSPACING$18;
    private static final QName JC$20;
    private static final QName HIDDEN$22;
    
    public CTTrPrBaseImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCnf> getCnfStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CnfStyleList extends AbstractList<CTCnf>
            {
                @Override
                public CTCnf get(final int i) {
                    return CTTrPrBaseImpl.this.getCnfStyleArray(i);
                }
                
                @Override
                public CTCnf set(final int i, final CTCnf o) {
                    final CTCnf old = CTTrPrBaseImpl.this.getCnfStyleArray(i);
                    CTTrPrBaseImpl.this.setCnfStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCnf o) {
                    CTTrPrBaseImpl.this.insertNewCnfStyle(i).set((XmlObject)o);
                }
                
                @Override
                public CTCnf remove(final int i) {
                    final CTCnf old = CTTrPrBaseImpl.this.getCnfStyleArray(i);
                    CTTrPrBaseImpl.this.removeCnfStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfCnfStyleArray();
                }
            }
            return new CnfStyleList();
        }
    }
    
    @Override
    public CTCnf[] getCnfStyleArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.CNFSTYLE$0, new CTCnf[0]);
    }
    
    @Override
    public CTCnf getCnfStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCnf target = null;
            target = (CTCnf)this.get_store().find_element_user(CTTrPrBaseImpl.CNFSTYLE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCnfStyleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.CNFSTYLE$0);
        }
    }
    
    @Override
    public void setCnfStyleArray(final CTCnf[] cnfStyleArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])cnfStyleArray, CTTrPrBaseImpl.CNFSTYLE$0);
    }
    
    @Override
    public void setCnfStyleArray(final int i, final CTCnf cnfStyle) {
        this.generatedSetterHelperImpl((XmlObject)cnfStyle, CTTrPrBaseImpl.CNFSTYLE$0, i, (short)2);
    }
    
    @Override
    public CTCnf insertNewCnfStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCnf target = null;
            target = (CTCnf)this.get_store().insert_element_user(CTTrPrBaseImpl.CNFSTYLE$0, i);
            return target;
        }
    }
    
    @Override
    public CTCnf addNewCnfStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCnf target = null;
            target = (CTCnf)this.get_store().add_element_user(CTTrPrBaseImpl.CNFSTYLE$0);
            return target;
        }
    }
    
    @Override
    public void removeCnfStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.CNFSTYLE$0, i);
        }
    }
    
    @Override
    public List<CTDecimalNumber> getDivIdList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DivIdList extends AbstractList<CTDecimalNumber>
            {
                @Override
                public CTDecimalNumber get(final int i) {
                    return CTTrPrBaseImpl.this.getDivIdArray(i);
                }
                
                @Override
                public CTDecimalNumber set(final int i, final CTDecimalNumber o) {
                    final CTDecimalNumber old = CTTrPrBaseImpl.this.getDivIdArray(i);
                    CTTrPrBaseImpl.this.setDivIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDecimalNumber o) {
                    CTTrPrBaseImpl.this.insertNewDivId(i).set(o);
                }
                
                @Override
                public CTDecimalNumber remove(final int i) {
                    final CTDecimalNumber old = CTTrPrBaseImpl.this.getDivIdArray(i);
                    CTTrPrBaseImpl.this.removeDivId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfDivIdArray();
                }
            }
            return new DivIdList();
        }
    }
    
    @Override
    public CTDecimalNumber[] getDivIdArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.DIVID$2, new CTDecimalNumber[0]);
    }
    
    @Override
    public CTDecimalNumber getDivIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTTrPrBaseImpl.DIVID$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDivIdArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.DIVID$2);
        }
    }
    
    @Override
    public void setDivIdArray(final CTDecimalNumber[] divIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(divIdArray, CTTrPrBaseImpl.DIVID$2);
    }
    
    @Override
    public void setDivIdArray(final int i, final CTDecimalNumber divId) {
        this.generatedSetterHelperImpl(divId, CTTrPrBaseImpl.DIVID$2, i, (short)2);
    }
    
    @Override
    public CTDecimalNumber insertNewDivId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().insert_element_user(CTTrPrBaseImpl.DIVID$2, i);
            return target;
        }
    }
    
    @Override
    public CTDecimalNumber addNewDivId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTTrPrBaseImpl.DIVID$2);
            return target;
        }
    }
    
    @Override
    public void removeDivId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.DIVID$2, i);
        }
    }
    
    @Override
    public List<CTDecimalNumber> getGridBeforeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GridBeforeList extends AbstractList<CTDecimalNumber>
            {
                @Override
                public CTDecimalNumber get(final int i) {
                    return CTTrPrBaseImpl.this.getGridBeforeArray(i);
                }
                
                @Override
                public CTDecimalNumber set(final int i, final CTDecimalNumber o) {
                    final CTDecimalNumber old = CTTrPrBaseImpl.this.getGridBeforeArray(i);
                    CTTrPrBaseImpl.this.setGridBeforeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDecimalNumber o) {
                    CTTrPrBaseImpl.this.insertNewGridBefore(i).set(o);
                }
                
                @Override
                public CTDecimalNumber remove(final int i) {
                    final CTDecimalNumber old = CTTrPrBaseImpl.this.getGridBeforeArray(i);
                    CTTrPrBaseImpl.this.removeGridBefore(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfGridBeforeArray();
                }
            }
            return new GridBeforeList();
        }
    }
    
    @Override
    public CTDecimalNumber[] getGridBeforeArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.GRIDBEFORE$4, new CTDecimalNumber[0]);
    }
    
    @Override
    public CTDecimalNumber getGridBeforeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTTrPrBaseImpl.GRIDBEFORE$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGridBeforeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.GRIDBEFORE$4);
        }
    }
    
    @Override
    public void setGridBeforeArray(final CTDecimalNumber[] gridBeforeArray) {
        this.check_orphaned();
        this.arraySetterHelper(gridBeforeArray, CTTrPrBaseImpl.GRIDBEFORE$4);
    }
    
    @Override
    public void setGridBeforeArray(final int i, final CTDecimalNumber gridBefore) {
        this.generatedSetterHelperImpl(gridBefore, CTTrPrBaseImpl.GRIDBEFORE$4, i, (short)2);
    }
    
    @Override
    public CTDecimalNumber insertNewGridBefore(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().insert_element_user(CTTrPrBaseImpl.GRIDBEFORE$4, i);
            return target;
        }
    }
    
    @Override
    public CTDecimalNumber addNewGridBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTTrPrBaseImpl.GRIDBEFORE$4);
            return target;
        }
    }
    
    @Override
    public void removeGridBefore(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.GRIDBEFORE$4, i);
        }
    }
    
    @Override
    public List<CTDecimalNumber> getGridAfterList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GridAfterList extends AbstractList<CTDecimalNumber>
            {
                @Override
                public CTDecimalNumber get(final int i) {
                    return CTTrPrBaseImpl.this.getGridAfterArray(i);
                }
                
                @Override
                public CTDecimalNumber set(final int i, final CTDecimalNumber o) {
                    final CTDecimalNumber old = CTTrPrBaseImpl.this.getGridAfterArray(i);
                    CTTrPrBaseImpl.this.setGridAfterArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDecimalNumber o) {
                    CTTrPrBaseImpl.this.insertNewGridAfter(i).set(o);
                }
                
                @Override
                public CTDecimalNumber remove(final int i) {
                    final CTDecimalNumber old = CTTrPrBaseImpl.this.getGridAfterArray(i);
                    CTTrPrBaseImpl.this.removeGridAfter(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfGridAfterArray();
                }
            }
            return new GridAfterList();
        }
    }
    
    @Override
    public CTDecimalNumber[] getGridAfterArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.GRIDAFTER$6, new CTDecimalNumber[0]);
    }
    
    @Override
    public CTDecimalNumber getGridAfterArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTTrPrBaseImpl.GRIDAFTER$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGridAfterArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.GRIDAFTER$6);
        }
    }
    
    @Override
    public void setGridAfterArray(final CTDecimalNumber[] gridAfterArray) {
        this.check_orphaned();
        this.arraySetterHelper(gridAfterArray, CTTrPrBaseImpl.GRIDAFTER$6);
    }
    
    @Override
    public void setGridAfterArray(final int i, final CTDecimalNumber gridAfter) {
        this.generatedSetterHelperImpl(gridAfter, CTTrPrBaseImpl.GRIDAFTER$6, i, (short)2);
    }
    
    @Override
    public CTDecimalNumber insertNewGridAfter(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().insert_element_user(CTTrPrBaseImpl.GRIDAFTER$6, i);
            return target;
        }
    }
    
    @Override
    public CTDecimalNumber addNewGridAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTTrPrBaseImpl.GRIDAFTER$6);
            return target;
        }
    }
    
    @Override
    public void removeGridAfter(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.GRIDAFTER$6, i);
        }
    }
    
    @Override
    public List<CTTblWidth> getWBeforeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class WBeforeList extends AbstractList<CTTblWidth>
            {
                @Override
                public CTTblWidth get(final int i) {
                    return CTTrPrBaseImpl.this.getWBeforeArray(i);
                }
                
                @Override
                public CTTblWidth set(final int i, final CTTblWidth o) {
                    final CTTblWidth old = CTTrPrBaseImpl.this.getWBeforeArray(i);
                    CTTrPrBaseImpl.this.setWBeforeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTblWidth o) {
                    CTTrPrBaseImpl.this.insertNewWBefore(i).set(o);
                }
                
                @Override
                public CTTblWidth remove(final int i) {
                    final CTTblWidth old = CTTrPrBaseImpl.this.getWBeforeArray(i);
                    CTTrPrBaseImpl.this.removeWBefore(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfWBeforeArray();
                }
            }
            return new WBeforeList();
        }
    }
    
    @Override
    public CTTblWidth[] getWBeforeArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.WBEFORE$8, new CTTblWidth[0]);
    }
    
    @Override
    public CTTblWidth getWBeforeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTrPrBaseImpl.WBEFORE$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfWBeforeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.WBEFORE$8);
        }
    }
    
    @Override
    public void setWBeforeArray(final CTTblWidth[] wBeforeArray) {
        this.check_orphaned();
        this.arraySetterHelper(wBeforeArray, CTTrPrBaseImpl.WBEFORE$8);
    }
    
    @Override
    public void setWBeforeArray(final int i, final CTTblWidth wBefore) {
        this.generatedSetterHelperImpl(wBefore, CTTrPrBaseImpl.WBEFORE$8, i, (short)2);
    }
    
    @Override
    public CTTblWidth insertNewWBefore(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().insert_element_user(CTTrPrBaseImpl.WBEFORE$8, i);
            return target;
        }
    }
    
    @Override
    public CTTblWidth addNewWBefore() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTrPrBaseImpl.WBEFORE$8);
            return target;
        }
    }
    
    @Override
    public void removeWBefore(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.WBEFORE$8, i);
        }
    }
    
    @Override
    public List<CTTblWidth> getWAfterList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class WAfterList extends AbstractList<CTTblWidth>
            {
                @Override
                public CTTblWidth get(final int i) {
                    return CTTrPrBaseImpl.this.getWAfterArray(i);
                }
                
                @Override
                public CTTblWidth set(final int i, final CTTblWidth o) {
                    final CTTblWidth old = CTTrPrBaseImpl.this.getWAfterArray(i);
                    CTTrPrBaseImpl.this.setWAfterArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTblWidth o) {
                    CTTrPrBaseImpl.this.insertNewWAfter(i).set(o);
                }
                
                @Override
                public CTTblWidth remove(final int i) {
                    final CTTblWidth old = CTTrPrBaseImpl.this.getWAfterArray(i);
                    CTTrPrBaseImpl.this.removeWAfter(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfWAfterArray();
                }
            }
            return new WAfterList();
        }
    }
    
    @Override
    public CTTblWidth[] getWAfterArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.WAFTER$10, new CTTblWidth[0]);
    }
    
    @Override
    public CTTblWidth getWAfterArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTrPrBaseImpl.WAFTER$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfWAfterArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.WAFTER$10);
        }
    }
    
    @Override
    public void setWAfterArray(final CTTblWidth[] wAfterArray) {
        this.check_orphaned();
        this.arraySetterHelper(wAfterArray, CTTrPrBaseImpl.WAFTER$10);
    }
    
    @Override
    public void setWAfterArray(final int i, final CTTblWidth wAfter) {
        this.generatedSetterHelperImpl(wAfter, CTTrPrBaseImpl.WAFTER$10, i, (short)2);
    }
    
    @Override
    public CTTblWidth insertNewWAfter(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().insert_element_user(CTTrPrBaseImpl.WAFTER$10, i);
            return target;
        }
    }
    
    @Override
    public CTTblWidth addNewWAfter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTrPrBaseImpl.WAFTER$10);
            return target;
        }
    }
    
    @Override
    public void removeWAfter(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.WAFTER$10, i);
        }
    }
    
    @Override
    public List<CTOnOff> getCantSplitList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CantSplitList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTTrPrBaseImpl.this.getCantSplitArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTTrPrBaseImpl.this.getCantSplitArray(i);
                    CTTrPrBaseImpl.this.setCantSplitArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTTrPrBaseImpl.this.insertNewCantSplit(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTTrPrBaseImpl.this.getCantSplitArray(i);
                    CTTrPrBaseImpl.this.removeCantSplit(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfCantSplitArray();
                }
            }
            return new CantSplitList();
        }
    }
    
    @Override
    public CTOnOff[] getCantSplitArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.CANTSPLIT$12, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getCantSplitArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTTrPrBaseImpl.CANTSPLIT$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCantSplitArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.CANTSPLIT$12);
        }
    }
    
    @Override
    public void setCantSplitArray(final CTOnOff[] cantSplitArray) {
        this.check_orphaned();
        this.arraySetterHelper(cantSplitArray, CTTrPrBaseImpl.CANTSPLIT$12);
    }
    
    @Override
    public void setCantSplitArray(final int i, final CTOnOff cantSplit) {
        this.generatedSetterHelperImpl(cantSplit, CTTrPrBaseImpl.CANTSPLIT$12, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewCantSplit(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTTrPrBaseImpl.CANTSPLIT$12, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewCantSplit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTTrPrBaseImpl.CANTSPLIT$12);
            return target;
        }
    }
    
    @Override
    public void removeCantSplit(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.CANTSPLIT$12, i);
        }
    }
    
    @Override
    public List<CTHeight> getTrHeightList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TrHeightList extends AbstractList<CTHeight>
            {
                @Override
                public CTHeight get(final int i) {
                    return CTTrPrBaseImpl.this.getTrHeightArray(i);
                }
                
                @Override
                public CTHeight set(final int i, final CTHeight o) {
                    final CTHeight old = CTTrPrBaseImpl.this.getTrHeightArray(i);
                    CTTrPrBaseImpl.this.setTrHeightArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHeight o) {
                    CTTrPrBaseImpl.this.insertNewTrHeight(i).set(o);
                }
                
                @Override
                public CTHeight remove(final int i) {
                    final CTHeight old = CTTrPrBaseImpl.this.getTrHeightArray(i);
                    CTTrPrBaseImpl.this.removeTrHeight(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfTrHeightArray();
                }
            }
            return new TrHeightList();
        }
    }
    
    @Override
    public CTHeight[] getTrHeightArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.TRHEIGHT$14, new CTHeight[0]);
    }
    
    @Override
    public CTHeight getTrHeightArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeight target = null;
            target = (CTHeight)this.get_store().find_element_user(CTTrPrBaseImpl.TRHEIGHT$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTrHeightArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.TRHEIGHT$14);
        }
    }
    
    @Override
    public void setTrHeightArray(final CTHeight[] trHeightArray) {
        this.check_orphaned();
        this.arraySetterHelper(trHeightArray, CTTrPrBaseImpl.TRHEIGHT$14);
    }
    
    @Override
    public void setTrHeightArray(final int i, final CTHeight trHeight) {
        this.generatedSetterHelperImpl(trHeight, CTTrPrBaseImpl.TRHEIGHT$14, i, (short)2);
    }
    
    @Override
    public CTHeight insertNewTrHeight(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeight target = null;
            target = (CTHeight)this.get_store().insert_element_user(CTTrPrBaseImpl.TRHEIGHT$14, i);
            return target;
        }
    }
    
    @Override
    public CTHeight addNewTrHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeight target = null;
            target = (CTHeight)this.get_store().add_element_user(CTTrPrBaseImpl.TRHEIGHT$14);
            return target;
        }
    }
    
    @Override
    public void removeTrHeight(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.TRHEIGHT$14, i);
        }
    }
    
    @Override
    public List<CTOnOff> getTblHeaderList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TblHeaderList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTTrPrBaseImpl.this.getTblHeaderArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTTrPrBaseImpl.this.getTblHeaderArray(i);
                    CTTrPrBaseImpl.this.setTblHeaderArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTTrPrBaseImpl.this.insertNewTblHeader(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTTrPrBaseImpl.this.getTblHeaderArray(i);
                    CTTrPrBaseImpl.this.removeTblHeader(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfTblHeaderArray();
                }
            }
            return new TblHeaderList();
        }
    }
    
    @Override
    public CTOnOff[] getTblHeaderArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.TBLHEADER$16, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getTblHeaderArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTTrPrBaseImpl.TBLHEADER$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTblHeaderArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.TBLHEADER$16);
        }
    }
    
    @Override
    public void setTblHeaderArray(final CTOnOff[] tblHeaderArray) {
        this.check_orphaned();
        this.arraySetterHelper(tblHeaderArray, CTTrPrBaseImpl.TBLHEADER$16);
    }
    
    @Override
    public void setTblHeaderArray(final int i, final CTOnOff tblHeader) {
        this.generatedSetterHelperImpl(tblHeader, CTTrPrBaseImpl.TBLHEADER$16, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewTblHeader(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTTrPrBaseImpl.TBLHEADER$16, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewTblHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTTrPrBaseImpl.TBLHEADER$16);
            return target;
        }
    }
    
    @Override
    public void removeTblHeader(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.TBLHEADER$16, i);
        }
    }
    
    @Override
    public List<CTTblWidth> getTblCellSpacingList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TblCellSpacingList extends AbstractList<CTTblWidth>
            {
                @Override
                public CTTblWidth get(final int i) {
                    return CTTrPrBaseImpl.this.getTblCellSpacingArray(i);
                }
                
                @Override
                public CTTblWidth set(final int i, final CTTblWidth o) {
                    final CTTblWidth old = CTTrPrBaseImpl.this.getTblCellSpacingArray(i);
                    CTTrPrBaseImpl.this.setTblCellSpacingArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTblWidth o) {
                    CTTrPrBaseImpl.this.insertNewTblCellSpacing(i).set(o);
                }
                
                @Override
                public CTTblWidth remove(final int i) {
                    final CTTblWidth old = CTTrPrBaseImpl.this.getTblCellSpacingArray(i);
                    CTTrPrBaseImpl.this.removeTblCellSpacing(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfTblCellSpacingArray();
                }
            }
            return new TblCellSpacingList();
        }
    }
    
    @Override
    public CTTblWidth[] getTblCellSpacingArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.TBLCELLSPACING$18, new CTTblWidth[0]);
    }
    
    @Override
    public CTTblWidth getTblCellSpacingArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().find_element_user(CTTrPrBaseImpl.TBLCELLSPACING$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTblCellSpacingArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.TBLCELLSPACING$18);
        }
    }
    
    @Override
    public void setTblCellSpacingArray(final CTTblWidth[] tblCellSpacingArray) {
        this.check_orphaned();
        this.arraySetterHelper(tblCellSpacingArray, CTTrPrBaseImpl.TBLCELLSPACING$18);
    }
    
    @Override
    public void setTblCellSpacingArray(final int i, final CTTblWidth tblCellSpacing) {
        this.generatedSetterHelperImpl(tblCellSpacing, CTTrPrBaseImpl.TBLCELLSPACING$18, i, (short)2);
    }
    
    @Override
    public CTTblWidth insertNewTblCellSpacing(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().insert_element_user(CTTrPrBaseImpl.TBLCELLSPACING$18, i);
            return target;
        }
    }
    
    @Override
    public CTTblWidth addNewTblCellSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblWidth target = null;
            target = (CTTblWidth)this.get_store().add_element_user(CTTrPrBaseImpl.TBLCELLSPACING$18);
            return target;
        }
    }
    
    @Override
    public void removeTblCellSpacing(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.TBLCELLSPACING$18, i);
        }
    }
    
    @Override
    public List<CTJcTable> getJcList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class JcList extends AbstractList<CTJcTable>
            {
                @Override
                public CTJcTable get(final int i) {
                    return CTTrPrBaseImpl.this.getJcArray(i);
                }
                
                @Override
                public CTJcTable set(final int i, final CTJcTable o) {
                    final CTJcTable old = CTTrPrBaseImpl.this.getJcArray(i);
                    CTTrPrBaseImpl.this.setJcArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTJcTable o) {
                    CTTrPrBaseImpl.this.insertNewJc(i).set(o);
                }
                
                @Override
                public CTJcTable remove(final int i) {
                    final CTJcTable old = CTTrPrBaseImpl.this.getJcArray(i);
                    CTTrPrBaseImpl.this.removeJc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfJcArray();
                }
            }
            return new JcList();
        }
    }
    
    @Override
    public CTJcTable[] getJcArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.JC$20, new CTJcTable[0]);
    }
    
    @Override
    public CTJcTable getJcArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJcTable target = null;
            target = (CTJcTable)this.get_store().find_element_user(CTTrPrBaseImpl.JC$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfJcArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.JC$20);
        }
    }
    
    @Override
    public void setJcArray(final CTJcTable[] jcArray) {
        this.check_orphaned();
        this.arraySetterHelper(jcArray, CTTrPrBaseImpl.JC$20);
    }
    
    @Override
    public void setJcArray(final int i, final CTJcTable jc) {
        this.generatedSetterHelperImpl(jc, CTTrPrBaseImpl.JC$20, i, (short)2);
    }
    
    @Override
    public CTJcTable insertNewJc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJcTable target = null;
            target = (CTJcTable)this.get_store().insert_element_user(CTTrPrBaseImpl.JC$20, i);
            return target;
        }
    }
    
    @Override
    public CTJcTable addNewJc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTJcTable target = null;
            target = (CTJcTable)this.get_store().add_element_user(CTTrPrBaseImpl.JC$20);
            return target;
        }
    }
    
    @Override
    public void removeJc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.JC$20, i);
        }
    }
    
    @Override
    public List<CTOnOff> getHiddenList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HiddenList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTTrPrBaseImpl.this.getHiddenArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTTrPrBaseImpl.this.getHiddenArray(i);
                    CTTrPrBaseImpl.this.setHiddenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTTrPrBaseImpl.this.insertNewHidden(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTTrPrBaseImpl.this.getHiddenArray(i);
                    CTTrPrBaseImpl.this.removeHidden(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTrPrBaseImpl.this.sizeOfHiddenArray();
                }
            }
            return new HiddenList();
        }
    }
    
    @Override
    public CTOnOff[] getHiddenArray() {
        return this.getXmlObjectArray(CTTrPrBaseImpl.HIDDEN$22, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getHiddenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTTrPrBaseImpl.HIDDEN$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHiddenArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTrPrBaseImpl.HIDDEN$22);
        }
    }
    
    @Override
    public void setHiddenArray(final CTOnOff[] hiddenArray) {
        this.check_orphaned();
        this.arraySetterHelper(hiddenArray, CTTrPrBaseImpl.HIDDEN$22);
    }
    
    @Override
    public void setHiddenArray(final int i, final CTOnOff hidden) {
        this.generatedSetterHelperImpl(hidden, CTTrPrBaseImpl.HIDDEN$22, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTTrPrBaseImpl.HIDDEN$22, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTTrPrBaseImpl.HIDDEN$22);
            return target;
        }
    }
    
    @Override
    public void removeHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTrPrBaseImpl.HIDDEN$22, i);
        }
    }
    
    static {
        CNFSTYLE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cnfStyle");
        DIVID$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "divId");
        GRIDBEFORE$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "gridBefore");
        GRIDAFTER$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "gridAfter");
        WBEFORE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "wBefore");
        WAFTER$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "wAfter");
        CANTSPLIT$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cantSplit");
        TRHEIGHT$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "trHeight");
        TBLHEADER$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblHeader");
        TBLCELLSPACING$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblCellSpacing");
        JC$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "jc");
        HIDDEN$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hidden");
    }
}
