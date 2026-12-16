// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml;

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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlFloat;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STColorType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTImageData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctimagedata4039type");
    
    String getId();
    
    XmlString xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlString p0);
    
    void unsetId();
    
    String getSrc();
    
    XmlString xgetSrc();
    
    boolean isSetSrc();
    
    void setSrc(final String p0);
    
    void xsetSrc(final XmlString p0);
    
    void unsetSrc();
    
    String getCropleft();
    
    XmlString xgetCropleft();
    
    boolean isSetCropleft();
    
    void setCropleft(final String p0);
    
    void xsetCropleft(final XmlString p0);
    
    void unsetCropleft();
    
    String getCroptop();
    
    XmlString xgetCroptop();
    
    boolean isSetCroptop();
    
    void setCroptop(final String p0);
    
    void xsetCroptop(final XmlString p0);
    
    void unsetCroptop();
    
    String getCropright();
    
    XmlString xgetCropright();
    
    boolean isSetCropright();
    
    void setCropright(final String p0);
    
    void xsetCropright(final XmlString p0);
    
    void unsetCropright();
    
    String getCropbottom();
    
    XmlString xgetCropbottom();
    
    boolean isSetCropbottom();
    
    void setCropbottom(final String p0);
    
    void xsetCropbottom(final XmlString p0);
    
    void unsetCropbottom();
    
    String getGain();
    
    XmlString xgetGain();
    
    boolean isSetGain();
    
    void setGain(final String p0);
    
    void xsetGain(final XmlString p0);
    
    void unsetGain();
    
    String getBlacklevel();
    
    XmlString xgetBlacklevel();
    
    boolean isSetBlacklevel();
    
    void setBlacklevel(final String p0);
    
    void xsetBlacklevel(final XmlString p0);
    
    void unsetBlacklevel();
    
    String getGamma();
    
    XmlString xgetGamma();
    
    boolean isSetGamma();
    
    void setGamma(final String p0);
    
    void xsetGamma(final XmlString p0);
    
    void unsetGamma();
    
    STTrueFalse.Enum getGrayscale();
    
    STTrueFalse xgetGrayscale();
    
    boolean isSetGrayscale();
    
    void setGrayscale(final STTrueFalse.Enum p0);
    
    void xsetGrayscale(final STTrueFalse p0);
    
    void unsetGrayscale();
    
    STTrueFalse.Enum getBilevel();
    
    STTrueFalse xgetBilevel();
    
    boolean isSetBilevel();
    
    void setBilevel(final STTrueFalse.Enum p0);
    
    void xsetBilevel(final STTrueFalse p0);
    
    void unsetBilevel();
    
    String getChromakey();
    
    STColorType xgetChromakey();
    
    boolean isSetChromakey();
    
    void setChromakey(final String p0);
    
    void xsetChromakey(final STColorType p0);
    
    void unsetChromakey();
    
    String getEmbosscolor();
    
    STColorType xgetEmbosscolor();
    
    boolean isSetEmbosscolor();
    
    void setEmbosscolor(final String p0);
    
    void xsetEmbosscolor(final STColorType p0);
    
    void unsetEmbosscolor();
    
    String getRecolortarget();
    
    STColorType xgetRecolortarget();
    
    boolean isSetRecolortarget();
    
    void setRecolortarget(final String p0);
    
    void xsetRecolortarget(final STColorType p0);
    
    void unsetRecolortarget();
    
    String getHref();
    
    XmlString xgetHref();
    
    boolean isSetHref();
    
    void setHref(final String p0);
    
    void xsetHref(final XmlString p0);
    
    void unsetHref();
    
    String getAlthref();
    
    XmlString xgetAlthref();
    
    boolean isSetAlthref();
    
    void setAlthref(final String p0);
    
    void xsetAlthref(final XmlString p0);
    
    void unsetAlthref();
    
    String getTitle();
    
    XmlString xgetTitle();
    
    boolean isSetTitle();
    
    void setTitle(final String p0);
    
    void xsetTitle(final XmlString p0);
    
    void unsetTitle();
    
    float getOleid();
    
    XmlFloat xgetOleid();
    
    boolean isSetOleid();
    
    void setOleid(final float p0);
    
    void xsetOleid(final XmlFloat p0);
    
    void unsetOleid();
    
    STTrueFalse.Enum getDetectmouseclick();
    
    STTrueFalse xgetDetectmouseclick();
    
    boolean isSetDetectmouseclick();
    
    void setDetectmouseclick(final STTrueFalse.Enum p0);
    
    void xsetDetectmouseclick(final STTrueFalse p0);
    
    void unsetDetectmouseclick();
    
    float getMovie();
    
    XmlFloat xgetMovie();
    
    boolean isSetMovie();
    
    void setMovie(final float p0);
    
    void xsetMovie(final XmlFloat p0);
    
    void unsetMovie();
    
    String getRelid();
    
    STRelationshipId xgetRelid();
    
    boolean isSetRelid();
    
    void setRelid(final String p0);
    
    void xsetRelid(final STRelationshipId p0);
    
    void unsetRelid();
    
    String getId2();
    
    STRelationshipId xgetId2();
    
    boolean isSetId2();
    
    void setId2(final String p0);
    
    void xsetId2(final STRelationshipId p0);
    
    void unsetId2();
    
    String getPict();
    
    STRelationshipId xgetPict();
    
    boolean isSetPict();
    
    void setPict(final String p0);
    
    void xsetPict(final STRelationshipId p0);
    
    void unsetPict();
    
    String getHref2();
    
    STRelationshipId xgetHref2();
    
    boolean isSetHref2();
    
    void setHref2(final String p0);
    
    void xsetHref2(final STRelationshipId p0);
    
    void unsetHref2();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTImageData newInstance() {
            return (CTImageData)getTypeLoader().newInstance(CTImageData.type, null);
        }
        
        public static CTImageData newInstance(final XmlOptions options) {
            return (CTImageData)getTypeLoader().newInstance(CTImageData.type, options);
        }
        
        public static CTImageData parse(final String xmlAsString) throws XmlException {
            return (CTImageData)getTypeLoader().parse(xmlAsString, CTImageData.type, null);
        }
        
        public static CTImageData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTImageData)getTypeLoader().parse(xmlAsString, CTImageData.type, options);
        }
        
        public static CTImageData parse(final File file) throws XmlException, IOException {
            return (CTImageData)getTypeLoader().parse(file, CTImageData.type, null);
        }
        
        public static CTImageData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTImageData)getTypeLoader().parse(file, CTImageData.type, options);
        }
        
        public static CTImageData parse(final URL u) throws XmlException, IOException {
            return (CTImageData)getTypeLoader().parse(u, CTImageData.type, null);
        }
        
        public static CTImageData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTImageData)getTypeLoader().parse(u, CTImageData.type, options);
        }
        
        public static CTImageData parse(final InputStream is) throws XmlException, IOException {
            return (CTImageData)getTypeLoader().parse(is, CTImageData.type, null);
        }
        
        public static CTImageData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTImageData)getTypeLoader().parse(is, CTImageData.type, options);
        }
        
        public static CTImageData parse(final Reader r) throws XmlException, IOException {
            return (CTImageData)getTypeLoader().parse(r, CTImageData.type, null);
        }
        
        public static CTImageData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTImageData)getTypeLoader().parse(r, CTImageData.type, options);
        }
        
        public static CTImageData parse(final XMLStreamReader sr) throws XmlException {
            return (CTImageData)getTypeLoader().parse(sr, CTImageData.type, null);
        }
        
        public static CTImageData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTImageData)getTypeLoader().parse(sr, CTImageData.type, options);
        }
        
        public static CTImageData parse(final Node node) throws XmlException {
            return (CTImageData)getTypeLoader().parse(node, CTImageData.type, null);
        }
        
        public static CTImageData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTImageData)getTypeLoader().parse(node, CTImageData.type, options);
        }
        
        private Factory() {
        }
    }
}
