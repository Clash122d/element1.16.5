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
import org.apache.xmlbeans.XmlBase64Binary;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ResponderIDType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("responderidtype55b9type");
    
    String getByName();
    
    XmlString xgetByName();
    
    boolean isSetByName();
    
    void setByName(final String p0);
    
    void xsetByName(final XmlString p0);
    
    void unsetByName();
    
    byte[] getByKey();
    
    XmlBase64Binary xgetByKey();
    
    boolean isSetByKey();
    
    void setByKey(final byte[] p0);
    
    void xsetByKey(final XmlBase64Binary p0);
    
    void unsetByKey();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ResponderIDType newInstance() {
            return (ResponderIDType)getTypeLoader().newInstance(ResponderIDType.type, null);
        }
        
        public static ResponderIDType newInstance(final XmlOptions options) {
            return (ResponderIDType)getTypeLoader().newInstance(ResponderIDType.type, options);
        }
        
        public static ResponderIDType parse(final String xmlAsString) throws XmlException {
            return (ResponderIDType)getTypeLoader().parse(xmlAsString, ResponderIDType.type, null);
        }
        
        public static ResponderIDType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ResponderIDType)getTypeLoader().parse(xmlAsString, ResponderIDType.type, options);
        }
        
        public static ResponderIDType parse(final File file) throws XmlException, IOException {
            return (ResponderIDType)getTypeLoader().parse(file, ResponderIDType.type, null);
        }
        
        public static ResponderIDType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ResponderIDType)getTypeLoader().parse(file, ResponderIDType.type, options);
        }
        
        public static ResponderIDType parse(final URL u) throws XmlException, IOException {
            return (ResponderIDType)getTypeLoader().parse(u, ResponderIDType.type, null);
        }
        
        public static ResponderIDType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ResponderIDType)getTypeLoader().parse(u, ResponderIDType.type, options);
        }
        
        public static ResponderIDType parse(final InputStream is) throws XmlException, IOException {
            return (ResponderIDType)getTypeLoader().parse(is, ResponderIDType.type, null);
        }
        
        public static ResponderIDType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ResponderIDType)getTypeLoader().parse(is, ResponderIDType.type, options);
        }
        
        public static ResponderIDType parse(final Reader r) throws XmlException, IOException {
            return (ResponderIDType)getTypeLoader().parse(r, ResponderIDType.type, null);
        }
        
        public static ResponderIDType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ResponderIDType)getTypeLoader().parse(r, ResponderIDType.type, options);
        }
        
        public static ResponderIDType parse(final XMLStreamReader sr) throws XmlException {
            return (ResponderIDType)getTypeLoader().parse(sr, ResponderIDType.type, null);
        }
        
        public static ResponderIDType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ResponderIDType)getTypeLoader().parse(sr, ResponderIDType.type, options);
        }
        
        public static ResponderIDType parse(final Node node) throws XmlException {
            return (ResponderIDType)getTypeLoader().parse(node, ResponderIDType.type, null);
        }
        
        public static ResponderIDType parse(final Node node, final XmlOptions options) throws XmlException {
            return (ResponderIDType)getTypeLoader().parse(node, ResponderIDType.type, options);
        }
        
        private Factory() {
        }
    }
}
