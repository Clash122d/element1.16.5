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
import org.apache.xmlbeans.XmlByte;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPanose;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTextFont extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextfont92b7type");
    
    String getTypeface();
    
    STTextTypeface xgetTypeface();
    
    void setTypeface(final String p0);
    
    void xsetTypeface(final STTextTypeface p0);
    
    byte[] getPanose();
    
    STPanose xgetPanose();
    
    boolean isSetPanose();
    
    void setPanose(final byte[] p0);
    
    void xsetPanose(final STPanose p0);
    
    void unsetPanose();
    
    byte getPitchFamily();
    
    STPitchFamily xgetPitchFamily();
    
    boolean isSetPitchFamily();
    
    void setPitchFamily(final byte p0);
    
    void xsetPitchFamily(final STPitchFamily p0);
    
    void unsetPitchFamily();
    
    byte getCharset();
    
    XmlByte xgetCharset();
    
    boolean isSetCharset();
    
    void setCharset(final byte p0);
    
    void xsetCharset(final XmlByte p0);
    
    void unsetCharset();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextFont newInstance() {
            return (CTTextFont)getTypeLoader().newInstance(CTTextFont.type, null);
        }
        
        public static CTTextFont newInstance(final XmlOptions options) {
            return (CTTextFont)getTypeLoader().newInstance(CTTextFont.type, options);
        }
        
        public static CTTextFont parse(final String xmlAsString) throws XmlException {
            return (CTTextFont)getTypeLoader().parse(xmlAsString, CTTextFont.type, null);
        }
        
        public static CTTextFont parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextFont)getTypeLoader().parse(xmlAsString, CTTextFont.type, options);
        }
        
        public static CTTextFont parse(final File file) throws XmlException, IOException {
            return (CTTextFont)getTypeLoader().parse(file, CTTextFont.type, null);
        }
        
        public static CTTextFont parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextFont)getTypeLoader().parse(file, CTTextFont.type, options);
        }
        
        public static CTTextFont parse(final URL u) throws XmlException, IOException {
            return (CTTextFont)getTypeLoader().parse(u, CTTextFont.type, null);
        }
        
        public static CTTextFont parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextFont)getTypeLoader().parse(u, CTTextFont.type, options);
        }
        
        public static CTTextFont parse(final InputStream is) throws XmlException, IOException {
            return (CTTextFont)getTypeLoader().parse(is, CTTextFont.type, null);
        }
        
        public static CTTextFont parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextFont)getTypeLoader().parse(is, CTTextFont.type, options);
        }
        
        public static CTTextFont parse(final Reader r) throws XmlException, IOException {
            return (CTTextFont)getTypeLoader().parse(r, CTTextFont.type, null);
        }
        
        public static CTTextFont parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextFont)getTypeLoader().parse(r, CTTextFont.type, options);
        }
        
        public static CTTextFont parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextFont)getTypeLoader().parse(sr, CTTextFont.type, null);
        }
        
        public static CTTextFont parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextFont)getTypeLoader().parse(sr, CTTextFont.type, options);
        }
        
        public static CTTextFont parse(final Node node) throws XmlException {
            return (CTTextFont)getTypeLoader().parse(node, CTTextFont.type, null);
        }
        
        public static CTTextFont parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextFont)getTypeLoader().parse(node, CTTextFont.type, options);
        }
        
        private Factory() {
        }
    }
}
