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
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ImportDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("import99fedoctype");
    
    Import getImport();
    
    void setImport(final Import p0);
    
    Import addNewImport();
    
    public interface Import extends Annotated
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("importe2ffelemtype");
        
        String getNamespace();
        
        XmlAnyURI xgetNamespace();
        
        boolean isSetNamespace();
        
        void setNamespace(final String p0);
        
        void xsetNamespace(final XmlAnyURI p0);
        
        void unsetNamespace();
        
        String getSchemaLocation();
        
        XmlAnyURI xgetSchemaLocation();
        
        boolean isSetSchemaLocation();
        
        void setSchemaLocation(final String p0);
        
        void xsetSchemaLocation(final XmlAnyURI p0);
        
        void unsetSchemaLocation();
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Import newInstance() {
                return (Import)getTypeLoader().newInstance(Import.type, null);
            }
            
            public static Import newInstance(final XmlOptions options) {
                return (Import)getTypeLoader().newInstance(Import.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ImportDocument newInstance() {
            return (ImportDocument)getTypeLoader().newInstance(ImportDocument.type, null);
        }
        
        public static ImportDocument newInstance(final XmlOptions options) {
            return (ImportDocument)getTypeLoader().newInstance(ImportDocument.type, options);
        }
        
        public static ImportDocument parse(final String xmlAsString) throws XmlException {
            return (ImportDocument)getTypeLoader().parse(xmlAsString, ImportDocument.type, null);
        }
        
        public static ImportDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ImportDocument)getTypeLoader().parse(xmlAsString, ImportDocument.type, options);
        }
        
        public static ImportDocument parse(final File file) throws XmlException, IOException {
            return (ImportDocument)getTypeLoader().parse(file, ImportDocument.type, null);
        }
        
        public static ImportDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ImportDocument)getTypeLoader().parse(file, ImportDocument.type, options);
        }
        
        public static ImportDocument parse(final URL u) throws XmlException, IOException {
            return (ImportDocument)getTypeLoader().parse(u, ImportDocument.type, null);
        }
        
        public static ImportDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ImportDocument)getTypeLoader().parse(u, ImportDocument.type, options);
        }
        
        public static ImportDocument parse(final InputStream is) throws XmlException, IOException {
            return (ImportDocument)getTypeLoader().parse(is, ImportDocument.type, null);
        }
        
        public static ImportDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ImportDocument)getTypeLoader().parse(is, ImportDocument.type, options);
        }
        
        public static ImportDocument parse(final Reader r) throws XmlException, IOException {
            return (ImportDocument)getTypeLoader().parse(r, ImportDocument.type, null);
        }
        
        public static ImportDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ImportDocument)getTypeLoader().parse(r, ImportDocument.type, options);
        }
        
        public static ImportDocument parse(final XMLStreamReader sr) throws XmlException {
            return (ImportDocument)getTypeLoader().parse(sr, ImportDocument.type, null);
        }
        
        public static ImportDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ImportDocument)getTypeLoader().parse(sr, ImportDocument.type, options);
        }
        
        public static ImportDocument parse(final Node node) throws XmlException {
            return (ImportDocument)getTypeLoader().parse(node, ImportDocument.type, null);
        }
        
        public static ImportDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (ImportDocument)getTypeLoader().parse(node, ImportDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
