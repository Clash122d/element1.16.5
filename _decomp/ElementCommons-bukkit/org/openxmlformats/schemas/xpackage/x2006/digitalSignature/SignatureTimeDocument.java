// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.xpackage.x2006.digitalSignature;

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

public interface SignatureTimeDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("signaturetime9c91doctype");
    
    CTSignatureTime getSignatureTime();
    
    void setSignatureTime(final CTSignatureTime p0);
    
    CTSignatureTime addNewSignatureTime();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SignatureTimeDocument newInstance() {
            return (SignatureTimeDocument)getTypeLoader().newInstance(SignatureTimeDocument.type, null);
        }
        
        public static SignatureTimeDocument newInstance(final XmlOptions options) {
            return (SignatureTimeDocument)getTypeLoader().newInstance(SignatureTimeDocument.type, options);
        }
        
        public static SignatureTimeDocument parse(final String xmlAsString) throws XmlException {
            return (SignatureTimeDocument)getTypeLoader().parse(xmlAsString, SignatureTimeDocument.type, null);
        }
        
        public static SignatureTimeDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SignatureTimeDocument)getTypeLoader().parse(xmlAsString, SignatureTimeDocument.type, options);
        }
        
        public static SignatureTimeDocument parse(final File file) throws XmlException, IOException {
            return (SignatureTimeDocument)getTypeLoader().parse(file, SignatureTimeDocument.type, null);
        }
        
        public static SignatureTimeDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SignatureTimeDocument)getTypeLoader().parse(file, SignatureTimeDocument.type, options);
        }
        
        public static SignatureTimeDocument parse(final URL u) throws XmlException, IOException {
            return (SignatureTimeDocument)getTypeLoader().parse(u, SignatureTimeDocument.type, null);
        }
        
        public static SignatureTimeDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SignatureTimeDocument)getTypeLoader().parse(u, SignatureTimeDocument.type, options);
        }
        
        public static SignatureTimeDocument parse(final InputStream is) throws XmlException, IOException {
            return (SignatureTimeDocument)getTypeLoader().parse(is, SignatureTimeDocument.type, null);
        }
        
        public static SignatureTimeDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SignatureTimeDocument)getTypeLoader().parse(is, SignatureTimeDocument.type, options);
        }
        
        public static SignatureTimeDocument parse(final Reader r) throws XmlException, IOException {
            return (SignatureTimeDocument)getTypeLoader().parse(r, SignatureTimeDocument.type, null);
        }
        
        public static SignatureTimeDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SignatureTimeDocument)getTypeLoader().parse(r, SignatureTimeDocument.type, options);
        }
        
        public static SignatureTimeDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SignatureTimeDocument)getTypeLoader().parse(sr, SignatureTimeDocument.type, null);
        }
        
        public static SignatureTimeDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SignatureTimeDocument)getTypeLoader().parse(sr, SignatureTimeDocument.type, options);
        }
        
        public static SignatureTimeDocument parse(final Node node) throws XmlException {
            return (SignatureTimeDocument)getTypeLoader().parse(node, SignatureTimeDocument.type, null);
        }
        
        public static SignatureTimeDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SignatureTimeDocument)getTypeLoader().parse(node, SignatureTimeDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
