// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTExtension extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctextensionedf0type");
    
    String getUri();
    
    XmlToken xgetUri();
    
    void setUri(final String p0);
    
    void xsetUri(final XmlToken p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExtension newInstance() {
            return (CTExtension)getTypeLoader().newInstance(CTExtension.type, null);
        }
        
        public static CTExtension newInstance(final XmlOptions options) {
            return (CTExtension)getTypeLoader().newInstance(CTExtension.type, options);
        }
        
        public static CTExtension parse(final String xmlAsString) throws XmlException {
            return (CTExtension)getTypeLoader().parse(xmlAsString, CTExtension.type, null);
        }
        
        public static CTExtension parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExtension)getTypeLoader().parse(xmlAsString, CTExtension.type, options);
        }
        
        public static CTExtension parse(final File file) throws XmlException, IOException {
            return (CTExtension)getTypeLoader().parse(file, CTExtension.type, null);
        }
        
        public static CTExtension parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExtension)getTypeLoader().parse(file, CTExtension.type, options);
        }
        
        public static CTExtension parse(final URL u) throws XmlException, IOException {
            return (CTExtension)getTypeLoader().parse(u, CTExtension.type, null);
        }
        
        public static CTExtension parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExtension)getTypeLoader().parse(u, CTExtension.type, options);
        }
        
        public static CTExtension parse(final InputStream is) throws XmlException, IOException {
            return (CTExtension)getTypeLoader().parse(is, CTExtension.type, null);
        }
        
        public static CTExtension parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExtension)getTypeLoader().parse(is, CTExtension.type, options);
        }
        
        public static CTExtension parse(final Reader r) throws XmlException, IOException {
            return (CTExtension)getTypeLoader().parse(r, CTExtension.type, null);
        }
        
        public static CTExtension parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExtension)getTypeLoader().parse(r, CTExtension.type, options);
        }
        
        public static CTExtension parse(final XMLStreamReader sr) throws XmlException {
            return (CTExtension)getTypeLoader().parse(sr, CTExtension.type, null);
        }
        
        public static CTExtension parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExtension)getTypeLoader().parse(sr, CTExtension.type, options);
        }
        
        public static CTExtension parse(final Node node) throws XmlException {
            return (CTExtension)getTypeLoader().parse(node, CTExtension.type, null);
        }
        
        public static CTExtension parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExtension)getTypeLoader().parse(node, CTExtension.type, options);
        }
        
        private Factory() {
        }
    }
}
