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

public interface CTDuotoneEffect extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctduotoneeffectae52type");
    
    List<CTScRgbColor> getScrgbClrList();
    
    CTScRgbColor[] getScrgbClrArray();
    
    CTScRgbColor getScrgbClrArray(final int p0);
    
    int sizeOfScrgbClrArray();
    
    void setScrgbClrArray(final CTScRgbColor[] p0);
    
    void setScrgbClrArray(final int p0, final CTScRgbColor p1);
    
    CTScRgbColor insertNewScrgbClr(final int p0);
    
    CTScRgbColor addNewScrgbClr();
    
    void removeScrgbClr(final int p0);
    
    List<CTSRgbColor> getSrgbClrList();
    
    CTSRgbColor[] getSrgbClrArray();
    
    CTSRgbColor getSrgbClrArray(final int p0);
    
    int sizeOfSrgbClrArray();
    
    void setSrgbClrArray(final CTSRgbColor[] p0);
    
    void setSrgbClrArray(final int p0, final CTSRgbColor p1);
    
    CTSRgbColor insertNewSrgbClr(final int p0);
    
    CTSRgbColor addNewSrgbClr();
    
    void removeSrgbClr(final int p0);
    
    List<CTHslColor> getHslClrList();
    
    CTHslColor[] getHslClrArray();
    
    CTHslColor getHslClrArray(final int p0);
    
    int sizeOfHslClrArray();
    
    void setHslClrArray(final CTHslColor[] p0);
    
    void setHslClrArray(final int p0, final CTHslColor p1);
    
    CTHslColor insertNewHslClr(final int p0);
    
    CTHslColor addNewHslClr();
    
    void removeHslClr(final int p0);
    
    List<CTSystemColor> getSysClrList();
    
    CTSystemColor[] getSysClrArray();
    
    CTSystemColor getSysClrArray(final int p0);
    
    int sizeOfSysClrArray();
    
    void setSysClrArray(final CTSystemColor[] p0);
    
    void setSysClrArray(final int p0, final CTSystemColor p1);
    
    CTSystemColor insertNewSysClr(final int p0);
    
    CTSystemColor addNewSysClr();
    
    void removeSysClr(final int p0);
    
    List<CTSchemeColor> getSchemeClrList();
    
    CTSchemeColor[] getSchemeClrArray();
    
    CTSchemeColor getSchemeClrArray(final int p0);
    
    int sizeOfSchemeClrArray();
    
    void setSchemeClrArray(final CTSchemeColor[] p0);
    
    void setSchemeClrArray(final int p0, final CTSchemeColor p1);
    
    CTSchemeColor insertNewSchemeClr(final int p0);
    
    CTSchemeColor addNewSchemeClr();
    
    void removeSchemeClr(final int p0);
    
    List<CTPresetColor> getPrstClrList();
    
    CTPresetColor[] getPrstClrArray();
    
    CTPresetColor getPrstClrArray(final int p0);
    
    int sizeOfPrstClrArray();
    
    void setPrstClrArray(final CTPresetColor[] p0);
    
    void setPrstClrArray(final int p0, final CTPresetColor p1);
    
    CTPresetColor insertNewPrstClr(final int p0);
    
    CTPresetColor addNewPrstClr();
    
    void removePrstClr(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDuotoneEffect newInstance() {
            return (CTDuotoneEffect)getTypeLoader().newInstance(CTDuotoneEffect.type, null);
        }
        
        public static CTDuotoneEffect newInstance(final XmlOptions options) {
            return (CTDuotoneEffect)getTypeLoader().newInstance(CTDuotoneEffect.type, options);
        }
        
        public static CTDuotoneEffect parse(final String xmlAsString) throws XmlException {
            return (CTDuotoneEffect)getTypeLoader().parse(xmlAsString, CTDuotoneEffect.type, null);
        }
        
        public static CTDuotoneEffect parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDuotoneEffect)getTypeLoader().parse(xmlAsString, CTDuotoneEffect.type, options);
        }
        
        public static CTDuotoneEffect parse(final File file) throws XmlException, IOException {
            return (CTDuotoneEffect)getTypeLoader().parse(file, CTDuotoneEffect.type, null);
        }
        
        public static CTDuotoneEffect parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDuotoneEffect)getTypeLoader().parse(file, CTDuotoneEffect.type, options);
        }
        
        public static CTDuotoneEffect parse(final URL u) throws XmlException, IOException {
            return (CTDuotoneEffect)getTypeLoader().parse(u, CTDuotoneEffect.type, null);
        }
        
        public static CTDuotoneEffect parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDuotoneEffect)getTypeLoader().parse(u, CTDuotoneEffect.type, options);
        }
        
        public static CTDuotoneEffect parse(final InputStream is) throws XmlException, IOException {
            return (CTDuotoneEffect)getTypeLoader().parse(is, CTDuotoneEffect.type, null);
        }
        
        public static CTDuotoneEffect parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDuotoneEffect)getTypeLoader().parse(is, CTDuotoneEffect.type, options);
        }
        
        public static CTDuotoneEffect parse(final Reader r) throws XmlException, IOException {
            return (CTDuotoneEffect)getTypeLoader().parse(r, CTDuotoneEffect.type, null);
        }
        
        public static CTDuotoneEffect parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDuotoneEffect)getTypeLoader().parse(r, CTDuotoneEffect.type, options);
        }
        
        public static CTDuotoneEffect parse(final XMLStreamReader sr) throws XmlException {
            return (CTDuotoneEffect)getTypeLoader().parse(sr, CTDuotoneEffect.type, null);
        }
        
        public static CTDuotoneEffect parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDuotoneEffect)getTypeLoader().parse(sr, CTDuotoneEffect.type, options);
        }
        
        public static CTDuotoneEffect parse(final Node node) throws XmlException {
            return (CTDuotoneEffect)getTypeLoader().parse(node, CTDuotoneEffect.type, null);
        }
        
        public static CTDuotoneEffect parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDuotoneEffect)getTypeLoader().parse(node, CTDuotoneEffect.type, options);
        }
        
        private Factory() {
        }
    }
}
