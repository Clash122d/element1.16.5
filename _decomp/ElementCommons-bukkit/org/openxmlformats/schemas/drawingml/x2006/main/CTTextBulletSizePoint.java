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

public interface CTTextBulletSizePoint extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextbulletsizepointe4f1type");
    
    int getVal();
    
    STTextFontSize xgetVal();
    
    void setVal(final int p0);
    
    void xsetVal(final STTextFontSize p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextBulletSizePoint newInstance() {
            return (CTTextBulletSizePoint)getTypeLoader().newInstance(CTTextBulletSizePoint.type, null);
        }
        
        public static CTTextBulletSizePoint newInstance(final XmlOptions options) {
            return (CTTextBulletSizePoint)getTypeLoader().newInstance(CTTextBulletSizePoint.type, options);
        }
        
        public static CTTextBulletSizePoint parse(final String xmlAsString) throws XmlException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(xmlAsString, CTTextBulletSizePoint.type, null);
        }
        
        public static CTTextBulletSizePoint parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(xmlAsString, CTTextBulletSizePoint.type, options);
        }
        
        public static CTTextBulletSizePoint parse(final File file) throws XmlException, IOException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(file, CTTextBulletSizePoint.type, null);
        }
        
        public static CTTextBulletSizePoint parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(file, CTTextBulletSizePoint.type, options);
        }
        
        public static CTTextBulletSizePoint parse(final URL u) throws XmlException, IOException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(u, CTTextBulletSizePoint.type, null);
        }
        
        public static CTTextBulletSizePoint parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(u, CTTextBulletSizePoint.type, options);
        }
        
        public static CTTextBulletSizePoint parse(final InputStream is) throws XmlException, IOException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(is, CTTextBulletSizePoint.type, null);
        }
        
        public static CTTextBulletSizePoint parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(is, CTTextBulletSizePoint.type, options);
        }
        
        public static CTTextBulletSizePoint parse(final Reader r) throws XmlException, IOException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(r, CTTextBulletSizePoint.type, null);
        }
        
        public static CTTextBulletSizePoint parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(r, CTTextBulletSizePoint.type, options);
        }
        
        public static CTTextBulletSizePoint parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(sr, CTTextBulletSizePoint.type, null);
        }
        
        public static CTTextBulletSizePoint parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(sr, CTTextBulletSizePoint.type, options);
        }
        
        public static CTTextBulletSizePoint parse(final Node node) throws XmlException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(node, CTTextBulletSizePoint.type, null);
        }
        
        public static CTTextBulletSizePoint parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextBulletSizePoint)getTypeLoader().parse(node, CTTextBulletSizePoint.type, options);
        }
        
        private Factory() {
        }
    }
}
