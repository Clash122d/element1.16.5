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

public interface CTTextBulletSizePercent extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextbulletsizepercent9b26type");
    
    String getVal();
    
    STTextBulletSizePercent xgetVal();
    
    void setVal(final String p0);
    
    void xsetVal(final STTextBulletSizePercent p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextBulletSizePercent newInstance() {
            return (CTTextBulletSizePercent)getTypeLoader().newInstance(CTTextBulletSizePercent.type, null);
        }
        
        public static CTTextBulletSizePercent newInstance(final XmlOptions options) {
            return (CTTextBulletSizePercent)getTypeLoader().newInstance(CTTextBulletSizePercent.type, options);
        }
        
        public static CTTextBulletSizePercent parse(final String xmlAsString) throws XmlException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(xmlAsString, CTTextBulletSizePercent.type, null);
        }
        
        public static CTTextBulletSizePercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(xmlAsString, CTTextBulletSizePercent.type, options);
        }
        
        public static CTTextBulletSizePercent parse(final File file) throws XmlException, IOException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(file, CTTextBulletSizePercent.type, null);
        }
        
        public static CTTextBulletSizePercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(file, CTTextBulletSizePercent.type, options);
        }
        
        public static CTTextBulletSizePercent parse(final URL u) throws XmlException, IOException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(u, CTTextBulletSizePercent.type, null);
        }
        
        public static CTTextBulletSizePercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(u, CTTextBulletSizePercent.type, options);
        }
        
        public static CTTextBulletSizePercent parse(final InputStream is) throws XmlException, IOException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(is, CTTextBulletSizePercent.type, null);
        }
        
        public static CTTextBulletSizePercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(is, CTTextBulletSizePercent.type, options);
        }
        
        public static CTTextBulletSizePercent parse(final Reader r) throws XmlException, IOException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(r, CTTextBulletSizePercent.type, null);
        }
        
        public static CTTextBulletSizePercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(r, CTTextBulletSizePercent.type, options);
        }
        
        public static CTTextBulletSizePercent parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(sr, CTTextBulletSizePercent.type, null);
        }
        
        public static CTTextBulletSizePercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(sr, CTTextBulletSizePercent.type, options);
        }
        
        public static CTTextBulletSizePercent parse(final Node node) throws XmlException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(node, CTTextBulletSizePercent.type, null);
        }
        
        public static CTTextBulletSizePercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextBulletSizePercent)getTypeLoader().parse(node, CTTextBulletSizePercent.type, options);
        }
        
        private Factory() {
        }
    }
}
