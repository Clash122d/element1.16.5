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

public interface CTTextBulletTypefaceFollowText extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextbullettypefacefollowtextd07ftype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextBulletTypefaceFollowText newInstance() {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().newInstance(CTTextBulletTypefaceFollowText.type, null);
        }
        
        public static CTTextBulletTypefaceFollowText newInstance(final XmlOptions options) {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().newInstance(CTTextBulletTypefaceFollowText.type, options);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final String xmlAsString) throws XmlException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(xmlAsString, CTTextBulletTypefaceFollowText.type, null);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(xmlAsString, CTTextBulletTypefaceFollowText.type, options);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final File file) throws XmlException, IOException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(file, CTTextBulletTypefaceFollowText.type, null);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(file, CTTextBulletTypefaceFollowText.type, options);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final URL u) throws XmlException, IOException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(u, CTTextBulletTypefaceFollowText.type, null);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(u, CTTextBulletTypefaceFollowText.type, options);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final InputStream is) throws XmlException, IOException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(is, CTTextBulletTypefaceFollowText.type, null);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(is, CTTextBulletTypefaceFollowText.type, options);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final Reader r) throws XmlException, IOException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(r, CTTextBulletTypefaceFollowText.type, null);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(r, CTTextBulletTypefaceFollowText.type, options);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(sr, CTTextBulletTypefaceFollowText.type, null);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(sr, CTTextBulletTypefaceFollowText.type, options);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final Node node) throws XmlException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(node, CTTextBulletTypefaceFollowText.type, null);
        }
        
        public static CTTextBulletTypefaceFollowText parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextBulletTypefaceFollowText)getTypeLoader().parse(node, CTTextBulletTypefaceFollowText.type, options);
        }
        
        private Factory() {
        }
    }
}
