// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.substwsdl;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLTOOLS.TypeSystemHolder;
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface TImport extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("timport22datype");
    
    String getNamespace();
    
    XmlAnyURI xgetNamespace();
    
    void setNamespace(final String p0);
    
    void xsetNamespace(final XmlAnyURI p0);
    
    String getLocation();
    
    XmlAnyURI xgetLocation();
    
    void setLocation(final String p0);
    
    void xsetLocation(final XmlAnyURI p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static TImport newInstance() {
            return (TImport)getTypeLoader().newInstance(TImport.type, null);
        }
        
        public static TImport newInstance(final XmlOptions options) {
            return (TImport)getTypeLoader().newInstance(TImport.type, options);
        }
        
        public static TImport parse(final String xmlAsString) throws XmlException {
            return (TImport)getTypeLoader().parse(xmlAsString, TImport.type, null);
        }
        
        public static TImport parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TImport)getTypeLoader().parse(xmlAsString, TImport.type, options);
        }
        
        public static TImport parse(final File file) throws XmlException, IOException {
            return (TImport)getTypeLoader().parse(file, TImport.type, null);
        }
        
        public static TImport parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TImport)getTypeLoader().parse(file, TImport.type, options);
        }
        
        public static TImport parse(final URL u) throws XmlException, IOException {
            return (TImport)getTypeLoader().parse(u, TImport.type, null);
        }
        
        public static TImport parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TImport)getTypeLoader().parse(u, TImport.type, options);
        }
        
        public static TImport parse(final InputStream is) throws XmlException, IOException {
            return (TImport)getTypeLoader().parse(is, TImport.type, null);
        }
        
        public static TImport parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TImport)getTypeLoader().parse(is, TImport.type, options);
        }
        
        public static TImport parse(final Reader r) throws XmlException, IOException {
            return (TImport)getTypeLoader().parse(r, TImport.type, null);
        }
        
        public static TImport parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TImport)getTypeLoader().parse(r, TImport.type, options);
        }
        
        public static TImport parse(final XMLStreamReader sr) throws XmlException {
            return (TImport)getTypeLoader().parse(sr, TImport.type, null);
        }
        
        public static TImport parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TImport)getTypeLoader().parse(sr, TImport.type, options);
        }
        
        public static TImport parse(final Node node) throws XmlException {
            return (TImport)getTypeLoader().parse(node, TImport.type, null);
        }
        
        public static TImport parse(final Node node, final XmlOptions options) throws XmlException {
            return (TImport)getTypeLoader().parse(node, TImport.type, options);
        }
        
        private Factory() {
        }
    }
}
