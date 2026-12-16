// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13;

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
import org.w3.x2000.x09.xmldsig.DigestValueType;
import org.w3.x2000.x09.xmldsig.DigestMethodType;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface DigestAlgAndValueType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("digestalgandvaluetype234etype");
    
    DigestMethodType getDigestMethod();
    
    void setDigestMethod(final DigestMethodType p0);
    
    DigestMethodType addNewDigestMethod();
    
    byte[] getDigestValue();
    
    DigestValueType xgetDigestValue();
    
    void setDigestValue(final byte[] p0);
    
    void xsetDigestValue(final DigestValueType p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static DigestAlgAndValueType newInstance() {
            return (DigestAlgAndValueType)getTypeLoader().newInstance(DigestAlgAndValueType.type, null);
        }
        
        public static DigestAlgAndValueType newInstance(final XmlOptions options) {
            return (DigestAlgAndValueType)getTypeLoader().newInstance(DigestAlgAndValueType.type, options);
        }
        
        public static DigestAlgAndValueType parse(final String xmlAsString) throws XmlException {
            return (DigestAlgAndValueType)getTypeLoader().parse(xmlAsString, DigestAlgAndValueType.type, null);
        }
        
        public static DigestAlgAndValueType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (DigestAlgAndValueType)getTypeLoader().parse(xmlAsString, DigestAlgAndValueType.type, options);
        }
        
        public static DigestAlgAndValueType parse(final File file) throws XmlException, IOException {
            return (DigestAlgAndValueType)getTypeLoader().parse(file, DigestAlgAndValueType.type, null);
        }
        
        public static DigestAlgAndValueType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (DigestAlgAndValueType)getTypeLoader().parse(file, DigestAlgAndValueType.type, options);
        }
        
        public static DigestAlgAndValueType parse(final URL u) throws XmlException, IOException {
            return (DigestAlgAndValueType)getTypeLoader().parse(u, DigestAlgAndValueType.type, null);
        }
        
        public static DigestAlgAndValueType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (DigestAlgAndValueType)getTypeLoader().parse(u, DigestAlgAndValueType.type, options);
        }
        
        public static DigestAlgAndValueType parse(final InputStream is) throws XmlException, IOException {
            return (DigestAlgAndValueType)getTypeLoader().parse(is, DigestAlgAndValueType.type, null);
        }
        
        public static DigestAlgAndValueType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (DigestAlgAndValueType)getTypeLoader().parse(is, DigestAlgAndValueType.type, options);
        }
        
        public static DigestAlgAndValueType parse(final Reader r) throws XmlException, IOException {
            return (DigestAlgAndValueType)getTypeLoader().parse(r, DigestAlgAndValueType.type, null);
        }
        
        public static DigestAlgAndValueType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (DigestAlgAndValueType)getTypeLoader().parse(r, DigestAlgAndValueType.type, options);
        }
        
        public static DigestAlgAndValueType parse(final XMLStreamReader sr) throws XmlException {
            return (DigestAlgAndValueType)getTypeLoader().parse(sr, DigestAlgAndValueType.type, null);
        }
        
        public static DigestAlgAndValueType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (DigestAlgAndValueType)getTypeLoader().parse(sr, DigestAlgAndValueType.type, options);
        }
        
        public static DigestAlgAndValueType parse(final Node node) throws XmlException {
            return (DigestAlgAndValueType)getTypeLoader().parse(node, DigestAlgAndValueType.type, null);
        }
        
        public static DigestAlgAndValueType parse(final Node node, final XmlOptions options) throws XmlException {
            return (DigestAlgAndValueType)getTypeLoader().parse(node, DigestAlgAndValueType.type, options);
        }
        
        private Factory() {
        }
    }
}
