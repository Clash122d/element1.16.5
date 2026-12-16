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

public interface CTStrRef extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstrref5d1atype");
    
    String getF();
    
    XmlString xgetF();
    
    void setF(final String p0);
    
    void xsetF(final XmlString p0);
    
    CTStrData getStrCache();
    
    boolean isSetStrCache();
    
    void setStrCache(final CTStrData p0);
    
    CTStrData addNewStrCache();
    
    void unsetStrCache();
    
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
        
        public static CTStrRef newInstance() {
            return (CTStrRef)getTypeLoader().newInstance(CTStrRef.type, null);
        }
        
        public static CTStrRef newInstance(final XmlOptions options) {
            return (CTStrRef)getTypeLoader().newInstance(CTStrRef.type, options);
        }
        
        public static CTStrRef parse(final String xmlAsString) throws XmlException {
            return (CTStrRef)getTypeLoader().parse(xmlAsString, CTStrRef.type, null);
        }
        
        public static CTStrRef parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTStrRef)getTypeLoader().parse(xmlAsString, CTStrRef.type, options);
        }
        
        public static CTStrRef parse(final File file) throws XmlException, IOException {
            return (CTStrRef)getTypeLoader().parse(file, CTStrRef.type, null);
        }
        
        public static CTStrRef parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTStrRef)getTypeLoader().parse(file, CTStrRef.type, options);
        }
        
        public static CTStrRef parse(final URL u) throws XmlException, IOException {
            return (CTStrRef)getTypeLoader().parse(u, CTStrRef.type, null);
        }
        
        public static CTStrRef parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTStrRef)getTypeLoader().parse(u, CTStrRef.type, options);
        }
        
        public static CTStrRef parse(final InputStream is) throws XmlException, IOException {
            return (CTStrRef)getTypeLoader().parse(is, CTStrRef.type, null);
        }
        
        public static CTStrRef parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTStrRef)getTypeLoader().parse(is, CTStrRef.type, options);
        }
        
        public static CTStrRef parse(final Reader r) throws XmlException, IOException {
            return (CTStrRef)getTypeLoader().parse(r, CTStrRef.type, null);
        }
        
        public static CTStrRef parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTStrRef)getTypeLoader().parse(r, CTStrRef.type, options);
        }
        
        public static CTStrRef parse(final XMLStreamReader sr) throws XmlException {
            return (CTStrRef)getTypeLoader().parse(sr, CTStrRef.type, null);
        }
        
        public static CTStrRef parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTStrRef)getTypeLoader().parse(sr, CTStrRef.type, options);
        }
        
        public static CTStrRef parse(final Node node) throws XmlException {
            return (CTStrRef)getTypeLoader().parse(node, CTStrRef.type, null);
        }
        
        public static CTStrRef parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTStrRef)getTypeLoader().parse(node, CTStrRef.type, options);
        }
        
        private Factory() {
        }
    }
}
