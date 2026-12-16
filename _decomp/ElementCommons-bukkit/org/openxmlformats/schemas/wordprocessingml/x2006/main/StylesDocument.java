// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface StylesDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("styles2732doctype");
    
    CTStyles getStyles();
    
    void setStyles(final CTStyles p0);
    
    CTStyles addNewStyles();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static StylesDocument newInstance() {
            return (StylesDocument)getTypeLoader().newInstance(StylesDocument.type, null);
        }
        
        public static StylesDocument newInstance(final XmlOptions options) {
            return (StylesDocument)getTypeLoader().newInstance(StylesDocument.type, options);
        }
        
        public static StylesDocument parse(final String xmlAsString) throws XmlException {
            return (StylesDocument)getTypeLoader().parse(xmlAsString, StylesDocument.type, null);
        }
        
        public static StylesDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (StylesDocument)getTypeLoader().parse(xmlAsString, StylesDocument.type, options);
        }
        
        public static StylesDocument parse(final File file) throws XmlException, IOException {
            return (StylesDocument)getTypeLoader().parse(file, StylesDocument.type, null);
        }
        
        public static StylesDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (StylesDocument)getTypeLoader().parse(file, StylesDocument.type, options);
        }
        
        public static StylesDocument parse(final URL u) throws XmlException, IOException {
            return (StylesDocument)getTypeLoader().parse(u, StylesDocument.type, null);
        }
        
        public static StylesDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (StylesDocument)getTypeLoader().parse(u, StylesDocument.type, options);
        }
        
        public static StylesDocument parse(final InputStream is) throws XmlException, IOException {
            return (StylesDocument)getTypeLoader().parse(is, StylesDocument.type, null);
        }
        
        public static StylesDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (StylesDocument)getTypeLoader().parse(is, StylesDocument.type, options);
        }
        
        public static StylesDocument parse(final Reader r) throws XmlException, IOException {
            return (StylesDocument)getTypeLoader().parse(r, StylesDocument.type, null);
        }
        
        public static StylesDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (StylesDocument)getTypeLoader().parse(r, StylesDocument.type, options);
        }
        
        public static StylesDocument parse(final XMLStreamReader sr) throws XmlException {
            return (StylesDocument)getTypeLoader().parse(sr, StylesDocument.type, null);
        }
        
        public static StylesDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (StylesDocument)getTypeLoader().parse(sr, StylesDocument.type, options);
        }
        
        public static StylesDocument parse(final Node node) throws XmlException {
            return (StylesDocument)getTypeLoader().parse(node, StylesDocument.type, null);
        }
        
        public static StylesDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (StylesDocument)getTypeLoader().parse(node, StylesDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
