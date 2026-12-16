// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.x2006.digsig;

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

public interface SignatureInfoV1Document extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("signatureinfov14a6bdoctype");
    
    CTSignatureInfoV1 getSignatureInfoV1();
    
    void setSignatureInfoV1(final CTSignatureInfoV1 p0);
    
    CTSignatureInfoV1 addNewSignatureInfoV1();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SignatureInfoV1Document newInstance() {
            return (SignatureInfoV1Document)getTypeLoader().newInstance(SignatureInfoV1Document.type, null);
        }
        
        public static SignatureInfoV1Document newInstance(final XmlOptions options) {
            return (SignatureInfoV1Document)getTypeLoader().newInstance(SignatureInfoV1Document.type, options);
        }
        
        public static SignatureInfoV1Document parse(final String xmlAsString) throws XmlException {
            return (SignatureInfoV1Document)getTypeLoader().parse(xmlAsString, SignatureInfoV1Document.type, null);
        }
        
        public static SignatureInfoV1Document parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SignatureInfoV1Document)getTypeLoader().parse(xmlAsString, SignatureInfoV1Document.type, options);
        }
        
        public static SignatureInfoV1Document parse(final File file) throws XmlException, IOException {
            return (SignatureInfoV1Document)getTypeLoader().parse(file, SignatureInfoV1Document.type, null);
        }
        
        public static SignatureInfoV1Document parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SignatureInfoV1Document)getTypeLoader().parse(file, SignatureInfoV1Document.type, options);
        }
        
        public static SignatureInfoV1Document parse(final URL u) throws XmlException, IOException {
            return (SignatureInfoV1Document)getTypeLoader().parse(u, SignatureInfoV1Document.type, null);
        }
        
        public static SignatureInfoV1Document parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SignatureInfoV1Document)getTypeLoader().parse(u, SignatureInfoV1Document.type, options);
        }
        
        public static SignatureInfoV1Document parse(final InputStream is) throws XmlException, IOException {
            return (SignatureInfoV1Document)getTypeLoader().parse(is, SignatureInfoV1Document.type, null);
        }
        
        public static SignatureInfoV1Document parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SignatureInfoV1Document)getTypeLoader().parse(is, SignatureInfoV1Document.type, options);
        }
        
        public static SignatureInfoV1Document parse(final Reader r) throws XmlException, IOException {
            return (SignatureInfoV1Document)getTypeLoader().parse(r, SignatureInfoV1Document.type, null);
        }
        
        public static SignatureInfoV1Document parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SignatureInfoV1Document)getTypeLoader().parse(r, SignatureInfoV1Document.type, options);
        }
        
        public static SignatureInfoV1Document parse(final XMLStreamReader sr) throws XmlException {
            return (SignatureInfoV1Document)getTypeLoader().parse(sr, SignatureInfoV1Document.type, null);
        }
        
        public static SignatureInfoV1Document parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SignatureInfoV1Document)getTypeLoader().parse(sr, SignatureInfoV1Document.type, options);
        }
        
        public static SignatureInfoV1Document parse(final Node node) throws XmlException {
            return (SignatureInfoV1Document)getTypeLoader().parse(node, SignatureInfoV1Document.type, null);
        }
        
        public static SignatureInfoV1Document parse(final Node node, final XmlOptions options) throws XmlException {
            return (SignatureInfoV1Document)getTypeLoader().parse(node, SignatureInfoV1Document.type, options);
        }
        
        private Factory() {
        }
    }
}
