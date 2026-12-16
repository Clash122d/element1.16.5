// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUpDownBars;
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
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLineChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLineChartImpl extends XmlComplexContentImpl implements CTLineChart
{
    private static final long serialVersionUID = 1L;
    private static final QName GROUPING$0;
    private static final QName VARYCOLORS$2;
    private static final QName SER$4;
    private static final QName DLBLS$6;
    private static final QName DROPLINES$8;
    private static final QName HILOWLINES$10;
    private static final QName UPDOWNBARS$12;
    private static final QName MARKER$14;
    private static final QName SMOOTH$16;
    private static final QName AXID$18;
    private static final QName EXTLST$20;
    
    public CTLineChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGrouping getGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrouping target = null;
            target = (CTGrouping)this.get_store().find_element_user(CTLineChartImpl.GROUPING$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setGrouping(final CTGrouping grouping) {
        this.generatedSetterHelperImpl(grouping, CTLineChartImpl.GROUPING$0, 0, (short)1);
    }
    
    @Override
    public CTGrouping addNewGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrouping target = null;
            target = (CTGrouping)this.get_store().add_element_user(CTLineChartImpl.GROUPING$0);
            return target;
        }
    }
    
    @Override
    public CTBoolean getVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTLineChartImpl.VARYCOLORS$2, 0);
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
            return this.get_store().count_elements(CTLineChartImpl.VARYCOLORS$2) != 0;
        }
    }
    
    @Override
    public void setVaryColors(final CTBoolean varyColors) {
        this.generatedSetterHelperImpl(varyColors, CTLineChartImpl.VARYCOLORS$2, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTLineChartImpl.VARYCOLORS$2);
            return target;
        }
    }
    
    @Override
    public void unsetVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.VARYCOLORS$2, 0);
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
                    return CTLineChartImpl.this.getSerArray(i);
                }
                
                @Override
                public CTLineSer set(final int i, final CTLineSer o) {
                    final CTLineSer old = CTLineChartImpl.this.getSerArray(i);
                    CTLineChartImpl.this.setSerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLineSer o) {
                    CTLineChartImpl.this.insertNewSer(i).set(o);
                }
                
                @Override
                public CTLineSer remove(final int i) {
                    final CTLineSer old = CTLineChartImpl.this.getSerArray(i);
                    CTLineChartImpl.this.removeSer(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTLineChartImpl.this.sizeOfSerArray();
                }
            }
            return new SerList();
        }
    }
    
    @Override
    public CTLineSer[] getSerArray() {
        return this.getXmlObjectArray(CTLineChartImpl.SER$4, new CTLineSer[0]);
    }
    
    @Override
    public CTLineSer getSerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineSer target = null;
            target = (CTLineSer)this.get_store().find_element_user(CTLineChartImpl.SER$4, i);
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
            return this.get_store().count_elements(CTLineChartImpl.SER$4);
        }
    }
    
    @Override
    public void setSerArray(final CTLineSer[] serArray) {
        this.check_orphaned();
        this.arraySetterHelper(serArray, CTLineChartImpl.SER$4);
    }
    
    @Override
    public void setSerArray(final int i, final CTLineSer ser) {
        this.generatedSetterHelperImpl(ser, CTLineChartImpl.SER$4, i, (short)2);
    }
    
    @Override
    public CTLineSer insertNewSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineSer target = null;
            target = (CTLineSer)this.get_store().insert_element_user(CTLineChartImpl.SER$4, i);
            return target;
        }
    }
    
    @Override
    public CTLineSer addNewSer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineSer target = null;
            target = (CTLineSer)this.get_store().add_element_user(CTLineChartImpl.SER$4);
            return target;
        }
    }
    
    @Override
    public void removeSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.SER$4, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTLineChartImpl.DLBLS$6, 0);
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
            return this.get_store().count_elements(CTLineChartImpl.DLBLS$6) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTLineChartImpl.DLBLS$6, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTLineChartImpl.DLBLS$6);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.DLBLS$6, 0);
        }
    }
    
    @Override
    public CTChartLines getDropLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTLineChartImpl.DROPLINES$8, 0);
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
            return this.get_store().count_elements(CTLineChartImpl.DROPLINES$8) != 0;
        }
    }
    
    @Override
    public void setDropLines(final CTChartLines dropLines) {
        this.generatedSetterHelperImpl(dropLines, CTLineChartImpl.DROPLINES$8, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewDropLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTLineChartImpl.DROPLINES$8);
            return target;
        }
    }
    
    @Override
    public void unsetDropLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.DROPLINES$8, 0);
        }
    }
    
    @Override
    public CTChartLines getHiLowLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTLineChartImpl.HILOWLINES$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHiLowLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLineChartImpl.HILOWLINES$10) != 0;
        }
    }
    
    @Override
    public void setHiLowLines(final CTChartLines hiLowLines) {
        this.generatedSetterHelperImpl(hiLowLines, CTLineChartImpl.HILOWLINES$10, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewHiLowLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTLineChartImpl.HILOWLINES$10);
            return target;
        }
    }
    
    @Override
    public void unsetHiLowLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.HILOWLINES$10, 0);
        }
    }
    
    @Override
    public CTUpDownBars getUpDownBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUpDownBars target = null;
            target = (CTUpDownBars)this.get_store().find_element_user(CTLineChartImpl.UPDOWNBARS$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUpDownBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLineChartImpl.UPDOWNBARS$12) != 0;
        }
    }
    
    @Override
    public void setUpDownBars(final CTUpDownBars upDownBars) {
        this.generatedSetterHelperImpl((XmlObject)upDownBars, CTLineChartImpl.UPDOWNBARS$12, 0, (short)1);
    }
    
    @Override
    public CTUpDownBars addNewUpDownBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUpDownBars target = null;
            target = (CTUpDownBars)this.get_store().add_element_user(CTLineChartImpl.UPDOWNBARS$12);
            return target;
        }
    }
    
    @Override
    public void unsetUpDownBars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.UPDOWNBARS$12, 0);
        }
    }
    
    @Override
    public CTBoolean getMarker() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTLineChartImpl.MARKER$14, 0);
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
            return this.get_store().count_elements(CTLineChartImpl.MARKER$14) != 0;
        }
    }
    
    @Override
    public void setMarker(final CTBoolean marker) {
        this.generatedSetterHelperImpl(marker, CTLineChartImpl.MARKER$14, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewMarker() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTLineChartImpl.MARKER$14);
            return target;
        }
    }
    
    @Override
    public void unsetMarker() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.MARKER$14, 0);
        }
    }
    
    @Override
    public CTBoolean getSmooth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTLineChartImpl.SMOOTH$16, 0);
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
            return this.get_store().count_elements(CTLineChartImpl.SMOOTH$16) != 0;
        }
    }
    
    @Override
    public void setSmooth(final CTBoolean smooth) {
        this.generatedSetterHelperImpl(smooth, CTLineChartImpl.SMOOTH$16, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewSmooth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTLineChartImpl.SMOOTH$16);
            return target;
        }
    }
    
    @Override
    public void unsetSmooth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.SMOOTH$16, 0);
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
                    return CTLineChartImpl.this.getAxIdArray(i);
                }
                
                @Override
                public CTUnsignedInt set(final int i, final CTUnsignedInt o) {
                    final CTUnsignedInt old = CTLineChartImpl.this.getAxIdArray(i);
                    CTLineChartImpl.this.setAxIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnsignedInt o) {
                    CTLineChartImpl.this.insertNewAxId(i).set(o);
                }
                
                @Override
                public CTUnsignedInt remove(final int i) {
                    final CTUnsignedInt old = CTLineChartImpl.this.getAxIdArray(i);
                    CTLineChartImpl.this.removeAxId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTLineChartImpl.this.sizeOfAxIdArray();
                }
            }
            return new AxIdList();
        }
    }
    
    @Override
    public CTUnsignedInt[] getAxIdArray() {
        return this.getXmlObjectArray(CTLineChartImpl.AXID$18, new CTUnsignedInt[0]);
    }
    
    @Override
    public CTUnsignedInt getAxIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTLineChartImpl.AXID$18, i);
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
            return this.get_store().count_elements(CTLineChartImpl.AXID$18);
        }
    }
    
    @Override
    public void setAxIdArray(final CTUnsignedInt[] axIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(axIdArray, CTLineChartImpl.AXID$18);
    }
    
    @Override
    public void setAxIdArray(final int i, final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTLineChartImpl.AXID$18, i, (short)2);
    }
    
    @Override
    public CTUnsignedInt insertNewAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().insert_element_user(CTLineChartImpl.AXID$18, i);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTLineChartImpl.AXID$18);
            return target;
        }
    }
    
    @Override
    public void removeAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.AXID$18, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTLineChartImpl.EXTLST$20, 0);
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
            return this.get_store().count_elements(CTLineChartImpl.EXTLST$20) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTLineChartImpl.EXTLST$20, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTLineChartImpl.EXTLST$20);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLineChartImpl.EXTLST$20, 0);
        }
    }
    
    static {
        GROUPING$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "grouping");
        VARYCOLORS$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "varyColors");
        SER$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ser");
        DLBLS$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        DROPLINES$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dropLines");
        HILOWLINES$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "hiLowLines");
        UPDOWNBARS$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "upDownBars");
        MARKER$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "marker");
        SMOOTH$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "smooth");
        AXID$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "axId");
        EXTLST$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
