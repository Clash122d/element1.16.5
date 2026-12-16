// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13;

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
import org.apache.xmlbeans.XmlObject;

public interface AnyType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anytype96c8type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static AnyType newInstance() {
            return (AnyType)getTypeLoader().newInstance(AnyType.type, null);
        }
        
        public static AnyType newInstance(final XmlOptions options) {
            return (AnyType)getTypeLoader().newInstance(AnyType.type, options);
        }
        
        public static AnyType parse(final String xmlAsString) throws XmlException {
            return (AnyType)getTypeLoader().parse(xmlAsString, AnyType.type, null);
        }
        
        public static AnyType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (AnyType)getTypeLoader().parse(xmlAsString, AnyType.type, options);
        }
        
        public static AnyType parse(final File file) throws XmlException, IOException {
            return (AnyType)getTypeLoader().parse(file, AnyType.type, null);
        }
        
        public static AnyType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (AnyType)getTypeLoader().parse(file, AnyType.type, options);
        }
        
        public static AnyType parse(final URL u) throws XmlException, IOException {
            return (AnyType)getTypeLoader().parse(u, AnyType.type, null);
        }
        
        public static AnyType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (AnyType)getTypeLoader().parse(u, AnyType.type, options);
        }
        
        public static AnyType parse(final InputStream is) throws XmlException, IOException {
            return (AnyType)getTypeLoader().parse(is, AnyType.type, null);
        }
        
        public static AnyType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (AnyType)getTypeLoader().parse(is, AnyType.type, options);
        }
        
        public static AnyType parse(final Reader r) throws XmlException, IOException {
            return (AnyType)getTypeLoader().parse(r, AnyType.type, null);
        }
        
        public static AnyType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (AnyType)getTypeLoader().parse(r, AnyType.type, options);
        }
        
        public static AnyType parse(final XMLStreamReader sr) throws XmlException {
            return (AnyType)getTypeLoader().parse(sr, AnyType.type, null);
        }
        
        public static AnyType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (AnyType)getTypeLoader().parse(sr, AnyType.type, options);
        }
        
        public static AnyType parse(final Node node) throws XmlException {
            return (AnyType)getTypeLoader().parse(node, AnyType.type, null);
        }
        
        public static AnyType parse(final Node node, final XmlOptions options) throws XmlException {
            return (AnyType)getTypeLoader().parse(node, AnyType.type, options);
        }
        
        private Factory() {
        }
    }
}
