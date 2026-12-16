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
import org.apache.xmlbeans.XmlUnsignedInt;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFonts extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfonts6623type");
    
    List<CTFont> getFontList();
    
    CTFont[] getFontArray();
    
    CTFont getFontArray(final int p0);
    
    int sizeOfFontArray();
    
    void setFontArray(final CTFont[] p0);
    
    void setFontArray(final int p0, final CTFont p1);
    
    CTFont insertNewFont(final int p0);
    
    CTFont addNewFont();
    
    void removeFont(final int p0);
    
    long getCount();
    
    XmlUnsignedInt xgetCount();
    
    boolean isSetCount();
    
    void setCount(final long p0);
    
    void xsetCount(final XmlUnsignedInt p0);
    
    void unsetCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFonts newInstance() {
            return (CTFonts)getTypeLoader().newInstance(CTFonts.type, null);
        }
        
        public static CTFonts newInstance(final XmlOptions options) {
            return (CTFonts)getTypeLoader().newInstance(CTFonts.type, options);
        }
        
        public static CTFonts parse(final String xmlAsString) throws XmlException {
            return (CTFonts)getTypeLoader().parse(xmlAsString, CTFonts.type, null);
        }
        
        public static CTFonts parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFonts)getTypeLoader().parse(xmlAsString, CTFonts.type, options);
        }
        
        public static CTFonts parse(final File file) throws XmlException, IOException {
            return (CTFonts)getTypeLoader().parse(file, CTFonts.type, null);
        }
        
        public static CTFonts parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFonts)getTypeLoader().parse(file, CTFonts.type, options);
        }
        
        public static CTFonts parse(final URL u) throws XmlException, IOException {
            return (CTFonts)getTypeLoader().parse(u, CTFonts.type, null);
        }
        
        public static CTFonts parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFonts)getTypeLoader().parse(u, CTFonts.type, options);
        }
        
        public static CTFonts parse(final InputStream is) throws XmlException, IOException {
            return (CTFonts)getTypeLoader().parse(is, CTFonts.type, null);
        }
        
        public static CTFonts parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFonts)getTypeLoader().parse(is, CTFonts.type, options);
        }
        
        public static CTFonts parse(final Reader r) throws XmlException, IOException {
            return (CTFonts)getTypeLoader().parse(r, CTFonts.type, null);
        }
        
        public static CTFonts parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFonts)getTypeLoader().parse(r, CTFonts.type, options);
        }
        
        public static CTFonts parse(final XMLStreamReader sr) throws XmlException {
            return (CTFonts)getTypeLoader().parse(sr, CTFonts.type, null);
        }
        
        public static CTFonts parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFonts)getTypeLoader().parse(sr, CTFonts.type, options);
        }
        
        public static CTFonts parse(final Node node) throws XmlException {
            return (CTFonts)getTypeLoader().parse(node, CTFonts.type, null);
        }
        
        public static CTFonts parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFonts)getTypeLoader().parse(node, CTFonts.type, options);
        }
        
        private Factory() {
        }
    }
}
