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

public interface CTGradientStop extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgradientstopc7edtype");
    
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
    
    Object getPos();
    
    STPositiveFixedPercentage xgetPos();
    
    void setPos(final Object p0);
    
    void xsetPos(final STPositiveFixedPercentage p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGradientStop newInstance() {
            return (CTGradientStop)getTypeLoader().newInstance(CTGradientStop.type, null);
        }
        
        public static CTGradientStop newInstance(final XmlOptions options) {
            return (CTGradientStop)getTypeLoader().newInstance(CTGradientStop.type, options);
        }
        
        public static CTGradientStop parse(final String xmlAsString) throws XmlException {
            return (CTGradientStop)getTypeLoader().parse(xmlAsString, CTGradientStop.type, null);
        }
        
        public static CTGradientStop parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGradientStop)getTypeLoader().parse(xmlAsString, CTGradientStop.type, options);
        }
        
        public static CTGradientStop parse(final File file) throws XmlException, IOException {
            return (CTGradientStop)getTypeLoader().parse(file, CTGradientStop.type, null);
        }
        
        public static CTGradientStop parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientStop)getTypeLoader().parse(file, CTGradientStop.type, options);
        }
        
        public static CTGradientStop parse(final URL u) throws XmlException, IOException {
            return (CTGradientStop)getTypeLoader().parse(u, CTGradientStop.type, null);
        }
        
        public static CTGradientStop parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientStop)getTypeLoader().parse(u, CTGradientStop.type, options);
        }
        
        public static CTGradientStop parse(final InputStream is) throws XmlException, IOException {
            return (CTGradientStop)getTypeLoader().parse(is, CTGradientStop.type, null);
        }
        
        public static CTGradientStop parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientStop)getTypeLoader().parse(is, CTGradientStop.type, options);
        }
        
        public static CTGradientStop parse(final Reader r) throws XmlException, IOException {
            return (CTGradientStop)getTypeLoader().parse(r, CTGradientStop.type, null);
        }
        
        public static CTGradientStop parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientStop)getTypeLoader().parse(r, CTGradientStop.type, options);
        }
        
        public static CTGradientStop parse(final XMLStreamReader sr) throws XmlException {
            return (CTGradientStop)getTypeLoader().parse(sr, CTGradientStop.type, null);
        }
        
        public static CTGradientStop parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGradientStop)getTypeLoader().parse(sr, CTGradientStop.type, options);
        }
        
        public static CTGradientStop parse(final Node node) throws XmlException {
            return (CTGradientStop)getTypeLoader().parse(node, CTGradientStop.type, null);
        }
        
        public static CTGradientStop parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGradientStop)getTypeLoader().parse(node, CTGradientStop.type, options);
        }
        
        private Factory() {
        }
    }
}
