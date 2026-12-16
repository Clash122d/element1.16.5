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
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurface3DChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSurface3DChartImpl extends XmlComplexContentImpl implements CTSurface3DChart
{
    private static final long serialVersionUID = 1L;
    private static final QName WIREFRAME$0;
    private static final QName SER$2;
    private static final QName BANDFMTS$4;
    private static final QName AXID$6;
    private static final QName EXTLST$8;
    
    public CTSurface3DChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBoolean getWireframe() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTSurface3DChartImpl.WIREFRAME$0, 0);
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
            return this.get_store().count_elements(CTSurface3DChartImpl.WIREFRAME$0) != 0;
        }
    }
    
    @Override
    public void setWireframe(final CTBoolean wireframe) {
        this.generatedSetterHelperImpl(wireframe, CTSurface3DChartImpl.WIREFRAME$0, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewWireframe() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTSurface3DChartImpl.WIREFRAME$0);
            return target;
        }
    }
    
    @Override
    public void unsetWireframe() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurface3DChartImpl.WIREFRAME$0, 0);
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
                    return CTSurface3DChartImpl.this.getSerArray(i);
                }
                
                @Override
                public CTSurfaceSer set(final int i, final CTSurfaceSer o) {
                    final CTSurfaceSer old = CTSurface3DChartImpl.this.getSerArray(i);
                    CTSurface3DChartImpl.this.setSerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSurfaceSer o) {
                    CTSurface3DChartImpl.this.insertNewSer(i).set(o);
                }
                
                @Override
                public CTSurfaceSer remove(final int i) {
                    final CTSurfaceSer old = CTSurface3DChartImpl.this.getSerArray(i);
                    CTSurface3DChartImpl.this.removeSer(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSurface3DChartImpl.this.sizeOfSerArray();
                }
            }
            return new SerList();
        }
    }
    
    @Override
    public CTSurfaceSer[] getSerArray() {
        return this.getXmlObjectArray(CTSurface3DChartImpl.SER$2, new CTSurfaceSer[0]);
    }
    
    @Override
    public CTSurfaceSer getSerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurfaceSer target = null;
            target = (CTSurfaceSer)this.get_store().find_element_user(CTSurface3DChartImpl.SER$2, i);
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
            return this.get_store().count_elements(CTSurface3DChartImpl.SER$2);
        }
    }
    
    @Override
    public void setSerArray(final CTSurfaceSer[] serArray) {
        this.check_orphaned();
        this.arraySetterHelper(serArray, CTSurface3DChartImpl.SER$2);
    }
    
    @Override
    public void setSerArray(final int i, final CTSurfaceSer ser) {
        this.generatedSetterHelperImpl(ser, CTSurface3DChartImpl.SER$2, i, (short)2);
    }
    
    @Override
    public CTSurfaceSer insertNewSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurfaceSer target = null;
            target = (CTSurfaceSer)this.get_store().insert_element_user(CTSurface3DChartImpl.SER$2, i);
            return target;
        }
    }
    
    @Override
    public CTSurfaceSer addNewSer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurfaceSer target = null;
            target = (CTSurfaceSer)this.get_store().add_element_user(CTSurface3DChartImpl.SER$2);
            return target;
        }
    }
    
    @Override
    public void removeSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurface3DChartImpl.SER$2, i);
        }
    }
    
    @Override
    public CTBandFmts getBandFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBandFmts target = null;
            target = (CTBandFmts)this.get_store().find_element_user(CTSurface3DChartImpl.BANDFMTS$4, 0);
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
            return this.get_store().count_elements(CTSurface3DChartImpl.BANDFMTS$4) != 0;
        }
    }
    
    @Override
    public void setBandFmts(final CTBandFmts bandFmts) {
        this.generatedSetterHelperImpl((XmlObject)bandFmts, CTSurface3DChartImpl.BANDFMTS$4, 0, (short)1);
    }
    
    @Override
    public CTBandFmts addNewBandFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBandFmts target = null;
            target = (CTBandFmts)this.get_store().add_element_user(CTSurface3DChartImpl.BANDFMTS$4);
            return target;
        }
    }
    
    @Override
    public void unsetBandFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurface3DChartImpl.BANDFMTS$4, 0);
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
                    return CTSurface3DChartImpl.this.getAxIdArray(i);
                }
                
                @Override
                public CTUnsignedInt set(final int i, final CTUnsignedInt o) {
                    final CTUnsignedInt old = CTSurface3DChartImpl.this.getAxIdArray(i);
                    CTSurface3DChartImpl.this.setAxIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnsignedInt o) {
                    CTSurface3DChartImpl.this.insertNewAxId(i).set(o);
                }
                
                @Override
                public CTUnsignedInt remove(final int i) {
                    final CTUnsignedInt old = CTSurface3DChartImpl.this.getAxIdArray(i);
                    CTSurface3DChartImpl.this.removeAxId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSurface3DChartImpl.this.sizeOfAxIdArray();
                }
            }
            return new AxIdList();
        }
    }
    
    @Override
    public CTUnsignedInt[] getAxIdArray() {
        return this.getXmlObjectArray(CTSurface3DChartImpl.AXID$6, new CTUnsignedInt[0]);
    }
    
    @Override
    public CTUnsignedInt getAxIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTSurface3DChartImpl.AXID$6, i);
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
            return this.get_store().count_elements(CTSurface3DChartImpl.AXID$6);
        }
    }
    
    @Override
    public void setAxIdArray(final CTUnsignedInt[] axIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(axIdArray, CTSurface3DChartImpl.AXID$6);
    }
    
    @Override
    public void setAxIdArray(final int i, final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTSurface3DChartImpl.AXID$6, i, (short)2);
    }
    
    @Override
    public CTUnsignedInt insertNewAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().insert_element_user(CTSurface3DChartImpl.AXID$6, i);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTSurface3DChartImpl.AXID$6);
            return target;
        }
    }
    
    @Override
    public void removeAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurface3DChartImpl.AXID$6, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSurface3DChartImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTSurface3DChartImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTSurface3DChartImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSurface3DChartImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurface3DChartImpl.EXTLST$8, 0);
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
