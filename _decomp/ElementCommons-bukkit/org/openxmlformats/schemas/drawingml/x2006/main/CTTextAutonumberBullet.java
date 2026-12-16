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

public interface CTTextAutonumberBullet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextautonumberbulletd602type");
    
    STTextAutonumberScheme.Enum getType();
    
    STTextAutonumberScheme xgetType();
    
    void setType(final STTextAutonumberScheme.Enum p0);
    
    void xsetType(final STTextAutonumberScheme p0);
    
    int getStartAt();
    
    STTextBulletStartAtNum xgetStartAt();
    
    boolean isSetStartAt();
    
    void setStartAt(final int p0);
    
    void xsetStartAt(final STTextBulletStartAtNum p0);
    
    void unsetStartAt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextAutonumberBullet newInstance() {
            return (CTTextAutonumberBullet)getTypeLoader().newInstance(CTTextAutonumberBullet.type, null);
        }
        
        public static CTTextAutonumberBullet newInstance(final XmlOptions options) {
            return (CTTextAutonumberBullet)getTypeLoader().newInstance(CTTextAutonumberBullet.type, options);
        }
        
        public static CTTextAutonumberBullet parse(final String xmlAsString) throws XmlException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(xmlAsString, CTTextAutonumberBullet.type, null);
        }
        
        public static CTTextAutonumberBullet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(xmlAsString, CTTextAutonumberBullet.type, options);
        }
        
        public static CTTextAutonumberBullet parse(final File file) throws XmlException, IOException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(file, CTTextAutonumberBullet.type, null);
        }
        
        public static CTTextAutonumberBullet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(file, CTTextAutonumberBullet.type, options);
        }
        
        public static CTTextAutonumberBullet parse(final URL u) throws XmlException, IOException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(u, CTTextAutonumberBullet.type, null);
        }
        
        public static CTTextAutonumberBullet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(u, CTTextAutonumberBullet.type, options);
        }
        
        public static CTTextAutonumberBullet parse(final InputStream is) throws XmlException, IOException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(is, CTTextAutonumberBullet.type, null);
        }
        
        public static CTTextAutonumberBullet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(is, CTTextAutonumberBullet.type, options);
        }
        
        public static CTTextAutonumberBullet parse(final Reader r) throws XmlException, IOException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(r, CTTextAutonumberBullet.type, null);
        }
        
        public static CTTextAutonumberBullet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(r, CTTextAutonumberBullet.type, options);
        }
        
        public static CTTextAutonumberBullet parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(sr, CTTextAutonumberBullet.type, null);
        }
        
        public static CTTextAutonumberBullet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(sr, CTTextAutonumberBullet.type, options);
        }
        
        public static CTTextAutonumberBullet parse(final Node node) throws XmlException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(node, CTTextAutonumberBullet.type, null);
        }
        
        public static CTTextAutonumberBullet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextAutonumberBullet)getTypeLoader().parse(node, CTTextAutonumberBullet.type, options);
        }
        
        private Factory() {
        }
    }
}
