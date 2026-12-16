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

public interface CTBar3DChart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbar3dcharte4c2type");
    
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
    
    CTGapAmount getGapDepth();
    
    boolean isSetGapDepth();
    
    void setGapDepth(final CTGapAmount p0);
    
    CTGapAmount addNewGapDepth();
    
    void unsetGapDepth();
    
    CTShape getShape();
    
    boolean isSetShape();
    
    void setShape(final CTShape p0);
    
    CTShape addNewShape();
    
    void unsetShape();
    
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
        
        public static CTBar3DChart newInstance() {
            return (CTBar3DChart)getTypeLoader().newInstance(CTBar3DChart.type, null);
        }
        
        public static CTBar3DChart newInstance(final XmlOptions options) {
            return (CTBar3DChart)getTypeLoader().newInstance(CTBar3DChart.type, options);
        }
        
        public static CTBar3DChart parse(final String xmlAsString) throws XmlException {
            return (CTBar3DChart)getTypeLoader().parse(xmlAsString, CTBar3DChart.type, null);
        }
        
        public static CTBar3DChart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBar3DChart)getTypeLoader().parse(xmlAsString, CTBar3DChart.type, options);
        }
        
        public static CTBar3DChart parse(final File file) throws XmlException, IOException {
            return (CTBar3DChart)getTypeLoader().parse(file, CTBar3DChart.type, null);
        }
        
        public static CTBar3DChart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBar3DChart)getTypeLoader().parse(file, CTBar3DChart.type, options);
        }
        
        public static CTBar3DChart parse(final URL u) throws XmlException, IOException {
            return (CTBar3DChart)getTypeLoader().parse(u, CTBar3DChart.type, null);
        }
        
        public static CTBar3DChart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBar3DChart)getTypeLoader().parse(u, CTBar3DChart.type, options);
        }
        
        public static CTBar3DChart parse(final InputStream is) throws XmlException, IOException {
            return (CTBar3DChart)getTypeLoader().parse(is, CTBar3DChart.type, null);
        }
        
        public static CTBar3DChart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBar3DChart)getTypeLoader().parse(is, CTBar3DChart.type, options);
        }
        
        public static CTBar3DChart parse(final Reader r) throws XmlException, IOException {
            return (CTBar3DChart)getTypeLoader().parse(r, CTBar3DChart.type, null);
        }
        
        public static CTBar3DChart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBar3DChart)getTypeLoader().parse(r, CTBar3DChart.type, options);
        }
        
        public static CTBar3DChart parse(final XMLStreamReader sr) throws XmlException {
            return (CTBar3DChart)getTypeLoader().parse(sr, CTBar3DChart.type, null);
        }
        
        public static CTBar3DChart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBar3DChart)getTypeLoader().parse(sr, CTBar3DChart.type, options);
        }
        
        public static CTBar3DChart parse(final Node node) throws XmlException {
            return (CTBar3DChart)getTypeLoader().parse(node, CTBar3DChart.type, null);
        }
        
        public static CTBar3DChart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBar3DChart)getTypeLoader().parse(node, CTBar3DChart.type, options);
        }
        
        private Factory() {
        }
    }
}
