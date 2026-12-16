// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTOneCellAnchor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctonecellanchor0527type");
    
    CTMarker getFrom();
    
    void setFrom(final CTMarker p0);
    
    CTMarker addNewFrom();
    
    CTPositiveSize2D getExt();
    
    void setExt(final CTPositiveSize2D p0);
    
    CTPositiveSize2D addNewExt();
    
    CTShape getSp();
    
    boolean isSetSp();
    
    void setSp(final CTShape p0);
    
    CTShape addNewSp();
    
    void unsetSp();
    
    CTGroupShape getGrpSp();
    
    boolean isSetGrpSp();
    
    void setGrpSp(final CTGroupShape p0);
    
    CTGroupShape addNewGrpSp();
    
    void unsetGrpSp();
    
    CTGraphicalObjectFrame getGraphicFrame();
    
    boolean isSetGraphicFrame();
    
    void setGraphicFrame(final CTGraphicalObjectFrame p0);
    
    CTGraphicalObjectFrame addNewGraphicFrame();
    
    void unsetGraphicFrame();
    
    CTConnector getCxnSp();
    
    boolean isSetCxnSp();
    
    void setCxnSp(final CTConnector p0);
    
    CTConnector addNewCxnSp();
    
    void unsetCxnSp();
    
    CTPicture getPic();
    
    boolean isSetPic();
    
    void setPic(final CTPicture p0);
    
    CTPicture addNewPic();
    
    void unsetPic();
    
    CTRel getContentPart();
    
    boolean isSetContentPart();
    
    void setContentPart(final CTRel p0);
    
    CTRel addNewContentPart();
    
    void unsetContentPart();
    
    CTAnchorClientData getClientData();
    
    void setClientData(final CTAnchorClientData p0);
    
    CTAnchorClientData addNewClientData();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOneCellAnchor newInstance() {
            return (CTOneCellAnchor)getTypeLoader().newInstance(CTOneCellAnchor.type, null);
        }
        
        public static CTOneCellAnchor newInstance(final XmlOptions options) {
            return (CTOneCellAnchor)getTypeLoader().newInstance(CTOneCellAnchor.type, options);
        }
        
        public static CTOneCellAnchor parse(final String xmlAsString) throws XmlException {
            return (CTOneCellAnchor)getTypeLoader().parse(xmlAsString, CTOneCellAnchor.type, null);
        }
        
        public static CTOneCellAnchor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOneCellAnchor)getTypeLoader().parse(xmlAsString, CTOneCellAnchor.type, options);
        }
        
        public static CTOneCellAnchor parse(final File file) throws XmlException, IOException {
            return (CTOneCellAnchor)getTypeLoader().parse(file, CTOneCellAnchor.type, null);
        }
        
        public static CTOneCellAnchor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOneCellAnchor)getTypeLoader().parse(file, CTOneCellAnchor.type, options);
        }
        
        public static CTOneCellAnchor parse(final URL u) throws XmlException, IOException {
            return (CTOneCellAnchor)getTypeLoader().parse(u, CTOneCellAnchor.type, null);
        }
        
        public static CTOneCellAnchor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOneCellAnchor)getTypeLoader().parse(u, CTOneCellAnchor.type, options);
        }
        
        public static CTOneCellAnchor parse(final InputStream is) throws XmlException, IOException {
            return (CTOneCellAnchor)getTypeLoader().parse(is, CTOneCellAnchor.type, null);
        }
        
        public static CTOneCellAnchor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOneCellAnchor)getTypeLoader().parse(is, CTOneCellAnchor.type, options);
        }
        
        public static CTOneCellAnchor parse(final Reader r) throws XmlException, IOException {
            return (CTOneCellAnchor)getTypeLoader().parse(r, CTOneCellAnchor.type, null);
        }
        
        public static CTOneCellAnchor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOneCellAnchor)getTypeLoader().parse(r, CTOneCellAnchor.type, options);
        }
        
        public static CTOneCellAnchor parse(final XMLStreamReader sr) throws XmlException {
            return (CTOneCellAnchor)getTypeLoader().parse(sr, CTOneCellAnchor.type, null);
        }
        
        public static CTOneCellAnchor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOneCellAnchor)getTypeLoader().parse(sr, CTOneCellAnchor.type, options);
        }
        
        public static CTOneCellAnchor parse(final Node node) throws XmlException {
            return (CTOneCellAnchor)getTypeLoader().parse(node, CTOneCellAnchor.type, null);
        }
        
        public static CTOneCellAnchor parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOneCellAnchor)getTypeLoader().parse(node, CTOneCellAnchor.type, options);
        }
        
        private Factory() {
        }
    }
}
