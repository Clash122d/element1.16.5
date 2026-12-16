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
import org.apache.xmlbeans.XmlInt;

public interface STTextFontSize extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextfontsizeb3a8type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextFontSize newValue(final Object obj) {
            return (STTextFontSize)STTextFontSize.type.newValue(obj);
        }
        
        public static STTextFontSize newInstance() {
            return (STTextFontSize)getTypeLoader().newInstance(STTextFontSize.type, null);
        }
        
        public static STTextFontSize newInstance(final XmlOptions options) {
            return (STTextFontSize)getTypeLoader().newInstance(STTextFontSize.type, options);
        }
        
        public static STTextFontSize parse(final String xmlAsString) throws XmlException {
            return (STTextFontSize)getTypeLoader().parse(xmlAsString, STTextFontSize.type, null);
        }
        
        public static STTextFontSize parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextFontSize)getTypeLoader().parse(xmlAsString, STTextFontSize.type, options);
        }
        
        public static STTextFontSize parse(final File file) throws XmlException, IOException {
            return (STTextFontSize)getTypeLoader().parse(file, STTextFontSize.type, null);
        }
        
        public static STTextFontSize parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontSize)getTypeLoader().parse(file, STTextFontSize.type, options);
        }
        
        public static STTextFontSize parse(final URL u) throws XmlException, IOException {
            return (STTextFontSize)getTypeLoader().parse(u, STTextFontSize.type, null);
        }
        
        public static STTextFontSize parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontSize)getTypeLoader().parse(u, STTextFontSize.type, options);
        }
        
        public static STTextFontSize parse(final InputStream is) throws XmlException, IOException {
            return (STTextFontSize)getTypeLoader().parse(is, STTextFontSize.type, null);
        }
        
        public static STTextFontSize parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontSize)getTypeLoader().parse(is, STTextFontSize.type, options);
        }
        
        public static STTextFontSize parse(final Reader r) throws XmlException, IOException {
            return (STTextFontSize)getTypeLoader().parse(r, STTextFontSize.type, null);
        }
        
        public static STTextFontSize parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextFontSize)getTypeLoader().parse(r, STTextFontSize.type, options);
        }
        
        public static STTextFontSize parse(final XMLStreamReader sr) throws XmlException {
            return (STTextFontSize)getTypeLoader().parse(sr, STTextFontSize.type, null);
        }
        
        public static STTextFontSize parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextFontSize)getTypeLoader().parse(sr, STTextFontSize.type, options);
        }
        
        public static STTextFontSize parse(final Node node) throws XmlException {
            return (STTextFontSize)getTypeLoader().parse(node, STTextFontSize.type, null);
        }
        
        public static STTextFontSize parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextFontSize)getTypeLoader().parse(node, STTextFontSize.type, options);
        }
        
        private Factory() {
        }
    }
}
