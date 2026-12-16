// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctchartc108type");
    
    CTTitle getTitle();
    
    boolean isSetTitle();
    
    void setTitle(final CTTitle p0);
    
    CTTitle addNewTitle();
    
    void unsetTitle();
    
    CTBoolean getAutoTitleDeleted();
    
    boolean isSetAutoTitleDeleted();
    
    void setAutoTitleDeleted(final CTBoolean p0);
    
    CTBoolean addNewAutoTitleDeleted();
    
    void unsetAutoTitleDeleted();
    
    CTPivotFmts getPivotFmts();
    
    boolean isSetPivotFmts();
    
    void setPivotFmts(final CTPivotFmts p0);
    
    CTPivotFmts addNewPivotFmts();
    
    void unsetPivotFmts();
    
    CTView3D getView3D();
    
    boolean isSetView3D();
    
    void setView3D(final CTView3D p0);
    
    CTView3D addNewView3D();
    
    void unsetView3D();
    
    CTSurface getFloor();
    
    boolean isSetFloor();
    
    void setFloor(final CTSurface p0);
    
    CTSurface addNewFloor();
    
    void unsetFloor();
    
    CTSurface getSideWall();
    
    boolean isSetSideWall();
    
    void setSideWall(final CTSurface p0);
    
    CTSurface addNewSideWall();
    
    void unsetSideWall();
    
    CTSurface getBackWall();
    
    boolean isSetBackWall();
    
    void setBackWall(final CTSurface p0);
    
    CTSurface addNewBackWall();
    
    void unsetBackWall();
    
    CTPlotArea getPlotArea();
    
    void setPlotArea(final CTPlotArea p0);
    
    CTPlotArea addNewPlotArea();
    
    CTLegend getLegend();
    
    boolean isSetLegend();
    
    void setLegend(final CTLegend p0);
    
    CTLegend addNewLegend();
    
    void unsetLegend();
    
    CTBoolean getPlotVisOnly();
    
    boolean isSetPlotVisOnly();
    
    void setPlotVisOnly(final CTBoolean p0);
    
    CTBoolean addNewPlotVisOnly();
    
    void unsetPlotVisOnly();
    
    CTDispBlanksAs getDispBlanksAs();
    
    boolean isSetDispBlanksAs();
    
    void setDispBlanksAs(final CTDispBlanksAs p0);
    
    CTDispBlanksAs addNewDispBlanksAs();
    
    void unsetDispBlanksAs();
    
    CTBoolean getShowDLblsOverMax();
    
    boolean isSetShowDLblsOverMax();
    
    void setShowDLblsOverMax(final CTBoolean p0);
    
    CTBoolean addNewShowDLblsOverMax();
    
    void unsetShowDLblsOverMax();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTChart newInstance() {
            return (CTChart)getTypeLoader().newInstance(CTChart.type, null);
        }
        
        public static CTChart newInstance(final XmlOptions options) {
            return (CTChart)getTypeLoader().newInstance(CTChart.type, options);
        }
        
        public static CTChart parse(final String xmlAsString) throws XmlException {
            return (CTChart)getTypeLoader().parse(xmlAsString, CTChart.type, null);
        }
        
        public static CTChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTChart)getTypeLoader().parse(xmlAsString, CTChart.type, options);
        }
        
        public static CTChart parse(final File file) throws XmlException, IOException {
            return (CTChart)getTypeLoader().parse(file, CTChart.type, null);
        }
        
        public static CTChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTChart)getTypeLoader().parse(file, CTChart.type, options);
        }
        
        public static CTChart parse(final URL u) throws XmlException, IOException {
            return (CTChart)getTypeLoader().parse(u, CTChart.type, null);
        }
        
        public static CTChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTChart)getTypeLoader().parse(u, CTChart.type, options);
        }
        
        public static CTChart parse(final InputStream is) throws XmlException, IOException {
            return (CTChart)getTypeLoader().parse(is, CTChart.type, null);
        }
        
        public static CTChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTChart)getTypeLoader().parse(is, CTChart.type, options);
        }
        
        public static CTChart parse(final Reader r) throws XmlException, IOException {
            return (CTChart)getTypeLoader().parse(r, CTChart.type, null);
        }
        
        public static CTChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTChart)getTypeLoader().parse(r, CTChart.type, options);
        }
        
        public static CTChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTChart)getTypeLoader().parse(sr, CTChart.type, null);
        }
        
        public static CTChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTChart)getTypeLoader().parse(sr, CTChart.type, options);
        }
        
        public static CTChart parse(final Node node) throws XmlException {
            return (CTChart)getTypeLoader().parse(node, CTChart.type, null);
        }
        
        public static CTChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTChart)getTypeLoader().parse(node, CTChart.type, options);
        }
        
        private Factory() {
        }
    }
}
