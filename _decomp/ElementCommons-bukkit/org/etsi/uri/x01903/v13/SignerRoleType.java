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

public interface SignerRoleType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("signerroletypef58etype");
    
    ClaimedRolesListType getClaimedRoles();
    
    boolean isSetClaimedRoles();
    
    void setClaimedRoles(final ClaimedRolesListType p0);
    
    ClaimedRolesListType addNewClaimedRoles();
    
    void unsetClaimedRoles();
    
    CertifiedRolesListType getCertifiedRoles();
    
    boolean isSetCertifiedRoles();
    
    void setCertifiedRoles(final CertifiedRolesListType p0);
    
    CertifiedRolesListType addNewCertifiedRoles();
    
    void unsetCertifiedRoles();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SignerRoleType newInstance() {
            return (SignerRoleType)getTypeLoader().newInstance(SignerRoleType.type, null);
        }
        
        public static SignerRoleType newInstance(final XmlOptions options) {
            return (SignerRoleType)getTypeLoader().newInstance(SignerRoleType.type, options);
        }
        
        public static SignerRoleType parse(final String xmlAsString) throws XmlException {
            return (SignerRoleType)getTypeLoader().parse(xmlAsString, SignerRoleType.type, null);
        }
        
        public static SignerRoleType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SignerRoleType)getTypeLoader().parse(xmlAsString, SignerRoleType.type, options);
        }
        
        public static SignerRoleType parse(final File file) throws XmlException, IOException {
            return (SignerRoleType)getTypeLoader().parse(file, SignerRoleType.type, null);
        }
        
        public static SignerRoleType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SignerRoleType)getTypeLoader().parse(file, SignerRoleType.type, options);
        }
        
        public static SignerRoleType parse(final URL u) throws XmlException, IOException {
            return (SignerRoleType)getTypeLoader().parse(u, SignerRoleType.type, null);
        }
        
        public static SignerRoleType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SignerRoleType)getTypeLoader().parse(u, SignerRoleType.type, options);
        }
        
        public static SignerRoleType parse(final InputStream is) throws XmlException, IOException {
            return (SignerRoleType)getTypeLoader().parse(is, SignerRoleType.type, null);
        }
        
        public static SignerRoleType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SignerRoleType)getTypeLoader().parse(is, SignerRoleType.type, options);
        }
        
        public static SignerRoleType parse(final Reader r) throws XmlException, IOException {
            return (SignerRoleType)getTypeLoader().parse(r, SignerRoleType.type, null);
        }
        
        public static SignerRoleType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SignerRoleType)getTypeLoader().parse(r, SignerRoleType.type, options);
        }
        
        public static SignerRoleType parse(final XMLStreamReader sr) throws XmlException {
            return (SignerRoleType)getTypeLoader().parse(sr, SignerRoleType.type, null);
        }
        
        public static SignerRoleType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SignerRoleType)getTypeLoader().parse(sr, SignerRoleType.type, options);
        }
        
        public static SignerRoleType parse(final Node node) throws XmlException {
            return (SignerRoleType)getTypeLoader().parse(node, SignerRoleType.type, null);
        }
        
        public static SignerRoleType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SignerRoleType)getTypeLoader().parse(node, SignerRoleType.type, options);
        }
        
        private Factory() {
        }
    }
}
