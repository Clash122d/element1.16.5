// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBandFmts;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurfaceSer;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurfaceChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSurfaceChartImpl extends XmlComplexContentImpl implements CTSurfaceChart
{
    private static final long serialVersionUID = 1L;
    private static final QName WIREFRAME$0;
    private static final QName SER$2;
    private static final QName BANDFMTS$4;
    private static final QName AXID$6;
    private static final QName EXTLST$8;
    
    public CTSurfaceChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBoolean getWireframe() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTSurfaceChartImpl.WIREFRAME$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWireframe() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSurfaceChartImpl.WIREFRAME$0) != 0;
        }
    }
    
    @Override
    public void setWireframe(final CTBoolean wireframe) {
        this.generatedSetterHelperImpl(wireframe, CTSurfaceChartImpl.WIREFRAME$0, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewWireframe() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTSurfaceChartImpl.WIREFRAME$0);
            return target;
        }
    }
    
    @Override
    public void unsetWireframe() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceChartImpl.WIREFRAME$0, 0);
        }
    }
    
    @Override
    public List<CTSurfaceSer> getSerList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SerList extends AbstractList<CTSurfaceSer>
            {
                @Override
                public CTSurfaceSer get(final int i) {
                    return CTSurfaceChartImpl.this.getSerArray(i);
                }
                
                @Override
                public CTSurfaceSer set(final int i, final CTSurfaceSer o) {
                    final CTSurfaceSer old = CTSurfaceChartImpl.this.getSerArray(i);
                    CTSurfaceChartImpl.this.setSerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSurfaceSer o) {
                    CTSurfaceChartImpl.this.insertNewSer(i).set(o);
                }
                
                @Override
                public CTSurfaceSer remove(final int i) {
                    final CTSurfaceSer old = CTSurfaceChartImpl.this.getSerArray(i);
                    CTSurfaceChartImpl.this.removeSer(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSurfaceChartImpl.this.sizeOfSerArray();
                }
            }
            return new SerList();
        }
    }
    
    @Override
    public CTSurfaceSer[] getSerArray() {
        return this.getXmlObjectArray(CTSurfaceChartImpl.SER$2, new CTSurfaceSer[0]);
    }
    
    @Override
    public CTSurfaceSer getSerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurfaceSer target = null;
            target = (CTSurfaceSer)this.get_store().find_element_user(CTSurfaceChartImpl.SER$2, i);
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
            return this.get_store().count_elements(CTSurfaceChartImpl.SER$2);
        }
    }
    
    @Override
    public void setSerArray(final CTSurfaceSer[] serArray) {
        this.check_orphaned();
        this.arraySetterHelper(serArray, CTSurfaceChartImpl.SER$2);
    }
    
    @Override
    public void setSerArray(final int i, final CTSurfaceSer ser) {
        this.generatedSetterHelperImpl(ser, CTSurfaceChartImpl.SER$2, i, (short)2);
    }
    
    @Override
    public CTSurfaceSer insertNewSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurfaceSer target = null;
            target = (CTSurfaceSer)this.get_store().insert_element_user(CTSurfaceChartImpl.SER$2, i);
            return target;
        }
    }
    
    @Override
    public CTSurfaceSer addNewSer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurfaceSer target = null;
            target = (CTSurfaceSer)this.get_store().add_element_user(CTSurfaceChartImpl.SER$2);
            return target;
        }
    }
    
    @Override
    public void removeSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceChartImpl.SER$2, i);
        }
    }
    
    @Override
    public CTBandFmts getBandFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBandFmts target = null;
            target = (CTBandFmts)this.get_store().find_element_user(CTSurfaceChartImpl.BANDFMTS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBandFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSurfaceChartImpl.BANDFMTS$4) != 0;
        }
    }
    
    @Override
    public void setBandFmts(final CTBandFmts bandFmts) {
        this.generatedSetterHelperImpl((XmlObject)bandFmts, CTSurfaceChartImpl.BANDFMTS$4, 0, (short)1);
    }
    
    @Override
    public CTBandFmts addNewBandFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBandFmts target = null;
            target = (CTBandFmts)this.get_store().add_element_user(CTSurfaceChartImpl.BANDFMTS$4);
            return target;
        }
    }
    
    @Override
    public void unsetBandFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceChartImpl.BANDFMTS$4, 0);
        }
    }
    
    @Override
    public List<CTUnsignedInt> getAxIdList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AxIdList extends AbstractList<CTUnsignedInt>
            {
                @Override
                public CTUnsignedInt get(final int i) {
                    return CTSurfaceChartImpl.this.getAxIdArray(i);
                }
                
                @Override
                public CTUnsignedInt set(final int i, final CTUnsignedInt o) {
                    final CTUnsignedInt old = CTSurfaceChartImpl.this.getAxIdArray(i);
                    CTSurfaceChartImpl.this.setAxIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnsignedInt o) {
                    CTSurfaceChartImpl.this.insertNewAxId(i).set(o);
                }
                
                @Override
                public CTUnsignedInt remove(final int i) {
                    final CTUnsignedInt old = CTSurfaceChartImpl.this.getAxIdArray(i);
                    CTSurfaceChartImpl.this.removeAxId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSurfaceChartImpl.this.sizeOfAxIdArray();
                }
            }
            return new AxIdList();
        }
    }
    
    @Override
    public CTUnsignedInt[] getAxIdArray() {
        return this.getXmlObjectArray(CTSurfaceChartImpl.AXID$6, new CTUnsignedInt[0]);
    }
    
    @Override
    public CTUnsignedInt getAxIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTSurfaceChartImpl.AXID$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAxIdArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSurfaceChartImpl.AXID$6);
        }
    }
    
    @Override
    public void setAxIdArray(final CTUnsignedInt[] axIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(axIdArray, CTSurfaceChartImpl.AXID$6);
    }
    
    @Override
    public void setAxIdArray(final int i, final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTSurfaceChartImpl.AXID$6, i, (short)2);
    }
    
    @Override
    public CTUnsignedInt insertNewAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().insert_element_user(CTSurfaceChartImpl.AXID$6, i);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTSurfaceChartImpl.AXID$6);
            return target;
        }
    }
    
    @Override
    public void removeAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceChartImpl.AXID$6, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSurfaceChartImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTSurfaceChartImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTSurfaceChartImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSurfaceChartImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceChartImpl.EXTLST$8, 0);
        }
    }
    
    static {
        WIREFRAME$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "wireframe");
        SER$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ser");
        BANDFMTS$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "bandFmts");
        AXID$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "axId");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
