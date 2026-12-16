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

public interface SimpleExtensionType extends ExtensionType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("simpleextensiontypee0detype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SimpleExtensionType newInstance() {
            return (SimpleExtensionType)getTypeLoader().newInstance(SimpleExtensionType.type, null);
        }
        
        public static SimpleExtensionType newInstance(final XmlOptions options) {
            return (SimpleExtensionType)getTypeLoader().newInstance(SimpleExtensionType.type, options);
        }
        
        public static SimpleExtensionType parse(final String xmlAsString) throws XmlException {
            return (SimpleExtensionType)getTypeLoader().parse(xmlAsString, SimpleExtensionType.type, null);
        }
        
        public static SimpleExtensionType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SimpleExtensionType)getTypeLoader().parse(xmlAsString, SimpleExtensionType.type, options);
        }
        
        public static SimpleExtensionType parse(final File file) throws XmlException, IOException {
            return (SimpleExtensionType)getTypeLoader().parse(file, SimpleExtensionType.type, null);
        }
        
        public static SimpleExtensionType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SimpleExtensionType)getTypeLoader().parse(file, SimpleExtensionType.type, options);
        }
        
        public static SimpleExtensionType parse(final URL u) throws XmlException, IOException {
            return (SimpleExtensionType)getTypeLoader().parse(u, SimpleExtensionType.type, null);
        }
        
        public static SimpleExtensionType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SimpleExtensionType)getTypeLoader().parse(u, SimpleExtensionType.type, options);
        }
        
        public static SimpleExtensionType parse(final InputStream is) throws XmlException, IOException {
            return (SimpleExtensionType)getTypeLoader().parse(is, SimpleExtensionType.type, null);
        }
        
        public static SimpleExtensionType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SimpleExtensionType)getTypeLoader().parse(is, SimpleExtensionType.type, options);
        }
        
        public static SimpleExtensionType parse(final Reader r) throws XmlException, IOException {
            return (SimpleExtensionType)getTypeLoader().parse(r, SimpleExtensionType.type, null);
        }
        
        public static SimpleExtensionType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SimpleExtensionType)getTypeLoader().parse(r, SimpleExtensionType.type, options);
        }
        
        public static SimpleExtensionType parse(final XMLStreamReader sr) throws XmlException {
            return (SimpleExtensionType)getTypeLoader().parse(sr, SimpleExtensionType.type, null);
        }
        
        public static SimpleExtensionType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SimpleExtensionType)getTypeLoader().parse(sr, SimpleExtensionType.type, options);
        }
        
        public static SimpleExtensionType parse(final Node node) throws XmlException {
            return (SimpleExtensionType)getTypeLoader().parse(node, SimpleExtensionType.type, null);
        }
        
        public static SimpleExtensionType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SimpleExtensionType)getTypeLoader().parse(node, SimpleExtensionType.type, options);
        }
        
        private Factory() {
        }
    }
}
