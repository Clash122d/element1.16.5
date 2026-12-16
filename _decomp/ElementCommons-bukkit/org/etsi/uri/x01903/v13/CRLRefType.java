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

public interface CRLRefType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("crlreftype4444type");
    
    DigestAlgAndValueType getDigestAlgAndValue();
    
    void setDigestAlgAndValue(final DigestAlgAndValueType p0);
    
    DigestAlgAndValueType addNewDigestAlgAndValue();
    
    CRLIdentifierType getCRLIdentifier();
    
    boolean isSetCRLIdentifier();
    
    void setCRLIdentifier(final CRLIdentifierType p0);
    
    CRLIdentifierType addNewCRLIdentifier();
    
    void unsetCRLIdentifier();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CRLRefType newInstance() {
            return (CRLRefType)getTypeLoader().newInstance(CRLRefType.type, null);
        }
        
        public static CRLRefType newInstance(final XmlOptions options) {
            return (CRLRefType)getTypeLoader().newInstance(CRLRefType.type, options);
        }
        
        public static CRLRefType parse(final String xmlAsString) throws XmlException {
            return (CRLRefType)getTypeLoader().parse(xmlAsString, CRLRefType.type, null);
        }
        
        public static CRLRefType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CRLRefType)getTypeLoader().parse(xmlAsString, CRLRefType.type, options);
        }
        
        public static CRLRefType parse(final File file) throws XmlException, IOException {
            return (CRLRefType)getTypeLoader().parse(file, CRLRefType.type, null);
        }
        
        public static CRLRefType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CRLRefType)getTypeLoader().parse(file, CRLRefType.type, options);
        }
        
        public static CRLRefType parse(final URL u) throws XmlException, IOException {
            return (CRLRefType)getTypeLoader().parse(u, CRLRefType.type, null);
        }
        
        public static CRLRefType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CRLRefType)getTypeLoader().parse(u, CRLRefType.type, options);
        }
        
        public static CRLRefType parse(final InputStream is) throws XmlException, IOException {
            return (CRLRefType)getTypeLoader().parse(is, CRLRefType.type, null);
        }
        
        public static CRLRefType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CRLRefType)getTypeLoader().parse(is, CRLRefType.type, options);
        }
        
        public static CRLRefType parse(final Reader r) throws XmlException, IOException {
            return (CRLRefType)getTypeLoader().parse(r, CRLRefType.type, null);
        }
        
        public static CRLRefType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CRLRefType)getTypeLoader().parse(r, CRLRefType.type, options);
        }
        
        public static CRLRefType parse(final XMLStreamReader sr) throws XmlException {
            return (CRLRefType)getTypeLoader().parse(sr, CRLRefType.type, null);
        }
        
        public static CRLRefType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CRLRefType)getTypeLoader().parse(sr, CRLRefType.type, options);
        }
        
        public static CRLRefType parse(final Node node) throws XmlException {
            return (CRLRefType)getTypeLoader().parse(node, CRLRefType.type, null);
        }
        
        public static CRLRefType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CRLRefType)getTypeLoader().parse(node, CRLRefType.type, options);
        }
        
        private Factory() {
        }
    }
}
