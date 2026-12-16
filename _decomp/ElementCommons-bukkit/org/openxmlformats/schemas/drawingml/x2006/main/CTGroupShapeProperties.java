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

public interface CTGroupShapeProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgroupshapeproperties8690type");
    
    CTGroupTransform2D getXfrm();
    
    boolean isSetXfrm();
    
    void setXfrm(final CTGroupTransform2D p0);
    
    CTGroupTransform2D addNewXfrm();
    
    void unsetXfrm();
    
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
        
        public static CTGroupShapeProperties newInstance() {
            return (CTGroupShapeProperties)getTypeLoader().newInstance(CTGroupShapeProperties.type, null);
        }
        
        public static CTGroupShapeProperties newInstance(final XmlOptions options) {
            return (CTGroupShapeProperties)getTypeLoader().newInstance(CTGroupShapeProperties.type, options);
        }
        
        public static CTGroupShapeProperties parse(final String xmlAsString) throws XmlException {
            return (CTGroupShapeProperties)getTypeLoader().parse(xmlAsString, CTGroupShapeProperties.type, null);
        }
        
        public static CTGroupShapeProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGroupShapeProperties)getTypeLoader().parse(xmlAsString, CTGroupShapeProperties.type, options);
        }
        
        public static CTGroupShapeProperties parse(final File file) throws XmlException, IOException {
            return (CTGroupShapeProperties)getTypeLoader().parse(file, CTGroupShapeProperties.type, null);
        }
        
        public static CTGroupShapeProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShapeProperties)getTypeLoader().parse(file, CTGroupShapeProperties.type, options);
        }
        
        public static CTGroupShapeProperties parse(final URL u) throws XmlException, IOException {
            return (CTGroupShapeProperties)getTypeLoader().parse(u, CTGroupShapeProperties.type, null);
        }
        
        public static CTGroupShapeProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShapeProperties)getTypeLoader().parse(u, CTGroupShapeProperties.type, options);
        }
        
        public static CTGroupShapeProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTGroupShapeProperties)getTypeLoader().parse(is, CTGroupShapeProperties.type, null);
        }
        
        public static CTGroupShapeProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShapeProperties)getTypeLoader().parse(is, CTGroupShapeProperties.type, options);
        }
        
        public static CTGroupShapeProperties parse(final Reader r) throws XmlException, IOException {
            return (CTGroupShapeProperties)getTypeLoader().parse(r, CTGroupShapeProperties.type, null);
        }
        
        public static CTGroupShapeProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShapeProperties)getTypeLoader().parse(r, CTGroupShapeProperties.type, options);
        }
        
        public static CTGroupShapeProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTGroupShapeProperties)getTypeLoader().parse(sr, CTGroupShapeProperties.type, null);
        }
        
        public static CTGroupShapeProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGroupShapeProperties)getTypeLoader().parse(sr, CTGroupShapeProperties.type, options);
        }
        
        public static CTGroupShapeProperties parse(final Node node) throws XmlException {
            return (CTGroupShapeProperties)getTypeLoader().parse(node, CTGroupShapeProperties.type, null);
        }
        
        public static CTGroupShapeProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGroupShapeProperties)getTypeLoader().parse(node, CTGroupShapeProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
