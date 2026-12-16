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

public interface CTConnectionSite extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctconnectionsite6660type");
    
    CTAdjPoint2D getPos();
    
    void setPos(final CTAdjPoint2D p0);
    
    CTAdjPoint2D addNewPos();
    
    Object getAng();
    
    STAdjAngle xgetAng();
    
    void setAng(final Object p0);
    
    void xsetAng(final STAdjAngle p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTConnectionSite newInstance() {
            return (CTConnectionSite)getTypeLoader().newInstance(CTConnectionSite.type, null);
        }
        
        public static CTConnectionSite newInstance(final XmlOptions options) {
            return (CTConnectionSite)getTypeLoader().newInstance(CTConnectionSite.type, options);
        }
        
        public static CTConnectionSite parse(final String xmlAsString) throws XmlException {
            return (CTConnectionSite)getTypeLoader().parse(xmlAsString, CTConnectionSite.type, null);
        }
        
        public static CTConnectionSite parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTConnectionSite)getTypeLoader().parse(xmlAsString, CTConnectionSite.type, options);
        }
        
        public static CTConnectionSite parse(final File file) throws XmlException, IOException {
            return (CTConnectionSite)getTypeLoader().parse(file, CTConnectionSite.type, null);
        }
        
        public static CTConnectionSite parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectionSite)getTypeLoader().parse(file, CTConnectionSite.type, options);
        }
        
        public static CTConnectionSite parse(final URL u) throws XmlException, IOException {
            return (CTConnectionSite)getTypeLoader().parse(u, CTConnectionSite.type, null);
        }
        
        public static CTConnectionSite parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectionSite)getTypeLoader().parse(u, CTConnectionSite.type, options);
        }
        
        public static CTConnectionSite parse(final InputStream is) throws XmlException, IOException {
            return (CTConnectionSite)getTypeLoader().parse(is, CTConnectionSite.type, null);
        }
        
        public static CTConnectionSite parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectionSite)getTypeLoader().parse(is, CTConnectionSite.type, options);
        }
        
        public static CTConnectionSite parse(final Reader r) throws XmlException, IOException {
            return (CTConnectionSite)getTypeLoader().parse(r, CTConnectionSite.type, null);
        }
        
        public static CTConnectionSite parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTConnectionSite)getTypeLoader().parse(r, CTConnectionSite.type, options);
        }
        
        public static CTConnectionSite parse(final XMLStreamReader sr) throws XmlException {
            return (CTConnectionSite)getTypeLoader().parse(sr, CTConnectionSite.type, null);
        }
        
        public static CTConnectionSite parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTConnectionSite)getTypeLoader().parse(sr, CTConnectionSite.type, options);
        }
        
        public static CTConnectionSite parse(final Node node) throws XmlException {
            return (CTConnectionSite)getTypeLoader().parse(node, CTConnectionSite.type, null);
        }
        
        public static CTConnectionSite parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTConnectionSite)getTypeLoader().parse(node, CTConnectionSite.type, options);
        }
        
        private Factory() {
        }
    }
}
