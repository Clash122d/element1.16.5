// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface CTTextAlignment extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextalignment495ctype");
    
    STTextAlignment.Enum getVal();
    
    STTextAlignment xgetVal();
    
    void setVal(final STTextAlignment.Enum p0);
    
    void xsetVal(final STTextAlignment p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextAlignment newInstance() {
            return (CTTextAlignment)getTypeLoader().newInstance(CTTextAlignment.type, null);
        }
        
        public static CTTextAlignment newInstance(final XmlOptions options) {
            return (CTTextAlignment)getTypeLoader().newInstance(CTTextAlignment.type, options);
        }
        
        public static CTTextAlignment parse(final String xmlAsString) throws XmlException {
            return (CTTextAlignment)getTypeLoader().parse(xmlAsString, CTTextAlignment.type, null);
        }
        
        public static CTTextAlignment parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextAlignment)getTypeLoader().parse(xmlAsString, CTTextAlignment.type, options);
        }
        
        public static CTTextAlignment parse(final File file) throws XmlException, IOException {
            return (CTTextAlignment)getTypeLoader().parse(file, CTTextAlignment.type, null);
        }
        
        public static CTTextAlignment parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextAlignment)getTypeLoader().parse(file, CTTextAlignment.type, options);
        }
        
        public static CTTextAlignment parse(final URL u) throws XmlException, IOException {
            return (CTTextAlignment)getTypeLoader().parse(u, CTTextAlignment.type, null);
        }
        
        public static CTTextAlignment parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextAlignment)getTypeLoader().parse(u, CTTextAlignment.type, options);
        }
        
        public static CTTextAlignment parse(final InputStream is) throws XmlException, IOException {
            return (CTTextAlignment)getTypeLoader().parse(is, CTTextAlignment.type, null);
        }
        
        public static CTTextAlignment parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextAlignment)getTypeLoader().parse(is, CTTextAlignment.type, options);
        }
        
        public static CTTextAlignment parse(final Reader r) throws XmlException, IOException {
            return (CTTextAlignment)getTypeLoader().parse(r, CTTextAlignment.type, null);
        }
        
        public static CTTextAlignment parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextAlignment)getTypeLoader().parse(r, CTTextAlignment.type, options);
        }
        
        public static CTTextAlignment parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextAlignment)getTypeLoader().parse(sr, CTTextAlignment.type, null);
        }
        
        public static CTTextAlignment parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextAlignment)getTypeLoader().parse(sr, CTTextAlignment.type, options);
        }
        
        public static CTTextAlignment parse(final Node node) throws XmlException {
            return (CTTextAlignment)getTypeLoader().parse(node, CTTextAlignment.type, null);
        }
        
        public static CTTextAlignment parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextAlignment)getTypeLoader().parse(node, CTTextAlignment.type, options);
        }
        
        private Factory() {
        }
    }
}
