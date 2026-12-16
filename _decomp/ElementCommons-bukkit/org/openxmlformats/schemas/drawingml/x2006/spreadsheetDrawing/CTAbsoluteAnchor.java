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
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTAbsoluteAnchor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctabsoluteanchore360type");
    
    CTPoint2D getPos();
    
    void setPos(final CTPoint2D p0);
    
    CTPoint2D addNewPos();
    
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
        
        public static CTAbsoluteAnchor newInstance() {
            return (CTAbsoluteAnchor)getTypeLoader().newInstance(CTAbsoluteAnchor.type, null);
        }
        
        public static CTAbsoluteAnchor newInstance(final XmlOptions options) {
            return (CTAbsoluteAnchor)getTypeLoader().newInstance(CTAbsoluteAnchor.type, options);
        }
        
        public static CTAbsoluteAnchor parse(final String xmlAsString) throws XmlException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(xmlAsString, CTAbsoluteAnchor.type, null);
        }
        
        public static CTAbsoluteAnchor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(xmlAsString, CTAbsoluteAnchor.type, options);
        }
        
        public static CTAbsoluteAnchor parse(final File file) throws XmlException, IOException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(file, CTAbsoluteAnchor.type, null);
        }
        
        public static CTAbsoluteAnchor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(file, CTAbsoluteAnchor.type, options);
        }
        
        public static CTAbsoluteAnchor parse(final URL u) throws XmlException, IOException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(u, CTAbsoluteAnchor.type, null);
        }
        
        public static CTAbsoluteAnchor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(u, CTAbsoluteAnchor.type, options);
        }
        
        public static CTAbsoluteAnchor parse(final InputStream is) throws XmlException, IOException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(is, CTAbsoluteAnchor.type, null);
        }
        
        public static CTAbsoluteAnchor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(is, CTAbsoluteAnchor.type, options);
        }
        
        public static CTAbsoluteAnchor parse(final Reader r) throws XmlException, IOException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(r, CTAbsoluteAnchor.type, null);
        }
        
        public static CTAbsoluteAnchor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(r, CTAbsoluteAnchor.type, options);
        }
        
        public static CTAbsoluteAnchor parse(final XMLStreamReader sr) throws XmlException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(sr, CTAbsoluteAnchor.type, null);
        }
        
        public static CTAbsoluteAnchor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(sr, CTAbsoluteAnchor.type, options);
        }
        
        public static CTAbsoluteAnchor parse(final Node node) throws XmlException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(node, CTAbsoluteAnchor.type, null);
        }
        
        public static CTAbsoluteAnchor parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAbsoluteAnchor)getTypeLoader().parse(node, CTAbsoluteAnchor.type, options);
        }
        
        private Factory() {
        }
    }
}
