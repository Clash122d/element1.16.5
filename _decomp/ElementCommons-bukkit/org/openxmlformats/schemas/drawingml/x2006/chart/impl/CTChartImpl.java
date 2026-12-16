// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDispBlanksAs;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLegend;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPlotArea;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurface;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTView3D;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPivotFmts;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTitle;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTChartImpl extends XmlComplexContentImpl implements CTChart
{
    private static final long serialVersionUID = 1L;
    private static final QName TITLE$0;
    private static final QName AUTOTITLEDELETED$2;
    private static final QName PIVOTFMTS$4;
    private static final QName VIEW3D$6;
    private static final QName FLOOR$8;
    private static final QName SIDEWALL$10;
    private static final QName BACKWALL$12;
    private static final QName PLOTAREA$14;
    private static final QName LEGEND$16;
    private static final QName PLOTVISONLY$18;
    private static final QName DISPBLANKSAS$20;
    private static final QName SHOWDLBLSOVERMAX$22;
    private static final QName EXTLST$24;
    
    public CTChartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTitle getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTitle target = null;
            target = (CTTitle)this.get_store().find_element_user(CTChartImpl.TITLE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.TITLE$0) != 0;
        }
    }
    
    @Override
    public void setTitle(final CTTitle title) {
        this.generatedSetterHelperImpl(title, CTChartImpl.TITLE$0, 0, (short)1);
    }
    
    @Override
    public CTTitle addNewTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTitle target = null;
            target = (CTTitle)this.get_store().add_element_user(CTChartImpl.TITLE$0);
            return target;
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.TITLE$0, 0);
        }
    }
    
    @Override
    public CTBoolean getAutoTitleDeleted() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTChartImpl.AUTOTITLEDELETED$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoTitleDeleted() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.AUTOTITLEDELETED$2) != 0;
        }
    }
    
    @Override
    public void setAutoTitleDeleted(final CTBoolean autoTitleDeleted) {
        this.generatedSetterHelperImpl(autoTitleDeleted, CTChartImpl.AUTOTITLEDELETED$2, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewAutoTitleDeleted() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTChartImpl.AUTOTITLEDELETED$2);
            return target;
        }
    }
    
    @Override
    public void unsetAutoTitleDeleted() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.AUTOTITLEDELETED$2, 0);
        }
    }
    
    @Override
    public CTPivotFmts getPivotFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotFmts target = null;
            target = (CTPivotFmts)this.get_store().find_element_user(CTChartImpl.PIVOTFMTS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivotFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.PIVOTFMTS$4) != 0;
        }
    }
    
    @Override
    public void setPivotFmts(final CTPivotFmts pivotFmts) {
        this.generatedSetterHelperImpl((XmlObject)pivotFmts, CTChartImpl.PIVOTFMTS$4, 0, (short)1);
    }
    
    @Override
    public CTPivotFmts addNewPivotFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotFmts target = null;
            target = (CTPivotFmts)this.get_store().add_element_user(CTChartImpl.PIVOTFMTS$4);
            return target;
        }
    }
    
    @Override
    public void unsetPivotFmts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.PIVOTFMTS$4, 0);
        }
    }
    
    @Override
    public CTView3D getView3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTView3D target = null;
            target = (CTView3D)this.get_store().find_element_user(CTChartImpl.VIEW3D$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetView3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.VIEW3D$6) != 0;
        }
    }
    
    @Override
    public void setView3D(final CTView3D view3D) {
        this.generatedSetterHelperImpl(view3D, CTChartImpl.VIEW3D$6, 0, (short)1);
    }
    
    @Override
    public CTView3D addNewView3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTView3D target = null;
            target = (CTView3D)this.get_store().add_element_user(CTChartImpl.VIEW3D$6);
            return target;
        }
    }
    
    @Override
    public void unsetView3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.VIEW3D$6, 0);
        }
    }
    
    @Override
    public CTSurface getFloor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurface target = null;
            target = (CTSurface)this.get_store().find_element_user(CTChartImpl.FLOOR$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFloor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.FLOOR$8) != 0;
        }
    }
    
    @Override
    public void setFloor(final CTSurface floor) {
        this.generatedSetterHelperImpl(floor, CTChartImpl.FLOOR$8, 0, (short)1);
    }
    
    @Override
    public CTSurface addNewFloor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurface target = null;
            target = (CTSurface)this.get_store().add_element_user(CTChartImpl.FLOOR$8);
            return target;
        }
    }
    
    @Override
    public void unsetFloor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.FLOOR$8, 0);
        }
    }
    
    @Override
    public CTSurface getSideWall() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurface target = null;
            target = (CTSurface)this.get_store().find_element_user(CTChartImpl.SIDEWALL$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSideWall() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.SIDEWALL$10) != 0;
        }
    }
    
    @Override
    public void setSideWall(final CTSurface sideWall) {
        this.generatedSetterHelperImpl(sideWall, CTChartImpl.SIDEWALL$10, 0, (short)1);
    }
    
    @Override
    public CTSurface addNewSideWall() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurface target = null;
            target = (CTSurface)this.get_store().add_element_user(CTChartImpl.SIDEWALL$10);
            return target;
        }
    }
    
    @Override
    public void unsetSideWall() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.SIDEWALL$10, 0);
        }
    }
    
    @Override
    public CTSurface getBackWall() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurface target = null;
            target = (CTSurface)this.get_store().find_element_user(CTChartImpl.BACKWALL$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBackWall() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.BACKWALL$12) != 0;
        }
    }
    
    @Override
    public void setBackWall(final CTSurface backWall) {
        this.generatedSetterHelperImpl(backWall, CTChartImpl.BACKWALL$12, 0, (short)1);
    }
    
    @Override
    public CTSurface addNewBackWall() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSurface target = null;
            target = (CTSurface)this.get_store().add_element_user(CTChartImpl.BACKWALL$12);
            return target;
        }
    }
    
    @Override
    public void unsetBackWall() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.BACKWALL$12, 0);
        }
    }
    
    @Override
    public CTPlotArea getPlotArea() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPlotArea target = null;
            target = (CTPlotArea)this.get_store().find_element_user(CTChartImpl.PLOTAREA$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPlotArea(final CTPlotArea plotArea) {
        this.generatedSetterHelperImpl(plotArea, CTChartImpl.PLOTAREA$14, 0, (short)1);
    }
    
    @Override
    public CTPlotArea addNewPlotArea() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPlotArea target = null;
            target = (CTPlotArea)this.get_store().add_element_user(CTChartImpl.PLOTAREA$14);
            return target;
        }
    }
    
    @Override
    public CTLegend getLegend() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegend target = null;
            target = (CTLegend)this.get_store().find_element_user(CTChartImpl.LEGEND$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLegend() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.LEGEND$16) != 0;
        }
    }
    
    @Override
    public void setLegend(final CTLegend legend) {
        this.generatedSetterHelperImpl(legend, CTChartImpl.LEGEND$16, 0, (short)1);
    }
    
    @Override
    public CTLegend addNewLegend() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegend target = null;
            target = (CTLegend)this.get_store().add_element_user(CTChartImpl.LEGEND$16);
            return target;
        }
    }
    
    @Override
    public void unsetLegend() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.LEGEND$16, 0);
        }
    }
    
    @Override
    public CTBoolean getPlotVisOnly() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTChartImpl.PLOTVISONLY$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPlotVisOnly() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.PLOTVISONLY$18) != 0;
        }
    }
    
    @Override
    public void setPlotVisOnly(final CTBoolean plotVisOnly) {
        this.generatedSetterHelperImpl(plotVisOnly, CTChartImpl.PLOTVISONLY$18, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewPlotVisOnly() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTChartImpl.PLOTVISONLY$18);
            return target;
        }
    }
    
    @Override
    public void unsetPlotVisOnly() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.PLOTVISONLY$18, 0);
        }
    }
    
    @Override
    public CTDispBlanksAs getDispBlanksAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDispBlanksAs target = null;
            target = (CTDispBlanksAs)this.get_store().find_element_user(CTChartImpl.DISPBLANKSAS$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDispBlanksAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.DISPBLANKSAS$20) != 0;
        }
    }
    
    @Override
    public void setDispBlanksAs(final CTDispBlanksAs dispBlanksAs) {
        this.generatedSetterHelperImpl(dispBlanksAs, CTChartImpl.DISPBLANKSAS$20, 0, (short)1);
    }
    
    @Override
    public CTDispBlanksAs addNewDispBlanksAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDispBlanksAs target = null;
            target = (CTDispBlanksAs)this.get_store().add_element_user(CTChartImpl.DISPBLANKSAS$20);
            return target;
        }
    }
    
    @Override
    public void unsetDispBlanksAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.DISPBLANKSAS$20, 0);
        }
    }
    
    @Override
    public CTBoolean getShowDLblsOverMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTChartImpl.SHOWDLBLSOVERMAX$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowDLblsOverMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartImpl.SHOWDLBLSOVERMAX$22) != 0;
        }
    }
    
    @Override
    public void setShowDLblsOverMax(final CTBoolean showDLblsOverMax) {
        this.generatedSetterHelperImpl(showDLblsOverMax, CTChartImpl.SHOWDLBLSOVERMAX$22, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewShowDLblsOverMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTChartImpl.SHOWDLBLSOVERMAX$22);
            return target;
        }
    }
    
    @Override
    public void unsetShowDLblsOverMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.SHOWDLBLSOVERMAX$22, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTChartImpl.EXTLST$24, 0);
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
            return this.get_store().count_elements(CTChartImpl.EXTLST$24) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTChartImpl.EXTLST$24, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTChartImpl.EXTLST$24);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartImpl.EXTLST$24, 0);
        }
    }
    
    static {
        TITLE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "title");
        AUTOTITLEDELETED$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "autoTitleDeleted");
        PIVOTFMTS$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pivotFmts");
        VIEW3D$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "view3D");
        FLOOR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "floor");
        SIDEWALL$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "sideWall");
        BACKWALL$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "backWall");
        PLOTAREA$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "plotArea");
        LEGEND$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "legend");
        PLOTVISONLY$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "plotVisOnly");
        DISPBLANKSAS$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dispBlanksAs");
        SHOWDLBLSOVERMAX$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "showDLblsOverMax");
        EXTLST$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
