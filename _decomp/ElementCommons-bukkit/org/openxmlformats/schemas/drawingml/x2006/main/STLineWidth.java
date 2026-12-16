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

public interface STLineWidth extends STCoordinate32Unqualified
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlinewidth8313type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLineWidth newValue(final Object obj) {
            return (STLineWidth)STLineWidth.type.newValue(obj);
        }
        
        public static STLineWidth newInstance() {
            return (STLineWidth)getTypeLoader().newInstance(STLineWidth.type, null);
        }
        
        public static STLineWidth newInstance(final XmlOptions options) {
            return (STLineWidth)getTypeLoader().newInstance(STLineWidth.type, options);
        }
        
        public static STLineWidth parse(final String xmlAsString) throws XmlException {
            return (STLineWidth)getTypeLoader().parse(xmlAsString, STLineWidth.type, null);
        }
        
        public static STLineWidth parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLineWidth)getTypeLoader().parse(xmlAsString, STLineWidth.type, options);
        }
        
        public static STLineWidth parse(final File file) throws XmlException, IOException {
            return (STLineWidth)getTypeLoader().parse(file, STLineWidth.type, null);
        }
        
        public static STLineWidth parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLineWidth)getTypeLoader().parse(file, STLineWidth.type, options);
        }
        
        public static STLineWidth parse(final URL u) throws XmlException, IOException {
            return (STLineWidth)getTypeLoader().parse(u, STLineWidth.type, null);
        }
        
        public static STLineWidth parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLineWidth)getTypeLoader().parse(u, STLineWidth.type, options);
        }
        
        public static STLineWidth parse(final InputStream is) throws XmlException, IOException {
            return (STLineWidth)getTypeLoader().parse(is, STLineWidth.type, null);
        }
        
        public static STLineWidth parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLineWidth)getTypeLoader().parse(is, STLineWidth.type, options);
        }
        
        public static STLineWidth parse(final Reader r) throws XmlException, IOException {
            return (STLineWidth)getTypeLoader().parse(r, STLineWidth.type, null);
        }
        
        public static STLineWidth parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLineWidth)getTypeLoader().parse(r, STLineWidth.type, options);
        }
        
        public static STLineWidth parse(final XMLStreamReader sr) throws XmlException {
            return (STLineWidth)getTypeLoader().parse(sr, STLineWidth.type, null);
        }
        
        public static STLineWidth parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLineWidth)getTypeLoader().parse(sr, STLineWidth.type, options);
        }
        
        public static STLineWidth parse(final Node node) throws XmlException {
            return (STLineWidth)getTypeLoader().parse(node, STLineWidth.type, null);
        }
        
        public static STLineWidth parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLineWidth)getTypeLoader().parse(node, STLineWidth.type, options);
        }
        
        private Factory() {
        }
    }
}
