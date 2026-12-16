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
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STTextPoint extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextpoint4284type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextPoint newValue(final Object obj) {
            return (STTextPoint)STTextPoint.type.newValue(obj);
        }
        
        public static STTextPoint newInstance() {
            return (STTextPoint)getTypeLoader().newInstance(STTextPoint.type, null);
        }
        
        public static STTextPoint newInstance(final XmlOptions options) {
            return (STTextPoint)getTypeLoader().newInstance(STTextPoint.type, options);
        }
        
        public static STTextPoint parse(final String xmlAsString) throws XmlException {
            return (STTextPoint)getTypeLoader().parse(xmlAsString, STTextPoint.type, null);
        }
        
        public static STTextPoint parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextPoint)getTypeLoader().parse(xmlAsString, STTextPoint.type, options);
        }
        
        public static STTextPoint parse(final File file) throws XmlException, IOException {
            return (STTextPoint)getTypeLoader().parse(file, STTextPoint.type, null);
        }
        
        public static STTextPoint parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextPoint)getTypeLoader().parse(file, STTextPoint.type, options);
        }
        
        public static STTextPoint parse(final URL u) throws XmlException, IOException {
            return (STTextPoint)getTypeLoader().parse(u, STTextPoint.type, null);
        }
        
        public static STTextPoint parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextPoint)getTypeLoader().parse(u, STTextPoint.type, options);
        }
        
        public static STTextPoint parse(final InputStream is) throws XmlException, IOException {
            return (STTextPoint)getTypeLoader().parse(is, STTextPoint.type, null);
        }
        
        public static STTextPoint parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextPoint)getTypeLoader().parse(is, STTextPoint.type, options);
        }
        
        public static STTextPoint parse(final Reader r) throws XmlException, IOException {
            return (STTextPoint)getTypeLoader().parse(r, STTextPoint.type, null);
        }
        
        public static STTextPoint parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextPoint)getTypeLoader().parse(r, STTextPoint.type, options);
        }
        
        public static STTextPoint parse(final XMLStreamReader sr) throws XmlException {
            return (STTextPoint)getTypeLoader().parse(sr, STTextPoint.type, null);
        }
        
        public static STTextPoint parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextPoint)getTypeLoader().parse(sr, STTextPoint.type, options);
        }
        
        public static STTextPoint parse(final Node node) throws XmlException {
            return (STTextPoint)getTypeLoader().parse(node, STTextPoint.type, null);
        }
        
        public static STTextPoint parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextPoint)getTypeLoader().parse(node, STTextPoint.type, options);
        }
        
        private Factory() {
        }
    }
}
