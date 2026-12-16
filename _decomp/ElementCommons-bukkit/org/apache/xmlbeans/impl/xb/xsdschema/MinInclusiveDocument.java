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

public interface MinInclusiveDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("mininclusive8b49doctype");
    
    Facet getMinInclusive();
    
    void setMinInclusive(final Facet p0);
    
    Facet addNewMinInclusive();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static MinInclusiveDocument newInstance() {
            return (MinInclusiveDocument)getTypeLoader().newInstance(MinInclusiveDocument.type, null);
        }
        
        public static MinInclusiveDocument newInstance(final XmlOptions options) {
            return (MinInclusiveDocument)getTypeLoader().newInstance(MinInclusiveDocument.type, options);
        }
        
        public static MinInclusiveDocument parse(final String xmlAsString) throws XmlException {
            return (MinInclusiveDocument)getTypeLoader().parse(xmlAsString, MinInclusiveDocument.type, null);
        }
        
        public static MinInclusiveDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (MinInclusiveDocument)getTypeLoader().parse(xmlAsString, MinInclusiveDocument.type, options);
        }
        
        public static MinInclusiveDocument parse(final File file) throws XmlException, IOException {
            return (MinInclusiveDocument)getTypeLoader().parse(file, MinInclusiveDocument.type, null);
        }
        
        public static MinInclusiveDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (MinInclusiveDocument)getTypeLoader().parse(file, MinInclusiveDocument.type, options);
        }
        
        public static MinInclusiveDocument parse(final URL u) throws XmlException, IOException {
            return (MinInclusiveDocument)getTypeLoader().parse(u, MinInclusiveDocument.type, null);
        }
        
        public static MinInclusiveDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (MinInclusiveDocument)getTypeLoader().parse(u, MinInclusiveDocument.type, options);
        }
        
        public static MinInclusiveDocument parse(final InputStream is) throws XmlException, IOException {
            return (MinInclusiveDocument)getTypeLoader().parse(is, MinInclusiveDocument.type, null);
        }
        
        public static MinInclusiveDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (MinInclusiveDocument)getTypeLoader().parse(is, MinInclusiveDocument.type, options);
        }
        
        public static MinInclusiveDocument parse(final Reader r) throws XmlException, IOException {
            return (MinInclusiveDocument)getTypeLoader().parse(r, MinInclusiveDocument.type, null);
        }
        
        public static MinInclusiveDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (MinInclusiveDocument)getTypeLoader().parse(r, MinInclusiveDocument.type, options);
        }
        
        public static MinInclusiveDocument parse(final XMLStreamReader sr) throws XmlException {
            return (MinInclusiveDocument)getTypeLoader().parse(sr, MinInclusiveDocument.type, null);
        }
        
        public static MinInclusiveDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (MinInclusiveDocument)getTypeLoader().parse(sr, MinInclusiveDocument.type, options);
        }
        
        public static MinInclusiveDocument parse(final Node node) throws XmlException {
            return (MinInclusiveDocument)getTypeLoader().parse(node, MinInclusiveDocument.type, null);
        }
        
        public static MinInclusiveDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (MinInclusiveDocument)getTypeLoader().parse(node, MinInclusiveDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
