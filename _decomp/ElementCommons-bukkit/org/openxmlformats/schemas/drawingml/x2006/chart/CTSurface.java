// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSurface extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsurface5a19type");
    
    CTThickness getThickness();
    
    boolean isSetThickness();
    
    void setThickness(final CTThickness p0);
    
    CTThickness addNewThickness();
    
    void unsetThickness();
    
    CTShapeProperties getSpPr();
    
    boolean isSetSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    void unsetSpPr();
    
    CTPictureOptions getPictureOptions();
    
    boolean isSetPictureOptions();
    
    void setPictureOptions(final CTPictureOptions p0);
    
    CTPictureOptions addNewPictureOptions();
    
    void unsetPictureOptions();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSurface newInstance() {
            return (CTSurface)getTypeLoader().newInstance(CTSurface.type, null);
        }
        
        public static CTSurface newInstance(final XmlOptions options) {
            return (CTSurface)getTypeLoader().newInstance(CTSurface.type, options);
        }
        
        public static CTSurface parse(final String xmlAsString) throws XmlException {
            return (CTSurface)getTypeLoader().parse(xmlAsString, CTSurface.type, null);
        }
        
        public static CTSurface parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSurface)getTypeLoader().parse(xmlAsString, CTSurface.type, options);
        }
        
        public static CTSurface parse(final File file) throws XmlException, IOException {
            return (CTSurface)getTypeLoader().parse(file, CTSurface.type, null);
        }
        
        public static CTSurface parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSurface)getTypeLoader().parse(file, CTSurface.type, options);
        }
        
        public static CTSurface parse(final URL u) throws XmlException, IOException {
            return (CTSurface)getTypeLoader().parse(u, CTSurface.type, null);
        }
        
        public static CTSurface parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSurface)getTypeLoader().parse(u, CTSurface.type, options);
        }
        
        public static CTSurface parse(final InputStream is) throws XmlException, IOException {
            return (CTSurface)getTypeLoader().parse(is, CTSurface.type, null);
        }
        
        public static CTSurface parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSurface)getTypeLoader().parse(is, CTSurface.type, options);
        }
        
        public static CTSurface parse(final Reader r) throws XmlException, IOException {
            return (CTSurface)getTypeLoader().parse(r, CTSurface.type, null);
        }
        
        public static CTSurface parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSurface)getTypeLoader().parse(r, CTSurface.type, options);
        }
        
        public static CTSurface parse(final XMLStreamReader sr) throws XmlException {
            return (CTSurface)getTypeLoader().parse(sr, CTSurface.type, null);
        }
        
        public static CTSurface parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSurface)getTypeLoader().parse(sr, CTSurface.type, options);
        }
        
        public static CTSurface parse(final Node node) throws XmlException {
            return (CTSurface)getTypeLoader().parse(node, CTSurface.type, null);
        }
        
        public static CTSurface parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSurface)getTypeLoader().parse(node, CTSurface.type, options);
        }
        
        private Factory() {
        }
    }
}
