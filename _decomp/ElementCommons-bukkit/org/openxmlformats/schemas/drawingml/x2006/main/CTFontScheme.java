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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFontScheme extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfontscheme232ftype");
    
    CTFontCollection getMajorFont();
    
    void setMajorFont(final CTFontCollection p0);
    
    CTFontCollection addNewMajorFont();
    
    CTFontCollection getMinorFont();
    
    void setMinorFont(final CTFontCollection p0);
    
    CTFontCollection addNewMinorFont();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getName();
    
    XmlString xgetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFontScheme newInstance() {
            return (CTFontScheme)getTypeLoader().newInstance(CTFontScheme.type, null);
        }
        
        public static CTFontScheme newInstance(final XmlOptions options) {
            return (CTFontScheme)getTypeLoader().newInstance(CTFontScheme.type, options);
        }
        
        public static CTFontScheme parse(final String xmlAsString) throws XmlException {
            return (CTFontScheme)getTypeLoader().parse(xmlAsString, CTFontScheme.type, null);
        }
        
        public static CTFontScheme parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFontScheme)getTypeLoader().parse(xmlAsString, CTFontScheme.type, options);
        }
        
        public static CTFontScheme parse(final File file) throws XmlException, IOException {
            return (CTFontScheme)getTypeLoader().parse(file, CTFontScheme.type, null);
        }
        
        public static CTFontScheme parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFontScheme)getTypeLoader().parse(file, CTFontScheme.type, options);
        }
        
        public static CTFontScheme parse(final URL u) throws XmlException, IOException {
            return (CTFontScheme)getTypeLoader().parse(u, CTFontScheme.type, null);
        }
        
        public static CTFontScheme parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFontScheme)getTypeLoader().parse(u, CTFontScheme.type, options);
        }
        
        public static CTFontScheme parse(final InputStream is) throws XmlException, IOException {
            return (CTFontScheme)getTypeLoader().parse(is, CTFontScheme.type, null);
        }
        
        public static CTFontScheme parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFontScheme)getTypeLoader().parse(is, CTFontScheme.type, options);
        }
        
        public static CTFontScheme parse(final Reader r) throws XmlException, IOException {
            return (CTFontScheme)getTypeLoader().parse(r, CTFontScheme.type, null);
        }
        
        public static CTFontScheme parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFontScheme)getTypeLoader().parse(r, CTFontScheme.type, options);
        }
        
        public static CTFontScheme parse(final XMLStreamReader sr) throws XmlException {
            return (CTFontScheme)getTypeLoader().parse(sr, CTFontScheme.type, null);
        }
        
        public static CTFontScheme parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFontScheme)getTypeLoader().parse(sr, CTFontScheme.type, options);
        }
        
        public static CTFontScheme parse(final Node node) throws XmlException {
            return (CTFontScheme)getTypeLoader().parse(node, CTFontScheme.type, null);
        }
        
        public static CTFontScheme parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFontScheme)getTypeLoader().parse(node, CTFontScheme.type, options);
        }
        
        private Factory() {
        }
    }
}
