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
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlInteger;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CRLIdentifierType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("crlidentifiertypeb702type");
    
    String getIssuer();
    
    XmlString xgetIssuer();
    
    void setIssuer(final String p0);
    
    void xsetIssuer(final XmlString p0);
    
    Calendar getIssueTime();
    
    XmlDateTime xgetIssueTime();
    
    void setIssueTime(final Calendar p0);
    
    void xsetIssueTime(final XmlDateTime p0);
    
    BigInteger getNumber();
    
    XmlInteger xgetNumber();
    
    boolean isSetNumber();
    
    void setNumber(final BigInteger p0);
    
    void xsetNumber(final XmlInteger p0);
    
    void unsetNumber();
    
    String getURI();
    
    XmlAnyURI xgetURI();
    
    boolean isSetURI();
    
    void setURI(final String p0);
    
    void xsetURI(final XmlAnyURI p0);
    
    void unsetURI();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CRLIdentifierType newInstance() {
            return (CRLIdentifierType)getTypeLoader().newInstance(CRLIdentifierType.type, null);
        }
        
        public static CRLIdentifierType newInstance(final XmlOptions options) {
            return (CRLIdentifierType)getTypeLoader().newInstance(CRLIdentifierType.type, options);
        }
        
        public static CRLIdentifierType parse(final String xmlAsString) throws XmlException {
            return (CRLIdentifierType)getTypeLoader().parse(xmlAsString, CRLIdentifierType.type, null);
        }
        
        public static CRLIdentifierType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CRLIdentifierType)getTypeLoader().parse(xmlAsString, CRLIdentifierType.type, options);
        }
        
        public static CRLIdentifierType parse(final File file) throws XmlException, IOException {
            return (CRLIdentifierType)getTypeLoader().parse(file, CRLIdentifierType.type, null);
        }
        
        public static CRLIdentifierType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CRLIdentifierType)getTypeLoader().parse(file, CRLIdentifierType.type, options);
        }
        
        public static CRLIdentifierType parse(final URL u) throws XmlException, IOException {
            return (CRLIdentifierType)getTypeLoader().parse(u, CRLIdentifierType.type, null);
        }
        
        public static CRLIdentifierType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CRLIdentifierType)getTypeLoader().parse(u, CRLIdentifierType.type, options);
        }
        
        public static CRLIdentifierType parse(final InputStream is) throws XmlException, IOException {
            return (CRLIdentifierType)getTypeLoader().parse(is, CRLIdentifierType.type, null);
        }
        
        public static CRLIdentifierType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CRLIdentifierType)getTypeLoader().parse(is, CRLIdentifierType.type, options);
        }
        
        public static CRLIdentifierType parse(final Reader r) throws XmlException, IOException {
            return (CRLIdentifierType)getTypeLoader().parse(r, CRLIdentifierType.type, null);
        }
        
        public static CRLIdentifierType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CRLIdentifierType)getTypeLoader().parse(r, CRLIdentifierType.type, options);
        }
        
        public static CRLIdentifierType parse(final XMLStreamReader sr) throws XmlException {
            return (CRLIdentifierType)getTypeLoader().parse(sr, CRLIdentifierType.type, null);
        }
        
        public static CRLIdentifierType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CRLIdentifierType)getTypeLoader().parse(sr, CRLIdentifierType.type, options);
        }
        
        public static CRLIdentifierType parse(final Node node) throws XmlException {
            return (CRLIdentifierType)getTypeLoader().parse(node, CRLIdentifierType.type, null);
        }
        
        public static CRLIdentifierType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CRLIdentifierType)getTypeLoader().parse(node, CRLIdentifierType.type, options);
        }
        
        private Factory() {
        }
    }
}
