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
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface SignedSignaturePropertiesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("signedsignaturepropertiestype06abtype");
    
    Calendar getSigningTime();
    
    XmlDateTime xgetSigningTime();
    
    boolean isSetSigningTime();
    
    void setSigningTime(final Calendar p0);
    
    void xsetSigningTime(final XmlDateTime p0);
    
    void unsetSigningTime();
    
    CertIDListType getSigningCertificate();
    
    boolean isSetSigningCertificate();
    
    void setSigningCertificate(final CertIDListType p0);
    
    CertIDListType addNewSigningCertificate();
    
    void unsetSigningCertificate();
    
    SignaturePolicyIdentifierType getSignaturePolicyIdentifier();
    
    boolean isSetSignaturePolicyIdentifier();
    
    void setSignaturePolicyIdentifier(final SignaturePolicyIdentifierType p0);
    
    SignaturePolicyIdentifierType addNewSignaturePolicyIdentifier();
    
    void unsetSignaturePolicyIdentifier();
    
    SignatureProductionPlaceType getSignatureProductionPlace();
    
    boolean isSetSignatureProductionPlace();
    
    void setSignatureProductionPlace(final SignatureProductionPlaceType p0);
    
    SignatureProductionPlaceType addNewSignatureProductionPlace();
    
    void unsetSignatureProductionPlace();
    
    SignerRoleType getSignerRole();
    
    boolean isSetSignerRole();
    
    void setSignerRole(final SignerRoleType p0);
    
    SignerRoleType addNewSignerRole();
    
    void unsetSignerRole();
    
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
        
        public static SignedSignaturePropertiesType newInstance() {
            return (SignedSignaturePropertiesType)getTypeLoader().newInstance(SignedSignaturePropertiesType.type, null);
        }
        
        public static SignedSignaturePropertiesType newInstance(final XmlOptions options) {
            return (SignedSignaturePropertiesType)getTypeLoader().newInstance(SignedSignaturePropertiesType.type, options);
        }
        
        public static SignedSignaturePropertiesType parse(final String xmlAsString) throws XmlException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(xmlAsString, SignedSignaturePropertiesType.type, null);
        }
        
        public static SignedSignaturePropertiesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(xmlAsString, SignedSignaturePropertiesType.type, options);
        }
        
        public static SignedSignaturePropertiesType parse(final File file) throws XmlException, IOException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(file, SignedSignaturePropertiesType.type, null);
        }
        
        public static SignedSignaturePropertiesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(file, SignedSignaturePropertiesType.type, options);
        }
        
        public static SignedSignaturePropertiesType parse(final URL u) throws XmlException, IOException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(u, SignedSignaturePropertiesType.type, null);
        }
        
        public static SignedSignaturePropertiesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(u, SignedSignaturePropertiesType.type, options);
        }
        
        public static SignedSignaturePropertiesType parse(final InputStream is) throws XmlException, IOException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(is, SignedSignaturePropertiesType.type, null);
        }
        
        public static SignedSignaturePropertiesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(is, SignedSignaturePropertiesType.type, options);
        }
        
        public static SignedSignaturePropertiesType parse(final Reader r) throws XmlException, IOException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(r, SignedSignaturePropertiesType.type, null);
        }
        
        public static SignedSignaturePropertiesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(r, SignedSignaturePropertiesType.type, options);
        }
        
        public static SignedSignaturePropertiesType parse(final XMLStreamReader sr) throws XmlException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(sr, SignedSignaturePropertiesType.type, null);
        }
        
        public static SignedSignaturePropertiesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(sr, SignedSignaturePropertiesType.type, options);
        }
        
        public static SignedSignaturePropertiesType parse(final Node node) throws XmlException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(node, SignedSignaturePropertiesType.type, null);
        }
        
        public static SignedSignaturePropertiesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SignedSignaturePropertiesType)getTypeLoader().parse(node, SignedSignaturePropertiesType.type, options);
        }
        
        private Factory() {
        }
    }
}
