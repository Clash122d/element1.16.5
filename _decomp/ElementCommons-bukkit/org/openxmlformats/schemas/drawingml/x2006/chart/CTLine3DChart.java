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

public interface CTLine3DChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctline3dchart214dtype");
    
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
    
    CTGapAmount getGapDepth();
    
    boolean isSetGapDepth();
    
    void setGapDepth(final CTGapAmount p0);
    
    CTGapAmount addNewGapDepth();
    
    void unsetGapDepth();
    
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
        
        public static CTLine3DChart newInstance() {
            return (CTLine3DChart)getTypeLoader().newInstance(CTLine3DChart.type, null);
        }
        
        public static CTLine3DChart newInstance(final XmlOptions options) {
            return (CTLine3DChart)getTypeLoader().newInstance(CTLine3DChart.type, options);
        }
        
        public static CTLine3DChart parse(final String xmlAsString) throws XmlException {
            return (CTLine3DChart)getTypeLoader().parse(xmlAsString, CTLine3DChart.type, null);
        }
        
        public static CTLine3DChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLine3DChart)getTypeLoader().parse(xmlAsString, CTLine3DChart.type, options);
        }
        
        public static CTLine3DChart parse(final File file) throws XmlException, IOException {
            return (CTLine3DChart)getTypeLoader().parse(file, CTLine3DChart.type, null);
        }
        
        public static CTLine3DChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLine3DChart)getTypeLoader().parse(file, CTLine3DChart.type, options);
        }
        
        public static CTLine3DChart parse(final URL u) throws XmlException, IOException {
            return (CTLine3DChart)getTypeLoader().parse(u, CTLine3DChart.type, null);
        }
        
        public static CTLine3DChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLine3DChart)getTypeLoader().parse(u, CTLine3DChart.type, options);
        }
        
        public static CTLine3DChart parse(final InputStream is) throws XmlException, IOException {
            return (CTLine3DChart)getTypeLoader().parse(is, CTLine3DChart.type, null);
        }
        
        public static CTLine3DChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLine3DChart)getTypeLoader().parse(is, CTLine3DChart.type, options);
        }
        
        public static CTLine3DChart parse(final Reader r) throws XmlException, IOException {
            return (CTLine3DChart)getTypeLoader().parse(r, CTLine3DChart.type, null);
        }
        
        public static CTLine3DChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLine3DChart)getTypeLoader().parse(r, CTLine3DChart.type, options);
        }
        
        public static CTLine3DChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTLine3DChart)getTypeLoader().parse(sr, CTLine3DChart.type, null);
        }
        
        public static CTLine3DChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLine3DChart)getTypeLoader().parse(sr, CTLine3DChart.type, options);
        }
        
        public static CTLine3DChart parse(final Node node) throws XmlException {
            return (CTLine3DChart)getTypeLoader().parse(node, CTLine3DChart.type, null);
        }
        
        public static CTLine3DChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLine3DChart)getTypeLoader().parse(node, CTLine3DChart.type, options);
        }
        
        private Factory() {
        }
    }
}
