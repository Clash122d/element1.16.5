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

public interface CTDoughnutChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdoughnutchartc12atype");
    
    CTBoolean getVaryColors();
    
    boolean isSetVaryColors();
    
    void setVaryColors(final CTBoolean p0);
    
    CTBoolean addNewVaryColors();
    
    void unsetVaryColors();
    
    List<CTPieSer> getSerList();
    
    CTPieSer[] getSerArray();
    
    CTPieSer getSerArray(final int p0);
    
    int sizeOfSerArray();
    
    void setSerArray(final CTPieSer[] p0);
    
    void setSerArray(final int p0, final CTPieSer p1);
    
    CTPieSer insertNewSer(final int p0);
    
    CTPieSer addNewSer();
    
    void removeSer(final int p0);
    
    CTDLbls getDLbls();
    
    boolean isSetDLbls();
    
    void setDLbls(final CTDLbls p0);
    
    CTDLbls addNewDLbls();
    
    void unsetDLbls();
    
    CTFirstSliceAng getFirstSliceAng();
    
    boolean isSetFirstSliceAng();
    
    void setFirstSliceAng(final CTFirstSliceAng p0);
    
    CTFirstSliceAng addNewFirstSliceAng();
    
    void unsetFirstSliceAng();
    
    CTHoleSize getHoleSize();
    
    boolean isSetHoleSize();
    
    void setHoleSize(final CTHoleSize p0);
    
    CTHoleSize addNewHoleSize();
    
    void unsetHoleSize();
    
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
        
        public static CTDoughnutChart newInstance() {
            return (CTDoughnutChart)getTypeLoader().newInstance(CTDoughnutChart.type, null);
        }
        
        public static CTDoughnutChart newInstance(final XmlOptions options) {
            return (CTDoughnutChart)getTypeLoader().newInstance(CTDoughnutChart.type, options);
        }
        
        public static CTDoughnutChart parse(final String xmlAsString) throws XmlException {
            return (CTDoughnutChart)getTypeLoader().parse(xmlAsString, CTDoughnutChart.type, null);
        }
        
        public static CTDoughnutChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDoughnutChart)getTypeLoader().parse(xmlAsString, CTDoughnutChart.type, options);
        }
        
        public static CTDoughnutChart parse(final File file) throws XmlException, IOException {
            return (CTDoughnutChart)getTypeLoader().parse(file, CTDoughnutChart.type, null);
        }
        
        public static CTDoughnutChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDoughnutChart)getTypeLoader().parse(file, CTDoughnutChart.type, options);
        }
        
        public static CTDoughnutChart parse(final URL u) throws XmlException, IOException {
            return (CTDoughnutChart)getTypeLoader().parse(u, CTDoughnutChart.type, null);
        }
        
        public static CTDoughnutChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDoughnutChart)getTypeLoader().parse(u, CTDoughnutChart.type, options);
        }
        
        public static CTDoughnutChart parse(final InputStream is) throws XmlException, IOException {
            return (CTDoughnutChart)getTypeLoader().parse(is, CTDoughnutChart.type, null);
        }
        
        public static CTDoughnutChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDoughnutChart)getTypeLoader().parse(is, CTDoughnutChart.type, options);
        }
        
        public static CTDoughnutChart parse(final Reader r) throws XmlException, IOException {
            return (CTDoughnutChart)getTypeLoader().parse(r, CTDoughnutChart.type, null);
        }
        
        public static CTDoughnutChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDoughnutChart)getTypeLoader().parse(r, CTDoughnutChart.type, options);
        }
        
        public static CTDoughnutChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTDoughnutChart)getTypeLoader().parse(sr, CTDoughnutChart.type, null);
        }
        
        public static CTDoughnutChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDoughnutChart)getTypeLoader().parse(sr, CTDoughnutChart.type, options);
        }
        
        public static CTDoughnutChart parse(final Node node) throws XmlException {
            return (CTDoughnutChart)getTypeLoader().parse(node, CTDoughnutChart.type, null);
        }
        
        public static CTDoughnutChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDoughnutChart)getTypeLoader().parse(node, CTDoughnutChart.type, options);
        }
        
        private Factory() {
        }
    }
}
