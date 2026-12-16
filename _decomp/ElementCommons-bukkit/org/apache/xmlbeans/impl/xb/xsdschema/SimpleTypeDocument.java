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

public interface SimpleTypeDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("simpletypedef7doctype");
    
    TopLevelSimpleType getSimpleType();
    
    void setSimpleType(final TopLevelSimpleType p0);
    
    TopLevelSimpleType addNewSimpleType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SimpleTypeDocument newInstance() {
            return (SimpleTypeDocument)getTypeLoader().newInstance(SimpleTypeDocument.type, null);
        }
        
        public static SimpleTypeDocument newInstance(final XmlOptions options) {
            return (SimpleTypeDocument)getTypeLoader().newInstance(SimpleTypeDocument.type, options);
        }
        
        public static SimpleTypeDocument parse(final String xmlAsString) throws XmlException {
            return (SimpleTypeDocument)getTypeLoader().parse(xmlAsString, SimpleTypeDocument.type, null);
        }
        
        public static SimpleTypeDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SimpleTypeDocument)getTypeLoader().parse(xmlAsString, SimpleTypeDocument.type, options);
        }
        
        public static SimpleTypeDocument parse(final File file) throws XmlException, IOException {
            return (SimpleTypeDocument)getTypeLoader().parse(file, SimpleTypeDocument.type, null);
        }
        
        public static SimpleTypeDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SimpleTypeDocument)getTypeLoader().parse(file, SimpleTypeDocument.type, options);
        }
        
        public static SimpleTypeDocument parse(final URL u) throws XmlException, IOException {
            return (SimpleTypeDocument)getTypeLoader().parse(u, SimpleTypeDocument.type, null);
        }
        
        public static SimpleTypeDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SimpleTypeDocument)getTypeLoader().parse(u, SimpleTypeDocument.type, options);
        }
        
        public static SimpleTypeDocument parse(final InputStream is) throws XmlException, IOException {
            return (SimpleTypeDocument)getTypeLoader().parse(is, SimpleTypeDocument.type, null);
        }
        
        public static SimpleTypeDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SimpleTypeDocument)getTypeLoader().parse(is, SimpleTypeDocument.type, options);
        }
        
        public static SimpleTypeDocument parse(final Reader r) throws XmlException, IOException {
            return (SimpleTypeDocument)getTypeLoader().parse(r, SimpleTypeDocument.type, null);
        }
        
        public static SimpleTypeDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SimpleTypeDocument)getTypeLoader().parse(r, SimpleTypeDocument.type, options);
        }
        
        public static SimpleTypeDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SimpleTypeDocument)getTypeLoader().parse(sr, SimpleTypeDocument.type, null);
        }
        
        public static SimpleTypeDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SimpleTypeDocument)getTypeLoader().parse(sr, SimpleTypeDocument.type, options);
        }
        
        public static SimpleTypeDocument parse(final Node node) throws XmlException {
            return (SimpleTypeDocument)getTypeLoader().parse(node, SimpleTypeDocument.type, null);
        }
        
        public static SimpleTypeDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SimpleTypeDocument)getTypeLoader().parse(node, SimpleTypeDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
