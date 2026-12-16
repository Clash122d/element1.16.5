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

public interface CTScatterChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctscatterchart2bfctype");
    
    CTScatterStyle getScatterStyle();
    
    void setScatterStyle(final CTScatterStyle p0);
    
    CTScatterStyle addNewScatterStyle();
    
    CTBoolean getVaryColors();
    
    boolean isSetVaryColors();
    
    void setVaryColors(final CTBoolean p0);
    
    CTBoolean addNewVaryColors();
    
    void unsetVaryColors();
    
    List<CTScatterSer> getSerList();
    
    CTScatterSer[] getSerArray();
    
    CTScatterSer getSerArray(final int p0);
    
    int sizeOfSerArray();
    
    void setSerArray(final CTScatterSer[] p0);
    
    void setSerArray(final int p0, final CTScatterSer p1);
    
    CTScatterSer insertNewSer(final int p0);
    
    CTScatterSer addNewSer();
    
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
        
        public static CTScatterChart newInstance() {
            return (CTScatterChart)getTypeLoader().newInstance(CTScatterChart.type, null);
        }
        
        public static CTScatterChart newInstance(final XmlOptions options) {
            return (CTScatterChart)getTypeLoader().newInstance(CTScatterChart.type, options);
        }
        
        public static CTScatterChart parse(final String xmlAsString) throws XmlException {
            return (CTScatterChart)getTypeLoader().parse(xmlAsString, CTScatterChart.type, null);
        }
        
        public static CTScatterChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTScatterChart)getTypeLoader().parse(xmlAsString, CTScatterChart.type, options);
        }
        
        public static CTScatterChart parse(final File file) throws XmlException, IOException {
            return (CTScatterChart)getTypeLoader().parse(file, CTScatterChart.type, null);
        }
        
        public static CTScatterChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterChart)getTypeLoader().parse(file, CTScatterChart.type, options);
        }
        
        public static CTScatterChart parse(final URL u) throws XmlException, IOException {
            return (CTScatterChart)getTypeLoader().parse(u, CTScatterChart.type, null);
        }
        
        public static CTScatterChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterChart)getTypeLoader().parse(u, CTScatterChart.type, options);
        }
        
        public static CTScatterChart parse(final InputStream is) throws XmlException, IOException {
            return (CTScatterChart)getTypeLoader().parse(is, CTScatterChart.type, null);
        }
        
        public static CTScatterChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterChart)getTypeLoader().parse(is, CTScatterChart.type, options);
        }
        
        public static CTScatterChart parse(final Reader r) throws XmlException, IOException {
            return (CTScatterChart)getTypeLoader().parse(r, CTScatterChart.type, null);
        }
        
        public static CTScatterChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterChart)getTypeLoader().parse(r, CTScatterChart.type, options);
        }
        
        public static CTScatterChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTScatterChart)getTypeLoader().parse(sr, CTScatterChart.type, null);
        }
        
        public static CTScatterChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTScatterChart)getTypeLoader().parse(sr, CTScatterChart.type, options);
        }
        
        public static CTScatterChart parse(final Node node) throws XmlException {
            return (CTScatterChart)getTypeLoader().parse(node, CTScatterChart.type, null);
        }
        
        public static CTScatterChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTScatterChart)getTypeLoader().parse(node, CTScatterChart.type, options);
        }
        
        private Factory() {
        }
    }
}
