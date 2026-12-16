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

public interface MaxLengthDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("maxlengthf8abdoctype");
    
    NumFacet getMaxLength();
    
    void setMaxLength(final NumFacet p0);
    
    NumFacet addNewMaxLength();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static MaxLengthDocument newInstance() {
            return (MaxLengthDocument)getTypeLoader().newInstance(MaxLengthDocument.type, null);
        }
        
        public static MaxLengthDocument newInstance(final XmlOptions options) {
            return (MaxLengthDocument)getTypeLoader().newInstance(MaxLengthDocument.type, options);
        }
        
        public static MaxLengthDocument parse(final String xmlAsString) throws XmlException {
            return (MaxLengthDocument)getTypeLoader().parse(xmlAsString, MaxLengthDocument.type, null);
        }
        
        public static MaxLengthDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (MaxLengthDocument)getTypeLoader().parse(xmlAsString, MaxLengthDocument.type, options);
        }
        
        public static MaxLengthDocument parse(final File file) throws XmlException, IOException {
            return (MaxLengthDocument)getTypeLoader().parse(file, MaxLengthDocument.type, null);
        }
        
        public static MaxLengthDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (MaxLengthDocument)getTypeLoader().parse(file, MaxLengthDocument.type, options);
        }
        
        public static MaxLengthDocument parse(final URL u) throws XmlException, IOException {
            return (MaxLengthDocument)getTypeLoader().parse(u, MaxLengthDocument.type, null);
        }
        
        public static MaxLengthDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (MaxLengthDocument)getTypeLoader().parse(u, MaxLengthDocument.type, options);
        }
        
        public static MaxLengthDocument parse(final InputStream is) throws XmlException, IOException {
            return (MaxLengthDocument)getTypeLoader().parse(is, MaxLengthDocument.type, null);
        }
        
        public static MaxLengthDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (MaxLengthDocument)getTypeLoader().parse(is, MaxLengthDocument.type, options);
        }
        
        public static MaxLengthDocument parse(final Reader r) throws XmlException, IOException {
            return (MaxLengthDocument)getTypeLoader().parse(r, MaxLengthDocument.type, null);
        }
        
        public static MaxLengthDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (MaxLengthDocument)getTypeLoader().parse(r, MaxLengthDocument.type, options);
        }
        
        public static MaxLengthDocument parse(final XMLStreamReader sr) throws XmlException {
            return (MaxLengthDocument)getTypeLoader().parse(sr, MaxLengthDocument.type, null);
        }
        
        public static MaxLengthDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (MaxLengthDocument)getTypeLoader().parse(sr, MaxLengthDocument.type, options);
        }
        
        public static MaxLengthDocument parse(final Node node) throws XmlException {
            return (MaxLengthDocument)getTypeLoader().parse(node, MaxLengthDocument.type, null);
        }
        
        public static MaxLengthDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (MaxLengthDocument)getTypeLoader().parse(node, MaxLengthDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
