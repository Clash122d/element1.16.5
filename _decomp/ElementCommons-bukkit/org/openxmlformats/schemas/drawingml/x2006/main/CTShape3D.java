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

public interface CTShape3D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctshape3d6783type");
    
    CTBevel getBevelT();
    
    boolean isSetBevelT();
    
    void setBevelT(final CTBevel p0);
    
    CTBevel addNewBevelT();
    
    void unsetBevelT();
    
    CTBevel getBevelB();
    
    boolean isSetBevelB();
    
    void setBevelB(final CTBevel p0);
    
    CTBevel addNewBevelB();
    
    void unsetBevelB();
    
    CTColor getExtrusionClr();
    
    boolean isSetExtrusionClr();
    
    void setExtrusionClr(final CTColor p0);
    
    CTColor addNewExtrusionClr();
    
    void unsetExtrusionClr();
    
    CTColor getContourClr();
    
    boolean isSetContourClr();
    
    void setContourClr(final CTColor p0);
    
    CTColor addNewContourClr();
    
    void unsetContourClr();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    Object getZ();
    
    STCoordinate xgetZ();
    
    boolean isSetZ();
    
    void setZ(final Object p0);
    
    void xsetZ(final STCoordinate p0);
    
    void unsetZ();
    
    long getExtrusionH();
    
    STPositiveCoordinate xgetExtrusionH();
    
    boolean isSetExtrusionH();
    
    void setExtrusionH(final long p0);
    
    void xsetExtrusionH(final STPositiveCoordinate p0);
    
    void unsetExtrusionH();
    
    long getContourW();
    
    STPositiveCoordinate xgetContourW();
    
    boolean isSetContourW();
    
    void setContourW(final long p0);
    
    void xsetContourW(final STPositiveCoordinate p0);
    
    void unsetContourW();
    
    STPresetMaterialType.Enum getPrstMaterial();
    
    STPresetMaterialType xgetPrstMaterial();
    
    boolean isSetPrstMaterial();
    
    void setPrstMaterial(final STPresetMaterialType.Enum p0);
    
    void xsetPrstMaterial(final STPresetMaterialType p0);
    
    void unsetPrstMaterial();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTShape3D newInstance() {
            return (CTShape3D)getTypeLoader().newInstance(CTShape3D.type, null);
        }
        
        public static CTShape3D newInstance(final XmlOptions options) {
            return (CTShape3D)getTypeLoader().newInstance(CTShape3D.type, options);
        }
        
        public static CTShape3D parse(final String xmlAsString) throws XmlException {
            return (CTShape3D)getTypeLoader().parse(xmlAsString, CTShape3D.type, null);
        }
        
        public static CTShape3D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTShape3D)getTypeLoader().parse(xmlAsString, CTShape3D.type, options);
        }
        
        public static CTShape3D parse(final File file) throws XmlException, IOException {
            return (CTShape3D)getTypeLoader().parse(file, CTShape3D.type, null);
        }
        
        public static CTShape3D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTShape3D)getTypeLoader().parse(file, CTShape3D.type, options);
        }
        
        public static CTShape3D parse(final URL u) throws XmlException, IOException {
            return (CTShape3D)getTypeLoader().parse(u, CTShape3D.type, null);
        }
        
        public static CTShape3D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTShape3D)getTypeLoader().parse(u, CTShape3D.type, options);
        }
        
        public static CTShape3D parse(final InputStream is) throws XmlException, IOException {
            return (CTShape3D)getTypeLoader().parse(is, CTShape3D.type, null);
        }
        
        public static CTShape3D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTShape3D)getTypeLoader().parse(is, CTShape3D.type, options);
        }
        
        public static CTShape3D parse(final Reader r) throws XmlException, IOException {
            return (CTShape3D)getTypeLoader().parse(r, CTShape3D.type, null);
        }
        
        public static CTShape3D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTShape3D)getTypeLoader().parse(r, CTShape3D.type, options);
        }
        
        public static CTShape3D parse(final XMLStreamReader sr) throws XmlException {
            return (CTShape3D)getTypeLoader().parse(sr, CTShape3D.type, null);
        }
        
        public static CTShape3D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTShape3D)getTypeLoader().parse(sr, CTShape3D.type, options);
        }
        
        public static CTShape3D parse(final Node node) throws XmlException {
            return (CTShape3D)getTypeLoader().parse(node, CTShape3D.type, null);
        }
        
        public static CTShape3D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTShape3D)getTypeLoader().parse(node, CTShape3D.type, options);
        }
        
        private Factory() {
        }
    }
}
