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

public interface ThemeDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("themefd26doctype");
    
    CTOfficeStyleSheet getTheme();
    
    void setTheme(final CTOfficeStyleSheet p0);
    
    CTOfficeStyleSheet addNewTheme();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ThemeDocument newInstance() {
            return (ThemeDocument)getTypeLoader().newInstance(ThemeDocument.type, null);
        }
        
        public static ThemeDocument newInstance(final XmlOptions options) {
            return (ThemeDocument)getTypeLoader().newInstance(ThemeDocument.type, options);
        }
        
        public static ThemeDocument parse(final String xmlAsString) throws XmlException {
            return (ThemeDocument)getTypeLoader().parse(xmlAsString, ThemeDocument.type, null);
        }
        
        public static ThemeDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ThemeDocument)getTypeLoader().parse(xmlAsString, ThemeDocument.type, options);
        }
        
        public static ThemeDocument parse(final File file) throws XmlException, IOException {
            return (ThemeDocument)getTypeLoader().parse(file, ThemeDocument.type, null);
        }
        
        public static ThemeDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ThemeDocument)getTypeLoader().parse(file, ThemeDocument.type, options);
        }
        
        public static ThemeDocument parse(final URL u) throws XmlException, IOException {
            return (ThemeDocument)getTypeLoader().parse(u, ThemeDocument.type, null);
        }
        
        public static ThemeDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ThemeDocument)getTypeLoader().parse(u, ThemeDocument.type, options);
        }
        
        public static ThemeDocument parse(final InputStream is) throws XmlException, IOException {
            return (ThemeDocument)getTypeLoader().parse(is, ThemeDocument.type, null);
        }
        
        public static ThemeDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ThemeDocument)getTypeLoader().parse(is, ThemeDocument.type, options);
        }
        
        public static ThemeDocument parse(final Reader r) throws XmlException, IOException {
            return (ThemeDocument)getTypeLoader().parse(r, ThemeDocument.type, null);
        }
        
        public static ThemeDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ThemeDocument)getTypeLoader().parse(r, ThemeDocument.type, options);
        }
        
        public static ThemeDocument parse(final XMLStreamReader sr) throws XmlException {
            return (ThemeDocument)getTypeLoader().parse(sr, ThemeDocument.type, null);
        }
        
        public static ThemeDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ThemeDocument)getTypeLoader().parse(sr, ThemeDocument.type, options);
        }
        
        public static ThemeDocument parse(final Node node) throws XmlException {
            return (ThemeDocument)getTypeLoader().parse(node, ThemeDocument.type, null);
        }
        
        public static ThemeDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (ThemeDocument)getTypeLoader().parse(node, ThemeDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
