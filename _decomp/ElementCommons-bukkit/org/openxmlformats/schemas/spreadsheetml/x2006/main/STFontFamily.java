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
import org.apache.xmlbeans.XmlInteger;

public interface STFontFamily extends XmlInteger
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stfontfamily9c6ctype");
    
    int getIntValue();
    
    void setIntValue(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFontFamily newValue(final Object obj) {
            return (STFontFamily)STFontFamily.type.newValue(obj);
        }
        
        public static STFontFamily newInstance() {
            return (STFontFamily)getTypeLoader().newInstance(STFontFamily.type, null);
        }
        
        public static STFontFamily newInstance(final XmlOptions options) {
            return (STFontFamily)getTypeLoader().newInstance(STFontFamily.type, options);
        }
        
        public static STFontFamily parse(final String xmlAsString) throws XmlException {
            return (STFontFamily)getTypeLoader().parse(xmlAsString, STFontFamily.type, null);
        }
        
        public static STFontFamily parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFontFamily)getTypeLoader().parse(xmlAsString, STFontFamily.type, options);
        }
        
        public static STFontFamily parse(final File file) throws XmlException, IOException {
            return (STFontFamily)getTypeLoader().parse(file, STFontFamily.type, null);
        }
        
        public static STFontFamily parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFontFamily)getTypeLoader().parse(file, STFontFamily.type, options);
        }
        
        public static STFontFamily parse(final URL u) throws XmlException, IOException {
            return (STFontFamily)getTypeLoader().parse(u, STFontFamily.type, null);
        }
        
        public static STFontFamily parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFontFamily)getTypeLoader().parse(u, STFontFamily.type, options);
        }
        
        public static STFontFamily parse(final InputStream is) throws XmlException, IOException {
            return (STFontFamily)getTypeLoader().parse(is, STFontFamily.type, null);
        }
        
        public static STFontFamily parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFontFamily)getTypeLoader().parse(is, STFontFamily.type, options);
        }
        
        public static STFontFamily parse(final Reader r) throws XmlException, IOException {
            return (STFontFamily)getTypeLoader().parse(r, STFontFamily.type, null);
        }
        
        public static STFontFamily parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFontFamily)getTypeLoader().parse(r, STFontFamily.type, options);
        }
        
        public static STFontFamily parse(final XMLStreamReader sr) throws XmlException {
            return (STFontFamily)getTypeLoader().parse(sr, STFontFamily.type, null);
        }
        
        public static STFontFamily parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFontFamily)getTypeLoader().parse(sr, STFontFamily.type, options);
        }
        
        public static STFontFamily parse(final Node node) throws XmlException {
            return (STFontFamily)getTypeLoader().parse(node, STFontFamily.type, null);
        }
        
        public static STFontFamily parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFontFamily)getTypeLoader().parse(node, STFontFamily.type, options);
        }
        
        private Factory() {
        }
    }
}
