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
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGraphicFrameProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTInline extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctinline5726type");
    
    CTPositiveSize2D getExtent();
    
    void setExtent(final CTPositiveSize2D p0);
    
    CTPositiveSize2D addNewExtent();
    
    CTEffectExtent getEffectExtent();
    
    boolean isSetEffectExtent();
    
    void setEffectExtent(final CTEffectExtent p0);
    
    CTEffectExtent addNewEffectExtent();
    
    void unsetEffectExtent();
    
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
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTInline newInstance() {
            return (CTInline)getTypeLoader().newInstance(CTInline.type, null);
        }
        
        public static CTInline newInstance(final XmlOptions options) {
            return (CTInline)getTypeLoader().newInstance(CTInline.type, options);
        }
        
        public static CTInline parse(final String xmlAsString) throws XmlException {
            return (CTInline)getTypeLoader().parse(xmlAsString, CTInline.type, null);
        }
        
        public static CTInline parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTInline)getTypeLoader().parse(xmlAsString, CTInline.type, options);
        }
        
        public static CTInline parse(final File file) throws XmlException, IOException {
            return (CTInline)getTypeLoader().parse(file, CTInline.type, null);
        }
        
        public static CTInline parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTInline)getTypeLoader().parse(file, CTInline.type, options);
        }
        
        public static CTInline parse(final URL u) throws XmlException, IOException {
            return (CTInline)getTypeLoader().parse(u, CTInline.type, null);
        }
        
        public static CTInline parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTInline)getTypeLoader().parse(u, CTInline.type, options);
        }
        
        public static CTInline parse(final InputStream is) throws XmlException, IOException {
            return (CTInline)getTypeLoader().parse(is, CTInline.type, null);
        }
        
        public static CTInline parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTInline)getTypeLoader().parse(is, CTInline.type, options);
        }
        
        public static CTInline parse(final Reader r) throws XmlException, IOException {
            return (CTInline)getTypeLoader().parse(r, CTInline.type, null);
        }
        
        public static CTInline parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTInline)getTypeLoader().parse(r, CTInline.type, options);
        }
        
        public static CTInline parse(final XMLStreamReader sr) throws XmlException {
            return (CTInline)getTypeLoader().parse(sr, CTInline.type, null);
        }
        
        public static CTInline parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTInline)getTypeLoader().parse(sr, CTInline.type, options);
        }
        
        public static CTInline parse(final Node node) throws XmlException {
            return (CTInline)getTypeLoader().parse(node, CTInline.type, null);
        }
        
        public static CTInline parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTInline)getTypeLoader().parse(node, CTInline.type, options);
        }
        
        private Factory() {
        }
    }
}
