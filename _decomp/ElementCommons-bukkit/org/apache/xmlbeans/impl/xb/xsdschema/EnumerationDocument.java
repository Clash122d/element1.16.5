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

public interface EnumerationDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("enumeration052edoctype");
    
    NoFixedFacet getEnumeration();
    
    void setEnumeration(final NoFixedFacet p0);
    
    NoFixedFacet addNewEnumeration();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static EnumerationDocument newInstance() {
            return (EnumerationDocument)getTypeLoader().newInstance(EnumerationDocument.type, null);
        }
        
        public static EnumerationDocument newInstance(final XmlOptions options) {
            return (EnumerationDocument)getTypeLoader().newInstance(EnumerationDocument.type, options);
        }
        
        public static EnumerationDocument parse(final String xmlAsString) throws XmlException {
            return (EnumerationDocument)getTypeLoader().parse(xmlAsString, EnumerationDocument.type, null);
        }
        
        public static EnumerationDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (EnumerationDocument)getTypeLoader().parse(xmlAsString, EnumerationDocument.type, options);
        }
        
        public static EnumerationDocument parse(final File file) throws XmlException, IOException {
            return (EnumerationDocument)getTypeLoader().parse(file, EnumerationDocument.type, null);
        }
        
        public static EnumerationDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (EnumerationDocument)getTypeLoader().parse(file, EnumerationDocument.type, options);
        }
        
        public static EnumerationDocument parse(final URL u) throws XmlException, IOException {
            return (EnumerationDocument)getTypeLoader().parse(u, EnumerationDocument.type, null);
        }
        
        public static EnumerationDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (EnumerationDocument)getTypeLoader().parse(u, EnumerationDocument.type, options);
        }
        
        public static EnumerationDocument parse(final InputStream is) throws XmlException, IOException {
            return (EnumerationDocument)getTypeLoader().parse(is, EnumerationDocument.type, null);
        }
        
        public static EnumerationDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (EnumerationDocument)getTypeLoader().parse(is, EnumerationDocument.type, options);
        }
        
        public static EnumerationDocument parse(final Reader r) throws XmlException, IOException {
            return (EnumerationDocument)getTypeLoader().parse(r, EnumerationDocument.type, null);
        }
        
        public static EnumerationDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (EnumerationDocument)getTypeLoader().parse(r, EnumerationDocument.type, options);
        }
        
        public static EnumerationDocument parse(final XMLStreamReader sr) throws XmlException {
            return (EnumerationDocument)getTypeLoader().parse(sr, EnumerationDocument.type, null);
        }
        
        public static EnumerationDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (EnumerationDocument)getTypeLoader().parse(sr, EnumerationDocument.type, options);
        }
        
        public static EnumerationDocument parse(final Node node) throws XmlException {
            return (EnumerationDocument)getTypeLoader().parse(node, EnumerationDocument.type, null);
        }
        
        public static EnumerationDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (EnumerationDocument)getTypeLoader().parse(node, EnumerationDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
