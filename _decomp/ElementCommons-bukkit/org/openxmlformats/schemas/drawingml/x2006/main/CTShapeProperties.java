// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface CTShapeProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctshapeproperties30e5type");
    
    CTTransform2D getXfrm();
    
    boolean isSetXfrm();
    
    void setXfrm(final CTTransform2D p0);
    
    CTTransform2D addNewXfrm();
    
    void unsetXfrm();
    
    CTCustomGeometry2D getCustGeom();
    
    boolean isSetCustGeom();
    
    void setCustGeom(final CTCustomGeometry2D p0);
    
    CTCustomGeometry2D addNewCustGeom();
    
    void unsetCustGeom();
    
    CTPresetGeometry2D getPrstGeom();
    
    boolean isSetPrstGeom();
    
    void setPrstGeom(final CTPresetGeometry2D p0);
    
    CTPresetGeometry2D addNewPrstGeom();
    
    void unsetPrstGeom();
    
    CTNoFillProperties getNoFill();
    
    boolean isSetNoFill();
    
    void setNoFill(final CTNoFillProperties p0);
    
    CTNoFillProperties addNewNoFill();
    
    void unsetNoFill();
    
    CTSolidColorFillProperties getSolidFill();
    
    boolean isSetSolidFill();
    
    void setSolidFill(final CTSolidColorFillProperties p0);
    
    CTSolidColorFillProperties addNewSolidFill();
    
    void unsetSolidFill();
    
    CTGradientFillProperties getGradFill();
    
    boolean isSetGradFill();
    
    void setGradFill(final CTGradientFillProperties p0);
    
    CTGradientFillProperties addNewGradFill();
    
    void unsetGradFill();
    
    CTBlipFillProperties getBlipFill();
    
    boolean isSetBlipFill();
    
    void setBlipFill(final CTBlipFillProperties p0);
    
    CTBlipFillProperties addNewBlipFill();
    
    void unsetBlipFill();
    
    CTPatternFillProperties getPattFill();
    
    boolean isSetPattFill();
    
    void setPattFill(final CTPatternFillProperties p0);
    
    CTPatternFillProperties addNewPattFill();
    
    void unsetPattFill();
    
    CTGroupFillProperties getGrpFill();
    
    boolean isSetGrpFill();
    
    void setGrpFill(final CTGroupFillProperties p0);
    
    CTGroupFillProperties addNewGrpFill();
    
    void unsetGrpFill();
    
    CTLineProperties getLn();
    
    boolean isSetLn();
    
    void setLn(final CTLineProperties p0);
    
    CTLineProperties addNewLn();
    
    void unsetLn();
    
    CTEffectList getEffectLst();
    
    boolean isSetEffectLst();
    
    void setEffectLst(final CTEffectList p0);
    
    CTEffectList addNewEffectLst();
    
    void unsetEffectLst();
    
    CTEffectContainer getEffectDag();
    
    boolean isSetEffectDag();
    
    void setEffectDag(final CTEffectContainer p0);
    
    CTEffectContainer addNewEffectDag();
    
    void unsetEffectDag();
    
    CTScene3D getScene3D();
    
    boolean isSetScene3D();
    
    void setScene3D(final CTScene3D p0);
    
    CTScene3D addNewScene3D();
    
    void unsetScene3D();
    
    CTShape3D getSp3D();
    
    boolean isSetSp3D();
    
    void setSp3D(final CTShape3D p0);
    
    CTShape3D addNewSp3D();
    
    void unsetSp3D();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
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
        
        public static CTShapeProperties newInstance() {
            return (CTShapeProperties)getTypeLoader().newInstance(CTShapeProperties.type, null);
        }
        
        public static CTShapeProperties newInstance(final XmlOptions options) {
            return (CTShapeProperties)getTypeLoader().newInstance(CTShapeProperties.type, options);
        }
        
        public static CTShapeProperties parse(final String xmlAsString) throws XmlException {
            return (CTShapeProperties)getTypeLoader().parse(xmlAsString, CTShapeProperties.type, null);
        }
        
        public static CTShapeProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTShapeProperties)getTypeLoader().parse(xmlAsString, CTShapeProperties.type, options);
        }
        
        public static CTShapeProperties parse(final File file) throws XmlException, IOException {
            return (CTShapeProperties)getTypeLoader().parse(file, CTShapeProperties.type, null);
        }
        
        public static CTShapeProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeProperties)getTypeLoader().parse(file, CTShapeProperties.type, options);
        }
        
        public static CTShapeProperties parse(final URL u) throws XmlException, IOException {
            return (CTShapeProperties)getTypeLoader().parse(u, CTShapeProperties.type, null);
        }
        
        public static CTShapeProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeProperties)getTypeLoader().parse(u, CTShapeProperties.type, options);
        }
        
        public static CTShapeProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTShapeProperties)getTypeLoader().parse(is, CTShapeProperties.type, null);
        }
        
        public static CTShapeProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeProperties)getTypeLoader().parse(is, CTShapeProperties.type, options);
        }
        
        public static CTShapeProperties parse(final Reader r) throws XmlException, IOException {
            return (CTShapeProperties)getTypeLoader().parse(r, CTShapeProperties.type, null);
        }
        
        public static CTShapeProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeProperties)getTypeLoader().parse(r, CTShapeProperties.type, options);
        }
        
        public static CTShapeProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTShapeProperties)getTypeLoader().parse(sr, CTShapeProperties.type, null);
        }
        
        public static CTShapeProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTShapeProperties)getTypeLoader().parse(sr, CTShapeProperties.type, options);
        }
        
        public static CTShapeProperties parse(final Node node) throws XmlException {
            return (CTShapeProperties)getTypeLoader().parse(node, CTShapeProperties.type, null);
        }
        
        public static CTShapeProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTShapeProperties)getTypeLoader().parse(node, CTShapeProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
