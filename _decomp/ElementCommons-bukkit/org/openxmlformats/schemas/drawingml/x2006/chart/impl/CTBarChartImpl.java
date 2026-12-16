// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChartLines;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTOverlap;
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
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBarChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBarChartImpl extends XmlComplexContentImpl implements CTBarChart
{
    private static final long serialVersionUID = 1L;
    private static final QName BARDIR$0;
    private static final QName GROUPING$2;
    private static final QName VARYCOLORS$4;
    private static final QName SER$6;
    private static final QName DLBLS$8;
    private static final QName GAPWIDTH$10;
    private static final QName OVERLAP$12;
    private static final QName SERLINES$14;
    private static final QName AXID$16;
    private static final QName EXTLST$18;
    
    public CTBarChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBarDir getBarDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarDir target = null;
            target = (CTBarDir)this.get_store().find_element_user(CTBarChartImpl.BARDIR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setBarDir(final CTBarDir barDir) {
        this.generatedSetterHelperImpl(barDir, CTBarChartImpl.BARDIR$0, 0, (short)1);
    }
    
    @Override
    public CTBarDir addNewBarDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarDir target = null;
            target = (CTBarDir)this.get_store().add_element_user(CTBarChartImpl.BARDIR$0);
            return target;
        }
    }
    
    @Override
    public CTBarGrouping getGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarGrouping target = null;
            target = (CTBarGrouping)this.get_store().find_element_user(CTBarChartImpl.GROUPING$2, 0);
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
            return this.get_store().count_elements(CTBarChartImpl.GROUPING$2) != 0;
        }
    }
    
    @Override
    public void setGrouping(final CTBarGrouping grouping) {
        this.generatedSetterHelperImpl(grouping, CTBarChartImpl.GROUPING$2, 0, (short)1);
    }
    
    @Override
    public CTBarGrouping addNewGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarGrouping target = null;
            target = (CTBarGrouping)this.get_store().add_element_user(CTBarChartImpl.GROUPING$2);
            return target;
        }
    }
    
    @Override
    public void unsetGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarChartImpl.GROUPING$2, 0);
        }
    }
    
    @Override
    public CTBoolean getVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTBarChartImpl.VARYCOLORS$4, 0);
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
            return this.get_store().count_elements(CTBarChartImpl.VARYCOLORS$4) != 0;
        }
    }
    
    @Override
    public void setVaryColors(final CTBoolean varyColors) {
        this.generatedSetterHelperImpl(varyColors, CTBarChartImpl.VARYCOLORS$4, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTBarChartImpl.VARYCOLORS$4);
            return target;
        }
    }
    
    @Override
    public void unsetVaryColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarChartImpl.VARYCOLORS$4, 0);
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
                    return CTBarChartImpl.this.getSerArray(i);
                }
                
                @Override
                public CTBarSer set(final int i, final CTBarSer o) {
                    final CTBarSer old = CTBarChartImpl.this.getSerArray(i);
                    CTBarChartImpl.this.setSerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBarSer o) {
                    CTBarChartImpl.this.insertNewSer(i).set(o);
                }
                
                @Override
                public CTBarSer remove(final int i) {
                    final CTBarSer old = CTBarChartImpl.this.getSerArray(i);
                    CTBarChartImpl.this.removeSer(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBarChartImpl.this.sizeOfSerArray();
                }
            }
            return new SerList();
        }
    }
    
    @Override
    public CTBarSer[] getSerArray() {
        return this.getXmlObjectArray(CTBarChartImpl.SER$6, new CTBarSer[0]);
    }
    
    @Override
    public CTBarSer getSerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarSer target = null;
            target = (CTBarSer)this.get_store().find_element_user(CTBarChartImpl.SER$6, i);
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
            return this.get_store().count_elements(CTBarChartImpl.SER$6);
        }
    }
    
    @Override
    public void setSerArray(final CTBarSer[] serArray) {
        this.check_orphaned();
        this.arraySetterHelper(serArray, CTBarChartImpl.SER$6);
    }
    
    @Override
    public void setSerArray(final int i, final CTBarSer ser) {
        this.generatedSetterHelperImpl(ser, CTBarChartImpl.SER$6, i, (short)2);
    }
    
    @Override
    public CTBarSer insertNewSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarSer target = null;
            target = (CTBarSer)this.get_store().insert_element_user(CTBarChartImpl.SER$6, i);
            return target;
        }
    }
    
    @Override
    public CTBarSer addNewSer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarSer target = null;
            target = (CTBarSer)this.get_store().add_element_user(CTBarChartImpl.SER$6);
            return target;
        }
    }
    
    @Override
    public void removeSer(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarChartImpl.SER$6, i);
        }
    }
    
    @Override
    public CTDLbls getDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().find_element_user(CTBarChartImpl.DLBLS$8, 0);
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
            return this.get_store().count_elements(CTBarChartImpl.DLBLS$8) != 0;
        }
    }
    
    @Override
    public void setDLbls(final CTDLbls dLbls) {
        this.generatedSetterHelperImpl(dLbls, CTBarChartImpl.DLBLS$8, 0, (short)1);
    }
    
    @Override
    public CTDLbls addNewDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbls target = null;
            target = (CTDLbls)this.get_store().add_element_user(CTBarChartImpl.DLBLS$8);
            return target;
        }
    }
    
    @Override
    public void unsetDLbls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarChartImpl.DLBLS$8, 0);
        }
    }
    
    @Override
    public CTGapAmount getGapWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGapAmount target = null;
            target = (CTGapAmount)this.get_store().find_element_user(CTBarChartImpl.GAPWIDTH$10, 0);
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
            return this.get_store().count_elements(CTBarChartImpl.GAPWIDTH$10) != 0;
        }
    }
    
    @Override
    public void setGapWidth(final CTGapAmount gapWidth) {
        this.generatedSetterHelperImpl(gapWidth, CTBarChartImpl.GAPWIDTH$10, 0, (short)1);
    }
    
    @Override
    public CTGapAmount addNewGapWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGapAmount target = null;
            target = (CTGapAmount)this.get_store().add_element_user(CTBarChartImpl.GAPWIDTH$10);
            return target;
        }
    }
    
    @Override
    public void unsetGapWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarChartImpl.GAPWIDTH$10, 0);
        }
    }
    
    @Override
    public CTOverlap getOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOverlap target = null;
            target = (CTOverlap)this.get_store().find_element_user(CTBarChartImpl.OVERLAP$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBarChartImpl.OVERLAP$12) != 0;
        }
    }
    
    @Override
    public void setOverlap(final CTOverlap overlap) {
        this.generatedSetterHelperImpl(overlap, CTBarChartImpl.OVERLAP$12, 0, (short)1);
    }
    
    @Override
    public CTOverlap addNewOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOverlap target = null;
            target = (CTOverlap)this.get_store().add_element_user(CTBarChartImpl.OVERLAP$12);
            return target;
        }
    }
    
    @Override
    public void unsetOverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarChartImpl.OVERLAP$12, 0);
        }
    }
    
    @Override
    public List<CTChartLines> getSerLinesList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SerLinesList extends AbstractList<CTChartLines>
            {
                @Override
                public CTChartLines get(final int i) {
                    return CTBarChartImpl.this.getSerLinesArray(i);
                }
                
                @Override
                public CTChartLines set(final int i, final CTChartLines o) {
                    final CTChartLines old = CTBarChartImpl.this.getSerLinesArray(i);
                    CTBarChartImpl.this.setSerLinesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTChartLines o) {
                    CTBarChartImpl.this.insertNewSerLines(i).set(o);
                }
                
                @Override
                public CTChartLines remove(final int i) {
                    final CTChartLines old = CTBarChartImpl.this.getSerLinesArray(i);
                    CTBarChartImpl.this.removeSerLines(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBarChartImpl.this.sizeOfSerLinesArray();
                }
            }
            return new SerLinesList();
        }
    }
    
    @Override
    public CTChartLines[] getSerLinesArray() {
        return this.getXmlObjectArray(CTBarChartImpl.SERLINES$14, new CTChartLines[0]);
    }
    
    @Override
    public CTChartLines getSerLinesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTBarChartImpl.SERLINES$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSerLinesArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBarChartImpl.SERLINES$14);
        }
    }
    
    @Override
    public void setSerLinesArray(final CTChartLines[] serLinesArray) {
        this.check_orphaned();
        this.arraySetterHelper(serLinesArray, CTBarChartImpl.SERLINES$14);
    }
    
    @Override
    public void setSerLinesArray(final int i, final CTChartLines serLines) {
        this.generatedSetterHelperImpl(serLines, CTBarChartImpl.SERLINES$14, i, (short)2);
    }
    
    @Override
    public CTChartLines insertNewSerLines(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().insert_element_user(CTBarChartImpl.SERLINES$14, i);
            return target;
        }
    }
    
    @Override
    public CTChartLines addNewSerLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTBarChartImpl.SERLINES$14);
            return target;
        }
    }
    
    @Override
    public void removeSerLines(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarChartImpl.SERLINES$14, i);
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
                    return CTBarChartImpl.this.getAxIdArray(i);
                }
                
                @Override
                public CTUnsignedInt set(final int i, final CTUnsignedInt o) {
                    final CTUnsignedInt old = CTBarChartImpl.this.getAxIdArray(i);
                    CTBarChartImpl.this.setAxIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnsignedInt o) {
                    CTBarChartImpl.this.insertNewAxId(i).set(o);
                }
                
                @Override
                public CTUnsignedInt remove(final int i) {
                    final CTUnsignedInt old = CTBarChartImpl.this.getAxIdArray(i);
                    CTBarChartImpl.this.removeAxId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBarChartImpl.this.sizeOfAxIdArray();
                }
            }
            return new AxIdList();
        }
    }
    
    @Override
    public CTUnsignedInt[] getAxIdArray() {
        return this.getXmlObjectArray(CTBarChartImpl.AXID$16, new CTUnsignedInt[0]);
    }
    
    @Override
    public CTUnsignedInt getAxIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTBarChartImpl.AXID$16, i);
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
            return this.get_store().count_elements(CTBarChartImpl.AXID$16);
        }
    }
    
    @Override
    public void setAxIdArray(final CTUnsignedInt[] axIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(axIdArray, CTBarChartImpl.AXID$16);
    }
    
    @Override
    public void setAxIdArray(final int i, final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTBarChartImpl.AXID$16, i, (short)2);
    }
    
    @Override
    public CTUnsignedInt insertNewAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().insert_element_user(CTBarChartImpl.AXID$16, i);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTBarChartImpl.AXID$16);
            return target;
        }
    }
    
    @Override
    public void removeAxId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarChartImpl.AXID$16, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTBarChartImpl.EXTLST$18, 0);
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
            return this.get_store().count_elements(CTBarChartImpl.EXTLST$18) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTBarChartImpl.EXTLST$18, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTBarChartImpl.EXTLST$18);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBarChartImpl.EXTLST$18, 0);
        }
    }
    
    static {
        BARDIR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "barDir");
        GROUPING$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "grouping");
        VARYCOLORS$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "varyColors");
        SER$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ser");
        DLBLS$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbls");
        GAPWIDTH$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "gapWidth");
        OVERLAP$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "overlap");
        SERLINES$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "serLines");
        AXID$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "axId");
        EXTLST$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
