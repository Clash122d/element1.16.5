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

public interface CTLineJoinMiterProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlinejoinmiterproperties02abtype");
    
    Object getLim();
    
    STPositivePercentage xgetLim();
    
    boolean isSetLim();
    
    void setLim(final Object p0);
    
    void xsetLim(final STPositivePercentage p0);
    
    void unsetLim();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLineJoinMiterProperties newInstance() {
            return (CTLineJoinMiterProperties)getTypeLoader().newInstance(CTLineJoinMiterProperties.type, null);
        }
        
        public static CTLineJoinMiterProperties newInstance(final XmlOptions options) {
            return (CTLineJoinMiterProperties)getTypeLoader().newInstance(CTLineJoinMiterProperties.type, options);
        }
        
        public static CTLineJoinMiterProperties parse(final String xmlAsString) throws XmlException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(xmlAsString, CTLineJoinMiterProperties.type, null);
        }
        
        public static CTLineJoinMiterProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(xmlAsString, CTLineJoinMiterProperties.type, options);
        }
        
        public static CTLineJoinMiterProperties parse(final File file) throws XmlException, IOException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(file, CTLineJoinMiterProperties.type, null);
        }
        
        public static CTLineJoinMiterProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(file, CTLineJoinMiterProperties.type, options);
        }
        
        public static CTLineJoinMiterProperties parse(final URL u) throws XmlException, IOException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(u, CTLineJoinMiterProperties.type, null);
        }
        
        public static CTLineJoinMiterProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(u, CTLineJoinMiterProperties.type, options);
        }
        
        public static CTLineJoinMiterProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(is, CTLineJoinMiterProperties.type, null);
        }
        
        public static CTLineJoinMiterProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(is, CTLineJoinMiterProperties.type, options);
        }
        
        public static CTLineJoinMiterProperties parse(final Reader r) throws XmlException, IOException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(r, CTLineJoinMiterProperties.type, null);
        }
        
        public static CTLineJoinMiterProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(r, CTLineJoinMiterProperties.type, options);
        }
        
        public static CTLineJoinMiterProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(sr, CTLineJoinMiterProperties.type, null);
        }
        
        public static CTLineJoinMiterProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(sr, CTLineJoinMiterProperties.type, options);
        }
        
        public static CTLineJoinMiterProperties parse(final Node node) throws XmlException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(node, CTLineJoinMiterProperties.type, null);
        }
        
        public static CTLineJoinMiterProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLineJoinMiterProperties)getTypeLoader().parse(node, CTLineJoinMiterProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
