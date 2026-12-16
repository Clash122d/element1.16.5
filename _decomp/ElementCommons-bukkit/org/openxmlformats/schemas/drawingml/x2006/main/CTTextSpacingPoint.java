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

public interface CTTextSpacingPoint extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextspacingpoint6cf5type");
    
    int getVal();
    
    STTextSpacingPoint xgetVal();
    
    void setVal(final int p0);
    
    void xsetVal(final STTextSpacingPoint p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextSpacingPoint newInstance() {
            return (CTTextSpacingPoint)getTypeLoader().newInstance(CTTextSpacingPoint.type, null);
        }
        
        public static CTTextSpacingPoint newInstance(final XmlOptions options) {
            return (CTTextSpacingPoint)getTypeLoader().newInstance(CTTextSpacingPoint.type, options);
        }
        
        public static CTTextSpacingPoint parse(final String xmlAsString) throws XmlException {
            return (CTTextSpacingPoint)getTypeLoader().parse(xmlAsString, CTTextSpacingPoint.type, null);
        }
        
        public static CTTextSpacingPoint parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextSpacingPoint)getTypeLoader().parse(xmlAsString, CTTextSpacingPoint.type, options);
        }
        
        public static CTTextSpacingPoint parse(final File file) throws XmlException, IOException {
            return (CTTextSpacingPoint)getTypeLoader().parse(file, CTTextSpacingPoint.type, null);
        }
        
        public static CTTextSpacingPoint parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacingPoint)getTypeLoader().parse(file, CTTextSpacingPoint.type, options);
        }
        
        public static CTTextSpacingPoint parse(final URL u) throws XmlException, IOException {
            return (CTTextSpacingPoint)getTypeLoader().parse(u, CTTextSpacingPoint.type, null);
        }
        
        public static CTTextSpacingPoint parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacingPoint)getTypeLoader().parse(u, CTTextSpacingPoint.type, options);
        }
        
        public static CTTextSpacingPoint parse(final InputStream is) throws XmlException, IOException {
            return (CTTextSpacingPoint)getTypeLoader().parse(is, CTTextSpacingPoint.type, null);
        }
        
        public static CTTextSpacingPoint parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacingPoint)getTypeLoader().parse(is, CTTextSpacingPoint.type, options);
        }
        
        public static CTTextSpacingPoint parse(final Reader r) throws XmlException, IOException {
            return (CTTextSpacingPoint)getTypeLoader().parse(r, CTTextSpacingPoint.type, null);
        }
        
        public static CTTextSpacingPoint parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacingPoint)getTypeLoader().parse(r, CTTextSpacingPoint.type, options);
        }
        
        public static CTTextSpacingPoint parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextSpacingPoint)getTypeLoader().parse(sr, CTTextSpacingPoint.type, null);
        }
        
        public static CTTextSpacingPoint parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextSpacingPoint)getTypeLoader().parse(sr, CTTextSpacingPoint.type, options);
        }
        
        public static CTTextSpacingPoint parse(final Node node) throws XmlException {
            return (CTTextSpacingPoint)getTypeLoader().parse(node, CTTextSpacingPoint.type, null);
        }
        
        public static CTTextSpacingPoint parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextSpacingPoint)getTypeLoader().parse(node, CTTextSpacingPoint.type, options);
        }
        
        private Factory() {
        }
    }
}
