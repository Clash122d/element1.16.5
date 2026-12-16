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
import org.apache.xmlbeans.XmlQName;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface KeyrefDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("keyref45afdoctype");
    
    Keyref getKeyref();
    
    void setKeyref(final Keyref p0);
    
    Keyref addNewKeyref();
    
    public interface Keyref extends Keybase
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("keyref7a1felemtype");
        
        QName getRefer();
        
        XmlQName xgetRefer();
        
        void setRefer(final QName p0);
        
        void xsetRefer(final XmlQName p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Keyref newInstance() {
                return (Keyref)getTypeLoader().newInstance(Keyref.type, null);
            }
            
            public static Keyref newInstance(final XmlOptions options) {
                return (Keyref)getTypeLoader().newInstance(Keyref.type, options);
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
        
        public static KeyrefDocument newInstance() {
            return (KeyrefDocument)getTypeLoader().newInstance(KeyrefDocument.type, null);
        }
        
        public static KeyrefDocument newInstance(final XmlOptions options) {
            return (KeyrefDocument)getTypeLoader().newInstance(KeyrefDocument.type, options);
        }
        
        public static KeyrefDocument parse(final String xmlAsString) throws XmlException {
            return (KeyrefDocument)getTypeLoader().parse(xmlAsString, KeyrefDocument.type, null);
        }
        
        public static KeyrefDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (KeyrefDocument)getTypeLoader().parse(xmlAsString, KeyrefDocument.type, options);
        }
        
        public static KeyrefDocument parse(final File file) throws XmlException, IOException {
            return (KeyrefDocument)getTypeLoader().parse(file, KeyrefDocument.type, null);
        }
        
        public static KeyrefDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (KeyrefDocument)getTypeLoader().parse(file, KeyrefDocument.type, options);
        }
        
        public static KeyrefDocument parse(final URL u) throws XmlException, IOException {
            return (KeyrefDocument)getTypeLoader().parse(u, KeyrefDocument.type, null);
        }
        
        public static KeyrefDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (KeyrefDocument)getTypeLoader().parse(u, KeyrefDocument.type, options);
        }
        
        public static KeyrefDocument parse(final InputStream is) throws XmlException, IOException {
            return (KeyrefDocument)getTypeLoader().parse(is, KeyrefDocument.type, null);
        }
        
        public static KeyrefDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (KeyrefDocument)getTypeLoader().parse(is, KeyrefDocument.type, options);
        }
        
        public static KeyrefDocument parse(final Reader r) throws XmlException, IOException {
            return (KeyrefDocument)getTypeLoader().parse(r, KeyrefDocument.type, null);
        }
        
        public static KeyrefDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (KeyrefDocument)getTypeLoader().parse(r, KeyrefDocument.type, options);
        }
        
        public static KeyrefDocument parse(final XMLStreamReader sr) throws XmlException {
            return (KeyrefDocument)getTypeLoader().parse(sr, KeyrefDocument.type, null);
        }
        
        public static KeyrefDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (KeyrefDocument)getTypeLoader().parse(sr, KeyrefDocument.type, options);
        }
        
        public static KeyrefDocument parse(final Node node) throws XmlException {
            return (KeyrefDocument)getTypeLoader().parse(node, KeyrefDocument.type, null);
        }
        
        public static KeyrefDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (KeyrefDocument)getTypeLoader().parse(node, KeyrefDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
