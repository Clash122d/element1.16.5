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

public interface CTPositiveSize2D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpositivesize2d0147type");
    
    long getCx();
    
    STPositiveCoordinate xgetCx();
    
    void setCx(final long p0);
    
    void xsetCx(final STPositiveCoordinate p0);
    
    long getCy();
    
    STPositiveCoordinate xgetCy();
    
    void setCy(final long p0);
    
    void xsetCy(final STPositiveCoordinate p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPositiveSize2D newInstance() {
            return (CTPositiveSize2D)getTypeLoader().newInstance(CTPositiveSize2D.type, null);
        }
        
        public static CTPositiveSize2D newInstance(final XmlOptions options) {
            return (CTPositiveSize2D)getTypeLoader().newInstance(CTPositiveSize2D.type, options);
        }
        
        public static CTPositiveSize2D parse(final String xmlAsString) throws XmlException {
            return (CTPositiveSize2D)getTypeLoader().parse(xmlAsString, CTPositiveSize2D.type, null);
        }
        
        public static CTPositiveSize2D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPositiveSize2D)getTypeLoader().parse(xmlAsString, CTPositiveSize2D.type, options);
        }
        
        public static CTPositiveSize2D parse(final File file) throws XmlException, IOException {
            return (CTPositiveSize2D)getTypeLoader().parse(file, CTPositiveSize2D.type, null);
        }
        
        public static CTPositiveSize2D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPositiveSize2D)getTypeLoader().parse(file, CTPositiveSize2D.type, options);
        }
        
        public static CTPositiveSize2D parse(final URL u) throws XmlException, IOException {
            return (CTPositiveSize2D)getTypeLoader().parse(u, CTPositiveSize2D.type, null);
        }
        
        public static CTPositiveSize2D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPositiveSize2D)getTypeLoader().parse(u, CTPositiveSize2D.type, options);
        }
        
        public static CTPositiveSize2D parse(final InputStream is) throws XmlException, IOException {
            return (CTPositiveSize2D)getTypeLoader().parse(is, CTPositiveSize2D.type, null);
        }
        
        public static CTPositiveSize2D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPositiveSize2D)getTypeLoader().parse(is, CTPositiveSize2D.type, options);
        }
        
        public static CTPositiveSize2D parse(final Reader r) throws XmlException, IOException {
            return (CTPositiveSize2D)getTypeLoader().parse(r, CTPositiveSize2D.type, null);
        }
        
        public static CTPositiveSize2D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPositiveSize2D)getTypeLoader().parse(r, CTPositiveSize2D.type, options);
        }
        
        public static CTPositiveSize2D parse(final XMLStreamReader sr) throws XmlException {
            return (CTPositiveSize2D)getTypeLoader().parse(sr, CTPositiveSize2D.type, null);
        }
        
        public static CTPositiveSize2D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPositiveSize2D)getTypeLoader().parse(sr, CTPositiveSize2D.type, options);
        }
        
        public static CTPositiveSize2D parse(final Node node) throws XmlException {
            return (CTPositiveSize2D)getTypeLoader().parse(node, CTPositiveSize2D.type, null);
        }
        
        public static CTPositiveSize2D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPositiveSize2D)getTypeLoader().parse(node, CTPositiveSize2D.type, options);
        }
        
        private Factory() {
        }
    }
}
