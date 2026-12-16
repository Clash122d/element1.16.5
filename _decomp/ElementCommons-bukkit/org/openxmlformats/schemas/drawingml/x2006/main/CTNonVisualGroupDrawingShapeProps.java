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

public interface CTNonVisualGroupDrawingShapeProps extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnonvisualgroupdrawingshapeprops610ctype");
    
    CTGroupLocking getGrpSpLocks();
    
    boolean isSetGrpSpLocks();
    
    void setGrpSpLocks(final CTGroupLocking p0);
    
    CTGroupLocking addNewGrpSpLocks();
    
    void unsetGrpSpLocks();
    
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
        
        public static CTNonVisualGroupDrawingShapeProps newInstance() {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().newInstance(CTNonVisualGroupDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualGroupDrawingShapeProps newInstance(final XmlOptions options) {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().newInstance(CTNonVisualGroupDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final String xmlAsString) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(xmlAsString, CTNonVisualGroupDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(xmlAsString, CTNonVisualGroupDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final File file) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(file, CTNonVisualGroupDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(file, CTNonVisualGroupDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final URL u) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(u, CTNonVisualGroupDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(u, CTNonVisualGroupDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final InputStream is) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(is, CTNonVisualGroupDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(is, CTNonVisualGroupDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final Reader r) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(r, CTNonVisualGroupDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(r, CTNonVisualGroupDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final XMLStreamReader sr) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(sr, CTNonVisualGroupDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(sr, CTNonVisualGroupDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final Node node) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(node, CTNonVisualGroupDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualGroupDrawingShapeProps parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)getTypeLoader().parse(node, CTNonVisualGroupDrawingShapeProps.type, options);
        }
        
        private Factory() {
        }
    }
}
