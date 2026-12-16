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

public interface CTColor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcolorb114type");
    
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
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTColor newInstance() {
            return (CTColor)getTypeLoader().newInstance(CTColor.type, null);
        }
        
        public static CTColor newInstance(final XmlOptions options) {
            return (CTColor)getTypeLoader().newInstance(CTColor.type, options);
        }
        
        public static CTColor parse(final String xmlAsString) throws XmlException {
            return (CTColor)getTypeLoader().parse(xmlAsString, CTColor.type, null);
        }
        
        public static CTColor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTColor)getTypeLoader().parse(xmlAsString, CTColor.type, options);
        }
        
        public static CTColor parse(final File file) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(file, CTColor.type, null);
        }
        
        public static CTColor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(file, CTColor.type, options);
        }
        
        public static CTColor parse(final URL u) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(u, CTColor.type, null);
        }
        
        public static CTColor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(u, CTColor.type, options);
        }
        
        public static CTColor parse(final InputStream is) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(is, CTColor.type, null);
        }
        
        public static CTColor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(is, CTColor.type, options);
        }
        
        public static CTColor parse(final Reader r) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(r, CTColor.type, null);
        }
        
        public static CTColor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(r, CTColor.type, options);
        }
        
        public static CTColor parse(final XMLStreamReader sr) throws XmlException {
            return (CTColor)getTypeLoader().parse(sr, CTColor.type, null);
        }
        
        public static CTColor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTColor)getTypeLoader().parse(sr, CTColor.type, options);
        }
        
        public static CTColor parse(final Node node) throws XmlException {
            return (CTColor)getTypeLoader().parse(node, CTColor.type, null);
        }
        
        public static CTColor parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTColor)getTypeLoader().parse(node, CTColor.type, options);
        }
        
        private Factory() {
        }
    }
}
