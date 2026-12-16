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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface OCSPRefType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ocspreftype089etype");
    
    OCSPIdentifierType getOCSPIdentifier();
    
    void setOCSPIdentifier(final OCSPIdentifierType p0);
    
    OCSPIdentifierType addNewOCSPIdentifier();
    
    DigestAlgAndValueType getDigestAlgAndValue();
    
    boolean isSetDigestAlgAndValue();
    
    void setDigestAlgAndValue(final DigestAlgAndValueType p0);
    
    DigestAlgAndValueType addNewDigestAlgAndValue();
    
    void unsetDigestAlgAndValue();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static OCSPRefType newInstance() {
            return (OCSPRefType)getTypeLoader().newInstance(OCSPRefType.type, null);
        }
        
        public static OCSPRefType newInstance(final XmlOptions options) {
            return (OCSPRefType)getTypeLoader().newInstance(OCSPRefType.type, options);
        }
        
        public static OCSPRefType parse(final String xmlAsString) throws XmlException {
            return (OCSPRefType)getTypeLoader().parse(xmlAsString, OCSPRefType.type, null);
        }
        
        public static OCSPRefType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (OCSPRefType)getTypeLoader().parse(xmlAsString, OCSPRefType.type, options);
        }
        
        public static OCSPRefType parse(final File file) throws XmlException, IOException {
            return (OCSPRefType)getTypeLoader().parse(file, OCSPRefType.type, null);
        }
        
        public static OCSPRefType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (OCSPRefType)getTypeLoader().parse(file, OCSPRefType.type, options);
        }
        
        public static OCSPRefType parse(final URL u) throws XmlException, IOException {
            return (OCSPRefType)getTypeLoader().parse(u, OCSPRefType.type, null);
        }
        
        public static OCSPRefType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (OCSPRefType)getTypeLoader().parse(u, OCSPRefType.type, options);
        }
        
        public static OCSPRefType parse(final InputStream is) throws XmlException, IOException {
            return (OCSPRefType)getTypeLoader().parse(is, OCSPRefType.type, null);
        }
        
        public static OCSPRefType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (OCSPRefType)getTypeLoader().parse(is, OCSPRefType.type, options);
        }
        
        public static OCSPRefType parse(final Reader r) throws XmlException, IOException {
            return (OCSPRefType)getTypeLoader().parse(r, OCSPRefType.type, null);
        }
        
        public static OCSPRefType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (OCSPRefType)getTypeLoader().parse(r, OCSPRefType.type, options);
        }
        
        public static OCSPRefType parse(final XMLStreamReader sr) throws XmlException {
            return (OCSPRefType)getTypeLoader().parse(sr, OCSPRefType.type, null);
        }
        
        public static OCSPRefType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (OCSPRefType)getTypeLoader().parse(sr, OCSPRefType.type, options);
        }
        
        public static OCSPRefType parse(final Node node) throws XmlException {
            return (OCSPRefType)getTypeLoader().parse(node, OCSPRefType.type, null);
        }
        
        public static OCSPRefType parse(final Node node, final XmlOptions options) throws XmlException {
            return (OCSPRefType)getTypeLoader().parse(node, OCSPRefType.type, options);
        }
        
        private Factory() {
        }
    }
}
