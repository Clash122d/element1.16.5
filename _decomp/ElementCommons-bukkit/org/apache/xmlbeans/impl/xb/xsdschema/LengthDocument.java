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

public interface LengthDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("length7edddoctype");
    
    NumFacet getLength();
    
    void setLength(final NumFacet p0);
    
    NumFacet addNewLength();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static LengthDocument newInstance() {
            return (LengthDocument)getTypeLoader().newInstance(LengthDocument.type, null);
        }
        
        public static LengthDocument newInstance(final XmlOptions options) {
            return (LengthDocument)getTypeLoader().newInstance(LengthDocument.type, options);
        }
        
        public static LengthDocument parse(final String xmlAsString) throws XmlException {
            return (LengthDocument)getTypeLoader().parse(xmlAsString, LengthDocument.type, null);
        }
        
        public static LengthDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (LengthDocument)getTypeLoader().parse(xmlAsString, LengthDocument.type, options);
        }
        
        public static LengthDocument parse(final File file) throws XmlException, IOException {
            return (LengthDocument)getTypeLoader().parse(file, LengthDocument.type, null);
        }
        
        public static LengthDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (LengthDocument)getTypeLoader().parse(file, LengthDocument.type, options);
        }
        
        public static LengthDocument parse(final URL u) throws XmlException, IOException {
            return (LengthDocument)getTypeLoader().parse(u, LengthDocument.type, null);
        }
        
        public static LengthDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (LengthDocument)getTypeLoader().parse(u, LengthDocument.type, options);
        }
        
        public static LengthDocument parse(final InputStream is) throws XmlException, IOException {
            return (LengthDocument)getTypeLoader().parse(is, LengthDocument.type, null);
        }
        
        public static LengthDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (LengthDocument)getTypeLoader().parse(is, LengthDocument.type, options);
        }
        
        public static LengthDocument parse(final Reader r) throws XmlException, IOException {
            return (LengthDocument)getTypeLoader().parse(r, LengthDocument.type, null);
        }
        
        public static LengthDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (LengthDocument)getTypeLoader().parse(r, LengthDocument.type, options);
        }
        
        public static LengthDocument parse(final XMLStreamReader sr) throws XmlException {
            return (LengthDocument)getTypeLoader().parse(sr, LengthDocument.type, null);
        }
        
        public static LengthDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (LengthDocument)getTypeLoader().parse(sr, LengthDocument.type, options);
        }
        
        public static LengthDocument parse(final Node node) throws XmlException {
            return (LengthDocument)getTypeLoader().parse(node, LengthDocument.type, null);
        }
        
        public static LengthDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (LengthDocument)getTypeLoader().parse(node, LengthDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
