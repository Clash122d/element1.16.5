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

public interface STCoordinate32Unqualified extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcoordinate32unqualifieda9edtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCoordinate32Unqualified newValue(final Object obj) {
            return (STCoordinate32Unqualified)STCoordinate32Unqualified.type.newValue(obj);
        }
        
        public static STCoordinate32Unqualified newInstance() {
            return (STCoordinate32Unqualified)getTypeLoader().newInstance(STCoordinate32Unqualified.type, null);
        }
        
        public static STCoordinate32Unqualified newInstance(final XmlOptions options) {
            return (STCoordinate32Unqualified)getTypeLoader().newInstance(STCoordinate32Unqualified.type, options);
        }
        
        public static STCoordinate32Unqualified parse(final String xmlAsString) throws XmlException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(xmlAsString, STCoordinate32Unqualified.type, null);
        }
        
        public static STCoordinate32Unqualified parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(xmlAsString, STCoordinate32Unqualified.type, options);
        }
        
        public static STCoordinate32Unqualified parse(final File file) throws XmlException, IOException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(file, STCoordinate32Unqualified.type, null);
        }
        
        public static STCoordinate32Unqualified parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(file, STCoordinate32Unqualified.type, options);
        }
        
        public static STCoordinate32Unqualified parse(final URL u) throws XmlException, IOException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(u, STCoordinate32Unqualified.type, null);
        }
        
        public static STCoordinate32Unqualified parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(u, STCoordinate32Unqualified.type, options);
        }
        
        public static STCoordinate32Unqualified parse(final InputStream is) throws XmlException, IOException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(is, STCoordinate32Unqualified.type, null);
        }
        
        public static STCoordinate32Unqualified parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(is, STCoordinate32Unqualified.type, options);
        }
        
        public static STCoordinate32Unqualified parse(final Reader r) throws XmlException, IOException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(r, STCoordinate32Unqualified.type, null);
        }
        
        public static STCoordinate32Unqualified parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(r, STCoordinate32Unqualified.type, options);
        }
        
        public static STCoordinate32Unqualified parse(final XMLStreamReader sr) throws XmlException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(sr, STCoordinate32Unqualified.type, null);
        }
        
        public static STCoordinate32Unqualified parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(sr, STCoordinate32Unqualified.type, options);
        }
        
        public static STCoordinate32Unqualified parse(final Node node) throws XmlException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(node, STCoordinate32Unqualified.type, null);
        }
        
        public static STCoordinate32Unqualified parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCoordinate32Unqualified)getTypeLoader().parse(node, STCoordinate32Unqualified.type, options);
        }
        
        private Factory() {
        }
    }
}
