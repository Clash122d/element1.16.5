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

public interface RevocationValuesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("revocationvaluestype9a6etype");
    
    CRLValuesType getCRLValues();
    
    boolean isSetCRLValues();
    
    void setCRLValues(final CRLValuesType p0);
    
    CRLValuesType addNewCRLValues();
    
    void unsetCRLValues();
    
    OCSPValuesType getOCSPValues();
    
    boolean isSetOCSPValues();
    
    void setOCSPValues(final OCSPValuesType p0);
    
    OCSPValuesType addNewOCSPValues();
    
    void unsetOCSPValues();
    
    OtherCertStatusValuesType getOtherValues();
    
    boolean isSetOtherValues();
    
    void setOtherValues(final OtherCertStatusValuesType p0);
    
    OtherCertStatusValuesType addNewOtherValues();
    
    void unsetOtherValues();
    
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
        
        public static RevocationValuesType newInstance() {
            return (RevocationValuesType)getTypeLoader().newInstance(RevocationValuesType.type, null);
        }
        
        public static RevocationValuesType newInstance(final XmlOptions options) {
            return (RevocationValuesType)getTypeLoader().newInstance(RevocationValuesType.type, options);
        }
        
        public static RevocationValuesType parse(final String xmlAsString) throws XmlException {
            return (RevocationValuesType)getTypeLoader().parse(xmlAsString, RevocationValuesType.type, null);
        }
        
        public static RevocationValuesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (RevocationValuesType)getTypeLoader().parse(xmlAsString, RevocationValuesType.type, options);
        }
        
        public static RevocationValuesType parse(final File file) throws XmlException, IOException {
            return (RevocationValuesType)getTypeLoader().parse(file, RevocationValuesType.type, null);
        }
        
        public static RevocationValuesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (RevocationValuesType)getTypeLoader().parse(file, RevocationValuesType.type, options);
        }
        
        public static RevocationValuesType parse(final URL u) throws XmlException, IOException {
            return (RevocationValuesType)getTypeLoader().parse(u, RevocationValuesType.type, null);
        }
        
        public static RevocationValuesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (RevocationValuesType)getTypeLoader().parse(u, RevocationValuesType.type, options);
        }
        
        public static RevocationValuesType parse(final InputStream is) throws XmlException, IOException {
            return (RevocationValuesType)getTypeLoader().parse(is, RevocationValuesType.type, null);
        }
        
        public static RevocationValuesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (RevocationValuesType)getTypeLoader().parse(is, RevocationValuesType.type, options);
        }
        
        public static RevocationValuesType parse(final Reader r) throws XmlException, IOException {
            return (RevocationValuesType)getTypeLoader().parse(r, RevocationValuesType.type, null);
        }
        
        public static RevocationValuesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (RevocationValuesType)getTypeLoader().parse(r, RevocationValuesType.type, options);
        }
        
        public static RevocationValuesType parse(final XMLStreamReader sr) throws XmlException {
            return (RevocationValuesType)getTypeLoader().parse(sr, RevocationValuesType.type, null);
        }
        
        public static RevocationValuesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (RevocationValuesType)getTypeLoader().parse(sr, RevocationValuesType.type, options);
        }
        
        public static RevocationValuesType parse(final Node node) throws XmlException {
            return (RevocationValuesType)getTypeLoader().parse(node, RevocationValuesType.type, null);
        }
        
        public static RevocationValuesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (RevocationValuesType)getTypeLoader().parse(node, RevocationValuesType.type, options);
        }
        
        private Factory() {
        }
    }
}
