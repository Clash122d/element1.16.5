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
import org.apache.xmlbeans.XmlObject;

public interface KeyDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("key5d16doctype");
    
    Keybase getKey();
    
    void setKey(final Keybase p0);
    
    Keybase addNewKey();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static KeyDocument newInstance() {
            return (KeyDocument)getTypeLoader().newInstance(KeyDocument.type, null);
        }
        
        public static KeyDocument newInstance(final XmlOptions options) {
            return (KeyDocument)getTypeLoader().newInstance(KeyDocument.type, options);
        }
        
        public static KeyDocument parse(final String xmlAsString) throws XmlException {
            return (KeyDocument)getTypeLoader().parse(xmlAsString, KeyDocument.type, null);
        }
        
        public static KeyDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (KeyDocument)getTypeLoader().parse(xmlAsString, KeyDocument.type, options);
        }
        
        public static KeyDocument parse(final File file) throws XmlException, IOException {
            return (KeyDocument)getTypeLoader().parse(file, KeyDocument.type, null);
        }
        
        public static KeyDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (KeyDocument)getTypeLoader().parse(file, KeyDocument.type, options);
        }
        
        public static KeyDocument parse(final URL u) throws XmlException, IOException {
            return (KeyDocument)getTypeLoader().parse(u, KeyDocument.type, null);
        }
        
        public static KeyDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (KeyDocument)getTypeLoader().parse(u, KeyDocument.type, options);
        }
        
        public static KeyDocument parse(final InputStream is) throws XmlException, IOException {
            return (KeyDocument)getTypeLoader().parse(is, KeyDocument.type, null);
        }
        
        public static KeyDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (KeyDocument)getTypeLoader().parse(is, KeyDocument.type, options);
        }
        
        public static KeyDocument parse(final Reader r) throws XmlException, IOException {
            return (KeyDocument)getTypeLoader().parse(r, KeyDocument.type, null);
        }
        
        public static KeyDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (KeyDocument)getTypeLoader().parse(r, KeyDocument.type, options);
        }
        
        public static KeyDocument parse(final XMLStreamReader sr) throws XmlException {
            return (KeyDocument)getTypeLoader().parse(sr, KeyDocument.type, null);
        }
        
        public static KeyDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (KeyDocument)getTypeLoader().parse(sr, KeyDocument.type, options);
        }
        
        public static KeyDocument parse(final Node node) throws XmlException {
            return (KeyDocument)getTypeLoader().parse(node, KeyDocument.type, null);
        }
        
        public static KeyDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (KeyDocument)getTypeLoader().parse(node, KeyDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
