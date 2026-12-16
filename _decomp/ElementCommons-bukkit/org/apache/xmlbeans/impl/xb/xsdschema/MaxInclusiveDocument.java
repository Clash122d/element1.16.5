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

public interface MaxInclusiveDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("maxinclusive93dbdoctype");
    
    Facet getMaxInclusive();
    
    void setMaxInclusive(final Facet p0);
    
    Facet addNewMaxInclusive();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static MaxInclusiveDocument newInstance() {
            return (MaxInclusiveDocument)getTypeLoader().newInstance(MaxInclusiveDocument.type, null);
        }
        
        public static MaxInclusiveDocument newInstance(final XmlOptions options) {
            return (MaxInclusiveDocument)getTypeLoader().newInstance(MaxInclusiveDocument.type, options);
        }
        
        public static MaxInclusiveDocument parse(final String xmlAsString) throws XmlException {
            return (MaxInclusiveDocument)getTypeLoader().parse(xmlAsString, MaxInclusiveDocument.type, null);
        }
        
        public static MaxInclusiveDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (MaxInclusiveDocument)getTypeLoader().parse(xmlAsString, MaxInclusiveDocument.type, options);
        }
        
        public static MaxInclusiveDocument parse(final File file) throws XmlException, IOException {
            return (MaxInclusiveDocument)getTypeLoader().parse(file, MaxInclusiveDocument.type, null);
        }
        
        public static MaxInclusiveDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (MaxInclusiveDocument)getTypeLoader().parse(file, MaxInclusiveDocument.type, options);
        }
        
        public static MaxInclusiveDocument parse(final URL u) throws XmlException, IOException {
            return (MaxInclusiveDocument)getTypeLoader().parse(u, MaxInclusiveDocument.type, null);
        }
        
        public static MaxInclusiveDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (MaxInclusiveDocument)getTypeLoader().parse(u, MaxInclusiveDocument.type, options);
        }
        
        public static MaxInclusiveDocument parse(final InputStream is) throws XmlException, IOException {
            return (MaxInclusiveDocument)getTypeLoader().parse(is, MaxInclusiveDocument.type, null);
        }
        
        public static MaxInclusiveDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (MaxInclusiveDocument)getTypeLoader().parse(is, MaxInclusiveDocument.type, options);
        }
        
        public static MaxInclusiveDocument parse(final Reader r) throws XmlException, IOException {
            return (MaxInclusiveDocument)getTypeLoader().parse(r, MaxInclusiveDocument.type, null);
        }
        
        public static MaxInclusiveDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (MaxInclusiveDocument)getTypeLoader().parse(r, MaxInclusiveDocument.type, options);
        }
        
        public static MaxInclusiveDocument parse(final XMLStreamReader sr) throws XmlException {
            return (MaxInclusiveDocument)getTypeLoader().parse(sr, MaxInclusiveDocument.type, null);
        }
        
        public static MaxInclusiveDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (MaxInclusiveDocument)getTypeLoader().parse(sr, MaxInclusiveDocument.type, options);
        }
        
        public static MaxInclusiveDocument parse(final Node node) throws XmlException {
            return (MaxInclusiveDocument)getTypeLoader().parse(node, MaxInclusiveDocument.type, null);
        }
        
        public static MaxInclusiveDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (MaxInclusiveDocument)getTypeLoader().parse(node, MaxInclusiveDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
