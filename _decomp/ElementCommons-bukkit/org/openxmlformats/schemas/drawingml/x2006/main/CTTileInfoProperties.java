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

public interface CTTileInfoProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttileinfoproperties2featype");
    
    Object getTx();
    
    STCoordinate xgetTx();
    
    boolean isSetTx();
    
    void setTx(final Object p0);
    
    void xsetTx(final STCoordinate p0);
    
    void unsetTx();
    
    Object getTy();
    
    STCoordinate xgetTy();
    
    boolean isSetTy();
    
    void setTy(final Object p0);
    
    void xsetTy(final STCoordinate p0);
    
    void unsetTy();
    
    Object getSx();
    
    STPercentage xgetSx();
    
    boolean isSetSx();
    
    void setSx(final Object p0);
    
    void xsetSx(final STPercentage p0);
    
    void unsetSx();
    
    Object getSy();
    
    STPercentage xgetSy();
    
    boolean isSetSy();
    
    void setSy(final Object p0);
    
    void xsetSy(final STPercentage p0);
    
    void unsetSy();
    
    STTileFlipMode.Enum getFlip();
    
    STTileFlipMode xgetFlip();
    
    boolean isSetFlip();
    
    void setFlip(final STTileFlipMode.Enum p0);
    
    void xsetFlip(final STTileFlipMode p0);
    
    void unsetFlip();
    
    STRectAlignment.Enum getAlgn();
    
    STRectAlignment xgetAlgn();
    
    boolean isSetAlgn();
    
    void setAlgn(final STRectAlignment.Enum p0);
    
    void xsetAlgn(final STRectAlignment p0);
    
    void unsetAlgn();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTileInfoProperties newInstance() {
            return (CTTileInfoProperties)getTypeLoader().newInstance(CTTileInfoProperties.type, null);
        }
        
        public static CTTileInfoProperties newInstance(final XmlOptions options) {
            return (CTTileInfoProperties)getTypeLoader().newInstance(CTTileInfoProperties.type, options);
        }
        
        public static CTTileInfoProperties parse(final String xmlAsString) throws XmlException {
            return (CTTileInfoProperties)getTypeLoader().parse(xmlAsString, CTTileInfoProperties.type, null);
        }
        
        public static CTTileInfoProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTileInfoProperties)getTypeLoader().parse(xmlAsString, CTTileInfoProperties.type, options);
        }
        
        public static CTTileInfoProperties parse(final File file) throws XmlException, IOException {
            return (CTTileInfoProperties)getTypeLoader().parse(file, CTTileInfoProperties.type, null);
        }
        
        public static CTTileInfoProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTileInfoProperties)getTypeLoader().parse(file, CTTileInfoProperties.type, options);
        }
        
        public static CTTileInfoProperties parse(final URL u) throws XmlException, IOException {
            return (CTTileInfoProperties)getTypeLoader().parse(u, CTTileInfoProperties.type, null);
        }
        
        public static CTTileInfoProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTileInfoProperties)getTypeLoader().parse(u, CTTileInfoProperties.type, options);
        }
        
        public static CTTileInfoProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTTileInfoProperties)getTypeLoader().parse(is, CTTileInfoProperties.type, null);
        }
        
        public static CTTileInfoProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTileInfoProperties)getTypeLoader().parse(is, CTTileInfoProperties.type, options);
        }
        
        public static CTTileInfoProperties parse(final Reader r) throws XmlException, IOException {
            return (CTTileInfoProperties)getTypeLoader().parse(r, CTTileInfoProperties.type, null);
        }
        
        public static CTTileInfoProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTileInfoProperties)getTypeLoader().parse(r, CTTileInfoProperties.type, options);
        }
        
        public static CTTileInfoProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTTileInfoProperties)getTypeLoader().parse(sr, CTTileInfoProperties.type, null);
        }
        
        public static CTTileInfoProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTileInfoProperties)getTypeLoader().parse(sr, CTTileInfoProperties.type, options);
        }
        
        public static CTTileInfoProperties parse(final Node node) throws XmlException {
            return (CTTileInfoProperties)getTypeLoader().parse(node, CTTileInfoProperties.type, null);
        }
        
        public static CTTileInfoProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTileInfoProperties)getTypeLoader().parse(node, CTTileInfoProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
