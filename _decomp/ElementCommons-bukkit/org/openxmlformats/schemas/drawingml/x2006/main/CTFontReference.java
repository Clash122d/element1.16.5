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

public interface CTFontReference extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfontreferencef5adtype");
    
    CTScRgbColor getScrgbClr();
    
    boolean isSetScrgbClr();
    
    void setScrgbClr(final CTScRgbColor p0);
    
    CTScRgbColor addNewScrgbClr();
    
    void unsetScrgbClr();
    
    CTSRgbColor getSrgbClr();
    
    boolean isSetSrgbClr();
    
    void setSrgbClr(final CTSRgbColor p0);
    
    CTSRgbColor addNewSrgbClr();
    
    void unsetSrgbClr();
    
    CTHslColor getHslClr();
    
    boolean isSetHslClr();
    
    void setHslClr(final CTHslColor p0);
    
    CTHslColor addNewHslClr();
    
    void unsetHslClr();
    
    CTSystemColor getSysClr();
    
    boolean isSetSysClr();
    
    void setSysClr(final CTSystemColor p0);
    
    CTSystemColor addNewSysClr();
    
    void unsetSysClr();
    
    CTSchemeColor getSchemeClr();
    
    boolean isSetSchemeClr();
    
    void setSchemeClr(final CTSchemeColor p0);
    
    CTSchemeColor addNewSchemeClr();
    
    void unsetSchemeClr();
    
    CTPresetColor getPrstClr();
    
    boolean isSetPrstClr();
    
    void setPrstClr(final CTPresetColor p0);
    
    CTPresetColor addNewPrstClr();
    
    void unsetPrstClr();
    
    STFontCollectionIndex.Enum getIdx();
    
    STFontCollectionIndex xgetIdx();
    
    void setIdx(final STFontCollectionIndex.Enum p0);
    
    void xsetIdx(final STFontCollectionIndex p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFontReference newInstance() {
            return (CTFontReference)getTypeLoader().newInstance(CTFontReference.type, null);
        }
        
        public static CTFontReference newInstance(final XmlOptions options) {
            return (CTFontReference)getTypeLoader().newInstance(CTFontReference.type, options);
        }
        
        public static CTFontReference parse(final String xmlAsString) throws XmlException {
            return (CTFontReference)getTypeLoader().parse(xmlAsString, CTFontReference.type, null);
        }
        
        public static CTFontReference parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFontReference)getTypeLoader().parse(xmlAsString, CTFontReference.type, options);
        }
        
        public static CTFontReference parse(final File file) throws XmlException, IOException {
            return (CTFontReference)getTypeLoader().parse(file, CTFontReference.type, null);
        }
        
        public static CTFontReference parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFontReference)getTypeLoader().parse(file, CTFontReference.type, options);
        }
        
        public static CTFontReference parse(final URL u) throws XmlException, IOException {
            return (CTFontReference)getTypeLoader().parse(u, CTFontReference.type, null);
        }
        
        public static CTFontReference parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFontReference)getTypeLoader().parse(u, CTFontReference.type, options);
        }
        
        public static CTFontReference parse(final InputStream is) throws XmlException, IOException {
            return (CTFontReference)getTypeLoader().parse(is, CTFontReference.type, null);
        }
        
        public static CTFontReference parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFontReference)getTypeLoader().parse(is, CTFontReference.type, options);
        }
        
        public static CTFontReference parse(final Reader r) throws XmlException, IOException {
            return (CTFontReference)getTypeLoader().parse(r, CTFontReference.type, null);
        }
        
        public static CTFontReference parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFontReference)getTypeLoader().parse(r, CTFontReference.type, options);
        }
        
        public static CTFontReference parse(final XMLStreamReader sr) throws XmlException {
            return (CTFontReference)getTypeLoader().parse(sr, CTFontReference.type, null);
        }
        
        public static CTFontReference parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFontReference)getTypeLoader().parse(sr, CTFontReference.type, options);
        }
        
        public static CTFontReference parse(final Node node) throws XmlException {
            return (CTFontReference)getTypeLoader().parse(node, CTFontReference.type, null);
        }
        
        public static CTFontReference parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFontReference)getTypeLoader().parse(node, CTFontReference.type, options);
        }
        
        private Factory() {
        }
    }
}
