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

public interface CTRadarChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctradarchart0f04type");
    
    CTRadarStyle getRadarStyle();
    
    void setRadarStyle(final CTRadarStyle p0);
    
    CTRadarStyle addNewRadarStyle();
    
    CTBoolean getVaryColors();
    
    boolean isSetVaryColors();
    
    void setVaryColors(final CTBoolean p0);
    
    CTBoolean addNewVaryColors();
    
    void unsetVaryColors();
    
    List<CTRadarSer> getSerList();
    
    CTRadarSer[] getSerArray();
    
    CTRadarSer getSerArray(final int p0);
    
    int sizeOfSerArray();
    
    void setSerArray(final CTRadarSer[] p0);
    
    void setSerArray(final int p0, final CTRadarSer p1);
    
    CTRadarSer insertNewSer(final int p0);
    
    CTRadarSer addNewSer();
    
    void removeSer(final int p0);
    
    CTDLbls getDLbls();
    
    boolean isSetDLbls();
    
    void setDLbls(final CTDLbls p0);
    
    CTDLbls addNewDLbls();
    
    void unsetDLbls();
    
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
        
        public static CTRadarChart newInstance() {
            return (CTRadarChart)getTypeLoader().newInstance(CTRadarChart.type, null);
        }
        
        public static CTRadarChart newInstance(final XmlOptions options) {
            return (CTRadarChart)getTypeLoader().newInstance(CTRadarChart.type, options);
        }
        
        public static CTRadarChart parse(final String xmlAsString) throws XmlException {
            return (CTRadarChart)getTypeLoader().parse(xmlAsString, CTRadarChart.type, null);
        }
        
        public static CTRadarChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRadarChart)getTypeLoader().parse(xmlAsString, CTRadarChart.type, options);
        }
        
        public static CTRadarChart parse(final File file) throws XmlException, IOException {
            return (CTRadarChart)getTypeLoader().parse(file, CTRadarChart.type, null);
        }
        
        public static CTRadarChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarChart)getTypeLoader().parse(file, CTRadarChart.type, options);
        }
        
        public static CTRadarChart parse(final URL u) throws XmlException, IOException {
            return (CTRadarChart)getTypeLoader().parse(u, CTRadarChart.type, null);
        }
        
        public static CTRadarChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarChart)getTypeLoader().parse(u, CTRadarChart.type, options);
        }
        
        public static CTRadarChart parse(final InputStream is) throws XmlException, IOException {
            return (CTRadarChart)getTypeLoader().parse(is, CTRadarChart.type, null);
        }
        
        public static CTRadarChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarChart)getTypeLoader().parse(is, CTRadarChart.type, options);
        }
        
        public static CTRadarChart parse(final Reader r) throws XmlException, IOException {
            return (CTRadarChart)getTypeLoader().parse(r, CTRadarChart.type, null);
        }
        
        public static CTRadarChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarChart)getTypeLoader().parse(r, CTRadarChart.type, options);
        }
        
        public static CTRadarChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTRadarChart)getTypeLoader().parse(sr, CTRadarChart.type, null);
        }
        
        public static CTRadarChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRadarChart)getTypeLoader().parse(sr, CTRadarChart.type, options);
        }
        
        public static CTRadarChart parse(final Node node) throws XmlException {
            return (CTRadarChart)getTypeLoader().parse(node, CTRadarChart.type, null);
        }
        
        public static CTRadarChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRadarChart)getTypeLoader().parse(node, CTRadarChart.type, options);
        }
        
        private Factory() {
        }
    }
}
