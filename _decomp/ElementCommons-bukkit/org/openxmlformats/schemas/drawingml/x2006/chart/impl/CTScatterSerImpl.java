// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTErrBars;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTrendline;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDPt;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTMarker;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSerTx;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScatterSer;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTScatterSerImpl extends XmlComplexContentImpl implements CTScatterSer
{
    private static final long serialVersionUID = 1L;
    private static final QName IDX$0;
    private static final QName ORDER$2;
    private static final QName TX$4;
    private static final QName SPPR$6;
    private static final QName MARKER$8;
    private static final QName DPT$10;
    private static final QName DLBLS$12;
    private static final QName TRENDLINE$14;
    private static final QName ERRBARS$16;
    private static final QName XVAL$18;
    private static final QName YVAL$20;
    private static final QName SMOOTH$22;
    private static final QName EXTLST$24;
    
    public CTScatterSerImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTScatterSerImpl.IDX$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setIdx(final CTUnsignedInt idx) {
        this.generatedSetterHelperImpl(idx, CTScatterSerImpl.IDX$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTScatterSerImpl.IDX$0);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt getOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTScatterSerImpl.ORDER$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setOrder(final CTUnsignedInt order) {
        this.generatedSetterHelperImpl(order, CTScatterSerImpl.ORDER$2, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTScatterSerImpl.ORDER$2);
            return target;
        }
    }
    
    @Override
    public CTSerTx getTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().find_element_user(CTScatterSerImpl.TX$4, 0);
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
            return this.get_store().count_elements(CTScatterSerImpl.TX$4) != 0;
        }
    }
    
    @Override
    public void setTx(final CTSerTx tx) {
        this.generatedSetterHelperImpl(tx, CTScatterSerImpl.TX$4, 0, (short)1);
    }
    
    @Override
    public CTSerTx addNewTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().add_element_user(CTScatterSerImpl.TX$4);
            return target;
        }
    }
    
    @Override
    public void unsetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.TX$4, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTScatterSerImpl.SPPR$6, 0);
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
            return this.get_store().count_elements(CTScatterSerImpl.SPPR$6) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTScatterSerImpl.SPPR$6, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTScatterSerImpl.SPPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.SPPR$6, 0);
        }
    }
    
    @Override
    public CTMarker getMarker() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarker target = null;
            target = (CTMarker)this.get_store().find_element_user(CTScatterSerImpl.MARKER$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMarker() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScatterSerImpl.MARKER$8) != 0;
        }
    }
    
    @Override
    public void setMarker(final CTMarker marker) {
        this.generatedSetterHelperImpl(marker, CTScatterSerImpl.MARKER$8, 0, (short)1);
    }
    
    @Override
    public CTMarker addNewMarker() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarker target = null;
            target = (CTMarker)this.get_store().add_element_user(CTScatterSerImpl.MARKER$8);
            return target;
        }
    }
    
    @Override
    public void unsetMarker() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.MARKER$8, 0);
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
                    return CTScatterSerImpl.this.getDPtArray(i);
                }
                
                @Override
                public CTDPt set(final int i, final CTDPt o) {
                    final CTDPt old = CTScatterSerImpl.this.getDPtArray(i);
                    CTScatterSerImpl.this.setDPtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDPt o) {
                    CTScatterSerImpl.this.insertNewDPt(i).set((XmlObject)o);
                }
                
                @Override
                public CTDPt remove(final int i) {
                    final CTDPt old = CTScatterSerImpl.this.getDPtArray(i);
                    CTScatterSerImpl.this.removeDPt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScatterSerImpl.this.sizeOfDPtArray();
                }
            }
            return new DPtList();
        }
    }
    
    @Override
    public CTDPt[] getDPtArray() {
        return this.getXmlObjectArray(CTScatterSerImpl.DPT$10, new CTDPt[0]);
    }
    
    @Override
    public CTDPt getDPtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().find_element_user(CTScatterSerImpl.DPT$10, i);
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
            return this.get_store().count_elements(CTScatterSerImpl.DPT$10);
        }
    }
    
    @Override
    public void setDPtArray(final CTDPt[] dPtArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])dPtArray, CTScatterSerImpl.DPT$10);
    }
    
    @Override
    public void setDPtArray(final int i, final CTDPt dPt) {
        this.generatedSetterHelperImpl((XmlObject)dPt, CTScatterSerImpl.DPT$10, i, (short)2);
    }
    
    @Override
    public CTDPt insertNewDPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().insert_element_user(CTScatterSerImpl.DPT$10, i);
            return target;
        }
    }
    
    @Override
    public CTDPt addNewDPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDPt target = null;
            target = (CTDPt)this.get_store().add_element_user(CTScatterSerImpl.DPT$10);
            return target;
        }
    }
    
    @Override
    public void removeDPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.DPT$10, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTScatterSerImpl.DLBLS$12, 0);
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
            return this.get_store().count_elements(CTScatterSerImpl.DLBLS$12) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTScatterSerImpl.DLBLS$12, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTScatterSerImpl.DLBLS$12);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.DLBLS$12, 0);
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
                    return CTScatterSerImpl.this.getTrendlineArray(i);
                }
                
                @Override
                public CTTrendline set(final int i, final CTTrendline o) {
                    final CTTrendline old = CTScatterSerImpl.this.getTrendlineArray(i);
                    CTScatterSerImpl.this.setTrendlineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTrendline o) {
                    CTScatterSerImpl.this.insertNewTrendline(i).set((XmlObject)o);
                }
                
                @Override
                public CTTrendline remove(final int i) {
                    final CTTrendline old = CTScatterSerImpl.this.getTrendlineArray(i);
                    CTScatterSerImpl.this.removeTrendline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScatterSerImpl.this.sizeOfTrendlineArray();
                }
            }
            return new TrendlineList();
        }
    }
    
    @Override
    public CTTrendline[] getTrendlineArray() {
        return this.getXmlObjectArray(CTScatterSerImpl.TRENDLINE$14, new CTTrendline[0]);
    }
    
    @Override
    public CTTrendline getTrendlineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrendline target = null;
            target = (CTTrendline)this.get_store().find_element_user(CTScatterSerImpl.TRENDLINE$14, i);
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
            return this.get_store().count_elements(CTScatterSerImpl.TRENDLINE$14);
        }
    }
    
    @Override
    public void setTrendlineArray(final CTTrendline[] trendlineArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])trendlineArray, CTScatterSerImpl.TRENDLINE$14);
    }
    
    @Override
    public void setTrendlineArray(final int i, final CTTrendline trendline) {
        this.generatedSetterHelperImpl((XmlObject)trendline, CTScatterSerImpl.TRENDLINE$14, i, (short)2);
    }
    
    @Override
    public CTTrendline insertNewTrendline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrendline target = null;
            target = (CTTrendline)this.get_store().insert_element_user(CTScatterSerImpl.TRENDLINE$14, i);
            return target;
        }
    }
    
    @Override
    public CTTrendline addNewTrendline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrendline target = null;
            target = (CTTrendline)this.get_store().add_element_user(CTScatterSerImpl.TRENDLINE$14);
            return target;
        }
    }
    
    @Override
    public void removeTrendline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.TRENDLINE$14, i);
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
                    return CTScatterSerImpl.this.getErrBarsArray(i);
                }
                
                @Override
                public CTErrBars set(final int i, final CTErrBars o) {
                    final CTErrBars old = CTScatterSerImpl.this.getErrBarsArray(i);
                    CTScatterSerImpl.this.setErrBarsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTErrBars o) {
                    CTScatterSerImpl.this.insertNewErrBars(i).set(o);
                }
                
                @Override
                public CTErrBars remove(final int i) {
                    final CTErrBars old = CTScatterSerImpl.this.getErrBarsArray(i);
                    CTScatterSerImpl.this.removeErrBars(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScatterSerImpl.this.sizeOfErrBarsArray();
                }
            }
            return new ErrBarsList();
        }
    }
    
    @Override
    public CTErrBars[] getErrBarsArray() {
        return this.getXmlObjectArray(CTScatterSerImpl.ERRBARS$16, new CTErrBars[0]);
    }
    
    @Override
    public CTErrBars getErrBarsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBars target = null;
            target = (CTErrBars)this.get_store().find_element_user(CTScatterSerImpl.ERRBARS$16, i);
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
            return this.get_store().count_elements(CTScatterSerImpl.ERRBARS$16);
        }
    }
    
    @Override
    public void setErrBarsArray(final CTErrBars[] errBarsArray) {
        this.check_orphaned();
        this.arraySetterHelper(errBarsArray, CTScatterSerImpl.ERRBARS$16);
    }
    
    @Override
    public void setErrBarsArray(final int i, final CTErrBars errBars) {
        this.generatedSetterHelperImpl(errBars, CTScatterSerImpl.ERRBARS$16, i, (short)2);
    }
    
    @Override
    public CTErrBars insertNewErrBars(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBars target = null;
            target = (CTErrBars)this.get_store().insert_element_user(CTScatterSerImpl.ERRBARS$16, i);
            return target;
        }
    }
    
    @Override
    public CTErrBars addNewErrBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBars target = null;
            target = (CTErrBars)this.get_store().add_element_user(CTScatterSerImpl.ERRBARS$16);
            return target;
        }
    }
    
    @Override
    public void removeErrBars(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.ERRBARS$16, i);
        }
    }
    
    @Override
    public CTAxDataSource getXVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().find_element_user(CTScatterSerImpl.XVAL$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetXVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScatterSerImpl.XVAL$18) != 0;
        }
    }
    
    @Override
    public void setXVal(final CTAxDataSource xVal) {
        this.generatedSetterHelperImpl(xVal, CTScatterSerImpl.XVAL$18, 0, (short)1);
    }
    
    @Override
    public CTAxDataSource addNewXVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().add_element_user(CTScatterSerImpl.XVAL$18);
            return target;
        }
    }
    
    @Override
    public void unsetXVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.XVAL$18, 0);
        }
    }
    
    @Override
    public CTNumDataSource getYVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().find_element_user(CTScatterSerImpl.YVAL$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetYVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScatterSerImpl.YVAL$20) != 0;
        }
    }
    
    @Override
    public void setYVal(final CTNumDataSource yVal) {
        this.generatedSetterHelperImpl(yVal, CTScatterSerImpl.YVAL$20, 0, (short)1);
    }
    
    @Override
    public CTNumDataSource addNewYVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().add_element_user(CTScatterSerImpl.YVAL$20);
            return target;
        }
    }
    
    @Override
    public void unsetYVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.YVAL$20, 0);
        }
    }
    
    @Override
    public CTBoolean getSmooth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTScatterSerImpl.SMOOTH$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSmooth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScatterSerImpl.SMOOTH$22) != 0;
        }
    }
    
    @Override
    public void setSmooth(final CTBoolean smooth) {
        this.generatedSetterHelperImpl(smooth, CTScatterSerImpl.SMOOTH$22, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewSmooth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTScatterSerImpl.SMOOTH$22);
            return target;
        }
    }
    
    @Override
    public void unsetSmooth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.SMOOTH$22, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTScatterSerImpl.EXTLST$24, 0);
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
            return this.get_store().count_elements(CTScatterSerImpl.EXTLST$24) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTScatterSerImpl.EXTLST$24, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTScatterSerImpl.EXTLST$24);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterSerImpl.EXTLST$24, 0);
        }
    }
    
    static {
        IDX$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "idx");
        ORDER$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "order");
        TX$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "tx");
        SPPR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        MARKER$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "marker");
        DPT$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dPt");
        DLBLS$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        TRENDLINE$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "trendline");
        ERRBARS$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "errBars");
        XVAL$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "xVal");
        YVAL$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "yVal");
        SMOOTH$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "smooth");
        EXTLST$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
