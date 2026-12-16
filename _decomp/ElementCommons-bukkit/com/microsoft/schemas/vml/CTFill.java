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
import org.apache.xmlbeans.XmlDecimal;
import java.math.BigDecimal;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STColorType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFill extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfillb241type");
    
    com.microsoft.schemas.office.office.CTFill getFill();
    
    boolean isSetFill();
    
    void setFill(final com.microsoft.schemas.office.office.CTFill p0);
    
    com.microsoft.schemas.office.office.CTFill addNewFill();
    
    void unsetFill();
    
    String getId();
    
    XmlString xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlString p0);
    
    void unsetId();
    
    STFillType.Enum getType();
    
    STFillType xgetType();
    
    boolean isSetType();
    
    void setType(final STFillType.Enum p0);
    
    void xsetType(final STFillType p0);
    
    void unsetType();
    
    STTrueFalse.Enum getOn();
    
    STTrueFalse xgetOn();
    
    boolean isSetOn();
    
    void setOn(final STTrueFalse.Enum p0);
    
    void xsetOn(final STTrueFalse p0);
    
    void unsetOn();
    
    String getColor();
    
    STColorType xgetColor();
    
    boolean isSetColor();
    
    void setColor(final String p0);
    
    void xsetColor(final STColorType p0);
    
    void unsetColor();
    
    String getOpacity();
    
    XmlString xgetOpacity();
    
    boolean isSetOpacity();
    
    void setOpacity(final String p0);
    
    void xsetOpacity(final XmlString p0);
    
    void unsetOpacity();
    
    String getColor2();
    
    STColorType xgetColor2();
    
    boolean isSetColor2();
    
    void setColor2(final String p0);
    
    void xsetColor2(final STColorType p0);
    
    void unsetColor2();
    
    String getSrc();
    
    XmlString xgetSrc();
    
    boolean isSetSrc();
    
    void setSrc(final String p0);
    
    void xsetSrc(final XmlString p0);
    
    void unsetSrc();
    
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
    
    String getSize();
    
    XmlString xgetSize();
    
    boolean isSetSize();
    
    void setSize(final String p0);
    
    void xsetSize(final XmlString p0);
    
    void unsetSize();
    
    String getOrigin();
    
    XmlString xgetOrigin();
    
    boolean isSetOrigin();
    
    void setOrigin(final String p0);
    
    void xsetOrigin(final XmlString p0);
    
    void unsetOrigin();
    
    String getPosition();
    
    XmlString xgetPosition();
    
    boolean isSetPosition();
    
    void setPosition(final String p0);
    
    void xsetPosition(final XmlString p0);
    
    void unsetPosition();
    
    STImageAspect.Enum getAspect();
    
    STImageAspect xgetAspect();
    
    boolean isSetAspect();
    
    void setAspect(final STImageAspect.Enum p0);
    
    void xsetAspect(final STImageAspect p0);
    
    void unsetAspect();
    
    String getColors();
    
    XmlString xgetColors();
    
    boolean isSetColors();
    
    void setColors(final String p0);
    
    void xsetColors(final XmlString p0);
    
    void unsetColors();
    
    BigDecimal getAngle();
    
    XmlDecimal xgetAngle();
    
    boolean isSetAngle();
    
    void setAngle(final BigDecimal p0);
    
    void xsetAngle(final XmlDecimal p0);
    
    void unsetAngle();
    
    STTrueFalse.Enum getAlignshape();
    
    STTrueFalse xgetAlignshape();
    
    boolean isSetAlignshape();
    
    void setAlignshape(final STTrueFalse.Enum p0);
    
    void xsetAlignshape(final STTrueFalse p0);
    
    void unsetAlignshape();
    
    String getFocus();
    
    XmlString xgetFocus();
    
    boolean isSetFocus();
    
    void setFocus(final String p0);
    
    void xsetFocus(final XmlString p0);
    
    void unsetFocus();
    
    String getFocussize();
    
    XmlString xgetFocussize();
    
    boolean isSetFocussize();
    
    void setFocussize(final String p0);
    
    void xsetFocussize(final XmlString p0);
    
    void unsetFocussize();
    
    String getFocusposition();
    
    XmlString xgetFocusposition();
    
    boolean isSetFocusposition();
    
    void setFocusposition(final String p0);
    
    void xsetFocusposition(final XmlString p0);
    
    void unsetFocusposition();
    
    STFillMethod.Enum getMethod();
    
    STFillMethod xgetMethod();
    
    boolean isSetMethod();
    
    void setMethod(final STFillMethod.Enum p0);
    
    void xsetMethod(final STFillMethod p0);
    
    void unsetMethod();
    
    STTrueFalse.Enum getDetectmouseclick();
    
    STTrueFalse xgetDetectmouseclick();
    
    boolean isSetDetectmouseclick();
    
    void setDetectmouseclick(final STTrueFalse.Enum p0);
    
    void xsetDetectmouseclick(final STTrueFalse p0);
    
    void unsetDetectmouseclick();
    
    String getTitle();
    
    XmlString xgetTitle();
    
    boolean isSetTitle();
    
    void setTitle(final String p0);
    
    void xsetTitle(final XmlString p0);
    
    void unsetTitle();
    
    String getOpacity2();
    
    XmlString xgetOpacity2();
    
    boolean isSetOpacity2();
    
    void setOpacity2(final String p0);
    
    void xsetOpacity2(final XmlString p0);
    
    void unsetOpacity2();
    
    STTrueFalse.Enum getRecolor();
    
    STTrueFalse xgetRecolor();
    
    boolean isSetRecolor();
    
    void setRecolor(final STTrueFalse.Enum p0);
    
    void xsetRecolor(final STTrueFalse p0);
    
    void unsetRecolor();
    
    STTrueFalse.Enum getRotate();
    
    STTrueFalse xgetRotate();
    
    boolean isSetRotate();
    
    void setRotate(final STTrueFalse.Enum p0);
    
    void xsetRotate(final STTrueFalse p0);
    
    void unsetRotate();
    
    String getId2();
    
    STRelationshipId xgetId2();
    
    boolean isSetId2();
    
    void setId2(final String p0);
    
    void xsetId2(final STRelationshipId p0);
    
    void unsetId2();
    
    String getRelid();
    
    STRelationshipId xgetRelid();
    
    boolean isSetRelid();
    
    void setRelid(final String p0);
    
    void xsetRelid(final STRelationshipId p0);
    
    void unsetRelid();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFill newInstance() {
            return (CTFill)getTypeLoader().newInstance(CTFill.type, null);
        }
        
        public static CTFill newInstance(final XmlOptions options) {
            return (CTFill)getTypeLoader().newInstance(CTFill.type, options);
        }
        
        public static CTFill parse(final String xmlAsString) throws XmlException {
            return (CTFill)getTypeLoader().parse(xmlAsString, CTFill.type, null);
        }
        
        public static CTFill parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFill)getTypeLoader().parse(xmlAsString, CTFill.type, options);
        }
        
        public static CTFill parse(final File file) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(file, CTFill.type, null);
        }
        
        public static CTFill parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(file, CTFill.type, options);
        }
        
        public static CTFill parse(final URL u) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(u, CTFill.type, null);
        }
        
        public static CTFill parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(u, CTFill.type, options);
        }
        
        public static CTFill parse(final InputStream is) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(is, CTFill.type, null);
        }
        
        public static CTFill parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(is, CTFill.type, options);
        }
        
        public static CTFill parse(final Reader r) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(r, CTFill.type, null);
        }
        
        public static CTFill parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(r, CTFill.type, options);
        }
        
        public static CTFill parse(final XMLStreamReader sr) throws XmlException {
            return (CTFill)getTypeLoader().parse(sr, CTFill.type, null);
        }
        
        public static CTFill parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFill)getTypeLoader().parse(sr, CTFill.type, options);
        }
        
        public static CTFill parse(final Node node) throws XmlException {
            return (CTFill)getTypeLoader().parse(node, CTFill.type, null);
        }
        
        public static CTFill parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFill)getTypeLoader().parse(node, CTFill.type, options);
        }
        
        private Factory() {
        }
    }
}
