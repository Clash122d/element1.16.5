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

public interface CTNonVisualGraphicFrameProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnonvisualgraphicframeproperties43b6type");
    
    CTGraphicalObjectFrameLocking getGraphicFrameLocks();
    
    boolean isSetGraphicFrameLocks();
    
    void setGraphicFrameLocks(final CTGraphicalObjectFrameLocking p0);
    
    CTGraphicalObjectFrameLocking addNewGraphicFrameLocks();
    
    void unsetGraphicFrameLocks();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNonVisualGraphicFrameProperties newInstance() {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().newInstance(CTNonVisualGraphicFrameProperties.type, null);
        }
        
        public static CTNonVisualGraphicFrameProperties newInstance(final XmlOptions options) {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().newInstance(CTNonVisualGraphicFrameProperties.type, options);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final String xmlAsString) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(xmlAsString, CTNonVisualGraphicFrameProperties.type, null);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(xmlAsString, CTNonVisualGraphicFrameProperties.type, options);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final File file) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(file, CTNonVisualGraphicFrameProperties.type, null);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(file, CTNonVisualGraphicFrameProperties.type, options);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final URL u) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(u, CTNonVisualGraphicFrameProperties.type, null);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(u, CTNonVisualGraphicFrameProperties.type, options);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(is, CTNonVisualGraphicFrameProperties.type, null);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(is, CTNonVisualGraphicFrameProperties.type, options);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final Reader r) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(r, CTNonVisualGraphicFrameProperties.type, null);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(r, CTNonVisualGraphicFrameProperties.type, options);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(sr, CTNonVisualGraphicFrameProperties.type, null);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(sr, CTNonVisualGraphicFrameProperties.type, options);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final Node node) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(node, CTNonVisualGraphicFrameProperties.type, null);
        }
        
        public static CTNonVisualGraphicFrameProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)getTypeLoader().parse(node, CTNonVisualGraphicFrameProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
