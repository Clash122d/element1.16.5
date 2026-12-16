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

public interface CTTextBulletSizeFollowText extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextbulletsizefollowtext11e9type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextBulletSizeFollowText newInstance() {
            return (CTTextBulletSizeFollowText)getTypeLoader().newInstance(CTTextBulletSizeFollowText.type, null);
        }
        
        public static CTTextBulletSizeFollowText newInstance(final XmlOptions options) {
            return (CTTextBulletSizeFollowText)getTypeLoader().newInstance(CTTextBulletSizeFollowText.type, options);
        }
        
        public static CTTextBulletSizeFollowText parse(final String xmlAsString) throws XmlException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(xmlAsString, CTTextBulletSizeFollowText.type, null);
        }
        
        public static CTTextBulletSizeFollowText parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(xmlAsString, CTTextBulletSizeFollowText.type, options);
        }
        
        public static CTTextBulletSizeFollowText parse(final File file) throws XmlException, IOException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(file, CTTextBulletSizeFollowText.type, null);
        }
        
        public static CTTextBulletSizeFollowText parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(file, CTTextBulletSizeFollowText.type, options);
        }
        
        public static CTTextBulletSizeFollowText parse(final URL u) throws XmlException, IOException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(u, CTTextBulletSizeFollowText.type, null);
        }
        
        public static CTTextBulletSizeFollowText parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(u, CTTextBulletSizeFollowText.type, options);
        }
        
        public static CTTextBulletSizeFollowText parse(final InputStream is) throws XmlException, IOException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(is, CTTextBulletSizeFollowText.type, null);
        }
        
        public static CTTextBulletSizeFollowText parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(is, CTTextBulletSizeFollowText.type, options);
        }
        
        public static CTTextBulletSizeFollowText parse(final Reader r) throws XmlException, IOException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(r, CTTextBulletSizeFollowText.type, null);
        }
        
        public static CTTextBulletSizeFollowText parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(r, CTTextBulletSizeFollowText.type, options);
        }
        
        public static CTTextBulletSizeFollowText parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(sr, CTTextBulletSizeFollowText.type, null);
        }
        
        public static CTTextBulletSizeFollowText parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(sr, CTTextBulletSizeFollowText.type, options);
        }
        
        public static CTTextBulletSizeFollowText parse(final Node node) throws XmlException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(node, CTTextBulletSizeFollowText.type, null);
        }
        
        public static CTTextBulletSizeFollowText parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextBulletSizeFollowText)getTypeLoader().parse(node, CTTextBulletSizeFollowText.type, options);
        }
        
        private Factory() {
        }
    }
}
