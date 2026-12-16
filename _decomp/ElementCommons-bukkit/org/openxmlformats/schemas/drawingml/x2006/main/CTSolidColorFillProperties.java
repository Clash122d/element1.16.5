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

public interface CTSolidColorFillProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsolidcolorfillproperties9cc9type");
    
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
        
        public static CTSolidColorFillProperties newInstance() {
            return (CTSolidColorFillProperties)getTypeLoader().newInstance(CTSolidColorFillProperties.type, null);
        }
        
        public static CTSolidColorFillProperties newInstance(final XmlOptions options) {
            return (CTSolidColorFillProperties)getTypeLoader().newInstance(CTSolidColorFillProperties.type, options);
        }
        
        public static CTSolidColorFillProperties parse(final String xmlAsString) throws XmlException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(xmlAsString, CTSolidColorFillProperties.type, null);
        }
        
        public static CTSolidColorFillProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(xmlAsString, CTSolidColorFillProperties.type, options);
        }
        
        public static CTSolidColorFillProperties parse(final File file) throws XmlException, IOException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(file, CTSolidColorFillProperties.type, null);
        }
        
        public static CTSolidColorFillProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(file, CTSolidColorFillProperties.type, options);
        }
        
        public static CTSolidColorFillProperties parse(final URL u) throws XmlException, IOException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(u, CTSolidColorFillProperties.type, null);
        }
        
        public static CTSolidColorFillProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(u, CTSolidColorFillProperties.type, options);
        }
        
        public static CTSolidColorFillProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(is, CTSolidColorFillProperties.type, null);
        }
        
        public static CTSolidColorFillProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(is, CTSolidColorFillProperties.type, options);
        }
        
        public static CTSolidColorFillProperties parse(final Reader r) throws XmlException, IOException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(r, CTSolidColorFillProperties.type, null);
        }
        
        public static CTSolidColorFillProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(r, CTSolidColorFillProperties.type, options);
        }
        
        public static CTSolidColorFillProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(sr, CTSolidColorFillProperties.type, null);
        }
        
        public static CTSolidColorFillProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(sr, CTSolidColorFillProperties.type, options);
        }
        
        public static CTSolidColorFillProperties parse(final Node node) throws XmlException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(node, CTSolidColorFillProperties.type, null);
        }
        
        public static CTSolidColorFillProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSolidColorFillProperties)getTypeLoader().parse(node, CTSolidColorFillProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
