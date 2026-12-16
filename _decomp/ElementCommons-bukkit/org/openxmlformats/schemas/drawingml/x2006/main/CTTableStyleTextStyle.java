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

public interface CTTableStyleTextStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablestyletextstylec932type");
    
    CTFontCollection getFont();
    
    boolean isSetFont();
    
    void setFont(final CTFontCollection p0);
    
    CTFontCollection addNewFont();
    
    void unsetFont();
    
    CTFontReference getFontRef();
    
    boolean isSetFontRef();
    
    void setFontRef(final CTFontReference p0);
    
    CTFontReference addNewFontRef();
    
    void unsetFontRef();
    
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
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    STOnOffStyleType.Enum getB();
    
    STOnOffStyleType xgetB();
    
    boolean isSetB();
    
    void setB(final STOnOffStyleType.Enum p0);
    
    void xsetB(final STOnOffStyleType p0);
    
    void unsetB();
    
    STOnOffStyleType.Enum getI();
    
    STOnOffStyleType xgetI();
    
    boolean isSetI();
    
    void setI(final STOnOffStyleType.Enum p0);
    
    void xsetI(final STOnOffStyleType p0);
    
    void unsetI();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableStyleTextStyle newInstance() {
            return (CTTableStyleTextStyle)getTypeLoader().newInstance(CTTableStyleTextStyle.type, null);
        }
        
        public static CTTableStyleTextStyle newInstance(final XmlOptions options) {
            return (CTTableStyleTextStyle)getTypeLoader().newInstance(CTTableStyleTextStyle.type, options);
        }
        
        public static CTTableStyleTextStyle parse(final String xmlAsString) throws XmlException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(xmlAsString, CTTableStyleTextStyle.type, null);
        }
        
        public static CTTableStyleTextStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(xmlAsString, CTTableStyleTextStyle.type, options);
        }
        
        public static CTTableStyleTextStyle parse(final File file) throws XmlException, IOException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(file, CTTableStyleTextStyle.type, null);
        }
        
        public static CTTableStyleTextStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(file, CTTableStyleTextStyle.type, options);
        }
        
        public static CTTableStyleTextStyle parse(final URL u) throws XmlException, IOException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(u, CTTableStyleTextStyle.type, null);
        }
        
        public static CTTableStyleTextStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(u, CTTableStyleTextStyle.type, options);
        }
        
        public static CTTableStyleTextStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(is, CTTableStyleTextStyle.type, null);
        }
        
        public static CTTableStyleTextStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(is, CTTableStyleTextStyle.type, options);
        }
        
        public static CTTableStyleTextStyle parse(final Reader r) throws XmlException, IOException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(r, CTTableStyleTextStyle.type, null);
        }
        
        public static CTTableStyleTextStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(r, CTTableStyleTextStyle.type, options);
        }
        
        public static CTTableStyleTextStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(sr, CTTableStyleTextStyle.type, null);
        }
        
        public static CTTableStyleTextStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(sr, CTTableStyleTextStyle.type, options);
        }
        
        public static CTTableStyleTextStyle parse(final Node node) throws XmlException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(node, CTTableStyleTextStyle.type, null);
        }
        
        public static CTTableStyleTextStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableStyleTextStyle)getTypeLoader().parse(node, CTTableStyleTextStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
