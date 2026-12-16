// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLSCHEMA.TypeSystemHolder;
import org.apache.xmlbeans.SchemaType;

public interface LocalSimpleType extends SimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("localsimpletype410etype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static LocalSimpleType newInstance() {
            return (LocalSimpleType)getTypeLoader().newInstance(LocalSimpleType.type, null);
        }
        
        public static LocalSimpleType newInstance(final XmlOptions options) {
            return (LocalSimpleType)getTypeLoader().newInstance(LocalSimpleType.type, options);
        }
        
        public static LocalSimpleType parse(final String xmlAsString) throws XmlException {
            return (LocalSimpleType)getTypeLoader().parse(xmlAsString, LocalSimpleType.type, null);
        }
        
        public static LocalSimpleType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (LocalSimpleType)getTypeLoader().parse(xmlAsString, LocalSimpleType.type, options);
        }
        
        public static LocalSimpleType parse(final File file) throws XmlException, IOException {
            return (LocalSimpleType)getTypeLoader().parse(file, LocalSimpleType.type, null);
        }
        
        public static LocalSimpleType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (LocalSimpleType)getTypeLoader().parse(file, LocalSimpleType.type, options);
        }
        
        public static LocalSimpleType parse(final URL u) throws XmlException, IOException {
            return (LocalSimpleType)getTypeLoader().parse(u, LocalSimpleType.type, null);
        }
        
        public static LocalSimpleType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (LocalSimpleType)getTypeLoader().parse(u, LocalSimpleType.type, options);
        }
        
        public static LocalSimpleType parse(final InputStream is) throws XmlException, IOException {
            return (LocalSimpleType)getTypeLoader().parse(is, LocalSimpleType.type, null);
        }
        
        public static LocalSimpleType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (LocalSimpleType)getTypeLoader().parse(is, LocalSimpleType.type, options);
        }
        
        public static LocalSimpleType parse(final Reader r) throws XmlException, IOException {
            return (LocalSimpleType)getTypeLoader().parse(r, LocalSimpleType.type, null);
        }
        
        public static LocalSimpleType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (LocalSimpleType)getTypeLoader().parse(r, LocalSimpleType.type, options);
        }
        
        public static LocalSimpleType parse(final XMLStreamReader sr) throws XmlException {
            return (LocalSimpleType)getTypeLoader().parse(sr, LocalSimpleType.type, null);
        }
        
        public static LocalSimpleType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (LocalSimpleType)getTypeLoader().parse(sr, LocalSimpleType.type, options);
        }
        
        public static LocalSimpleType parse(final Node node) throws XmlException {
            return (LocalSimpleType)getTypeLoader().parse(node, LocalSimpleType.type, null);
        }
        
        public static LocalSimpleType parse(final Node node, final XmlOptions options) throws XmlException {
            return (LocalSimpleType)getTypeLoader().parse(node, LocalSimpleType.type, options);
        }
        
        private Factory() {
        }
    }
}
