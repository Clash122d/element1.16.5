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

public interface AttributeDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("attributeedb9doctype");
    
    TopLevelAttribute getAttribute();
    
    void setAttribute(final TopLevelAttribute p0);
    
    TopLevelAttribute addNewAttribute();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static AttributeDocument newInstance() {
            return (AttributeDocument)getTypeLoader().newInstance(AttributeDocument.type, null);
        }
        
        public static AttributeDocument newInstance(final XmlOptions options) {
            return (AttributeDocument)getTypeLoader().newInstance(AttributeDocument.type, options);
        }
        
        public static AttributeDocument parse(final String xmlAsString) throws XmlException {
            return (AttributeDocument)getTypeLoader().parse(xmlAsString, AttributeDocument.type, null);
        }
        
        public static AttributeDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (AttributeDocument)getTypeLoader().parse(xmlAsString, AttributeDocument.type, options);
        }
        
        public static AttributeDocument parse(final File file) throws XmlException, IOException {
            return (AttributeDocument)getTypeLoader().parse(file, AttributeDocument.type, null);
        }
        
        public static AttributeDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (AttributeDocument)getTypeLoader().parse(file, AttributeDocument.type, options);
        }
        
        public static AttributeDocument parse(final URL u) throws XmlException, IOException {
            return (AttributeDocument)getTypeLoader().parse(u, AttributeDocument.type, null);
        }
        
        public static AttributeDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (AttributeDocument)getTypeLoader().parse(u, AttributeDocument.type, options);
        }
        
        public static AttributeDocument parse(final InputStream is) throws XmlException, IOException {
            return (AttributeDocument)getTypeLoader().parse(is, AttributeDocument.type, null);
        }
        
        public static AttributeDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (AttributeDocument)getTypeLoader().parse(is, AttributeDocument.type, options);
        }
        
        public static AttributeDocument parse(final Reader r) throws XmlException, IOException {
            return (AttributeDocument)getTypeLoader().parse(r, AttributeDocument.type, null);
        }
        
        public static AttributeDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (AttributeDocument)getTypeLoader().parse(r, AttributeDocument.type, options);
        }
        
        public static AttributeDocument parse(final XMLStreamReader sr) throws XmlException {
            return (AttributeDocument)getTypeLoader().parse(sr, AttributeDocument.type, null);
        }
        
        public static AttributeDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (AttributeDocument)getTypeLoader().parse(sr, AttributeDocument.type, options);
        }
        
        public static AttributeDocument parse(final Node node) throws XmlException {
            return (AttributeDocument)getTypeLoader().parse(node, AttributeDocument.type, null);
        }
        
        public static AttributeDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (AttributeDocument)getTypeLoader().parse(node, AttributeDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
