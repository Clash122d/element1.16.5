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

public interface LocalElement extends Element
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("localelement2ce2type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static LocalElement newInstance() {
            return (LocalElement)getTypeLoader().newInstance(LocalElement.type, null);
        }
        
        public static LocalElement newInstance(final XmlOptions options) {
            return (LocalElement)getTypeLoader().newInstance(LocalElement.type, options);
        }
        
        public static LocalElement parse(final String xmlAsString) throws XmlException {
            return (LocalElement)getTypeLoader().parse(xmlAsString, LocalElement.type, null);
        }
        
        public static LocalElement parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (LocalElement)getTypeLoader().parse(xmlAsString, LocalElement.type, options);
        }
        
        public static LocalElement parse(final File file) throws XmlException, IOException {
            return (LocalElement)getTypeLoader().parse(file, LocalElement.type, null);
        }
        
        public static LocalElement parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (LocalElement)getTypeLoader().parse(file, LocalElement.type, options);
        }
        
        public static LocalElement parse(final URL u) throws XmlException, IOException {
            return (LocalElement)getTypeLoader().parse(u, LocalElement.type, null);
        }
        
        public static LocalElement parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (LocalElement)getTypeLoader().parse(u, LocalElement.type, options);
        }
        
        public static LocalElement parse(final InputStream is) throws XmlException, IOException {
            return (LocalElement)getTypeLoader().parse(is, LocalElement.type, null);
        }
        
        public static LocalElement parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (LocalElement)getTypeLoader().parse(is, LocalElement.type, options);
        }
        
        public static LocalElement parse(final Reader r) throws XmlException, IOException {
            return (LocalElement)getTypeLoader().parse(r, LocalElement.type, null);
        }
        
        public static LocalElement parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (LocalElement)getTypeLoader().parse(r, LocalElement.type, options);
        }
        
        public static LocalElement parse(final XMLStreamReader sr) throws XmlException {
            return (LocalElement)getTypeLoader().parse(sr, LocalElement.type, null);
        }
        
        public static LocalElement parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (LocalElement)getTypeLoader().parse(sr, LocalElement.type, options);
        }
        
        public static LocalElement parse(final Node node) throws XmlException {
            return (LocalElement)getTypeLoader().parse(node, LocalElement.type, null);
        }
        
        public static LocalElement parse(final Node node, final XmlOptions options) throws XmlException {
            return (LocalElement)getTypeLoader().parse(node, LocalElement.type, options);
        }
        
        private Factory() {
        }
    }
}
