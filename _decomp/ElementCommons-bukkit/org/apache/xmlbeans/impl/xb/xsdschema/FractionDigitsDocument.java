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

public interface FractionDigitsDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("fractiondigitsed7bdoctype");
    
    NumFacet getFractionDigits();
    
    void setFractionDigits(final NumFacet p0);
    
    NumFacet addNewFractionDigits();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static FractionDigitsDocument newInstance() {
            return (FractionDigitsDocument)getTypeLoader().newInstance(FractionDigitsDocument.type, null);
        }
        
        public static FractionDigitsDocument newInstance(final XmlOptions options) {
            return (FractionDigitsDocument)getTypeLoader().newInstance(FractionDigitsDocument.type, options);
        }
        
        public static FractionDigitsDocument parse(final String xmlAsString) throws XmlException {
            return (FractionDigitsDocument)getTypeLoader().parse(xmlAsString, FractionDigitsDocument.type, null);
        }
        
        public static FractionDigitsDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (FractionDigitsDocument)getTypeLoader().parse(xmlAsString, FractionDigitsDocument.type, options);
        }
        
        public static FractionDigitsDocument parse(final File file) throws XmlException, IOException {
            return (FractionDigitsDocument)getTypeLoader().parse(file, FractionDigitsDocument.type, null);
        }
        
        public static FractionDigitsDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (FractionDigitsDocument)getTypeLoader().parse(file, FractionDigitsDocument.type, options);
        }
        
        public static FractionDigitsDocument parse(final URL u) throws XmlException, IOException {
            return (FractionDigitsDocument)getTypeLoader().parse(u, FractionDigitsDocument.type, null);
        }
        
        public static FractionDigitsDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (FractionDigitsDocument)getTypeLoader().parse(u, FractionDigitsDocument.type, options);
        }
        
        public static FractionDigitsDocument parse(final InputStream is) throws XmlException, IOException {
            return (FractionDigitsDocument)getTypeLoader().parse(is, FractionDigitsDocument.type, null);
        }
        
        public static FractionDigitsDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (FractionDigitsDocument)getTypeLoader().parse(is, FractionDigitsDocument.type, options);
        }
        
        public static FractionDigitsDocument parse(final Reader r) throws XmlException, IOException {
            return (FractionDigitsDocument)getTypeLoader().parse(r, FractionDigitsDocument.type, null);
        }
        
        public static FractionDigitsDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (FractionDigitsDocument)getTypeLoader().parse(r, FractionDigitsDocument.type, options);
        }
        
        public static FractionDigitsDocument parse(final XMLStreamReader sr) throws XmlException {
            return (FractionDigitsDocument)getTypeLoader().parse(sr, FractionDigitsDocument.type, null);
        }
        
        public static FractionDigitsDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (FractionDigitsDocument)getTypeLoader().parse(sr, FractionDigitsDocument.type, options);
        }
        
        public static FractionDigitsDocument parse(final Node node) throws XmlException {
            return (FractionDigitsDocument)getTypeLoader().parse(node, FractionDigitsDocument.type, null);
        }
        
        public static FractionDigitsDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (FractionDigitsDocument)getTypeLoader().parse(node, FractionDigitsDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
