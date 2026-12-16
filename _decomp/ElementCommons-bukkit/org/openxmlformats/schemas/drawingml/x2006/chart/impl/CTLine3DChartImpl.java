// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTGapAmount;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChartLines;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLineSer;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTGrouping;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLine3DChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLine3DChartImpl extends XmlComplexContentImpl implements CTLine3DChart
{
    private static final long serialVersionUID = 1L;
    private static final QName GROUPING$0;
    private static final QName VARYCOLORS$2;
    private static final QName SER$4;
    private static final QName DLBLS$6;
    private static final QName DROPLINES$8;
    private static final QName GAPDEPTH$10;
    private static final QName AXID$12;
    private static final QName EXTLST$14;
    
    public CTLine3DChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGrouping getGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrouping target = null;
            target = (CTGrouping)this.get_store().find_element_user(CTLine3DChartImpl.GROUPING$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setGrouping(final CTGrouping grouping) {
        this.generatedSetterHelperImpl(grouping, CTLine3DChartImpl.GROUPING$0, 0, (short)1);
    }
    
    @Override
    public CTGrouping addNewGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrouping target = null;
            target = (CTGrouping)this.get_store().add_element_user(CTLine3DChartImpl.GROUPING$0);
            return target;
        }
    }
    
    @Override
    public CTBoolean getVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTLine3DChartImpl.VARYCOLORS$2, 0);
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
            return this.get_store().count_elements(CTLine3DChartImpl.VARYCOLORS$2) != 0;
        }
    }
    
    @Override
    public void setVaryColors(final CTBoolean varyColors) {
        this.generatedSetterHelperImpl(varyColors, CTLine3DChartImpl.VARYCOLORS$2, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTLine3DChartImpl.VARYCOLORS$2);
            return target;
        }
    }
    
    @Override
    public void unsetVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLine3DChartImpl.VARYCOLORS$2, 0);
        }
    }
    
    @Override
    public List<CTLineSer> getSerList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SerList extends AbstractList<CTLineSer>
            {
                @Override
                public CTLineSer get(final int i) {
                    return CTLine3DChartImpl.this.getSerArray(i);
                }
                
                @Override
                public CTLineSer set(final int i, final CTLineSer o) {
                    final CTLineSer old = CTLine3DChartImpl.this.getSerArray(i);
                    CTLine3DChartImpl.this.setSerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLineSer o) {
                    CTLine3DChartImpl.this.insertNewSer(i).set(o);
                }
                
                @Override
                public CTLineSer remove(final int i) {
                    final CTLineSer old = CTLine3DChartImpl.this.getSerArray(i);
                    CTLine3DChartImpl.this.removeSer(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTLine3DChartImpl.this.sizeOfSerArray();
                }
            }
            return new SerList();
        }
    }
    
    @Override
    public CTLineSer[] getSerArray() {
        return this.getXmlObjectArray(CTLine3DChartImpl.SER$4, new CTLineSer[0]);
    }
    
    @Override
    public CTLineSer getSerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineSer target = null;
            target = (CTLineSer)this.get_store().find_element_user(CTLine3DChartImpl.SER$4, i);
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
            return this.get_store().count_elements(CTLine3DChartImpl.SER$4);
        }
    }
    
    @Override
    public void setSerArray(final CTLineSer[] serArray) {
        this.check_orphaned();
        this.arraySetterHelper(serArray, CTLine3DChartImpl.SER$4);
    }
    
    @Override
    public void setSerArray(final int i, final CTLineSer ser) {
        this.generatedSetterHelperImpl(ser, CTLine3DChartImpl.SER$4, i, (short)2);
    }
    
    @Override
    public CTLineSer insertNewSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineSer target = null;
            target = (CTLineSer)this.get_store().insert_element_user(CTLine3DChartImpl.SER$4, i);
            return target;
        }
    }
    
    @Override
    public CTLineSer addNewSer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineSer target = null;
            target = (CTLineSer)this.get_store().add_element_user(CTLine3DChartImpl.SER$4);
            return target;
        }
    }
    
    @Override
    public void removeSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLine3DChartImpl.SER$4, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTLine3DChartImpl.DLBLS$6, 0);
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
            return this.get_store().count_elements(CTLine3DChartImpl.DLBLS$6) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTLine3DChartImpl.DLBLS$6, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTLine3DChartImpl.DLBLS$6);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLine3DChartImpl.DLBLS$6, 0);
        }
    }
    
    @Override
    public CTChartLines getDropLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTLine3DChartImpl.DROPLINES$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDropLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLine3DChartImpl.DROPLINES$8) != 0;
        }
    }
    
    @Override
    public void setDropLines(final CTChartLines dropLines) {
        this.generatedSetterHelperImpl(dropLines, CTLine3DChartImpl.DROPLINES$8, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewDropLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTLine3DChartImpl.DROPLINES$8);
            return target;
        }
    }
    
    @Override
    public void unsetDropLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLine3DChartImpl.DROPLINES$8, 0);
        }
    }
    
    @Override
    public CTGapAmount getGapDepth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGapAmount target = null;
            target = (CTGapAmount)this.get_store().find_element_user(CTLine3DChartImpl.GAPDEPTH$10, 0);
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
            return this.get_store().count_elements(CTLine3DChartImpl.GAPDEPTH$10) != 0;
        }
    }
    
    @Override
    public void setGapDepth(final CTGapAmount gapDepth) {
        this.generatedSetterHelperImpl(gapDepth, CTLine3DChartImpl.GAPDEPTH$10, 0, (short)1);
    }
    
    @Override
    public CTGapAmount addNewGapDepth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGapAmount target = null;
            target = (CTGapAmount)this.get_store().add_element_user(CTLine3DChartImpl.GAPDEPTH$10);
            return target;
        }
    }
    
    @Override
    public void unsetGapDepth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLine3DChartImpl.GAPDEPTH$10, 0);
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
                    return CTLine3DChartImpl.this.getAxIdArray(i);
                }
                
                @Override
                public CTUnsignedInt set(final int i, final CTUnsignedInt o) {
                    final CTUnsignedInt old = CTLine3DChartImpl.this.getAxIdArray(i);
                    CTLine3DChartImpl.this.setAxIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnsignedInt o) {
                    CTLine3DChartImpl.this.insertNewAxId(i).set(o);
                }
                
                @Override
                public CTUnsignedInt remove(final int i) {
                    final CTUnsignedInt old = CTLine3DChartImpl.this.getAxIdArray(i);
                    CTLine3DChartImpl.this.removeAxId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTLine3DChartImpl.this.sizeOfAxIdArray();
                }
            }
            return new AxIdList();
        }
    }
    
    @Override
    public CTUnsignedInt[] getAxIdArray() {
        return this.getXmlObjectArray(CTLine3DChartImpl.AXID$12, new CTUnsignedInt[0]);
    }
    
    @Override
    public CTUnsignedInt getAxIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTLine3DChartImpl.AXID$12, i);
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
            return this.get_store().count_elements(CTLine3DChartImpl.AXID$12);
        }
    }
    
    @Override
    public void setAxIdArray(final CTUnsignedInt[] axIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(axIdArray, CTLine3DChartImpl.AXID$12);
    }
    
    @Override
    public void setAxIdArray(final int i, final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTLine3DChartImpl.AXID$12, i, (short)2);
    }
    
    @Override
    public CTUnsignedInt insertNewAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().insert_element_user(CTLine3DChartImpl.AXID$12, i);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTLine3DChartImpl.AXID$12);
            return target;
        }
    }
    
    @Override
    public void removeAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLine3DChartImpl.AXID$12, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTLine3DChartImpl.EXTLST$14, 0);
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
            return this.get_store().count_elements(CTLine3DChartImpl.EXTLST$14) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTLine3DChartImpl.EXTLST$14, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTLine3DChartImpl.EXTLST$14);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLine3DChartImpl.EXTLST$14, 0);
        }
    }
    
    static {
        GROUPING$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "grouping");
        VARYCOLORS$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "varyColors");
        SER$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ser");
        DLBLS$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        DROPLINES$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dropLines");
        GAPDEPTH$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "gapDepth");
        AXID$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "axId");
        EXTLST$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
