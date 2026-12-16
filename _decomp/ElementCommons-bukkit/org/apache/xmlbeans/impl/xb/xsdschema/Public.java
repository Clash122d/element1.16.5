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
import org.apache.xmlbeans.XmlToken;

public interface Public extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("publicf3catype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static Public newValue(final Object obj) {
            return (Public)Public.type.newValue(obj);
        }
        
        public static Public newInstance() {
            return (Public)getTypeLoader().newInstance(Public.type, null);
        }
        
        public static Public newInstance(final XmlOptions options) {
            return (Public)getTypeLoader().newInstance(Public.type, options);
        }
        
        public static Public parse(final String xmlAsString) throws XmlException {
            return (Public)getTypeLoader().parse(xmlAsString, Public.type, null);
        }
        
        public static Public parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (Public)getTypeLoader().parse(xmlAsString, Public.type, options);
        }
        
        public static Public parse(final File file) throws XmlException, IOException {
            return (Public)getTypeLoader().parse(file, Public.type, null);
        }
        
        public static Public parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (Public)getTypeLoader().parse(file, Public.type, options);
        }
        
        public static Public parse(final URL u) throws XmlException, IOException {
            return (Public)getTypeLoader().parse(u, Public.type, null);
        }
        
        public static Public parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (Public)getTypeLoader().parse(u, Public.type, options);
        }
        
        public static Public parse(final InputStream is) throws XmlException, IOException {
            return (Public)getTypeLoader().parse(is, Public.type, null);
        }
        
        public static Public parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (Public)getTypeLoader().parse(is, Public.type, options);
        }
        
        public static Public parse(final Reader r) throws XmlException, IOException {
            return (Public)getTypeLoader().parse(r, Public.type, null);
        }
        
        public static Public parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (Public)getTypeLoader().parse(r, Public.type, options);
        }
        
        public static Public parse(final XMLStreamReader sr) throws XmlException {
            return (Public)getTypeLoader().parse(sr, Public.type, null);
        }
        
        public static Public parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (Public)getTypeLoader().parse(sr, Public.type, options);
        }
        
        public static Public parse(final Node node) throws XmlException {
            return (Public)getTypeLoader().parse(node, Public.type, null);
        }
        
        public static Public parse(final Node node, final XmlOptions options) throws XmlException {
            return (Public)getTypeLoader().parse(node, Public.type, options);
        }
        
        private Factory() {
        }
    }
}
