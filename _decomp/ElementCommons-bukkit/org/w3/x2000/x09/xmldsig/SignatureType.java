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

public interface SignatureType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("signaturetype0a3ftype");
    
    SignedInfoType getSignedInfo();
    
    void setSignedInfo(final SignedInfoType p0);
    
    SignedInfoType addNewSignedInfo();
    
    SignatureValueType getSignatureValue();
    
    void setSignatureValue(final SignatureValueType p0);
    
    SignatureValueType addNewSignatureValue();
    
    KeyInfoType getKeyInfo();
    
    boolean isSetKeyInfo();
    
    void setKeyInfo(final KeyInfoType p0);
    
    KeyInfoType addNewKeyInfo();
    
    void unsetKeyInfo();
    
    List<ObjectType> getObjectList();
    
    ObjectType[] getObjectArray();
    
    ObjectType getObjectArray(final int p0);
    
    int sizeOfObjectArray();
    
    void setObjectArray(final ObjectType[] p0);
    
    void setObjectArray(final int p0, final ObjectType p1);
    
    ObjectType insertNewObject(final int p0);
    
    ObjectType addNewObject();
    
    void removeObject(final int p0);
    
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
        
        public static SignatureType newInstance() {
            return (SignatureType)getTypeLoader().newInstance(SignatureType.type, null);
        }
        
        public static SignatureType newInstance(final XmlOptions options) {
            return (SignatureType)getTypeLoader().newInstance(SignatureType.type, options);
        }
        
        public static SignatureType parse(final String xmlAsString) throws XmlException {
            return (SignatureType)getTypeLoader().parse(xmlAsString, SignatureType.type, null);
        }
        
        public static SignatureType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SignatureType)getTypeLoader().parse(xmlAsString, SignatureType.type, options);
        }
        
        public static SignatureType parse(final File file) throws XmlException, IOException {
            return (SignatureType)getTypeLoader().parse(file, SignatureType.type, null);
        }
        
        public static SignatureType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SignatureType)getTypeLoader().parse(file, SignatureType.type, options);
        }
        
        public static SignatureType parse(final URL u) throws XmlException, IOException {
            return (SignatureType)getTypeLoader().parse(u, SignatureType.type, null);
        }
        
        public static SignatureType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SignatureType)getTypeLoader().parse(u, SignatureType.type, options);
        }
        
        public static SignatureType parse(final InputStream is) throws XmlException, IOException {
            return (SignatureType)getTypeLoader().parse(is, SignatureType.type, null);
        }
        
        public static SignatureType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SignatureType)getTypeLoader().parse(is, SignatureType.type, options);
        }
        
        public static SignatureType parse(final Reader r) throws XmlException, IOException {
            return (SignatureType)getTypeLoader().parse(r, SignatureType.type, null);
        }
        
        public static SignatureType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SignatureType)getTypeLoader().parse(r, SignatureType.type, options);
        }
        
        public static SignatureType parse(final XMLStreamReader sr) throws XmlException {
            return (SignatureType)getTypeLoader().parse(sr, SignatureType.type, null);
        }
        
        public static SignatureType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SignatureType)getTypeLoader().parse(sr, SignatureType.type, options);
        }
        
        public static SignatureType parse(final Node node) throws XmlException {
            return (SignatureType)getTypeLoader().parse(node, SignatureType.type, null);
        }
        
        public static SignatureType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SignatureType)getTypeLoader().parse(node, SignatureType.type, options);
        }
        
        private Factory() {
        }
    }
}
