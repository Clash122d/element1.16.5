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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBlipFillProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctblipfillproperties0382type");
    
    CTBlip getBlip();
    
    boolean isSetBlip();
    
    void setBlip(final CTBlip p0);
    
    CTBlip addNewBlip();
    
    void unsetBlip();
    
    CTRelativeRect getSrcRect();
    
    boolean isSetSrcRect();
    
    void setSrcRect(final CTRelativeRect p0);
    
    CTRelativeRect addNewSrcRect();
    
    void unsetSrcRect();
    
    CTTileInfoProperties getTile();
    
    boolean isSetTile();
    
    void setTile(final CTTileInfoProperties p0);
    
    CTTileInfoProperties addNewTile();
    
    void unsetTile();
    
    CTStretchInfoProperties getStretch();
    
    boolean isSetStretch();
    
    void setStretch(final CTStretchInfoProperties p0);
    
    CTStretchInfoProperties addNewStretch();
    
    void unsetStretch();
    
    long getDpi();
    
    XmlUnsignedInt xgetDpi();
    
    boolean isSetDpi();
    
    void setDpi(final long p0);
    
    void xsetDpi(final XmlUnsignedInt p0);
    
    void unsetDpi();
    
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
        
        public static CTBlipFillProperties newInstance() {
            return (CTBlipFillProperties)getTypeLoader().newInstance(CTBlipFillProperties.type, null);
        }
        
        public static CTBlipFillProperties newInstance(final XmlOptions options) {
            return (CTBlipFillProperties)getTypeLoader().newInstance(CTBlipFillProperties.type, options);
        }
        
        public static CTBlipFillProperties parse(final String xmlAsString) throws XmlException {
            return (CTBlipFillProperties)getTypeLoader().parse(xmlAsString, CTBlipFillProperties.type, null);
        }
        
        public static CTBlipFillProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBlipFillProperties)getTypeLoader().parse(xmlAsString, CTBlipFillProperties.type, options);
        }
        
        public static CTBlipFillProperties parse(final File file) throws XmlException, IOException {
            return (CTBlipFillProperties)getTypeLoader().parse(file, CTBlipFillProperties.type, null);
        }
        
        public static CTBlipFillProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBlipFillProperties)getTypeLoader().parse(file, CTBlipFillProperties.type, options);
        }
        
        public static CTBlipFillProperties parse(final URL u) throws XmlException, IOException {
            return (CTBlipFillProperties)getTypeLoader().parse(u, CTBlipFillProperties.type, null);
        }
        
        public static CTBlipFillProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBlipFillProperties)getTypeLoader().parse(u, CTBlipFillProperties.type, options);
        }
        
        public static CTBlipFillProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTBlipFillProperties)getTypeLoader().parse(is, CTBlipFillProperties.type, null);
        }
        
        public static CTBlipFillProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBlipFillProperties)getTypeLoader().parse(is, CTBlipFillProperties.type, options);
        }
        
        public static CTBlipFillProperties parse(final Reader r) throws XmlException, IOException {
            return (CTBlipFillProperties)getTypeLoader().parse(r, CTBlipFillProperties.type, null);
        }
        
        public static CTBlipFillProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBlipFillProperties)getTypeLoader().parse(r, CTBlipFillProperties.type, options);
        }
        
        public static CTBlipFillProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTBlipFillProperties)getTypeLoader().parse(sr, CTBlipFillProperties.type, null);
        }
        
        public static CTBlipFillProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBlipFillProperties)getTypeLoader().parse(sr, CTBlipFillProperties.type, options);
        }
        
        public static CTBlipFillProperties parse(final Node node) throws XmlException {
            return (CTBlipFillProperties)getTypeLoader().parse(node, CTBlipFillProperties.type, null);
        }
        
        public static CTBlipFillProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBlipFillProperties)getTypeLoader().parse(node, CTBlipFillProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
