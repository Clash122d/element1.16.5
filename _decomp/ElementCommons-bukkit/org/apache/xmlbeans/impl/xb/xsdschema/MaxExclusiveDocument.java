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

public interface MaxExclusiveDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("maxexclusive6d69doctype");
    
    Facet getMaxExclusive();
    
    void setMaxExclusive(final Facet p0);
    
    Facet addNewMaxExclusive();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static MaxExclusiveDocument newInstance() {
            return (MaxExclusiveDocument)getTypeLoader().newInstance(MaxExclusiveDocument.type, null);
        }
        
        public static MaxExclusiveDocument newInstance(final XmlOptions options) {
            return (MaxExclusiveDocument)getTypeLoader().newInstance(MaxExclusiveDocument.type, options);
        }
        
        public static MaxExclusiveDocument parse(final String xmlAsString) throws XmlException {
            return (MaxExclusiveDocument)getTypeLoader().parse(xmlAsString, MaxExclusiveDocument.type, null);
        }
        
        public static MaxExclusiveDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (MaxExclusiveDocument)getTypeLoader().parse(xmlAsString, MaxExclusiveDocument.type, options);
        }
        
        public static MaxExclusiveDocument parse(final File file) throws XmlException, IOException {
            return (MaxExclusiveDocument)getTypeLoader().parse(file, MaxExclusiveDocument.type, null);
        }
        
        public static MaxExclusiveDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (MaxExclusiveDocument)getTypeLoader().parse(file, MaxExclusiveDocument.type, options);
        }
        
        public static MaxExclusiveDocument parse(final URL u) throws XmlException, IOException {
            return (MaxExclusiveDocument)getTypeLoader().parse(u, MaxExclusiveDocument.type, null);
        }
        
        public static MaxExclusiveDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (MaxExclusiveDocument)getTypeLoader().parse(u, MaxExclusiveDocument.type, options);
        }
        
        public static MaxExclusiveDocument parse(final InputStream is) throws XmlException, IOException {
            return (MaxExclusiveDocument)getTypeLoader().parse(is, MaxExclusiveDocument.type, null);
        }
        
        public static MaxExclusiveDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (MaxExclusiveDocument)getTypeLoader().parse(is, MaxExclusiveDocument.type, options);
        }
        
        public static MaxExclusiveDocument parse(final Reader r) throws XmlException, IOException {
            return (MaxExclusiveDocument)getTypeLoader().parse(r, MaxExclusiveDocument.type, null);
        }
        
        public static MaxExclusiveDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (MaxExclusiveDocument)getTypeLoader().parse(r, MaxExclusiveDocument.type, options);
        }
        
        public static MaxExclusiveDocument parse(final XMLStreamReader sr) throws XmlException {
            return (MaxExclusiveDocument)getTypeLoader().parse(sr, MaxExclusiveDocument.type, null);
        }
        
        public static MaxExclusiveDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (MaxExclusiveDocument)getTypeLoader().parse(sr, MaxExclusiveDocument.type, options);
        }
        
        public static MaxExclusiveDocument parse(final Node node) throws XmlException {
            return (MaxExclusiveDocument)getTypeLoader().parse(node, MaxExclusiveDocument.type, null);
        }
        
        public static MaxExclusiveDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (MaxExclusiveDocument)getTypeLoader().parse(node, MaxExclusiveDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
