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
import org.apache.xmlbeans.XmlID;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface SignedInfoType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("signedinfotype54dbtype");
    
    CanonicalizationMethodType getCanonicalizationMethod();
    
    void setCanonicalizationMethod(final CanonicalizationMethodType p0);
    
    CanonicalizationMethodType addNewCanonicalizationMethod();
    
    SignatureMethodType getSignatureMethod();
    
    void setSignatureMethod(final SignatureMethodType p0);
    
    SignatureMethodType addNewSignatureMethod();
    
    List<ReferenceType> getReferenceList();
    
    ReferenceType[] getReferenceArray();
    
    ReferenceType getReferenceArray(final int p0);
    
    int sizeOfReferenceArray();
    
    void setReferenceArray(final ReferenceType[] p0);
    
    void setReferenceArray(final int p0, final ReferenceType p1);
    
    ReferenceType insertNewReference(final int p0);
    
    ReferenceType addNewReference();
    
    void removeReference(final int p0);
    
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
        
        public static SignedInfoType newInstance() {
            return (SignedInfoType)getTypeLoader().newInstance(SignedInfoType.type, null);
        }
        
        public static SignedInfoType newInstance(final XmlOptions options) {
            return (SignedInfoType)getTypeLoader().newInstance(SignedInfoType.type, options);
        }
        
        public static SignedInfoType parse(final String xmlAsString) throws XmlException {
            return (SignedInfoType)getTypeLoader().parse(xmlAsString, SignedInfoType.type, null);
        }
        
        public static SignedInfoType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SignedInfoType)getTypeLoader().parse(xmlAsString, SignedInfoType.type, options);
        }
        
        public static SignedInfoType parse(final File file) throws XmlException, IOException {
            return (SignedInfoType)getTypeLoader().parse(file, SignedInfoType.type, null);
        }
        
        public static SignedInfoType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SignedInfoType)getTypeLoader().parse(file, SignedInfoType.type, options);
        }
        
        public static SignedInfoType parse(final URL u) throws XmlException, IOException {
            return (SignedInfoType)getTypeLoader().parse(u, SignedInfoType.type, null);
        }
        
        public static SignedInfoType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SignedInfoType)getTypeLoader().parse(u, SignedInfoType.type, options);
        }
        
        public static SignedInfoType parse(final InputStream is) throws XmlException, IOException {
            return (SignedInfoType)getTypeLoader().parse(is, SignedInfoType.type, null);
        }
        
        public static SignedInfoType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SignedInfoType)getTypeLoader().parse(is, SignedInfoType.type, options);
        }
        
        public static SignedInfoType parse(final Reader r) throws XmlException, IOException {
            return (SignedInfoType)getTypeLoader().parse(r, SignedInfoType.type, null);
        }
        
        public static SignedInfoType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SignedInfoType)getTypeLoader().parse(r, SignedInfoType.type, options);
        }
        
        public static SignedInfoType parse(final XMLStreamReader sr) throws XmlException {
            return (SignedInfoType)getTypeLoader().parse(sr, SignedInfoType.type, null);
        }
        
        public static SignedInfoType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SignedInfoType)getTypeLoader().parse(sr, SignedInfoType.type, options);
        }
        
        public static SignedInfoType parse(final Node node) throws XmlException {
            return (SignedInfoType)getTypeLoader().parse(node, SignedInfoType.type, null);
        }
        
        public static SignedInfoType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SignedInfoType)getTypeLoader().parse(node, SignedInfoType.type, options);
        }
        
        private Factory() {
        }
    }
}
