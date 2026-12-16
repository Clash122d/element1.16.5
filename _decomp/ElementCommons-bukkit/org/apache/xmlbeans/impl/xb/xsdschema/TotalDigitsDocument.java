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

public interface TotalDigitsDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("totaldigits4a8bdoctype");
    
    TotalDigits getTotalDigits();
    
    void setTotalDigits(final TotalDigits p0);
    
    TotalDigits addNewTotalDigits();
    
    public interface TotalDigits extends NumFacet
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("totaldigits2615elemtype");
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static TotalDigits newInstance() {
                return (TotalDigits)getTypeLoader().newInstance(TotalDigits.type, null);
            }
            
            public static TotalDigits newInstance(final XmlOptions options) {
                return (TotalDigits)getTypeLoader().newInstance(TotalDigits.type, options);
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
        
        public static TotalDigitsDocument newInstance() {
            return (TotalDigitsDocument)getTypeLoader().newInstance(TotalDigitsDocument.type, null);
        }
        
        public static TotalDigitsDocument newInstance(final XmlOptions options) {
            return (TotalDigitsDocument)getTypeLoader().newInstance(TotalDigitsDocument.type, options);
        }
        
        public static TotalDigitsDocument parse(final String xmlAsString) throws XmlException {
            return (TotalDigitsDocument)getTypeLoader().parse(xmlAsString, TotalDigitsDocument.type, null);
        }
        
        public static TotalDigitsDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TotalDigitsDocument)getTypeLoader().parse(xmlAsString, TotalDigitsDocument.type, options);
        }
        
        public static TotalDigitsDocument parse(final File file) throws XmlException, IOException {
            return (TotalDigitsDocument)getTypeLoader().parse(file, TotalDigitsDocument.type, null);
        }
        
        public static TotalDigitsDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TotalDigitsDocument)getTypeLoader().parse(file, TotalDigitsDocument.type, options);
        }
        
        public static TotalDigitsDocument parse(final URL u) throws XmlException, IOException {
            return (TotalDigitsDocument)getTypeLoader().parse(u, TotalDigitsDocument.type, null);
        }
        
        public static TotalDigitsDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TotalDigitsDocument)getTypeLoader().parse(u, TotalDigitsDocument.type, options);
        }
        
        public static TotalDigitsDocument parse(final InputStream is) throws XmlException, IOException {
            return (TotalDigitsDocument)getTypeLoader().parse(is, TotalDigitsDocument.type, null);
        }
        
        public static TotalDigitsDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TotalDigitsDocument)getTypeLoader().parse(is, TotalDigitsDocument.type, options);
        }
        
        public static TotalDigitsDocument parse(final Reader r) throws XmlException, IOException {
            return (TotalDigitsDocument)getTypeLoader().parse(r, TotalDigitsDocument.type, null);
        }
        
        public static TotalDigitsDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TotalDigitsDocument)getTypeLoader().parse(r, TotalDigitsDocument.type, options);
        }
        
        public static TotalDigitsDocument parse(final XMLStreamReader sr) throws XmlException {
            return (TotalDigitsDocument)getTypeLoader().parse(sr, TotalDigitsDocument.type, null);
        }
        
        public static TotalDigitsDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TotalDigitsDocument)getTypeLoader().parse(sr, TotalDigitsDocument.type, options);
        }
        
        public static TotalDigitsDocument parse(final Node node) throws XmlException {
            return (TotalDigitsDocument)getTypeLoader().parse(node, TotalDigitsDocument.type, null);
        }
        
        public static TotalDigitsDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (TotalDigitsDocument)getTypeLoader().parse(node, TotalDigitsDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
