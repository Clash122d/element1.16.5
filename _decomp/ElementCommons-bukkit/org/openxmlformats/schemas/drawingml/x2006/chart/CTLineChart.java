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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLineChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlinechart249ctype");
    
    CTGrouping getGrouping();
    
    void setGrouping(final CTGrouping p0);
    
    CTGrouping addNewGrouping();
    
    CTBoolean getVaryColors();
    
    boolean isSetVaryColors();
    
    void setVaryColors(final CTBoolean p0);
    
    CTBoolean addNewVaryColors();
    
    void unsetVaryColors();
    
    List<CTLineSer> getSerList();
    
    CTLineSer[] getSerArray();
    
    CTLineSer getSerArray(final int p0);
    
    int sizeOfSerArray();
    
    void setSerArray(final CTLineSer[] p0);
    
    void setSerArray(final int p0, final CTLineSer p1);
    
    CTLineSer insertNewSer(final int p0);
    
    CTLineSer addNewSer();
    
    void removeSer(final int p0);
    
    CTDLbls getDLbls();
    
    boolean isSetDLbls();
    
    void setDLbls(final CTDLbls p0);
    
    CTDLbls addNewDLbls();
    
    void unsetDLbls();
    
    CTChartLines getDropLines();
    
    boolean isSetDropLines();
    
    void setDropLines(final CTChartLines p0);
    
    CTChartLines addNewDropLines();
    
    void unsetDropLines();
    
    CTChartLines getHiLowLines();
    
    boolean isSetHiLowLines();
    
    void setHiLowLines(final CTChartLines p0);
    
    CTChartLines addNewHiLowLines();
    
    void unsetHiLowLines();
    
    CTUpDownBars getUpDownBars();
    
    boolean isSetUpDownBars();
    
    void setUpDownBars(final CTUpDownBars p0);
    
    CTUpDownBars addNewUpDownBars();
    
    void unsetUpDownBars();
    
    CTBoolean getMarker();
    
    boolean isSetMarker();
    
    void setMarker(final CTBoolean p0);
    
    CTBoolean addNewMarker();
    
    void unsetMarker();
    
    CTBoolean getSmooth();
    
    boolean isSetSmooth();
    
    void setSmooth(final CTBoolean p0);
    
    CTBoolean addNewSmooth();
    
    void unsetSmooth();
    
    List<CTUnsignedInt> getAxIdList();
    
    CTUnsignedInt[] getAxIdArray();
    
    CTUnsignedInt getAxIdArray(final int p0);
    
    int sizeOfAxIdArray();
    
    void setAxIdArray(final CTUnsignedInt[] p0);
    
    void setAxIdArray(final int p0, final CTUnsignedInt p1);
    
    CTUnsignedInt insertNewAxId(final int p0);
    
    CTUnsignedInt addNewAxId();
    
    void removeAxId(final int p0);
    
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
        
        public static CTLineChart newInstance() {
            return (CTLineChart)getTypeLoader().newInstance(CTLineChart.type, null);
        }
        
        public static CTLineChart newInstance(final XmlOptions options) {
            return (CTLineChart)getTypeLoader().newInstance(CTLineChart.type, options);
        }
        
        public static CTLineChart parse(final String xmlAsString) throws XmlException {
            return (CTLineChart)getTypeLoader().parse(xmlAsString, CTLineChart.type, null);
        }
        
        public static CTLineChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLineChart)getTypeLoader().parse(xmlAsString, CTLineChart.type, options);
        }
        
        public static CTLineChart parse(final File file) throws XmlException, IOException {
            return (CTLineChart)getTypeLoader().parse(file, CTLineChart.type, null);
        }
        
        public static CTLineChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLineChart)getTypeLoader().parse(file, CTLineChart.type, options);
        }
        
        public static CTLineChart parse(final URL u) throws XmlException, IOException {
            return (CTLineChart)getTypeLoader().parse(u, CTLineChart.type, null);
        }
        
        public static CTLineChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLineChart)getTypeLoader().parse(u, CTLineChart.type, options);
        }
        
        public static CTLineChart parse(final InputStream is) throws XmlException, IOException {
            return (CTLineChart)getTypeLoader().parse(is, CTLineChart.type, null);
        }
        
        public static CTLineChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLineChart)getTypeLoader().parse(is, CTLineChart.type, options);
        }
        
        public static CTLineChart parse(final Reader r) throws XmlException, IOException {
            return (CTLineChart)getTypeLoader().parse(r, CTLineChart.type, null);
        }
        
        public static CTLineChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLineChart)getTypeLoader().parse(r, CTLineChart.type, options);
        }
        
        public static CTLineChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTLineChart)getTypeLoader().parse(sr, CTLineChart.type, null);
        }
        
        public static CTLineChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLineChart)getTypeLoader().parse(sr, CTLineChart.type, options);
        }
        
        public static CTLineChart parse(final Node node) throws XmlException {
            return (CTLineChart)getTypeLoader().parse(node, CTLineChart.type, null);
        }
        
        public static CTLineChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLineChart)getTypeLoader().parse(node, CTLineChart.type, options);
        }
        
        private Factory() {
        }
    }
}
