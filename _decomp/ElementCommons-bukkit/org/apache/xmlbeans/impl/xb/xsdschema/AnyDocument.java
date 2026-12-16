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
import org.apache.xmlbeans.XmlNonNegativeInteger;
import java.math.BigInteger;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface AnyDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anye729doctype");
    
    Any getAny();
    
    void setAny(final Any p0);
    
    Any addNewAny();
    
    public interface Any extends Wildcard
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anye9d1elemtype");
        
        BigInteger getMinOccurs();
        
        XmlNonNegativeInteger xgetMinOccurs();
        
        boolean isSetMinOccurs();
        
        void setMinOccurs(final BigInteger p0);
        
        void xsetMinOccurs(final XmlNonNegativeInteger p0);
        
        void unsetMinOccurs();
        
        Object getMaxOccurs();
        
        AllNNI xgetMaxOccurs();
        
        boolean isSetMaxOccurs();
        
        void setMaxOccurs(final Object p0);
        
        void xsetMaxOccurs(final AllNNI p0);
        
        void unsetMaxOccurs();
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Any newInstance() {
                return (Any)getTypeLoader().newInstance(Any.type, null);
            }
            
            public static Any newInstance(final XmlOptions options) {
                return (Any)getTypeLoader().newInstance(Any.type, options);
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
        
        public static AnyDocument newInstance() {
            return (AnyDocument)getTypeLoader().newInstance(AnyDocument.type, null);
        }
        
        public static AnyDocument newInstance(final XmlOptions options) {
            return (AnyDocument)getTypeLoader().newInstance(AnyDocument.type, options);
        }
        
        public static AnyDocument parse(final String xmlAsString) throws XmlException {
            return (AnyDocument)getTypeLoader().parse(xmlAsString, AnyDocument.type, null);
        }
        
        public static AnyDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (AnyDocument)getTypeLoader().parse(xmlAsString, AnyDocument.type, options);
        }
        
        public static AnyDocument parse(final File file) throws XmlException, IOException {
            return (AnyDocument)getTypeLoader().parse(file, AnyDocument.type, null);
        }
        
        public static AnyDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (AnyDocument)getTypeLoader().parse(file, AnyDocument.type, options);
        }
        
        public static AnyDocument parse(final URL u) throws XmlException, IOException {
            return (AnyDocument)getTypeLoader().parse(u, AnyDocument.type, null);
        }
        
        public static AnyDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (AnyDocument)getTypeLoader().parse(u, AnyDocument.type, options);
        }
        
        public static AnyDocument parse(final InputStream is) throws XmlException, IOException {
            return (AnyDocument)getTypeLoader().parse(is, AnyDocument.type, null);
        }
        
        public static AnyDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (AnyDocument)getTypeLoader().parse(is, AnyDocument.type, options);
        }
        
        public static AnyDocument parse(final Reader r) throws XmlException, IOException {
            return (AnyDocument)getTypeLoader().parse(r, AnyDocument.type, null);
        }
        
        public static AnyDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (AnyDocument)getTypeLoader().parse(r, AnyDocument.type, options);
        }
        
        public static AnyDocument parse(final XMLStreamReader sr) throws XmlException {
            return (AnyDocument)getTypeLoader().parse(sr, AnyDocument.type, null);
        }
        
        public static AnyDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (AnyDocument)getTypeLoader().parse(sr, AnyDocument.type, options);
        }
        
        public static AnyDocument parse(final Node node) throws XmlException {
            return (AnyDocument)getTypeLoader().parse(node, AnyDocument.type, null);
        }
        
        public static AnyDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (AnyDocument)getTypeLoader().parse(node, AnyDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
