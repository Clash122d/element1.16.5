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

public interface SignaturePolicyIdentifierType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("signaturepolicyidentifiertype80aftype");
    
    SignaturePolicyIdType getSignaturePolicyId();
    
    boolean isSetSignaturePolicyId();
    
    void setSignaturePolicyId(final SignaturePolicyIdType p0);
    
    SignaturePolicyIdType addNewSignaturePolicyId();
    
    void unsetSignaturePolicyId();
    
    XmlObject getSignaturePolicyImplied();
    
    boolean isSetSignaturePolicyImplied();
    
    void setSignaturePolicyImplied(final XmlObject p0);
    
    XmlObject addNewSignaturePolicyImplied();
    
    void unsetSignaturePolicyImplied();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SignaturePolicyIdentifierType newInstance() {
            return (SignaturePolicyIdentifierType)getTypeLoader().newInstance(SignaturePolicyIdentifierType.type, null);
        }
        
        public static SignaturePolicyIdentifierType newInstance(final XmlOptions options) {
            return (SignaturePolicyIdentifierType)getTypeLoader().newInstance(SignaturePolicyIdentifierType.type, options);
        }
        
        public static SignaturePolicyIdentifierType parse(final String xmlAsString) throws XmlException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(xmlAsString, SignaturePolicyIdentifierType.type, null);
        }
        
        public static SignaturePolicyIdentifierType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(xmlAsString, SignaturePolicyIdentifierType.type, options);
        }
        
        public static SignaturePolicyIdentifierType parse(final File file) throws XmlException, IOException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(file, SignaturePolicyIdentifierType.type, null);
        }
        
        public static SignaturePolicyIdentifierType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(file, SignaturePolicyIdentifierType.type, options);
        }
        
        public static SignaturePolicyIdentifierType parse(final URL u) throws XmlException, IOException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(u, SignaturePolicyIdentifierType.type, null);
        }
        
        public static SignaturePolicyIdentifierType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(u, SignaturePolicyIdentifierType.type, options);
        }
        
        public static SignaturePolicyIdentifierType parse(final InputStream is) throws XmlException, IOException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(is, SignaturePolicyIdentifierType.type, null);
        }
        
        public static SignaturePolicyIdentifierType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(is, SignaturePolicyIdentifierType.type, options);
        }
        
        public static SignaturePolicyIdentifierType parse(final Reader r) throws XmlException, IOException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(r, SignaturePolicyIdentifierType.type, null);
        }
        
        public static SignaturePolicyIdentifierType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(r, SignaturePolicyIdentifierType.type, options);
        }
        
        public static SignaturePolicyIdentifierType parse(final XMLStreamReader sr) throws XmlException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(sr, SignaturePolicyIdentifierType.type, null);
        }
        
        public static SignaturePolicyIdentifierType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(sr, SignaturePolicyIdentifierType.type, options);
        }
        
        public static SignaturePolicyIdentifierType parse(final Node node) throws XmlException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(node, SignaturePolicyIdentifierType.type, null);
        }
        
        public static SignaturePolicyIdentifierType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SignaturePolicyIdentifierType)getTypeLoader().parse(node, SignaturePolicyIdentifierType.type, options);
        }
        
        private Factory() {
        }
    }
}
