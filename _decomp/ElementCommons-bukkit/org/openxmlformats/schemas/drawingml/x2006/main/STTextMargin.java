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

public interface STTextMargin extends STCoordinate32Unqualified
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextmargin9666type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextMargin newValue(final Object obj) {
            return (STTextMargin)STTextMargin.type.newValue(obj);
        }
        
        public static STTextMargin newInstance() {
            return (STTextMargin)getTypeLoader().newInstance(STTextMargin.type, null);
        }
        
        public static STTextMargin newInstance(final XmlOptions options) {
            return (STTextMargin)getTypeLoader().newInstance(STTextMargin.type, options);
        }
        
        public static STTextMargin parse(final String xmlAsString) throws XmlException {
            return (STTextMargin)getTypeLoader().parse(xmlAsString, STTextMargin.type, null);
        }
        
        public static STTextMargin parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextMargin)getTypeLoader().parse(xmlAsString, STTextMargin.type, options);
        }
        
        public static STTextMargin parse(final File file) throws XmlException, IOException {
            return (STTextMargin)getTypeLoader().parse(file, STTextMargin.type, null);
        }
        
        public static STTextMargin parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextMargin)getTypeLoader().parse(file, STTextMargin.type, options);
        }
        
        public static STTextMargin parse(final URL u) throws XmlException, IOException {
            return (STTextMargin)getTypeLoader().parse(u, STTextMargin.type, null);
        }
        
        public static STTextMargin parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextMargin)getTypeLoader().parse(u, STTextMargin.type, options);
        }
        
        public static STTextMargin parse(final InputStream is) throws XmlException, IOException {
            return (STTextMargin)getTypeLoader().parse(is, STTextMargin.type, null);
        }
        
        public static STTextMargin parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextMargin)getTypeLoader().parse(is, STTextMargin.type, options);
        }
        
        public static STTextMargin parse(final Reader r) throws XmlException, IOException {
            return (STTextMargin)getTypeLoader().parse(r, STTextMargin.type, null);
        }
        
        public static STTextMargin parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextMargin)getTypeLoader().parse(r, STTextMargin.type, options);
        }
        
        public static STTextMargin parse(final XMLStreamReader sr) throws XmlException {
            return (STTextMargin)getTypeLoader().parse(sr, STTextMargin.type, null);
        }
        
        public static STTextMargin parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextMargin)getTypeLoader().parse(sr, STTextMargin.type, options);
        }
        
        public static STTextMargin parse(final Node node) throws XmlException {
            return (STTextMargin)getTypeLoader().parse(node, STTextMargin.type, null);
        }
        
        public static STTextMargin parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextMargin)getTypeLoader().parse(node, STTextMargin.type, options);
        }
        
        private Factory() {
        }
    }
}
