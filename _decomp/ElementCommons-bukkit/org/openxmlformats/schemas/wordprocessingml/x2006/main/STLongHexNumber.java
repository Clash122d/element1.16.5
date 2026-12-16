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
import org.apache.xmlbeans.XmlHexBinary;

public interface STLongHexNumber extends XmlHexBinary
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlonghexnumberd6batype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLongHexNumber newValue(final Object obj) {
            return (STLongHexNumber)STLongHexNumber.type.newValue(obj);
        }
        
        public static STLongHexNumber newInstance() {
            return (STLongHexNumber)getTypeLoader().newInstance(STLongHexNumber.type, null);
        }
        
        public static STLongHexNumber newInstance(final XmlOptions options) {
            return (STLongHexNumber)getTypeLoader().newInstance(STLongHexNumber.type, options);
        }
        
        public static STLongHexNumber parse(final String xmlAsString) throws XmlException {
            return (STLongHexNumber)getTypeLoader().parse(xmlAsString, STLongHexNumber.type, null);
        }
        
        public static STLongHexNumber parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLongHexNumber)getTypeLoader().parse(xmlAsString, STLongHexNumber.type, options);
        }
        
        public static STLongHexNumber parse(final File file) throws XmlException, IOException {
            return (STLongHexNumber)getTypeLoader().parse(file, STLongHexNumber.type, null);
        }
        
        public static STLongHexNumber parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLongHexNumber)getTypeLoader().parse(file, STLongHexNumber.type, options);
        }
        
        public static STLongHexNumber parse(final URL u) throws XmlException, IOException {
            return (STLongHexNumber)getTypeLoader().parse(u, STLongHexNumber.type, null);
        }
        
        public static STLongHexNumber parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLongHexNumber)getTypeLoader().parse(u, STLongHexNumber.type, options);
        }
        
        public static STLongHexNumber parse(final InputStream is) throws XmlException, IOException {
            return (STLongHexNumber)getTypeLoader().parse(is, STLongHexNumber.type, null);
        }
        
        public static STLongHexNumber parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLongHexNumber)getTypeLoader().parse(is, STLongHexNumber.type, options);
        }
        
        public static STLongHexNumber parse(final Reader r) throws XmlException, IOException {
            return (STLongHexNumber)getTypeLoader().parse(r, STLongHexNumber.type, null);
        }
        
        public static STLongHexNumber parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLongHexNumber)getTypeLoader().parse(r, STLongHexNumber.type, options);
        }
        
        public static STLongHexNumber parse(final XMLStreamReader sr) throws XmlException {
            return (STLongHexNumber)getTypeLoader().parse(sr, STLongHexNumber.type, null);
        }
        
        public static STLongHexNumber parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLongHexNumber)getTypeLoader().parse(sr, STLongHexNumber.type, options);
        }
        
        public static STLongHexNumber parse(final Node node) throws XmlException {
            return (STLongHexNumber)getTypeLoader().parse(node, STLongHexNumber.type, null);
        }
        
        public static STLongHexNumber parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLongHexNumber)getTypeLoader().parse(node, STLongHexNumber.type, options);
        }
        
        private Factory() {
        }
    }
}
