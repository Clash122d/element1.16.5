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

public interface CTBaseStyles extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbasestyles122etype");
    
    CTColorScheme getClrScheme();
    
    void setClrScheme(final CTColorScheme p0);
    
    CTColorScheme addNewClrScheme();
    
    CTFontScheme getFontScheme();
    
    void setFontScheme(final CTFontScheme p0);
    
    CTFontScheme addNewFontScheme();
    
    CTStyleMatrix getFmtScheme();
    
    void setFmtScheme(final CTStyleMatrix p0);
    
    CTStyleMatrix addNewFmtScheme();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBaseStyles newInstance() {
            return (CTBaseStyles)getTypeLoader().newInstance(CTBaseStyles.type, null);
        }
        
        public static CTBaseStyles newInstance(final XmlOptions options) {
            return (CTBaseStyles)getTypeLoader().newInstance(CTBaseStyles.type, options);
        }
        
        public static CTBaseStyles parse(final String xmlAsString) throws XmlException {
            return (CTBaseStyles)getTypeLoader().parse(xmlAsString, CTBaseStyles.type, null);
        }
        
        public static CTBaseStyles parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBaseStyles)getTypeLoader().parse(xmlAsString, CTBaseStyles.type, options);
        }
        
        public static CTBaseStyles parse(final File file) throws XmlException, IOException {
            return (CTBaseStyles)getTypeLoader().parse(file, CTBaseStyles.type, null);
        }
        
        public static CTBaseStyles parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBaseStyles)getTypeLoader().parse(file, CTBaseStyles.type, options);
        }
        
        public static CTBaseStyles parse(final URL u) throws XmlException, IOException {
            return (CTBaseStyles)getTypeLoader().parse(u, CTBaseStyles.type, null);
        }
        
        public static CTBaseStyles parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBaseStyles)getTypeLoader().parse(u, CTBaseStyles.type, options);
        }
        
        public static CTBaseStyles parse(final InputStream is) throws XmlException, IOException {
            return (CTBaseStyles)getTypeLoader().parse(is, CTBaseStyles.type, null);
        }
        
        public static CTBaseStyles parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBaseStyles)getTypeLoader().parse(is, CTBaseStyles.type, options);
        }
        
        public static CTBaseStyles parse(final Reader r) throws XmlException, IOException {
            return (CTBaseStyles)getTypeLoader().parse(r, CTBaseStyles.type, null);
        }
        
        public static CTBaseStyles parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBaseStyles)getTypeLoader().parse(r, CTBaseStyles.type, options);
        }
        
        public static CTBaseStyles parse(final XMLStreamReader sr) throws XmlException {
            return (CTBaseStyles)getTypeLoader().parse(sr, CTBaseStyles.type, null);
        }
        
        public static CTBaseStyles parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBaseStyles)getTypeLoader().parse(sr, CTBaseStyles.type, options);
        }
        
        public static CTBaseStyles parse(final Node node) throws XmlException {
            return (CTBaseStyles)getTypeLoader().parse(node, CTBaseStyles.type, null);
        }
        
        public static CTBaseStyles parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBaseStyles)getTypeLoader().parse(node, CTBaseStyles.type, options);
        }
        
        private Factory() {
        }
    }
}
