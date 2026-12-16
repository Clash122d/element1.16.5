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

public interface CTSurfaceChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsurfacecharta96btype");
    
    CTBoolean getWireframe();
    
    boolean isSetWireframe();
    
    void setWireframe(final CTBoolean p0);
    
    CTBoolean addNewWireframe();
    
    void unsetWireframe();
    
    List<CTSurfaceSer> getSerList();
    
    CTSurfaceSer[] getSerArray();
    
    CTSurfaceSer getSerArray(final int p0);
    
    int sizeOfSerArray();
    
    void setSerArray(final CTSurfaceSer[] p0);
    
    void setSerArray(final int p0, final CTSurfaceSer p1);
    
    CTSurfaceSer insertNewSer(final int p0);
    
    CTSurfaceSer addNewSer();
    
    void removeSer(final int p0);
    
    CTBandFmts getBandFmts();
    
    boolean isSetBandFmts();
    
    void setBandFmts(final CTBandFmts p0);
    
    CTBandFmts addNewBandFmts();
    
    void unsetBandFmts();
    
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
        
        public static CTSurfaceChart newInstance() {
            return (CTSurfaceChart)getTypeLoader().newInstance(CTSurfaceChart.type, null);
        }
        
        public static CTSurfaceChart newInstance(final XmlOptions options) {
            return (CTSurfaceChart)getTypeLoader().newInstance(CTSurfaceChart.type, options);
        }
        
        public static CTSurfaceChart parse(final String xmlAsString) throws XmlException {
            return (CTSurfaceChart)getTypeLoader().parse(xmlAsString, CTSurfaceChart.type, null);
        }
        
        public static CTSurfaceChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSurfaceChart)getTypeLoader().parse(xmlAsString, CTSurfaceChart.type, options);
        }
        
        public static CTSurfaceChart parse(final File file) throws XmlException, IOException {
            return (CTSurfaceChart)getTypeLoader().parse(file, CTSurfaceChart.type, null);
        }
        
        public static CTSurfaceChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSurfaceChart)getTypeLoader().parse(file, CTSurfaceChart.type, options);
        }
        
        public static CTSurfaceChart parse(final URL u) throws XmlException, IOException {
            return (CTSurfaceChart)getTypeLoader().parse(u, CTSurfaceChart.type, null);
        }
        
        public static CTSurfaceChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSurfaceChart)getTypeLoader().parse(u, CTSurfaceChart.type, options);
        }
        
        public static CTSurfaceChart parse(final InputStream is) throws XmlException, IOException {
            return (CTSurfaceChart)getTypeLoader().parse(is, CTSurfaceChart.type, null);
        }
        
        public static CTSurfaceChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSurfaceChart)getTypeLoader().parse(is, CTSurfaceChart.type, options);
        }
        
        public static CTSurfaceChart parse(final Reader r) throws XmlException, IOException {
            return (CTSurfaceChart)getTypeLoader().parse(r, CTSurfaceChart.type, null);
        }
        
        public static CTSurfaceChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSurfaceChart)getTypeLoader().parse(r, CTSurfaceChart.type, options);
        }
        
        public static CTSurfaceChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTSurfaceChart)getTypeLoader().parse(sr, CTSurfaceChart.type, null);
        }
        
        public static CTSurfaceChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSurfaceChart)getTypeLoader().parse(sr, CTSurfaceChart.type, options);
        }
        
        public static CTSurfaceChart parse(final Node node) throws XmlException {
            return (CTSurfaceChart)getTypeLoader().parse(node, CTSurfaceChart.type, null);
        }
        
        public static CTSurfaceChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSurfaceChart)getTypeLoader().parse(node, CTSurfaceChart.type, options);
        }
        
        private Factory() {
        }
    }
}
