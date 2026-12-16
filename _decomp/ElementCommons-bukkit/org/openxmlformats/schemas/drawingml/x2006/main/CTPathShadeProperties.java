// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPathShadeProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpathshadeproperties7ccctype");
    
    CTRelativeRect getFillToRect();
    
    boolean isSetFillToRect();
    
    void setFillToRect(final CTRelativeRect p0);
    
    CTRelativeRect addNewFillToRect();
    
    void unsetFillToRect();
    
    STPathShadeType.Enum getPath();
    
    STPathShadeType xgetPath();
    
    boolean isSetPath();
    
    void setPath(final STPathShadeType.Enum p0);
    
    void xsetPath(final STPathShadeType p0);
    
    void unsetPath();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPathShadeProperties newInstance() {
            return (CTPathShadeProperties)getTypeLoader().newInstance(CTPathShadeProperties.type, null);
        }
        
        public static CTPathShadeProperties newInstance(final XmlOptions options) {
            return (CTPathShadeProperties)getTypeLoader().newInstance(CTPathShadeProperties.type, options);
        }
        
        public static CTPathShadeProperties parse(final String xmlAsString) throws XmlException {
            return (CTPathShadeProperties)getTypeLoader().parse(xmlAsString, CTPathShadeProperties.type, null);
        }
        
        public static CTPathShadeProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPathShadeProperties)getTypeLoader().parse(xmlAsString, CTPathShadeProperties.type, options);
        }
        
        public static CTPathShadeProperties parse(final File file) throws XmlException, IOException {
            return (CTPathShadeProperties)getTypeLoader().parse(file, CTPathShadeProperties.type, null);
        }
        
        public static CTPathShadeProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPathShadeProperties)getTypeLoader().parse(file, CTPathShadeProperties.type, options);
        }
        
        public static CTPathShadeProperties parse(final URL u) throws XmlException, IOException {
            return (CTPathShadeProperties)getTypeLoader().parse(u, CTPathShadeProperties.type, null);
        }
        
        public static CTPathShadeProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPathShadeProperties)getTypeLoader().parse(u, CTPathShadeProperties.type, options);
        }
        
        public static CTPathShadeProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTPathShadeProperties)getTypeLoader().parse(is, CTPathShadeProperties.type, null);
        }
        
        public static CTPathShadeProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPathShadeProperties)getTypeLoader().parse(is, CTPathShadeProperties.type, options);
        }
        
        public static CTPathShadeProperties parse(final Reader r) throws XmlException, IOException {
            return (CTPathShadeProperties)getTypeLoader().parse(r, CTPathShadeProperties.type, null);
        }
        
        public static CTPathShadeProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPathShadeProperties)getTypeLoader().parse(r, CTPathShadeProperties.type, options);
        }
        
        public static CTPathShadeProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTPathShadeProperties)getTypeLoader().parse(sr, CTPathShadeProperties.type, null);
        }
        
        public static CTPathShadeProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPathShadeProperties)getTypeLoader().parse(sr, CTPathShadeProperties.type, options);
        }
        
        public static CTPathShadeProperties parse(final Node node) throws XmlException {
            return (CTPathShadeProperties)getTypeLoader().parse(node, CTPathShadeProperties.type, null);
        }
        
        public static CTPathShadeProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPathShadeProperties)getTypeLoader().parse(node, CTPathShadeProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
