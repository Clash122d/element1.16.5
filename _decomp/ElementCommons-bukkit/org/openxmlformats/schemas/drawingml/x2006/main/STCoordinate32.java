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

public interface STCoordinate32 extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcoordinate322cc2type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCoordinate32 newValue(final Object obj) {
            return (STCoordinate32)STCoordinate32.type.newValue(obj);
        }
        
        public static STCoordinate32 newInstance() {
            return (STCoordinate32)getTypeLoader().newInstance(STCoordinate32.type, null);
        }
        
        public static STCoordinate32 newInstance(final XmlOptions options) {
            return (STCoordinate32)getTypeLoader().newInstance(STCoordinate32.type, options);
        }
        
        public static STCoordinate32 parse(final String xmlAsString) throws XmlException {
            return (STCoordinate32)getTypeLoader().parse(xmlAsString, STCoordinate32.type, null);
        }
        
        public static STCoordinate32 parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCoordinate32)getTypeLoader().parse(xmlAsString, STCoordinate32.type, options);
        }
        
        public static STCoordinate32 parse(final File file) throws XmlException, IOException {
            return (STCoordinate32)getTypeLoader().parse(file, STCoordinate32.type, null);
        }
        
        public static STCoordinate32 parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate32)getTypeLoader().parse(file, STCoordinate32.type, options);
        }
        
        public static STCoordinate32 parse(final URL u) throws XmlException, IOException {
            return (STCoordinate32)getTypeLoader().parse(u, STCoordinate32.type, null);
        }
        
        public static STCoordinate32 parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate32)getTypeLoader().parse(u, STCoordinate32.type, options);
        }
        
        public static STCoordinate32 parse(final InputStream is) throws XmlException, IOException {
            return (STCoordinate32)getTypeLoader().parse(is, STCoordinate32.type, null);
        }
        
        public static STCoordinate32 parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate32)getTypeLoader().parse(is, STCoordinate32.type, options);
        }
        
        public static STCoordinate32 parse(final Reader r) throws XmlException, IOException {
            return (STCoordinate32)getTypeLoader().parse(r, STCoordinate32.type, null);
        }
        
        public static STCoordinate32 parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate32)getTypeLoader().parse(r, STCoordinate32.type, options);
        }
        
        public static STCoordinate32 parse(final XMLStreamReader sr) throws XmlException {
            return (STCoordinate32)getTypeLoader().parse(sr, STCoordinate32.type, null);
        }
        
        public static STCoordinate32 parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCoordinate32)getTypeLoader().parse(sr, STCoordinate32.type, options);
        }
        
        public static STCoordinate32 parse(final Node node) throws XmlException {
            return (STCoordinate32)getTypeLoader().parse(node, STCoordinate32.type, null);
        }
        
        public static STCoordinate32 parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCoordinate32)getTypeLoader().parse(node, STCoordinate32.type, options);
        }
        
        private Factory() {
        }
    }
}
