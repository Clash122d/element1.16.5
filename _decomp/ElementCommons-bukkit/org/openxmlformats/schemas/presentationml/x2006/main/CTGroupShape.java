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
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTGroupShape extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgroupshape5b43type");
    
    CTGroupShapeNonVisual getNvGrpSpPr();
    
    void setNvGrpSpPr(final CTGroupShapeNonVisual p0);
    
    CTGroupShapeNonVisual addNewNvGrpSpPr();
    
    CTGroupShapeProperties getGrpSpPr();
    
    void setGrpSpPr(final CTGroupShapeProperties p0);
    
    CTGroupShapeProperties addNewGrpSpPr();
    
    List<CTShape> getSpList();
    
    CTShape[] getSpArray();
    
    CTShape getSpArray(final int p0);
    
    int sizeOfSpArray();
    
    void setSpArray(final CTShape[] p0);
    
    void setSpArray(final int p0, final CTShape p1);
    
    CTShape insertNewSp(final int p0);
    
    CTShape addNewSp();
    
    void removeSp(final int p0);
    
    List<CTGroupShape> getGrpSpList();
    
    CTGroupShape[] getGrpSpArray();
    
    CTGroupShape getGrpSpArray(final int p0);
    
    int sizeOfGrpSpArray();
    
    void setGrpSpArray(final CTGroupShape[] p0);
    
    void setGrpSpArray(final int p0, final CTGroupShape p1);
    
    CTGroupShape insertNewGrpSp(final int p0);
    
    CTGroupShape addNewGrpSp();
    
    void removeGrpSp(final int p0);
    
    List<CTGraphicalObjectFrame> getGraphicFrameList();
    
    CTGraphicalObjectFrame[] getGraphicFrameArray();
    
    CTGraphicalObjectFrame getGraphicFrameArray(final int p0);
    
    int sizeOfGraphicFrameArray();
    
    void setGraphicFrameArray(final CTGraphicalObjectFrame[] p0);
    
    void setGraphicFrameArray(final int p0, final CTGraphicalObjectFrame p1);
    
    CTGraphicalObjectFrame insertNewGraphicFrame(final int p0);
    
    CTGraphicalObjectFrame addNewGraphicFrame();
    
    void removeGraphicFrame(final int p0);
    
    List<CTConnector> getCxnSpList();
    
    CTConnector[] getCxnSpArray();
    
    CTConnector getCxnSpArray(final int p0);
    
    int sizeOfCxnSpArray();
    
    void setCxnSpArray(final CTConnector[] p0);
    
    void setCxnSpArray(final int p0, final CTConnector p1);
    
    CTConnector insertNewCxnSp(final int p0);
    
    CTConnector addNewCxnSp();
    
    void removeCxnSp(final int p0);
    
    List<CTPicture> getPicList();
    
    CTPicture[] getPicArray();
    
    CTPicture getPicArray(final int p0);
    
    int sizeOfPicArray();
    
    void setPicArray(final CTPicture[] p0);
    
    void setPicArray(final int p0, final CTPicture p1);
    
    CTPicture insertNewPic(final int p0);
    
    CTPicture addNewPic();
    
    void removePic(final int p0);
    
    List<CTRel> getContentPartList();
    
    CTRel[] getContentPartArray();
    
    CTRel getContentPartArray(final int p0);
    
    int sizeOfContentPartArray();
    
    void setContentPartArray(final CTRel[] p0);
    
    void setContentPartArray(final int p0, final CTRel p1);
    
    CTRel insertNewContentPart(final int p0);
    
    CTRel addNewContentPart();
    
    void removeContentPart(final int p0);
    
    CTExtensionListModify getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionListModify p0);
    
    CTExtensionListModify addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGroupShape newInstance() {
            return (CTGroupShape)getTypeLoader().newInstance(CTGroupShape.type, null);
        }
        
        public static CTGroupShape newInstance(final XmlOptions options) {
            return (CTGroupShape)getTypeLoader().newInstance(CTGroupShape.type, options);
        }
        
        public static CTGroupShape parse(final String xmlAsString) throws XmlException {
            return (CTGroupShape)getTypeLoader().parse(xmlAsString, CTGroupShape.type, null);
        }
        
        public static CTGroupShape parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGroupShape)getTypeLoader().parse(xmlAsString, CTGroupShape.type, options);
        }
        
        public static CTGroupShape parse(final File file) throws XmlException, IOException {
            return (CTGroupShape)getTypeLoader().parse(file, CTGroupShape.type, null);
        }
        
        public static CTGroupShape parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShape)getTypeLoader().parse(file, CTGroupShape.type, options);
        }
        
        public static CTGroupShape parse(final URL u) throws XmlException, IOException {
            return (CTGroupShape)getTypeLoader().parse(u, CTGroupShape.type, null);
        }
        
        public static CTGroupShape parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShape)getTypeLoader().parse(u, CTGroupShape.type, options);
        }
        
        public static CTGroupShape parse(final InputStream is) throws XmlException, IOException {
            return (CTGroupShape)getTypeLoader().parse(is, CTGroupShape.type, null);
        }
        
        public static CTGroupShape parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShape)getTypeLoader().parse(is, CTGroupShape.type, options);
        }
        
        public static CTGroupShape parse(final Reader r) throws XmlException, IOException {
            return (CTGroupShape)getTypeLoader().parse(r, CTGroupShape.type, null);
        }
        
        public static CTGroupShape parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShape)getTypeLoader().parse(r, CTGroupShape.type, options);
        }
        
        public static CTGroupShape parse(final XMLStreamReader sr) throws XmlException {
            return (CTGroupShape)getTypeLoader().parse(sr, CTGroupShape.type, null);
        }
        
        public static CTGroupShape parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGroupShape)getTypeLoader().parse(sr, CTGroupShape.type, options);
        }
        
        public static CTGroupShape parse(final Node node) throws XmlException {
            return (CTGroupShape)getTypeLoader().parse(node, CTGroupShape.type, null);
        }
        
        public static CTGroupShape parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGroupShape)getTypeLoader().parse(node, CTGroupShape.type, options);
        }
        
        private Factory() {
        }
    }
}
