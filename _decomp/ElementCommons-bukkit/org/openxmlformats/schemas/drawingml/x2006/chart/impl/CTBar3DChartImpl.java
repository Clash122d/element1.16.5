// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTShape;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTGapAmount;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBarSer;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBarGrouping;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBarDir;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBar3DChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBar3DChartImpl extends XmlComplexContentImpl implements CTBar3DChart
{
    private static final long serialVersionUID = 1L;
    private static final QName BARDIR$0;
    private static final QName GROUPING$2;
    private static final QName VARYCOLORS$4;
    private static final QName SER$6;
    private static final QName DLBLS$8;
    private static final QName GAPWIDTH$10;
    private static final QName GAPDEPTH$12;
    private static final QName SHAPE$14;
    private static final QName AXID$16;
    private static final QName EXTLST$18;
    
    public CTBar3DChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBarDir getBarDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarDir target = null;
            target = (CTBarDir)this.get_store().find_element_user(CTBar3DChartImpl.BARDIR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setBarDir(final CTBarDir barDir) {
        this.generatedSetterHelperImpl(barDir, CTBar3DChartImpl.BARDIR$0, 0, (short)1);
    }
    
    @Override
    public CTBarDir addNewBarDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarDir target = null;
            target = (CTBarDir)this.get_store().add_element_user(CTBar3DChartImpl.BARDIR$0);
            return target;
        }
    }
    
    @Override
    public CTBarGrouping getGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarGrouping target = null;
            target = (CTBarGrouping)this.get_store().find_element_user(CTBar3DChartImpl.GROUPING$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBar3DChartImpl.GROUPING$2) != 0;
        }
    }
    
    @Override
    public void setGrouping(final CTBarGrouping grouping) {
        this.generatedSetterHelperImpl(grouping, CTBar3DChartImpl.GROUPING$2, 0, (short)1);
    }
    
    @Override
    public CTBarGrouping addNewGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarGrouping target = null;
            target = (CTBarGrouping)this.get_store().add_element_user(CTBar3DChartImpl.GROUPING$2);
            return target;
        }
    }
    
    @Override
    public void unsetGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBar3DChartImpl.GROUPING$2, 0);
        }
    }
    
    @Override
    public CTBoolean getVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTBar3DChartImpl.VARYCOLORS$4, 0);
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
            return this.get_store().count_elements(CTBar3DChartImpl.VARYCOLORS$4) != 0;
        }
    }
    
    @Override
    public void setVaryColors(final CTBoolean varyColors) {
        this.generatedSetterHelperImpl(varyColors, CTBar3DChartImpl.VARYCOLORS$4, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTBar3DChartImpl.VARYCOLORS$4);
            return target;
        }
    }
    
    @Override
    public void unsetVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBar3DChartImpl.VARYCOLORS$4, 0);
        }
    }
    
    @Override
    public List<CTBarSer> getSerList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SerList extends AbstractList<CTBarSer>
            {
                @Override
                public CTBarSer get(final int i) {
                    return CTBar3DChartImpl.this.getSerArray(i);
                }
                
                @Override
                public CTBarSer set(final int i, final CTBarSer o) {
                    final CTBarSer old = CTBar3DChartImpl.this.getSerArray(i);
                    CTBar3DChartImpl.this.setSerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBarSer o) {
                    CTBar3DChartImpl.this.insertNewSer(i).set(o);
                }
                
                @Override
                public CTBarSer remove(final int i) {
                    final CTBarSer old = CTBar3DChartImpl.this.getSerArray(i);
                    CTBar3DChartImpl.this.removeSer(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBar3DChartImpl.this.sizeOfSerArray();
                }
            }
            return new SerList();
        }
    }
    
    @Override
    public CTBarSer[] getSerArray() {
        return this.getXmlObjectArray(CTBar3DChartImpl.SER$6, new CTBarSer[0]);
    }
    
    @Override
    public CTBarSer getSerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarSer target = null;
            target = (CTBarSer)this.get_store().find_element_user(CTBar3DChartImpl.SER$6, i);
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
            return this.get_store().count_elements(CTBar3DChartImpl.SER$6);
        }
    }
    
    @Override
    public void setSerArray(final CTBarSer[] serArray) {
        this.check_orphaned();
        this.arraySetterHelper(serArray, CTBar3DChartImpl.SER$6);
    }
    
    @Override
    public void setSerArray(final int i, final CTBarSer ser) {
        this.generatedSetterHelperImpl(ser, CTBar3DChartImpl.SER$6, i, (short)2);
    }
    
    @Override
    public CTBarSer insertNewSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarSer target = null;
            target = (CTBarSer)this.get_store().insert_element_user(CTBar3DChartImpl.SER$6, i);
            return target;
        }
    }
    
    @Override
    public CTBarSer addNewSer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarSer target = null;
            target = (CTBarSer)this.get_store().add_element_user(CTBar3DChartImpl.SER$6);
            return target;
        }
    }
    
    @Override
    public void removeSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBar3DChartImpl.SER$6, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTBar3DChartImpl.DLBLS$8, 0);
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
            return this.get_store().count_elements(CTBar3DChartImpl.DLBLS$8) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTBar3DChartImpl.DLBLS$8, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTBar3DChartImpl.DLBLS$8);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBar3DChartImpl.DLBLS$8, 0);
        }
    }
    
    @Override
    public CTGapAmount getGapWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGapAmount target = null;
            target = (CTGapAmount)this.get_store().find_element_user(CTBar3DChartImpl.GAPWIDTH$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGapWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBar3DChartImpl.GAPWIDTH$10) != 0;
        }
    }
    
    @Override
    public void setGapWidth(final CTGapAmount gapWidth) {
        this.generatedSetterHelperImpl(gapWidth, CTBar3DChartImpl.GAPWIDTH$10, 0, (short)1);
    }
    
    @Override
    public CTGapAmount addNewGapWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGapAmount target = null;
            target = (CTGapAmount)this.get_store().add_element_user(CTBar3DChartImpl.GAPWIDTH$10);
            return target;
        }
    }
    
    @Override
    public void unsetGapWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBar3DChartImpl.GAPWIDTH$10, 0);
        }
    }
    
    @Override
    public CTGapAmount getGapDepth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGapAmount target = null;
            target = (CTGapAmount)this.get_store().find_element_user(CTBar3DChartImpl.GAPDEPTH$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGapDepth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBar3DChartImpl.GAPDEPTH$12) != 0;
        }
    }
    
    @Override
    public void setGapDepth(final CTGapAmount gapDepth) {
        this.generatedSetterHelperImpl(gapDepth, CTBar3DChartImpl.GAPDEPTH$12, 0, (short)1);
    }
    
    @Override
    public CTGapAmount addNewGapDepth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGapAmount target = null;
            target = (CTGapAmount)this.get_store().add_element_user(CTBar3DChartImpl.GAPDEPTH$12);
            return target;
        }
    }
    
    @Override
    public void unsetGapDepth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBar3DChartImpl.GAPDEPTH$12, 0);
        }
    }
    
    @Override
    public CTShape getShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().find_element_user(CTBar3DChartImpl.SHAPE$14, 0);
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
            return this.get_store().count_elements(CTBar3DChartImpl.SHAPE$14) != 0;
        }
    }
    
    @Override
    public void setShape(final CTShape shape) {
        this.generatedSetterHelperImpl(shape, CTBar3DChartImpl.SHAPE$14, 0, (short)1);
    }
    
    @Override
    public CTShape addNewShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().add_element_user(CTBar3DChartImpl.SHAPE$14);
            return target;
        }
    }
    
    @Override
    public void unsetShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBar3DChartImpl.SHAPE$14, 0);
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
                    return CTBar3DChartImpl.this.getAxIdArray(i);
                }
                
                @Override
                public CTUnsignedInt set(final int i, final CTUnsignedInt o) {
                    final CTUnsignedInt old = CTBar3DChartImpl.this.getAxIdArray(i);
                    CTBar3DChartImpl.this.setAxIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnsignedInt o) {
                    CTBar3DChartImpl.this.insertNewAxId(i).set(o);
                }
                
                @Override
                public CTUnsignedInt remove(final int i) {
                    final CTUnsignedInt old = CTBar3DChartImpl.this.getAxIdArray(i);
                    CTBar3DChartImpl.this.removeAxId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBar3DChartImpl.this.sizeOfAxIdArray();
                }
            }
            return new AxIdList();
        }
    }
    
    @Override
    public CTUnsignedInt[] getAxIdArray() {
        return this.getXmlObjectArray(CTBar3DChartImpl.AXID$16, new CTUnsignedInt[0]);
    }
    
    @Override
    public CTUnsignedInt getAxIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTBar3DChartImpl.AXID$16, i);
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
            return this.get_store().count_elements(CTBar3DChartImpl.AXID$16);
        }
    }
    
    @Override
    public void setAxIdArray(final CTUnsignedInt[] axIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(axIdArray, CTBar3DChartImpl.AXID$16);
    }
    
    @Override
    public void setAxIdArray(final int i, final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTBar3DChartImpl.AXID$16, i, (short)2);
    }
    
    @Override
    public CTUnsignedInt insertNewAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().insert_element_user(CTBar3DChartImpl.AXID$16, i);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTBar3DChartImpl.AXID$16);
            return target;
        }
    }
    
    @Override
    public void removeAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBar3DChartImpl.AXID$16, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTBar3DChartImpl.EXTLST$18, 0);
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
            return this.get_store().count_elements(CTBar3DChartImpl.EXTLST$18) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTBar3DChartImpl.EXTLST$18, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTBar3DChartImpl.EXTLST$18);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBar3DChartImpl.EXTLST$18, 0);
        }
    }
    
    static {
        BARDIR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "barDir");
        GROUPING$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "grouping");
        VARYCOLORS$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "varyColors");
        SER$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ser");
        DLBLS$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        GAPWIDTH$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "gapWidth");
        GAPDEPTH$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "gapDepth");
        SHAPE$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "shape");
        AXID$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "axId");
        EXTLST$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
