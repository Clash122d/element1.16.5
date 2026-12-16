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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTwoCellAnchor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttwocellanchor1e8dtype");
    
    CTMarker getFrom();
    
    void setFrom(final CTMarker p0);
    
    CTMarker addNewFrom();
    
    CTMarker getTo();
    
    void setTo(final CTMarker p0);
    
    CTMarker addNewTo();
    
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
    
    STEditAs.Enum getEditAs();
    
    STEditAs xgetEditAs();
    
    boolean isSetEditAs();
    
    void setEditAs(final STEditAs.Enum p0);
    
    void xsetEditAs(final STEditAs p0);
    
    void unsetEditAs();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTwoCellAnchor newInstance() {
            return (CTTwoCellAnchor)getTypeLoader().newInstance(CTTwoCellAnchor.type, null);
        }
        
        public static CTTwoCellAnchor newInstance(final XmlOptions options) {
            return (CTTwoCellAnchor)getTypeLoader().newInstance(CTTwoCellAnchor.type, options);
        }
        
        public static CTTwoCellAnchor parse(final String xmlAsString) throws XmlException {
            return (CTTwoCellAnchor)getTypeLoader().parse(xmlAsString, CTTwoCellAnchor.type, null);
        }
        
        public static CTTwoCellAnchor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTwoCellAnchor)getTypeLoader().parse(xmlAsString, CTTwoCellAnchor.type, options);
        }
        
        public static CTTwoCellAnchor parse(final File file) throws XmlException, IOException {
            return (CTTwoCellAnchor)getTypeLoader().parse(file, CTTwoCellAnchor.type, null);
        }
        
        public static CTTwoCellAnchor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTwoCellAnchor)getTypeLoader().parse(file, CTTwoCellAnchor.type, options);
        }
        
        public static CTTwoCellAnchor parse(final URL u) throws XmlException, IOException {
            return (CTTwoCellAnchor)getTypeLoader().parse(u, CTTwoCellAnchor.type, null);
        }
        
        public static CTTwoCellAnchor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTwoCellAnchor)getTypeLoader().parse(u, CTTwoCellAnchor.type, options);
        }
        
        public static CTTwoCellAnchor parse(final InputStream is) throws XmlException, IOException {
            return (CTTwoCellAnchor)getTypeLoader().parse(is, CTTwoCellAnchor.type, null);
        }
        
        public static CTTwoCellAnchor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTwoCellAnchor)getTypeLoader().parse(is, CTTwoCellAnchor.type, options);
        }
        
        public static CTTwoCellAnchor parse(final Reader r) throws XmlException, IOException {
            return (CTTwoCellAnchor)getTypeLoader().parse(r, CTTwoCellAnchor.type, null);
        }
        
        public static CTTwoCellAnchor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTwoCellAnchor)getTypeLoader().parse(r, CTTwoCellAnchor.type, options);
        }
        
        public static CTTwoCellAnchor parse(final XMLStreamReader sr) throws XmlException {
            return (CTTwoCellAnchor)getTypeLoader().parse(sr, CTTwoCellAnchor.type, null);
        }
        
        public static CTTwoCellAnchor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTwoCellAnchor)getTypeLoader().parse(sr, CTTwoCellAnchor.type, options);
        }
        
        public static CTTwoCellAnchor parse(final Node node) throws XmlException {
            return (CTTwoCellAnchor)getTypeLoader().parse(node, CTTwoCellAnchor.type, null);
        }
        
        public static CTTwoCellAnchor parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTwoCellAnchor)getTypeLoader().parse(node, CTTwoCellAnchor.type, options);
        }
        
        private Factory() {
        }
    }
}
