// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTErrBars;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTrendline;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDPt;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPictureOptions;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSerTx;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAreaSer;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAreaSerImpl extends XmlComplexContentImpl implements CTAreaSer
{
    private static final long serialVersionUID = 1L;
    private static final QName IDX$0;
    private static final QName ORDER$2;
    private static final QName TX$4;
    private static final QName SPPR$6;
    private static final QName PICTUREOPTIONS$8;
    private static final QName DPT$10;
    private static final QName DLBLS$12;
    private static final QName TRENDLINE$14;
    private static final QName ERRBARS$16;
    private static final QName CAT$18;
    private static final QName VAL$20;
    private static final QName EXTLST$22;
    
    public CTAreaSerImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTAreaSerImpl.IDX$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setIdx(final CTUnsignedInt idx) {
        this.generatedSetterHelperImpl(idx, CTAreaSerImpl.IDX$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTAreaSerImpl.IDX$0);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt getOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTAreaSerImpl.ORDER$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setOrder(final CTUnsignedInt order) {
        this.generatedSetterHelperImpl(order, CTAreaSerImpl.ORDER$2, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTAreaSerImpl.ORDER$2);
            return target;
        }
    }
    
    @Override
    public CTSerTx getTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().find_element_user(CTAreaSerImpl.TX$4, 0);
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
            return this.get_store().count_elements(CTAreaSerImpl.TX$4) != 0;
        }
    }
    
    @Override
    public void setTx(final CTSerTx tx) {
        this.generatedSetterHelperImpl(tx, CTAreaSerImpl.TX$4, 0, (short)1);
    }
    
    @Override
    public CTSerTx addNewTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().add_element_user(CTAreaSerImpl.TX$4);
            return target;
        }
    }
    
    @Override
    public void unsetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.TX$4, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTAreaSerImpl.SPPR$6, 0);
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
            return this.get_store().count_elements(CTAreaSerImpl.SPPR$6) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTAreaSerImpl.SPPR$6, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTAreaSerImpl.SPPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.SPPR$6, 0);
        }
    }
    
    @Override
    public CTPictureOptions getPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureOptions target = null;
            target = (CTPictureOptions)this.get_store().find_element_user(CTAreaSerImpl.PICTUREOPTIONS$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAreaSerImpl.PICTUREOPTIONS$8) != 0;
        }
    }
    
    @Override
    public void setPictureOptions(final CTPictureOptions pictureOptions) {
        this.generatedSetterHelperImpl((XmlObject)pictureOptions, CTAreaSerImpl.PICTUREOPTIONS$8, 0, (short)1);
    }
    
    @Override
    public CTPictureOptions addNewPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureOptions target = null;
            target = (CTPictureOptions)this.get_store().add_element_user(CTAreaSerImpl.PICTUREOPTIONS$8);
            return target;
        }
    }
    
    @Override
    public void unsetPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.PICTUREOPTIONS$8, 0);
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
                    return CTAreaSerImpl.this.getDPtArray(i);
                }
                
                @Override
                public CTDPt set(final int i, final CTDPt o) {
                    final CTDPt old = CTAreaSerImpl.this.getDPtArray(i);
                    CTAreaSerImpl.this.setDPtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDPt o) {
                    CTAreaSerImpl.this.insertNewDPt(i).set((XmlObject)o);
                }
                
                @Override
                public CTDPt remove(final int i) {
                    final CTDPt old = CTAreaSerImpl.this.getDPtArray(i);
                    CTAreaSerImpl.this.removeDPt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTAreaSerImpl.this.sizeOfDPtArray();
                }
            }
            return new DPtList();
        }
    }
    
    @Override
    public CTDPt[] getDPtArray() {
        return this.getXmlObjectArray(CTAreaSerImpl.DPT$10, new CTDPt[0]);
    }
    
    @Override
    public CTDPt getDPtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().find_element_user(CTAreaSerImpl.DPT$10, i);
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
            return this.get_store().count_elements(CTAreaSerImpl.DPT$10);
        }
    }
    
    @Override
    public void setDPtArray(final CTDPt[] dPtArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])dPtArray, CTAreaSerImpl.DPT$10);
    }
    
    @Override
    public void setDPtArray(final int i, final CTDPt dPt) {
        this.generatedSetterHelperImpl((XmlObject)dPt, CTAreaSerImpl.DPT$10, i, (short)2);
    }
    
    @Override
    public CTDPt insertNewDPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().insert_element_user(CTAreaSerImpl.DPT$10, i);
            return target;
        }
    }
    
    @Override
    public CTDPt addNewDPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().add_element_user(CTAreaSerImpl.DPT$10);
            return target;
        }
    }
    
    @Override
    public void removeDPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.DPT$10, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTAreaSerImpl.DLBLS$12, 0);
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
            return this.get_store().count_elements(CTAreaSerImpl.DLBLS$12) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTAreaSerImpl.DLBLS$12, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTAreaSerImpl.DLBLS$12);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.DLBLS$12, 0);
        }
    }
    
    @Override
    public List<CTTrendline> getTrendlineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TrendlineList extends AbstractList<CTTrendline>
            {
                @Override
                public CTTrendline get(final int i) {
                    return CTAreaSerImpl.this.getTrendlineArray(i);
                }
                
                @Override
                public CTTrendline set(final int i, final CTTrendline o) {
                    final CTTrendline old = CTAreaSerImpl.this.getTrendlineArray(i);
                    CTAreaSerImpl.this.setTrendlineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrendline o) {
                    CTAreaSerImpl.this.insertNewTrendline(i).set((XmlObject)o);
                }
                
                @Override
                public CTTrendline remove(final int i) {
                    final CTTrendline old = CTAreaSerImpl.this.getTrendlineArray(i);
                    CTAreaSerImpl.this.removeTrendline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTAreaSerImpl.this.sizeOfTrendlineArray();
                }
            }
            return new TrendlineList();
        }
    }
    
    @Override
    public CTTrendline[] getTrendlineArray() {
        return this.getXmlObjectArray(CTAreaSerImpl.TRENDLINE$14, new CTTrendline[0]);
    }
    
    @Override
    public CTTrendline getTrendlineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrendline target = null;
            target = (CTTrendline)this.get_store().find_element_user(CTAreaSerImpl.TRENDLINE$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTrendlineArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAreaSerImpl.TRENDLINE$14);
        }
    }
    
    @Override
    public void setTrendlineArray(final CTTrendline[] trendlineArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])trendlineArray, CTAreaSerImpl.TRENDLINE$14);
    }
    
    @Override
    public void setTrendlineArray(final int i, final CTTrendline trendline) {
        this.generatedSetterHelperImpl((XmlObject)trendline, CTAreaSerImpl.TRENDLINE$14, i, (short)2);
    }
    
    @Override
    public CTTrendline insertNewTrendline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrendline target = null;
            target = (CTTrendline)this.get_store().insert_element_user(CTAreaSerImpl.TRENDLINE$14, i);
            return target;
        }
    }
    
    @Override
    public CTTrendline addNewTrendline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrendline target = null;
            target = (CTTrendline)this.get_store().add_element_user(CTAreaSerImpl.TRENDLINE$14);
            return target;
        }
    }
    
    @Override
    public void removeTrendline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.TRENDLINE$14, i);
        }
    }
    
    @Override
    public List<CTErrBars> getErrBarsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ErrBarsList extends AbstractList<CTErrBars>
            {
                @Override
                public CTErrBars get(final int i) {
                    return CTAreaSerImpl.this.getErrBarsArray(i);
                }
                
                @Override
                public CTErrBars set(final int i, final CTErrBars o) {
                    final CTErrBars old = CTAreaSerImpl.this.getErrBarsArray(i);
                    CTAreaSerImpl.this.setErrBarsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTErrBars o) {
                    CTAreaSerImpl.this.insertNewErrBars(i).set(o);
                }
                
                @Override
                public CTErrBars remove(final int i) {
                    final CTErrBars old = CTAreaSerImpl.this.getErrBarsArray(i);
                    CTAreaSerImpl.this.removeErrBars(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTAreaSerImpl.this.sizeOfErrBarsArray();
                }
            }
            return new ErrBarsList();
        }
    }
    
    @Override
    public CTErrBars[] getErrBarsArray() {
        return this.getXmlObjectArray(CTAreaSerImpl.ERRBARS$16, new CTErrBars[0]);
    }
    
    @Override
    public CTErrBars getErrBarsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBars target = null;
            target = (CTErrBars)this.get_store().find_element_user(CTAreaSerImpl.ERRBARS$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfErrBarsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAreaSerImpl.ERRBARS$16);
        }
    }
    
    @Override
    public void setErrBarsArray(final CTErrBars[] errBarsArray) {
        this.check_orphaned();
        this.arraySetterHelper(errBarsArray, CTAreaSerImpl.ERRBARS$16);
    }
    
    @Override
    public void setErrBarsArray(final int i, final CTErrBars errBars) {
        this.generatedSetterHelperImpl(errBars, CTAreaSerImpl.ERRBARS$16, i, (short)2);
    }
    
    @Override
    public CTErrBars insertNewErrBars(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBars target = null;
            target = (CTErrBars)this.get_store().insert_element_user(CTAreaSerImpl.ERRBARS$16, i);
            return target;
        }
    }
    
    @Override
    public CTErrBars addNewErrBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBars target = null;
            target = (CTErrBars)this.get_store().add_element_user(CTAreaSerImpl.ERRBARS$16);
            return target;
        }
    }
    
    @Override
    public void removeErrBars(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.ERRBARS$16, i);
        }
    }
    
    @Override
    public CTAxDataSource getCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().find_element_user(CTAreaSerImpl.CAT$18, 0);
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
            return this.get_store().count_elements(CTAreaSerImpl.CAT$18) != 0;
        }
    }
    
    @Override
    public void setCat(final CTAxDataSource cat) {
        this.generatedSetterHelperImpl(cat, CTAreaSerImpl.CAT$18, 0, (short)1);
    }
    
    @Override
    public CTAxDataSource addNewCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().add_element_user(CTAreaSerImpl.CAT$18);
            return target;
        }
    }
    
    @Override
    public void unsetCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.CAT$18, 0);
        }
    }
    
    @Override
    public CTNumDataSource getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().find_element_user(CTAreaSerImpl.VAL$20, 0);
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
            return this.get_store().count_elements(CTAreaSerImpl.VAL$20) != 0;
        }
    }
    
    @Override
    public void setVal(final CTNumDataSource val) {
        this.generatedSetterHelperImpl(val, CTAreaSerImpl.VAL$20, 0, (short)1);
    }
    
    @Override
    public CTNumDataSource addNewVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().add_element_user(CTAreaSerImpl.VAL$20);
            return target;
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.VAL$20, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTAreaSerImpl.EXTLST$22, 0);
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
            return this.get_store().count_elements(CTAreaSerImpl.EXTLST$22) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTAreaSerImpl.EXTLST$22, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTAreaSerImpl.EXTLST$22);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAreaSerImpl.EXTLST$22, 0);
        }
    }
    
    static {
        IDX$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "idx");
        ORDER$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "order");
        TX$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "tx");
        SPPR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        PICTUREOPTIONS$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pictureOptions");
        DPT$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dPt");
        DLBLS$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        TRENDLINE$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "trendline");
        ERRBARS$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "errBars");
        CAT$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "cat");
        VAL$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "val");
        EXTLST$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
