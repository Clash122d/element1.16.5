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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNumRef extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnumref062ftype");
    
    String getF();
    
    XmlString xgetF();
    
    void setF(final String p0);
    
    void xsetF(final XmlString p0);
    
    CTNumData getNumCache();
    
    boolean isSetNumCache();
    
    void setNumCache(final CTNumData p0);
    
    CTNumData addNewNumCache();
    
    void unsetNumCache();
    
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
        
        public static CTNumRef newInstance() {
            return (CTNumRef)getTypeLoader().newInstance(CTNumRef.type, null);
        }
        
        public static CTNumRef newInstance(final XmlOptions options) {
            return (CTNumRef)getTypeLoader().newInstance(CTNumRef.type, options);
        }
        
        public static CTNumRef parse(final String xmlAsString) throws XmlException {
            return (CTNumRef)getTypeLoader().parse(xmlAsString, CTNumRef.type, null);
        }
        
        public static CTNumRef parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNumRef)getTypeLoader().parse(xmlAsString, CTNumRef.type, options);
        }
        
        public static CTNumRef parse(final File file) throws XmlException, IOException {
            return (CTNumRef)getTypeLoader().parse(file, CTNumRef.type, null);
        }
        
        public static CTNumRef parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNumRef)getTypeLoader().parse(file, CTNumRef.type, options);
        }
        
        public static CTNumRef parse(final URL u) throws XmlException, IOException {
            return (CTNumRef)getTypeLoader().parse(u, CTNumRef.type, null);
        }
        
        public static CTNumRef parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNumRef)getTypeLoader().parse(u, CTNumRef.type, options);
        }
        
        public static CTNumRef parse(final InputStream is) throws XmlException, IOException {
            return (CTNumRef)getTypeLoader().parse(is, CTNumRef.type, null);
        }
        
        public static CTNumRef parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNumRef)getTypeLoader().parse(is, CTNumRef.type, options);
        }
        
        public static CTNumRef parse(final Reader r) throws XmlException, IOException {
            return (CTNumRef)getTypeLoader().parse(r, CTNumRef.type, null);
        }
        
        public static CTNumRef parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNumRef)getTypeLoader().parse(r, CTNumRef.type, options);
        }
        
        public static CTNumRef parse(final XMLStreamReader sr) throws XmlException {
            return (CTNumRef)getTypeLoader().parse(sr, CTNumRef.type, null);
        }
        
        public static CTNumRef parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNumRef)getTypeLoader().parse(sr, CTNumRef.type, options);
        }
        
        public static CTNumRef parse(final Node node) throws XmlException {
            return (CTNumRef)getTypeLoader().parse(node, CTNumRef.type, null);
        }
        
        public static CTNumRef parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNumRef)getTypeLoader().parse(node, CTNumRef.type, options);
        }
        
        private Factory() {
        }
    }
}
