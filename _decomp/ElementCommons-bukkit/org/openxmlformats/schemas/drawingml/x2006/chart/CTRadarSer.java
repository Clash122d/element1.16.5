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
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTRadarSer extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctradarser3482type");
    
    CTUnsignedInt getIdx();
    
    void setIdx(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewIdx();
    
    CTUnsignedInt getOrder();
    
    void setOrder(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewOrder();
    
    CTSerTx getTx();
    
    boolean isSetTx();
    
    void setTx(final CTSerTx p0);
    
    CTSerTx addNewTx();
    
    void unsetTx();
    
    CTShapeProperties getSpPr();
    
    boolean isSetSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    void unsetSpPr();
    
    CTMarker getMarker();
    
    boolean isSetMarker();
    
    void setMarker(final CTMarker p0);
    
    CTMarker addNewMarker();
    
    void unsetMarker();
    
    List<CTDPt> getDPtList();
    
    CTDPt[] getDPtArray();
    
    CTDPt getDPtArray(final int p0);
    
    int sizeOfDPtArray();
    
    void setDPtArray(final CTDPt[] p0);
    
    void setDPtArray(final int p0, final CTDPt p1);
    
    CTDPt insertNewDPt(final int p0);
    
    CTDPt addNewDPt();
    
    void removeDPt(final int p0);
    
    CTDLbls getDLbls();
    
    boolean isSetDLbls();
    
    void setDLbls(final CTDLbls p0);
    
    CTDLbls addNewDLbls();
    
    void unsetDLbls();
    
    CTAxDataSource getCat();
    
    boolean isSetCat();
    
    void setCat(final CTAxDataSource p0);
    
    CTAxDataSource addNewCat();
    
    void unsetCat();
    
    CTNumDataSource getVal();
    
    boolean isSetVal();
    
    void setVal(final CTNumDataSource p0);
    
    CTNumDataSource addNewVal();
    
    void unsetVal();
    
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
        
        public static CTRadarSer newInstance() {
            return (CTRadarSer)getTypeLoader().newInstance(CTRadarSer.type, null);
        }
        
        public static CTRadarSer newInstance(final XmlOptions options) {
            return (CTRadarSer)getTypeLoader().newInstance(CTRadarSer.type, options);
        }
        
        public static CTRadarSer parse(final String xmlAsString) throws XmlException {
            return (CTRadarSer)getTypeLoader().parse(xmlAsString, CTRadarSer.type, null);
        }
        
        public static CTRadarSer parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRadarSer)getTypeLoader().parse(xmlAsString, CTRadarSer.type, options);
        }
        
        public static CTRadarSer parse(final File file) throws XmlException, IOException {
            return (CTRadarSer)getTypeLoader().parse(file, CTRadarSer.type, null);
        }
        
        public static CTRadarSer parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarSer)getTypeLoader().parse(file, CTRadarSer.type, options);
        }
        
        public static CTRadarSer parse(final URL u) throws XmlException, IOException {
            return (CTRadarSer)getTypeLoader().parse(u, CTRadarSer.type, null);
        }
        
        public static CTRadarSer parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarSer)getTypeLoader().parse(u, CTRadarSer.type, options);
        }
        
        public static CTRadarSer parse(final InputStream is) throws XmlException, IOException {
            return (CTRadarSer)getTypeLoader().parse(is, CTRadarSer.type, null);
        }
        
        public static CTRadarSer parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarSer)getTypeLoader().parse(is, CTRadarSer.type, options);
        }
        
        public static CTRadarSer parse(final Reader r) throws XmlException, IOException {
            return (CTRadarSer)getTypeLoader().parse(r, CTRadarSer.type, null);
        }
        
        public static CTRadarSer parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarSer)getTypeLoader().parse(r, CTRadarSer.type, options);
        }
        
        public static CTRadarSer parse(final XMLStreamReader sr) throws XmlException {
            return (CTRadarSer)getTypeLoader().parse(sr, CTRadarSer.type, null);
        }
        
        public static CTRadarSer parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRadarSer)getTypeLoader().parse(sr, CTRadarSer.type, options);
        }
        
        public static CTRadarSer parse(final Node node) throws XmlException {
            return (CTRadarSer)getTypeLoader().parse(node, CTRadarSer.type, null);
        }
        
        public static CTRadarSer parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRadarSer)getTypeLoader().parse(node, CTRadarSer.type, options);
        }
        
        private Factory() {
        }
    }
}
