// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface CTOfficeArtExtension extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctofficeartextension8e53type");
    
    String getUri();
    
    XmlToken xgetUri();
    
    void setUri(final String p0);
    
    void xsetUri(final XmlToken p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOfficeArtExtension newInstance() {
            return (CTOfficeArtExtension)getTypeLoader().newInstance(CTOfficeArtExtension.type, null);
        }
        
        public static CTOfficeArtExtension newInstance(final XmlOptions options) {
            return (CTOfficeArtExtension)getTypeLoader().newInstance(CTOfficeArtExtension.type, options);
        }
        
        public static CTOfficeArtExtension parse(final String xmlAsString) throws XmlException {
            return (CTOfficeArtExtension)getTypeLoader().parse(xmlAsString, CTOfficeArtExtension.type, null);
        }
        
        public static CTOfficeArtExtension parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOfficeArtExtension)getTypeLoader().parse(xmlAsString, CTOfficeArtExtension.type, options);
        }
        
        public static CTOfficeArtExtension parse(final File file) throws XmlException, IOException {
            return (CTOfficeArtExtension)getTypeLoader().parse(file, CTOfficeArtExtension.type, null);
        }
        
        public static CTOfficeArtExtension parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeArtExtension)getTypeLoader().parse(file, CTOfficeArtExtension.type, options);
        }
        
        public static CTOfficeArtExtension parse(final URL u) throws XmlException, IOException {
            return (CTOfficeArtExtension)getTypeLoader().parse(u, CTOfficeArtExtension.type, null);
        }
        
        public static CTOfficeArtExtension parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeArtExtension)getTypeLoader().parse(u, CTOfficeArtExtension.type, options);
        }
        
        public static CTOfficeArtExtension parse(final InputStream is) throws XmlException, IOException {
            return (CTOfficeArtExtension)getTypeLoader().parse(is, CTOfficeArtExtension.type, null);
        }
        
        public static CTOfficeArtExtension parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeArtExtension)getTypeLoader().parse(is, CTOfficeArtExtension.type, options);
        }
        
        public static CTOfficeArtExtension parse(final Reader r) throws XmlException, IOException {
            return (CTOfficeArtExtension)getTypeLoader().parse(r, CTOfficeArtExtension.type, null);
        }
        
        public static CTOfficeArtExtension parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeArtExtension)getTypeLoader().parse(r, CTOfficeArtExtension.type, options);
        }
        
        public static CTOfficeArtExtension parse(final XMLStreamReader sr) throws XmlException {
            return (CTOfficeArtExtension)getTypeLoader().parse(sr, CTOfficeArtExtension.type, null);
        }
        
        public static CTOfficeArtExtension parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOfficeArtExtension)getTypeLoader().parse(sr, CTOfficeArtExtension.type, options);
        }
        
        public static CTOfficeArtExtension parse(final Node node) throws XmlException {
            return (CTOfficeArtExtension)getTypeLoader().parse(node, CTOfficeArtExtension.type, null);
        }
        
        public static CTOfficeArtExtension parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOfficeArtExtension)getTypeLoader().parse(node, CTOfficeArtExtension.type, options);
        }
        
        private Factory() {
        }
    }
}
