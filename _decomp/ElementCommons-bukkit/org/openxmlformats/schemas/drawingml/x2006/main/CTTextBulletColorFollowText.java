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

public interface CTTextBulletColorFollowText extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextbulletcolorfollowtext2ca3type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextBulletColorFollowText newInstance() {
            return (CTTextBulletColorFollowText)getTypeLoader().newInstance(CTTextBulletColorFollowText.type, null);
        }
        
        public static CTTextBulletColorFollowText newInstance(final XmlOptions options) {
            return (CTTextBulletColorFollowText)getTypeLoader().newInstance(CTTextBulletColorFollowText.type, options);
        }
        
        public static CTTextBulletColorFollowText parse(final String xmlAsString) throws XmlException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(xmlAsString, CTTextBulletColorFollowText.type, null);
        }
        
        public static CTTextBulletColorFollowText parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(xmlAsString, CTTextBulletColorFollowText.type, options);
        }
        
        public static CTTextBulletColorFollowText parse(final File file) throws XmlException, IOException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(file, CTTextBulletColorFollowText.type, null);
        }
        
        public static CTTextBulletColorFollowText parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(file, CTTextBulletColorFollowText.type, options);
        }
        
        public static CTTextBulletColorFollowText parse(final URL u) throws XmlException, IOException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(u, CTTextBulletColorFollowText.type, null);
        }
        
        public static CTTextBulletColorFollowText parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(u, CTTextBulletColorFollowText.type, options);
        }
        
        public static CTTextBulletColorFollowText parse(final InputStream is) throws XmlException, IOException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(is, CTTextBulletColorFollowText.type, null);
        }
        
        public static CTTextBulletColorFollowText parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(is, CTTextBulletColorFollowText.type, options);
        }
        
        public static CTTextBulletColorFollowText parse(final Reader r) throws XmlException, IOException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(r, CTTextBulletColorFollowText.type, null);
        }
        
        public static CTTextBulletColorFollowText parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(r, CTTextBulletColorFollowText.type, options);
        }
        
        public static CTTextBulletColorFollowText parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(sr, CTTextBulletColorFollowText.type, null);
        }
        
        public static CTTextBulletColorFollowText parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(sr, CTTextBulletColorFollowText.type, options);
        }
        
        public static CTTextBulletColorFollowText parse(final Node node) throws XmlException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(node, CTTextBulletColorFollowText.type, null);
        }
        
        public static CTTextBulletColorFollowText parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextBulletColorFollowText)getTypeLoader().parse(node, CTTextBulletColorFollowText.type, options);
        }
        
        private Factory() {
        }
    }
}
