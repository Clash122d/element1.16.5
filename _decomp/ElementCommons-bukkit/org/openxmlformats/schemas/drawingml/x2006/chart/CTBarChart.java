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

public interface CTBarChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbarchart4151type");
    
    CTBarDir getBarDir();
    
    void setBarDir(final CTBarDir p0);
    
    CTBarDir addNewBarDir();
    
    CTBarGrouping getGrouping();
    
    boolean isSetGrouping();
    
    void setGrouping(final CTBarGrouping p0);
    
    CTBarGrouping addNewGrouping();
    
    void unsetGrouping();
    
    CTBoolean getVaryColors();
    
    boolean isSetVaryColors();
    
    void setVaryColors(final CTBoolean p0);
    
    CTBoolean addNewVaryColors();
    
    void unsetVaryColors();
    
    List<CTBarSer> getSerList();
    
    CTBarSer[] getSerArray();
    
    CTBarSer getSerArray(final int p0);
    
    int sizeOfSerArray();
    
    void setSerArray(final CTBarSer[] p0);
    
    void setSerArray(final int p0, final CTBarSer p1);
    
    CTBarSer insertNewSer(final int p0);
    
    CTBarSer addNewSer();
    
    void removeSer(final int p0);
    
    CTDLbls getDLbls();
    
    boolean isSetDLbls();
    
    void setDLbls(final CTDLbls p0);
    
    CTDLbls addNewDLbls();
    
    void unsetDLbls();
    
    CTGapAmount getGapWidth();
    
    boolean isSetGapWidth();
    
    void setGapWidth(final CTGapAmount p0);
    
    CTGapAmount addNewGapWidth();
    
    void unsetGapWidth();
    
    CTOverlap getOverlap();
    
    boolean isSetOverlap();
    
    void setOverlap(final CTOverlap p0);
    
    CTOverlap addNewOverlap();
    
    void unsetOverlap();
    
    List<CTChartLines> getSerLinesList();
    
    CTChartLines[] getSerLinesArray();
    
    CTChartLines getSerLinesArray(final int p0);
    
    int sizeOfSerLinesArray();
    
    void setSerLinesArray(final CTChartLines[] p0);
    
    void setSerLinesArray(final int p0, final CTChartLines p1);
    
    CTChartLines insertNewSerLines(final int p0);
    
    CTChartLines addNewSerLines();
    
    void removeSerLines(final int p0);
    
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
        
        public static CTBarChart newInstance() {
            return (CTBarChart)getTypeLoader().newInstance(CTBarChart.type, null);
        }
        
        public static CTBarChart newInstance(final XmlOptions options) {
            return (CTBarChart)getTypeLoader().newInstance(CTBarChart.type, options);
        }
        
        public static CTBarChart parse(final String xmlAsString) throws XmlException {
            return (CTBarChart)getTypeLoader().parse(xmlAsString, CTBarChart.type, null);
        }
        
        public static CTBarChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBarChart)getTypeLoader().parse(xmlAsString, CTBarChart.type, options);
        }
        
        public static CTBarChart parse(final File file) throws XmlException, IOException {
            return (CTBarChart)getTypeLoader().parse(file, CTBarChart.type, null);
        }
        
        public static CTBarChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBarChart)getTypeLoader().parse(file, CTBarChart.type, options);
        }
        
        public static CTBarChart parse(final URL u) throws XmlException, IOException {
            return (CTBarChart)getTypeLoader().parse(u, CTBarChart.type, null);
        }
        
        public static CTBarChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBarChart)getTypeLoader().parse(u, CTBarChart.type, options);
        }
        
        public static CTBarChart parse(final InputStream is) throws XmlException, IOException {
            return (CTBarChart)getTypeLoader().parse(is, CTBarChart.type, null);
        }
        
        public static CTBarChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBarChart)getTypeLoader().parse(is, CTBarChart.type, options);
        }
        
        public static CTBarChart parse(final Reader r) throws XmlException, IOException {
            return (CTBarChart)getTypeLoader().parse(r, CTBarChart.type, null);
        }
        
        public static CTBarChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBarChart)getTypeLoader().parse(r, CTBarChart.type, options);
        }
        
        public static CTBarChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTBarChart)getTypeLoader().parse(sr, CTBarChart.type, null);
        }
        
        public static CTBarChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBarChart)getTypeLoader().parse(sr, CTBarChart.type, options);
        }
        
        public static CTBarChart parse(final Node node) throws XmlException {
            return (CTBarChart)getTypeLoader().parse(node, CTBarChart.type, null);
        }
        
        public static CTBarChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBarChart)getTypeLoader().parse(node, CTBarChart.type, options);
        }
        
        private Factory() {
        }
    }
}
