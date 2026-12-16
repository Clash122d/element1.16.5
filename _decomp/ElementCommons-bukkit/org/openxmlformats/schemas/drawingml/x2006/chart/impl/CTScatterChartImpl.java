// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScatterSer;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScatterStyle;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScatterChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTScatterChartImpl extends XmlComplexContentImpl implements CTScatterChart
{
    private static final long serialVersionUID = 1L;
    private static final QName SCATTERSTYLE$0;
    private static final QName VARYCOLORS$2;
    private static final QName SER$4;
    private static final QName DLBLS$6;
    private static final QName AXID$8;
    private static final QName EXTLST$10;
    
    public CTScatterChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTScatterStyle getScatterStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScatterStyle target = null;
            target = (CTScatterStyle)this.get_store().find_element_user(CTScatterChartImpl.SCATTERSTYLE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setScatterStyle(final CTScatterStyle scatterStyle) {
        this.generatedSetterHelperImpl(scatterStyle, CTScatterChartImpl.SCATTERSTYLE$0, 0, (short)1);
    }
    
    @Override
    public CTScatterStyle addNewScatterStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScatterStyle target = null;
            target = (CTScatterStyle)this.get_store().add_element_user(CTScatterChartImpl.SCATTERSTYLE$0);
            return target;
        }
    }
    
    @Override
    public CTBoolean getVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTScatterChartImpl.VARYCOLORS$2, 0);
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
            return this.get_store().count_elements(CTScatterChartImpl.VARYCOLORS$2) != 0;
        }
    }
    
    @Override
    public void setVaryColors(final CTBoolean varyColors) {
        this.generatedSetterHelperImpl(varyColors, CTScatterChartImpl.VARYCOLORS$2, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTScatterChartImpl.VARYCOLORS$2);
            return target;
        }
    }
    
    @Override
    public void unsetVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterChartImpl.VARYCOLORS$2, 0);
        }
    }
    
    @Override
    public List<CTScatterSer> getSerList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SerList extends AbstractList<CTScatterSer>
            {
                @Override
                public CTScatterSer get(final int i) {
                    return CTScatterChartImpl.this.getSerArray(i);
                }
                
                @Override
                public CTScatterSer set(final int i, final CTScatterSer o) {
                    final CTScatterSer old = CTScatterChartImpl.this.getSerArray(i);
                    CTScatterChartImpl.this.setSerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTScatterSer o) {
                    CTScatterChartImpl.this.insertNewSer(i).set(o);
                }
                
                @Override
                public CTScatterSer remove(final int i) {
                    final CTScatterSer old = CTScatterChartImpl.this.getSerArray(i);
                    CTScatterChartImpl.this.removeSer(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScatterChartImpl.this.sizeOfSerArray();
                }
            }
            return new SerList();
        }
    }
    
    @Override
    public CTScatterSer[] getSerArray() {
        return this.getXmlObjectArray(CTScatterChartImpl.SER$4, new CTScatterSer[0]);
    }
    
    @Override
    public CTScatterSer getSerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScatterSer target = null;
            target = (CTScatterSer)this.get_store().find_element_user(CTScatterChartImpl.SER$4, i);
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
            return this.get_store().count_elements(CTScatterChartImpl.SER$4);
        }
    }
    
    @Override
    public void setSerArray(final CTScatterSer[] serArray) {
        this.check_orphaned();
        this.arraySetterHelper(serArray, CTScatterChartImpl.SER$4);
    }
    
    @Override
    public void setSerArray(final int i, final CTScatterSer ser) {
        this.generatedSetterHelperImpl(ser, CTScatterChartImpl.SER$4, i, (short)2);
    }
    
    @Override
    public CTScatterSer insertNewSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScatterSer target = null;
            target = (CTScatterSer)this.get_store().insert_element_user(CTScatterChartImpl.SER$4, i);
            return target;
        }
    }
    
    @Override
    public CTScatterSer addNewSer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScatterSer target = null;
            target = (CTScatterSer)this.get_store().add_element_user(CTScatterChartImpl.SER$4);
            return target;
        }
    }
    
    @Override
    public void removeSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterChartImpl.SER$4, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTScatterChartImpl.DLBLS$6, 0);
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
            return this.get_store().count_elements(CTScatterChartImpl.DLBLS$6) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTScatterChartImpl.DLBLS$6, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTScatterChartImpl.DLBLS$6);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterChartImpl.DLBLS$6, 0);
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
                    return CTScatterChartImpl.this.getAxIdArray(i);
                }
                
                @Override
                public CTUnsignedInt set(final int i, final CTUnsignedInt o) {
                    final CTUnsignedInt old = CTScatterChartImpl.this.getAxIdArray(i);
                    CTScatterChartImpl.this.setAxIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnsignedInt o) {
                    CTScatterChartImpl.this.insertNewAxId(i).set(o);
                }
                
                @Override
                public CTUnsignedInt remove(final int i) {
                    final CTUnsignedInt old = CTScatterChartImpl.this.getAxIdArray(i);
                    CTScatterChartImpl.this.removeAxId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScatterChartImpl.this.sizeOfAxIdArray();
                }
            }
            return new AxIdList();
        }
    }
    
    @Override
    public CTUnsignedInt[] getAxIdArray() {
        return this.getXmlObjectArray(CTScatterChartImpl.AXID$8, new CTUnsignedInt[0]);
    }
    
    @Override
    public CTUnsignedInt getAxIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTScatterChartImpl.AXID$8, i);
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
            return this.get_store().count_elements(CTScatterChartImpl.AXID$8);
        }
    }
    
    @Override
    public void setAxIdArray(final CTUnsignedInt[] axIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(axIdArray, CTScatterChartImpl.AXID$8);
    }
    
    @Override
    public void setAxIdArray(final int i, final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTScatterChartImpl.AXID$8, i, (short)2);
    }
    
    @Override
    public CTUnsignedInt insertNewAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().insert_element_user(CTScatterChartImpl.AXID$8, i);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTScatterChartImpl.AXID$8);
            return target;
        }
    }
    
    @Override
    public void removeAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterChartImpl.AXID$8, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTScatterChartImpl.EXTLST$10, 0);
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
            return this.get_store().count_elements(CTScatterChartImpl.EXTLST$10) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTScatterChartImpl.EXTLST$10, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTScatterChartImpl.EXTLST$10);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScatterChartImpl.EXTLST$10, 0);
        }
    }
    
    static {
        SCATTERSTYLE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "scatterStyle");
        VARYCOLORS$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "varyColors");
        SER$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ser");
        DLBLS$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        AXID$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "axId");
        EXTLST$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
