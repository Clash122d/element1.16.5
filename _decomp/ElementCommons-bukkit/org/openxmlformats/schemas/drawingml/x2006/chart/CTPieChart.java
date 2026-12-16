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

public interface CTPieChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpiechartd34atype");
    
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
        
        public static CTPieChart newInstance() {
            return (CTPieChart)getTypeLoader().newInstance(CTPieChart.type, null);
        }
        
        public static CTPieChart newInstance(final XmlOptions options) {
            return (CTPieChart)getTypeLoader().newInstance(CTPieChart.type, options);
        }
        
        public static CTPieChart parse(final String xmlAsString) throws XmlException {
            return (CTPieChart)getTypeLoader().parse(xmlAsString, CTPieChart.type, null);
        }
        
        public static CTPieChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPieChart)getTypeLoader().parse(xmlAsString, CTPieChart.type, options);
        }
        
        public static CTPieChart parse(final File file) throws XmlException, IOException {
            return (CTPieChart)getTypeLoader().parse(file, CTPieChart.type, null);
        }
        
        public static CTPieChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPieChart)getTypeLoader().parse(file, CTPieChart.type, options);
        }
        
        public static CTPieChart parse(final URL u) throws XmlException, IOException {
            return (CTPieChart)getTypeLoader().parse(u, CTPieChart.type, null);
        }
        
        public static CTPieChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPieChart)getTypeLoader().parse(u, CTPieChart.type, options);
        }
        
        public static CTPieChart parse(final InputStream is) throws XmlException, IOException {
            return (CTPieChart)getTypeLoader().parse(is, CTPieChart.type, null);
        }
        
        public static CTPieChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPieChart)getTypeLoader().parse(is, CTPieChart.type, options);
        }
        
        public static CTPieChart parse(final Reader r) throws XmlException, IOException {
            return (CTPieChart)getTypeLoader().parse(r, CTPieChart.type, null);
        }
        
        public static CTPieChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPieChart)getTypeLoader().parse(r, CTPieChart.type, options);
        }
        
        public static CTPieChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTPieChart)getTypeLoader().parse(sr, CTPieChart.type, null);
        }
        
        public static CTPieChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPieChart)getTypeLoader().parse(sr, CTPieChart.type, options);
        }
        
        public static CTPieChart parse(final Node node) throws XmlException {
            return (CTPieChart)getTypeLoader().parse(node, CTPieChart.type, null);
        }
        
        public static CTPieChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPieChart)getTypeLoader().parse(node, CTPieChart.type, options);
        }
        
        private Factory() {
        }
    }
}
