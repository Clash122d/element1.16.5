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
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSurfaceSer extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsurfaceser3ca9type");
    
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
        
        public static CTSurfaceSer newInstance() {
            return (CTSurfaceSer)getTypeLoader().newInstance(CTSurfaceSer.type, null);
        }
        
        public static CTSurfaceSer newInstance(final XmlOptions options) {
            return (CTSurfaceSer)getTypeLoader().newInstance(CTSurfaceSer.type, options);
        }
        
        public static CTSurfaceSer parse(final String xmlAsString) throws XmlException {
            return (CTSurfaceSer)getTypeLoader().parse(xmlAsString, CTSurfaceSer.type, null);
        }
        
        public static CTSurfaceSer parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSurfaceSer)getTypeLoader().parse(xmlAsString, CTSurfaceSer.type, options);
        }
        
        public static CTSurfaceSer parse(final File file) throws XmlException, IOException {
            return (CTSurfaceSer)getTypeLoader().parse(file, CTSurfaceSer.type, null);
        }
        
        public static CTSurfaceSer parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSurfaceSer)getTypeLoader().parse(file, CTSurfaceSer.type, options);
        }
        
        public static CTSurfaceSer parse(final URL u) throws XmlException, IOException {
            return (CTSurfaceSer)getTypeLoader().parse(u, CTSurfaceSer.type, null);
        }
        
        public static CTSurfaceSer parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSurfaceSer)getTypeLoader().parse(u, CTSurfaceSer.type, options);
        }
        
        public static CTSurfaceSer parse(final InputStream is) throws XmlException, IOException {
            return (CTSurfaceSer)getTypeLoader().parse(is, CTSurfaceSer.type, null);
        }
        
        public static CTSurfaceSer parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSurfaceSer)getTypeLoader().parse(is, CTSurfaceSer.type, options);
        }
        
        public static CTSurfaceSer parse(final Reader r) throws XmlException, IOException {
            return (CTSurfaceSer)getTypeLoader().parse(r, CTSurfaceSer.type, null);
        }
        
        public static CTSurfaceSer parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSurfaceSer)getTypeLoader().parse(r, CTSurfaceSer.type, options);
        }
        
        public static CTSurfaceSer parse(final XMLStreamReader sr) throws XmlException {
            return (CTSurfaceSer)getTypeLoader().parse(sr, CTSurfaceSer.type, null);
        }
        
        public static CTSurfaceSer parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSurfaceSer)getTypeLoader().parse(sr, CTSurfaceSer.type, options);
        }
        
        public static CTSurfaceSer parse(final Node node) throws XmlException {
            return (CTSurfaceSer)getTypeLoader().parse(node, CTSurfaceSer.type, null);
        }
        
        public static CTSurfaceSer parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSurfaceSer)getTypeLoader().parse(node, CTSurfaceSer.type, options);
        }
        
        private Factory() {
        }
    }
}
