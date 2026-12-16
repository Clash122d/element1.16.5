// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRadarSer;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRadarStyle;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRadarChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRadarChartImpl extends XmlComplexContentImpl implements CTRadarChart
{
    private static final long serialVersionUID = 1L;
    private static final QName RADARSTYLE$0;
    private static final QName VARYCOLORS$2;
    private static final QName SER$4;
    private static final QName DLBLS$6;
    private static final QName AXID$8;
    private static final QName EXTLST$10;
    
    public CTRadarChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRadarStyle getRadarStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRadarStyle target = null;
            target = (CTRadarStyle)this.get_store().find_element_user(CTRadarChartImpl.RADARSTYLE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setRadarStyle(final CTRadarStyle radarStyle) {
        this.generatedSetterHelperImpl(radarStyle, CTRadarChartImpl.RADARSTYLE$0, 0, (short)1);
    }
    
    @Override
    public CTRadarStyle addNewRadarStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRadarStyle target = null;
            target = (CTRadarStyle)this.get_store().add_element_user(CTRadarChartImpl.RADARSTYLE$0);
            return target;
        }
    }
    
    @Override
    public CTBoolean getVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTRadarChartImpl.VARYCOLORS$2, 0);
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
            return this.get_store().count_elements(CTRadarChartImpl.VARYCOLORS$2) != 0;
        }
    }
    
    @Override
    public void setVaryColors(final CTBoolean varyColors) {
        this.generatedSetterHelperImpl(varyColors, CTRadarChartImpl.VARYCOLORS$2, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTRadarChartImpl.VARYCOLORS$2);
            return target;
        }
    }
    
    @Override
    public void unsetVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRadarChartImpl.VARYCOLORS$2, 0);
        }
    }
    
    @Override
    public List<CTRadarSer> getSerList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SerList extends AbstractList<CTRadarSer>
            {
                @Override
                public CTRadarSer get(final int i) {
                    return CTRadarChartImpl.this.getSerArray(i);
                }
                
                @Override
                public CTRadarSer set(final int i, final CTRadarSer o) {
                    final CTRadarSer old = CTRadarChartImpl.this.getSerArray(i);
                    CTRadarChartImpl.this.setSerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRadarSer o) {
                    CTRadarChartImpl.this.insertNewSer(i).set(o);
                }
                
                @Override
                public CTRadarSer remove(final int i) {
                    final CTRadarSer old = CTRadarChartImpl.this.getSerArray(i);
                    CTRadarChartImpl.this.removeSer(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRadarChartImpl.this.sizeOfSerArray();
                }
            }
            return new SerList();
        }
    }
    
    @Override
    public CTRadarSer[] getSerArray() {
        return this.getXmlObjectArray(CTRadarChartImpl.SER$4, new CTRadarSer[0]);
    }
    
    @Override
    public CTRadarSer getSerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRadarSer target = null;
            target = (CTRadarSer)this.get_store().find_element_user(CTRadarChartImpl.SER$4, i);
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
            return this.get_store().count_elements(CTRadarChartImpl.SER$4);
        }
    }
    
    @Override
    public void setSerArray(final CTRadarSer[] serArray) {
        this.check_orphaned();
        this.arraySetterHelper(serArray, CTRadarChartImpl.SER$4);
    }
    
    @Override
    public void setSerArray(final int i, final CTRadarSer ser) {
        this.generatedSetterHelperImpl(ser, CTRadarChartImpl.SER$4, i, (short)2);
    }
    
    @Override
    public CTRadarSer insertNewSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRadarSer target = null;
            target = (CTRadarSer)this.get_store().insert_element_user(CTRadarChartImpl.SER$4, i);
            return target;
        }
    }
    
    @Override
    public CTRadarSer addNewSer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRadarSer target = null;
            target = (CTRadarSer)this.get_store().add_element_user(CTRadarChartImpl.SER$4);
            return target;
        }
    }
    
    @Override
    public void removeSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRadarChartImpl.SER$4, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTRadarChartImpl.DLBLS$6, 0);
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
            return this.get_store().count_elements(CTRadarChartImpl.DLBLS$6) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTRadarChartImpl.DLBLS$6, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTRadarChartImpl.DLBLS$6);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRadarChartImpl.DLBLS$6, 0);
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
                    return CTRadarChartImpl.this.getAxIdArray(i);
                }
                
                @Override
                public CTUnsignedInt set(final int i, final CTUnsignedInt o) {
                    final CTUnsignedInt old = CTRadarChartImpl.this.getAxIdArray(i);
                    CTRadarChartImpl.this.setAxIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnsignedInt o) {
                    CTRadarChartImpl.this.insertNewAxId(i).set(o);
                }
                
                @Override
                public CTUnsignedInt remove(final int i) {
                    final CTUnsignedInt old = CTRadarChartImpl.this.getAxIdArray(i);
                    CTRadarChartImpl.this.removeAxId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRadarChartImpl.this.sizeOfAxIdArray();
                }
            }
            return new AxIdList();
        }
    }
    
    @Override
    public CTUnsignedInt[] getAxIdArray() {
        return this.getXmlObjectArray(CTRadarChartImpl.AXID$8, new CTUnsignedInt[0]);
    }
    
    @Override
    public CTUnsignedInt getAxIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTRadarChartImpl.AXID$8, i);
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
            return this.get_store().count_elements(CTRadarChartImpl.AXID$8);
        }
    }
    
    @Override
    public void setAxIdArray(final CTUnsignedInt[] axIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(axIdArray, CTRadarChartImpl.AXID$8);
    }
    
    @Override
    public void setAxIdArray(final int i, final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTRadarChartImpl.AXID$8, i, (short)2);
    }
    
    @Override
    public CTUnsignedInt insertNewAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().insert_element_user(CTRadarChartImpl.AXID$8, i);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTRadarChartImpl.AXID$8);
            return target;
        }
    }
    
    @Override
    public void removeAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRadarChartImpl.AXID$8, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTRadarChartImpl.EXTLST$10, 0);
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
            return this.get_store().count_elements(CTRadarChartImpl.EXTLST$10) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTRadarChartImpl.EXTLST$10, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTRadarChartImpl.EXTLST$10);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRadarChartImpl.EXTLST$10, 0);
        }
    }
    
    static {
        RADARSTYLE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "radarStyle");
        VARYCOLORS$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "varyColors");
        SER$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ser");
        DLBLS$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        AXID$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "axId");
        EXTLST$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
