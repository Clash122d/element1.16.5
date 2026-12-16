// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTShape;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTErrBars;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTrendline;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDPt;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPictureOptions;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSerTx;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBarSer;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBarSerImpl extends XmlComplexContentImpl implements CTBarSer
{
    private static final long serialVersionUID = 1L;
    private static final QName IDX$0;
    private static final QName ORDER$2;
    private static final QName TX$4;
    private static final QName SPPR$6;
    private static final QName INVERTIFNEGATIVE$8;
    private static final QName PICTUREOPTIONS$10;
    private static final QName DPT$12;
    private static final QName DLBLS$14;
    private static final QName TRENDLINE$16;
    private static final QName ERRBARS$18;
    private static final QName CAT$20;
    private static final QName VAL$22;
    private static final QName SHAPE$24;
    private static final QName EXTLST$26;
    
    public CTBarSerImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTBarSerImpl.IDX$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setIdx(final CTUnsignedInt idx) {
        this.generatedSetterHelperImpl(idx, CTBarSerImpl.IDX$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTBarSerImpl.IDX$0);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt getOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTBarSerImpl.ORDER$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setOrder(final CTUnsignedInt order) {
        this.generatedSetterHelperImpl(order, CTBarSerImpl.ORDER$2, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTBarSerImpl.ORDER$2);
            return target;
        }
    }
    
    @Override
    public CTSerTx getTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().find_element_user(CTBarSerImpl.TX$4, 0);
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
            return this.get_store().count_elements(CTBarSerImpl.TX$4) != 0;
        }
    }
    
    @Override
    public void setTx(final CTSerTx tx) {
        this.generatedSetterHelperImpl(tx, CTBarSerImpl.TX$4, 0, (short)1);
    }
    
    @Override
    public CTSerTx addNewTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().add_element_user(CTBarSerImpl.TX$4);
            return target;
        }
    }
    
    @Override
    public void unsetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.TX$4, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTBarSerImpl.SPPR$6, 0);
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
            return this.get_store().count_elements(CTBarSerImpl.SPPR$6) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTBarSerImpl.SPPR$6, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTBarSerImpl.SPPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.SPPR$6, 0);
        }
    }
    
    @Override
    public CTBoolean getInvertIfNegative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTBarSerImpl.INVERTIFNEGATIVE$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInvertIfNegative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBarSerImpl.INVERTIFNEGATIVE$8) != 0;
        }
    }
    
    @Override
    public void setInvertIfNegative(final CTBoolean invertIfNegative) {
        this.generatedSetterHelperImpl(invertIfNegative, CTBarSerImpl.INVERTIFNEGATIVE$8, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewInvertIfNegative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTBarSerImpl.INVERTIFNEGATIVE$8);
            return target;
        }
    }
    
    @Override
    public void unsetInvertIfNegative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.INVERTIFNEGATIVE$8, 0);
        }
    }
    
    @Override
    public CTPictureOptions getPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureOptions target = null;
            target = (CTPictureOptions)this.get_store().find_element_user(CTBarSerImpl.PICTUREOPTIONS$10, 0);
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
            return this.get_store().count_elements(CTBarSerImpl.PICTUREOPTIONS$10) != 0;
        }
    }
    
    @Override
    public void setPictureOptions(final CTPictureOptions pictureOptions) {
        this.generatedSetterHelperImpl((XmlObject)pictureOptions, CTBarSerImpl.PICTUREOPTIONS$10, 0, (short)1);
    }
    
    @Override
    public CTPictureOptions addNewPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureOptions target = null;
            target = (CTPictureOptions)this.get_store().add_element_user(CTBarSerImpl.PICTUREOPTIONS$10);
            return target;
        }
    }
    
    @Override
    public void unsetPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.PICTUREOPTIONS$10, 0);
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
                    return CTBarSerImpl.this.getDPtArray(i);
                }
                
                @Override
                public CTDPt set(final int i, final CTDPt o) {
                    final CTDPt old = CTBarSerImpl.this.getDPtArray(i);
                    CTBarSerImpl.this.setDPtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDPt o) {
                    CTBarSerImpl.this.insertNewDPt(i).set((XmlObject)o);
                }
                
                @Override
                public CTDPt remove(final int i) {
                    final CTDPt old = CTBarSerImpl.this.getDPtArray(i);
                    CTBarSerImpl.this.removeDPt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBarSerImpl.this.sizeOfDPtArray();
                }
            }
            return new DPtList();
        }
    }
    
    @Override
    public CTDPt[] getDPtArray() {
        return this.getXmlObjectArray(CTBarSerImpl.DPT$12, new CTDPt[0]);
    }
    
    @Override
    public CTDPt getDPtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().find_element_user(CTBarSerImpl.DPT$12, i);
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
            return this.get_store().count_elements(CTBarSerImpl.DPT$12);
        }
    }
    
    @Override
    public void setDPtArray(final CTDPt[] dPtArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])dPtArray, CTBarSerImpl.DPT$12);
    }
    
    @Override
    public void setDPtArray(final int i, final CTDPt dPt) {
        this.generatedSetterHelperImpl((XmlObject)dPt, CTBarSerImpl.DPT$12, i, (short)2);
    }
    
    @Override
    public CTDPt insertNewDPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().insert_element_user(CTBarSerImpl.DPT$12, i);
            return target;
        }
    }
    
    @Override
    public CTDPt addNewDPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().add_element_user(CTBarSerImpl.DPT$12);
            return target;
        }
    }
    
    @Override
    public void removeDPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.DPT$12, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTBarSerImpl.DLBLS$14, 0);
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
            return this.get_store().count_elements(CTBarSerImpl.DLBLS$14) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTBarSerImpl.DLBLS$14, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTBarSerImpl.DLBLS$14);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.DLBLS$14, 0);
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
                    return CTBarSerImpl.this.getTrendlineArray(i);
                }
                
                @Override
                public CTTrendline set(final int i, final CTTrendline o) {
                    final CTTrendline old = CTBarSerImpl.this.getTrendlineArray(i);
                    CTBarSerImpl.this.setTrendlineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrendline o) {
                    CTBarSerImpl.this.insertNewTrendline(i).set((XmlObject)o);
                }
                
                @Override
                public CTTrendline remove(final int i) {
                    final CTTrendline old = CTBarSerImpl.this.getTrendlineArray(i);
                    CTBarSerImpl.this.removeTrendline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBarSerImpl.this.sizeOfTrendlineArray();
                }
            }
            return new TrendlineList();
        }
    }
    
    @Override
    public CTTrendline[] getTrendlineArray() {
        return this.getXmlObjectArray(CTBarSerImpl.TRENDLINE$16, new CTTrendline[0]);
    }
    
    @Override
    public CTTrendline getTrendlineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrendline target = null;
            target = (CTTrendline)this.get_store().find_element_user(CTBarSerImpl.TRENDLINE$16, i);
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
            return this.get_store().count_elements(CTBarSerImpl.TRENDLINE$16);
        }
    }
    
    @Override
    public void setTrendlineArray(final CTTrendline[] trendlineArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])trendlineArray, CTBarSerImpl.TRENDLINE$16);
    }
    
    @Override
    public void setTrendlineArray(final int i, final CTTrendline trendline) {
        this.generatedSetterHelperImpl((XmlObject)trendline, CTBarSerImpl.TRENDLINE$16, i, (short)2);
    }
    
    @Override
    public CTTrendline insertNewTrendline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrendline target = null;
            target = (CTTrendline)this.get_store().insert_element_user(CTBarSerImpl.TRENDLINE$16, i);
            return target;
        }
    }
    
    @Override
    public CTTrendline addNewTrendline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrendline target = null;
            target = (CTTrendline)this.get_store().add_element_user(CTBarSerImpl.TRENDLINE$16);
            return target;
        }
    }
    
    @Override
    public void removeTrendline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.TRENDLINE$16, i);
        }
    }
    
    @Override
    public CTErrBars getErrBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBars target = null;
            target = (CTErrBars)this.get_store().find_element_user(CTBarSerImpl.ERRBARS$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetErrBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBarSerImpl.ERRBARS$18) != 0;
        }
    }
    
    @Override
    public void setErrBars(final CTErrBars errBars) {
        this.generatedSetterHelperImpl(errBars, CTBarSerImpl.ERRBARS$18, 0, (short)1);
    }
    
    @Override
    public CTErrBars addNewErrBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBars target = null;
            target = (CTErrBars)this.get_store().add_element_user(CTBarSerImpl.ERRBARS$18);
            return target;
        }
    }
    
    @Override
    public void unsetErrBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.ERRBARS$18, 0);
        }
    }
    
    @Override
    public CTAxDataSource getCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().find_element_user(CTBarSerImpl.CAT$20, 0);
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
            return this.get_store().count_elements(CTBarSerImpl.CAT$20) != 0;
        }
    }
    
    @Override
    public void setCat(final CTAxDataSource cat) {
        this.generatedSetterHelperImpl(cat, CTBarSerImpl.CAT$20, 0, (short)1);
    }
    
    @Override
    public CTAxDataSource addNewCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().add_element_user(CTBarSerImpl.CAT$20);
            return target;
        }
    }
    
    @Override
    public void unsetCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.CAT$20, 0);
        }
    }
    
    @Override
    public CTNumDataSource getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().find_element_user(CTBarSerImpl.VAL$22, 0);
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
            return this.get_store().count_elements(CTBarSerImpl.VAL$22) != 0;
        }
    }
    
    @Override
    public void setVal(final CTNumDataSource val) {
        this.generatedSetterHelperImpl(val, CTBarSerImpl.VAL$22, 0, (short)1);
    }
    
    @Override
    public CTNumDataSource addNewVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().add_element_user(CTBarSerImpl.VAL$22);
            return target;
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.VAL$22, 0);
        }
    }
    
    @Override
    public CTShape getShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().find_element_user(CTBarSerImpl.SHAPE$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBarSerImpl.SHAPE$24) != 0;
        }
    }
    
    @Override
    public void setShape(final CTShape shape) {
        this.generatedSetterHelperImpl(shape, CTBarSerImpl.SHAPE$24, 0, (short)1);
    }
    
    @Override
    public CTShape addNewShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().add_element_user(CTBarSerImpl.SHAPE$24);
            return target;
        }
    }
    
    @Override
    public void unsetShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.SHAPE$24, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTBarSerImpl.EXTLST$26, 0);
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
            return this.get_store().count_elements(CTBarSerImpl.EXTLST$26) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTBarSerImpl.EXTLST$26, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTBarSerImpl.EXTLST$26);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarSerImpl.EXTLST$26, 0);
        }
    }
    
    static {
        IDX$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "idx");
        ORDER$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "order");
        TX$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "tx");
        SPPR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        INVERTIFNEGATIVE$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "invertIfNegative");
        PICTUREOPTIONS$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pictureOptions");
        DPT$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dPt");
        DLBLS$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        TRENDLINE$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "trendline");
        ERRBARS$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "errBars");
        CAT$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "cat");
        VAL$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "val");
        SHAPE$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "shape");
        EXTLST$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
