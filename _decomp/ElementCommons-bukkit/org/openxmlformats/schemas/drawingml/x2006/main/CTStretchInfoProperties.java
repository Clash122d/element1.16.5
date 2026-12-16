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

public interface CTStretchInfoProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstretchinfopropertiesde57type");
    
    CTRelativeRect getFillRect();
    
    boolean isSetFillRect();
    
    void setFillRect(final CTRelativeRect p0);
    
    CTRelativeRect addNewFillRect();
    
    void unsetFillRect();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTStretchInfoProperties newInstance() {
            return (CTStretchInfoProperties)getTypeLoader().newInstance(CTStretchInfoProperties.type, null);
        }
        
        public static CTStretchInfoProperties newInstance(final XmlOptions options) {
            return (CTStretchInfoProperties)getTypeLoader().newInstance(CTStretchInfoProperties.type, options);
        }
        
        public static CTStretchInfoProperties parse(final String xmlAsString) throws XmlException {
            return (CTStretchInfoProperties)getTypeLoader().parse(xmlAsString, CTStretchInfoProperties.type, null);
        }
        
        public static CTStretchInfoProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTStretchInfoProperties)getTypeLoader().parse(xmlAsString, CTStretchInfoProperties.type, options);
        }
        
        public static CTStretchInfoProperties parse(final File file) throws XmlException, IOException {
            return (CTStretchInfoProperties)getTypeLoader().parse(file, CTStretchInfoProperties.type, null);
        }
        
        public static CTStretchInfoProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTStretchInfoProperties)getTypeLoader().parse(file, CTStretchInfoProperties.type, options);
        }
        
        public static CTStretchInfoProperties parse(final URL u) throws XmlException, IOException {
            return (CTStretchInfoProperties)getTypeLoader().parse(u, CTStretchInfoProperties.type, null);
        }
        
        public static CTStretchInfoProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTStretchInfoProperties)getTypeLoader().parse(u, CTStretchInfoProperties.type, options);
        }
        
        public static CTStretchInfoProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTStretchInfoProperties)getTypeLoader().parse(is, CTStretchInfoProperties.type, null);
        }
        
        public static CTStretchInfoProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTStretchInfoProperties)getTypeLoader().parse(is, CTStretchInfoProperties.type, options);
        }
        
        public static CTStretchInfoProperties parse(final Reader r) throws XmlException, IOException {
            return (CTStretchInfoProperties)getTypeLoader().parse(r, CTStretchInfoProperties.type, null);
        }
        
        public static CTStretchInfoProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTStretchInfoProperties)getTypeLoader().parse(r, CTStretchInfoProperties.type, options);
        }
        
        public static CTStretchInfoProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTStretchInfoProperties)getTypeLoader().parse(sr, CTStretchInfoProperties.type, null);
        }
        
        public static CTStretchInfoProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTStretchInfoProperties)getTypeLoader().parse(sr, CTStretchInfoProperties.type, options);
        }
        
        public static CTStretchInfoProperties parse(final Node node) throws XmlException {
            return (CTStretchInfoProperties)getTypeLoader().parse(node, CTStretchInfoProperties.type, null);
        }
        
        public static CTStretchInfoProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTStretchInfoProperties)getTypeLoader().parse(node, CTStretchInfoProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
