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

public interface STCoordinateUnqualified extends XmlLong
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcoordinateunqualified6d2ctype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCoordinateUnqualified newValue(final Object obj) {
            return (STCoordinateUnqualified)STCoordinateUnqualified.type.newValue(obj);
        }
        
        public static STCoordinateUnqualified newInstance() {
            return (STCoordinateUnqualified)getTypeLoader().newInstance(STCoordinateUnqualified.type, null);
        }
        
        public static STCoordinateUnqualified newInstance(final XmlOptions options) {
            return (STCoordinateUnqualified)getTypeLoader().newInstance(STCoordinateUnqualified.type, options);
        }
        
        public static STCoordinateUnqualified parse(final String xmlAsString) throws XmlException {
            return (STCoordinateUnqualified)getTypeLoader().parse(xmlAsString, STCoordinateUnqualified.type, null);
        }
        
        public static STCoordinateUnqualified parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCoordinateUnqualified)getTypeLoader().parse(xmlAsString, STCoordinateUnqualified.type, options);
        }
        
        public static STCoordinateUnqualified parse(final File file) throws XmlException, IOException {
            return (STCoordinateUnqualified)getTypeLoader().parse(file, STCoordinateUnqualified.type, null);
        }
        
        public static STCoordinateUnqualified parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinateUnqualified)getTypeLoader().parse(file, STCoordinateUnqualified.type, options);
        }
        
        public static STCoordinateUnqualified parse(final URL u) throws XmlException, IOException {
            return (STCoordinateUnqualified)getTypeLoader().parse(u, STCoordinateUnqualified.type, null);
        }
        
        public static STCoordinateUnqualified parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinateUnqualified)getTypeLoader().parse(u, STCoordinateUnqualified.type, options);
        }
        
        public static STCoordinateUnqualified parse(final InputStream is) throws XmlException, IOException {
            return (STCoordinateUnqualified)getTypeLoader().parse(is, STCoordinateUnqualified.type, null);
        }
        
        public static STCoordinateUnqualified parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinateUnqualified)getTypeLoader().parse(is, STCoordinateUnqualified.type, options);
        }
        
        public static STCoordinateUnqualified parse(final Reader r) throws XmlException, IOException {
            return (STCoordinateUnqualified)getTypeLoader().parse(r, STCoordinateUnqualified.type, null);
        }
        
        public static STCoordinateUnqualified parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCoordinateUnqualified)getTypeLoader().parse(r, STCoordinateUnqualified.type, options);
        }
        
        public static STCoordinateUnqualified parse(final XMLStreamReader sr) throws XmlException {
            return (STCoordinateUnqualified)getTypeLoader().parse(sr, STCoordinateUnqualified.type, null);
        }
        
        public static STCoordinateUnqualified parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCoordinateUnqualified)getTypeLoader().parse(sr, STCoordinateUnqualified.type, options);
        }
        
        public static STCoordinateUnqualified parse(final Node node) throws XmlException {
            return (STCoordinateUnqualified)getTypeLoader().parse(node, STCoordinateUnqualified.type, null);
        }
        
        public static STCoordinateUnqualified parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCoordinateUnqualified)getTypeLoader().parse(node, STCoordinateUnqualified.type, options);
        }
        
        private Factory() {
        }
    }
}
