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

public interface STCoordinate extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcoordinatefae3type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCoordinate newValue(final Object obj) {
            return (STCoordinate)STCoordinate.type.newValue(obj);
        }
        
        public static STCoordinate newInstance() {
            return (STCoordinate)getTypeLoader().newInstance(STCoordinate.type, null);
        }
        
        public static STCoordinate newInstance(final XmlOptions options) {
            return (STCoordinate)getTypeLoader().newInstance(STCoordinate.type, options);
        }
        
        public static STCoordinate parse(final String xmlAsString) throws XmlException {
            return (STCoordinate)getTypeLoader().parse(xmlAsString, STCoordinate.type, null);
        }
        
        public static STCoordinate parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCoordinate)getTypeLoader().parse(xmlAsString, STCoordinate.type, options);
        }
        
        public static STCoordinate parse(final File file) throws XmlException, IOException {
            return (STCoordinate)getTypeLoader().parse(file, STCoordinate.type, null);
        }
        
        public static STCoordinate parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate)getTypeLoader().parse(file, STCoordinate.type, options);
        }
        
        public static STCoordinate parse(final URL u) throws XmlException, IOException {
            return (STCoordinate)getTypeLoader().parse(u, STCoordinate.type, null);
        }
        
        public static STCoordinate parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate)getTypeLoader().parse(u, STCoordinate.type, options);
        }
        
        public static STCoordinate parse(final InputStream is) throws XmlException, IOException {
            return (STCoordinate)getTypeLoader().parse(is, STCoordinate.type, null);
        }
        
        public static STCoordinate parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate)getTypeLoader().parse(is, STCoordinate.type, options);
        }
        
        public static STCoordinate parse(final Reader r) throws XmlException, IOException {
            return (STCoordinate)getTypeLoader().parse(r, STCoordinate.type, null);
        }
        
        public static STCoordinate parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate)getTypeLoader().parse(r, STCoordinate.type, options);
        }
        
        public static STCoordinate parse(final XMLStreamReader sr) throws XmlException {
            return (STCoordinate)getTypeLoader().parse(sr, STCoordinate.type, null);
        }
        
        public static STCoordinate parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCoordinate)getTypeLoader().parse(sr, STCoordinate.type, options);
        }
        
        public static STCoordinate parse(final Node node) throws XmlException {
            return (STCoordinate)getTypeLoader().parse(node, STCoordinate.type, null);
        }
        
        public static STCoordinate parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCoordinate)getTypeLoader().parse(node, STCoordinate.type, options);
        }
        
        private Factory() {
        }
    }
}
