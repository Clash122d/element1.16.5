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
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface OCSPIdentifierType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ocspidentifiertype3968type");
    
    ResponderIDType getResponderID();
    
    void setResponderID(final ResponderIDType p0);
    
    ResponderIDType addNewResponderID();
    
    Calendar getProducedAt();
    
    XmlDateTime xgetProducedAt();
    
    void setProducedAt(final Calendar p0);
    
    void xsetProducedAt(final XmlDateTime p0);
    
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
        
        public static OCSPIdentifierType newInstance() {
            return (OCSPIdentifierType)getTypeLoader().newInstance(OCSPIdentifierType.type, null);
        }
        
        public static OCSPIdentifierType newInstance(final XmlOptions options) {
            return (OCSPIdentifierType)getTypeLoader().newInstance(OCSPIdentifierType.type, options);
        }
        
        public static OCSPIdentifierType parse(final String xmlAsString) throws XmlException {
            return (OCSPIdentifierType)getTypeLoader().parse(xmlAsString, OCSPIdentifierType.type, null);
        }
        
        public static OCSPIdentifierType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (OCSPIdentifierType)getTypeLoader().parse(xmlAsString, OCSPIdentifierType.type, options);
        }
        
        public static OCSPIdentifierType parse(final File file) throws XmlException, IOException {
            return (OCSPIdentifierType)getTypeLoader().parse(file, OCSPIdentifierType.type, null);
        }
        
        public static OCSPIdentifierType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (OCSPIdentifierType)getTypeLoader().parse(file, OCSPIdentifierType.type, options);
        }
        
        public static OCSPIdentifierType parse(final URL u) throws XmlException, IOException {
            return (OCSPIdentifierType)getTypeLoader().parse(u, OCSPIdentifierType.type, null);
        }
        
        public static OCSPIdentifierType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (OCSPIdentifierType)getTypeLoader().parse(u, OCSPIdentifierType.type, options);
        }
        
        public static OCSPIdentifierType parse(final InputStream is) throws XmlException, IOException {
            return (OCSPIdentifierType)getTypeLoader().parse(is, OCSPIdentifierType.type, null);
        }
        
        public static OCSPIdentifierType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (OCSPIdentifierType)getTypeLoader().parse(is, OCSPIdentifierType.type, options);
        }
        
        public static OCSPIdentifierType parse(final Reader r) throws XmlException, IOException {
            return (OCSPIdentifierType)getTypeLoader().parse(r, OCSPIdentifierType.type, null);
        }
        
        public static OCSPIdentifierType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (OCSPIdentifierType)getTypeLoader().parse(r, OCSPIdentifierType.type, options);
        }
        
        public static OCSPIdentifierType parse(final XMLStreamReader sr) throws XmlException {
            return (OCSPIdentifierType)getTypeLoader().parse(sr, OCSPIdentifierType.type, null);
        }
        
        public static OCSPIdentifierType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (OCSPIdentifierType)getTypeLoader().parse(sr, OCSPIdentifierType.type, options);
        }
        
        public static OCSPIdentifierType parse(final Node node) throws XmlException {
            return (OCSPIdentifierType)getTypeLoader().parse(node, OCSPIdentifierType.type, null);
        }
        
        public static OCSPIdentifierType parse(final Node node, final XmlOptions options) throws XmlException {
            return (OCSPIdentifierType)getTypeLoader().parse(node, OCSPIdentifierType.type, options);
        }
        
        private Factory() {
        }
    }
}
