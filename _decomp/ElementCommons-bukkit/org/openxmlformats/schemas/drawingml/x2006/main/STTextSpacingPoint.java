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

public interface STTextSpacingPoint extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextspacingpointdd05type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextSpacingPoint newValue(final Object obj) {
            return (STTextSpacingPoint)STTextSpacingPoint.type.newValue(obj);
        }
        
        public static STTextSpacingPoint newInstance() {
            return (STTextSpacingPoint)getTypeLoader().newInstance(STTextSpacingPoint.type, null);
        }
        
        public static STTextSpacingPoint newInstance(final XmlOptions options) {
            return (STTextSpacingPoint)getTypeLoader().newInstance(STTextSpacingPoint.type, options);
        }
        
        public static STTextSpacingPoint parse(final String xmlAsString) throws XmlException {
            return (STTextSpacingPoint)getTypeLoader().parse(xmlAsString, STTextSpacingPoint.type, null);
        }
        
        public static STTextSpacingPoint parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextSpacingPoint)getTypeLoader().parse(xmlAsString, STTextSpacingPoint.type, options);
        }
        
        public static STTextSpacingPoint parse(final File file) throws XmlException, IOException {
            return (STTextSpacingPoint)getTypeLoader().parse(file, STTextSpacingPoint.type, null);
        }
        
        public static STTextSpacingPoint parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPoint)getTypeLoader().parse(file, STTextSpacingPoint.type, options);
        }
        
        public static STTextSpacingPoint parse(final URL u) throws XmlException, IOException {
            return (STTextSpacingPoint)getTypeLoader().parse(u, STTextSpacingPoint.type, null);
        }
        
        public static STTextSpacingPoint parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPoint)getTypeLoader().parse(u, STTextSpacingPoint.type, options);
        }
        
        public static STTextSpacingPoint parse(final InputStream is) throws XmlException, IOException {
            return (STTextSpacingPoint)getTypeLoader().parse(is, STTextSpacingPoint.type, null);
        }
        
        public static STTextSpacingPoint parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPoint)getTypeLoader().parse(is, STTextSpacingPoint.type, options);
        }
        
        public static STTextSpacingPoint parse(final Reader r) throws XmlException, IOException {
            return (STTextSpacingPoint)getTypeLoader().parse(r, STTextSpacingPoint.type, null);
        }
        
        public static STTextSpacingPoint parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPoint)getTypeLoader().parse(r, STTextSpacingPoint.type, options);
        }
        
        public static STTextSpacingPoint parse(final XMLStreamReader sr) throws XmlException {
            return (STTextSpacingPoint)getTypeLoader().parse(sr, STTextSpacingPoint.type, null);
        }
        
        public static STTextSpacingPoint parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextSpacingPoint)getTypeLoader().parse(sr, STTextSpacingPoint.type, options);
        }
        
        public static STTextSpacingPoint parse(final Node node) throws XmlException {
            return (STTextSpacingPoint)getTypeLoader().parse(node, STTextSpacingPoint.type, null);
        }
        
        public static STTextSpacingPoint parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextSpacingPoint)getTypeLoader().parse(node, STTextSpacingPoint.type, options);
        }
        
        private Factory() {
        }
    }
}
