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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTextCharBullet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextcharbullet3c20type");
    
    String getChar();
    
    XmlString xgetChar();
    
    void setChar(final String p0);
    
    void xsetChar(final XmlString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextCharBullet newInstance() {
            return (CTTextCharBullet)getTypeLoader().newInstance(CTTextCharBullet.type, null);
        }
        
        public static CTTextCharBullet newInstance(final XmlOptions options) {
            return (CTTextCharBullet)getTypeLoader().newInstance(CTTextCharBullet.type, options);
        }
        
        public static CTTextCharBullet parse(final String xmlAsString) throws XmlException {
            return (CTTextCharBullet)getTypeLoader().parse(xmlAsString, CTTextCharBullet.type, null);
        }
        
        public static CTTextCharBullet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextCharBullet)getTypeLoader().parse(xmlAsString, CTTextCharBullet.type, options);
        }
        
        public static CTTextCharBullet parse(final File file) throws XmlException, IOException {
            return (CTTextCharBullet)getTypeLoader().parse(file, CTTextCharBullet.type, null);
        }
        
        public static CTTextCharBullet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextCharBullet)getTypeLoader().parse(file, CTTextCharBullet.type, options);
        }
        
        public static CTTextCharBullet parse(final URL u) throws XmlException, IOException {
            return (CTTextCharBullet)getTypeLoader().parse(u, CTTextCharBullet.type, null);
        }
        
        public static CTTextCharBullet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextCharBullet)getTypeLoader().parse(u, CTTextCharBullet.type, options);
        }
        
        public static CTTextCharBullet parse(final InputStream is) throws XmlException, IOException {
            return (CTTextCharBullet)getTypeLoader().parse(is, CTTextCharBullet.type, null);
        }
        
        public static CTTextCharBullet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextCharBullet)getTypeLoader().parse(is, CTTextCharBullet.type, options);
        }
        
        public static CTTextCharBullet parse(final Reader r) throws XmlException, IOException {
            return (CTTextCharBullet)getTypeLoader().parse(r, CTTextCharBullet.type, null);
        }
        
        public static CTTextCharBullet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextCharBullet)getTypeLoader().parse(r, CTTextCharBullet.type, options);
        }
        
        public static CTTextCharBullet parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextCharBullet)getTypeLoader().parse(sr, CTTextCharBullet.type, null);
        }
        
        public static CTTextCharBullet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextCharBullet)getTypeLoader().parse(sr, CTTextCharBullet.type, options);
        }
        
        public static CTTextCharBullet parse(final Node node) throws XmlException {
            return (CTTextCharBullet)getTypeLoader().parse(node, CTTextCharBullet.type, null);
        }
        
        public static CTTextCharBullet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextCharBullet)getTypeLoader().parse(node, CTTextCharBullet.type, options);
        }
        
        private Factory() {
        }
    }
}
