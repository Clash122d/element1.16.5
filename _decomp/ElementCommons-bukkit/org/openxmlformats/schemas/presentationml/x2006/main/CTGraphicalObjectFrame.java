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
import org.openxmlformats.schemas.drawingml.x2006.main.STBlackWhiteMode;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransform2D;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTGraphicalObjectFrame extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgraphicalobjectframebfeatype");
    
    CTGraphicalObjectFrameNonVisual getNvGraphicFramePr();
    
    void setNvGraphicFramePr(final CTGraphicalObjectFrameNonVisual p0);
    
    CTGraphicalObjectFrameNonVisual addNewNvGraphicFramePr();
    
    CTTransform2D getXfrm();
    
    void setXfrm(final CTTransform2D p0);
    
    CTTransform2D addNewXfrm();
    
    CTGraphicalObject getGraphic();
    
    void setGraphic(final CTGraphicalObject p0);
    
    CTGraphicalObject addNewGraphic();
    
    CTExtensionListModify getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionListModify p0);
    
    CTExtensionListModify addNewExtLst();
    
    void unsetExtLst();
    
    STBlackWhiteMode.Enum getBwMode();
    
    STBlackWhiteMode xgetBwMode();
    
    boolean isSetBwMode();
    
    void setBwMode(final STBlackWhiteMode.Enum p0);
    
    void xsetBwMode(final STBlackWhiteMode p0);
    
    void unsetBwMode();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGraphicalObjectFrame newInstance() {
            return (CTGraphicalObjectFrame)getTypeLoader().newInstance(CTGraphicalObjectFrame.type, null);
        }
        
        public static CTGraphicalObjectFrame newInstance(final XmlOptions options) {
            return (CTGraphicalObjectFrame)getTypeLoader().newInstance(CTGraphicalObjectFrame.type, options);
        }
        
        public static CTGraphicalObjectFrame parse(final String xmlAsString) throws XmlException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(xmlAsString, CTGraphicalObjectFrame.type, null);
        }
        
        public static CTGraphicalObjectFrame parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(xmlAsString, CTGraphicalObjectFrame.type, options);
        }
        
        public static CTGraphicalObjectFrame parse(final File file) throws XmlException, IOException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(file, CTGraphicalObjectFrame.type, null);
        }
        
        public static CTGraphicalObjectFrame parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(file, CTGraphicalObjectFrame.type, options);
        }
        
        public static CTGraphicalObjectFrame parse(final URL u) throws XmlException, IOException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(u, CTGraphicalObjectFrame.type, null);
        }
        
        public static CTGraphicalObjectFrame parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(u, CTGraphicalObjectFrame.type, options);
        }
        
        public static CTGraphicalObjectFrame parse(final InputStream is) throws XmlException, IOException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(is, CTGraphicalObjectFrame.type, null);
        }
        
        public static CTGraphicalObjectFrame parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(is, CTGraphicalObjectFrame.type, options);
        }
        
        public static CTGraphicalObjectFrame parse(final Reader r) throws XmlException, IOException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(r, CTGraphicalObjectFrame.type, null);
        }
        
        public static CTGraphicalObjectFrame parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(r, CTGraphicalObjectFrame.type, options);
        }
        
        public static CTGraphicalObjectFrame parse(final XMLStreamReader sr) throws XmlException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(sr, CTGraphicalObjectFrame.type, null);
        }
        
        public static CTGraphicalObjectFrame parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(sr, CTGraphicalObjectFrame.type, options);
        }
        
        public static CTGraphicalObjectFrame parse(final Node node) throws XmlException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(node, CTGraphicalObjectFrame.type, null);
        }
        
        public static CTGraphicalObjectFrame parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectFrame)getTypeLoader().parse(node, CTGraphicalObjectFrame.type, options);
        }
        
        private Factory() {
        }
    }
}
