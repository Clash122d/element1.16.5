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

public interface CTAreaChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctareachart31b5type");
    
    CTGrouping getGrouping();
    
    boolean isSetGrouping();
    
    void setGrouping(final CTGrouping p0);
    
    CTGrouping addNewGrouping();
    
    void unsetGrouping();
    
    CTBoolean getVaryColors();
    
    boolean isSetVaryColors();
    
    void setVaryColors(final CTBoolean p0);
    
    CTBoolean addNewVaryColors();
    
    void unsetVaryColors();
    
    List<CTAreaSer> getSerList();
    
    CTAreaSer[] getSerArray();
    
    CTAreaSer getSerArray(final int p0);
    
    int sizeOfSerArray();
    
    void setSerArray(final CTAreaSer[] p0);
    
    void setSerArray(final int p0, final CTAreaSer p1);
    
    CTAreaSer insertNewSer(final int p0);
    
    CTAreaSer addNewSer();
    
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
        
        public static CTAreaChart newInstance() {
            return (CTAreaChart)getTypeLoader().newInstance(CTAreaChart.type, null);
        }
        
        public static CTAreaChart newInstance(final XmlOptions options) {
            return (CTAreaChart)getTypeLoader().newInstance(CTAreaChart.type, options);
        }
        
        public static CTAreaChart parse(final String xmlAsString) throws XmlException {
            return (CTAreaChart)getTypeLoader().parse(xmlAsString, CTAreaChart.type, null);
        }
        
        public static CTAreaChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAreaChart)getTypeLoader().parse(xmlAsString, CTAreaChart.type, options);
        }
        
        public static CTAreaChart parse(final File file) throws XmlException, IOException {
            return (CTAreaChart)getTypeLoader().parse(file, CTAreaChart.type, null);
        }
        
        public static CTAreaChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAreaChart)getTypeLoader().parse(file, CTAreaChart.type, options);
        }
        
        public static CTAreaChart parse(final URL u) throws XmlException, IOException {
            return (CTAreaChart)getTypeLoader().parse(u, CTAreaChart.type, null);
        }
        
        public static CTAreaChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAreaChart)getTypeLoader().parse(u, CTAreaChart.type, options);
        }
        
        public static CTAreaChart parse(final InputStream is) throws XmlException, IOException {
            return (CTAreaChart)getTypeLoader().parse(is, CTAreaChart.type, null);
        }
        
        public static CTAreaChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAreaChart)getTypeLoader().parse(is, CTAreaChart.type, options);
        }
        
        public static CTAreaChart parse(final Reader r) throws XmlException, IOException {
            return (CTAreaChart)getTypeLoader().parse(r, CTAreaChart.type, null);
        }
        
        public static CTAreaChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAreaChart)getTypeLoader().parse(r, CTAreaChart.type, options);
        }
        
        public static CTAreaChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTAreaChart)getTypeLoader().parse(sr, CTAreaChart.type, null);
        }
        
        public static CTAreaChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAreaChart)getTypeLoader().parse(sr, CTAreaChart.type, options);
        }
        
        public static CTAreaChart parse(final Node node) throws XmlException {
            return (CTAreaChart)getTypeLoader().parse(node, CTAreaChart.type, null);
        }
        
        public static CTAreaChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAreaChart)getTypeLoader().parse(node, CTAreaChart.type, options);
        }
        
        private Factory() {
        }
    }
}
