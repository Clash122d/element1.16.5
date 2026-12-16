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
import org.apache.xmlbeans.XmlString;

public interface STTextTypeface extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttexttypefacea80ftype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextTypeface newValue(final Object obj) {
            return (STTextTypeface)STTextTypeface.type.newValue(obj);
        }
        
        public static STTextTypeface newInstance() {
            return (STTextTypeface)getTypeLoader().newInstance(STTextTypeface.type, null);
        }
        
        public static STTextTypeface newInstance(final XmlOptions options) {
            return (STTextTypeface)getTypeLoader().newInstance(STTextTypeface.type, options);
        }
        
        public static STTextTypeface parse(final String xmlAsString) throws XmlException {
            return (STTextTypeface)getTypeLoader().parse(xmlAsString, STTextTypeface.type, null);
        }
        
        public static STTextTypeface parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextTypeface)getTypeLoader().parse(xmlAsString, STTextTypeface.type, options);
        }
        
        public static STTextTypeface parse(final File file) throws XmlException, IOException {
            return (STTextTypeface)getTypeLoader().parse(file, STTextTypeface.type, null);
        }
        
        public static STTextTypeface parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextTypeface)getTypeLoader().parse(file, STTextTypeface.type, options);
        }
        
        public static STTextTypeface parse(final URL u) throws XmlException, IOException {
            return (STTextTypeface)getTypeLoader().parse(u, STTextTypeface.type, null);
        }
        
        public static STTextTypeface parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextTypeface)getTypeLoader().parse(u, STTextTypeface.type, options);
        }
        
        public static STTextTypeface parse(final InputStream is) throws XmlException, IOException {
            return (STTextTypeface)getTypeLoader().parse(is, STTextTypeface.type, null);
        }
        
        public static STTextTypeface parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextTypeface)getTypeLoader().parse(is, STTextTypeface.type, options);
        }
        
        public static STTextTypeface parse(final Reader r) throws XmlException, IOException {
            return (STTextTypeface)getTypeLoader().parse(r, STTextTypeface.type, null);
        }
        
        public static STTextTypeface parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextTypeface)getTypeLoader().parse(r, STTextTypeface.type, options);
        }
        
        public static STTextTypeface parse(final XMLStreamReader sr) throws XmlException {
            return (STTextTypeface)getTypeLoader().parse(sr, STTextTypeface.type, null);
        }
        
        public static STTextTypeface parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextTypeface)getTypeLoader().parse(sr, STTextTypeface.type, options);
        }
        
        public static STTextTypeface parse(final Node node) throws XmlException {
            return (STTextTypeface)getTypeLoader().parse(node, STTextTypeface.type, null);
        }
        
        public static STTextTypeface parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextTypeface)getTypeLoader().parse(node, STTextTypeface.type, options);
        }
        
        private Factory() {
        }
    }
}
