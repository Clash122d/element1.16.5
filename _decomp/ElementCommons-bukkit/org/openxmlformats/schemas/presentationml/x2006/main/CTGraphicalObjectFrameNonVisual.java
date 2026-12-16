// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGraphicFrameProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTGraphicalObjectFrameNonVisual extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgraphicalobjectframenonvisual257dtype");
    
    CTNonVisualDrawingProps getCNvPr();
    
    void setCNvPr(final CTNonVisualDrawingProps p0);
    
    CTNonVisualDrawingProps addNewCNvPr();
    
    CTNonVisualGraphicFrameProperties getCNvGraphicFramePr();
    
    void setCNvGraphicFramePr(final CTNonVisualGraphicFrameProperties p0);
    
    CTNonVisualGraphicFrameProperties addNewCNvGraphicFramePr();
    
    CTApplicationNonVisualDrawingProps getNvPr();
    
    void setNvPr(final CTApplicationNonVisualDrawingProps p0);
    
    CTApplicationNonVisualDrawingProps addNewNvPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGraphicalObjectFrameNonVisual newInstance() {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().newInstance(CTGraphicalObjectFrameNonVisual.type, null);
        }
        
        public static CTGraphicalObjectFrameNonVisual newInstance(final XmlOptions options) {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().newInstance(CTGraphicalObjectFrameNonVisual.type, options);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final String xmlAsString) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(xmlAsString, CTGraphicalObjectFrameNonVisual.type, null);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(xmlAsString, CTGraphicalObjectFrameNonVisual.type, options);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final File file) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(file, CTGraphicalObjectFrameNonVisual.type, null);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(file, CTGraphicalObjectFrameNonVisual.type, options);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final URL u) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(u, CTGraphicalObjectFrameNonVisual.type, null);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(u, CTGraphicalObjectFrameNonVisual.type, options);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final InputStream is) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(is, CTGraphicalObjectFrameNonVisual.type, null);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(is, CTGraphicalObjectFrameNonVisual.type, options);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final Reader r) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(r, CTGraphicalObjectFrameNonVisual.type, null);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(r, CTGraphicalObjectFrameNonVisual.type, options);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final XMLStreamReader sr) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(sr, CTGraphicalObjectFrameNonVisual.type, null);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(sr, CTGraphicalObjectFrameNonVisual.type, options);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final Node node) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(node, CTGraphicalObjectFrameNonVisual.type, null);
        }
        
        public static CTGraphicalObjectFrameNonVisual parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)getTypeLoader().parse(node, CTGraphicalObjectFrameNonVisual.type, options);
        }
        
        private Factory() {
        }
    }
}
