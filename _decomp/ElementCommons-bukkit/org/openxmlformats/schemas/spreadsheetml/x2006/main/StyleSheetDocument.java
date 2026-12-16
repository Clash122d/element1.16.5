// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface StyleSheetDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stylesheet5d8bdoctype");
    
    CTStylesheet getStyleSheet();
    
    void setStyleSheet(final CTStylesheet p0);
    
    CTStylesheet addNewStyleSheet();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static StyleSheetDocument newInstance() {
            return (StyleSheetDocument)getTypeLoader().newInstance(StyleSheetDocument.type, null);
        }
        
        public static StyleSheetDocument newInstance(final XmlOptions options) {
            return (StyleSheetDocument)getTypeLoader().newInstance(StyleSheetDocument.type, options);
        }
        
        public static StyleSheetDocument parse(final String xmlAsString) throws XmlException {
            return (StyleSheetDocument)getTypeLoader().parse(xmlAsString, StyleSheetDocument.type, null);
        }
        
        public static StyleSheetDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (StyleSheetDocument)getTypeLoader().parse(xmlAsString, StyleSheetDocument.type, options);
        }
        
        public static StyleSheetDocument parse(final File file) throws XmlException, IOException {
            return (StyleSheetDocument)getTypeLoader().parse(file, StyleSheetDocument.type, null);
        }
        
        public static StyleSheetDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetDocument)getTypeLoader().parse(file, StyleSheetDocument.type, options);
        }
        
        public static StyleSheetDocument parse(final URL u) throws XmlException, IOException {
            return (StyleSheetDocument)getTypeLoader().parse(u, StyleSheetDocument.type, null);
        }
        
        public static StyleSheetDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetDocument)getTypeLoader().parse(u, StyleSheetDocument.type, options);
        }
        
        public static StyleSheetDocument parse(final InputStream is) throws XmlException, IOException {
            return (StyleSheetDocument)getTypeLoader().parse(is, StyleSheetDocument.type, null);
        }
        
        public static StyleSheetDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetDocument)getTypeLoader().parse(is, StyleSheetDocument.type, options);
        }
        
        public static StyleSheetDocument parse(final Reader r) throws XmlException, IOException {
            return (StyleSheetDocument)getTypeLoader().parse(r, StyleSheetDocument.type, null);
        }
        
        public static StyleSheetDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetDocument)getTypeLoader().parse(r, StyleSheetDocument.type, options);
        }
        
        public static StyleSheetDocument parse(final XMLStreamReader sr) throws XmlException {
            return (StyleSheetDocument)getTypeLoader().parse(sr, StyleSheetDocument.type, null);
        }
        
        public static StyleSheetDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (StyleSheetDocument)getTypeLoader().parse(sr, StyleSheetDocument.type, options);
        }
        
        public static StyleSheetDocument parse(final Node node) throws XmlException {
            return (StyleSheetDocument)getTypeLoader().parse(node, StyleSheetDocument.type, null);
        }
        
        public static StyleSheetDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (StyleSheetDocument)getTypeLoader().parse(node, StyleSheetDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
