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
import org.apache.xmlbeans.XmlInteger;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface X509IssuerSerialType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("x509issuerserialtype7eb2type");
    
    String getX509IssuerName();
    
    XmlString xgetX509IssuerName();
    
    void setX509IssuerName(final String p0);
    
    void xsetX509IssuerName(final XmlString p0);
    
    BigInteger getX509SerialNumber();
    
    XmlInteger xgetX509SerialNumber();
    
    void setX509SerialNumber(final BigInteger p0);
    
    void xsetX509SerialNumber(final XmlInteger p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static X509IssuerSerialType newInstance() {
            return (X509IssuerSerialType)getTypeLoader().newInstance(X509IssuerSerialType.type, null);
        }
        
        public static X509IssuerSerialType newInstance(final XmlOptions options) {
            return (X509IssuerSerialType)getTypeLoader().newInstance(X509IssuerSerialType.type, options);
        }
        
        public static X509IssuerSerialType parse(final String xmlAsString) throws XmlException {
            return (X509IssuerSerialType)getTypeLoader().parse(xmlAsString, X509IssuerSerialType.type, null);
        }
        
        public static X509IssuerSerialType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (X509IssuerSerialType)getTypeLoader().parse(xmlAsString, X509IssuerSerialType.type, options);
        }
        
        public static X509IssuerSerialType parse(final File file) throws XmlException, IOException {
            return (X509IssuerSerialType)getTypeLoader().parse(file, X509IssuerSerialType.type, null);
        }
        
        public static X509IssuerSerialType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (X509IssuerSerialType)getTypeLoader().parse(file, X509IssuerSerialType.type, options);
        }
        
        public static X509IssuerSerialType parse(final URL u) throws XmlException, IOException {
            return (X509IssuerSerialType)getTypeLoader().parse(u, X509IssuerSerialType.type, null);
        }
        
        public static X509IssuerSerialType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (X509IssuerSerialType)getTypeLoader().parse(u, X509IssuerSerialType.type, options);
        }
        
        public static X509IssuerSerialType parse(final InputStream is) throws XmlException, IOException {
            return (X509IssuerSerialType)getTypeLoader().parse(is, X509IssuerSerialType.type, null);
        }
        
        public static X509IssuerSerialType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (X509IssuerSerialType)getTypeLoader().parse(is, X509IssuerSerialType.type, options);
        }
        
        public static X509IssuerSerialType parse(final Reader r) throws XmlException, IOException {
            return (X509IssuerSerialType)getTypeLoader().parse(r, X509IssuerSerialType.type, null);
        }
        
        public static X509IssuerSerialType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (X509IssuerSerialType)getTypeLoader().parse(r, X509IssuerSerialType.type, options);
        }
        
        public static X509IssuerSerialType parse(final XMLStreamReader sr) throws XmlException {
            return (X509IssuerSerialType)getTypeLoader().parse(sr, X509IssuerSerialType.type, null);
        }
        
        public static X509IssuerSerialType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (X509IssuerSerialType)getTypeLoader().parse(sr, X509IssuerSerialType.type, options);
        }
        
        public static X509IssuerSerialType parse(final Node node) throws XmlException {
            return (X509IssuerSerialType)getTypeLoader().parse(node, X509IssuerSerialType.type, null);
        }
        
        public static X509IssuerSerialType parse(final Node node, final XmlOptions options) throws XmlException {
            return (X509IssuerSerialType)getTypeLoader().parse(node, X509IssuerSerialType.type, options);
        }
        
        private Factory() {
        }
    }
}
