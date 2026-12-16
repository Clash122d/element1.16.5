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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTOuterShadowEffect extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctoutershadoweffect7b5dtype");
    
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
    
    long getBlurRad();
    
    STPositiveCoordinate xgetBlurRad();
    
    boolean isSetBlurRad();
    
    void setBlurRad(final long p0);
    
    void xsetBlurRad(final STPositiveCoordinate p0);
    
    void unsetBlurRad();
    
    long getDist();
    
    STPositiveCoordinate xgetDist();
    
    boolean isSetDist();
    
    void setDist(final long p0);
    
    void xsetDist(final STPositiveCoordinate p0);
    
    void unsetDist();
    
    int getDir();
    
    STPositiveFixedAngle xgetDir();
    
    boolean isSetDir();
    
    void setDir(final int p0);
    
    void xsetDir(final STPositiveFixedAngle p0);
    
    void unsetDir();
    
    Object getSx();
    
    STPercentage xgetSx();
    
    boolean isSetSx();
    
    void setSx(final Object p0);
    
    void xsetSx(final STPercentage p0);
    
    void unsetSx();
    
    Object getSy();
    
    STPercentage xgetSy();
    
    boolean isSetSy();
    
    void setSy(final Object p0);
    
    void xsetSy(final STPercentage p0);
    
    void unsetSy();
    
    int getKx();
    
    STFixedAngle xgetKx();
    
    boolean isSetKx();
    
    void setKx(final int p0);
    
    void xsetKx(final STFixedAngle p0);
    
    void unsetKx();
    
    int getKy();
    
    STFixedAngle xgetKy();
    
    boolean isSetKy();
    
    void setKy(final int p0);
    
    void xsetKy(final STFixedAngle p0);
    
    void unsetKy();
    
    STRectAlignment.Enum getAlgn();
    
    STRectAlignment xgetAlgn();
    
    boolean isSetAlgn();
    
    void setAlgn(final STRectAlignment.Enum p0);
    
    void xsetAlgn(final STRectAlignment p0);
    
    void unsetAlgn();
    
    boolean getRotWithShape();
    
    XmlBoolean xgetRotWithShape();
    
    boolean isSetRotWithShape();
    
    void setRotWithShape(final boolean p0);
    
    void xsetRotWithShape(final XmlBoolean p0);
    
    void unsetRotWithShape();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOuterShadowEffect newInstance() {
            return (CTOuterShadowEffect)getTypeLoader().newInstance(CTOuterShadowEffect.type, null);
        }
        
        public static CTOuterShadowEffect newInstance(final XmlOptions options) {
            return (CTOuterShadowEffect)getTypeLoader().newInstance(CTOuterShadowEffect.type, options);
        }
        
        public static CTOuterShadowEffect parse(final String xmlAsString) throws XmlException {
            return (CTOuterShadowEffect)getTypeLoader().parse(xmlAsString, CTOuterShadowEffect.type, null);
        }
        
        public static CTOuterShadowEffect parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOuterShadowEffect)getTypeLoader().parse(xmlAsString, CTOuterShadowEffect.type, options);
        }
        
        public static CTOuterShadowEffect parse(final File file) throws XmlException, IOException {
            return (CTOuterShadowEffect)getTypeLoader().parse(file, CTOuterShadowEffect.type, null);
        }
        
        public static CTOuterShadowEffect parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOuterShadowEffect)getTypeLoader().parse(file, CTOuterShadowEffect.type, options);
        }
        
        public static CTOuterShadowEffect parse(final URL u) throws XmlException, IOException {
            return (CTOuterShadowEffect)getTypeLoader().parse(u, CTOuterShadowEffect.type, null);
        }
        
        public static CTOuterShadowEffect parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOuterShadowEffect)getTypeLoader().parse(u, CTOuterShadowEffect.type, options);
        }
        
        public static CTOuterShadowEffect parse(final InputStream is) throws XmlException, IOException {
            return (CTOuterShadowEffect)getTypeLoader().parse(is, CTOuterShadowEffect.type, null);
        }
        
        public static CTOuterShadowEffect parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOuterShadowEffect)getTypeLoader().parse(is, CTOuterShadowEffect.type, options);
        }
        
        public static CTOuterShadowEffect parse(final Reader r) throws XmlException, IOException {
            return (CTOuterShadowEffect)getTypeLoader().parse(r, CTOuterShadowEffect.type, null);
        }
        
        public static CTOuterShadowEffect parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOuterShadowEffect)getTypeLoader().parse(r, CTOuterShadowEffect.type, options);
        }
        
        public static CTOuterShadowEffect parse(final XMLStreamReader sr) throws XmlException {
            return (CTOuterShadowEffect)getTypeLoader().parse(sr, CTOuterShadowEffect.type, null);
        }
        
        public static CTOuterShadowEffect parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOuterShadowEffect)getTypeLoader().parse(sr, CTOuterShadowEffect.type, options);
        }
        
        public static CTOuterShadowEffect parse(final Node node) throws XmlException {
            return (CTOuterShadowEffect)getTypeLoader().parse(node, CTOuterShadowEffect.type, null);
        }
        
        public static CTOuterShadowEffect parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOuterShadowEffect)getTypeLoader().parse(node, CTOuterShadowEffect.type, options);
        }
        
        private Factory() {
        }
    }
}
