// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface SignatureDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("signature5269doctype");
    
    SignatureType getSignature();
    
    void setSignature(final SignatureType p0);
    
    SignatureType addNewSignature();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SignatureDocument newInstance() {
            return (SignatureDocument)getTypeLoader().newInstance(SignatureDocument.type, null);
        }
        
        public static SignatureDocument newInstance(final XmlOptions options) {
            return (SignatureDocument)getTypeLoader().newInstance(SignatureDocument.type, options);
        }
        
        public static SignatureDocument parse(final String xmlAsString) throws XmlException {
            return (SignatureDocument)getTypeLoader().parse(xmlAsString, SignatureDocument.type, null);
        }
        
        public static SignatureDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SignatureDocument)getTypeLoader().parse(xmlAsString, SignatureDocument.type, options);
        }
        
        public static SignatureDocument parse(final File file) throws XmlException, IOException {
            return (SignatureDocument)getTypeLoader().parse(file, SignatureDocument.type, null);
        }
        
        public static SignatureDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SignatureDocument)getTypeLoader().parse(file, SignatureDocument.type, options);
        }
        
        public static SignatureDocument parse(final URL u) throws XmlException, IOException {
            return (SignatureDocument)getTypeLoader().parse(u, SignatureDocument.type, null);
        }
        
        public static SignatureDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SignatureDocument)getTypeLoader().parse(u, SignatureDocument.type, options);
        }
        
        public static SignatureDocument parse(final InputStream is) throws XmlException, IOException {
            return (SignatureDocument)getTypeLoader().parse(is, SignatureDocument.type, null);
        }
        
        public static SignatureDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SignatureDocument)getTypeLoader().parse(is, SignatureDocument.type, options);
        }
        
        public static SignatureDocument parse(final Reader r) throws XmlException, IOException {
            return (SignatureDocument)getTypeLoader().parse(r, SignatureDocument.type, null);
        }
        
        public static SignatureDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SignatureDocument)getTypeLoader().parse(r, SignatureDocument.type, options);
        }
        
        public static SignatureDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SignatureDocument)getTypeLoader().parse(sr, SignatureDocument.type, null);
        }
        
        public static SignatureDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SignatureDocument)getTypeLoader().parse(sr, SignatureDocument.type, options);
        }
        
        public static SignatureDocument parse(final Node node) throws XmlException {
            return (SignatureDocument)getTypeLoader().parse(node, SignatureDocument.type, null);
        }
        
        public static SignatureDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SignatureDocument)getTypeLoader().parse(node, SignatureDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
