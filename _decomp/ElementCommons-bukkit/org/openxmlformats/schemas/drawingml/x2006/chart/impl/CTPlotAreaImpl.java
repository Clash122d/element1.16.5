// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDTable;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSerAx;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDateAx;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTCatAx;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTValAx;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBubbleChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurface3DChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurfaceChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTOfPieChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBar3DChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBarChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDoughnutChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPie3DChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPieChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScatterChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRadarChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStockChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLine3DChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLineChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTArea3DChart;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAreaChart;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLayout;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPlotArea;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPlotAreaImpl extends XmlComplexContentImpl implements CTPlotArea
{
    private static final long serialVersionUID = 1L;
    private static final QName LAYOUT$0;
    private static final QName AREACHART$2;
    private static final QName AREA3DCHART$4;
    private static final QName LINECHART$6;
    private static final QName LINE3DCHART$8;
    private static final QName STOCKCHART$10;
    private static final QName RADARCHART$12;
    private static final QName SCATTERCHART$14;
    private static final QName PIECHART$16;
    private static final QName PIE3DCHART$18;
    private static final QName DOUGHNUTCHART$20;
    private static final QName BARCHART$22;
    private static final QName BAR3DCHART$24;
    private static final QName OFPIECHART$26;
    private static final QName SURFACECHART$28;
    private static final QName SURFACE3DCHART$30;
    private static final QName BUBBLECHART$32;
    private static final QName VALAX$34;
    private static final QName CATAX$36;
    private static final QName DATEAX$38;
    private static final QName SERAX$40;
    private static final QName DTABLE$42;
    private static final QName SPPR$44;
    private static final QName EXTLST$46;
    
    public CTPlotAreaImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTLayout getLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayout target = null;
            target = (CTLayout)this.get_store().find_element_user(CTPlotAreaImpl.LAYOUT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.LAYOUT$0) != 0;
        }
    }
    
    @Override
    public void setLayout(final CTLayout layout) {
        this.generatedSetterHelperImpl(layout, CTPlotAreaImpl.LAYOUT$0, 0, (short)1);
    }
    
    @Override
    public CTLayout addNewLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayout target = null;
            target = (CTLayout)this.get_store().add_element_user(CTPlotAreaImpl.LAYOUT$0);
            return target;
        }
    }
    
    @Override
    public void unsetLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.LAYOUT$0, 0);
        }
    }
    
    @Override
    public List<CTAreaChart> getAreaChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AreaChartList extends AbstractList<CTAreaChart>
            {
                @Override
                public CTAreaChart get(final int i) {
                    return CTPlotAreaImpl.this.getAreaChartArray(i);
                }
                
                @Override
                public CTAreaChart set(final int i, final CTAreaChart o) {
                    final CTAreaChart old = CTPlotAreaImpl.this.getAreaChartArray(i);
                    CTPlotAreaImpl.this.setAreaChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAreaChart o) {
                    CTPlotAreaImpl.this.insertNewAreaChart(i).set(o);
                }
                
                @Override
                public CTAreaChart remove(final int i) {
                    final CTAreaChart old = CTPlotAreaImpl.this.getAreaChartArray(i);
                    CTPlotAreaImpl.this.removeAreaChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfAreaChartArray();
                }
            }
            return new AreaChartList();
        }
    }
    
    @Override
    public CTAreaChart[] getAreaChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.AREACHART$2, new CTAreaChart[0]);
    }
    
    @Override
    public CTAreaChart getAreaChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAreaChart target = null;
            target = (CTAreaChart)this.get_store().find_element_user(CTPlotAreaImpl.AREACHART$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAreaChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.AREACHART$2);
        }
    }
    
    @Override
    public void setAreaChartArray(final CTAreaChart[] areaChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(areaChartArray, CTPlotAreaImpl.AREACHART$2);
    }
    
    @Override
    public void setAreaChartArray(final int i, final CTAreaChart areaChart) {
        this.generatedSetterHelperImpl(areaChart, CTPlotAreaImpl.AREACHART$2, i, (short)2);
    }
    
    @Override
    public CTAreaChart insertNewAreaChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAreaChart target = null;
            target = (CTAreaChart)this.get_store().insert_element_user(CTPlotAreaImpl.AREACHART$2, i);
            return target;
        }
    }
    
    @Override
    public CTAreaChart addNewAreaChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAreaChart target = null;
            target = (CTAreaChart)this.get_store().add_element_user(CTPlotAreaImpl.AREACHART$2);
            return target;
        }
    }
    
    @Override
    public void removeAreaChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.AREACHART$2, i);
        }
    }
    
    @Override
    public List<CTArea3DChart> getArea3DChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Area3DChartList extends AbstractList<CTArea3DChart>
            {
                @Override
                public CTArea3DChart get(final int i) {
                    return CTPlotAreaImpl.this.getArea3DChartArray(i);
                }
                
                @Override
                public CTArea3DChart set(final int i, final CTArea3DChart o) {
                    final CTArea3DChart old = CTPlotAreaImpl.this.getArea3DChartArray(i);
                    CTPlotAreaImpl.this.setArea3DChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTArea3DChart o) {
                    CTPlotAreaImpl.this.insertNewArea3DChart(i).set(o);
                }
                
                @Override
                public CTArea3DChart remove(final int i) {
                    final CTArea3DChart old = CTPlotAreaImpl.this.getArea3DChartArray(i);
                    CTPlotAreaImpl.this.removeArea3DChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfArea3DChartArray();
                }
            }
            return new Area3DChartList();
        }
    }
    
    @Override
    public CTArea3DChart[] getArea3DChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.AREA3DCHART$4, new CTArea3DChart[0]);
    }
    
    @Override
    public CTArea3DChart getArea3DChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTArea3DChart target = null;
            target = (CTArea3DChart)this.get_store().find_element_user(CTPlotAreaImpl.AREA3DCHART$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfArea3DChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.AREA3DCHART$4);
        }
    }
    
    @Override
    public void setArea3DChartArray(final CTArea3DChart[] area3DChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(area3DChartArray, CTPlotAreaImpl.AREA3DCHART$4);
    }
    
    @Override
    public void setArea3DChartArray(final int i, final CTArea3DChart area3DChart) {
        this.generatedSetterHelperImpl(area3DChart, CTPlotAreaImpl.AREA3DCHART$4, i, (short)2);
    }
    
    @Override
    public CTArea3DChart insertNewArea3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTArea3DChart target = null;
            target = (CTArea3DChart)this.get_store().insert_element_user(CTPlotAreaImpl.AREA3DCHART$4, i);
            return target;
        }
    }
    
    @Override
    public CTArea3DChart addNewArea3DChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTArea3DChart target = null;
            target = (CTArea3DChart)this.get_store().add_element_user(CTPlotAreaImpl.AREA3DCHART$4);
            return target;
        }
    }
    
    @Override
    public void removeArea3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.AREA3DCHART$4, i);
        }
    }
    
    @Override
    public List<CTLineChart> getLineChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LineChartList extends AbstractList<CTLineChart>
            {
                @Override
                public CTLineChart get(final int i) {
                    return CTPlotAreaImpl.this.getLineChartArray(i);
                }
                
                @Override
                public CTLineChart set(final int i, final CTLineChart o) {
                    final CTLineChart old = CTPlotAreaImpl.this.getLineChartArray(i);
                    CTPlotAreaImpl.this.setLineChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLineChart o) {
                    CTPlotAreaImpl.this.insertNewLineChart(i).set(o);
                }
                
                @Override
                public CTLineChart remove(final int i) {
                    final CTLineChart old = CTPlotAreaImpl.this.getLineChartArray(i);
                    CTPlotAreaImpl.this.removeLineChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfLineChartArray();
                }
            }
            return new LineChartList();
        }
    }
    
    @Override
    public CTLineChart[] getLineChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.LINECHART$6, new CTLineChart[0]);
    }
    
    @Override
    public CTLineChart getLineChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineChart target = null;
            target = (CTLineChart)this.get_store().find_element_user(CTPlotAreaImpl.LINECHART$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLineChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.LINECHART$6);
        }
    }
    
    @Override
    public void setLineChartArray(final CTLineChart[] lineChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(lineChartArray, CTPlotAreaImpl.LINECHART$6);
    }
    
    @Override
    public void setLineChartArray(final int i, final CTLineChart lineChart) {
        this.generatedSetterHelperImpl(lineChart, CTPlotAreaImpl.LINECHART$6, i, (short)2);
    }
    
    @Override
    public CTLineChart insertNewLineChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineChart target = null;
            target = (CTLineChart)this.get_store().insert_element_user(CTPlotAreaImpl.LINECHART$6, i);
            return target;
        }
    }
    
    @Override
    public CTLineChart addNewLineChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineChart target = null;
            target = (CTLineChart)this.get_store().add_element_user(CTPlotAreaImpl.LINECHART$6);
            return target;
        }
    }
    
    @Override
    public void removeLineChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.LINECHART$6, i);
        }
    }
    
    @Override
    public List<CTLine3DChart> getLine3DChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Line3DChartList extends AbstractList<CTLine3DChart>
            {
                @Override
                public CTLine3DChart get(final int i) {
                    return CTPlotAreaImpl.this.getLine3DChartArray(i);
                }
                
                @Override
                public CTLine3DChart set(final int i, final CTLine3DChart o) {
                    final CTLine3DChart old = CTPlotAreaImpl.this.getLine3DChartArray(i);
                    CTPlotAreaImpl.this.setLine3DChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLine3DChart o) {
                    CTPlotAreaImpl.this.insertNewLine3DChart(i).set(o);
                }
                
                @Override
                public CTLine3DChart remove(final int i) {
                    final CTLine3DChart old = CTPlotAreaImpl.this.getLine3DChartArray(i);
                    CTPlotAreaImpl.this.removeLine3DChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfLine3DChartArray();
                }
            }
            return new Line3DChartList();
        }
    }
    
    @Override
    public CTLine3DChart[] getLine3DChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.LINE3DCHART$8, new CTLine3DChart[0]);
    }
    
    @Override
    public CTLine3DChart getLine3DChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLine3DChart target = null;
            target = (CTLine3DChart)this.get_store().find_element_user(CTPlotAreaImpl.LINE3DCHART$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLine3DChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.LINE3DCHART$8);
        }
    }
    
    @Override
    public void setLine3DChartArray(final CTLine3DChart[] line3DChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(line3DChartArray, CTPlotAreaImpl.LINE3DCHART$8);
    }
    
    @Override
    public void setLine3DChartArray(final int i, final CTLine3DChart line3DChart) {
        this.generatedSetterHelperImpl(line3DChart, CTPlotAreaImpl.LINE3DCHART$8, i, (short)2);
    }
    
    @Override
    public CTLine3DChart insertNewLine3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLine3DChart target = null;
            target = (CTLine3DChart)this.get_store().insert_element_user(CTPlotAreaImpl.LINE3DCHART$8, i);
            return target;
        }
    }
    
    @Override
    public CTLine3DChart addNewLine3DChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLine3DChart target = null;
            target = (CTLine3DChart)this.get_store().add_element_user(CTPlotAreaImpl.LINE3DCHART$8);
            return target;
        }
    }
    
    @Override
    public void removeLine3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.LINE3DCHART$8, i);
        }
    }
    
    @Override
    public List<CTStockChart> getStockChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class StockChartList extends AbstractList<CTStockChart>
            {
                @Override
                public CTStockChart get(final int i) {
                    return CTPlotAreaImpl.this.getStockChartArray(i);
                }
                
                @Override
                public CTStockChart set(final int i, final CTStockChart o) {
                    final CTStockChart old = CTPlotAreaImpl.this.getStockChartArray(i);
                    CTPlotAreaImpl.this.setStockChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTStockChart o) {
                    CTPlotAreaImpl.this.insertNewStockChart(i).set((XmlObject)o);
                }
                
                @Override
                public CTStockChart remove(final int i) {
                    final CTStockChart old = CTPlotAreaImpl.this.getStockChartArray(i);
                    CTPlotAreaImpl.this.removeStockChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfStockChartArray();
                }
            }
            return new StockChartList();
        }
    }
    
    @Override
    public CTStockChart[] getStockChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.STOCKCHART$10, new CTStockChart[0]);
    }
    
    @Override
    public CTStockChart getStockChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStockChart target = null;
            target = (CTStockChart)this.get_store().find_element_user(CTPlotAreaImpl.STOCKCHART$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfStockChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.STOCKCHART$10);
        }
    }
    
    @Override
    public void setStockChartArray(final CTStockChart[] stockChartArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])stockChartArray, CTPlotAreaImpl.STOCKCHART$10);
    }
    
    @Override
    public void setStockChartArray(final int i, final CTStockChart stockChart) {
        this.generatedSetterHelperImpl((XmlObject)stockChart, CTPlotAreaImpl.STOCKCHART$10, i, (short)2);
    }
    
    @Override
    public CTStockChart insertNewStockChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStockChart target = null;
            target = (CTStockChart)this.get_store().insert_element_user(CTPlotAreaImpl.STOCKCHART$10, i);
            return target;
        }
    }
    
    @Override
    public CTStockChart addNewStockChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStockChart target = null;
            target = (CTStockChart)this.get_store().add_element_user(CTPlotAreaImpl.STOCKCHART$10);
            return target;
        }
    }
    
    @Override
    public void removeStockChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.STOCKCHART$10, i);
        }
    }
    
    @Override
    public List<CTRadarChart> getRadarChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RadarChartList extends AbstractList<CTRadarChart>
            {
                @Override
                public CTRadarChart get(final int i) {
                    return CTPlotAreaImpl.this.getRadarChartArray(i);
                }
                
                @Override
                public CTRadarChart set(final int i, final CTRadarChart o) {
                    final CTRadarChart old = CTPlotAreaImpl.this.getRadarChartArray(i);
                    CTPlotAreaImpl.this.setRadarChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRadarChart o) {
                    CTPlotAreaImpl.this.insertNewRadarChart(i).set(o);
                }
                
                @Override
                public CTRadarChart remove(final int i) {
                    final CTRadarChart old = CTPlotAreaImpl.this.getRadarChartArray(i);
                    CTPlotAreaImpl.this.removeRadarChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfRadarChartArray();
                }
            }
            return new RadarChartList();
        }
    }
    
    @Override
    public CTRadarChart[] getRadarChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.RADARCHART$12, new CTRadarChart[0]);
    }
    
    @Override
    public CTRadarChart getRadarChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRadarChart target = null;
            target = (CTRadarChart)this.get_store().find_element_user(CTPlotAreaImpl.RADARCHART$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRadarChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.RADARCHART$12);
        }
    }
    
    @Override
    public void setRadarChartArray(final CTRadarChart[] radarChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(radarChartArray, CTPlotAreaImpl.RADARCHART$12);
    }
    
    @Override
    public void setRadarChartArray(final int i, final CTRadarChart radarChart) {
        this.generatedSetterHelperImpl(radarChart, CTPlotAreaImpl.RADARCHART$12, i, (short)2);
    }
    
    @Override
    public CTRadarChart insertNewRadarChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRadarChart target = null;
            target = (CTRadarChart)this.get_store().insert_element_user(CTPlotAreaImpl.RADARCHART$12, i);
            return target;
        }
    }
    
    @Override
    public CTRadarChart addNewRadarChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRadarChart target = null;
            target = (CTRadarChart)this.get_store().add_element_user(CTPlotAreaImpl.RADARCHART$12);
            return target;
        }
    }
    
    @Override
    public void removeRadarChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.RADARCHART$12, i);
        }
    }
    
    @Override
    public List<CTScatterChart> getScatterChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScatterChartList extends AbstractList<CTScatterChart>
            {
                @Override
                public CTScatterChart get(final int i) {
                    return CTPlotAreaImpl.this.getScatterChartArray(i);
                }
                
                @Override
                public CTScatterChart set(final int i, final CTScatterChart o) {
                    final CTScatterChart old = CTPlotAreaImpl.this.getScatterChartArray(i);
                    CTPlotAreaImpl.this.setScatterChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTScatterChart o) {
                    CTPlotAreaImpl.this.insertNewScatterChart(i).set(o);
                }
                
                @Override
                public CTScatterChart remove(final int i) {
                    final CTScatterChart old = CTPlotAreaImpl.this.getScatterChartArray(i);
                    CTPlotAreaImpl.this.removeScatterChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfScatterChartArray();
                }
            }
            return new ScatterChartList();
        }
    }
    
    @Override
    public CTScatterChart[] getScatterChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.SCATTERCHART$14, new CTScatterChart[0]);
    }
    
    @Override
    public CTScatterChart getScatterChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScatterChart target = null;
            target = (CTScatterChart)this.get_store().find_element_user(CTPlotAreaImpl.SCATTERCHART$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfScatterChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.SCATTERCHART$14);
        }
    }
    
    @Override
    public void setScatterChartArray(final CTScatterChart[] scatterChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(scatterChartArray, CTPlotAreaImpl.SCATTERCHART$14);
    }
    
    @Override
    public void setScatterChartArray(final int i, final CTScatterChart scatterChart) {
        this.generatedSetterHelperImpl(scatterChart, CTPlotAreaImpl.SCATTERCHART$14, i, (short)2);
    }
    
    @Override
    public CTScatterChart insertNewScatterChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScatterChart target = null;
            target = (CTScatterChart)this.get_store().insert_element_user(CTPlotAreaImpl.SCATTERCHART$14, i);
            return target;
        }
    }
    
    @Override
    public CTScatterChart addNewScatterChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScatterChart target = null;
            target = (CTScatterChart)this.get_store().add_element_user(CTPlotAreaImpl.SCATTERCHART$14);
            return target;
        }
    }
    
    @Override
    public void removeScatterChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.SCATTERCHART$14, i);
        }
    }
    
    @Override
    public List<CTPieChart> getPieChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PieChartList extends AbstractList<CTPieChart>
            {
                @Override
                public CTPieChart get(final int i) {
                    return CTPlotAreaImpl.this.getPieChartArray(i);
                }
                
                @Override
                public CTPieChart set(final int i, final CTPieChart o) {
                    final CTPieChart old = CTPlotAreaImpl.this.getPieChartArray(i);
                    CTPlotAreaImpl.this.setPieChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPieChart o) {
                    CTPlotAreaImpl.this.insertNewPieChart(i).set(o);
                }
                
                @Override
                public CTPieChart remove(final int i) {
                    final CTPieChart old = CTPlotAreaImpl.this.getPieChartArray(i);
                    CTPlotAreaImpl.this.removePieChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfPieChartArray();
                }
            }
            return new PieChartList();
        }
    }
    
    @Override
    public CTPieChart[] getPieChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.PIECHART$16, new CTPieChart[0]);
    }
    
    @Override
    public CTPieChart getPieChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPieChart target = null;
            target = (CTPieChart)this.get_store().find_element_user(CTPlotAreaImpl.PIECHART$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPieChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.PIECHART$16);
        }
    }
    
    @Override
    public void setPieChartArray(final CTPieChart[] pieChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(pieChartArray, CTPlotAreaImpl.PIECHART$16);
    }
    
    @Override
    public void setPieChartArray(final int i, final CTPieChart pieChart) {
        this.generatedSetterHelperImpl(pieChart, CTPlotAreaImpl.PIECHART$16, i, (short)2);
    }
    
    @Override
    public CTPieChart insertNewPieChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPieChart target = null;
            target = (CTPieChart)this.get_store().insert_element_user(CTPlotAreaImpl.PIECHART$16, i);
            return target;
        }
    }
    
    @Override
    public CTPieChart addNewPieChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPieChart target = null;
            target = (CTPieChart)this.get_store().add_element_user(CTPlotAreaImpl.PIECHART$16);
            return target;
        }
    }
    
    @Override
    public void removePieChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.PIECHART$16, i);
        }
    }
    
    @Override
    public List<CTPie3DChart> getPie3DChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Pie3DChartList extends AbstractList<CTPie3DChart>
            {
                @Override
                public CTPie3DChart get(final int i) {
                    return CTPlotAreaImpl.this.getPie3DChartArray(i);
                }
                
                @Override
                public CTPie3DChart set(final int i, final CTPie3DChart o) {
                    final CTPie3DChart old = CTPlotAreaImpl.this.getPie3DChartArray(i);
                    CTPlotAreaImpl.this.setPie3DChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPie3DChart o) {
                    CTPlotAreaImpl.this.insertNewPie3DChart(i).set(o);
                }
                
                @Override
                public CTPie3DChart remove(final int i) {
                    final CTPie3DChart old = CTPlotAreaImpl.this.getPie3DChartArray(i);
                    CTPlotAreaImpl.this.removePie3DChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfPie3DChartArray();
                }
            }
            return new Pie3DChartList();
        }
    }
    
    @Override
    public CTPie3DChart[] getPie3DChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.PIE3DCHART$18, new CTPie3DChart[0]);
    }
    
    @Override
    public CTPie3DChart getPie3DChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPie3DChart target = null;
            target = (CTPie3DChart)this.get_store().find_element_user(CTPlotAreaImpl.PIE3DCHART$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPie3DChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.PIE3DCHART$18);
        }
    }
    
    @Override
    public void setPie3DChartArray(final CTPie3DChart[] pie3DChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(pie3DChartArray, CTPlotAreaImpl.PIE3DCHART$18);
    }
    
    @Override
    public void setPie3DChartArray(final int i, final CTPie3DChart pie3DChart) {
        this.generatedSetterHelperImpl(pie3DChart, CTPlotAreaImpl.PIE3DCHART$18, i, (short)2);
    }
    
    @Override
    public CTPie3DChart insertNewPie3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPie3DChart target = null;
            target = (CTPie3DChart)this.get_store().insert_element_user(CTPlotAreaImpl.PIE3DCHART$18, i);
            return target;
        }
    }
    
    @Override
    public CTPie3DChart addNewPie3DChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPie3DChart target = null;
            target = (CTPie3DChart)this.get_store().add_element_user(CTPlotAreaImpl.PIE3DCHART$18);
            return target;
        }
    }
    
    @Override
    public void removePie3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.PIE3DCHART$18, i);
        }
    }
    
    @Override
    public List<CTDoughnutChart> getDoughnutChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DoughnutChartList extends AbstractList<CTDoughnutChart>
            {
                @Override
                public CTDoughnutChart get(final int i) {
                    return CTPlotAreaImpl.this.getDoughnutChartArray(i);
                }
                
                @Override
                public CTDoughnutChart set(final int i, final CTDoughnutChart o) {
                    final CTDoughnutChart old = CTPlotAreaImpl.this.getDoughnutChartArray(i);
                    CTPlotAreaImpl.this.setDoughnutChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDoughnutChart o) {
                    CTPlotAreaImpl.this.insertNewDoughnutChart(i).set(o);
                }
                
                @Override
                public CTDoughnutChart remove(final int i) {
                    final CTDoughnutChart old = CTPlotAreaImpl.this.getDoughnutChartArray(i);
                    CTPlotAreaImpl.this.removeDoughnutChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfDoughnutChartArray();
                }
            }
            return new DoughnutChartList();
        }
    }
    
    @Override
    public CTDoughnutChart[] getDoughnutChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.DOUGHNUTCHART$20, new CTDoughnutChart[0]);
    }
    
    @Override
    public CTDoughnutChart getDoughnutChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDoughnutChart target = null;
            target = (CTDoughnutChart)this.get_store().find_element_user(CTPlotAreaImpl.DOUGHNUTCHART$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDoughnutChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.DOUGHNUTCHART$20);
        }
    }
    
    @Override
    public void setDoughnutChartArray(final CTDoughnutChart[] doughnutChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(doughnutChartArray, CTPlotAreaImpl.DOUGHNUTCHART$20);
    }
    
    @Override
    public void setDoughnutChartArray(final int i, final CTDoughnutChart doughnutChart) {
        this.generatedSetterHelperImpl(doughnutChart, CTPlotAreaImpl.DOUGHNUTCHART$20, i, (short)2);
    }
    
    @Override
    public CTDoughnutChart insertNewDoughnutChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDoughnutChart target = null;
            target = (CTDoughnutChart)this.get_store().insert_element_user(CTPlotAreaImpl.DOUGHNUTCHART$20, i);
            return target;
        }
    }
    
    @Override
    public CTDoughnutChart addNewDoughnutChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDoughnutChart target = null;
            target = (CTDoughnutChart)this.get_store().add_element_user(CTPlotAreaImpl.DOUGHNUTCHART$20);
            return target;
        }
    }
    
    @Override
    public void removeDoughnutChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.DOUGHNUTCHART$20, i);
        }
    }
    
    @Override
    public List<CTBarChart> getBarChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BarChartList extends AbstractList<CTBarChart>
            {
                @Override
                public CTBarChart get(final int i) {
                    return CTPlotAreaImpl.this.getBarChartArray(i);
                }
                
                @Override
                public CTBarChart set(final int i, final CTBarChart o) {
                    final CTBarChart old = CTPlotAreaImpl.this.getBarChartArray(i);
                    CTPlotAreaImpl.this.setBarChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBarChart o) {
                    CTPlotAreaImpl.this.insertNewBarChart(i).set(o);
                }
                
                @Override
                public CTBarChart remove(final int i) {
                    final CTBarChart old = CTPlotAreaImpl.this.getBarChartArray(i);
                    CTPlotAreaImpl.this.removeBarChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfBarChartArray();
                }
            }
            return new BarChartList();
        }
    }
    
    @Override
    public CTBarChart[] getBarChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.BARCHART$22, new CTBarChart[0]);
    }
    
    @Override
    public CTBarChart getBarChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarChart target = null;
            target = (CTBarChart)this.get_store().find_element_user(CTPlotAreaImpl.BARCHART$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBarChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.BARCHART$22);
        }
    }
    
    @Override
    public void setBarChartArray(final CTBarChart[] barChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(barChartArray, CTPlotAreaImpl.BARCHART$22);
    }
    
    @Override
    public void setBarChartArray(final int i, final CTBarChart barChart) {
        this.generatedSetterHelperImpl(barChart, CTPlotAreaImpl.BARCHART$22, i, (short)2);
    }
    
    @Override
    public CTBarChart insertNewBarChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarChart target = null;
            target = (CTBarChart)this.get_store().insert_element_user(CTPlotAreaImpl.BARCHART$22, i);
            return target;
        }
    }
    
    @Override
    public CTBarChart addNewBarChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBarChart target = null;
            target = (CTBarChart)this.get_store().add_element_user(CTPlotAreaImpl.BARCHART$22);
            return target;
        }
    }
    
    @Override
    public void removeBarChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.BARCHART$22, i);
        }
    }
    
    @Override
    public List<CTBar3DChart> getBar3DChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Bar3DChartList extends AbstractList<CTBar3DChart>
            {
                @Override
                public CTBar3DChart get(final int i) {
                    return CTPlotAreaImpl.this.getBar3DChartArray(i);
                }
                
                @Override
                public CTBar3DChart set(final int i, final CTBar3DChart o) {
                    final CTBar3DChart old = CTPlotAreaImpl.this.getBar3DChartArray(i);
                    CTPlotAreaImpl.this.setBar3DChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBar3DChart o) {
                    CTPlotAreaImpl.this.insertNewBar3DChart(i).set(o);
                }
                
                @Override
                public CTBar3DChart remove(final int i) {
                    final CTBar3DChart old = CTPlotAreaImpl.this.getBar3DChartArray(i);
                    CTPlotAreaImpl.this.removeBar3DChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfBar3DChartArray();
                }
            }
            return new Bar3DChartList();
        }
    }
    
    @Override
    public CTBar3DChart[] getBar3DChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.BAR3DCHART$24, new CTBar3DChart[0]);
    }
    
    @Override
    public CTBar3DChart getBar3DChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBar3DChart target = null;
            target = (CTBar3DChart)this.get_store().find_element_user(CTPlotAreaImpl.BAR3DCHART$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBar3DChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.BAR3DCHART$24);
        }
    }
    
    @Override
    public void setBar3DChartArray(final CTBar3DChart[] bar3DChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(bar3DChartArray, CTPlotAreaImpl.BAR3DCHART$24);
    }
    
    @Override
    public void setBar3DChartArray(final int i, final CTBar3DChart bar3DChart) {
        this.generatedSetterHelperImpl(bar3DChart, CTPlotAreaImpl.BAR3DCHART$24, i, (short)2);
    }
    
    @Override
    public CTBar3DChart insertNewBar3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBar3DChart target = null;
            target = (CTBar3DChart)this.get_store().insert_element_user(CTPlotAreaImpl.BAR3DCHART$24, i);
            return target;
        }
    }
    
    @Override
    public CTBar3DChart addNewBar3DChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBar3DChart target = null;
            target = (CTBar3DChart)this.get_store().add_element_user(CTPlotAreaImpl.BAR3DCHART$24);
            return target;
        }
    }
    
    @Override
    public void removeBar3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.BAR3DCHART$24, i);
        }
    }
    
    @Override
    public List<CTOfPieChart> getOfPieChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OfPieChartList extends AbstractList<CTOfPieChart>
            {
                @Override
                public CTOfPieChart get(final int i) {
                    return CTPlotAreaImpl.this.getOfPieChartArray(i);
                }
                
                @Override
                public CTOfPieChart set(final int i, final CTOfPieChart o) {
                    final CTOfPieChart old = CTPlotAreaImpl.this.getOfPieChartArray(i);
                    CTPlotAreaImpl.this.setOfPieChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOfPieChart o) {
                    CTPlotAreaImpl.this.insertNewOfPieChart(i).set((XmlObject)o);
                }
                
                @Override
                public CTOfPieChart remove(final int i) {
                    final CTOfPieChart old = CTPlotAreaImpl.this.getOfPieChartArray(i);
                    CTPlotAreaImpl.this.removeOfPieChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfOfPieChartArray();
                }
            }
            return new OfPieChartList();
        }
    }
    
    @Override
    public CTOfPieChart[] getOfPieChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.OFPIECHART$26, new CTOfPieChart[0]);
    }
    
    @Override
    public CTOfPieChart getOfPieChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfPieChart target = null;
            target = (CTOfPieChart)this.get_store().find_element_user(CTPlotAreaImpl.OFPIECHART$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOfPieChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.OFPIECHART$26);
        }
    }
    
    @Override
    public void setOfPieChartArray(final CTOfPieChart[] ofPieChartArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])ofPieChartArray, CTPlotAreaImpl.OFPIECHART$26);
    }
    
    @Override
    public void setOfPieChartArray(final int i, final CTOfPieChart ofPieChart) {
        this.generatedSetterHelperImpl((XmlObject)ofPieChart, CTPlotAreaImpl.OFPIECHART$26, i, (short)2);
    }
    
    @Override
    public CTOfPieChart insertNewOfPieChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfPieChart target = null;
            target = (CTOfPieChart)this.get_store().insert_element_user(CTPlotAreaImpl.OFPIECHART$26, i);
            return target;
        }
    }
    
    @Override
    public CTOfPieChart addNewOfPieChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfPieChart target = null;
            target = (CTOfPieChart)this.get_store().add_element_user(CTPlotAreaImpl.OFPIECHART$26);
            return target;
        }
    }
    
    @Override
    public void removeOfPieChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.OFPIECHART$26, i);
        }
    }
    
    @Override
    public List<CTSurfaceChart> getSurfaceChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SurfaceChartList extends AbstractList<CTSurfaceChart>
            {
                @Override
                public CTSurfaceChart get(final int i) {
                    return CTPlotAreaImpl.this.getSurfaceChartArray(i);
                }
                
                @Override
                public CTSurfaceChart set(final int i, final CTSurfaceChart o) {
                    final CTSurfaceChart old = CTPlotAreaImpl.this.getSurfaceChartArray(i);
                    CTPlotAreaImpl.this.setSurfaceChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSurfaceChart o) {
                    CTPlotAreaImpl.this.insertNewSurfaceChart(i).set(o);
                }
                
                @Override
                public CTSurfaceChart remove(final int i) {
                    final CTSurfaceChart old = CTPlotAreaImpl.this.getSurfaceChartArray(i);
                    CTPlotAreaImpl.this.removeSurfaceChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfSurfaceChartArray();
                }
            }
            return new SurfaceChartList();
        }
    }
    
    @Override
    public CTSurfaceChart[] getSurfaceChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.SURFACECHART$28, new CTSurfaceChart[0]);
    }
    
    @Override
    public CTSurfaceChart getSurfaceChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurfaceChart target = null;
            target = (CTSurfaceChart)this.get_store().find_element_user(CTPlotAreaImpl.SURFACECHART$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSurfaceChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.SURFACECHART$28);
        }
    }
    
    @Override
    public void setSurfaceChartArray(final CTSurfaceChart[] surfaceChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(surfaceChartArray, CTPlotAreaImpl.SURFACECHART$28);
    }
    
    @Override
    public void setSurfaceChartArray(final int i, final CTSurfaceChart surfaceChart) {
        this.generatedSetterHelperImpl(surfaceChart, CTPlotAreaImpl.SURFACECHART$28, i, (short)2);
    }
    
    @Override
    public CTSurfaceChart insertNewSurfaceChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurfaceChart target = null;
            target = (CTSurfaceChart)this.get_store().insert_element_user(CTPlotAreaImpl.SURFACECHART$28, i);
            return target;
        }
    }
    
    @Override
    public CTSurfaceChart addNewSurfaceChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurfaceChart target = null;
            target = (CTSurfaceChart)this.get_store().add_element_user(CTPlotAreaImpl.SURFACECHART$28);
            return target;
        }
    }
    
    @Override
    public void removeSurfaceChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.SURFACECHART$28, i);
        }
    }
    
    @Override
    public List<CTSurface3DChart> getSurface3DChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Surface3DChartList extends AbstractList<CTSurface3DChart>
            {
                @Override
                public CTSurface3DChart get(final int i) {
                    return CTPlotAreaImpl.this.getSurface3DChartArray(i);
                }
                
                @Override
                public CTSurface3DChart set(final int i, final CTSurface3DChart o) {
                    final CTSurface3DChart old = CTPlotAreaImpl.this.getSurface3DChartArray(i);
                    CTPlotAreaImpl.this.setSurface3DChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSurface3DChart o) {
                    CTPlotAreaImpl.this.insertNewSurface3DChart(i).set(o);
                }
                
                @Override
                public CTSurface3DChart remove(final int i) {
                    final CTSurface3DChart old = CTPlotAreaImpl.this.getSurface3DChartArray(i);
                    CTPlotAreaImpl.this.removeSurface3DChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfSurface3DChartArray();
                }
            }
            return new Surface3DChartList();
        }
    }
    
    @Override
    public CTSurface3DChart[] getSurface3DChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.SURFACE3DCHART$30, new CTSurface3DChart[0]);
    }
    
    @Override
    public CTSurface3DChart getSurface3DChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurface3DChart target = null;
            target = (CTSurface3DChart)this.get_store().find_element_user(CTPlotAreaImpl.SURFACE3DCHART$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSurface3DChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.SURFACE3DCHART$30);
        }
    }
    
    @Override
    public void setSurface3DChartArray(final CTSurface3DChart[] surface3DChartArray) {
        this.check_orphaned();
        this.arraySetterHelper(surface3DChartArray, CTPlotAreaImpl.SURFACE3DCHART$30);
    }
    
    @Override
    public void setSurface3DChartArray(final int i, final CTSurface3DChart surface3DChart) {
        this.generatedSetterHelperImpl(surface3DChart, CTPlotAreaImpl.SURFACE3DCHART$30, i, (short)2);
    }
    
    @Override
    public CTSurface3DChart insertNewSurface3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurface3DChart target = null;
            target = (CTSurface3DChart)this.get_store().insert_element_user(CTPlotAreaImpl.SURFACE3DCHART$30, i);
            return target;
        }
    }
    
    @Override
    public CTSurface3DChart addNewSurface3DChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurface3DChart target = null;
            target = (CTSurface3DChart)this.get_store().add_element_user(CTPlotAreaImpl.SURFACE3DCHART$30);
            return target;
        }
    }
    
    @Override
    public void removeSurface3DChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.SURFACE3DCHART$30, i);
        }
    }
    
    @Override
    public List<CTBubbleChart> getBubbleChartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BubbleChartList extends AbstractList<CTBubbleChart>
            {
                @Override
                public CTBubbleChart get(final int i) {
                    return CTPlotAreaImpl.this.getBubbleChartArray(i);
                }
                
                @Override
                public CTBubbleChart set(final int i, final CTBubbleChart o) {
                    final CTBubbleChart old = CTPlotAreaImpl.this.getBubbleChartArray(i);
                    CTPlotAreaImpl.this.setBubbleChartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBubbleChart o) {
                    CTPlotAreaImpl.this.insertNewBubbleChart(i).set((XmlObject)o);
                }
                
                @Override
                public CTBubbleChart remove(final int i) {
                    final CTBubbleChart old = CTPlotAreaImpl.this.getBubbleChartArray(i);
                    CTPlotAreaImpl.this.removeBubbleChart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfBubbleChartArray();
                }
            }
            return new BubbleChartList();
        }
    }
    
    @Override
    public CTBubbleChart[] getBubbleChartArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.BUBBLECHART$32, new CTBubbleChart[0]);
    }
    
    @Override
    public CTBubbleChart getBubbleChartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBubbleChart target = null;
            target = (CTBubbleChart)this.get_store().find_element_user(CTPlotAreaImpl.BUBBLECHART$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBubbleChartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.BUBBLECHART$32);
        }
    }
    
    @Override
    public void setBubbleChartArray(final CTBubbleChart[] bubbleChartArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])bubbleChartArray, CTPlotAreaImpl.BUBBLECHART$32);
    }
    
    @Override
    public void setBubbleChartArray(final int i, final CTBubbleChart bubbleChart) {
        this.generatedSetterHelperImpl((XmlObject)bubbleChart, CTPlotAreaImpl.BUBBLECHART$32, i, (short)2);
    }
    
    @Override
    public CTBubbleChart insertNewBubbleChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBubbleChart target = null;
            target = (CTBubbleChart)this.get_store().insert_element_user(CTPlotAreaImpl.BUBBLECHART$32, i);
            return target;
        }
    }
    
    @Override
    public CTBubbleChart addNewBubbleChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBubbleChart target = null;
            target = (CTBubbleChart)this.get_store().add_element_user(CTPlotAreaImpl.BUBBLECHART$32);
            return target;
        }
    }
    
    @Override
    public void removeBubbleChart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.BUBBLECHART$32, i);
        }
    }
    
    @Override
    public List<CTValAx> getValAxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ValAxList extends AbstractList<CTValAx>
            {
                @Override
                public CTValAx get(final int i) {
                    return CTPlotAreaImpl.this.getValAxArray(i);
                }
                
                @Override
                public CTValAx set(final int i, final CTValAx o) {
                    final CTValAx old = CTPlotAreaImpl.this.getValAxArray(i);
                    CTPlotAreaImpl.this.setValAxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTValAx o) {
                    CTPlotAreaImpl.this.insertNewValAx(i).set(o);
                }
                
                @Override
                public CTValAx remove(final int i) {
                    final CTValAx old = CTPlotAreaImpl.this.getValAxArray(i);
                    CTPlotAreaImpl.this.removeValAx(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfValAxArray();
                }
            }
            return new ValAxList();
        }
    }
    
    @Override
    public CTValAx[] getValAxArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.VALAX$34, new CTValAx[0]);
    }
    
    @Override
    public CTValAx getValAxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTValAx target = null;
            target = (CTValAx)this.get_store().find_element_user(CTPlotAreaImpl.VALAX$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfValAxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.VALAX$34);
        }
    }
    
    @Override
    public void setValAxArray(final CTValAx[] valAxArray) {
        this.check_orphaned();
        this.arraySetterHelper(valAxArray, CTPlotAreaImpl.VALAX$34);
    }
    
    @Override
    public void setValAxArray(final int i, final CTValAx valAx) {
        this.generatedSetterHelperImpl(valAx, CTPlotAreaImpl.VALAX$34, i, (short)2);
    }
    
    @Override
    public CTValAx insertNewValAx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTValAx target = null;
            target = (CTValAx)this.get_store().insert_element_user(CTPlotAreaImpl.VALAX$34, i);
            return target;
        }
    }
    
    @Override
    public CTValAx addNewValAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTValAx target = null;
            target = (CTValAx)this.get_store().add_element_user(CTPlotAreaImpl.VALAX$34);
            return target;
        }
    }
    
    @Override
    public void removeValAx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.VALAX$34, i);
        }
    }
    
    @Override
    public List<CTCatAx> getCatAxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CatAxList extends AbstractList<CTCatAx>
            {
                @Override
                public CTCatAx get(final int i) {
                    return CTPlotAreaImpl.this.getCatAxArray(i);
                }
                
                @Override
                public CTCatAx set(final int i, final CTCatAx o) {
                    final CTCatAx old = CTPlotAreaImpl.this.getCatAxArray(i);
                    CTPlotAreaImpl.this.setCatAxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCatAx o) {
                    CTPlotAreaImpl.this.insertNewCatAx(i).set(o);
                }
                
                @Override
                public CTCatAx remove(final int i) {
                    final CTCatAx old = CTPlotAreaImpl.this.getCatAxArray(i);
                    CTPlotAreaImpl.this.removeCatAx(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfCatAxArray();
                }
            }
            return new CatAxList();
        }
    }
    
    @Override
    public CTCatAx[] getCatAxArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.CATAX$36, new CTCatAx[0]);
    }
    
    @Override
    public CTCatAx getCatAxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCatAx target = null;
            target = (CTCatAx)this.get_store().find_element_user(CTPlotAreaImpl.CATAX$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCatAxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.CATAX$36);
        }
    }
    
    @Override
    public void setCatAxArray(final CTCatAx[] catAxArray) {
        this.check_orphaned();
        this.arraySetterHelper(catAxArray, CTPlotAreaImpl.CATAX$36);
    }
    
    @Override
    public void setCatAxArray(final int i, final CTCatAx catAx) {
        this.generatedSetterHelperImpl(catAx, CTPlotAreaImpl.CATAX$36, i, (short)2);
    }
    
    @Override
    public CTCatAx insertNewCatAx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCatAx target = null;
            target = (CTCatAx)this.get_store().insert_element_user(CTPlotAreaImpl.CATAX$36, i);
            return target;
        }
    }
    
    @Override
    public CTCatAx addNewCatAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCatAx target = null;
            target = (CTCatAx)this.get_store().add_element_user(CTPlotAreaImpl.CATAX$36);
            return target;
        }
    }
    
    @Override
    public void removeCatAx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.CATAX$36, i);
        }
    }
    
    @Override
    public List<CTDateAx> getDateAxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DateAxList extends AbstractList<CTDateAx>
            {
                @Override
                public CTDateAx get(final int i) {
                    return CTPlotAreaImpl.this.getDateAxArray(i);
                }
                
                @Override
                public CTDateAx set(final int i, final CTDateAx o) {
                    final CTDateAx old = CTPlotAreaImpl.this.getDateAxArray(i);
                    CTPlotAreaImpl.this.setDateAxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDateAx o) {
                    CTPlotAreaImpl.this.insertNewDateAx(i).set(o);
                }
                
                @Override
                public CTDateAx remove(final int i) {
                    final CTDateAx old = CTPlotAreaImpl.this.getDateAxArray(i);
                    CTPlotAreaImpl.this.removeDateAx(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfDateAxArray();
                }
            }
            return new DateAxList();
        }
    }
    
    @Override
    public CTDateAx[] getDateAxArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.DATEAX$38, new CTDateAx[0]);
    }
    
    @Override
    public CTDateAx getDateAxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDateAx target = null;
            target = (CTDateAx)this.get_store().find_element_user(CTPlotAreaImpl.DATEAX$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDateAxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.DATEAX$38);
        }
    }
    
    @Override
    public void setDateAxArray(final CTDateAx[] dateAxArray) {
        this.check_orphaned();
        this.arraySetterHelper(dateAxArray, CTPlotAreaImpl.DATEAX$38);
    }
    
    @Override
    public void setDateAxArray(final int i, final CTDateAx dateAx) {
        this.generatedSetterHelperImpl(dateAx, CTPlotAreaImpl.DATEAX$38, i, (short)2);
    }
    
    @Override
    public CTDateAx insertNewDateAx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDateAx target = null;
            target = (CTDateAx)this.get_store().insert_element_user(CTPlotAreaImpl.DATEAX$38, i);
            return target;
        }
    }
    
    @Override
    public CTDateAx addNewDateAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDateAx target = null;
            target = (CTDateAx)this.get_store().add_element_user(CTPlotAreaImpl.DATEAX$38);
            return target;
        }
    }
    
    @Override
    public void removeDateAx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.DATEAX$38, i);
        }
    }
    
    @Override
    public List<CTSerAx> getSerAxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SerAxList extends AbstractList<CTSerAx>
            {
                @Override
                public CTSerAx get(final int i) {
                    return CTPlotAreaImpl.this.getSerAxArray(i);
                }
                
                @Override
                public CTSerAx set(final int i, final CTSerAx o) {
                    final CTSerAx old = CTPlotAreaImpl.this.getSerAxArray(i);
                    CTPlotAreaImpl.this.setSerAxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSerAx o) {
                    CTPlotAreaImpl.this.insertNewSerAx(i).set(o);
                }
                
                @Override
                public CTSerAx remove(final int i) {
                    final CTSerAx old = CTPlotAreaImpl.this.getSerAxArray(i);
                    CTPlotAreaImpl.this.removeSerAx(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPlotAreaImpl.this.sizeOfSerAxArray();
                }
            }
            return new SerAxList();
        }
    }
    
    @Override
    public CTSerAx[] getSerAxArray() {
        return this.getXmlObjectArray(CTPlotAreaImpl.SERAX$40, new CTSerAx[0]);
    }
    
    @Override
    public CTSerAx getSerAxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerAx target = null;
            target = (CTSerAx)this.get_store().find_element_user(CTPlotAreaImpl.SERAX$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSerAxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.SERAX$40);
        }
    }
    
    @Override
    public void setSerAxArray(final CTSerAx[] serAxArray) {
        this.check_orphaned();
        this.arraySetterHelper(serAxArray, CTPlotAreaImpl.SERAX$40);
    }
    
    @Override
    public void setSerAxArray(final int i, final CTSerAx serAx) {
        this.generatedSetterHelperImpl(serAx, CTPlotAreaImpl.SERAX$40, i, (short)2);
    }
    
    @Override
    public CTSerAx insertNewSerAx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerAx target = null;
            target = (CTSerAx)this.get_store().insert_element_user(CTPlotAreaImpl.SERAX$40, i);
            return target;
        }
    }
    
    @Override
    public CTSerAx addNewSerAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerAx target = null;
            target = (CTSerAx)this.get_store().add_element_user(CTPlotAreaImpl.SERAX$40);
            return target;
        }
    }
    
    @Override
    public void removeSerAx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.SERAX$40, i);
        }
    }
    
    @Override
    public CTDTable getDTable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDTable target = null;
            target = (CTDTable)this.get_store().find_element_user(CTPlotAreaImpl.DTABLE$42, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDTable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPlotAreaImpl.DTABLE$42) != 0;
        }
    }
    
    @Override
    public void setDTable(final CTDTable dTable) {
        this.generatedSetterHelperImpl((XmlObject)dTable, CTPlotAreaImpl.DTABLE$42, 0, (short)1);
    }
    
    @Override
    public CTDTable addNewDTable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDTable target = null;
            target = (CTDTable)this.get_store().add_element_user(CTPlotAreaImpl.DTABLE$42);
            return target;
        }
    }
    
    @Override
    public void unsetDTable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.DTABLE$42, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTPlotAreaImpl.SPPR$44, 0);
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
            return this.get_store().count_elements(CTPlotAreaImpl.SPPR$44) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTPlotAreaImpl.SPPR$44, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTPlotAreaImpl.SPPR$44);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.SPPR$44, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTPlotAreaImpl.EXTLST$46, 0);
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
            return this.get_store().count_elements(CTPlotAreaImpl.EXTLST$46) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTPlotAreaImpl.EXTLST$46, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTPlotAreaImpl.EXTLST$46);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlotAreaImpl.EXTLST$46, 0);
        }
    }
    
    static {
        LAYOUT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "layout");
        AREACHART$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "areaChart");
        AREA3DCHART$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "area3DChart");
        LINECHART$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "lineChart");
        LINE3DCHART$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "line3DChart");
        STOCKCHART$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "stockChart");
        RADARCHART$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "radarChart");
        SCATTERCHART$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "scatterChart");
        PIECHART$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pieChart");
        PIE3DCHART$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pie3DChart");
        DOUGHNUTCHART$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "doughnutChart");
        BARCHART$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "barChart");
        BAR3DCHART$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "bar3DChart");
        OFPIECHART$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ofPieChart");
        SURFACECHART$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "surfaceChart");
        SURFACE3DCHART$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "surface3DChart");
        BUBBLECHART$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "bubbleChart");
        VALAX$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "valAx");
        CATAX$36 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "catAx");
        DATEAX$38 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dateAx");
        SERAX$40 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "serAx");
        DTABLE$42 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dTable");
        SPPR$44 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        EXTLST$46 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
