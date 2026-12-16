// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties;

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

public interface PropertiesDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("propertiesee84doctype");
    
    CTProperties getProperties();
    
    void setProperties(final CTProperties p0);
    
    CTProperties addNewProperties();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static PropertiesDocument newInstance() {
            return (PropertiesDocument)getTypeLoader().newInstance(PropertiesDocument.type, null);
        }
        
        public static PropertiesDocument newInstance(final XmlOptions options) {
            return (PropertiesDocument)getTypeLoader().newInstance(PropertiesDocument.type, options);
        }
        
        public static PropertiesDocument parse(final String xmlAsString) throws XmlException {
            return (PropertiesDocument)getTypeLoader().parse(xmlAsString, PropertiesDocument.type, null);
        }
        
        public static PropertiesDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (PropertiesDocument)getTypeLoader().parse(xmlAsString, PropertiesDocument.type, options);
        }
        
        public static PropertiesDocument parse(final File file) throws XmlException, IOException {
            return (PropertiesDocument)getTypeLoader().parse(file, PropertiesDocument.type, null);
        }
        
        public static PropertiesDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (PropertiesDocument)getTypeLoader().parse(file, PropertiesDocument.type, options);
        }
        
        public static PropertiesDocument parse(final URL u) throws XmlException, IOException {
            return (PropertiesDocument)getTypeLoader().parse(u, PropertiesDocument.type, null);
        }
        
        public static PropertiesDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (PropertiesDocument)getTypeLoader().parse(u, PropertiesDocument.type, options);
        }
        
        public static PropertiesDocument parse(final InputStream is) throws XmlException, IOException {
            return (PropertiesDocument)getTypeLoader().parse(is, PropertiesDocument.type, null);
        }
        
        public static PropertiesDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (PropertiesDocument)getTypeLoader().parse(is, PropertiesDocument.type, options);
        }
        
        public static PropertiesDocument parse(final Reader r) throws XmlException, IOException {
            return (PropertiesDocument)getTypeLoader().parse(r, PropertiesDocument.type, null);
        }
        
        public static PropertiesDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (PropertiesDocument)getTypeLoader().parse(r, PropertiesDocument.type, options);
        }
        
        public static PropertiesDocument parse(final XMLStreamReader sr) throws XmlException {
            return (PropertiesDocument)getTypeLoader().parse(sr, PropertiesDocument.type, null);
        }
        
        public static PropertiesDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (PropertiesDocument)getTypeLoader().parse(sr, PropertiesDocument.type, options);
        }
        
        public static PropertiesDocument parse(final Node node) throws XmlException {
            return (PropertiesDocument)getTypeLoader().parse(node, PropertiesDocument.type, null);
        }
        
        public static PropertiesDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (PropertiesDocument)getTypeLoader().parse(node, PropertiesDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
