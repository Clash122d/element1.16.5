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
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface SignedPropertiesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("signedpropertiestype163dtype");
    
    SignedSignaturePropertiesType getSignedSignatureProperties();
    
    boolean isSetSignedSignatureProperties();
    
    void setSignedSignatureProperties(final SignedSignaturePropertiesType p0);
    
    SignedSignaturePropertiesType addNewSignedSignatureProperties();
    
    void unsetSignedSignatureProperties();
    
    SignedDataObjectPropertiesType getSignedDataObjectProperties();
    
    boolean isSetSignedDataObjectProperties();
    
    void setSignedDataObjectProperties(final SignedDataObjectPropertiesType p0);
    
    SignedDataObjectPropertiesType addNewSignedDataObjectProperties();
    
    void unsetSignedDataObjectProperties();
    
    String getId();
    
    XmlID xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlID p0);
    
    void unsetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SignedPropertiesType newInstance() {
            return (SignedPropertiesType)getTypeLoader().newInstance(SignedPropertiesType.type, null);
        }
        
        public static SignedPropertiesType newInstance(final XmlOptions options) {
            return (SignedPropertiesType)getTypeLoader().newInstance(SignedPropertiesType.type, options);
        }
        
        public static SignedPropertiesType parse(final String xmlAsString) throws XmlException {
            return (SignedPropertiesType)getTypeLoader().parse(xmlAsString, SignedPropertiesType.type, null);
        }
        
        public static SignedPropertiesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SignedPropertiesType)getTypeLoader().parse(xmlAsString, SignedPropertiesType.type, options);
        }
        
        public static SignedPropertiesType parse(final File file) throws XmlException, IOException {
            return (SignedPropertiesType)getTypeLoader().parse(file, SignedPropertiesType.type, null);
        }
        
        public static SignedPropertiesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SignedPropertiesType)getTypeLoader().parse(file, SignedPropertiesType.type, options);
        }
        
        public static SignedPropertiesType parse(final URL u) throws XmlException, IOException {
            return (SignedPropertiesType)getTypeLoader().parse(u, SignedPropertiesType.type, null);
        }
        
        public static SignedPropertiesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SignedPropertiesType)getTypeLoader().parse(u, SignedPropertiesType.type, options);
        }
        
        public static SignedPropertiesType parse(final InputStream is) throws XmlException, IOException {
            return (SignedPropertiesType)getTypeLoader().parse(is, SignedPropertiesType.type, null);
        }
        
        public static SignedPropertiesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SignedPropertiesType)getTypeLoader().parse(is, SignedPropertiesType.type, options);
        }
        
        public static SignedPropertiesType parse(final Reader r) throws XmlException, IOException {
            return (SignedPropertiesType)getTypeLoader().parse(r, SignedPropertiesType.type, null);
        }
        
        public static SignedPropertiesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SignedPropertiesType)getTypeLoader().parse(r, SignedPropertiesType.type, options);
        }
        
        public static SignedPropertiesType parse(final XMLStreamReader sr) throws XmlException {
            return (SignedPropertiesType)getTypeLoader().parse(sr, SignedPropertiesType.type, null);
        }
        
        public static SignedPropertiesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SignedPropertiesType)getTypeLoader().parse(sr, SignedPropertiesType.type, options);
        }
        
        public static SignedPropertiesType parse(final Node node) throws XmlException {
            return (SignedPropertiesType)getTypeLoader().parse(node, SignedPropertiesType.type, null);
        }
        
        public static SignedPropertiesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SignedPropertiesType)getTypeLoader().parse(node, SignedPropertiesType.type, options);
        }
        
        private Factory() {
        }
    }
}
