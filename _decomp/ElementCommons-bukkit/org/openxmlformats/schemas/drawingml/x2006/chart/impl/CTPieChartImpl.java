// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTFirstSliceAng;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPieSer;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPieChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPieChartImpl extends XmlComplexContentImpl implements CTPieChart
{
    private static final long serialVersionUID = 1L;
    private static final QName VARYCOLORS$0;
    private static final QName SER$2;
    private static final QName DLBLS$4;
    private static final QName FIRSTSLICEANG$6;
    private static final QName EXTLST$8;
    
    public CTPieChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBoolean getVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTPieChartImpl.VARYCOLORS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieChartImpl.VARYCOLORS$0) != 0;
        }
    }
    
    @Override
    public void setVaryColors(final CTBoolean varyColors) {
        this.generatedSetterHelperImpl(varyColors, CTPieChartImpl.VARYCOLORS$0, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTPieChartImpl.VARYCOLORS$0);
            return target;
        }
    }
    
    @Override
    public void unsetVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieChartImpl.VARYCOLORS$0, 0);
        }
    }
    
    @Override
    public List<CTPieSer> getSerList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SerList extends AbstractList<CTPieSer>
            {
                @Override
                public CTPieSer get(final int i) {
                    return CTPieChartImpl.this.getSerArray(i);
                }
                
                @Override
                public CTPieSer set(final int i, final CTPieSer o) {
                    final CTPieSer old = CTPieChartImpl.this.getSerArray(i);
                    CTPieChartImpl.this.setSerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPieSer o) {
                    CTPieChartImpl.this.insertNewSer(i).set(o);
                }
                
                @Override
                public CTPieSer remove(final int i) {
                    final CTPieSer old = CTPieChartImpl.this.getSerArray(i);
                    CTPieChartImpl.this.removeSer(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPieChartImpl.this.sizeOfSerArray();
                }
            }
            return new SerList();
        }
    }
    
    @Override
    public CTPieSer[] getSerArray() {
        return this.getXmlObjectArray(CTPieChartImpl.SER$2, new CTPieSer[0]);
    }
    
    @Override
    public CTPieSer getSerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPieSer target = null;
            target = (CTPieSer)this.get_store().find_element_user(CTPieChartImpl.SER$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSerArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieChartImpl.SER$2);
        }
    }
    
    @Override
    public void setSerArray(final CTPieSer[] serArray) {
        this.check_orphaned();
        this.arraySetterHelper(serArray, CTPieChartImpl.SER$2);
    }
    
    @Override
    public void setSerArray(final int i, final CTPieSer ser) {
        this.generatedSetterHelperImpl(ser, CTPieChartImpl.SER$2, i, (short)2);
    }
    
    @Override
    public CTPieSer insertNewSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPieSer target = null;
            target = (CTPieSer)this.get_store().insert_element_user(CTPieChartImpl.SER$2, i);
            return target;
        }
    }
    
    @Override
    public CTPieSer addNewSer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPieSer target = null;
            target = (CTPieSer)this.get_store().add_element_user(CTPieChartImpl.SER$2);
            return target;
        }
    }
    
    @Override
    public void removeSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieChartImpl.SER$2, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTPieChartImpl.DLBLS$4, 0);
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
            return this.get_store().count_elements(CTPieChartImpl.DLBLS$4) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTPieChartImpl.DLBLS$4, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTPieChartImpl.DLBLS$4);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieChartImpl.DLBLS$4, 0);
        }
    }
    
    @Override
    public CTFirstSliceAng getFirstSliceAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFirstSliceAng target = null;
            target = (CTFirstSliceAng)this.get_store().find_element_user(CTPieChartImpl.FIRSTSLICEANG$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstSliceAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPieChartImpl.FIRSTSLICEANG$6) != 0;
        }
    }
    
    @Override
    public void setFirstSliceAng(final CTFirstSliceAng firstSliceAng) {
        this.generatedSetterHelperImpl(firstSliceAng, CTPieChartImpl.FIRSTSLICEANG$6, 0, (short)1);
    }
    
    @Override
    public CTFirstSliceAng addNewFirstSliceAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFirstSliceAng target = null;
            target = (CTFirstSliceAng)this.get_store().add_element_user(CTPieChartImpl.FIRSTSLICEANG$6);
            return target;
        }
    }
    
    @Override
    public void unsetFirstSliceAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieChartImpl.FIRSTSLICEANG$6, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTPieChartImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTPieChartImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTPieChartImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTPieChartImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPieChartImpl.EXTLST$8, 0);
        }
    }
    
    static {
        VARYCOLORS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "varyColors");
        SER$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ser");
        DLBLS$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        FIRSTSLICEANG$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "firstSliceAng");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
