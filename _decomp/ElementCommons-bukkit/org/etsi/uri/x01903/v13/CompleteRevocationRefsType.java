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

public interface CompleteRevocationRefsType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("completerevocationrefstyped8a5type");
    
    CRLRefsType getCRLRefs();
    
    boolean isSetCRLRefs();
    
    void setCRLRefs(final CRLRefsType p0);
    
    CRLRefsType addNewCRLRefs();
    
    void unsetCRLRefs();
    
    OCSPRefsType getOCSPRefs();
    
    boolean isSetOCSPRefs();
    
    void setOCSPRefs(final OCSPRefsType p0);
    
    OCSPRefsType addNewOCSPRefs();
    
    void unsetOCSPRefs();
    
    OtherCertStatusRefsType getOtherRefs();
    
    boolean isSetOtherRefs();
    
    void setOtherRefs(final OtherCertStatusRefsType p0);
    
    OtherCertStatusRefsType addNewOtherRefs();
    
    void unsetOtherRefs();
    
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
        
        public static CompleteRevocationRefsType newInstance() {
            return (CompleteRevocationRefsType)getTypeLoader().newInstance(CompleteRevocationRefsType.type, null);
        }
        
        public static CompleteRevocationRefsType newInstance(final XmlOptions options) {
            return (CompleteRevocationRefsType)getTypeLoader().newInstance(CompleteRevocationRefsType.type, options);
        }
        
        public static CompleteRevocationRefsType parse(final String xmlAsString) throws XmlException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(xmlAsString, CompleteRevocationRefsType.type, null);
        }
        
        public static CompleteRevocationRefsType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(xmlAsString, CompleteRevocationRefsType.type, options);
        }
        
        public static CompleteRevocationRefsType parse(final File file) throws XmlException, IOException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(file, CompleteRevocationRefsType.type, null);
        }
        
        public static CompleteRevocationRefsType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(file, CompleteRevocationRefsType.type, options);
        }
        
        public static CompleteRevocationRefsType parse(final URL u) throws XmlException, IOException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(u, CompleteRevocationRefsType.type, null);
        }
        
        public static CompleteRevocationRefsType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(u, CompleteRevocationRefsType.type, options);
        }
        
        public static CompleteRevocationRefsType parse(final InputStream is) throws XmlException, IOException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(is, CompleteRevocationRefsType.type, null);
        }
        
        public static CompleteRevocationRefsType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(is, CompleteRevocationRefsType.type, options);
        }
        
        public static CompleteRevocationRefsType parse(final Reader r) throws XmlException, IOException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(r, CompleteRevocationRefsType.type, null);
        }
        
        public static CompleteRevocationRefsType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(r, CompleteRevocationRefsType.type, options);
        }
        
        public static CompleteRevocationRefsType parse(final XMLStreamReader sr) throws XmlException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(sr, CompleteRevocationRefsType.type, null);
        }
        
        public static CompleteRevocationRefsType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(sr, CompleteRevocationRefsType.type, options);
        }
        
        public static CompleteRevocationRefsType parse(final Node node) throws XmlException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(node, CompleteRevocationRefsType.type, null);
        }
        
        public static CompleteRevocationRefsType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CompleteRevocationRefsType)getTypeLoader().parse(node, CompleteRevocationRefsType.type, options);
        }
        
        private Factory() {
        }
    }
}
