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

public interface CTTextBlipBullet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextblipbullet853btype");
    
    CTBlip getBlip();
    
    void setBlip(final CTBlip p0);
    
    CTBlip addNewBlip();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextBlipBullet newInstance() {
            return (CTTextBlipBullet)getTypeLoader().newInstance(CTTextBlipBullet.type, null);
        }
        
        public static CTTextBlipBullet newInstance(final XmlOptions options) {
            return (CTTextBlipBullet)getTypeLoader().newInstance(CTTextBlipBullet.type, options);
        }
        
        public static CTTextBlipBullet parse(final String xmlAsString) throws XmlException {
            return (CTTextBlipBullet)getTypeLoader().parse(xmlAsString, CTTextBlipBullet.type, null);
        }
        
        public static CTTextBlipBullet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextBlipBullet)getTypeLoader().parse(xmlAsString, CTTextBlipBullet.type, options);
        }
        
        public static CTTextBlipBullet parse(final File file) throws XmlException, IOException {
            return (CTTextBlipBullet)getTypeLoader().parse(file, CTTextBlipBullet.type, null);
        }
        
        public static CTTextBlipBullet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBlipBullet)getTypeLoader().parse(file, CTTextBlipBullet.type, options);
        }
        
        public static CTTextBlipBullet parse(final URL u) throws XmlException, IOException {
            return (CTTextBlipBullet)getTypeLoader().parse(u, CTTextBlipBullet.type, null);
        }
        
        public static CTTextBlipBullet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBlipBullet)getTypeLoader().parse(u, CTTextBlipBullet.type, options);
        }
        
        public static CTTextBlipBullet parse(final InputStream is) throws XmlException, IOException {
            return (CTTextBlipBullet)getTypeLoader().parse(is, CTTextBlipBullet.type, null);
        }
        
        public static CTTextBlipBullet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBlipBullet)getTypeLoader().parse(is, CTTextBlipBullet.type, options);
        }
        
        public static CTTextBlipBullet parse(final Reader r) throws XmlException, IOException {
            return (CTTextBlipBullet)getTypeLoader().parse(r, CTTextBlipBullet.type, null);
        }
        
        public static CTTextBlipBullet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBlipBullet)getTypeLoader().parse(r, CTTextBlipBullet.type, options);
        }
        
        public static CTTextBlipBullet parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextBlipBullet)getTypeLoader().parse(sr, CTTextBlipBullet.type, null);
        }
        
        public static CTTextBlipBullet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextBlipBullet)getTypeLoader().parse(sr, CTTextBlipBullet.type, options);
        }
        
        public static CTTextBlipBullet parse(final Node node) throws XmlException {
            return (CTTextBlipBullet)getTypeLoader().parse(node, CTTextBlipBullet.type, null);
        }
        
        public static CTTextBlipBullet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextBlipBullet)getTypeLoader().parse(node, CTTextBlipBullet.type, options);
        }
        
        private Factory() {
        }
    }
}
