// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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

public interface StyleSheetsType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stylesheetstypeb706type");
    
    List<StyleSheetType> getStyleSheetList();
    
    StyleSheetType[] getStyleSheetArray();
    
    StyleSheetType getStyleSheetArray(final int p0);
    
    int sizeOfStyleSheetArray();
    
    void setStyleSheetArray(final StyleSheetType[] p0);
    
    void setStyleSheetArray(final int p0, final StyleSheetType p1);
    
    StyleSheetType insertNewStyleSheet(final int p0);
    
    StyleSheetType addNewStyleSheet();
    
    void removeStyleSheet(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static StyleSheetsType newInstance() {
            return (StyleSheetsType)getTypeLoader().newInstance(StyleSheetsType.type, null);
        }
        
        public static StyleSheetsType newInstance(final XmlOptions options) {
            return (StyleSheetsType)getTypeLoader().newInstance(StyleSheetsType.type, options);
        }
        
        public static StyleSheetsType parse(final String xmlAsString) throws XmlException {
            return (StyleSheetsType)getTypeLoader().parse(xmlAsString, StyleSheetsType.type, null);
        }
        
        public static StyleSheetsType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (StyleSheetsType)getTypeLoader().parse(xmlAsString, StyleSheetsType.type, options);
        }
        
        public static StyleSheetsType parse(final File file) throws XmlException, IOException {
            return (StyleSheetsType)getTypeLoader().parse(file, StyleSheetsType.type, null);
        }
        
        public static StyleSheetsType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetsType)getTypeLoader().parse(file, StyleSheetsType.type, options);
        }
        
        public static StyleSheetsType parse(final URL u) throws XmlException, IOException {
            return (StyleSheetsType)getTypeLoader().parse(u, StyleSheetsType.type, null);
        }
        
        public static StyleSheetsType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetsType)getTypeLoader().parse(u, StyleSheetsType.type, options);
        }
        
        public static StyleSheetsType parse(final InputStream is) throws XmlException, IOException {
            return (StyleSheetsType)getTypeLoader().parse(is, StyleSheetsType.type, null);
        }
        
        public static StyleSheetsType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetsType)getTypeLoader().parse(is, StyleSheetsType.type, options);
        }
        
        public static StyleSheetsType parse(final Reader r) throws XmlException, IOException {
            return (StyleSheetsType)getTypeLoader().parse(r, StyleSheetsType.type, null);
        }
        
        public static StyleSheetsType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetsType)getTypeLoader().parse(r, StyleSheetsType.type, options);
        }
        
        public static StyleSheetsType parse(final XMLStreamReader sr) throws XmlException {
            return (StyleSheetsType)getTypeLoader().parse(sr, StyleSheetsType.type, null);
        }
        
        public static StyleSheetsType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (StyleSheetsType)getTypeLoader().parse(sr, StyleSheetsType.type, options);
        }
        
        public static StyleSheetsType parse(final Node node) throws XmlException {
            return (StyleSheetsType)getTypeLoader().parse(node, StyleSheetsType.type, null);
        }
        
        public static StyleSheetsType parse(final Node node, final XmlOptions options) throws XmlException {
            return (StyleSheetsType)getTypeLoader().parse(node, StyleSheetsType.type, options);
        }
        
        private Factory() {
        }
    }
}
