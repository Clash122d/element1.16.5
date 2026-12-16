// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties;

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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDigSigBlob extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdigsigblob73c9type");
    
    byte[] getBlob();
    
    XmlBase64Binary xgetBlob();
    
    void setBlob(final byte[] p0);
    
    void xsetBlob(final XmlBase64Binary p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDigSigBlob newInstance() {
            return (CTDigSigBlob)getTypeLoader().newInstance(CTDigSigBlob.type, null);
        }
        
        public static CTDigSigBlob newInstance(final XmlOptions options) {
            return (CTDigSigBlob)getTypeLoader().newInstance(CTDigSigBlob.type, options);
        }
        
        public static CTDigSigBlob parse(final String xmlAsString) throws XmlException {
            return (CTDigSigBlob)getTypeLoader().parse(xmlAsString, CTDigSigBlob.type, null);
        }
        
        public static CTDigSigBlob parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDigSigBlob)getTypeLoader().parse(xmlAsString, CTDigSigBlob.type, options);
        }
        
        public static CTDigSigBlob parse(final File file) throws XmlException, IOException {
            return (CTDigSigBlob)getTypeLoader().parse(file, CTDigSigBlob.type, null);
        }
        
        public static CTDigSigBlob parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDigSigBlob)getTypeLoader().parse(file, CTDigSigBlob.type, options);
        }
        
        public static CTDigSigBlob parse(final URL u) throws XmlException, IOException {
            return (CTDigSigBlob)getTypeLoader().parse(u, CTDigSigBlob.type, null);
        }
        
        public static CTDigSigBlob parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDigSigBlob)getTypeLoader().parse(u, CTDigSigBlob.type, options);
        }
        
        public static CTDigSigBlob parse(final InputStream is) throws XmlException, IOException {
            return (CTDigSigBlob)getTypeLoader().parse(is, CTDigSigBlob.type, null);
        }
        
        public static CTDigSigBlob parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDigSigBlob)getTypeLoader().parse(is, CTDigSigBlob.type, options);
        }
        
        public static CTDigSigBlob parse(final Reader r) throws XmlException, IOException {
            return (CTDigSigBlob)getTypeLoader().parse(r, CTDigSigBlob.type, null);
        }
        
        public static CTDigSigBlob parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDigSigBlob)getTypeLoader().parse(r, CTDigSigBlob.type, options);
        }
        
        public static CTDigSigBlob parse(final XMLStreamReader sr) throws XmlException {
            return (CTDigSigBlob)getTypeLoader().parse(sr, CTDigSigBlob.type, null);
        }
        
        public static CTDigSigBlob parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDigSigBlob)getTypeLoader().parse(sr, CTDigSigBlob.type, options);
        }
        
        public static CTDigSigBlob parse(final Node node) throws XmlException {
            return (CTDigSigBlob)getTypeLoader().parse(node, CTDigSigBlob.type, null);
        }
        
        public static CTDigSigBlob parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDigSigBlob)getTypeLoader().parse(node, CTDigSigBlob.type, options);
        }
        
        private Factory() {
        }
    }
}
