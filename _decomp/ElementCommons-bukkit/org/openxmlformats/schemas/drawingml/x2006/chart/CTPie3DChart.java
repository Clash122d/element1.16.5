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

public interface CTPie3DChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpie3dchartdc7btype");
    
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
        
        public static CTPie3DChart newInstance() {
            return (CTPie3DChart)getTypeLoader().newInstance(CTPie3DChart.type, null);
        }
        
        public static CTPie3DChart newInstance(final XmlOptions options) {
            return (CTPie3DChart)getTypeLoader().newInstance(CTPie3DChart.type, options);
        }
        
        public static CTPie3DChart parse(final String xmlAsString) throws XmlException {
            return (CTPie3DChart)getTypeLoader().parse(xmlAsString, CTPie3DChart.type, null);
        }
        
        public static CTPie3DChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPie3DChart)getTypeLoader().parse(xmlAsString, CTPie3DChart.type, options);
        }
        
        public static CTPie3DChart parse(final File file) throws XmlException, IOException {
            return (CTPie3DChart)getTypeLoader().parse(file, CTPie3DChart.type, null);
        }
        
        public static CTPie3DChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPie3DChart)getTypeLoader().parse(file, CTPie3DChart.type, options);
        }
        
        public static CTPie3DChart parse(final URL u) throws XmlException, IOException {
            return (CTPie3DChart)getTypeLoader().parse(u, CTPie3DChart.type, null);
        }
        
        public static CTPie3DChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPie3DChart)getTypeLoader().parse(u, CTPie3DChart.type, options);
        }
        
        public static CTPie3DChart parse(final InputStream is) throws XmlException, IOException {
            return (CTPie3DChart)getTypeLoader().parse(is, CTPie3DChart.type, null);
        }
        
        public static CTPie3DChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPie3DChart)getTypeLoader().parse(is, CTPie3DChart.type, options);
        }
        
        public static CTPie3DChart parse(final Reader r) throws XmlException, IOException {
            return (CTPie3DChart)getTypeLoader().parse(r, CTPie3DChart.type, null);
        }
        
        public static CTPie3DChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPie3DChart)getTypeLoader().parse(r, CTPie3DChart.type, options);
        }
        
        public static CTPie3DChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTPie3DChart)getTypeLoader().parse(sr, CTPie3DChart.type, null);
        }
        
        public static CTPie3DChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPie3DChart)getTypeLoader().parse(sr, CTPie3DChart.type, options);
        }
        
        public static CTPie3DChart parse(final Node node) throws XmlException {
            return (CTPie3DChart)getTypeLoader().parse(node, CTPie3DChart.type, null);
        }
        
        public static CTPie3DChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPie3DChart)getTypeLoader().parse(node, CTPie3DChart.type, options);
        }
        
        private Factory() {
        }
    }
}
