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

public interface IncludeDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("includeaf6ddoctype");
    
    Include getInclude();
    
    void setInclude(final Include p0);
    
    Include addNewInclude();
    
    public interface Include extends Annotated
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("include59d9elemtype");
        
        String getSchemaLocation();
        
        XmlAnyURI xgetSchemaLocation();
        
        void setSchemaLocation(final String p0);
        
        void xsetSchemaLocation(final XmlAnyURI p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Include newInstance() {
                return (Include)getTypeLoader().newInstance(Include.type, null);
            }
            
            public static Include newInstance(final XmlOptions options) {
                return (Include)getTypeLoader().newInstance(Include.type, options);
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
        
        public static IncludeDocument newInstance() {
            return (IncludeDocument)getTypeLoader().newInstance(IncludeDocument.type, null);
        }
        
        public static IncludeDocument newInstance(final XmlOptions options) {
            return (IncludeDocument)getTypeLoader().newInstance(IncludeDocument.type, options);
        }
        
        public static IncludeDocument parse(final String xmlAsString) throws XmlException {
            return (IncludeDocument)getTypeLoader().parse(xmlAsString, IncludeDocument.type, null);
        }
        
        public static IncludeDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (IncludeDocument)getTypeLoader().parse(xmlAsString, IncludeDocument.type, options);
        }
        
        public static IncludeDocument parse(final File file) throws XmlException, IOException {
            return (IncludeDocument)getTypeLoader().parse(file, IncludeDocument.type, null);
        }
        
        public static IncludeDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (IncludeDocument)getTypeLoader().parse(file, IncludeDocument.type, options);
        }
        
        public static IncludeDocument parse(final URL u) throws XmlException, IOException {
            return (IncludeDocument)getTypeLoader().parse(u, IncludeDocument.type, null);
        }
        
        public static IncludeDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (IncludeDocument)getTypeLoader().parse(u, IncludeDocument.type, options);
        }
        
        public static IncludeDocument parse(final InputStream is) throws XmlException, IOException {
            return (IncludeDocument)getTypeLoader().parse(is, IncludeDocument.type, null);
        }
        
        public static IncludeDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (IncludeDocument)getTypeLoader().parse(is, IncludeDocument.type, options);
        }
        
        public static IncludeDocument parse(final Reader r) throws XmlException, IOException {
            return (IncludeDocument)getTypeLoader().parse(r, IncludeDocument.type, null);
        }
        
        public static IncludeDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (IncludeDocument)getTypeLoader().parse(r, IncludeDocument.type, options);
        }
        
        public static IncludeDocument parse(final XMLStreamReader sr) throws XmlException {
            return (IncludeDocument)getTypeLoader().parse(sr, IncludeDocument.type, null);
        }
        
        public static IncludeDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (IncludeDocument)getTypeLoader().parse(sr, IncludeDocument.type, options);
        }
        
        public static IncludeDocument parse(final Node node) throws XmlException {
            return (IncludeDocument)getTypeLoader().parse(node, IncludeDocument.type, null);
        }
        
        public static IncludeDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (IncludeDocument)getTypeLoader().parse(node, IncludeDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
