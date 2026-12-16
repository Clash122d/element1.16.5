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

public interface STPositiveCoordinate32 extends STCoordinate32Unqualified
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpositivecoordinate321b9btype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPositiveCoordinate32 newValue(final Object obj) {
            return (STPositiveCoordinate32)STPositiveCoordinate32.type.newValue(obj);
        }
        
        public static STPositiveCoordinate32 newInstance() {
            return (STPositiveCoordinate32)getTypeLoader().newInstance(STPositiveCoordinate32.type, null);
        }
        
        public static STPositiveCoordinate32 newInstance(final XmlOptions options) {
            return (STPositiveCoordinate32)getTypeLoader().newInstance(STPositiveCoordinate32.type, options);
        }
        
        public static STPositiveCoordinate32 parse(final String xmlAsString) throws XmlException {
            return (STPositiveCoordinate32)getTypeLoader().parse(xmlAsString, STPositiveCoordinate32.type, null);
        }
        
        public static STPositiveCoordinate32 parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPositiveCoordinate32)getTypeLoader().parse(xmlAsString, STPositiveCoordinate32.type, options);
        }
        
        public static STPositiveCoordinate32 parse(final File file) throws XmlException, IOException {
            return (STPositiveCoordinate32)getTypeLoader().parse(file, STPositiveCoordinate32.type, null);
        }
        
        public static STPositiveCoordinate32 parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveCoordinate32)getTypeLoader().parse(file, STPositiveCoordinate32.type, options);
        }
        
        public static STPositiveCoordinate32 parse(final URL u) throws XmlException, IOException {
            return (STPositiveCoordinate32)getTypeLoader().parse(u, STPositiveCoordinate32.type, null);
        }
        
        public static STPositiveCoordinate32 parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveCoordinate32)getTypeLoader().parse(u, STPositiveCoordinate32.type, options);
        }
        
        public static STPositiveCoordinate32 parse(final InputStream is) throws XmlException, IOException {
            return (STPositiveCoordinate32)getTypeLoader().parse(is, STPositiveCoordinate32.type, null);
        }
        
        public static STPositiveCoordinate32 parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveCoordinate32)getTypeLoader().parse(is, STPositiveCoordinate32.type, options);
        }
        
        public static STPositiveCoordinate32 parse(final Reader r) throws XmlException, IOException {
            return (STPositiveCoordinate32)getTypeLoader().parse(r, STPositiveCoordinate32.type, null);
        }
        
        public static STPositiveCoordinate32 parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveCoordinate32)getTypeLoader().parse(r, STPositiveCoordinate32.type, options);
        }
        
        public static STPositiveCoordinate32 parse(final XMLStreamReader sr) throws XmlException {
            return (STPositiveCoordinate32)getTypeLoader().parse(sr, STPositiveCoordinate32.type, null);
        }
        
        public static STPositiveCoordinate32 parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPositiveCoordinate32)getTypeLoader().parse(sr, STPositiveCoordinate32.type, options);
        }
        
        public static STPositiveCoordinate32 parse(final Node node) throws XmlException {
            return (STPositiveCoordinate32)getTypeLoader().parse(node, STPositiveCoordinate32.type, null);
        }
        
        public static STPositiveCoordinate32 parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPositiveCoordinate32)getTypeLoader().parse(node, STPositiveCoordinate32.type, options);
        }
        
        private Factory() {
        }
    }
}
