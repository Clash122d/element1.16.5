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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTextNoBullet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextnobulleta08btype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextNoBullet newInstance() {
            return (CTTextNoBullet)getTypeLoader().newInstance(CTTextNoBullet.type, null);
        }
        
        public static CTTextNoBullet newInstance(final XmlOptions options) {
            return (CTTextNoBullet)getTypeLoader().newInstance(CTTextNoBullet.type, options);
        }
        
        public static CTTextNoBullet parse(final String xmlAsString) throws XmlException {
            return (CTTextNoBullet)getTypeLoader().parse(xmlAsString, CTTextNoBullet.type, null);
        }
        
        public static CTTextNoBullet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextNoBullet)getTypeLoader().parse(xmlAsString, CTTextNoBullet.type, options);
        }
        
        public static CTTextNoBullet parse(final File file) throws XmlException, IOException {
            return (CTTextNoBullet)getTypeLoader().parse(file, CTTextNoBullet.type, null);
        }
        
        public static CTTextNoBullet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNoBullet)getTypeLoader().parse(file, CTTextNoBullet.type, options);
        }
        
        public static CTTextNoBullet parse(final URL u) throws XmlException, IOException {
            return (CTTextNoBullet)getTypeLoader().parse(u, CTTextNoBullet.type, null);
        }
        
        public static CTTextNoBullet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNoBullet)getTypeLoader().parse(u, CTTextNoBullet.type, options);
        }
        
        public static CTTextNoBullet parse(final InputStream is) throws XmlException, IOException {
            return (CTTextNoBullet)getTypeLoader().parse(is, CTTextNoBullet.type, null);
        }
        
        public static CTTextNoBullet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNoBullet)getTypeLoader().parse(is, CTTextNoBullet.type, options);
        }
        
        public static CTTextNoBullet parse(final Reader r) throws XmlException, IOException {
            return (CTTextNoBullet)getTypeLoader().parse(r, CTTextNoBullet.type, null);
        }
        
        public static CTTextNoBullet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNoBullet)getTypeLoader().parse(r, CTTextNoBullet.type, options);
        }
        
        public static CTTextNoBullet parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextNoBullet)getTypeLoader().parse(sr, CTTextNoBullet.type, null);
        }
        
        public static CTTextNoBullet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextNoBullet)getTypeLoader().parse(sr, CTTextNoBullet.type, options);
        }
        
        public static CTTextNoBullet parse(final Node node) throws XmlException {
            return (CTTextNoBullet)getTypeLoader().parse(node, CTTextNoBullet.type, null);
        }
        
        public static CTTextNoBullet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextNoBullet)getTypeLoader().parse(node, CTTextNoBullet.type, options);
        }
        
        private Factory() {
        }
    }
}
