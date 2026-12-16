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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFonts extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfonts124etype");
    
    STHint.Enum getHint();
    
    STHint xgetHint();
    
    boolean isSetHint();
    
    void setHint(final STHint.Enum p0);
    
    void xsetHint(final STHint p0);
    
    void unsetHint();
    
    String getAscii();
    
    STString xgetAscii();
    
    boolean isSetAscii();
    
    void setAscii(final String p0);
    
    void xsetAscii(final STString p0);
    
    void unsetAscii();
    
    String getHAnsi();
    
    STString xgetHAnsi();
    
    boolean isSetHAnsi();
    
    void setHAnsi(final String p0);
    
    void xsetHAnsi(final STString p0);
    
    void unsetHAnsi();
    
    String getEastAsia();
    
    STString xgetEastAsia();
    
    boolean isSetEastAsia();
    
    void setEastAsia(final String p0);
    
    void xsetEastAsia(final STString p0);
    
    void unsetEastAsia();
    
    String getCs();
    
    STString xgetCs();
    
    boolean isSetCs();
    
    void setCs(final String p0);
    
    void xsetCs(final STString p0);
    
    void unsetCs();
    
    STTheme.Enum getAsciiTheme();
    
    STTheme xgetAsciiTheme();
    
    boolean isSetAsciiTheme();
    
    void setAsciiTheme(final STTheme.Enum p0);
    
    void xsetAsciiTheme(final STTheme p0);
    
    void unsetAsciiTheme();
    
    STTheme.Enum getHAnsiTheme();
    
    STTheme xgetHAnsiTheme();
    
    boolean isSetHAnsiTheme();
    
    void setHAnsiTheme(final STTheme.Enum p0);
    
    void xsetHAnsiTheme(final STTheme p0);
    
    void unsetHAnsiTheme();
    
    STTheme.Enum getEastAsiaTheme();
    
    STTheme xgetEastAsiaTheme();
    
    boolean isSetEastAsiaTheme();
    
    void setEastAsiaTheme(final STTheme.Enum p0);
    
    void xsetEastAsiaTheme(final STTheme p0);
    
    void unsetEastAsiaTheme();
    
    STTheme.Enum getCstheme();
    
    STTheme xgetCstheme();
    
    boolean isSetCstheme();
    
    void setCstheme(final STTheme.Enum p0);
    
    void xsetCstheme(final STTheme p0);
    
    void unsetCstheme();
    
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
