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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFontCollection extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfontcollectiondd68type");
    
    CTTextFont getLatin();
    
    void setLatin(final CTTextFont p0);
    
    CTTextFont addNewLatin();
    
    CTTextFont getEa();
    
    void setEa(final CTTextFont p0);
    
    CTTextFont addNewEa();
    
    CTTextFont getCs();
    
    void setCs(final CTTextFont p0);
    
    CTTextFont addNewCs();
    
    List<CTSupplementalFont> getFontList();
    
    CTSupplementalFont[] getFontArray();
    
    CTSupplementalFont getFontArray(final int p0);
    
    int sizeOfFontArray();
    
    void setFontArray(final CTSupplementalFont[] p0);
    
    void setFontArray(final int p0, final CTSupplementalFont p1);
    
    CTSupplementalFont insertNewFont(final int p0);
    
    CTSupplementalFont addNewFont();
    
    void removeFont(final int p0);
    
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
        
        public static CTFontCollection newInstance() {
            return (CTFontCollection)getTypeLoader().newInstance(CTFontCollection.type, null);
        }
        
        public static CTFontCollection newInstance(final XmlOptions options) {
            return (CTFontCollection)getTypeLoader().newInstance(CTFontCollection.type, options);
        }
        
        public static CTFontCollection parse(final String xmlAsString) throws XmlException {
            return (CTFontCollection)getTypeLoader().parse(xmlAsString, CTFontCollection.type, null);
        }
        
        public static CTFontCollection parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFontCollection)getTypeLoader().parse(xmlAsString, CTFontCollection.type, options);
        }
        
        public static CTFontCollection parse(final File file) throws XmlException, IOException {
            return (CTFontCollection)getTypeLoader().parse(file, CTFontCollection.type, null);
        }
        
        public static CTFontCollection parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFontCollection)getTypeLoader().parse(file, CTFontCollection.type, options);
        }
        
        public static CTFontCollection parse(final URL u) throws XmlException, IOException {
            return (CTFontCollection)getTypeLoader().parse(u, CTFontCollection.type, null);
        }
        
        public static CTFontCollection parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFontCollection)getTypeLoader().parse(u, CTFontCollection.type, options);
        }
        
        public static CTFontCollection parse(final InputStream is) throws XmlException, IOException {
            return (CTFontCollection)getTypeLoader().parse(is, CTFontCollection.type, null);
        }
        
        public static CTFontCollection parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFontCollection)getTypeLoader().parse(is, CTFontCollection.type, options);
        }
        
        public static CTFontCollection parse(final Reader r) throws XmlException, IOException {
            return (CTFontCollection)getTypeLoader().parse(r, CTFontCollection.type, null);
        }
        
        public static CTFontCollection parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFontCollection)getTypeLoader().parse(r, CTFontCollection.type, options);
        }
        
        public static CTFontCollection parse(final XMLStreamReader sr) throws XmlException {
            return (CTFontCollection)getTypeLoader().parse(sr, CTFontCollection.type, null);
        }
        
        public static CTFontCollection parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFontCollection)getTypeLoader().parse(sr, CTFontCollection.type, options);
        }
        
        public static CTFontCollection parse(final Node node) throws XmlException {
            return (CTFontCollection)getTypeLoader().parse(node, CTFontCollection.type, null);
        }
        
        public static CTFontCollection parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFontCollection)getTypeLoader().parse(node, CTFontCollection.type, options);
        }
        
        private Factory() {
        }
    }
}
