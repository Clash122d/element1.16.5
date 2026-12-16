// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface CTRgbColor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrgbcolor95dftype");
    
    byte[] getRgb();
    
    STUnsignedIntHex xgetRgb();
    
    boolean isSetRgb();
    
    void setRgb(final byte[] p0);
    
    void xsetRgb(final STUnsignedIntHex p0);
    
    void unsetRgb();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRgbColor newInstance() {
            return (CTRgbColor)getTypeLoader().newInstance(CTRgbColor.type, null);
        }
        
        public static CTRgbColor newInstance(final XmlOptions options) {
            return (CTRgbColor)getTypeLoader().newInstance(CTRgbColor.type, options);
        }
        
        public static CTRgbColor parse(final String xmlAsString) throws XmlException {
            return (CTRgbColor)getTypeLoader().parse(xmlAsString, CTRgbColor.type, null);
        }
        
        public static CTRgbColor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRgbColor)getTypeLoader().parse(xmlAsString, CTRgbColor.type, options);
        }
        
        public static CTRgbColor parse(final File file) throws XmlException, IOException {
            return (CTRgbColor)getTypeLoader().parse(file, CTRgbColor.type, null);
        }
        
        public static CTRgbColor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRgbColor)getTypeLoader().parse(file, CTRgbColor.type, options);
        }
        
        public static CTRgbColor parse(final URL u) throws XmlException, IOException {
            return (CTRgbColor)getTypeLoader().parse(u, CTRgbColor.type, null);
        }
        
        public static CTRgbColor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRgbColor)getTypeLoader().parse(u, CTRgbColor.type, options);
        }
        
        public static CTRgbColor parse(final InputStream is) throws XmlException, IOException {
            return (CTRgbColor)getTypeLoader().parse(is, CTRgbColor.type, null);
        }
        
        public static CTRgbColor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRgbColor)getTypeLoader().parse(is, CTRgbColor.type, options);
        }
        
        public static CTRgbColor parse(final Reader r) throws XmlException, IOException {
            return (CTRgbColor)getTypeLoader().parse(r, CTRgbColor.type, null);
        }
        
        public static CTRgbColor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRgbColor)getTypeLoader().parse(r, CTRgbColor.type, options);
        }
        
        public static CTRgbColor parse(final XMLStreamReader sr) throws XmlException {
            return (CTRgbColor)getTypeLoader().parse(sr, CTRgbColor.type, null);
        }
        
        public static CTRgbColor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRgbColor)getTypeLoader().parse(sr, CTRgbColor.type, options);
        }
        
        public static CTRgbColor parse(final Node node) throws XmlException {
            return (CTRgbColor)getTypeLoader().parse(node, CTRgbColor.type, null);
        }
        
        public static CTRgbColor parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRgbColor)getTypeLoader().parse(node, CTRgbColor.type, options);
        }
        
        private Factory() {
        }
    }
}
