// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing;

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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGraphicFrameProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTAnchor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctanchorff8atype");
    
    CTPoint2D getSimplePos();
    
    void setSimplePos(final CTPoint2D p0);
    
    CTPoint2D addNewSimplePos();
    
    CTPosH getPositionH();
    
    void setPositionH(final CTPosH p0);
    
    CTPosH addNewPositionH();
    
    CTPosV getPositionV();
    
    void setPositionV(final CTPosV p0);
    
    CTPosV addNewPositionV();
    
    CTPositiveSize2D getExtent();
    
    void setExtent(final CTPositiveSize2D p0);
    
    CTPositiveSize2D addNewExtent();
    
    CTEffectExtent getEffectExtent();
    
    boolean isSetEffectExtent();
    
    void setEffectExtent(final CTEffectExtent p0);
    
    CTEffectExtent addNewEffectExtent();
    
    void unsetEffectExtent();
    
    CTWrapNone getWrapNone();
    
    boolean isSetWrapNone();
    
    void setWrapNone(final CTWrapNone p0);
    
    CTWrapNone addNewWrapNone();
    
    void unsetWrapNone();
    
    CTWrapSquare getWrapSquare();
    
    boolean isSetWrapSquare();
    
    void setWrapSquare(final CTWrapSquare p0);
    
    CTWrapSquare addNewWrapSquare();
    
    void unsetWrapSquare();
    
    CTWrapTight getWrapTight();
    
    boolean isSetWrapTight();
    
    void setWrapTight(final CTWrapTight p0);
    
    CTWrapTight addNewWrapTight();
    
    void unsetWrapTight();
    
    CTWrapThrough getWrapThrough();
    
    boolean isSetWrapThrough();
    
    void setWrapThrough(final CTWrapThrough p0);
    
    CTWrapThrough addNewWrapThrough();
    
    void unsetWrapThrough();
    
    CTWrapTopBottom getWrapTopAndBottom();
    
    boolean isSetWrapTopAndBottom();
    
    void setWrapTopAndBottom(final CTWrapTopBottom p0);
    
    CTWrapTopBottom addNewWrapTopAndBottom();
    
    void unsetWrapTopAndBottom();
    
    CTNonVisualDrawingProps getDocPr();
    
    void setDocPr(final CTNonVisualDrawingProps p0);
    
    CTNonVisualDrawingProps addNewDocPr();
    
    CTNonVisualGraphicFrameProperties getCNvGraphicFramePr();
    
    boolean isSetCNvGraphicFramePr();
    
    void setCNvGraphicFramePr(final CTNonVisualGraphicFrameProperties p0);
    
    CTNonVisualGraphicFrameProperties addNewCNvGraphicFramePr();
    
    void unsetCNvGraphicFramePr();
    
    CTGraphicalObject getGraphic();
    
    void setGraphic(final CTGraphicalObject p0);
    
    CTGraphicalObject addNewGraphic();
    
    long getDistT();
    
    STWrapDistance xgetDistT();
    
    boolean isSetDistT();
    
    void setDistT(final long p0);
    
    void xsetDistT(final STWrapDistance p0);
    
    void unsetDistT();
    
    long getDistB();
    
    STWrapDistance xgetDistB();
    
    boolean isSetDistB();
    
    void setDistB(final long p0);
    
    void xsetDistB(final STWrapDistance p0);
    
    void unsetDistB();
    
    long getDistL();
    
    STWrapDistance xgetDistL();
    
    boolean isSetDistL();
    
    void setDistL(final long p0);
    
    void xsetDistL(final STWrapDistance p0);
    
    void unsetDistL();
    
    long getDistR();
    
    STWrapDistance xgetDistR();
    
    boolean isSetDistR();
    
    void setDistR(final long p0);
    
    void xsetDistR(final STWrapDistance p0);
    
    void unsetDistR();
    
    boolean getSimplePos2();
    
    XmlBoolean xgetSimplePos2();
    
    boolean isSetSimplePos2();
    
    void setSimplePos2(final boolean p0);
    
    void xsetSimplePos2(final XmlBoolean p0);
    
    void unsetSimplePos2();
    
    long getRelativeHeight();
    
    XmlUnsignedInt xgetRelativeHeight();
    
    void setRelativeHeight(final long p0);
    
    void xsetRelativeHeight(final XmlUnsignedInt p0);
    
    boolean getBehindDoc();
    
    XmlBoolean xgetBehindDoc();
    
    void setBehindDoc(final boolean p0);
    
    void xsetBehindDoc(final XmlBoolean p0);
    
    boolean getLocked();
    
    XmlBoolean xgetLocked();
    
    void setLocked(final boolean p0);
    
    void xsetLocked(final XmlBoolean p0);
    
    boolean getLayoutInCell();
    
    XmlBoolean xgetLayoutInCell();
    
    void setLayoutInCell(final boolean p0);
    
    void xsetLayoutInCell(final XmlBoolean p0);
    
    boolean getHidden();
    
    XmlBoolean xgetHidden();
    
    boolean isSetHidden();
    
    void setHidden(final boolean p0);
    
    void xsetHidden(final XmlBoolean p0);
    
    void unsetHidden();
    
    boolean getAllowOverlap();
    
    XmlBoolean xgetAllowOverlap();
    
    void setAllowOverlap(final boolean p0);
    
    void xsetAllowOverlap(final XmlBoolean p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAnchor newInstance() {
            return (CTAnchor)getTypeLoader().newInstance(CTAnchor.type, null);
        }
        
        public static CTAnchor newInstance(final XmlOptions options) {
            return (CTAnchor)getTypeLoader().newInstance(CTAnchor.type, options);
        }
        
        public static CTAnchor parse(final String xmlAsString) throws XmlException {
            return (CTAnchor)getTypeLoader().parse(xmlAsString, CTAnchor.type, null);
        }
        
        public static CTAnchor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAnchor)getTypeLoader().parse(xmlAsString, CTAnchor.type, options);
        }
        
        public static CTAnchor parse(final File file) throws XmlException, IOException {
            return (CTAnchor)getTypeLoader().parse(file, CTAnchor.type, null);
        }
        
        public static CTAnchor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAnchor)getTypeLoader().parse(file, CTAnchor.type, options);
        }
        
        public static CTAnchor parse(final URL u) throws XmlException, IOException {
            return (CTAnchor)getTypeLoader().parse(u, CTAnchor.type, null);
        }
        
        public static CTAnchor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAnchor)getTypeLoader().parse(u, CTAnchor.type, options);
        }
        
        public static CTAnchor parse(final InputStream is) throws XmlException, IOException {
            return (CTAnchor)getTypeLoader().parse(is, CTAnchor.type, null);
        }
        
        public static CTAnchor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAnchor)getTypeLoader().parse(is, CTAnchor.type, options);
        }
        
        public static CTAnchor parse(final Reader r) throws XmlException, IOException {
            return (CTAnchor)getTypeLoader().parse(r, CTAnchor.type, null);
        }
        
        public static CTAnchor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAnchor)getTypeLoader().parse(r, CTAnchor.type, options);
        }
        
        public static CTAnchor parse(final XMLStreamReader sr) throws XmlException {
            return (CTAnchor)getTypeLoader().parse(sr, CTAnchor.type, null);
        }
        
        public static CTAnchor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAnchor)getTypeLoader().parse(sr, CTAnchor.type, options);
        }
        
        public static CTAnchor parse(final Node node) throws XmlException {
            return (CTAnchor)getTypeLoader().parse(node, CTAnchor.type, null);
        }
        
        public static CTAnchor parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAnchor)getTypeLoader().parse(node, CTAnchor.type, options);
        }
        
        private Factory() {
        }
    }
}
