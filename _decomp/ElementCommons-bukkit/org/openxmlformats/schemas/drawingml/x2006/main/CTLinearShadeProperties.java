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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLinearShadeProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlinearshadeproperties7f0ctype");
    
    int getAng();
    
    STPositiveFixedAngle xgetAng();
    
    boolean isSetAng();
    
    void setAng(final int p0);
    
    void xsetAng(final STPositiveFixedAngle p0);
    
    void unsetAng();
    
    boolean getScaled();
    
    XmlBoolean xgetScaled();
    
    boolean isSetScaled();
    
    void setScaled(final boolean p0);
    
    void xsetScaled(final XmlBoolean p0);
    
    void unsetScaled();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLinearShadeProperties newInstance() {
            return (CTLinearShadeProperties)getTypeLoader().newInstance(CTLinearShadeProperties.type, null);
        }
        
        public static CTLinearShadeProperties newInstance(final XmlOptions options) {
            return (CTLinearShadeProperties)getTypeLoader().newInstance(CTLinearShadeProperties.type, options);
        }
        
        public static CTLinearShadeProperties parse(final String xmlAsString) throws XmlException {
            return (CTLinearShadeProperties)getTypeLoader().parse(xmlAsString, CTLinearShadeProperties.type, null);
        }
        
        public static CTLinearShadeProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLinearShadeProperties)getTypeLoader().parse(xmlAsString, CTLinearShadeProperties.type, options);
        }
        
        public static CTLinearShadeProperties parse(final File file) throws XmlException, IOException {
            return (CTLinearShadeProperties)getTypeLoader().parse(file, CTLinearShadeProperties.type, null);
        }
        
        public static CTLinearShadeProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLinearShadeProperties)getTypeLoader().parse(file, CTLinearShadeProperties.type, options);
        }
        
        public static CTLinearShadeProperties parse(final URL u) throws XmlException, IOException {
            return (CTLinearShadeProperties)getTypeLoader().parse(u, CTLinearShadeProperties.type, null);
        }
        
        public static CTLinearShadeProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLinearShadeProperties)getTypeLoader().parse(u, CTLinearShadeProperties.type, options);
        }
        
        public static CTLinearShadeProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTLinearShadeProperties)getTypeLoader().parse(is, CTLinearShadeProperties.type, null);
        }
        
        public static CTLinearShadeProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLinearShadeProperties)getTypeLoader().parse(is, CTLinearShadeProperties.type, options);
        }
        
        public static CTLinearShadeProperties parse(final Reader r) throws XmlException, IOException {
            return (CTLinearShadeProperties)getTypeLoader().parse(r, CTLinearShadeProperties.type, null);
        }
        
        public static CTLinearShadeProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLinearShadeProperties)getTypeLoader().parse(r, CTLinearShadeProperties.type, options);
        }
        
        public static CTLinearShadeProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTLinearShadeProperties)getTypeLoader().parse(sr, CTLinearShadeProperties.type, null);
        }
        
        public static CTLinearShadeProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLinearShadeProperties)getTypeLoader().parse(sr, CTLinearShadeProperties.type, options);
        }
        
        public static CTLinearShadeProperties parse(final Node node) throws XmlException {
            return (CTLinearShadeProperties)getTypeLoader().parse(node, CTLinearShadeProperties.type, null);
        }
        
        public static CTLinearShadeProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLinearShadeProperties)getTypeLoader().parse(node, CTLinearShadeProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
