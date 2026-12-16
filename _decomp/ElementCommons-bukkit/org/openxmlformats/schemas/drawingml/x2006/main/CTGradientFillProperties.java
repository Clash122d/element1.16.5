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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTGradientFillProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgradientfillproperties81c1type");
    
    CTGradientStopList getGsLst();
    
    boolean isSetGsLst();
    
    void setGsLst(final CTGradientStopList p0);
    
    CTGradientStopList addNewGsLst();
    
    void unsetGsLst();
    
    CTLinearShadeProperties getLin();
    
    boolean isSetLin();
    
    void setLin(final CTLinearShadeProperties p0);
    
    CTLinearShadeProperties addNewLin();
    
    void unsetLin();
    
    CTPathShadeProperties getPath();
    
    boolean isSetPath();
    
    void setPath(final CTPathShadeProperties p0);
    
    CTPathShadeProperties addNewPath();
    
    void unsetPath();
    
    CTRelativeRect getTileRect();
    
    boolean isSetTileRect();
    
    void setTileRect(final CTRelativeRect p0);
    
    CTRelativeRect addNewTileRect();
    
    void unsetTileRect();
    
    STTileFlipMode.Enum getFlip();
    
    STTileFlipMode xgetFlip();
    
    boolean isSetFlip();
    
    void setFlip(final STTileFlipMode.Enum p0);
    
    void xsetFlip(final STTileFlipMode p0);
    
    void unsetFlip();
    
    boolean getRotWithShape();
    
    XmlBoolean xgetRotWithShape();
    
    boolean isSetRotWithShape();
    
    void setRotWithShape(final boolean p0);
    
    void xsetRotWithShape(final XmlBoolean p0);
    
    void unsetRotWithShape();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGradientFillProperties newInstance() {
            return (CTGradientFillProperties)getTypeLoader().newInstance(CTGradientFillProperties.type, null);
        }
        
        public static CTGradientFillProperties newInstance(final XmlOptions options) {
            return (CTGradientFillProperties)getTypeLoader().newInstance(CTGradientFillProperties.type, options);
        }
        
        public static CTGradientFillProperties parse(final String xmlAsString) throws XmlException {
            return (CTGradientFillProperties)getTypeLoader().parse(xmlAsString, CTGradientFillProperties.type, null);
        }
        
        public static CTGradientFillProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGradientFillProperties)getTypeLoader().parse(xmlAsString, CTGradientFillProperties.type, options);
        }
        
        public static CTGradientFillProperties parse(final File file) throws XmlException, IOException {
            return (CTGradientFillProperties)getTypeLoader().parse(file, CTGradientFillProperties.type, null);
        }
        
        public static CTGradientFillProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientFillProperties)getTypeLoader().parse(file, CTGradientFillProperties.type, options);
        }
        
        public static CTGradientFillProperties parse(final URL u) throws XmlException, IOException {
            return (CTGradientFillProperties)getTypeLoader().parse(u, CTGradientFillProperties.type, null);
        }
        
        public static CTGradientFillProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientFillProperties)getTypeLoader().parse(u, CTGradientFillProperties.type, options);
        }
        
        public static CTGradientFillProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTGradientFillProperties)getTypeLoader().parse(is, CTGradientFillProperties.type, null);
        }
        
        public static CTGradientFillProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientFillProperties)getTypeLoader().parse(is, CTGradientFillProperties.type, options);
        }
        
        public static CTGradientFillProperties parse(final Reader r) throws XmlException, IOException {
            return (CTGradientFillProperties)getTypeLoader().parse(r, CTGradientFillProperties.type, null);
        }
        
        public static CTGradientFillProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientFillProperties)getTypeLoader().parse(r, CTGradientFillProperties.type, options);
        }
        
        public static CTGradientFillProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTGradientFillProperties)getTypeLoader().parse(sr, CTGradientFillProperties.type, null);
        }
        
        public static CTGradientFillProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGradientFillProperties)getTypeLoader().parse(sr, CTGradientFillProperties.type, options);
        }
        
        public static CTGradientFillProperties parse(final Node node) throws XmlException {
            return (CTGradientFillProperties)getTypeLoader().parse(node, CTGradientFillProperties.type, null);
        }
        
        public static CTGradientFillProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGradientFillProperties)getTypeLoader().parse(node, CTGradientFillProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
