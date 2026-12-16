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

public interface CTPieSer extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpieser5248type");
    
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
    
    CTUnsignedInt getExplosion();
    
    boolean isSetExplosion();
    
    void setExplosion(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewExplosion();
    
    void unsetExplosion();
    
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
        
        public static CTPieSer newInstance() {
            return (CTPieSer)getTypeLoader().newInstance(CTPieSer.type, null);
        }
        
        public static CTPieSer newInstance(final XmlOptions options) {
            return (CTPieSer)getTypeLoader().newInstance(CTPieSer.type, options);
        }
        
        public static CTPieSer parse(final String xmlAsString) throws XmlException {
            return (CTPieSer)getTypeLoader().parse(xmlAsString, CTPieSer.type, null);
        }
        
        public static CTPieSer parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPieSer)getTypeLoader().parse(xmlAsString, CTPieSer.type, options);
        }
        
        public static CTPieSer parse(final File file) throws XmlException, IOException {
            return (CTPieSer)getTypeLoader().parse(file, CTPieSer.type, null);
        }
        
        public static CTPieSer parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPieSer)getTypeLoader().parse(file, CTPieSer.type, options);
        }
        
        public static CTPieSer parse(final URL u) throws XmlException, IOException {
            return (CTPieSer)getTypeLoader().parse(u, CTPieSer.type, null);
        }
        
        public static CTPieSer parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPieSer)getTypeLoader().parse(u, CTPieSer.type, options);
        }
        
        public static CTPieSer parse(final InputStream is) throws XmlException, IOException {
            return (CTPieSer)getTypeLoader().parse(is, CTPieSer.type, null);
        }
        
        public static CTPieSer parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPieSer)getTypeLoader().parse(is, CTPieSer.type, options);
        }
        
        public static CTPieSer parse(final Reader r) throws XmlException, IOException {
            return (CTPieSer)getTypeLoader().parse(r, CTPieSer.type, null);
        }
        
        public static CTPieSer parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPieSer)getTypeLoader().parse(r, CTPieSer.type, options);
        }
        
        public static CTPieSer parse(final XMLStreamReader sr) throws XmlException {
            return (CTPieSer)getTypeLoader().parse(sr, CTPieSer.type, null);
        }
        
        public static CTPieSer parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPieSer)getTypeLoader().parse(sr, CTPieSer.type, options);
        }
        
        public static CTPieSer parse(final Node node) throws XmlException {
            return (CTPieSer)getTypeLoader().parse(node, CTPieSer.type, null);
        }
        
        public static CTPieSer parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPieSer)getTypeLoader().parse(node, CTPieSer.type, options);
        }
        
        private Factory() {
        }
    }
}
