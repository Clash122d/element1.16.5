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

public interface AnyAttributeDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anyattribute23b3doctype");
    
    Wildcard getAnyAttribute();
    
    void setAnyAttribute(final Wildcard p0);
    
    Wildcard addNewAnyAttribute();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static AnyAttributeDocument newInstance() {
            return (AnyAttributeDocument)getTypeLoader().newInstance(AnyAttributeDocument.type, null);
        }
        
        public static AnyAttributeDocument newInstance(final XmlOptions options) {
            return (AnyAttributeDocument)getTypeLoader().newInstance(AnyAttributeDocument.type, options);
        }
        
        public static AnyAttributeDocument parse(final String xmlAsString) throws XmlException {
            return (AnyAttributeDocument)getTypeLoader().parse(xmlAsString, AnyAttributeDocument.type, null);
        }
        
        public static AnyAttributeDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (AnyAttributeDocument)getTypeLoader().parse(xmlAsString, AnyAttributeDocument.type, options);
        }
        
        public static AnyAttributeDocument parse(final File file) throws XmlException, IOException {
            return (AnyAttributeDocument)getTypeLoader().parse(file, AnyAttributeDocument.type, null);
        }
        
        public static AnyAttributeDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (AnyAttributeDocument)getTypeLoader().parse(file, AnyAttributeDocument.type, options);
        }
        
        public static AnyAttributeDocument parse(final URL u) throws XmlException, IOException {
            return (AnyAttributeDocument)getTypeLoader().parse(u, AnyAttributeDocument.type, null);
        }
        
        public static AnyAttributeDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (AnyAttributeDocument)getTypeLoader().parse(u, AnyAttributeDocument.type, options);
        }
        
        public static AnyAttributeDocument parse(final InputStream is) throws XmlException, IOException {
            return (AnyAttributeDocument)getTypeLoader().parse(is, AnyAttributeDocument.type, null);
        }
        
        public static AnyAttributeDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (AnyAttributeDocument)getTypeLoader().parse(is, AnyAttributeDocument.type, options);
        }
        
        public static AnyAttributeDocument parse(final Reader r) throws XmlException, IOException {
            return (AnyAttributeDocument)getTypeLoader().parse(r, AnyAttributeDocument.type, null);
        }
        
        public static AnyAttributeDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (AnyAttributeDocument)getTypeLoader().parse(r, AnyAttributeDocument.type, options);
        }
        
        public static AnyAttributeDocument parse(final XMLStreamReader sr) throws XmlException {
            return (AnyAttributeDocument)getTypeLoader().parse(sr, AnyAttributeDocument.type, null);
        }
        
        public static AnyAttributeDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (AnyAttributeDocument)getTypeLoader().parse(sr, AnyAttributeDocument.type, options);
        }
        
        public static AnyAttributeDocument parse(final Node node) throws XmlException {
            return (AnyAttributeDocument)getTypeLoader().parse(node, AnyAttributeDocument.type, null);
        }
        
        public static AnyAttributeDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (AnyAttributeDocument)getTypeLoader().parse(node, AnyAttributeDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
