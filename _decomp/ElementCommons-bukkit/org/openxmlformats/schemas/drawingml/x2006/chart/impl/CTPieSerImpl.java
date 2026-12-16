// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDPt;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSerTx;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPieSer;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPieSerImpl extends XmlComplexContentImpl implements CTPieSer
{
    private static final long serialVersionUID = 1L;
    private static final QName IDX$0;
    private static final QName ORDER$2;
    private static final QName TX$4;
    private static final QName SPPR$6;
    private static final QName EXPLOSION$8;
    private static final QName DPT$10;
    private static final QName DLBLS$12;
    private static final QName CAT$14;
    private static final QName VAL$16;
    private static final QName EXTLST$18;
    
    public CTPieSerImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTPieSerImpl.IDX$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setIdx(final CTUnsignedInt idx) {
        this.generatedSetterHelperImpl(idx, CTPieSerImpl.IDX$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTPieSerImpl.IDX$0);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt getOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTPieSerImpl.ORDER$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setOrder(final CTUnsignedInt order) {
        this.generatedSetterHelperImpl(order, CTPieSerImpl.ORDER$2, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTPieSerImpl.ORDER$2);
            return target;
        }
    }
    
    @Override
    public CTSerTx getTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().find_element_user(CTPieSerImpl.TX$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieSerImpl.TX$4) != 0;
        }
    }
    
    @Override
    public void setTx(final CTSerTx tx) {
        this.generatedSetterHelperImpl(tx, CTPieSerImpl.TX$4, 0, (short)1);
    }
    
    @Override
    public CTSerTx addNewTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().add_element_user(CTPieSerImpl.TX$4);
            return target;
        }
    }
    
    @Override
    public void unsetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieSerImpl.TX$4, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTPieSerImpl.SPPR$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieSerImpl.SPPR$6) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTPieSerImpl.SPPR$6, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTPieSerImpl.SPPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieSerImpl.SPPR$6, 0);
        }
    }
    
    @Override
    public CTUnsignedInt getExplosion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTPieSerImpl.EXPLOSION$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExplosion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieSerImpl.EXPLOSION$8) != 0;
        }
    }
    
    @Override
    public void setExplosion(final CTUnsignedInt explosion) {
        this.generatedSetterHelperImpl(explosion, CTPieSerImpl.EXPLOSION$8, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewExplosion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTPieSerImpl.EXPLOSION$8);
            return target;
        }
    }
    
    @Override
    public void unsetExplosion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieSerImpl.EXPLOSION$8, 0);
        }
    }
    
    @Override
    public List<CTDPt> getDPtList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DPtList extends AbstractList<CTDPt>
            {
                @Override
                public CTDPt get(final int i) {
                    return CTPieSerImpl.this.getDPtArray(i);
                }
                
                @Override
                public CTDPt set(final int i, final CTDPt o) {
                    final CTDPt old = CTPieSerImpl.this.getDPtArray(i);
                    CTPieSerImpl.this.setDPtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDPt o) {
                    CTPieSerImpl.this.insertNewDPt(i).set((XmlObject)o);
                }
                
                @Override
                public CTDPt remove(final int i) {
                    final CTDPt old = CTPieSerImpl.this.getDPtArray(i);
                    CTPieSerImpl.this.removeDPt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPieSerImpl.this.sizeOfDPtArray();
                }
            }
            return new DPtList();
        }
    }
    
    @Override
    public CTDPt[] getDPtArray() {
        return this.getXmlObjectArray(CTPieSerImpl.DPT$10, new CTDPt[0]);
    }
    
    @Override
    public CTDPt getDPtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().find_element_user(CTPieSerImpl.DPT$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDPtArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieSerImpl.DPT$10);
        }
    }
    
    @Override
    public void setDPtArray(final CTDPt[] dPtArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])dPtArray, CTPieSerImpl.DPT$10);
    }
    
    @Override
    public void setDPtArray(final int i, final CTDPt dPt) {
        this.generatedSetterHelperImpl((XmlObject)dPt, CTPieSerImpl.DPT$10, i, (short)2);
    }
    
    @Override
    public CTDPt insertNewDPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().insert_element_user(CTPieSerImpl.DPT$10, i);
            return target;
        }
    }
    
    @Override
    public CTDPt addNewDPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().add_element_user(CTPieSerImpl.DPT$10);
            return target;
        }
    }
    
    @Override
    public void removeDPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieSerImpl.DPT$10, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTPieSerImpl.DLBLS$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieSerImpl.DLBLS$12) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTPieSerImpl.DLBLS$12, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTPieSerImpl.DLBLS$12);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieSerImpl.DLBLS$12, 0);
        }
    }
    
    @Override
    public CTAxDataSource getCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().find_element_user(CTPieSerImpl.CAT$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieSerImpl.CAT$14) != 0;
        }
    }
    
    @Override
    public void setCat(final CTAxDataSource cat) {
        this.generatedSetterHelperImpl(cat, CTPieSerImpl.CAT$14, 0, (short)1);
    }
    
    @Override
    public CTAxDataSource addNewCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().add_element_user(CTPieSerImpl.CAT$14);
            return target;
        }
    }
    
    @Override
    public void unsetCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieSerImpl.CAT$14, 0);
        }
    }
    
    @Override
    public CTNumDataSource getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().find_element_user(CTPieSerImpl.VAL$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieSerImpl.VAL$16) != 0;
        }
    }
    
    @Override
    public void setVal(final CTNumDataSource val) {
        this.generatedSetterHelperImpl(val, CTPieSerImpl.VAL$16, 0, (short)1);
    }
    
    @Override
    public CTNumDataSource addNewVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().add_element_user(CTPieSerImpl.VAL$16);
            return target;
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieSerImpl.VAL$16, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTPieSerImpl.EXTLST$18, 0);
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
            return this.get_store().count_elements(CTPieSerImpl.EXTLST$18) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTPieSerImpl.EXTLST$18, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTPieSerImpl.EXTLST$18);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieSerImpl.EXTLST$18, 0);
        }
    }
    
    static {
        IDX$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "idx");
        ORDER$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "order");
        TX$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "tx");
        SPPR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        EXPLOSION$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "explosion");
        DPT$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dPt");
        DLBLS$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        CAT$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "cat");
        VAL$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "val");
        EXTLST$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
