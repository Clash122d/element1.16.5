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
import org.apache.xmlbeans.XmlLong;

public interface STPositiveCoordinate extends XmlLong
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpositivecoordinatecbfctype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPositiveCoordinate newValue(final Object obj) {
            return (STPositiveCoordinate)STPositiveCoordinate.type.newValue(obj);
        }
        
        public static STPositiveCoordinate newInstance() {
            return (STPositiveCoordinate)getTypeLoader().newInstance(STPositiveCoordinate.type, null);
        }
        
        public static STPositiveCoordinate newInstance(final XmlOptions options) {
            return (STPositiveCoordinate)getTypeLoader().newInstance(STPositiveCoordinate.type, options);
        }
        
        public static STPositiveCoordinate parse(final String xmlAsString) throws XmlException {
            return (STPositiveCoordinate)getTypeLoader().parse(xmlAsString, STPositiveCoordinate.type, null);
        }
        
        public static STPositiveCoordinate parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPositiveCoordinate)getTypeLoader().parse(xmlAsString, STPositiveCoordinate.type, options);
        }
        
        public static STPositiveCoordinate parse(final File file) throws XmlException, IOException {
            return (STPositiveCoordinate)getTypeLoader().parse(file, STPositiveCoordinate.type, null);
        }
        
        public static STPositiveCoordinate parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveCoordinate)getTypeLoader().parse(file, STPositiveCoordinate.type, options);
        }
        
        public static STPositiveCoordinate parse(final URL u) throws XmlException, IOException {
            return (STPositiveCoordinate)getTypeLoader().parse(u, STPositiveCoordinate.type, null);
        }
        
        public static STPositiveCoordinate parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveCoordinate)getTypeLoader().parse(u, STPositiveCoordinate.type, options);
        }
        
        public static STPositiveCoordinate parse(final InputStream is) throws XmlException, IOException {
            return (STPositiveCoordinate)getTypeLoader().parse(is, STPositiveCoordinate.type, null);
        }
        
        public static STPositiveCoordinate parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveCoordinate)getTypeLoader().parse(is, STPositiveCoordinate.type, options);
        }
        
        public static STPositiveCoordinate parse(final Reader r) throws XmlException, IOException {
            return (STPositiveCoordinate)getTypeLoader().parse(r, STPositiveCoordinate.type, null);
        }
        
        public static STPositiveCoordinate parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveCoordinate)getTypeLoader().parse(r, STPositiveCoordinate.type, options);
        }
        
        public static STPositiveCoordinate parse(final XMLStreamReader sr) throws XmlException {
            return (STPositiveCoordinate)getTypeLoader().parse(sr, STPositiveCoordinate.type, null);
        }
        
        public static STPositiveCoordinate parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPositiveCoordinate)getTypeLoader().parse(sr, STPositiveCoordinate.type, options);
        }
        
        public static STPositiveCoordinate parse(final Node node) throws XmlException {
            return (STPositiveCoordinate)getTypeLoader().parse(node, STPositiveCoordinate.type, null);
        }
        
        public static STPositiveCoordinate parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPositiveCoordinate)getTypeLoader().parse(node, STPositiveCoordinate.type, options);
        }
        
        private Factory() {
        }
    }
}
